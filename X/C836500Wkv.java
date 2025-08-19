package X;

import android.graphics.Path;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836500Wkv {
    public static final /* synthetic */ int LIZ = 0;

    public static double LIZ(float f, float f2, float f3, float f4) {
        double dAtan;
        float f5 = f3 - f;
        float f6 = f4 - f2;
        if (Float.compare(f5, 0.0f) != 0) {
            dAtan = Math.atan(Math.abs(f6 / f5));
            if (Float.compare(f5, 0.0f) == 1) {
                if (Float.compare(f6, 0.0f) != 1 && Float.compare(f6, 0.0f) != 0) {
                    dAtan = 6.283185307179586d - dAtan;
                }
            } else {
                dAtan = (Float.compare(f6, 0.0f) == 1 || Float.compare(f6, 0.0f) == 0) ? 3.141592653589793d - dAtan : dAtan + 3.141592653589793d;
            }
        } else {
            dAtan = 1.5707963267948966d;
            if (Float.compare(f6, 0.0f) != 1) {
                dAtan = 1.5707963267948966d * (-1);
            }
        }
        return Math.toDegrees(dAtan);
    }

    public static float[] LIZIZ(float f, float f2, float f3, float f4, float f5) {
        double dLIZ = LIZ(f2, f3, f4, f5);
        double d = f;
        return new float[]{(float) (f4 - (Math.cos(Math.toRadians(dLIZ)) * d)), (float) (f5 - (d * Math.sin(Math.toRadians(dLIZ))))};
    }

    public static void LIZJ(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        Intrinsics.checkNotNullParameter(path, "path");
        float[] fArrLIZIZ = LIZIZ(f, f3, f4, f5, f6);
        path.lineTo(fArrLIZIZ[0], fArrLIZIZ[1]);
        double dLIZ = LIZ(f5, f6, f7, f8);
        double d = f2;
        path.cubicTo(fArrLIZIZ[0], fArrLIZIZ[1], f5, f6, (float) (f5 + (Math.cos(Math.toRadians(dLIZ)) * d)), (float) (f6 + (d * Math.sin(Math.toRadians(dLIZ)))));
    }
}
