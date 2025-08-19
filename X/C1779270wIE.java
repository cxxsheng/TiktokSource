package X;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* renamed from: X.0wIE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779270wIE {
    public final BitMatrix LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0057, code lost:
    
        if (r8 < 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        if (LIZ(r9, r7, r8, true) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005f, code lost:
    
        r8 = r8 - 1;
        r1 = true;
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0064, code lost:
    
        if (r2 != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0066, code lost:
    
        r8 = r8 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.zxing.ResultPoint[] LIZIZ() throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1779270wIE.LIZIZ():com.google.zxing.ResultPoint[]");
    }

    public C1779270wIE(BitMatrix bitMatrix) {
        this(bitMatrix, 10, bitMatrix.getWidth() / 2, bitMatrix.getHeight() / 2);
    }

    public C1779270wIE(BitMatrix bitMatrix, int i, int i2, int i3) throws NotFoundException {
        this.LIZ = bitMatrix;
        int height = bitMatrix.getHeight();
        this.LIZIZ = height;
        int width = bitMatrix.getWidth();
        this.LIZJ = width;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.LIZLLL = i5;
        int i6 = i2 + i4;
        this.LJ = i6;
        int i7 = i3 - i4;
        this.LJI = i7;
        int i8 = i3 + i4;
        this.LJFF = i8;
        if (i7 >= 0 && i5 >= 0 && i8 < height && i6 < width) {
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public final boolean LIZ(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.LIZ.get(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.LIZ.get(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    public final ResultPoint LIZJ(float f, float f2, float f3, float f4) {
        double d = f - f3;
        double d2 = f2 - f4;
        int iLIZ = C1779340wIL.LIZ((float) Math.sqrt((d * d) + (d2 * d2)));
        float f5 = iLIZ;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < iLIZ; i++) {
            float f8 = i;
            int iLIZ2 = C1779340wIL.LIZ((f8 * f6) + f);
            int iLIZ3 = C1779340wIL.LIZ((f8 * f7) + f2);
            if (this.LIZ.get(iLIZ2, iLIZ3)) {
                return new ResultPoint(iLIZ2, iLIZ3);
            }
        }
        return null;
    }
}
