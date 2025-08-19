package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import t.TimonTransmit;

/* renamed from: X.03cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C925203cl {
    public static final /* synthetic */ int LIZ = 0;

    public static AnimatorSet LIZ(View view, boolean z, long j, long j2, Animator.AnimatorListener animatorListener) {
        if (view == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        if (animatorListener != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
        }
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(j);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 0.6f, 1.0f);
            objectAnimatorOfFloat2.setInterpolator(new InterpolatorC958303i6(0.4f));
            objectAnimatorOfFloat2.setDuration(j2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 0.6f, 1.0f);
            objectAnimatorOfFloat3.setInterpolator(new InterpolatorC958303i6(0.4f));
            objectAnimatorOfFloat3.setDuration(j2);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        } else {
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat4.setDuration(j);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.6f);
            objectAnimatorOfFloat5.setDuration(j2);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.6f);
            objectAnimatorOfFloat6.setDuration(j2);
            animatorSet.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        }
        animatorSet.start();
        return animatorSet;
    }
}
