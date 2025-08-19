package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import kotlin.TuplesKt;

/* renamed from: X.08Im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2136508Im {
    public static final /* synthetic */ int LIZ = 0;

    public static Animator LIZ(Integer num, boolean z, View view) {
        int height;
        if (num != null) {
            if (num.intValue() == 0) {
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    if (view != null) {
                        view.setPivotX(0.0f);
                        view.setPivotY(C2136608In.LIZ(view) * 0.8f);
                    }
                    animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f));
                    animatorSet.setDuration(360L);
                    return animatorSet;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                if (view != null) {
                    view.setPivotX(0.0f);
                    view.setPivotY(C2136608In.LIZ(view) * 0.8f);
                }
                animatorSet2.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f));
                animatorSet2.setDuration(440L);
                return animatorSet2;
            }
            if (num.intValue() == 1) {
                Float fValueOf = Float.valueOf(0.0f);
                if (view != null) {
                    view.setPivotX(0.0f);
                    if (view.getHeight() == 0) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams != null) {
                            height = layoutParams.height;
                        } else {
                            height = 0;
                        }
                    } else {
                        height = view.getHeight();
                    }
                    view.setPivotY(height);
                }
                if (z) {
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.05f, 1.0f);
                    objectAnimatorOfFloat.setDuration(250L);
                    animatorSet3.playTogether(C08IH.LIZ(view, 250L, TuplesKt.to(fValueOf, Float.valueOf(1.03f)), 140L, TuplesKt.to(Float.valueOf(1.03f), Float.valueOf(1.0f))), objectAnimatorOfFloat);
                    animatorSet3.setInterpolator(new AccelerateInterpolator());
                    return animatorSet3;
                }
                Animator animatorLIZ = C08IH.LIZ(view, 120L, TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(1.03f)), 160L, TuplesKt.to(Float.valueOf(1.03f), fValueOf));
                animatorLIZ.setInterpolator(new AccelerateInterpolator());
                return animatorLIZ;
            }
            return null;
        }
        return null;
    }
}
