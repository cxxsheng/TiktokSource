package X;

import Y.ACListenerS20S0200000_7;
import Y.ACallableS0S2300000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.image.IECImageService;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.utils.InflowRedPacketTimer;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.ULong;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS133S1100000_7;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341900DLt extends FrameLayout implements SecKillCountDownTimer.CountDownTimerListener, C0DJI {
    public final View a;
    public final View b;
    public final PriceView c;
    public final TextView d;
    public final View e;
    public C0DMC f;
    public final View g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final C0DMA k;
    public final C341960DLz l;

    /* renamed from: m, reason: collision with root package name */
    public final C0DM2 f1510m;
    public boolean n;
    public String o;
    public String p;
    public String q;
    public int r;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    public final TextView getBottomCountDown() {
        return this.j;
    }

    public final TextView getBottomTextViewBig() {
        return this.h;
    }

    public final TextView getBottomTextViewSmall() {
        return this.i;
    }

    public final View getBottomViewBig() {
        return this.g;
    }

    public final C0DM2 getCollapsedState() {
        return this.f1510m;
    }

    public final C0DMC getCurrentState() {
        return this.f;
    }

    public final C341960DLz getNormalState() {
        return this.l;
    }

    public final PriceView getRedPacketAmount() {
        return this.c;
    }

    public final View getRedPacketCloseButton() {
        return this.e;
    }

    public final View getRedPacketCollapsed() {
        return this.b;
    }

    public final TextView getRedPacketCountDown() {
        return this.d;
    }

    public final View getRedPacketNormal() {
        return this.a;
    }

    public final boolean getScrollStoped() {
        return this.n;
    }

    public final int getScrollStoppedTime() {
        return this.r;
    }

    public final C0DMA getStartState() {
        return this.k;
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
        ExtensionsKt.gone(this);
    }

    public final String getAmount() {
        String str = this.p;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("amount");
        return null;
    }

    public final String getAwemeid() {
        String str = this.o;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("awemeid");
        return null;
    }

    public final String getExpired_minute() {
        String str = this.q;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("expired_minute");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C341760DLf.LIZ = null;
        C341760DLf.LIZIZ = ULong.m2034boximpl(0L);
        C341760DLf.LIZJ = ULong.m2034boximpl(0L);
        C341760DLf.LIZLLL = null;
        C341760DLf.LJ = null;
        InflowRedPacketTimer value = InflowRedPacketTimer.LIZJ.getValue();
        value.LIZ = 0;
        SecKillCountDownTimer secKillCountDownTimer = value.LIZIZ;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
        value.LIZIZ = null;
    }

    public final void setCurrentState(C0DMC c0dmc) {
        this.f = c0dmc;
    }

    public final void setScrollStoped(boolean z) {
        this.n = z;
    }

    public final void setScrollStoppedTime(int i) {
        this.r = i;
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.p = str;
    }

    public final void setAwemeid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.o = str;
    }

    public final void setExpired_minute(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.q = str;
    }

    public final void LIZIZ(C0DMC c0dmc) {
        if (Intrinsics.areEqual(c0dmc, this.f)) {
            return;
        }
        C0DMC c0dmc2 = this.f;
        if (c0dmc2 != null) {
            c0dmc2.LIZIZ();
        }
        if (c0dmc != null) {
            c0dmc.LIZJ();
        }
        this.f = c0dmc;
    }

    @Override // X.C0DJI
    public final void onScrollStateChanged(int i) {
        if (i == 0) {
            this.n = false;
            this.r = 0;
            if (this.f instanceof C341960DLz) {
                LIZIZ(this.f1510m);
                return;
            }
            return;
        }
        this.n = true;
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UICountDown countDown = companion.getCountDown(context, j, false);
        C0DMC c0dmc = this.f;
        if (c0dmc != null) {
            c0dmc.LIZ(countDown);
        }
        if (this.n) {
            if (this.r >= 1 && (this.f instanceof C0DM2)) {
                LIZIZ(this.l);
                this.r = -1;
            }
            this.r++;
            return;
        }
        this.r = 0;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowRedPacketView", "com_bytedance_android_shopping_feed_view_InflowRedPacketView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0DLz] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0DM2] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0DMA, X.0DMC] */
    public C341900DLt(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r5 = new C0DMC() { // from class: X.0DMA
            @Override // X.C0DMC
            public final void LIZJ() throws Resources.NotFoundException {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.LIZ.getContext(), R.anim.__res_0x7f010443);
                    this.LIZ.getRedPacketNormal().clearAnimation();
                    this.LIZ.getRedPacketNormal().startAnimation(animationLoadAnimation);
                    TranslateAnimation translateAnimation = new TranslateAnimation(-20.0f, 0.0f, 0.0f, 0.0f);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    translateAnimation.setDuration(500L);
                    alphaAnimation.setDuration(500L);
                    AnimationSet animationSet = new AnimationSet(true);
                    animationSet.addAnimation(translateAnimation);
                    animationSet.addAnimation(alphaAnimation);
                    this.LIZ.getRedPacketCountDown().clearAnimation();
                    this.LIZ.getRedPacketCountDown().startAnimation(animationSet);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.inf121", "ensta1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.C0DMC
            public final void LIZIZ() {
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -20.0f, 0.0f, 0.0f);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                translateAnimation.setDuration(500L);
                alphaAnimation.setDuration(500L);
                AnimationSet animationSet = new AnimationSet(true);
                animationSet.addAnimation(translateAnimation);
                animationSet.addAnimation(alphaAnimation);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                this.LIZ.getRedPacketCountDown().clearAnimation();
                this.LIZ.getRedPacketCountDown().startAnimation(animationSet);
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "InflowRedPacketView$StartState_exitState_handler");
                final C341900DLt c341900DLt = this.LIZ;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0DM7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ExtensionsKt.gone(c341900DLt.getRedPacketCountDown());
                        ExtensionsKt.gone(c341900DLt.getBottomTextViewSmall());
                    }
                }, 500L);
                ExtensionsKt.visible(this.LIZ.getBottomViewBig());
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation2.setDuration(500L);
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setDuration(500L);
                AnimationSet animationSet2 = new AnimationSet(true);
                animationSet2.addAnimation(alphaAnimation2);
                animationSet2.addAnimation(scaleAnimation);
                this.LIZ.getBottomViewBig().clearAnimation();
                this.LIZ.getBottomViewBig().startAnimation(animationSet2);
            }

            @Override // X.C0DMC
            public final void LIZ(UICountDown uiCountDown) {
                Intrinsics.checkNotNullParameter(uiCountDown, "uiCountDown");
                TextView redPacketCountDown = this.LIZ.getRedPacketCountDown();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("仅剩 ");
                sb.append(uiCountDown.getHourString());
                sb.append(':');
                sb.append(uiCountDown.getMinuteString());
                sb.append(':');
                sb.append(uiCountDown.getSecondString());
                redPacketCountDown.setText(StringBuilderCache.release(sb));
            }
        };
        this.k = r5;
        this.l = new C0DMC() { // from class: X.0DLz
            public int LIZ;
            public final int LIZIZ = C357840Dtj.LIZIZ(10);

            @Override // X.C0DMC
            public final void LIZIZ() {
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -this.LIZ, 0.0f, 0.0f);
                translateAnimation.setDuration(500L);
                translateAnimation.setFillAfter(true);
                translateAnimation.setFillEnabled(true);
                this.LIZJ.getRedPacketNormal().clearAnimation();
                this.LIZJ.getRedPacketCloseButton().clearAnimation();
                this.LIZJ.getRedPacketNormal().startAnimation(translateAnimation);
                this.LIZJ.getRedPacketCloseButton().startAnimation(translateAnimation);
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "InflowRedPacketView$NormalState_exitState_handler");
                final C341900DLt c341900DLt = this.LIZJ;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0DM3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (c341900DLt.getCurrentState() instanceof C0DM2) {
                            ExtensionsKt.gone(c341900DLt.getRedPacketNormal());
                        }
                    }
                }, 500L);
            }

            @Override // X.C0DMC
            public final void LIZJ() {
                if (this.LIZJ.getCurrentState() instanceof C0DM2) {
                    ExtensionsKt.visible(this.LIZJ.getRedPacketNormal());
                    C0DU9.LJ(this.LIZJ.getRedPacketCloseButton(), false, C357840Dtj.LIZIZ(3) + this.LIZ, 0, 0, 0);
                    TranslateAnimation translateAnimation = new TranslateAnimation(-this.LIZ, 0.0f, 0.0f, 0.0f);
                    translateAnimation.setDuration(500L);
                    this.LIZJ.getRedPacketNormal().clearAnimation();
                    this.LIZJ.getRedPacketCloseButton().clearAnimation();
                    this.LIZJ.getRedPacketNormal().startAnimation(translateAnimation);
                    this.LIZJ.getRedPacketCloseButton().startAnimation(translateAnimation);
                    return;
                }
                this.LIZ = this.LIZJ.getRedPacketNormal().getMeasuredWidth() + this.LIZIZ;
            }

            @Override // X.C0DMC
            public final void LIZ(UICountDown uiCountDown) {
                Intrinsics.checkNotNullParameter(uiCountDown, "uiCountDown");
                TextView bottomCountDown = this.LIZJ.getBottomCountDown();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uiCountDown.getHourString());
                sb.append(':');
                sb.append(uiCountDown.getMinuteString());
                sb.append(':');
                sb.append(uiCountDown.getSecondString());
                bottomCountDown.setText(StringBuilderCache.release(sb));
            }
        };
        this.f1510m = new C0DMC() { // from class: X.0DM2
            public final int LIZ = C357840Dtj.LIZIZ(28);

            @Override // X.C0DMC
            public final void LIZ(UICountDown uiCountDown) {
                Intrinsics.checkNotNullParameter(uiCountDown, "uiCountDown");
            }

            @Override // X.C0DMC
            public final void LIZIZ() {
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -this.LIZ, 0.0f, 0.0f);
                translateAnimation.setDuration(500L);
                translateAnimation.setFillAfter(true);
                translateAnimation.setFillEnabled(true);
                this.LIZIZ.getRedPacketCollapsed().clearAnimation();
                this.LIZIZ.getRedPacketCloseButton().clearAnimation();
                this.LIZIZ.getRedPacketCollapsed().startAnimation(translateAnimation);
                this.LIZIZ.getRedPacketCloseButton().startAnimation(translateAnimation);
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "InflowRedPacketView$CollapsedState_exitState_handler");
                final C341900DLt c341900DLt = this.LIZIZ;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0DLy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (c341900DLt.getCurrentState() instanceof C341960DLz) {
                            ExtensionsKt.gone(c341900DLt.getRedPacketCollapsed());
                        }
                    }
                }, 500L);
            }

            @Override // X.C0DMC
            public final void LIZJ() {
                ExtensionsKt.visible(this.LIZIZ.getRedPacketCollapsed());
                C0DU9.LJ(this.LIZIZ.getRedPacketCloseButton(), false, C357840Dtj.LIZIZ(3) + this.LIZ, 0, 0, 0);
                TranslateAnimation translateAnimation = new TranslateAnimation(-this.LIZ, 0.0f, 0.0f, 0.0f);
                translateAnimation.setDuration(500L);
                this.LIZIZ.getRedPacketCollapsed().clearAnimation();
                this.LIZIZ.getRedPacketCloseButton().clearAnimation();
                this.LIZIZ.getRedPacketCollapsed().startAnimation(translateAnimation);
                this.LIZIZ.getRedPacketCloseButton().startAnimation(translateAnimation);
            }
        };
        this.n = true;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d7e, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vq9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        PriceView priceView = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = priceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vrd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vre);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vrc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vrb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vra);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vq__res_0x7f0a8e82);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.h = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vq__res_0x7f0a8e83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.i = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vq_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        Typeface douyinTextFont$default = IECHostService.DefaultImpls.getDouyinTextFont$default(ECBaseHostService.INSTANCE, context, null, 2, null);
        douyinTextFont$default = douyinTextFont$default == null ? Typeface.DEFAULT : douyinTextFont$default;
        textView2.setTypeface(douyinTextFont$default);
        textView.setTypeface(douyinTextFont$default);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS20S0200000_7(this, context, 22));
        priceView.updatePrice(AFLambdaS359S0000000_7.get$arr$(210));
        LIZIZ(r5);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InflowRedPacketView_<init>_handler");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0DLx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C341900DLt c341900DLt = this.a;
                c341900DLt.LIZIZ(c341900DLt.getNormalState());
            }
        }, 2000L);
    }

    public final void LIZ(final String str, final ULong uLong, ULong uLong2, final ECUrlModel eCUrlModel, final String str2, final String str3) {
        if (str != null && uLong != null && uLong2 != null && str3 != null) {
            this.c.updatePrice(new ALambdaS58S1000000_7(str, 10));
            C0DU9.LJ(this.c, false, 0, C357840Dtj.LIZIZ(Integer.valueOf(str.length() + 4)), 0, 0);
            long jM2092unboximpl = uLong2.m2092unboximpl();
            long jM2092unboximpl2 = uLong.m2092unboximpl();
            EventBusWrapper.register(this);
            InflowRedPacketTimer.LIZJ.getValue().LIZ(jM2092unboximpl, jM2092unboximpl2, this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new View.OnClickListener() { // from class: X.0DLd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC341740DLd.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC341740DLd viewOnClickListenerC341740DLd, View view) {
                    viewOnClickListenerC341740DLd.getClass();
                    Single.fromCallable(new ACallableS0S2300000_7((Object) 2, (Object) viewOnClickListenerC341740DLd.a.getContext(), str3, (Object) uLong, str, 3)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                    C341900DLt c341900DLt = viewOnClickListenerC341740DLd.a;
                    ECUrlModel eCUrlModel2 = eCUrlModel;
                    String str4 = str2;
                    c341900DLt.getClass();
                    String simpleName = null;
                    if (eCUrlModel2 == null) {
                        ECToast eCToast = ECToast.INSTANCE;
                        Context context = c341900DLt.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ECToast.LIZIZ(eCToast, context, str4, null);
                    } else {
                        IECImageService iECImageService = (IECImageService) ECServiceManager.INSTANCE.getService(IECImageService.class);
                        if (iECImageService != null) {
                            iECImageService.fetchImageByUrl(eCUrlModel2, new ALambdaS133S1100000_7(c341900DLt, str4, 13));
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC341740DLd.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowRedPacketView$bind$2", "com_bytedance_android_shopping_feed_view_InflowRedPacketView$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            setAwemeid(str3);
            setAmount(str);
            setExpired_minute(ULong.m2086toStringimpl(uLong.m2092unboximpl()));
            Single.fromCallable(new ACallableS0S2300000_7((Object) 2, (Object) getContext(), str3, (Object) uLong, str, 4)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        }
    }
}
