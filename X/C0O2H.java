package X;

import android.animation.Animator;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O2H, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O2H {
    public static final C0O2H LIZ = new C0O2H();

    public static void LIZ(FragmentActivity activity, View view, View view2, final Animator.AnimatorListener animatorListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0O2J.LIZ.getClass();
        Integer num = C0O2J.LJ;
        Integer num2 = C0O2J.LJFF;
        Integer num3 = C0O2J.LIZJ;
        Integer num4 = C0O2J.LIZLLL;
        long j = C0O2J.LJI;
        if (num != null && num2 != null && num3 != null && num4 != null && view != null) {
            int screenHeight = ScreenUtils.getScreenHeight(activity);
            int screenWidth = ScreenUtils.getScreenWidth(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(Math.min(num.intValue(), screenWidth) / Math.max(view.getMeasuredWidth(), 1));
            view.setScaleY(Math.min(num2.intValue(), screenHeight) / Math.max(view.getMeasuredHeight(), 1));
            view.setTranslationX(num3.intValue() - r4[0]);
            view.setTranslationY(num4.intValue() - r4[1]);
            view.animate().translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(j).setListener(new Animator.AnimatorListener() { // from class: X.0Wtb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationCancel(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationEnd(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationRepeat(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationStart(animation);
                    }
                }
            }).start();
            if (view2 != null) {
                view2.setVisibility(0);
                view2.setAlpha(0.0f);
                long j2 = j / 2;
                view2.animate().alpha(1.0f).setDuration(j2).setStartDelay(j2).start();
            }
        }
    }
}
