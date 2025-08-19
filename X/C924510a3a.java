package X;

import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.service.AdViewTagService;
import com.ss.android.ugc.aweme.experiment.LiveScrollableAreaExp;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewEndLiveCardExp;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewStuckOpt;
import com.ss.android.ugc.aweme.feed.experiments.PreviewLiteBigEnterOpt;
import com.ss.android.ugc.aweme.feed.widget.entertip.view.LiveGuideProgressBgView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0a3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C924510a3a extends FrameLayout implements InterfaceC920560ZxD {
    public static final int A;
    public final ViewGroup a;
    public final VHPreviewContext b;
    public final SmartImageView c;
    public C1CI9 d;
    public final SmartImageView e;
    public final LiveGuideProgressBgView f;
    public final View g;
    public final View h;
    public final View i;
    public final View j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewSwitcher f2708m;
    public boolean n;
    public Disposable o;
    public boolean p;
    public C922050Zzc q;
    public String r;
    public JSONObject s;

    /* renamed from: t, reason: collision with root package name */
    public float f2709t;
    public float u;
    public final boolean v;
    public final float w;
    public final float x;
    public final float y;
    public final float z;

    @Override // X.InterfaceC920560ZxD
    public View getView() {
        return this;
    }

    public final ViewGroup getAllGuideContainer() {
        return this.a;
    }

    public final View getNormalContentView() {
        return this.h;
    }

    public final LiveGuideProgressBgView getPreviewBgView() {
        return this.f;
    }

    public final VHPreviewContext getPreviewContext() {
        return this.b;
    }

    public final C922050Zzc getUnRecyclableData() {
        return this.q;
    }

    static {
        int i;
        if (C916520Zqh.LIZ) {
            i = R.layout.__res_0x7f0d2234;
        } else {
            i = R.layout.__res_0x7f0d2233;
        }
        A = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = false;
    }

    @Override // X.InterfaceC920560ZxD
    public void reset() {
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = null;
    }

    @Override // X.InterfaceC920560ZxD
    public final void unbind() {
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = null;
    }

    @Override // X.InterfaceC920560ZxD
    public final void LIZJ() {
        C1CI9 c1ci9 = this.d;
        if (c1ci9 != null) {
            c1ci9.stop();
        }
        this.c.stopAnimation();
        this.e.stopAnimation();
    }

    @Override // X.InterfaceC920560ZxD
    public final void LIZ() {
        Animation inAnimation;
        if (this.c.getVisibility() == 0) {
            if (!ABManager.getInstance().getBooleanValue(true, "live_preview_guide_anim_static", 31744, false) && !C924140a2z.LIZIZ) {
                if (C920570ZxE.LIZ().LIZ()) {
                    if (this.d != null && Intrinsics.areEqual(this.c.getDrawable(), this.d)) {
                        C1CI9 c1ci9 = this.d;
                        if (c1ci9 != null) {
                            c1ci9.start();
                        }
                    } else {
                        C1CI9 c1ci9LIZ = C1CI9.LIZ(R.drawable.__res_0x7f084390, getContext());
                        this.d = c1ci9LIZ;
                        this.c.setImageDrawable(c1ci9LIZ);
                        C1CI9 c1ci92 = this.d;
                        if (c1ci92 != null) {
                            c1ci92.start();
                        }
                    }
                } else {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("asset://com.ss.android.ies.live.sdk/live_playing_anim_icon.webp");
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.c.getController());
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    this.c.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                }
            } else {
                this.c.setActualImageResource(R.drawable.__res_0x7f084385);
            }
        }
        if (this.e.getVisibility() == 0 && this.r != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri(this.r);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
            this.e.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
        }
        if (this.n) {
            C922050Zzc c922050Zzc = this.q;
            if ((c922050Zzc != null && c922050Zzc.LJIILIIL) || this.p) {
                return;
            }
            Animation inAnimation2 = this.f2708m.getInAnimation();
            if (inAnimation2 != null && inAnimation2.hasStarted() && ((inAnimation = this.f2708m.getInAnimation()) == null || !inAnimation.hasEnded())) {
                return;
            }
            this.p = true;
            this.o = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 506), 188), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 507), 188));
        }
    }

    @Override // X.InterfaceC920560ZxD
    public void setAdViewTag(JSONObject jSONObject) {
        this.s = jSONObject;
    }

    public final void setUnRecyclableData(C922050Zzc c922050Zzc) {
        this.q = c922050Zzc;
    }

    @Override // X.InterfaceC920560ZxD
    public final View LJFF(boolean z) {
        if (z) {
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                return this.j;
            }
            return viewGroup;
        }
        return this.j;
    }

    @Override // X.InterfaceC920560ZxD
    public void setGuideIconUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.c.setVisibility(8);
        this.e.setVisibility(0);
        this.r = url;
    }

    @Override // X.InterfaceC920560ZxD
    public void setGuideText(String str) {
        if (str == null) {
            return;
        }
        this.k.setText(str);
        this.l.setText("");
        this.n = false;
        AdViewTagService.LIZJ().LIZ(this.k, this.s);
    }

    @Override // X.InterfaceC920560ZxD
    public final void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        this.k.setText(str);
        this.c.setVisibility(8);
        LJIIIIZZ(this.f2708m, this.k);
        this.f.setVisibility(8);
        C779660UbR c779660UbR = LivePreviewEndLiveCardExp.LIZ;
        if (LivePreviewEndLiveCardExp.LIZ(this.b.j)) {
            this.i.setVisibility(8);
            this.k.setVisibility(8);
        } else {
            this.k.setVisibility(0);
            this.i.setVisibility(0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.v.LiveGuideEnterBaseView", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LiveGuideEnterBaseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC920560ZxD
    public void setRollingTips(List<String> list) {
        if (list == null || list.size() < 2) {
            return;
        }
        this.k.setText(list.get(0));
        this.l.setText(list.get(1));
        C922050Zzc c922050Zzc = this.q;
        if (c922050Zzc != null && c922050Zzc.LJIILIIL) {
            LJIIIIZZ(this.f2708m, this.l);
        }
        this.n = true;
        AdViewTagService.LIZJ().LIZ(this.k, this.s);
    }

    @Override // X.InterfaceC920560ZxD
    public final void LJI(C922050Zzc c922050Zzc) {
        Lazy lazy = PreviewLiteBigEnterOpt.LIZ;
        if (((Number) lazy.getValue()).floatValue() > 0.0f) {
            this.k.setTextSize(((Number) lazy.getValue()).floatValue());
            this.l.setTextSize(((Number) lazy.getValue()).floatValue());
        }
        this.q = c922050Zzc;
        if (!ABManager.getInstance().getBooleanValue(true, "live_preview_guide_anim_static", 31744, false) && !C924140a2z.LIZIZ) {
            if (C920570ZxE.LIZ().LIZ() && this.d == null) {
                C1CI9 c1ci9LIZ = C1CI9.LIZ(R.drawable.__res_0x7f084390, getContext());
                this.d = c1ci9LIZ;
                this.c.setImageDrawable(c1ci9LIZ);
                return;
            }
            return;
        }
        this.c.setActualImageResource(R.drawable.__res_0x7f084385);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        ViewParent parent;
        ViewParent parent2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.v) {
            return super.dispatchTouchEvent(ev);
        }
        int action = ev.getAction();
        if (action != 0) {
            if (action == 2 && LJII(this.f2709t, this.u)) {
                float fAbs = Math.abs(ev.getX() - this.f2709t);
                float fAbs2 = Math.abs(ev.getY() - this.u);
                if (!LJII(ev.getX(), ev.getY())) {
                    ViewParent parent3 = getParent();
                    if (parent3 != null) {
                        parent3.requestDisallowInterceptTouchEvent(false);
                    }
                } else if ((fAbs > this.y || fAbs2 > this.z) && (parent2 = getParent()) != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            this.f2709t = ev.getX();
            this.u = ev.getY();
            if (LJII(ev.getX(), ev.getY()) && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void LJIIIIZZ(ViewSwitcher viewSwitcher, View view) {
        Intrinsics.checkNotNullParameter(viewSwitcher, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        int iIndexOfChild = viewSwitcher.indexOfChild(view);
        if (iIndexOfChild >= 0 && viewSwitcher.getDisplayedChild() != iIndexOfChild) {
            viewSwitcher.setDisplayedChild(iIndexOfChild);
        }
    }

    public final boolean LJII(float f, float f2) {
        if (f > this.w && f2 > this.x && f < getWidth() - this.w && f2 < getHeight() - this.x) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C924510a3a(int i, Context context, AttributeSet attributeSet, ViewGroup viewGroup, VHPreviewContext previewContext) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.a = viewGroup;
        this.b = previewContext;
        this.v = LiveScrollableAreaExp.LIZ().LIZ();
        this.w = UIUtils.dip2Px(context, LiveScrollableAreaExp.LIZ().LJ());
        this.x = UIUtils.dip2Px(context, LiveScrollableAreaExp.LIZ().LIZIZ());
        this.y = UIUtils.dip2Px(context, LiveScrollableAreaExp.LIZ().LIZJ());
        this.z = UIUtils.dip2Px(context, LiveScrollableAreaExp.LIZ().LIZLLL());
        if (((C917550ZsM) LivePreviewStuckOpt.LIZIZ.getValue()).LIZ() && (context instanceof Activity)) {
            Nita nita = Nita.INSTANCE;
            int i2 = A;
            nita.getClass();
            if (Nita.LJIIJJI(i2, null, "LiveGuideEnterBaseView")) {
                C1EWF.LIZIZ(3, "PreviewWidgetProvider", "LiveGuideEnterBaseView命中缓存");
            } else {
                C1EWF.LIZIZ(3, "PreviewWidgetProvider", "LiveGuideEnterBaseView未命中缓存}");
            }
            View viewLIZIZ = C933600aIF.LIZIZ((Activity) context, i2, "LiveGuideEnterBaseView");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("guideView  is  ");
            sb.append(viewLIZIZ);
            C1EWF.LIZIZ(3, "PreviewWidgetProvider", StringBuilderCache.release(sb));
            addView(viewLIZIZ);
            C924540a3d.LIZ();
        } else {
            FrameLayout.inflate(context, A, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rmz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.byu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (LiveGuideProgressBgView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d0e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_d_res_0x7f0a78d7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_g_res_0x7f0a78da);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ViewSwitcher viewSwitcher = (ViewSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f2708m = viewSwitcher;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sad);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_e_res_0x7f0a78d8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_f_res_0x7f0a78d9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        viewSwitcher.setInAnimation(context, R.anim.__res_0x7f0101e7);
        viewSwitcher.setOutAnimation(context, R.anim.__res_0x7f0101e8);
    }
}
