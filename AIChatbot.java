
import javax.swing.*;
import java.awt.*;

public class AIChatbot extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    AIChatbot() {
        setTitle("AI Chatbot");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));

        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(new JScrollPane(chatArea), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        chatArea.append("Bot: Hello! Welcome to AI Chatbot.\n");
        chatArea.append("Bot: Ask me anything. Type 'bye' to exit.\n\n");

        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());

        setVisible(true);
    }

    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String response = getResponse(message);

        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");

        if (message.toLowerCase().matches(".*\\b(bye|by|byy|goodbye)\\b.*")) {
            sendButton.setEnabled(false);
            inputField.setEnabled(false);
        }
    }

    private String getResponse(String message) {

        String text = message.toLowerCase()
                .replaceAll("[^a-z0-9 ]", " ")
                .replaceAll("\\s+", " ")
                .trim();

        if (text.matches(".*\\b(hi|hello|hey|hii)\\b.*")) {
            return "Hello! How can I help you?";
        }
        else if (text.contains("your name")) {
            return "I am Java AI Chatbot.";
        }
        else if (text.contains("how are you")) {
            return "I am doing great! Thanks for asking.";
        }
        else if (text.contains("java")) {
            return "Java is an object-oriented programming language.";
        }
        else if (text.contains("artificial intelligence")
                || text.matches(".*\\bai\\b.*")
                || text.contains("what is ai")
                || text.contains("explain ai")) {
            return "Artificial Intelligence enables machines to perform tasks that normally require human intelligence.";
        }
        else if (text.contains("machine learning")) {
            return "Machine Learning allows computers to learn patterns from data.";
        }
        else if (text.contains("nlp")
                || text.contains("natural language processing")) {
            return "NLP helps computers understand and process human language.";
        }
        else if (text.contains("college")) {
            return "College is a great place to learn new skills and build your future.";
        }
        else if (text.contains("dinner") || text.contains("had food")) {
            return "I am a chatbot, so I don't eat food! What about you?";
        }
        else if (text.matches(".*\\b(ok|okay)\\b.*")) {
            return "Okay! Is there anything else I can help you with?";
        }
        else if (text.matches(".*\\b(bye|by|byy|goodbye)\\b.*")) {
            return "Goodbye! Have a nice day.";
        }
        else if (text.contains("thank")) {
            return "You're welcome! Happy to help.";
        }
        else {
            return "Sorry, I don't know that yet. Please ask me another question.";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AIChatbot());
    }
}
