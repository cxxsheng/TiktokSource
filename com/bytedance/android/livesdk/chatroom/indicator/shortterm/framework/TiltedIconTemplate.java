package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import X.C0XNL;
import X.C1407305Wa;
import X.InterfaceC1627950sMA;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class TiltedIconTemplate extends C1407305Wa implements InterfaceC1627950sMA {
    public Animator f;
    public int g;
    public int h;
    public View i;

    public int getContentRightMargin() {
        return this.h;
    }

    public int getContentTopMargin() {
        return this.g;
    }

    @Override // X.InterfaceC1627950sMA
    public View getContentView() {
        return this.i;
    }

    @Override // X.InterfaceC1627950sMA
    public final View LIZ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d429c, getContentContainer(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1627950sMA
    public final void LJ() {
        Animator animator = this.f;
        if (animator == null) {
            return;
        }
        if (animator.isRunning()) {
            animator.end();
        }
        this.f = null;
    }

    @Override // X.InterfaceC1627950sMA
    public final void LIZJ() {
        Animator animator = this.f;
        if (animator != null) {
            animator.end();
            this.f = null;
        }
        View contentView = getContentView();
        if (contentView == null) {
            return;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(contentView, "rotation", Arrays.copyOf(new float[]{30.0f, 45.0f, 15.0f, 45.0f, 15.0f, 45.0f, 15.0f, 30.0f}, 8)).setDuration(700L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        ObjectAnimator objectAnimatorClone = duration.clone();
        Intrinsics.checkNotNullExpressionValue(objectAnimatorClone, "clone(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(duration);
        animatorSet.play(objectAnimatorClone).after(1000L);
        AnimatorUtilsKt.doOnEnd(animatorSet, new ALambdaS899S0100000_15(this, 381));
        animatorSet.start();
        this.f = animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TiltedIconTemplate(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1627950sMA
    public void setContentRightMargin(int i) {
        View contentView = getContentView();
        if (contentView != null) {
            LayoutParamExtensionsKt.LJIILIIL(contentView, i);
        }
        this.h = i;
    }

    @Override // X.InterfaceC1627950sMA
    public void setContentTopMargin(int i) {
        View contentView = getContentView();
        if (contentView != null) {
            LayoutParamExtensionsKt.LJIILJJIL(i, contentView);
        }
        this.g = i;
    }

    @Override // X.C1407305Wa, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ind1.sho11.fra1.TiltedIconTemplate", "com_bytedance_android_livesdk_chatroom_indicator_shortterm_framework_TiltedIconTemplate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1407305Wa, X.InterfaceC1627490sLQ, com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public final Animator getEntryAnimation(long j) {
        Animator entryAnimation = super.getEntryAnimation(j);
        View contentView = getContentView();
        if (contentView == null) {
            return entryAnimation;
        }
        contentView.setTranslationX(-35.0f);
        contentView.setTranslationY(60.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(j + 200);
        animatorSet.playTogether(ObjectAnimator.ofFloat(contentView, "translationX", contentView.getTranslationX(), 2.0f, 0.0f), ObjectAnimator.ofFloat(contentView, "translationY", contentView.getTranslationY(), -3.0f, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(entryAnimation, animatorSet);
        return animatorSet2;
    }

    @Override // X.InterfaceC1627950sMA
    public void setContentView(View view) {
        FrameLayout.LayoutParams layoutParams;
        if (!Intrinsics.areEqual(view, this.i)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getContentContainer(), view);
            if (view != null) {
                getContentContainer().addView(view);
                view.setRotation(30.0f);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.gravity = 53;
                    layoutParams.topMargin = getContentTopMargin();
                    layoutParams.rightMargin = getContentRightMargin();
                    layoutParams.leftMargin = 0;
                    layoutParams.bottomMargin = 0;
                }
            }
            Animator animator = this.f;
            if (animator != null) {
                animator.cancel();
            }
            this.f = null;
            this.i = view;
        }
    }
}
