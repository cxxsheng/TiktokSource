package X;

import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fKD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127020fKD {
    public static Interpolator LIZ() {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.25f, 1.0f, 0.5f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        return interpolatorCreate;
    }

    public static Interpolator LIZIZ() {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.5f, 0.0f, 0.75f, 0.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        return interpolatorCreate;
    }
}
