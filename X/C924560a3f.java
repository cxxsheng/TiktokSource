package X;

import Y.AUListenerS220S0200000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.widget.entertip.view.LiveGuideProgressBgView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0a3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924560a3f extends FrameLayout implements InterfaceC920450Zx2, InterfaceC920470Zx4 {
    public C920440Zx1 a;
    public final LottieAnimationView b;
    public final ViewSwitcher c;
    public final LiveGuideProgressBgView d;
    public final View e;
    public final TextView f;
    public final View g;
    public final SimpleDraweeView h;
    public ValueAnimator i;
    public boolean j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC924580a3h f2711m;
    public final int n;
    public final boolean o;

    @Override // X.InterfaceC920450Zx2
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC920450Zx2
    public LottieAnimationView getAnimView() {
        return this.b;
    }

    @Override // X.InterfaceC920450Zx2
    public final void LIZ() {
        if (!this.b.isAnimating()) {
            this.b.resumeAnimation();
        }
    }

    @Override // X.InterfaceC920450Zx2
    public final void LIZJ() {
        if (this.b.isAnimating()) {
            this.b.pauseAnimation();
        }
    }

    @Override // X.InterfaceC920450Zx2
    public final void LJI() {
        SimpleDraweeView simpleDraweeView = this.h;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC920470Zx4
    public final void LIZLLL() {
        if (!this.k) {
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ViewSwitcher viewSwitcher = this.c;
            int iIndexOfChild = viewSwitcher.indexOfChild(this.g);
            if (iIndexOfChild >= 0 && viewSwitcher.getDisplayedChild() != iIndexOfChild) {
                viewSwitcher.setDisplayedChild(iIndexOfChild);
            }
            this.d.LIZJ();
            this.f.setText(this.l);
            this.i = null;
            this.k = true;
        }
    }

    @Override // X.InterfaceC920450Zx2
    public final void reset() {
        ViewTreeObserverOnGlobalLayoutListenerC924580a3h viewTreeObserverOnGlobalLayoutListenerC924580a3h;
        ViewSwitcher viewSwitcher;
        ViewTreeObserver viewTreeObserver;
        if (!this.j) {
            this.d.setVisibility(0);
            this.e.setVisibility(8);
            this.f.setText(getContext().getString(R.string.__res_0x7f11148f));
            LIZLLL();
            this.j = true;
            this.l = "";
        }
        if (!this.o && (viewTreeObserverOnGlobalLayoutListenerC924580a3h = this.f2711m) != null && (viewSwitcher = this.c) != null && (viewTreeObserver = viewSwitcher.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC924580a3h);
        }
    }

    @Override // X.InterfaceC920450Zx2
    public final void LIZIZ(String str) {
        this.f.setText(str);
        this.d.setVisibility(8);
        this.e.setVisibility(0);
        this.l = str;
        this.j = false;
    }

    @Override // X.InterfaceC920450Zx2
    public final void LJFF(C920440Zx1 autoEnterConfig) {
        ViewSwitcher viewSwitcher;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(autoEnterConfig, "autoEnterConfig");
        this.a = autoEnterConfig;
        ViewTreeObserverOnGlobalLayoutListenerC924580a3h viewTreeObserverOnGlobalLayoutListenerC924580a3h = this.f2711m;
        if (viewTreeObserverOnGlobalLayoutListenerC924580a3h != null && (viewSwitcher = this.c) != null && (viewTreeObserver = viewSwitcher.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC924580a3h);
        }
    }

    @Override // X.InterfaceC920450Zx2
    public void setGuideText(String str) {
        if (str == null) {
            return;
        }
        this.f.setText(str);
        this.f.requestLayout();
        this.l = str;
        this.j = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent84.v.LiveGuideWithProgressView", "com_ss_android_ugc_aweme_feed_widget_entertip_view_LiveGuideWithProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC920450Zx2
    public void setGuideIconUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        SimpleDraweeView simpleDraweeView = this.h;
        if (simpleDraweeView != null) {
            LottieAnimationView lottieAnimationView = this.b;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            simpleDraweeView.setVisibility(0);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(url);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    @Override // X.InterfaceC920470Zx4
    public final void LJ(final Function1<? super Boolean, Unit> function1) {
        if (this.i != null) {
            return;
        }
        LiveGuideProgressBgView.LIZLLL(this.d, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#19FFFFFF")), Float.valueOf(C915890Zpg.LIZ(2)));
        this.c.showNext();
        if (this.a != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1000);
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            valueAnimatorOfInt.setStartDelay(400L);
            valueAnimatorOfInt.setDuration(r2.LIZ() * 1000);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0a3g
                public DelegateAnimatorListener _d_p;
                public boolean a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    this.a = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    if (!this.a) {
                        Function1<Boolean, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.TRUE);
                        }
                        final C924560a3f c924560a3f = this;
                        c924560a3f.i = null;
                        TimonTransmit.android_view_View_postDelayed(c924560a3f, new Runnable() { // from class: X.0a3i
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C924560a3f c924560a3f2 = c924560a3f;
                                ViewSwitcher viewSwitcher = c924560a3f2.c;
                                int iIndexOfChild = viewSwitcher.indexOfChild(c924560a3f2.g);
                                if (iIndexOfChild >= 0 && viewSwitcher.getDisplayedChild() != iIndexOfChild) {
                                    viewSwitcher.setDisplayedChild(iIndexOfChild);
                                }
                                c924560a3f.d.LIZJ();
                            }
                        }, 1000L);
                        return;
                    }
                    Function1<Boolean, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(Boolean.FALSE);
                    }
                    C924560a3f c924560a3f2 = this;
                    ViewSwitcher viewSwitcher = c924560a3f2.c;
                    int iIndexOfChild = viewSwitcher.indexOfChild(c924560a3f2.g);
                    if (iIndexOfChild >= 0 && viewSwitcher.getDisplayedChild() != iIndexOfChild) {
                        viewSwitcher.setDisplayedChild(iIndexOfChild);
                    }
                    this.d.LIZJ();
                    this.i = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                    this.a = false;
                }
            });
            valueAnimatorOfInt.addUpdateListener(new AUListenerS220S0200000_22(this, valueAnimatorOfInt, 1));
            valueAnimatorOfInt.start();
            this.i = valueAnimatorOfInt;
        }
        this.j = false;
        this.k = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0a3h] */
    public C924560a3f(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        this.j = true;
        this.k = true;
        this.l = "";
        this.n = UnitUtils.dp2px(26.0d);
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && ((Boolean) interfaceC925600a5L.getLiveSettingValue("global_layout_listener_bugfix", Boolean.TRUE)).booleanValue()) {
            z = true;
        }
        this.o = z;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2206, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.byu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (LiveGuideProgressBgView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4sr_res_0x7f0ac79d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewSwitcher viewSwitcher = (ViewSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = viewSwitcher;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_c_res_0x7f0a78d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hrn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_z_res_0x7f0a5f46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.b = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_1_res_0x7f0a5f48);
        SimpleDraweeView simpleDraweeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 instanceof SimpleDraweeView ? (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 : null;
        this.h = simpleDraweeView;
        viewSwitcher.setInAnimation(context, R.anim.__res_0x7f0101e7);
        viewSwitcher.setOutAnimation(context, R.anim.__res_0x7f0101e8);
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(8);
        }
        this.f2711m = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0a3h
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SimpleDraweeView simpleDraweeView2;
                ViewTreeObserverOnGlobalLayoutListenerC924580a3h viewTreeObserverOnGlobalLayoutListenerC924580a3h;
                ViewSwitcher viewSwitcher2;
                ViewTreeObserver viewTreeObserver;
                C924560a3f c924560a3f = this.a;
                LottieAnimationView lottieAnimationView = c924560a3f.b;
                if ((lottieAnimationView != null && lottieAnimationView.getVisibility() == 0) || ((simpleDraweeView2 = c924560a3f.h) != null && simpleDraweeView2.getVisibility() == 0)) {
                    C1044620dBJ.LJJJZ(c924560a3f.d, c924560a3f.c.getWidth() + c924560a3f.n);
                }
                C924560a3f c924560a3f2 = this.a;
                if (c924560a3f2.o && (viewTreeObserverOnGlobalLayoutListenerC924580a3h = c924560a3f2.f2711m) != null && (viewSwitcher2 = c924560a3f2.c) != null && (viewTreeObserver = viewSwitcher2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC924580a3h);
                }
            }
        };
    }
}
