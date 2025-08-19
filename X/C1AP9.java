package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.LinkedList;

/* renamed from: X.1AP9, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AP9 {
    public static final C1APB LIZ = new C1AP8<Matrix>() { // from class: X.1APB
        @Override // X.C1AP8
        public final Matrix LIZ() {
            return new Matrix();
        }

        @Override // X.C1AP8
        public final Matrix LIZIZ(Matrix matrix) {
            Matrix matrix2 = matrix;
            if (matrix2 == null) {
                return new Matrix();
            }
            matrix2.reset();
            return matrix2;
        }
    };
    public static final C1APC LIZIZ = new C1AP8<RectF>() { // from class: X.1APC
        @Override // X.C1AP8
        public final RectF LIZ() {
            return new RectF();
        }

        @Override // X.C1AP8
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
        C1APB c1apb = LIZ;
        if (matrix != null) {
            if (((LinkedList) c1apb.LIZIZ).size() < c1apb.LIZ) {
                ((LinkedList) c1apb.LIZIZ).offer(matrix);
                return;
            }
            return;
        }
        c1apb.getClass();
    }
}
