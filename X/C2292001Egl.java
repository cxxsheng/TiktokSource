package X;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* renamed from: X.1Egl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2292001Egl {
    public static Interpolator LIZJ(Path path) {
        return new PathInterpolator(path);
    }

    public static Interpolator LIZ(float f, float f2) {
        return new PathInterpolator(f, f2);
    }

    public static Interpolator LIZIZ(float f, float f2, float f3, float f4) {
        return new PathInterpolator(f, f2, f3, f4);
    }
}
