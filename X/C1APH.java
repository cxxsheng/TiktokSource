package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.LinkedList;

/* renamed from: X.1APH, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1APH {
    public static final C1APF LIZ = new C1APE<Matrix>() { // from class: X.1APF
        @Override // X.C1APE
        public final Matrix LIZ() {
            return new Matrix();
        }

        @Override // X.C1APE
        public final Matrix LIZIZ(Matrix matrix) {
            Matrix matrix2 = matrix;
            if (matrix2 == null) {
                return new Matrix();
            }
            matrix2.reset();
            return matrix2;
        }
    };
    public static final C1APG LIZIZ = new C1APE<RectF>() { // from class: X.1APG
        @Override // X.C1APE
        public final RectF LIZ() {
            return new RectF();
        }

        @Override // X.C1APE
        public final RectF LIZIZ(RectF rectF) {
            RectF rectF2 = rectF;
            if (rectF2 == null) {
                return new RectF();
            }
            rectF2.setEmpty();
            return rectF2;
        }
    };

    public static Matrix LIZLLL() {
        return LIZ.LIZJ();
    }

    public static RectF LJI() {
        return LIZIZ.LIZJ();
    }

    public static Matrix LJ(Matrix matrix) {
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

    public static void LIZJ(Matrix matrix) {
        C1APF c1apf = LIZ;
        if (matrix != null) {
            if (((LinkedList) c1apf.LIZIZ).size() < c1apf.LIZ) {
                ((LinkedList) c1apf.LIZIZ).offer(matrix);
                return;
            }
            return;
        }
        c1apf.getClass();
    }

    public static void LJFF(RectF rectF) {
        C1APG c1apg = LIZIZ;
        if (rectF != null) {
            if (((LinkedList) c1apg.LIZIZ).size() < c1apg.LIZ) {
                ((LinkedList) c1apg.LIZIZ).offer(rectF);
                return;
            }
            return;
        }
        c1apg.getClass();
    }

    public static RectF LJII(float f, float f2) {
        RectF rectFLIZJ = LIZIZ.LIZJ();
        rectFLIZJ.set(0.0f, 0.0f, f, f2);
        return rectFLIZJ;
    }

    public static void LIZIZ(Matrix matrix, RectF rectF, RectF rectF2) {
        float fWidth;
        float fHeight;
        float fWidth2 = 0.0f;
        if (rectF.width() * rectF2.height() > rectF2.width() * rectF.height()) {
            fWidth = rectF2.height() / rectF.height();
            fWidth2 = (rectF2.width() - (rectF.width() * fWidth)) * 0.5f;
            fHeight = 0.0f;
        } else {
            fWidth = rectF2.width() / rectF.width();
            fHeight = (rectF2.height() - (rectF.height() * fWidth)) * 0.5f;
        }
        matrix.setScale(fWidth, fWidth);
        matrix.postTranslate(fWidth2, fHeight);
    }
}
