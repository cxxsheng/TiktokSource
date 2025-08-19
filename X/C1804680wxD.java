package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804680wxD {
    public static final C1804700wxF LIZ = new AbstractC1804690wxE<Matrix>() { // from class: X.0wxF
        @Override // X.AbstractC1804690wxE
        public final Matrix LIZ() {
            return new Matrix();
        }

        @Override // X.AbstractC1804690wxE
        public final Matrix LIZIZ(Matrix matrix) {
            Matrix matrix2 = matrix;
            if (matrix2 == null) {
                return new Matrix();
            }
            matrix2.reset();
            return matrix2;
        }
    };
    public static final C1804710wxG LIZIZ = new AbstractC1804690wxE<RectF>() { // from class: X.0wxG
        @Override // X.AbstractC1804690wxE
        public final RectF LIZ() {
            return new RectF();
        }

        @Override // X.AbstractC1804690wxE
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
        C1804700wxF c1804700wxF = LIZ;
        if (((LinkedList) c1804700wxF.LIZIZ).size() < c1804700wxF.LIZ) {
            ((LinkedList) c1804700wxF.LIZIZ).offer(matrix);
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

    public static void LJ(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        C1804710wxG c1804710wxG = LIZIZ;
        if (((LinkedList) c1804710wxG.LIZIZ).size() < c1804710wxG.LIZ) {
            ((LinkedList) c1804710wxG.LIZIZ).offer(rectF);
        }
    }

    public static RectF LJFF(float f, float f2) {
        RectF rectFLIZJ = LIZIZ.LIZJ();
        Intrinsics.checkNotNull(rectFLIZJ);
        RectF rectF = rectFLIZJ;
        rectF.set(0.0f, 0.0f, f, f2);
        return rectF;
    }
}
