package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s3M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616290s3M {
    public static final /* synthetic */ int LIZ = 0;

    public static Animator LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ManyAnimator.Companion.getClass();
        ValueAnimator valueAnimatorLIZIZ = C1610470rty.LIZIZ(view, "alpha", 0.0f, 1.0f);
        valueAnimatorLIZIZ.setDuration(500L);
        valueAnimatorLIZIZ.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.83f, 0.83f));
        valueAnimatorLIZIZ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0s3s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        return valueAnimatorLIZIZ;
    }

    public static Animator LIZJ(View view, String propertyName) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        ManyAnimator.Companion.getClass();
        ValueAnimator valueAnimatorLIZIZ = C1610470rty.LIZIZ(view, propertyName, 0.8f, 1.0f);
        valueAnimatorLIZIZ.setDuration(500L);
        valueAnimatorLIZIZ.setInterpolator(PathInterpolatorCompat.create(0.22f, 1.0f, 0.36f, 1.0f));
        return valueAnimatorLIZIZ;
    }

    public static Animator LJ(View view, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        ManyAnimator.Companion.getClass();
        ValueAnimator valueAnimatorLIZIZ = C1610470rty.LIZIZ(view, "translationY", f, f2);
        valueAnimatorLIZIZ.setDuration(300L);
        valueAnimatorLIZIZ.setInterpolator(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f));
        valueAnimatorLIZIZ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0s3u
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        return valueAnimatorLIZIZ;
    }

    public static Animator LIZLLL(View view, float f, float f2, long j, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(view, "view");
        ManyAnimator.Companion.getClass();
        ValueAnimator valueAnimatorLIZIZ = C1610470rty.LIZIZ(view, "translationX", f, f2);
        valueAnimatorLIZIZ.setDuration(j);
        valueAnimatorLIZIZ.setInterpolator(PathInterpolatorCompat.create(f3, f4, f5, 1.0f));
        valueAnimatorLIZIZ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0s3t
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        return valueAnimatorLIZIZ;
    }

    public static Animator LIZIZ(View view, String propertyName, float f, float f2, long j, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        ManyAnimator.Companion.getClass();
        ValueAnimator valueAnimatorLIZIZ = C1610470rty.LIZIZ(view, propertyName, f, f2);
        valueAnimatorLIZIZ.setDuration(j);
        valueAnimatorLIZIZ.setInterpolator(PathInterpolatorCompat.create(f3, f4, f5, f6));
        return valueAnimatorLIZIZ;
    }
}
