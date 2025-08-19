package X;

import android.animation.Animator;
import android.view.View;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.BaseValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* renamed from: X.0lLO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358390lLO extends AbstractC1358400lLP {
    public BaseValueAnimator LJFF;

    public C1358390lLO() {
        this.LJ = true;
    }

    public final Animator LIZIZ() {
        final BaseValueAnimator baseValueAnimator = this.LJFF;
        if (baseValueAnimator != null) {
            View view = this.LIZLLL;
            if (view != null) {
                baseValueAnimator.LIZIZ.setTarget(view);
                baseValueAnimator.LIZJ = view;
            }
            Long l = this.LIZ;
            if (l != null) {
                baseValueAnimator.LIZIZ.setDuration(l.longValue());
            }
            Function1<? super Animator, Unit> function1 = this.LIZIZ;
            if (function1 != null) {
                TimonTransmit.android_animation_Animator_addListener(baseValueAnimator.LIZIZ, new Animator.AnimatorListener() { // from class: X.0lI5
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        baseValueAnimator.LJII.invoke(animator);
                    }
                });
                baseValueAnimator.LJII = function1;
            }
            Function1<? super Animator, Unit> function12 = this.LIZJ;
            if (function12 != null) {
                TimonTransmit.android_animation_Animator_addListener(baseValueAnimator.LIZIZ, new Animator.AnimatorListener() { // from class: X.0lI6
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        baseValueAnimator.LJIIIIZZ.invoke(animator);
                    }
                });
                baseValueAnimator.LJIIIIZZ = function12;
            }
            boolean z = baseValueAnimator instanceof C1358380lLN;
            return baseValueAnimator.LIZIZ;
        }
        return null;
    }

    public final void LIZJ(long j) {
        this.LIZ = Long.valueOf(j);
    }
}
