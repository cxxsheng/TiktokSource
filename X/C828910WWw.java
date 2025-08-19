package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import com.ss.android.ugc.aweme.profile.ui.ProfileBottomTipView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828910WWw {
    public static final void LIZ(ProfileBottomTipView profileBottomTipView) {
        Intrinsics.checkNotNullParameter(profileBottomTipView, "<this>");
        profileBottomTipView.setVisibility(0);
        InterpolatorC699100RNp interpolatorC699100RNp = new InterpolatorC699100RNp(0.0f, 0.0f, 0.4f, 1.0f);
        InterpolatorC699100RNp interpolatorC699100RNp2 = new InterpolatorC699100RNp(0.0f, 0.0f, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(profileBottomTipView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(210L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC699100RNp);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(profileBottomTipView, "scaleX", 0.8f, 1.0f);
        objectAnimatorOfFloat2.setDuration(420L);
        objectAnimatorOfFloat2.setInterpolator(interpolatorC699100RNp2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(profileBottomTipView, "scaleY", 0.8f, 1.0f);
        objectAnimatorOfFloat3.setDuration(420L);
        objectAnimatorOfFloat3.setInterpolator(interpolatorC699100RNp2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
    }

    public static final void LIZIZ(final ProfileBottomTipView profileBottomTipView) {
        Intrinsics.checkNotNullParameter(profileBottomTipView, "<this>");
        profileBottomTipView.setVisibility(8);
        InterpolatorC699100RNp interpolatorC699100RNp = new InterpolatorC699100RNp(0.3f, 0.0f, 0.9f, 0.6f);
        InterpolatorC699100RNp interpolatorC699100RNp2 = new InterpolatorC699100RNp(0.3f, 0.0f, 0.9f, 0.6f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(profileBottomTipView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(120L);
        objectAnimatorOfFloat.setInterpolator(interpolatorC699100RNp);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(profileBottomTipView, "scaleX", 0.8f, 1.0f);
        objectAnimatorOfFloat2.setDuration(120L);
        objectAnimatorOfFloat2.setInterpolator(interpolatorC699100RNp2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(profileBottomTipView, "scaleY", 0.8f, 1.0f);
        objectAnimatorOfFloat3.setDuration(120L);
        objectAnimatorOfFloat3.setInterpolator(interpolatorC699100RNp2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0WRL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                profileBottomTipView.setVisibility(8);
            }
        });
        animatorSet.start();
    }
}
