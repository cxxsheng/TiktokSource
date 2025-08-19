package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g07, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153000g07 {
    public final View LIZ;
    public final View LIZIZ;

    public final Animator LIZ() {
        View view = this.LIZ;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", view.getAlpha(), 1.0f);
        Intrinsics.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "ObjectAnimator.ofFloat(t…, targetView.alpha, 1.0f)");
        return objectAnimatorOfFloat;
    }

    public final Animator LIZIZ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ, "alpha", 1.0f, 0.0f);
        Intrinsics.checkExpressionValueIsNotNull(objectAnimatorOfFloat, "ObjectAnimator.ofFloat(t…iew, \"alpha\", 1.0f, 0.0f)");
        return objectAnimatorOfFloat;
    }

    public C1153000g07(View view) {
        this.LIZIZ = view;
        this.LIZ = view;
    }
}
