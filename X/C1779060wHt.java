package X;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;

/* renamed from: X.0wHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779060wHt extends AbstractC1778980wHl {
    public static final int[] LJIIIZ = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    public final int[] LJIIIIZZ = new int[4];

    @Override // X.AbstractC1778980wHl
    public final BarcodeFormat LJIIL() {
        return BarcodeFormat.EAN_13;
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
        while (i3 != LJIIIZ[i6]) {
            i6++;
            if (i6 >= 10) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        sb.insert(0, (char) (i6 + 48));
        int i7 = AbstractC1778980wHl.LJIIJ(c1779130wI0, i2, true, AbstractC1778980wHl.LJ, new int[5])[1];
        int i8 = 0;
        while (i7 < i) {
            sb.append((char) (AbstractC1778980wHl.LJI(c1779130wI0, iArr2, i7, AbstractC1778980wHl.LJI) + 48));
            for (int i9 : iArr2) {
                i7 += i9;
            }
            i8++;
            if (i8 >= 6) {
                break;
            }
        }
        return i7;
    }
}
