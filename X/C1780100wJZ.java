package X;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

/* renamed from: X.0wJZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780100wJZ {
    public final BitMatrix LIZ;
    public final BitMatrix LIZIZ;
    public final C1780110wJa LIZJ;

    public C1780100wJZ(BitMatrix bitMatrix) throws FormatException {
        int i;
        int height = bitMatrix.getHeight();
        if (height >= 8 && height <= 144 && (height & 1) == 0) {
            int height2 = bitMatrix.getHeight();
            int width = bitMatrix.getWidth();
            if ((height2 & 1) == 0 && (width & 1) == 0) {
                for (C1780110wJa c1780110wJa : C1780110wJa.LJII) {
                    int i2 = c1780110wJa.LIZIZ;
                    if (i2 == height2 && (i = c1780110wJa.LIZJ) == width) {
                        this.LIZJ = c1780110wJa;
                        if (bitMatrix.getHeight() == i2) {
                            int i3 = c1780110wJa.LIZLLL;
                            int i4 = c1780110wJa.LJ;
                            int i5 = i2 / i3;
                            int i6 = i / i4;
                            BitMatrix bitMatrix2 = new BitMatrix(i6 * i4, i5 * i3);
                            for (int i7 = 0; i7 < i5; i7++) {
                                int i8 = i7 * i3;
                                for (int i9 = 0; i9 < i6; i9++) {
                                    int i10 = i9 * i4;
                                    for (int i11 = 0; i11 < i3; i11++) {
                                        int i12 = ((i3 + 2) * i7) + 1 + i11;
                                        int i13 = i8 + i11;
                                        for (int i14 = 0; i14 < i4; i14++) {
                                            if (bitMatrix.get(((i4 + 2) * i9) + 1 + i14, i12)) {
                                                bitMatrix2.LJII(i10 + i14, i13);
                                            }
                                        }
                                    }
                                }
                            }
                            this.LIZ = bitMatrix2;
                            this.LIZIZ = new BitMatrix(bitMatrix2.getWidth(), bitMatrix2.getHeight());
                            return;
                        }
                        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
                    }
                }
                throw FormatException.getFormatInstance();
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }

    public final boolean LIZ(int i, int i2, int i3, int i4) {
        if (i < 0) {
            i += i3;
            i2 += 4 - ((i3 + 4) & 7);
        }
        if (i2 < 0) {
            i2 += i4;
            i += 4 - ((i4 + 4) & 7);
        }
        this.LIZIZ.LJII(i2, i);
        return this.LIZ.get(i2, i);
    }

    public final int LIZIZ(int i, int i2, int i3, int i4) {
        int i5 = i - 2;
        int i6 = i2 - 2;
        int i7 = (LIZ(i5, i6, i3, i4) ? 1 : 0) << 1;
        int i8 = i2 - 1;
        if (LIZ(i5, i8, i3, i4)) {
            i7 |= 1;
        }
        int i9 = i7 << 1;
        int i10 = i - 1;
        if (LIZ(i10, i6, i3, i4)) {
            i9 |= 1;
        }
        int i11 = i9 << 1;
        if (LIZ(i10, i8, i3, i4)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (LIZ(i10, i2, i3, i4)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (LIZ(i, i6, i3, i4)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (LIZ(i, i8, i3, i4)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (LIZ(i, i2, i3, i4)) {
            return i15 | 1;
        }
        return i15;
    }
}
