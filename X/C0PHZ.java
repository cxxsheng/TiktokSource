package X;

import android.graphics.Matrix;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PHZ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PHZ {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[3];
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }
}
