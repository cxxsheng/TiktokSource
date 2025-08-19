package X;

import Y.ACListenerS20S0200000_7;
import Y.ACallableS11S1300000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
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
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.utils.InflowRedPacketTimer;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS133S1100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341890DLs extends FrameLayout implements SecKillCountDownTimer.CountDownTimerListener, C0DJI {
    public static final int y = C357840Dtj.LIZIZ(68);
    public static final int z = C357840Dtj.LIZIZ(9);
    public final ViewGroup a;
    public final boolean b;
    public final ConstraintLayout c;
    public final View d;
    public final View e;
    public final PriceView f;
    public final TextView g;
    public final View h;
    public final View i;
    public C0DMB j;
    public final View k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f1508m;
    public final TextView n;
    public final C0DM0 o;
    public final C0DM1 p;
    public final TransmitHandler q;
    public final RunnableC341920DLv r;
    public Drawable s;

    /* renamed from: t, reason: collision with root package name */
    public String f1509t;
    public String u;
    public String v;
    public String w;
    public Map<String, String> x;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, this);
        QmiHandler.removeCallbacksAndMessages2(this.q, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C342540DOf.LIZLLL = null;
        C342540DOf.LIZJ = null;
        C342540DOf.LIZIZ = false;
        InflowRedPacketTimer value = InflowRedPacketTimer.LIZJ.getValue();
        value.LIZ = 0;
        SecKillCountDownTimer secKillCountDownTimer = value.LIZIZ;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
        value.LIZIZ = null;
        EventBusWrapper.unregister(this);
    }

    private final void setCouponCommonStyle(C341710DLa c341710DLa) {
        this.e.setBackgroundResource(R.drawable.__res_0x7f08121d);
        String str = c341710DLa.LJI;
        if (str != null) {
            LIZIZ(this.l, str);
            LIZIZ(this.f1508m, str);
        }
    }

    public final void LIZJ(C0DMB c0dmb) {
        if (Intrinsics.areEqual(c0dmb, this.j)) {
            return;
        }
        C0DMB c0dmb2 = this.j;
        if (c0dmb2 != null) {
            c0dmb2.LIZIZ();
        }
        if (c0dmb != null) {
            c0dmb.LIZJ();
        }
        this.j = c0dmb;
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UICountDown countDown = companion.getCountDown(context, j, false);
        C0DMB c0dmb = this.j;
        if (c0dmb != null) {
            c0dmb.LIZ(countDown);
        }
    }

    @Override // X.C0DJI
    public final void onScrollStateChanged(int i) {
        if (i == 0) {
            if (this.j instanceof C0DM1) {
                QmiHandler.removeCallbacks2(this.q, this.r);
                this.q.postDelayed(this.r, 1000L);
                return;
            }
            return;
        }
        C0DMB c0dmb = this.j;
        if (c0dmb instanceof C0DM1) {
            QmiHandler.removeCallbacks2(this.q, this.r);
        } else {
            if (!(c0dmb instanceof C0DM0)) {
                return;
            }
            LIZJ(this.p);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.InflowBenefitBannerView", "com_bytedance_android_shopping_feed_view_InflowBenefitBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(TextView textView, String str) {
        float fMeasureText = textView.getPaint().measureText(str);
        float textSize = textView.getTextSize();
        while (fMeasureText >= y && textSize > z) {
            textSize -= 2;
            textView.setTextSize(0, textSize);
            fMeasureText = textView.getPaint().measureText(str);
        }
        this.f1508m.setTextSize(0, textSize);
        textView.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0DM1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0DLv] */
    public C341890DLs(Context context, ViewGroup parent, boolean z2) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        this.b = z2;
        C0DMB c0dmb = new C0DMB() { // from class: X.0DM9
            @Override // X.C0DMB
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
                this.LIZ.g.clearAnimation();
                this.LIZ.g.startAnimation(animationSet);
                final C341890DLs c341890DLs = this.LIZ;
                c341890DLs.q.postDelayed(new Runnable() { // from class: X.0DM8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ExtensionsKt.gone(c341890DLs.g);
                        ExtensionsKt.gone(c341890DLs.f1508m);
                    }
                }, 500L);
                ExtensionsKt.visible(this.LIZ.k);
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation2.setDuration(500L);
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setDuration(500L);
                AnimationSet animationSet2 = new AnimationSet(true);
                animationSet2.addAnimation(alphaAnimation2);
                animationSet2.addAnimation(scaleAnimation);
                this.LIZ.k.clearAnimation();
                this.LIZ.k.startAnimation(animationSet2);
            }

            @Override // X.C0DMB
            public final void LIZJ() throws Resources.NotFoundException {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.LIZ.getContext(), R.anim.__res_0x7f010443);
                    this.LIZ.d.clearAnimation();
                    this.LIZ.d.startAnimation(animationLoadAnimation);
                    TranslateAnimation translateAnimation = new TranslateAnimation(-20.0f, 0.0f, 0.0f, 0.0f);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                    translateAnimation.setDuration(500L);
                    alphaAnimation.setDuration(500L);
                    AnimationSet animationSet = new AnimationSet(true);
                    animationSet.addAnimation(translateAnimation);
                    animationSet.addAnimation(alphaAnimation);
                    ExtensionsKt.visible(this.LIZ.g);
                    this.LIZ.g.clearAnimation();
                    this.LIZ.g.startAnimation(animationSet);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.v.inf76", "ensta1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.C0DMB
            public final void LIZ(UICountDown uiCountDown) {
                Intrinsics.checkNotNullParameter(uiCountDown, "uiCountDown");
                TextView textView = this.LIZ.g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("仅剩 ");
                sb.append(uiCountDown.getHourString());
                sb.append(':');
                sb.append(uiCountDown.getMinuteString());
                sb.append(':');
                sb.append(uiCountDown.getSecondString());
                textView.setText(StringBuilderCache.release(sb));
            }
        };
        this.o = new C0DM0(this);
        this.p = new C0DMB() { // from class: X.0DM1
            public final int LIZ = C357840Dtj.LIZIZ(28);

            @Override // X.C0DMB
            public final void LIZ(UICountDown uiCountDown) {
                Intrinsics.checkNotNullParameter(uiCountDown, "uiCountDown");
            }

            @Override // X.C0DMB
            public final void LIZIZ() {
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -this.LIZ, 0.0f, 0.0f);
                translateAnimation.setDuration(500L);
                translateAnimation.setFillAfter(true);
                translateAnimation.setFillEnabled(true);
                this.LIZIZ.e.clearAnimation();
                this.LIZIZ.h.clearAnimation();
                this.LIZIZ.e.startAnimation(translateAnimation);
                this.LIZIZ.h.startAnimation(translateAnimation);
                final C341890DLs c341890DLs = this.LIZIZ;
                c341890DLs.q.postDelayed(new Runnable() { // from class: X.0DM4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C341890DLs c341890DLs2 = c341890DLs;
                        if (c341890DLs2.j instanceof C0DM0) {
                            ExtensionsKt.gone(c341890DLs2.e);
                        }
                    }
                }, 500L);
            }

            @Override // X.C0DMB
            public final void LIZJ() {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(this.LIZIZ.c);
                constraintSet.connect(R.id.c_x_res_0x7f0a19ab, 7, R.id.bvt, 7);
                constraintSet.connect(R.id.c_x_res_0x7f0a19ab, 3, R.id.bvt, 3);
                constraintSet.applyTo(this.LIZIZ.c);
                ExtensionsKt.visible(this.LIZIZ.e);
                C0DU9.LJ(this.LIZIZ.h, false, C357840Dtj.LIZIZ(3) + this.LIZ, 0, 0, 0);
                TranslateAnimation translateAnimation = new TranslateAnimation(-this.LIZ, 0.0f, 0.0f, 0.0f);
                translateAnimation.setDuration(500L);
                this.LIZIZ.e.clearAnimation();
                this.LIZIZ.h.clearAnimation();
                this.LIZIZ.e.startAnimation(translateAnimation);
                this.LIZIZ.h.startAnimation(translateAnimation);
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InflowBenefitBannerView_<init>_mainHandler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.q = transmitHandler2;
        Runnable runnable = new Runnable() { // from class: X.0DLw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C341890DLs c341890DLs = this.a;
                c341890DLs.LIZJ(c341890DLs.o);
            }
        };
        this.r = new Runnable() { // from class: X.0DLv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C341890DLs c341890DLs = this.a;
                if (c341890DLs.j instanceof C0DM1) {
                    c341890DLs.LIZJ(c341890DLs.o);
                }
            }
        };
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d37, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bok);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bvs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        PriceView priceView = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = priceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bv3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bv4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bvt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c_x_res_0x7f0a19ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bvx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bv0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bvz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.l = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bv2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.f1508m = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bvy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.n = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        Typeface douyinTextFont$default = IECHostService.DefaultImpls.getDouyinTextFont$default(ECBaseHostService.INSTANCE, context, null, 2, null);
        douyinTextFont$default = douyinTextFont$default == null ? Typeface.DEFAULT : douyinTextFont$default;
        textView2.setTypeface(douyinTextFont$default);
        textView.setTypeface(douyinTextFont$default);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS20S0200000_7(this, context, 21));
        priceView.updatePrice(AFLambdaS359S0000000_7.get$arr$(209));
        if (z2) {
            LIZJ(c0dmb);
            transmitHandler2.postDelayed(runnable, 2000L);
        } else {
            runnable.run();
        }
    }

    public final void LIZ(final C341710DLa bannerData, final String str, final ProductFeedContentFragment productFeedContentFragment) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(bannerData, "bannerData");
        String str2 = bannerData.LJFF;
        if (Intrinsics.areEqual(str2, "coupon")) {
            setCouponCommonStyle(bannerData);
            this.i.setBackgroundResource(R.drawable.__res_0x7f08121c);
        } else if (Intrinsics.areEqual(str2, "coupon_package")) {
            setCouponCommonStyle(bannerData);
            this.i.setBackgroundResource(R.drawable.__res_0x7f08121e);
            View view = this.i;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = C357840Dtj.LIZIZ(48);
                marginLayoutParams.width = C357840Dtj.LIZIZ(55);
                marginLayoutParams.setMarginEnd(C357840Dtj.LIZIZ(10));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        }
        this.f.updatePrice(new ALambdaS891S0100000_7(bannerData, 355));
        C0DU9.LJ(this.f, false, 0, C357840Dtj.LIZIZ(Integer.valueOf(bannerData.LIZ.length() + 4)), 0, 0);
        if (this.b) {
            long j = bannerData.LIZJ;
            long j2 = bannerData.LIZIZ;
            EventBusWrapper.register(this);
            InflowRedPacketTimer.LIZJ.getValue().LIZ(j, j2, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DLZ
            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                String str3;
                ProductFeedViewModel productFeedViewModelXV;
                Intrinsics.checkNotNullParameter(v, "v");
                Single.fromCallable(new ACallableS11S1300000_7(this.g.getContext(), bannerData, 2, str, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
                C341710DLa c341710DLa = bannerData;
                String str4 = c341710DLa.LIZLLL;
                if (str4 != null) {
                    C341890DLs c341890DLs = this.g;
                    ECUrlModel eCUrlModel = c341710DLa.LJ;
                    if (eCUrlModel == null) {
                        c341890DLs.getClass();
                        ECToast eCToast = ECToast.INSTANCE;
                        Context context = c341890DLs.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        ECToast.LIZIZ(eCToast, context, str4, null);
                    } else if (c341890DLs.s != null) {
                        ECToast eCToast2 = ECToast.INSTANCE;
                        Context context2 = c341890DLs.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        ECToast.LIZIZ(eCToast2, context2, str4, c341890DLs.s);
                    } else {
                        IECImageService iECImageService = (IECImageService) ECServiceManager.INSTANCE.getService(IECImageService.class);
                        if (iECImageService != null) {
                            iECImageService.fetchImageByUrl(eCUrlModel, new ALambdaS133S1100000_7(c341890DLs, str4, 12));
                        }
                    }
                }
                if (C0DCA.LJIJI()) {
                    ProductFeedContentFragment productFeedContentFragment2 = productFeedContentFragment;
                    if (productFeedContentFragment2 != null && (productFeedViewModelXV = productFeedContentFragment2.xV()) != null && !productFeedViewModelXV.kl1()) {
                        str3 = bannerData.LJIIIZ;
                    } else {
                        str3 = bannerData.LJIIIIZZ;
                    }
                    if (str3 != null) {
                        ProductFeedContentFragment productFeedContentFragment3 = productFeedContentFragment;
                        C341890DLs c341890DLs2 = this.g;
                        Uri.Builder builderBuildUpon = Uri.parse(str3).buildUpon();
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via((Fragment) productFeedContentFragment3);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c50008.d866203", pageFinderVia, null);
                        if (strCreateJumpSourceBtmToken != null) {
                            builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                        }
                        builderBuildUpon.appendQueryParameter("enter_from", "product_flow_page_float");
                        ECRouterService.INSTANCE.openSchema(c341890DLs2.getContext(), builderBuildUpon.build().toString());
                        C0DGX c0dgx = new C0DGX();
                        c0dgx.appendParam("btm", "a1.b7365c50008.d866203");
                        c0dgx.appendParam("url", str3);
                        C0D93.LIZJ(c0dgx, c341890DLs2.getContext(), null);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2000L, null, 2);
            }
        });
        this.f1509t = str;
        this.u = bannerData.LIZ;
        this.v = String.valueOf(bannerData.LIZIZ);
        this.w = bannerData.LJFF;
        this.x = bannerData.LJII;
        Single.fromCallable(new ACallableS11S1300000_7(getContext(), bannerData, 2, str, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
        if (bannerData.LJIIIZ != null) {
            C0DGY c0dgy = new C0DGY();
            c0dgy.appendParam("btm", "a1.b7365c50008.d866203");
            c0dgy.appendParam("url", bannerData.LJIIIZ);
            C0D93.LIZJ(c0dgy, getContext(), null);
        }
    }
}
