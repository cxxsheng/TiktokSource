package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ZW, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03ZW {
    public static final void LJFF(final View outView, final Function0 endAction) {
        Intrinsics.checkNotNullParameter(outView, "outView");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        if (outView.getHeight() == 0) {
            ALogger.i("RewardMsgContainer", "view的高度为0");
            return;
        }
        outView.clearAnimation();
        outView.animate().alpha(0.0f).translationYBy(outView.getHeight() / 4).setDuration(250L).setListener(new AnimatorListenerAdapter() { // from class: X.03YT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                outView.setVisibility(8);
                endAction.invoke();
            }
        });
    }

    public static final void LJ(final View inView, final Function0 endAction) {
        Intrinsics.checkNotNullParameter(inView, "inView");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        if (inView.getHeight() == 0) {
            ALogger.i("RewardMsgContainer", "view的高度为0");
            return;
        }
        inView.clearAnimation();
        inView.setAlpha(0.0f);
        inView.setVisibility(0);
        float height = inView.getHeight() / 4;
        inView.setTranslationY(-height);
        inView.animate().alpha(1.0f).translationYBy(height).setDuration(250L).setListener(new AnimatorListenerAdapter() { // from class: X.03YV
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                inView.setVisibility(0);
                endAction.invoke();
            }
        });
    }

    public static final void LIZ(View inView, long j, float f, final Function0<Unit> endAction) {
        Intrinsics.checkNotNullParameter(inView, "inView");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        inView.setAlpha(f);
        inView.setVisibility(0);
        inView.clearAnimation();
        inView.animate().alpha(1.0f).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: X.03ZV
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                endAction.invoke();
            }
        });
    }

    public static final void LIZJ(final View outView, long j, float f, final Function0<Unit> endAction) {
        Intrinsics.checkNotNullParameter(outView, "outView");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        outView.clearAnimation();
        outView.animate().alpha(f).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: X.03YU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                outView.setVisibility(8);
                endAction.invoke();
            }
        });
    }
}
