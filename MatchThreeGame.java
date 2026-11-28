import java.util.Random;

public class MatchThreeGame {
    private static final int ROWS = 8;
    private static final int COLS = 8;
    private static final String[] CANDIES = {"🍎", "🍌", "🍇", "🍊", "🍓"}; // Using emojis to represent candies
    private String[][] board = new String[ROWS][COLS];
    private Random random = new Random();

    public static void main(String[] args) {
        MatchThreeGame game = new MatchThreeGame();
        game.initializeBoard();
        
        System.out.println("Initial Board:");
        game.printBoard();
        
        // Check for initial matches
        boolean hasMatches = game.checkMatches();
        System.out.println("\nAre there initial matches? " + hasMatches);
    }

    // Fill the board with random candies
    public void initializeBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = CANDIES[random.nextInt(CANDIES.length)];
            }
        }
    }

    // Print the grid to the console
    public void printBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                System.out.print(board[r][c] + " ");
            }
            System.out.println();
        }
    }

    // Check for matches of 3 or more in rows and columns
    public boolean checkMatches() {
        boolean matchFound = false;

        // Check horizontal matches
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS - 2; c++) {
                String current = board[r][c];
                if (current != null && current.equals(board[r][c + 1]) && current.equals(board[r][c + 2])) {
                    System.out.println("Horizontal match found at row " + r + ", cols " + c + "-" + (c + 2) + " (" + current + ")");
                    matchFound = true;
                }
            }
        }

        // Check vertical matches
        for (int c = 0; c < COLS; c++) {
            for (int r = 0; r < ROWS - 2; r++) {
                String current = board[r][c];
                if (current != null && current.equals(board[r + 1][c]) && current.equals(board[r + 2][c])) {
                    System.out.println("Vertical match found at col " + c + ", rows " + r + "-" + (r + 2) + " (" + current + ")");
                    matchFound = true;
                }
            }
        }

        return matchFound;
    }
}
