package X;

import Y.AActionS412S0200000_22;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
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

/* renamed from: X.0a3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924620a3l extends FrameLayout implements InterfaceC920450Zx2, InterfaceC920470Zx4 {
    public C920440Zx1 a;
    public final ViewSwitcher b;
    public final LiveGuideCountDownBgView c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final View g;
    public final LottieAnimationView h;
    public final SimpleDraweeView i;
    public Disposable j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super Boolean, Unit> f2712m;
    public String n;
    public final ViewTreeObserverOnGlobalLayoutListenerC924630a3m o;
    public final int p;
    public final boolean q;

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
        if (!this.l) {
            if (this.j != null && (function1 = this.f2712m) != null) {
                function1.invoke(Boolean.FALSE);
            }
            Disposable disposable = this.j;
            if (disposable != null) {
                disposable.dispose();
            }
            ViewSwitcher viewSwitcher = this.b;
            int iIndexOfChild = viewSwitcher.indexOfChild(this.f);
            if (iIndexOfChild >= 0 && viewSwitcher.getDisplayedChild() != iIndexOfChild) {
                viewSwitcher.setDisplayedChild(iIndexOfChild);
            }
            this.c.LIZ();
            this.d.setText(this.n);
            this.j = null;
            this.f2712m = null;
            this.l = true;
        }
    }

    @Override // X.InterfaceC920450Zx2
    public final void reset() {
        ViewTreeObserverOnGlobalLayoutListenerC924630a3m viewTreeObserverOnGlobalLayoutListenerC924630a3m;
        ViewSwitcher viewSwitcher;
        ViewTreeObserver viewTreeObserver;
        if (!this.k) {
            this.c.setVisibility(0);
            this.g.setVisibility(8);
            this.d.setText(getContext().getString(R.string.__res_0x7f11148f));
            LIZLLL();
            this.k = true;
            this.n = "";
        }
        if (!this.q && (viewTreeObserverOnGlobalLayoutListenerC924630a3m = this.o) != null && (viewSwitcher = this.b) != null && (viewTreeObserver = viewSwitcher.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC924630a3m);
        }
    }

    @Override // X.InterfaceC920450Zx2
    public final void LIZIZ(String str) {
        this.d.setText(str);
        this.c.setVisibility(8);
        this.g.setVisibility(0);
        this.n = str;
        this.k = false;
    }

    @Override // X.InterfaceC920450Zx2
    public final void LJFF(C920440Zx1 autoEnterConfig) {
        ViewSwitcher viewSwitcher;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(autoEnterConfig, "autoEnterConfig");
        this.a = autoEnterConfig;
        ViewTreeObserverOnGlobalLayoutListenerC924630a3m viewTreeObserverOnGlobalLayoutListenerC924630a3m = this.o;
        if (viewTreeObserverOnGlobalLayoutListenerC924630a3m != null && (viewSwitcher = this.b) != null && (viewTreeObserver = viewSwitcher.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC924630a3m);
        }
    }

    @Override // X.InterfaceC920450Zx2
    public void setGuideText(String str) {
        if (str == null) {
            return;
        }
        this.d.setText(str);
        this.d.requestLayout();
        this.n = str;
        this.k = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent84.v.LiveGuideCountDownView", "com_ss_android_ugc_aweme_feed_widget_entertip_view_LiveGuideCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0a3m] */
    public C924620a3l(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        this.k = true;
        this.l = true;
        this.n = "";
        this.p = UnitUtils.dp2px(26.0d);
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && ((Boolean) interfaceC925600a5L.getLiveSettingValue("global_layout_listener_bugfix", Boolean.TRUE)).booleanValue()) {
            z = true;
        }
        this.q = z;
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.baj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.e = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.h = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_z_res_0x7f0a5f46);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_1_res_0x7f0a5f48);
        SimpleDraweeView simpleDraweeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 instanceof SimpleDraweeView ? (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 : null;
        this.i = simpleDraweeView;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(8);
        }
        this.o = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0a3m
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SimpleDraweeView simpleDraweeView2;
                ViewTreeObserverOnGlobalLayoutListenerC924630a3m viewTreeObserverOnGlobalLayoutListenerC924630a3m;
                ViewSwitcher viewSwitcher;
                ViewTreeObserver viewTreeObserver;
                C924620a3l c924620a3l = this.a;
                LottieAnimationView lottieAnimationView = c924620a3l.h;
                if ((lottieAnimationView != null && lottieAnimationView.getVisibility() == 0) || ((simpleDraweeView2 = c924620a3l.i) != null && simpleDraweeView2.getVisibility() == 0)) {
                    C1044620dBJ.LJJJZ(c924620a3l.c, c924620a3l.b.getWidth() + c924620a3l.p);
                }
                C924620a3l c924620a3l2 = this.a;
                if (c924620a3l2.q && (viewTreeObserverOnGlobalLayoutListenerC924630a3m = c924620a3l2.o) != null && (viewSwitcher = c924620a3l2.b) != null && (viewTreeObserver = viewSwitcher.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC924630a3m);
                }
            }
        };
    }

    @Override // X.InterfaceC920470Zx4
    public final void LJ(Function1<? super Boolean, Unit> function1) {
        String string;
        int iLIZ;
        TextView textView = this.e;
        Context context = getContext();
        if (context != null) {
            Object[] objArr = new Object[1];
            C920440Zx1 c920440Zx1 = this.a;
            if (c920440Zx1 != null) {
                iLIZ = c920440Zx1.LIZ();
            } else {
                iLIZ = 10;
            }
            objArr[0] = Integer.valueOf(iLIZ);
            string = context.getString(R.string.__res_0x7f1151d3, objArr);
        } else {
            string = null;
        }
        textView.setText(string);
        this.b.showNext();
        this.c.LIZIZ(Float.valueOf(0.0f), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF")), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF")));
        if (this.j == null) {
            this.f2712m = function1;
            C920440Zx1 c920440Zx12 = this.a;
            if (c920440Zx12 != null) {
                this.j = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(c920440Zx12.LIZ() + 1).map(new AFunctionS455S0100000_22(new ALambdaS906S0100000_22(c920440Zx12, 517), 12)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 518), 192), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22((Function1) function1, (Function1<? super Boolean, Unit>) this, (C924620a3l) 102), 192), new AActionS412S0200000_22(function1, this, 4));
            }
        }
        this.k = false;
        this.l = false;
    }
}
