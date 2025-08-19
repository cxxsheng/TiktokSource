package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: X.0gel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1178200gel extends Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {
    void LJIILIIL(Animator animator, View view);

    @Override // android.animation.Animator.AnimatorListener
    void onAnimationCancel(Animator animator);

    @Override // android.animation.Animator.AnimatorListener
    void onAnimationEnd(Animator animator);

    @Override // android.animation.Animator.AnimatorListener
    void onAnimationRepeat(Animator animator);

    @Override // android.animation.Animator.AnimatorListener
    void onAnimationStart(Animator animator);

    void onAnimationUpdate(ValueAnimator valueAnimator);

    void onScroll(int i, int i2);

    void onScrollEnd();

    void onScrollStart();
}
