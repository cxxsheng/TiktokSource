package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03jJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C965803jJ {
    @JvmStatic
    public static final AnimatorSet LIZ(View target, float f, float f2, float f3, float f4, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "scaleX", 0.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleY", 0.5f, 1.0f);
        animatorSet.setDuration(550L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(target, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(400L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(target, "translationX", f, f3);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(target, "translationY", f2, f4);
        animatorSet2.setDuration(800L);
        animatorSet2.setStartDelay(200L);
        animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        AnimatorSet animatorSet3 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(target, "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(target, "scaleY", 1.0f, 0.0f);
        animatorSet3.setDuration(300L);
        animatorSet3.setStartDelay(700L);
        animatorSet3.playTogether(objectAnimatorOfFloat6, objectAnimatorOfFloat7);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.setStartDelay((i * 200) + PageSessionHandleDelay.DEFAULT);
        animatorSet4.playTogether(animatorSet, objectAnimatorOfFloat3, animatorSet2, animatorSet3);
        return animatorSet4;
    }
}
