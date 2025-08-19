package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;

/* renamed from: X.08JN, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08JN {
    public static AnimatorSet LIZ;
    public static AnimatorSet LIZIZ;

    public static Animator LIZ(View view, float f, float f2, long j, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f, f2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", f, f2);
            if (z) {
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat2.setRepeatCount(-1);
                objectAnimatorOfFloat2.setRepeatMode(2);
            }
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(j);
        }
        return animatorSet;
    }
}
