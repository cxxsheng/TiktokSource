package X;

import Y.AActionS412S0200000_22;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import Y.AUListenerS207S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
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
import com.ss.android.ugc.aweme.feed.widget.entertip.view.LiveGuideCountDownBgView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0a3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924660a3p extends FrameLayout implements InterfaceC920450Zx2, InterfaceC920470Zx4 {
    public C920440Zx1 a;
    public final ViewSwitcher b;
    public final LiveGuideCountDownBgView c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final View g;
    public final LottieAnimationView h;
    public final SimpleDraweeView i;
    public ValueAnimator j;
    public Disposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2713m;
    public Function1<? super Boolean, Unit> n;
    public String o;
    public final ViewTreeObserverOnGlobalLayoutListenerC924680a3r p;
    public final int q;
    public final boolean r;

    @Override // X.InterfaceC920450Zx2
    public final void LIZ() {
    }

    @Override // X.InterfaceC920450Zx2
    public final void LIZJ() {
    }

    @Override // X.InterfaceC920450Zx2
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC920450Zx2
    public LottieAnimationView getAnimView() {
        return this.h;
    }

    @Override // X.InterfaceC920450Zx2
    public final void LJI() {
        SimpleDraweeView simpleDraweeView = this.i;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = this.h;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC920470Zx4
    public final void LIZLLL() {
        Function1<? super Boolean, Unit> function1;
        if (!this.f2713m) {
            if (this.k != null && (function1 = this.n) != null) {
                function1.invoke(Boolean.FALSE);
            }
            Disposable disposable = this.k;
            if (disposable != null) {
                disposable.dispose();
            }
            ValueAnimator valueAnimator = this.j;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            LJII(this.b, this.f);
            this.c.LIZ();
            this.d.setText(this.o);
            this.j = null;
            this.k = null;
            this.n = null;
            this.f2713m = true;
        }
    }

    @Override // X.InterfaceC920450Zx2
    public final void reset() {
        ViewTreeObserverOnGlobalLayoutListenerC924680a3r viewTreeObserverOnGlobalLayoutListenerC924680a3r;
        ViewSwitcher viewSwitcher;
        ViewTreeObserver viewTreeObserver;
        if (!this.l) {
            LIZLLL();
            this.d.setText(C817760Vvn.LJFF(R.string.__res_0x7f11148f));
            this.c.setVisibility(0);
            this.g.setVisibility(8);
            this.l = true;
            this.o = "";
        }
        if (!this.r && (viewTreeObserverOnGlobalLayoutListenerC924680a3r = this.p) != null && (viewSwitcher = this.b) != null && (viewTreeObserver = viewSwitcher.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC924680a3r);
        }
    }

    @Override // X.InterfaceC920450Zx2
    public final void LIZIZ(String str) {
        this.d.setText(str);
        this.c.setVisibility(8);
        this.g.setVisibility(0);
        this.o = str;
        this.l = false;
    }

    @Override // X.InterfaceC920450Zx2
    public final void LJFF(C920440Zx1 autoEnterConfig) {
        ViewSwitcher viewSwitcher;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(autoEnterConfig, "autoEnterConfig");
        this.a = autoEnterConfig;
        ViewTreeObserverOnGlobalLayoutListenerC924680a3r viewTreeObserverOnGlobalLayoutListenerC924680a3r = this.p;
        if (viewTreeObserverOnGlobalLayoutListenerC924680a3r != null && (viewSwitcher = this.b) != null && (viewTreeObserver = viewSwitcher.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC924680a3r);
        }
    }

    @Override // X.InterfaceC920450Zx2
    public void setGuideText(String str) {
        if (str == null) {
            return;
        }
        this.d.setText(str);
        this.d.requestLayout();
        this.o = str;
        this.l = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent84.v.LiveGuideWhiteCountDownView", "com_ss_android_ugc_aweme_feed_widget_entertip_view_LiveGuideWhiteCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC920450Zx2
    public void setGuideIconUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        SimpleDraweeView simpleDraweeView = this.i;
        if (simpleDraweeView != null) {
            LottieAnimationView lottieAnimationView = this.h;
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
        String string;
        if (this.j != null) {
            return;
        }
        C920440Zx1 c920440Zx1 = this.a;
        if (c920440Zx1 != null) {
            TextView textView = this.e;
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f1151d3, Integer.valueOf(c920440Zx1.LIZ()));
            } else {
                string = null;
            }
            textView.setText(string);
        }
        this.b.showNext();
        this.c.LIZIZ(Float.valueOf(0.0f), null, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF")));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(C915890Zpg.LIZIZ(175), C915890Zpg.LIZIZ(189));
        valueAnimatorOfInt.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0a3q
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
                if (this.a) {
                    Function1<Boolean, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                    C924660a3p c924660a3p = this;
                    c924660a3p.LJII(c924660a3p.b, c924660a3p.f);
                    this.c.LIZ();
                    this.j = null;
                    return;
                }
                C924660a3p c924660a3p2 = this;
                c924660a3p2.j = null;
                Function1<Boolean, Unit> function13 = function1;
                if (c924660a3p2.k != null) {
                    return;
                }
                c924660a3p2.n = function13;
                C920440Zx1 c920440Zx12 = c924660a3p2.a;
                if (c920440Zx12 == null) {
                    return;
                }
                c924660a3p2.k = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(c920440Zx12.LIZ() + 1).map(new AFunctionS455S0100000_22(new ALambdaS906S0100000_22(c920440Zx12, 519), 13)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(c924660a3p2, 520), 193), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22((Function1) function13, (Function1<? super Boolean, Unit>) c924660a3p2, (C924660a3p) 103), 193), new AActionS412S0200000_22(function13, c924660a3p2, 5));
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation, z);
                this.a = false;
            }
        });
        valueAnimatorOfInt.addUpdateListener(new AUListenerS207S0100000_22(this, 9));
        valueAnimatorOfInt.start();
        this.j = valueAnimatorOfInt;
        this.l = false;
        this.f2713m = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0a3r] */
    public C924660a3p(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        this.l = true;
        this.f2713m = true;
        this.o = "";
        this.q = UnitUtils.dp2px(26.0d);
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && ((Boolean) interfaceC925600a5L.getLiveSettingValue("global_layout_listener_bugfix", Boolean.TRUE)).booleanValue()) {
            z = true;
        }
        this.r = z;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2207, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.byu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (LiveGuideCountDownBgView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4sr_res_0x7f0ac79d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ViewSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_c_res_0x7f0a78d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hrn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.baj), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.h = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_z_res_0x7f0a5f46);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_1_res_0x7f0a5f48);
        SimpleDraweeView simpleDraweeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 instanceof SimpleDraweeView ? (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 : null;
        this.i = simpleDraweeView;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(8);
        }
        this.p = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0a3r
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SimpleDraweeView simpleDraweeView2;
                ViewTreeObserverOnGlobalLayoutListenerC924680a3r viewTreeObserverOnGlobalLayoutListenerC924680a3r;
                ViewSwitcher viewSwitcher;
                ViewTreeObserver viewTreeObserver;
                C924660a3p c924660a3p = this.a;
                LottieAnimationView lottieAnimationView = c924660a3p.h;
                if ((lottieAnimationView != null && lottieAnimationView.getVisibility() == 0) || ((simpleDraweeView2 = c924660a3p.i) != null && simpleDraweeView2.getVisibility() == 0)) {
                    C1044620dBJ.LJJJZ(c924660a3p.c, c924660a3p.b.getWidth() + c924660a3p.q);
                }
                C924660a3p c924660a3p2 = this.a;
                if (c924660a3p2.r && (viewTreeObserverOnGlobalLayoutListenerC924680a3r = c924660a3p2.p) != null && (viewSwitcher = c924660a3p2.b) != null && (viewTreeObserver = viewSwitcher.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC924680a3r);
                }
            }
        };
    }

    public final void LJII(ViewSwitcher viewSwitcher, View view) {
        int iIndexOfChild = viewSwitcher.indexOfChild(view);
        if (iIndexOfChild >= 0 && viewSwitcher.getDisplayedChild() != iIndexOfChild) {
            viewSwitcher.setDisplayedChild(iIndexOfChild);
        }
    }
}
