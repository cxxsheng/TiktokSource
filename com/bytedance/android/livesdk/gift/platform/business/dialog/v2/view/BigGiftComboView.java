package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import X.AbstractC1649500suv;
import X.C0XNL;
import X.RunnableC1649540suz;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.ComboProgressAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo.RoundWaveAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class BigGiftComboView extends AbstractC1649500suv {
    public View a;
    public View b;
    public AnimatorSet c;
    public boolean d;
    public long e;
    public ComboProgressAnimationView f;
    public RoundWaveAnimationView g;

    @Override // X.AbstractC1649500suv
    public void setComboCount(int i) {
    }

    @Override // X.AbstractC1649500suv
    public void setGiftType(String str) {
    }

    @Override // X.AbstractC1649500suv
    public final void LIZLLL() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.c.cancel();
            this.c.removeAllListeners();
            this.c = null;
        }
        this.b.setVisibility(8);
        this.a.setVisibility(8);
        RoundWaveAnimationView roundWaveAnimationView = this.g;
        if (roundWaveAnimationView != null) {
            Disposable disposable = roundWaveAnimationView.a;
            if (disposable != null) {
                disposable.dispose();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(roundWaveAnimationView);
        }
    }

    @Override // X.AbstractC1649500suv
    public void setCountDownTime(long j) {
        this.e = j;
    }

    @Override // X.AbstractC1649500suv
    public void setIsGroupSend(boolean z) {
        ComboProgressAnimationView comboProgressAnimationView = this.f;
        if (comboProgressAnimationView != null) {
            comboProgressAnimationView.setGroupSend(z);
        }
    }

    @Override // X.AbstractC1649500suv
    public void setIsSeriesSend(boolean z) {
        ComboProgressAnimationView comboProgressAnimationView = this.f;
        if (comboProgressAnimationView != null) {
            comboProgressAnimationView.setSeriesSend(z);
        }
    }

    @Override // X.AbstractC1649500suv, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.BigGiftComboView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_BigGiftComboView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BigGiftComboView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.e = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        View.inflate(context, R.layout.__res_0x7f0d3814, this);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8v);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9p);
        ComboProgressAnimationView comboProgressAnimationView = (ComboProgressAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9e);
        this.f = comboProgressAnimationView;
        comboProgressAnimationView.setVisibility(4);
        this.g = (RoundWaveAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wjq);
    }

    @Override // X.AbstractC1649500suv
    public final void LJ(IGift iGift, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo) {
        ComboProgressAnimationView comboProgressAnimationView = this.f;
        if (comboProgressAnimationView != null) {
            comboProgressAnimationView.setGift(iGift);
        }
    }

    @Override // X.AbstractC1649500suv
    public final void LIZIZ(int i, int i2, Runnable runnable) {
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.c.cancel();
            this.c.removeAllListeners();
            this.c = null;
        }
        this.a.setAlpha(1.0f);
        this.b.setAlpha(1.0f);
        this.c = new AnimatorSet();
        this.c.playTogether(ObjectAnimator.ofFloat(this.b, "scaleX", 1.0f, 0.9f, 1.0f).setDuration(133L), ObjectAnimator.ofFloat(this.b, "scaleY", 1.0f, 0.9f, 1.0f).setDuration(133L), ObjectAnimator.ofFloat(this.a, "scaleX", 1.0f, 0.9f, 1.0f).setDuration(133L), ObjectAnimator.ofFloat(this.a, "scaleY", 1.0f, 0.9f, 1.0f).setDuration(133L), ObjectAnimator.ofFloat(this.a, "rotation", 0.0f, 360.0f).setDuration(this.e));
        final RunnableC1649540suz runnableC1649540suz = (RunnableC1649540suz) runnable;
        TimonTransmit.android_animation_Animator_addListener(this.c, new Animator.AnimatorListener() { // from class: X.0ZRa
            public DelegateAnimatorListener _d_p;
            public Long a;
            public Long b;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.d.d = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.a = Long.valueOf(System.currentTimeMillis());
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (this.d.d) {
                    return;
                }
                Runnable runnable2 = runnableC1649540suz;
                if (runnable2 != null) {
                    runnable2.run();
                }
                this.d.b.setVisibility(8);
                this.d.a.setVisibility(8);
                this.b = Long.valueOf(System.currentTimeMillis());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show time:");
                sb.append(this.b.longValue() - this.a.longValue());
                sb.append("ms");
                C21223317um.LIZLLL("BigGiftComboView", StringBuilderCache.release(sb));
            }
        });
        this.d = false;
        this.c.start();
        this.b.setVisibility(0);
        this.a.setVisibility(0);
        this.f.setVisibility(0);
        this.f.LJII(i2, i);
        this.f.LJIIIIZZ();
        RoundWaveAnimationView roundWaveAnimationView = this.g;
        if (roundWaveAnimationView != null) {
            roundWaveAnimationView.LIZ();
        }
    }
}
