package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.Pair;

/* renamed from: X.08IH, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08IH {
    public static Animator LIZ(View view, long j, Pair pair, long j2, Pair pair2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "ScaleX", ((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
        objectAnimatorOfFloat.setDuration(j);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "ScaleY", ((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
        objectAnimatorOfFloat2.setDuration(j);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "ScaleX", ((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue());
        objectAnimatorOfFloat3.setDuration(j2);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "ScaleY", ((Number) pair2.getFirst()).floatValue(), ((Number) pair2.getSecond()).floatValue());
        objectAnimatorOfFloat4.setDuration(j2);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).before(objectAnimatorOfFloat3).before(objectAnimatorOfFloat4);
        return animatorSet;
    }
}
