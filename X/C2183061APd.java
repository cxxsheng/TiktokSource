package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.LinkedList;

/* renamed from: X.1APd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2183061APd {
    public static final C2183091APg LIZ = new AbstractC2183081APf<Matrix>() { // from class: X.1APg
        @Override // X.AbstractC2183081APf
        public final Matrix LIZ() {
            return new Matrix();
        }

        @Override // X.AbstractC2183081APf
        public final Matrix LIZIZ(Matrix matrix) {
            Matrix matrix2 = matrix;
            matrix2.reset();
            return matrix2;
        }
    };
    public static final C2183101APh LIZIZ = new AbstractC2183081APf<RectF>() { // from class: X.1APh
        @Override // X.AbstractC2183081APf
        public final RectF LIZ() {
            return new RectF();
        }

        @Override // X.AbstractC2183081APf
        public final RectF LIZIZ(RectF rectF) {
            RectF rectF2 = rectF;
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
        C2183091APg c2183091APg = LIZ;
        if (matrix != null) {
            if (((LinkedList) c2183091APg.LIZIZ).size() < c2183091APg.LIZ) {
                ((LinkedList) c2183091APg.LIZIZ).offer(matrix);
                return;
            }
            return;
        }
        c2183091APg.getClass();
    }
}
