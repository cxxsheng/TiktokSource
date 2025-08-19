package X;

import Y.AConsumerS109S0100000_22;
import Y.AUListenerS220S0200000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.entertip.view.LiveGuideProgressBgView;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0a3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924520a3b extends C924510a3a implements InterfaceC920470Zx4 {
    public final C920440Zx1 B;
    public final ViewSwitcher C;
    public boolean D;
    public ValueAnimator E;
    public final TextView F;
    public final TextView G;
    public boolean H;
    public Disposable I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2710J;
    public final ViewSwitcher K;
    public final SmartImageView L;

    @Override // X.C924510a3a, X.InterfaceC920560ZxD
    public View getView() {
        return this;
    }

    @Override // X.C924510a3a, X.InterfaceC920560ZxD
    public final void reset() {
        super.reset();
        LIZLLL();
    }

    @Override // X.InterfaceC920470Zx4
    public final void LIZLLL() {
        if (!this.D) {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            LJIIIIZZ(this.C, getNormalContentView());
            getPreviewBgView().LIZJ();
            this.E = null;
            this.D = true;
        }
    }

    public final void setPrepareAutoTip(String str) {
        if (str == null) {
            return;
        }
        this.F.setText(str);
        this.H = false;
    }

    public final void setPrepareAutoIcon(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.L.setVisibility(0);
        SmartImageView smartImageView = this.L;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(url);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        smartImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    @Override // X.C924510a3a, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent17.v.LiveGuideAutoEnterView", "com_ss_android_ugc_aweme_feed_widget_enterguidearea_view_LiveGuideAutoEnterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPrepareAutoRollingTips(List<String> list) {
        if (list == null || list.size() < 2) {
            return;
        }
        this.F.setText(list.get(0));
        this.G.setText(list.get(1));
        this.H = true;
    }

    @Override // X.InterfaceC920470Zx4
    public final void LJ(final Function1<? super Boolean, Unit> function1) {
        if (this.E != null) {
            return;
        }
        LiveGuideProgressBgView.LIZLLL(getPreviewBgView(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#19FFFFFF")), Float.valueOf(C915890Zpg.LIZ(2)));
        this.C.showNext();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1000);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.setStartDelay(400L);
        valueAnimatorOfInt.setDuration(this.B.LIZ() * 1000);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.03ks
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
                        return;
                    }
                    return;
                }
                Function1<Boolean, Unit> function13 = function1;
                if (function13 == null) {
                    return;
                }
                function13.invoke(Boolean.FALSE);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation, z);
                this.a = false;
            }
        });
        valueAnimatorOfInt.addUpdateListener(new AUListenerS220S0200000_22(this, valueAnimatorOfInt, 0));
        valueAnimatorOfInt.start();
        this.E = valueAnimatorOfInt;
        this.D = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C924520a3b(Context context, ViewGroup viewGroup, C920440Zx1 autoEnterConfig, VHPreviewContext previewContext) {
        super(0, context, null, viewGroup, previewContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(autoEnterConfig, "autoEnterConfig");
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.B = autoEnterConfig;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kft);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewSwitcher viewSwitcher = (ViewSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.C = viewSwitcher;
        this.D = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uf__res_0x7f0a8658);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.F = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uf__res_0x7f0a8659);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.G = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uf_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ViewSwitcher viewSwitcher2 = (ViewSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.K = viewSwitcher2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uf__res_0x7f0a8656);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.L = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        viewSwitcher.setInAnimation(context, R.anim.__res_0x7f0101e7);
        viewSwitcher.setOutAnimation(context, R.anim.__res_0x7f0101e8);
        viewSwitcher2.setInAnimation(context, R.anim.__res_0x7f0101e7);
        viewSwitcher2.setOutAnimation(context, R.anim.__res_0x7f0101e8);
        Animation inAnimation = viewSwitcher.getInAnimation();
        if (inAnimation != null) {
            inAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0a3c
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    Animation animation2;
                    C924520a3b c924520a3b = this.a;
                    if (c924520a3b.H) {
                        C922050Zzc unRecyclableData = c924520a3b.getUnRecyclableData();
                        if ((unRecyclableData != null && unRecyclableData.LJIILJJIL) || c924520a3b.f2710J) {
                            return;
                        }
                        Animation animation3 = c924520a3b.K.getAnimation();
                        if (animation3 != null && animation3.hasStarted() && ((animation2 = c924520a3b.K.getAnimation()) == null || !animation2.hasEnded())) {
                            return;
                        }
                        c924520a3b.f2710J = true;
                        c924520a3b.I = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(c924520a3b, BuildConfig.VERSION_CODE), 187), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(c924520a3b, 505), 187));
                    }
                }
            });
        }
    }
}
