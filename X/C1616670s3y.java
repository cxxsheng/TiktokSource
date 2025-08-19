package X;

import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0s3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616670s3y implements InterfaceC905110ZVy {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final DataCenter LIZJ;
    public AnimatorSet LIZLLL;
    public AnimatorSet LJ;
    public final PropertyOwner<Unit> LJFF;
    public final PropertyOwner LJI;
    public final PropertyOwner<Unit> LJII;
    public final PropertyOwner LJIIIIZZ;
    public final PropertyOwner<Unit> LJIIIZ;
    public final PropertyOwner LJIIJ;
    public final PropertyOwner<Unit> LJIIJJI;
    public final PropertyOwner LJIIL;

    @Override // X.InterfaceC905110ZVy
    public final PropertyOwner LIZ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC905110ZVy
    public final PropertyOwner LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC905110ZVy
    public final PropertyOwner LIZJ() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC905110ZVy
    public final PropertyOwner LIZLLL() {
        return this.LJI;
    }

    @Override // X.InterfaceC905110ZVy
    public final void cancel() {
        AnimatorSet animatorSet = this.LIZLLL;
        if (animatorSet != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.LJ;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
    }

    @Override // X.InterfaceC905110ZVy
    public final void hide() {
        int i;
        AnimatorSet animatorSet = this.LJ;
        if (animatorSet != null && animatorSet.isRunning()) {
            return;
        }
        int measuredHeight = this.LIZ.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
        if (layoutParams != null) {
            i = layoutParams.height;
        } else {
            i = 0;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Math.max(measuredHeight, i) * 1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 203));
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.LIZ, PropertyValuesHolder.ofKeyframe(View.ALPHA, Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.8f, 0.75f), Keyframe.ofFloat(1.0f, 0.0f)));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        AnimatorSet animatorSet2 = this.LJ;
        if (animatorSet2 != null) {
            animatorSet2.end();
        }
        AnimatorSet animatorSet3 = this.LJ;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.setDuration(400L);
        animatorSet4.setInterpolator(new LinearInterpolator());
        TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.0s3z
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ.setAlpha(1.0f);
                this.a.LJIIIZ.LIZJ(Unit.INSTANCE);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ.clearAnimation();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a.LIZ);
                this.a.LIZ.getLayoutParams().height = -2;
                this.a.LIZ.setVisibility(8);
                this.a.LJIIJJI.LIZJ(Unit.INSTANCE);
            }
        });
        animatorSet4.playTogether(valueAnimatorOfFloat, objectAnimatorOfPropertyValuesHolder);
        this.LJ = animatorSet4;
        animatorSet4.start();
    }

    @Override // X.InterfaceC905110ZVy
    public final void show() {
        AnimatorSet animatorSet = this.LIZLLL;
        if (animatorSet != null && animatorSet.isRunning()) {
            return;
        }
        this.LIZ.setVisibility(4);
        this.LIZ.getLayoutParams().height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
        this.LIZ.addView(this.LIZIZ);
        this.LIZ.clearAnimation();
        AnimatorSet animatorSet2 = this.LIZLLL;
        if (animatorSet2 != null) {
            animatorSet2.end();
        }
        AnimatorSet animatorSet3 = this.LIZLLL;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.LIZ, PropertyValuesHolder.ofKeyframe(View.ALPHA, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.8f, 0.25f), Keyframe.ofFloat(1.0f, 1.0f)));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.setDuration(400L);
        animatorSet4.setInterpolator(new LinearInterpolator());
        TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.0s40
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJII.LIZJ(Unit.INSTANCE);
                this.a.LIZJ.lambda$put$1("cmd_scroll_public_screen_msg_to_last", Boolean.TRUE);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ.setAlpha(0.0f);
                this.a.LIZ.setVisibility(0);
                this.a.LJFF.LIZJ(Unit.INSTANCE);
            }
        });
        animatorSet4.playTogether(objectAnimatorOfPropertyValuesHolder);
        this.LIZLLL = animatorSet4;
        animatorSet4.start();
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 1.0f);
        scaleAnimation.setInterpolator(new LinearInterpolator());
        scaleAnimation.setDuration(400L);
        this.LIZ.startAnimation(scaleAnimation);
    }

    public C1616670s3y(ViewGroup widgetContainer, ViewGroup feedbackPage, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(widgetContainer, "widgetContainer");
        Intrinsics.checkNotNullParameter(feedbackPage, "feedbackPage");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = widgetContainer;
        this.LIZIZ = feedbackPage;
        this.LIZJ = dataCenter;
        Unit unit = Unit.INSTANCE;
        PropertyOwner<Unit> propertyOwner = new PropertyOwner<>(unit);
        this.LJFF = propertyOwner;
        this.LJI = propertyOwner;
        PropertyOwner<Unit> propertyOwner2 = new PropertyOwner<>(unit);
        this.LJII = propertyOwner2;
        this.LJIIIIZZ = propertyOwner2;
        PropertyOwner<Unit> propertyOwner3 = new PropertyOwner<>(unit);
        this.LJIIIZ = propertyOwner3;
        this.LJIIJ = propertyOwner3;
        PropertyOwner<Unit> propertyOwner4 = new PropertyOwner<>(unit);
        this.LJIIJJI = propertyOwner4;
        this.LJIIL = propertyOwner4;
    }
}
