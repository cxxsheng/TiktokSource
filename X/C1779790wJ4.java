package X;

import com.google.zxing.common.BitMatrix;

/* renamed from: X.0wJ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779790wJ4 {
    public static final int[] LIZ = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static C1779130wI0 LIZJ(int i, C1779130wI0 c1779130wI0) {
        C1779130wI0 c1779130wI02 = new C1779130wI0();
        int i2 = c1779130wI0.b;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || c1779130wI0.LJFF(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                c1779130wI02.LIZIZ(i8, i);
            } else if (i8 == 0) {
                c1779130wI02.LIZIZ(i5 | 1, i);
            } else {
                c1779130wI02.LIZIZ(i5, i);
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return c1779130wI02;
    }

    public static void LIZ(BitMatrix bitMatrix, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bitMatrix.LJII(i5, i4);
                    bitMatrix.LJII(i5, i6);
                    bitMatrix.LJII(i4, i5);
                    bitMatrix.LJII(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bitMatrix.LJII(i7, i7);
        int i8 = i7 + 1;
        bitMatrix.LJII(i8, i7);
        bitMatrix.LJII(i7, i8);
        int i9 = i + i2;
        bitMatrix.LJII(i9, i7);
        bitMatrix.LJII(i9, i8);
        bitMatrix.LJII(i9, i9 - 1);
    }

    public static C1779130wI0 LIZIZ(int i, int i2, C1779130wI0 c1779130wI0) {
        C1780050wJU c1780050wJU;
        int i3;
        int i4 = c1779130wI0.b / i2;
        if (i2 != 4) {
            if (i2 != 6) {
                if (i2 != 8) {
                    if (i2 != 10) {
                        if (i2 == 12) {
                            c1780050wJU = C1780050wJU.LJII;
                        } else {
                            throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i2)));
                        }
                    } else {
                        c1780050wJU = C1780050wJU.LJIIIIZZ;
                    }
                } else {
                    c1780050wJU = C1780050wJU.LJIILIIL;
                }
            } else {
                c1780050wJU = C1780050wJU.LJIIIZ;
            }
        } else {
            c1780050wJU = C1780050wJU.LJIIJ;
        }
        C1780060wJV c1780060wJV = new C1780060wJV(c1780050wJU);
        int i5 = i / i2;
        int[] iArr = new int[i5];
        int i6 = c1779130wI0.b / i2;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = 0;
            int i9 = 0;
            do {
                if (c1779130wI0.LJFF((i7 * i2) + i8)) {
                    i3 = 1 << ((i2 - i8) - 1);
                } else {
                    i3 = 0;
                }
                i9 |= i3;
                i8++;
            } while (i8 < i2);
            iArr[i7] = i9;
        }
        c1780060wJV.LIZ(iArr, i5 - i4);
        C1779130wI0 c1779130wI02 = new C1779130wI0();
        c1779130wI02.LIZIZ(0, i % i2);
        for (int i10 = 0; i10 < i5; i10++) {
            c1779130wI02.LIZIZ(iArr[i10], i2);
        }
        return c1779130wI02;
    }
}
