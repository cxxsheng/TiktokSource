package X;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* renamed from: X.0wI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779210wI8 {
    public final BitMatrix LIZ;
    public final C1779270wIE LIZIZ;

    public C1779210wI8(BitMatrix bitMatrix) {
        this.LIZ = bitMatrix;
        this.LIZIZ = new C1779270wIE(bitMatrix);
    }

    public final boolean LIZ(ResultPoint resultPoint) {
        if (resultPoint.getX() >= 0.0f && resultPoint.getX() < this.LIZ.getWidth() && resultPoint.getY() > 0.0f && resultPoint.getY() < this.LIZ.getHeight()) {
            return true;
        }
        return false;
    }

    public final int LIZLLL(ResultPoint resultPoint, ResultPoint resultPoint2) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int x = (int) resultPoint.getX();
        int y = (int) resultPoint.getY();
        int x2 = (int) resultPoint2.getX();
        int y2 = (int) resultPoint2.getY();
        int i6 = 0;
        int i7 = 1;
        if (Math.abs(y2 - y) > Math.abs(x2 - x)) {
            z = true;
            y = x;
            x = y;
            y2 = x2;
            x2 = y2;
        } else {
            z = false;
        }
        int iAbs = Math.abs(x2 - x);
        int iAbs2 = Math.abs(y2 - y);
        int i8 = (-iAbs) / 2;
        if (y < y2) {
            i = 1;
        } else {
            i = -1;
        }
        if (x >= x2) {
            i7 = -1;
        }
        BitMatrix bitMatrix = this.LIZ;
        if (z) {
            i2 = y;
            i3 = x;
        } else {
            i2 = x;
            i3 = y;
        }
        boolean z2 = bitMatrix.get(i2, i3);
        while (x != x2) {
            BitMatrix bitMatrix2 = this.LIZ;
            if (z) {
                i4 = y;
                i5 = x;
            } else {
                i4 = x;
                i5 = y;
            }
            boolean z3 = bitMatrix2.get(i4, i5);
            if (z3 != z2) {
                i6++;
                z2 = z3;
            }
            i8 += iAbs2;
            if (i8 > 0) {
                if (y == y2) {
                    break;
                }
                y += i;
                i8 -= iAbs;
            }
            x += i7;
        }
        return i6;
    }

    public static ResultPoint LIZIZ(ResultPoint resultPoint, float f, float f2) {
        float f3;
        float f4;
        float x = resultPoint.getX();
        float y = resultPoint.getY();
        if (x < f) {
            f3 = x - 1.0f;
        } else {
            f3 = x + 1.0f;
        }
        if (y < f2) {
            f4 = y - 1.0f;
        } else {
            f4 = y + 1.0f;
        }
        return new ResultPoint(f3, f4);
    }

    public static ResultPoint LIZJ(ResultPoint resultPoint, ResultPoint resultPoint2, int i) {
        float f = i + 1;
        return new ResultPoint(resultPoint.getX() + ((resultPoint2.getX() - resultPoint.getX()) / f), resultPoint.getY() + ((resultPoint2.getY() - resultPoint.getY()) / f));
    }
}
