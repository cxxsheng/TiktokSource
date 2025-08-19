package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.LinkedList;

/* renamed from: X.1APV, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1APV {
    public static final C1APT LIZ = new C1APS<Matrix>() { // from class: X.1APT
        @Override // X.C1APS
        public final Matrix LIZ() {
            return new Matrix();
        }

        @Override // X.C1APS
        public final Matrix LIZIZ(Matrix matrix) {
            Matrix matrix2 = matrix;
            if (matrix2 == null) {
                return new Matrix();
            }
            matrix2.reset();
            return matrix2;
        }
    };
    public static final C1APU LIZIZ = new C1APS<RectF>() { // from class: X.1APU
        @Override // X.C1APS
        public final RectF LIZ() {
            return new RectF();
        }

        @Override // X.C1APS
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
        C1APT c1apt = LIZ;
        if (matrix != null) {
            if (((LinkedList) c1apt.LIZIZ).size() < c1apt.LIZ) {
                ((LinkedList) c1apt.LIZIZ).offer(matrix);
                return;
            }
            return;
        }
        c1apt.getClass();
    }

    public static void LJ(RectF rectF) {
        C1APU c1apu = LIZIZ;
        if (rectF != null) {
            if (((LinkedList) c1apu.LIZIZ).size() < c1apu.LIZ) {
                ((LinkedList) c1apu.LIZIZ).offer(rectF);
                return;
            }
            return;
        }
        c1apu.getClass();
    }

    public static RectF LJFF(float f, float f2) {
        RectF rectFLIZJ = LIZIZ.LIZJ();
        rectFLIZJ.set(0.0f, 0.0f, f, f2);
        return rectFLIZJ;
    }
}
