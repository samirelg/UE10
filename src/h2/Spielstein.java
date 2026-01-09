package h2;

public class Spielstein {
    private int currentRow;
    private int currentCol;
    private Spielbrett brett;

    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
        this.brett = brett;
        this.currentRow = indexRow;
        this.currentCol = indexCol;
    }

    public int getCurrentRow() {
        return currentRow;
    }

    public int getCurrentCol() {
        return currentCol;
    }

    private boolean movesOut() {
        char dir = brett.getBrett()[currentRow][currentCol].getDirection();
        int dim = brett.getDim();

        if (dir == 'U') return currentRow == 0;
        if (dir == 'D') return currentRow == dim - 1;
        if (dir == 'L') return currentCol == 0;
        if (dir == 'R') return currentCol == dim - 1;

        return false;
    }

    public void go(int n) {
        for (int i = 0; i < n; i++) {
            Feld f = brett.getBrett()[currentRow][currentCol];

            if (f.isBoese()) {
                continue;
            }

            if (movesOut()) {
                continue;
            }

            switch (f.getDirection()) {
                case 'U': currentRow--; break;
                case 'D': currentRow++; break;
                case 'L': currentCol--; break;
                case 'R': currentCol++; break;
            }
        }
    }
}