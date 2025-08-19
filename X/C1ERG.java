package X;

import android.graphics.Matrix;
import android.graphics.Path;

/* renamed from: X.1ERG, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ERG {
    public final Path LIZ = new Path();
    public final float[] LIZIZ = {0.0f, 0.0f};

    public final void LIZIZ(Matrix matrix) {
        this.LIZ.transform(matrix);
        matrix.mapPoints(this.LIZIZ);
    }

    public final void LIZ(float f, float f2) {
        float[] fArr = this.LIZIZ;
        fArr[0] = fArr[0] + f;
        fArr[1] = fArr[1] + f2;
    }
}
