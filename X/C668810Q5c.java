package X;

import Y.AConsumerS102S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Q5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668810Q5c extends View {
    public final Disposable a;
    public AnimatorSet b;

    public final void LIZIZ() {
        ViewGroup viewGroup;
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.b;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.b;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            this.b = null;
        }
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.TrayWaveView", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_TrayWaveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C668810Q5c(Context context, IImageModel iImageModel, boolean z) {
        FrameLayout.LayoutParams layoutParams;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackgroundResource(R.drawable.__res_0x7f08656c);
        if (iImageModel != null) {
            this.a = LiveImageUtils.LJIIJ(iImageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 401), 176), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(132), 176));
        }
        if (z) {
            layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(138.0f), C1621630sBy.LIZJ(36.0f));
            layoutParams.gravity = 17;
        } else {
            layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(168.0f), C1621630sBy.LIZJ(44.0f));
            layoutParams.gravity = 17;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setAlpha(1.0f);
    }

    public final AnimatorSet LIZ(float f, float f2, long j, long j2, long j3) {
        AnimatorSet.Builder builderPlay;
        setX(f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, "translationX", f, f2).setDuration(j);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f).setDuration(j2);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        animatorSet.setInterpolator(new PathInterpolator(0.4f, 0.75f, 0.74f, 1.0f));
        AnimatorSet animatorSet2 = this.b;
        if (animatorSet2 != null) {
            animatorSet2.play(duration);
        }
        AnimatorSet animatorSet3 = this.b;
        if (animatorSet3 != null && (builderPlay = animatorSet3.play(duration2)) != null) {
            builderPlay.after(j3);
        }
        AnimatorSet animatorSet4 = this.b;
        if (animatorSet4 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new C040M() { // from class: X.0Q5d
                public DelegateAnimatorListener _d_p;

                @Override // X.C040M, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZIZ();
                }
            });
        }
        return this.b;
    }
}
