package X;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* renamed from: X.0wIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779480wIZ {
    public final BitMatrix LIZ;
    public final ResultPoint LIZIZ;
    public final ResultPoint LIZJ;
    public final ResultPoint LIZLLL;
    public final ResultPoint LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public C1779480wIZ(C1779480wIZ c1779480wIZ) {
        this.LIZ = c1779480wIZ.LIZ;
        this.LIZIZ = c1779480wIZ.LIZIZ;
        this.LIZJ = c1779480wIZ.LIZJ;
        this.LIZLLL = c1779480wIZ.LIZLLL;
        this.LJ = c1779480wIZ.LJ;
        this.LJFF = c1779480wIZ.LJFF;
        this.LJI = c1779480wIZ.LJI;
        this.LJII = c1779480wIZ.LJII;
        this.LJIIIIZZ = c1779480wIZ.LJIIIIZZ;
    }

    public C1779480wIZ(BitMatrix bitMatrix, ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3, ResultPoint resultPoint4) throws NotFoundException {
        boolean z;
        if (resultPoint != null && resultPoint2 != null) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = resultPoint3 == null || resultPoint4 == null;
        if (z) {
            if (!z2) {
                resultPoint = new ResultPoint(0.0f, resultPoint3.getY());
                resultPoint2 = new ResultPoint(0.0f, resultPoint4.getY());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (z2) {
            resultPoint3 = new ResultPoint(bitMatrix.getWidth() - 1, resultPoint.getY());
            resultPoint4 = new ResultPoint(bitMatrix.getWidth() - 1, resultPoint2.getY());
        }
        this.LIZ = bitMatrix;
        this.LIZIZ = resultPoint;
        this.LIZJ = resultPoint2;
        this.LIZLLL = resultPoint3;
        this.LJ = resultPoint4;
        this.LJFF = (int) Math.min(resultPoint.getX(), resultPoint2.getX());
        this.LJI = (int) Math.max(resultPoint3.getX(), resultPoint4.getX());
        this.LJII = (int) Math.min(resultPoint.getY(), resultPoint3.getY());
        this.LJIIIIZZ = (int) Math.max(resultPoint2.getY(), resultPoint4.getY());
    }
}
