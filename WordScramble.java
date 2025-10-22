import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class WordScramble extends JFrame implements ActionListener {

    private JLabel scrambledWordLabel, scoreLabel, messageLabel;
    private JTextField answerField;
    private JButton checkButton, nextButton, hintButton;
    private String currentWord, scrambledWord;
    private int score = 0;

    private String[] words = {
        "developer", "java", "keyboard", "mouse", "window",
        "screen", "project", "github", "swing", "random"
    };

    public WordScramble() {
        setTitle("Word Scramble Game");
        setSize(600, 400); // increased screen size
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Custom gradient panel as background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int width = getWidth();
                int height = getHeight();
                Color color1 = new Color(66, 165, 245);   // light blue
                Color color2 = new Color(171, 71, 188);   // purple
                GradientPaint gp = new GradientPaint(0, 0, color1, width, height, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, width, height);
            }
        };
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(mainPanel);

        // ----- Top Panel -----
        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        scoreLabel.setForeground(Color.WHITE);
        topPanel.add(scoreLabel);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // ----- Center Panel -----
        JPanel centerPanel = new JPanel(new GridLayout(4, 1, 15, 15));
        centerPanel.setOpaque(false);

        scrambledWordLabel = new JLabel("", SwingConstants.CENTER);
        scrambledWordLabel.setFont(new Font("Poppins", Font.BOLD, 36));
        scrambledWordLabel.setForeground(Color.WHITE);

        answerField = new JTextField();
        answerField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        answerField.setHorizontalAlignment(JTextField.CENTER);

        // ✅ Pressing Enter triggers check
        answerField.addActionListener(this);

        checkButton = createButton("Check", new Color(0, 191, 165));
        nextButton = createButton("Next Word", new Color(63, 81, 181));
        hintButton = createButton("Hint", new Color(255, 143, 0));

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(checkButton);
        btnPanel.add(nextButton);
        btnPanel.add(hintButton);

        messageLabel = new JLabel(" ", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        messageLabel.setForeground(Color.WHITE);

        centerPanel.add(scrambledWordLabel);
        centerPanel.add(answerField);
        centerPanel.add(btnPanel);
        centerPanel.add(messageLabel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ----- Button Actions -----
        checkButton.addActionListener(this);
        nextButton.addActionListener(this);
        hintButton.addActionListener(this);

        // ----- Load First Word -----
        nextWord();

        setVisible(true);
    }

    // Create stylish rounded button
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1, true));
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
        return button;
    }

    // pick and scramble next word
    private void nextWord() {
        Random rand = new Random();
        currentWord = words[rand.nextInt(words.length)];
        scrambledWord = scramble(currentWord);
        scrambledWordLabel.setText(scrambledWord.toUpperCase());
        answerField.setText("");
        messageLabel.setText(" ");
    }

    // works in any Java version
    private String scramble(String word) {
        char[] arr = word.toCharArray();
        Random rand = new Random();

        for (int i = arr.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            // swap arr[i] and arr[j]
            char tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return new String(arr);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == checkButton || src == answerField) { // ✅ works for both button & Enter key
            String answer = answerField.getText().trim().toLowerCase();
            if (answer.equals(currentWord)) {
                score++;
                scoreLabel.setText("Score: " + score);
                messageLabel.setText("✅ Correct! Click Next Word.");
                messageLabel.setForeground(new Color(0, 255, 128));
            } else {
                messageLabel.setText("❌ Try again!");
                messageLabel.setForeground(new Color(255, 82, 82));
            }
        } else if (src == nextButton) {
            nextWord();
        } else if (src == hintButton) {
            messageLabel.setText("Hint: " + currentWord.charAt(0) + "...");
            messageLabel.setForeground(new Color(255, 235, 59));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WordScramble());
    }
}
