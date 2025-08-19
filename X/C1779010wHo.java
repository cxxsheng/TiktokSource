package X;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;

/* renamed from: X.0wHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779010wHo extends AbstractC1778980wHl {
    public static final int[] LJIIIZ = {1, 1, 1, 1, 1, 1};
    public static final int[][] LJIIJ = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};
    public final int[] LJIIIIZZ = new int[4];

    @Override // X.AbstractC1778980wHl
    public final BarcodeFormat LJIIL() {
        return BarcodeFormat.UPC_E;
    }

    @Override // X.AbstractC1778980wHl
    public final boolean LJ(String str) {
        return AbstractC1778980wHl.LJFF(LJIILJJIL(str));
    }

    public static String LJIILJJIL(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb = new StringBuilder(12);
        sb.append(str.charAt(0));
        char c = cArr[5];
        switch (c) {
            case '0':
            case '1':
            case '2':
                sb.append(cArr, 0, 2);
                sb.append(c);
                sb.append("0000");
                sb.append(cArr, 2, 3);
                break;
            case '3':
                sb.append(cArr, 0, 3);
                sb.append("00000");
                sb.append(cArr, 3, 2);
                break;
            case '4':
                sb.append(cArr, 0, 4);
                sb.append("00000");
                sb.append(cArr[4]);
                break;
            default:
                sb.append(cArr, 0, 5);
                sb.append("0000");
                sb.append(c);
                break;
        }
        if (str.length() >= 8) {
            sb.append(str.charAt(7));
        }
        return sb.toString();
    }

    @Override // X.AbstractC1778980wHl
    public final int[] LJII(int i, C1779130wI0 c1779130wI0) {
        return AbstractC1778980wHl.LJIIJ(c1779130wI0, i, true, LJIIIZ, new int[6]);
    }

    @Override // X.AbstractC1778980wHl
    public final int LJIIIIZZ(C1779130wI0 c1779130wI0, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.LJIIIIZZ;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int i = c1779130wI0.b;
        int i2 = iArr[1];
        int i3 = 0;
        for (int i4 = 0; i4 < 6 && i2 < i; i4++) {
            int iLJI = AbstractC1778980wHl.LJI(c1779130wI0, iArr2, i2, AbstractC1778980wHl.LJII);
            sb.append((char) ((iLJI % 10) + 48));
            for (int i5 : iArr2) {
                i2 += i5;
            }
            if (iLJI >= 10) {
                i3 |= 1 << (5 - i4);
            }
        }
        int i6 = 0;
        do {
            int i7 = 0;
            while (i3 != LJIIJ[i6][i7]) {
                i7++;
                if (i7 >= 10) {
                    i6++;
                }
            }
            sb.insert(0, (char) (i6 + 48));
            sb.append((char) (i7 + 48));
            return i2;
        } while (i6 <= 1);
        throw NotFoundException.getNotFoundInstance();
    }
}
