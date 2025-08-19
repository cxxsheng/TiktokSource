package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182991AOw {
    public static final C1AP2 LIZ = new C1AP0<Matrix>() { // from class: X.1AP2
        @Override // X.C1AP0
        public final Matrix LIZ() {
            return new Matrix();
        }

        @Override // X.C1AP0
        public final Matrix LIZIZ(Matrix matrix) {
            Matrix matrix2 = matrix;
            if (matrix2 == null) {
                return new Matrix();
            }
            matrix2.reset();
            return matrix2;
        }
    };
    public static final C1AP3 LIZIZ = new C1AP0<RectF>() { // from class: X.1AP3
        @Override // X.C1AP0
        public final RectF LIZ() {
            return new RectF();
        }

        @Override // X.C1AP0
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
        Matrix matrixLIZJ = LIZ.LIZJ();
        Intrinsics.checkNotNull(matrixLIZJ);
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
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        C1AP2 c1ap2 = LIZ;
        if (((LinkedList) c1ap2.LIZIZ).size() < c1ap2.LIZ) {
            ((LinkedList) c1ap2.LIZIZ).offer(matrix);
        }
    }

    public static Matrix LIZLLL(Matrix matrix) {
        Matrix matrixLIZJ = LIZ.LIZJ();
        Intrinsics.checkNotNull(matrixLIZJ);
        Matrix matrix2 = matrixLIZJ;
        if (matrix != null) {
            matrix2.set(matrix);
        }
        return matrix2;
    }

    public static RectF LJ(float f, float f2) {
        RectF rectFLIZJ = LIZIZ.LIZJ();
        Intrinsics.checkNotNull(rectFLIZJ);
        RectF rectF = rectFLIZJ;
        rectF.set(0.0f, 0.0f, f, f2);
        return rectF;
    }
}
