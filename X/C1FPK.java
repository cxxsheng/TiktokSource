package X;

import Y.ACListenerS40S0100000_2;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.specact.pendant.setting.PendantAnimationFixAb;
import com.ss.android.ugc.aweme.specact.pendant.view.AlphaVideoPendant;
import com.ss.android.ugc.aweme.specact.pendant.view.LottiePendant;
import com.ss.android.ugc.aweme.specact.pendant.view.OptimizedLottieAnimationView;
import com.ss.android.ugc.aweme.specact.pendant.view.PendantCanDrag;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FPK, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FPK extends FloatViewLayout implements C1FPM, C1FPN {
    public final View q;
    public final View r;
    public final C1FPS s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<Unit> f4873t;

    private final void setPendantType(int i) {
    }

    public final View getContent() {
        return this.r;
    }

    private final boolean getCollapsing() {
        C1FPS c1fps = this.s;
        if (c1fps != null) {
            return c1fps.q;
        }
        return false;
    }

    public final boolean LJIJJLI() {
        C1FPS c1fps = this.s;
        if (c1fps == null || !c1fps.LJI()) {
            return false;
        }
        return true;
    }

    public final boolean getAttachToEdgeLeft() {
        C1FPS c1fps = this.s;
        if (c1fps != null) {
            return c1fps.z;
        }
        return true;
    }

    public final boolean getClosed() {
        C1FPS c1fps = this.s;
        if (c1fps != null) {
            return c1fps.f4874m;
        }
        return false;
    }

    public final boolean getCollapsed() {
        C1FPS c1fps = this.s;
        if (c1fps != null) {
            return c1fps.o;
        }
        return false;
    }

    @Override // X.C1FPN
    public boolean getTimeLimitState() {
        C1FPN c1fpn;
        C1FPM c1fpm = this.s;
        if ((c1fpm instanceof C1FPN) && (c1fpn = (C1FPN) c1fpm) != null) {
            return c1fpn.getTimeLimitState();
        }
        return false;
    }

    public void setPendantDisable(boolean z) {
        C1FPS c1fps = this.s;
        if (c1fps != null) {
            c1fps.r = z;
        }
    }

    public final void LJIJJ(Function0<Unit> function0) {
        setCanDrag(PendantCanDrag.LIZ());
        C1FPS c1fps = this.s;
        if (c1fps != null) {
            c1fps.LJFF(function0);
        }
    }

    public void setTextColor(int i) {
        C1FPS c1fps = this.s;
        if (c1fps != null) {
            c1fps.l.setTextColor(i);
        }
    }

    @Override // X.C1FPN
    public void setTimeLimitState(boolean z) {
        C1FPN c1fpn;
        C1FPM c1fpm = this.s;
        if ((c1fpm instanceof C1FPN) && (c1fpn = (C1FPN) c1fpm) != null) {
            c1fpn.setTimeLimitState(z);
        }
    }

    public final void setAttachToEdgeLeft(boolean z) {
        boolean z2;
        C1FPS c1fps = this.s;
        if (c1fps != null) {
            if (c1fps.z != z) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1fps.z = z;
            c1fps.LIZJ(z, c1fps.o);
            if (z2) {
                c1fps.LJII(z);
            }
        }
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout, com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.UniversalPendantView", "com_ss_android_ugc_aweme_specact_pendant_UniversalPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1FPM
    public final void LJ(C1FPG resConfig, InterfaceC2310391FOw interfaceC2310391FOw) {
        Intrinsics.checkNotNullParameter(resConfig, "resConfig");
        C1FPS c1fps = this.s;
        if (c1fps != null) {
            c1fps.LJ(resConfig, interfaceC2310391FOw);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FPK(int i, final C1FPX configure, final Context context, FragmentActivity fragmentActivity) throws Throwable {
        C1FPS lottiePendant;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        View content = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d05e5, this, true);
        this.q = content;
        if (!PendantAnimationFixAb.LIZ()) {
            content = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.s93);
            content.setVisibility(8);
        }
        this.r = content;
        final SmartImageView bigImage = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.bzi);
        final SmartImageView smallImage = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.yly);
        OptimizedLottieAnimationView bigLottie = (OptimizedLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.bzj);
        OptimizedLottieAnimationView smallLottie = (OptimizedLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.yl4);
        AlphaVideoView bigAlphaVideoView = (AlphaVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.bzk);
        AlphaVideoView smallAlphaVideoView = (AlphaVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.yl5);
        final View closeBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.c_x_res_0x7f0a19ab);
        final RelativeLayout capsule = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.c2w);
        AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(460);
        this.f4873t = aFLambdaS348S0000000_50;
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            int iDip2Px = (int) (UIUtils.dip2Px(getContext(), 100.0f) * 1.0f);
            int iDip2Px2 = (int) (UIUtils.dip2Px(getContext(), 12.0f) * 1.0f);
            int iDip2Px3 = (int) (UIUtils.dip2Px(getContext(), 40.0f) * 1.0f);
            int iDip2Px4 = (int) (UIUtils.dip2Px(getContext(), 134.0f) * 1.0f);
            Intrinsics.checkNotNullExpressionValue(bigImage, "bigImage");
            C1149970fvE.LJII(iDip2Px, iDip2Px, bigImage);
            Intrinsics.checkNotNullExpressionValue(bigLottie, "bigLottie");
            C1149970fvE.LJII(iDip2Px, iDip2Px, bigLottie);
            Intrinsics.checkNotNullExpressionValue(smallImage, "smallImage");
            C1149970fvE.LJII(iDip2Px3, iDip2Px4, smallImage);
            Intrinsics.checkNotNullExpressionValue(smallLottie, "smallLottie");
            C1149970fvE.LJII(iDip2Px3, iDip2Px4, smallLottie);
            Intrinsics.checkNotNullExpressionValue(closeBtn, "closeBtn");
            C1149970fvE.LJII(iDip2Px3, iDip2Px3, closeBtn);
            closeBtn.setPadding(iDip2Px2, 0, 0, iDip2Px2);
        }
        configure.LJII = aFLambdaS348S0000000_50;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        lottiePendant = null;
                    } else {
                        CampaignLogger.INSTANCE.d("newpendant", "UniversalPendantView: init AlphaVideoPendant");
                        Intrinsics.checkNotNullExpressionValue(content, "content");
                        Intrinsics.checkNotNullExpressionValue(bigAlphaVideoView, "bigAlphaVideoView");
                        Intrinsics.checkNotNullExpressionValue(smallAlphaVideoView, "smallAlphaVideoView");
                        Intrinsics.checkNotNullExpressionValue(closeBtn, "closeBtn");
                        Intrinsics.checkNotNullExpressionValue(capsule, "capsule");
                        lottiePendant = new AlphaVideoPendant(context, fragmentActivity, content, bigAlphaVideoView, smallAlphaVideoView, closeBtn, capsule, configure);
                    }
                } else {
                    CampaignLogger.INSTANCE.d("newpendant", "UniversalPendantView: init LottiePendant");
                    Intrinsics.checkNotNullExpressionValue(content, "content");
                    Intrinsics.checkNotNullExpressionValue(bigLottie, "bigLottie");
                    Intrinsics.checkNotNullExpressionValue(smallLottie, "smallLottie");
                    Intrinsics.checkNotNullExpressionValue(closeBtn, "closeBtn");
                    Intrinsics.checkNotNullExpressionValue(capsule, "capsule");
                    lottiePendant = new LottiePendant(context, content, bigLottie, smallLottie, closeBtn, capsule, configure);
                }
            } else {
                Intrinsics.checkNotNullExpressionValue(content, "content");
                Intrinsics.checkNotNullExpressionValue(bigImage, "bigImage");
                Intrinsics.checkNotNullExpressionValue(smallImage, "smallImage");
                Intrinsics.checkNotNullExpressionValue(closeBtn, "closeBtn");
                Intrinsics.checkNotNullExpressionValue(capsule, "capsule");
                final View view = content;
                lottiePendant = new C1FPE(context, view, bigImage, smallImage, closeBtn, capsule, configure) { // from class: X.1FPI
                    @Override // X.C1FPS
                    public final void LIZIZ() {
                    }

                    @Override // X.C1FPE
                    public final void LJIILJJIL(LightenImageRequestBuilder builder) {
                        Intrinsics.checkNotNullParameter(builder, "builder");
                        builder.autoPlayAnimations(true);
                        builder.bitmapConfig(Bitmap.Config.ARGB_8888);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, view, bigImage, smallImage, closeBtn, capsule, configure);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(view, "content");
                        Intrinsics.checkNotNullParameter(bigImage, "bigImageView");
                        Intrinsics.checkNotNullParameter(smallImage, "smallImageView");
                        Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
                        Intrinsics.checkNotNullParameter(capsule, "capsule");
                        Intrinsics.checkNotNullParameter(configure, "configure");
                    }
                };
            }
        } else {
            Intrinsics.checkNotNullExpressionValue(content, "content");
            Intrinsics.checkNotNullExpressionValue(bigImage, "bigImage");
            Intrinsics.checkNotNullExpressionValue(smallImage, "smallImage");
            Intrinsics.checkNotNullExpressionValue(closeBtn, "closeBtn");
            Intrinsics.checkNotNullExpressionValue(capsule, "capsule");
            final View view2 = content;
            lottiePendant = new C1FPE(context, view2, bigImage, smallImage, closeBtn, capsule, configure) { // from class: X.1FPF
                public List<String> D;
                public List<String> E;
                public final ValueAnimator F;

                @Override // X.C1FPS
                public final void LIZIZ() {
                    ValueAnimator valueAnimator = this.F;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }

                @Override // X.C1FPE, X.C1FPM
                public final void LJ(C1FPG resConfigure, InterfaceC2310391FOw interfaceC2310391FOw) {
                    Intrinsics.checkNotNullParameter(resConfigure, "resConfigure");
                    List<String> list = null;
                    super.LJ(resConfigure, null);
                    List<String> listEmptyList = resConfigure.LJIIIZ;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    this.D = listEmptyList;
                    List<String> listEmptyList2 = resConfigure.LJIIJ;
                    if (listEmptyList2 == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    this.E = listEmptyList2;
                    List<String> list2 = this.D;
                    if (list2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bigPngUrlList");
                        list2 = null;
                    }
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        Lighten.load((String) it.next()).loadBitmap();
                    }
                    List<String> list3 = this.E;
                    if (list3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("smallPngUrlList");
                    } else {
                        list = list3;
                    }
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        Lighten.load((String) it2.next()).loadBitmap();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, view2, bigImage, smallImage, closeBtn, capsule, configure);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(view2, "content");
                    Intrinsics.checkNotNullParameter(bigImage, "bigImageView");
                    Intrinsics.checkNotNullParameter(smallImage, "smallImageView");
                    Intrinsics.checkNotNullParameter(closeBtn, "closeBtn");
                    Intrinsics.checkNotNullParameter(capsule, "capsule");
                    Intrinsics.checkNotNullParameter(configure, "configure");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bzn);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yl9);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(configure, 4039));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(configure, 4040));
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0);
                    Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
                    this.F = valueAnimatorOfInt;
                }
            };
        }
        this.s = lottiePendant;
        setFpsGroup("fps_pendant_switch");
    }
}
