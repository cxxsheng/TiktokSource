package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.LinkedList;

/* renamed from: X.1APO, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1APO {
    public static final C1APM LIZ = new C1APL<Matrix>() { // from class: X.1APM
        @Override // X.C1APL
        public final Matrix LIZ() {
            return new Matrix();
        }

        @Override // X.C1APL
        public final Matrix LIZIZ(Matrix matrix) {
            Matrix matrix2 = matrix;
            if (matrix2 == null) {
                return new Matrix();
            }
            matrix2.reset();
            return matrix2;
        }
    };
    public static final C1APN LIZIZ = new C1APL<RectF>() { // from class: X.1APN
        @Override // X.C1APL
        public final RectF LIZ() {
            return new RectF();
        }

        @Override // X.C1APL
        public final RectF LIZIZ(RectF rectF) {
            RectF rectF2 = rectF;
            if (rectF2 == null) {
                return new RectF();
            }
            rectF2.setEmpty();
            return rectF2;
        }
    };

    public static Matrix LIZJ() {
        return LIZ.LIZJ();
    }

    public static Matrix LIZLLL(Matrix matrix) {
        Matrix matrixLIZJ = LIZ.LIZJ();
        if (matrix != null) {
            matrixLIZJ.set(matrix);
        }
        return matrixLIZJ;
    }

    public static float[] LIZ(Matrix matrix) {
        if (matrix != null) {
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            return new float[]{fArr[0], fArr[4]};
        }
        return new float[2];
    }

    public static void LIZIZ(Matrix matrix) {
        C1APM c1apm = LIZ;
        if (matrix != null) {
            if (((LinkedList) c1apm.LIZIZ).size() < c1apm.LIZ) {
                ((LinkedList) c1apm.LIZIZ).offer(matrix);
                return;
            }
            return;
        }
        c1apm.getClass();
    }

    public static void LJ(RectF rectF) {
        C1APN c1apn = LIZIZ;
        if (((LinkedList) c1apn.LIZIZ).size() < c1apn.LIZ) {
            ((LinkedList) c1apn.LIZIZ).offer(rectF);
        }
    }

    public static RectF LJFF(float f, float f2) {
        RectF rectFLIZJ = LIZIZ.LIZJ();
        rectFLIZJ.set(0.0f, 0.0f, f, f2);
        return rectFLIZJ;
    }
}
