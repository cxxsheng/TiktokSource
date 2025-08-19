package androidx.core.view.animation;

import X.C2292001Egl;
import android.graphics.Path;
import android.view.animation.Interpolator;

/* loaded from: classes46.dex */
public final class PathInterpolatorCompat {
    public static Interpolator create(Path path) {
        return C2292001Egl.LIZJ(path);
    }

    public static Interpolator create(float f, float f2) {
        return C2292001Egl.LIZ(f, f2);
    }

    public static Interpolator create(float f, float f2, float f3, float f4) {
        return C2292001Egl.LIZIZ(f, f2, f3, f4);
    }
}
