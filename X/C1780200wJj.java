package X;

/* renamed from: X.0wJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1780200wJj implements InterfaceC1780270wJq {
    public int LIZJ() {
        return 1;
    }

    @Override // X.InterfaceC1780270wJq
    public void LIZ(C1780170wJg c1780170wJg) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!c1780170wJg.LIZJ()) {
                break;
            }
            char cLIZIZ = c1780170wJg.LIZIZ();
            c1780170wJg.LJFF++;
            int iLIZIZ = LIZIZ(sb, cLIZIZ);
            int iLIZ = c1780170wJg.LIZ() + ((sb.length() / 3) << 1);
            c1780170wJg.LIZLLL(iLIZ);
            int i = c1780170wJg.LJII.LIZIZ - iLIZ;
            if (!c1780170wJg.LIZJ()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && i != 2) {
                    int length = sb.length();
                    sb.delete(length - iLIZIZ, length);
                    c1780170wJg.LJFF--;
                    iLIZIZ = LIZIZ(sb2, c1780170wJg.LIZIZ());
                    c1780170wJg.LJII = null;
                }
                while (sb.length() % 3 == 1 && (iLIZIZ > 3 || i != 1)) {
                    int length2 = sb.length();
                    sb.delete(length2 - iLIZIZ, length2);
                    c1780170wJg.LJFF--;
                    iLIZIZ = LIZIZ(sb2, c1780170wJg.LIZIZ());
                    c1780170wJg.LJII = null;
                }
            } else if (sb.length() % 3 == 0) {
                if (C1757160viZ.LJ(c1780170wJg.LJFF, LIZJ(), c1780170wJg.LIZ) != LIZJ()) {
                    c1780170wJg.LJI = 0;
                    break;
                }
            }
        }
        LIZLLL(c1780170wJg, sb);
    }

    public static void LJ(C1780170wJg c1780170wJg, StringBuilder sb) {
        int iCharAt = (sb.charAt(0) * 1600) + (sb.charAt(1) * '(') + sb.charAt(2) + 1;
        c1780170wJg.LJ.append(new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)}));
        sb.delete(0, 3);
    }

    public int LIZIZ(StringBuilder sb, char c) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c >= '0') {
            if (c <= '9') {
                sb.append((char) ((c - '0') + 4));
                return 1;
            }
            if (c >= 'A' && c <= 'Z') {
                sb.append((char) ((c - 'A') + 14));
                return 1;
            }
        }
        if (c < ' ') {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        }
        if (c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        }
        if (c <= '@') {
            sb.append((char) 1);
            sb.append((char) ((c - ':') + 15));
            return 2;
        }
        if (c <= '_') {
            sb.append((char) 1);
            sb.append((char) ((c - '[') + 22));
            return 2;
        }
        if (c <= 127) {
            sb.append((char) 2);
            sb.append((char) (c - '`'));
            return 2;
        }
        sb.append("\u0001\u001e");
        return LIZIZ(sb, (char) (c - 128)) + 2;
    }

    public void LIZLLL(C1780170wJg c1780170wJg, StringBuilder sb) {
        int length = (sb.length() / 3) << 1;
        int length2 = sb.length() % 3;
        int iLIZ = c1780170wJg.LIZ() + length;
        c1780170wJg.LIZLLL(iLIZ);
        int i = c1780170wJg.LJII.LIZIZ - iLIZ;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                LJ(c1780170wJg, sb);
            }
            if (c1780170wJg.LIZJ()) {
                c1780170wJg.LJ((char) 254);
            }
        } else if (i == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                LJ(c1780170wJg, sb);
            }
            if (c1780170wJg.LIZJ()) {
                c1780170wJg.LJ((char) 254);
            }
            c1780170wJg.LJFF--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                LJ(c1780170wJg, sb);
            }
            if (i > 0 || c1780170wJg.LIZJ()) {
                c1780170wJg.LJ((char) 254);
            }
        }
        c1780170wJg.LJI = 0;
    }
}
