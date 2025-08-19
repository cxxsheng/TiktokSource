package X;

import android.view.animation.Animation;

/* renamed from: X.1EUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class AnimationAnimationListenerC2286361EUl implements Animation.AnimationListener {
    public final /* synthetic */ Animation.AnimationListener a;
    public final /* synthetic */ AbstractC2286411EUq b;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        Animation.AnimationListener animationListener = this.a;
        if (animationListener != null) {
            animationListener.onAnimationRepeat(animation);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        Animation.AnimationListener animationListener = this.a;
        if (animationListener != null) {
            animationListener.onAnimationStart(animation);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        Animation.AnimationListener animationListener = this.a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(animation);
        }
        this.b.LIZIZ(true);
    }

    public AnimationAnimationListenerC2286361EUl(AbstractC2286411EUq abstractC2286411EUq, Animation.AnimationListener animationListener) {
        this.b = abstractC2286411EUq;
        this.a = animationListener;
    }
}
