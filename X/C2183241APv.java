package X;

import android.graphics.Matrix;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1APv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183241APv {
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
