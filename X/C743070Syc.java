package X;

import Y.AUListenerS0S0100004_17;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.interact.view.StickerHelpBoxView;
import com.ss.android.ugc.aweme.shortvideo.livenotice.RealLiveNoticeStickerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Syc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743070Syc extends C742870SyI {
    public RealLiveNoticeStickerView I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC743090Sye f2266J;
    public float K;

    @Override // X.C742870SyI
    public final boolean LIZIZ() {
        return true;
    }

    public final RealLiveNoticeStickerView getBaseView() {
        return this.I;
    }

    public final float getLastHeight() {
        return this.K;
    }

    public final RealLiveNoticeStickerView getRealLiveNoticeStickerView() {
        return this.I;
    }

    public final InterfaceC743090Sye getRestorePositionListener() {
        return this.f2266J;
    }

    @Override // X.C742870SyI
    public final void LJIL() {
        PointF pointF = this.F;
        if (pointF == null) {
            return;
        }
        float x = pointF.x - this.g.getX();
        float y = this.F.y - this.g.getY();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L).setInterpolator(new InterpolatorC729390ScY(1.8f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100004_17(x, y, this, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Syd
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
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC743090Sye restorePositionListener = this.a.getRestorePositionListener();
                if (restorePositionListener != null) {
                    restorePositionListener.LIZ();
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfFloat);
        animatorSet.start();
    }

    public final void setLastHeight(float f) {
        this.K = f;
    }

    public final void setRealLiveNoticeStickerView(RealLiveNoticeStickerView realLiveNoticeStickerView) {
        this.I = realLiveNoticeStickerView;
    }

    public final void setRestorePositionListener(InterfaceC743090Sye interfaceC743090Sye) {
        this.f2266J = interfaceC743090Sye;
    }

    @Override // X.C742870SyI
    public final boolean LJIJJLI(MotionEvent motionEvent) {
        return super.LJIJJLI(motionEvent);
    }

    @Override // X.C742870SyI
    public final boolean LJIIL(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return super.LJIIL(event);
    }

    @Override // X.C742870SyI
    public final boolean LJIILJJIL(C1FYK c1fyk) {
        C1FYK c1fykLIZ;
        if (c1fyk != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1fykLIZ = C1FYO.LIZ(c1fyk, context);
        } else {
            c1fykLIZ = null;
        }
        return super.LJIILJJIL(c1fykLIZ);
    }

    @Override // X.C742870SyI, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.stickerpanel.LiveNoticeStickerView", "com_ss_android_ugc_aweme_livenoticesticker_widget_stickerpanel_LiveNoticeStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C743070Syc(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.H = LIZJ();
        this.a = context;
        UIUtils.dip2Px(context, 32.0f);
        UIUtils.getScreenWidth(context);
        this.y = 0.6f;
        this.x = 1.15f;
        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d20b2, this);
        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
    }
}
