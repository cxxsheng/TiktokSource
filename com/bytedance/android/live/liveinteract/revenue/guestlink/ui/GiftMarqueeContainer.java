package com.bytedance.android.live.liveinteract.revenue.guestlink.ui;

import X.C0XNL;
import X.C299300BhV;
import X.InterfaceC299260BhR;
import X.InterfaceC299320BhX;
import X.RunnableC299250BhQ;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.liveinteract.revenue.guestlink.ui.GiftMarqueeContainer;
import com.bytedance.android.live.liveinteract.revenue.guestlink.ui.GiftMarqueeView;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GiftMarqueeContainer extends FrameLayout implements InterfaceC299320BhX {
    public Map<Integer, View> a;
    public boolean b;
    public GiftMessage c;
    public GiftMarqueeView d;
    public InterfaceC299260BhR e;
    public final RunnableC299250BhQ f;

    @Override // X.InterfaceC299320BhX
    public final void LIZ() {
        this.e = null;
    }

    @Override // X.InterfaceC299320BhX
    public final boolean LIZLLL() {
        return this.b;
    }

    @Override // X.InterfaceC299320BhX
    public GiftMessage getCurrentGiftMessage() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MainThreadPostUtils.LIZLLL(this.f);
    }

    public final long LJI() {
        GiftTrayInfo trayInfo;
        GiftMessage giftMessage = this.c;
        if (giftMessage != null && (trayInfo = giftMessage.getTrayInfo()) != null) {
            return trayInfo.getDuration();
        }
        return PageSessionHandleDelay.DEFAULT;
    }

    @Override // X.InterfaceC299320BhX
    public final void clear() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        GiftMarqueeView giftMarqueeView = this.d;
        if (giftMarqueeView != null && (viewPropertyAnimatorAnimate = giftMarqueeView.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        GiftMarqueeView giftMarqueeView2 = this.d;
        if (giftMarqueeView2 != null) {
            giftMarqueeView2.setVisibility(4);
        }
        this.c = null;
        MainThreadPostUtils.LIZLLL(this.f);
    }

    private final GiftMarqueeView getIdleMarqueeView() {
        if (LJ(R.id.qje).getVisibility() != 0) {
            return (GiftMarqueeView) LJ(R.id.qje);
        }
        if (LJ(R.id.qjf).getVisibility() != 0) {
            return (GiftMarqueeView) LJ(R.id.qjf);
        }
        return null;
    }

    public final void LJFF(C299300BhV callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.e = callBack;
    }

    public final View LJ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gue4.ui.GiftMarqueeContainer", "com_bytedance_android_live_liveinteract_revenue_guestlink_ui_GiftMarqueeContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC299320BhX
    public final void LIZIZ(GiftMessage giftMessage) {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        ALogger.d("GiftMarqueeContainer", "createMarqueeView");
        this.b = true;
        GiftMarqueeView idleMarqueeView = getIdleMarqueeView();
        this.d = idleMarqueeView;
        if (idleMarqueeView != null) {
            idleMarqueeView.setVisibility(0);
            this.c = giftMessage;
            idleMarqueeView.LIZIZ(giftMessage, false);
            idleMarqueeView.setTranslationX(getWidth());
            idleMarqueeView.animate().translationX(0.0f).setDuration(2000L).setListener(new Animator.AnimatorListener() { // from class: X.0BhS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ALogger.d("GiftMarqueeContainer", "createMarqueeView onAnimationCancel");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ALogger.d("GiftMarqueeContainer", "createMarqueeView onAnimationStart");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("createMarqueeView onAnimationEnd, delay MarqueeRemoveTask ");
                    sb.append(this.a.LJI());
                    ALogger.d("GiftMarqueeContainer", StringBuilderCache.release(sb));
                    MainThreadPostUtils.LIZLLL(this.a.f);
                    GiftMarqueeContainer giftMarqueeContainer = this.a;
                    MainThreadPostUtils.LIZJ(giftMarqueeContainer.f, giftMarqueeContainer.LJI());
                }
            }).start();
        }
    }

    @Override // X.InterfaceC299320BhX
    public final void LIZJ(GiftMessage giftMessage) {
        float translationX;
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        GiftMarqueeView giftMarqueeView = this.d;
        if (giftMarqueeView != null) {
            this.c = giftMessage;
            giftMarqueeView.LIZIZ(giftMessage, true);
            GiftMarqueeView giftMarqueeView2 = this.d;
            if (giftMarqueeView2 != null) {
                translationX = giftMarqueeView2.getTranslationX();
            } else {
                translationX = 0.0f;
            }
            if (translationX < 1.0f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateMarqueeView, delay MarqueeRemoveTask ");
                sb.append(LJI());
                ALogger.d("GiftMarqueeContainer", StringBuilderCache.release(sb));
                MainThreadPostUtils.LIZLLL(this.f);
                MainThreadPostUtils.LIZJ(this.f, LJI());
                return;
            }
            ALogger.d("GiftMarqueeContainer", "updateMarqueeView");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0BhQ] */
    public GiftMarqueeContainer(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c3e, this, true);
        this.f = new Runnable() { // from class: X.0BhQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                ViewPropertyAnimator viewPropertyAnimatorTranslationX;
                ViewPropertyAnimator duration;
                ViewPropertyAnimator listener;
                GiftMarqueeContainer giftMarqueeContainer = this.a;
                if (giftMarqueeContainer.d != null) {
                    ALogger.d("GiftMarqueeContainer", "removeCurrentMarqueeView");
                    final GiftMarqueeView giftMarqueeView = giftMarqueeContainer.d;
                    giftMarqueeContainer.d = null;
                    giftMarqueeContainer.c = null;
                    int width = giftMarqueeContainer.getWidth();
                    if (giftMarqueeView != null && (viewPropertyAnimatorAnimate = giftMarqueeView.animate()) != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(-width)) != null && (duration = viewPropertyAnimatorTranslationX.setDuration(2000L)) != null && (listener = duration.setListener(new Animator.AnimatorListener() { // from class: X.0BA7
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
                            giftMarqueeView.setVisibility(4);
                        }
                    })) != null) {
                        listener.start();
                    }
                    ALogger.d("GiftMarqueeContainer", "onMarqueeComplete");
                    giftMarqueeContainer.b = false;
                    InterfaceC299260BhR interfaceC299260BhR = giftMarqueeContainer.e;
                    if (interfaceC299260BhR != null) {
                        interfaceC299260BhR.LIZ();
                    }
                }
            }
        };
    }
}
