package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS58S0100000_21;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.views.AdProgressButton;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.IndicatorData;
import com.ss.android.ugc.aweme.feed.model.NewButtonInfo;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.193K, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193K extends C193T {
    public final View a;
    public final View b;
    public final DmtTextView c;
    public final ImageView d;
    public final DmtTextView e;
    public final AdProgressButton f;
    public final SmartImageView g;
    public final SmartImageView h;
    public SmartImageView i;
    public List<? extends Animator> j;
    public C193N k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f4487m;
    public boolean n;
    public int o;
    public int p;
    public final C879370YUy q;

    @Override // X.C193T
    public final void LIZLLL() {
        this.j = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C193T
    public final void LIZJ() {
        List<? extends Animator> list = this.j;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnimatorList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).pause();
        }
    }

    @Override // X.C193T
    public final void LJ() {
        List<? extends Animator> list = this.j;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnimatorList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).resume();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        String downloadUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        super.onDetachedFromWindow();
        if (this.n) {
            boolean z = false;
            this.n = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unBindDownloadListener  ");
            if (this.f4487m == null) {
                z = true;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            ITTDownloader iTTDownloaderLJIIJ = AppDownloadServiceDelegate.LJIIL().LJIIJ();
            Aweme aweme = this.f4487m;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                downloadUrl = awemeRawAdLIZIZ.getDownloadUrl();
            } else {
                downloadUrl = null;
            }
            iTTDownloaderLJIIJ.unbind(downloadUrl, hashCode());
        }
    }

    @Override // X.C193T
    public final void LIZIZ() throws Resources.NotFoundException {
        this.l = false;
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        layoutParams.width = -2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = (int) UIUtils.sp2px(context, 24.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        this.d.setAlpha(1.0f);
        this.c.setTranslationY(0.0f);
        this.c.setTranslationX(0.0f);
        this.c.setTextSize(2, 12.0f);
        DmtTextView target = this.c;
        Intrinsics.checkNotNullParameter(target, "target");
        ViewGroup.LayoutParams layoutParams2 = target.getLayoutParams();
        layoutParams2.width = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(target, layoutParams2);
        this.e.setAlpha(0.0f);
        this.e.setTranslationX(0.0f);
        this.e.setScaleX(1.0f);
        this.e.setScaleY(1.0f);
        this.f.setAlpha(0.0f);
        this.f.setTranslationX(0.0f);
        this.f.setScaleX(1.0f);
        this.f.setScaleY(1.0f);
        AdProgressButton adProgressButton = this.f;
        adProgressButton.k = false;
        adProgressButton.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(adProgressButton.getContext().getResources(), R.color.__res_0x7f0609af);
        adProgressButton.i = 0;
        adProgressButton.invalidate();
        this.i.setVisibility(4);
        LJIIIZ(this.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060035));
        invalidate();
    }

    @Override // X.C193T
    public void setClickListener(C193N c193n) {
        this.k = c193n;
    }

    public final void LJIIIIZZ(int i) {
        if (!this.l) {
            i = 53;
        }
        C193N c193n = this.k;
        if (c193n != null) {
            c193n.onClick(i);
        }
    }

    @Override // X.C193T, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AdNewButton", "com_ss_android_ugc_aweme_commercialize_views_AdNewButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C193T
    public final void LIZ(Aweme aweme) throws Resources.NotFoundException {
        AwemeRawAd awemeRawAdLIZIZ;
        IndicatorData indicatorData;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemePlayFunModel playFunModel;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.f4487m = aweme;
        this.g.setVisibility(4);
        this.h.setVisibility(4);
        Aweme aweme2 = this.f4487m;
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (playFunModel = awemeRawAdLIZIZ2.getPlayFunModel()) != null) {
            this.i = this.h;
            LJII(playFunModel.getImageInfo(), playFunModel.getNewButtonInfo());
        }
        Aweme aweme3 = this.f4487m;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (indicatorData = awemeRawAdLIZIZ.getIndicatorData()) != null) {
            this.i = this.g;
            LJII(indicatorData.getIndicatorIcon(), indicatorData.getConversionArea());
        }
        float textSize = this.c.getTextSize();
        this.c.setTextSize(2, 13.0f);
        this.e.setMaxWidth(UserPublishActiveness.INVALID_VALUE);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1830930xdY c1830930xdYLIZIZ = C1830920xdX.LIZIZ(context, 1, this.c, this.e);
        this.o = c1830930xdYLIZIZ.LIZ;
        int i = c1830930xdYLIZIZ.LIZIZ;
        this.p = i;
        this.e.setMaxWidth(i);
        View view = this.a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = c1830930xdYLIZIZ.LIZ;
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        this.c.setTextSize(0, textSize);
    }

    @Override // X.C193T
    public final void LJI(boolean z) throws JSONException, Resources.NotFoundException {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!this.l) {
            Aweme aweme = this.f4487m;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C1033110csk c1033110csk = new C1033110csk();
            c1033110csk.LIZ = awemeRawAdLIZIZ;
            c1033110csk.LIZJ = false;
            JSONObject jSONObjectLIZ = c1033110csk.LIZ();
            try {
                jSONObjectLIZ.put("refer", "button");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.log.fee", "logFeedButtonOtherShow", "java/lang/Exception", ProfileManager.VERSION);
            }
            C12YW.LJFF(awemeRawAdLIZIZ, "othershow", jSONObjectLIZ);
        }
        this.l = true;
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        layoutParams.width = this.o;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = (int) UIUtils.sp2px(context, 52.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        this.d.setAlpha(0.0f);
        DmtTextView dmtTextView = this.c;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        dmtTextView.setTranslationY(UIUtils.sp2px(context2, -23.0f));
        this.c.setTranslationX(UIUtils.dip2Px(getContext(), 47.0f));
        DmtTextView dmtTextView2 = this.c;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        dmtTextView2.setTextSize(0, UIUtils.sp2px(context3, 13.0f));
        DmtTextView target = this.c;
        int i = this.p;
        Intrinsics.checkNotNullParameter(target, "target");
        ViewGroup.LayoutParams layoutParams2 = target.getLayoutParams();
        layoutParams2.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(target, layoutParams2);
        this.e.setAlpha(1.0f);
        this.e.setTranslationX(0.0f);
        this.e.setScaleX(1.0f);
        this.e.setScaleY(1.0f);
        this.f.setAlpha(1.0f);
        this.f.setTranslationX(0.0f);
        this.f.setScaleX(1.0f);
        this.f.setScaleY(1.0f);
        if (z) {
            AdProgressButton adProgressButton = this.f;
            adProgressButton.k = true;
            adProgressButton.h = adProgressButton.d;
            adProgressButton.invalidate();
        }
        this.i.setVisibility(0);
        LJIIIZ(this.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0614ed));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0YUy] */
    public C193K(Context context) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Activity activity;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = (!(context instanceof Activity) || (activity = (Activity) context) == null || (viewInflate = AdViewPreloadServiceImpl.LJ().LIZLLL(activity, R.layout.__res_0x7f0d1eca, "FeedAd_AdNewButton", this, true, 0)) == null) ? View.inflate(context, R.layout.__res_0x7f0d1eca, this) : viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zm6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jb1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.button);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        AdProgressButton adProgressButton = (AdProgressButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f = adProgressButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mtk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.g = smartImageView;
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            float fDip2Px = UIUtils.dip2Px(context, 40.0f);
            float fSp2px = UIUtils.sp2px(context, 52.0f);
            int i = (int) fDip2Px;
            marginLayoutParams.width = Math.min(i, marginLayoutParams.width);
            int iMin = Math.min(i, marginLayoutParams.height);
            marginLayoutParams.height = iMin;
            int i2 = (int) ((fSp2px - iMin) / 2);
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, marginLayoutParams);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mtq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        SmartImageView smartImageView2 = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.h = smartImageView2;
        ViewGroup.LayoutParams layoutParams2 = smartImageView2.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            float fDip2Px2 = UIUtils.dip2Px(context, 40.0f);
            float fSp2px2 = UIUtils.sp2px(context, 52.0f);
            int i3 = (int) fDip2Px2;
            marginLayoutParams2.width = Math.min(i3, marginLayoutParams2.width);
            int iMin2 = Math.min(i3, marginLayoutParams2.height);
            marginLayoutParams2.height = iMin2;
            int i4 = (int) ((fSp2px2 - iMin2) / 2);
            marginLayoutParams2.topMargin = i4;
            marginLayoutParams2.bottomMargin = i4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, marginLayoutParams2);
        }
        this.i = smartImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 1703));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS40S0100000_2(this, 1704));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1705));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adProgressButton, new ACListenerS58S0100000_21(this, 14));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 1691));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS40S0100000_2(this, 1694));
        this.q = new Animator.AnimatorListener() { // from class: X.0YUy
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
                this.a.f.LIZJ();
            }
        };
    }

    @Override // X.C193T
    public final void LJFF(int i) {
        ObjectAnimator objectAnimatorOfFloat;
        if (this.l) {
            return;
        }
        C193M c193m = new C193M();
        if (i == 1) {
            c193m.LIZ = 100L;
            c193m.LIZIZ = 250L;
            c193m.LIZJ = 310L;
            c193m.LIZLLL = 280L;
            c193m.LJ = 360L;
            c193m.LJFF = 250L;
            c193m.LJI = 420L;
            c193m.LJII = 230L;
            c193m.LJIIIIZZ = 480L;
            c193m.LJIIIZ = 180L;
            c193m.LJIIJ = 100L;
        } else {
            c193m.LIZ = 100L;
            c193m.LIZIZ = 250L;
            c193m.LIZJ = 310L;
            c193m.LIZLLL = 280L;
            c193m.LJ = 360L;
            c193m.LJFF = 250L;
            c193m.LJI = 420L;
            c193m.LJII = 230L;
            c193m.LJIIIIZZ = 480L;
            c193m.LJIIIZ = 180L;
            c193m.LJIIJ = 100L;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.d, (Property<ImageView, Float>) FrameLayout.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat2.setStartDelay(c193m.LIZ);
        objectAnimatorOfFloat2.setDuration(c193m.LIZIZ);
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        DmtTextView dmtTextView = this.c;
        Property property = FrameLayout.TRANSLATION_Y;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(dmtTextView, (Property<DmtTextView, Float>) property, dmtTextView.getTranslationY(), UIUtils.sp2px(context, -23.0f));
        DmtTextView dmtTextView2 = this.c;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(dmtTextView2, (Property<DmtTextView, Float>) FrameLayout.TRANSLATION_X, dmtTextView2.getTranslationX(), UIUtils.dip2Px(getContext(), 47.0f));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(UIUtils.sp2px(context2, 12.0f), UIUtils.sp2px(context3, 13.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 71));
        ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(this.c.getWidth(), this.p);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 72));
        AnimatorSet animatorSet = new AnimatorSet();
        objectAnimatorOfFloat3.setStartDelay(c193m.LIZJ);
        objectAnimatorOfFloat3.setDuration(c193m.LIZLLL);
        objectAnimatorOfFloat4.setStartDelay(c193m.LIZJ);
        objectAnimatorOfFloat4.setDuration(c193m.LIZLLL);
        valueAnimatorOfFloat.setStartDelay(c193m.LIZJ);
        valueAnimatorOfFloat.setDuration(c193m.LIZLLL);
        valueAnimatorOfInt.setStartDelay(c193m.LIZJ);
        valueAnimatorOfInt.setDuration(c193m.LJIIJ);
        animatorSet.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat3).with(valueAnimatorOfFloat).with(valueAnimatorOfInt);
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.b.getWidth(), this.o);
        Context context4 = this.b.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(this.b.getHeight(), (int) UIUtils.sp2px(context4, 52.0f));
        ValueAnimator valueAnimatorOfObject = ObjectAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060035)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0614ed)));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS192S0100000_4(this, 68));
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS192S0100000_4(this, 69));
        valueAnimatorOfInt3.addUpdateListener(new AUListenerS192S0100000_4(this, 70));
        valueAnimatorOfInt2.setStartDelay(c193m.LJFF);
        valueAnimatorOfInt2.setDuration(c193m.LJ);
        valueAnimatorOfInt3.setStartDelay(c193m.LJFF);
        valueAnimatorOfInt3.setDuration(c193m.LJ);
        valueAnimatorOfObject.setStartDelay(c193m.LJFF);
        valueAnimatorOfObject.setDuration(c193m.LJ);
        animatorSet2.play(valueAnimatorOfInt2).with(valueAnimatorOfInt3).with(valueAnimatorOfObject);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.e, (Property<DmtTextView, Float>) FrameLayout.ALPHA, 0.0f, 1.0f);
        DmtTextView dmtTextView3 = this.e;
        Property property2 = FrameLayout.TRANSLATION_X;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(dmtTextView3, (Property<DmtTextView, Float>) property2, -UIUtils.sp2px(context5, 8.0f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.e, (Property<DmtTextView, Float>) FrameLayout.SCALE_X, 0.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.e, (Property<DmtTextView, Float>) FrameLayout.SCALE_X, 0.5f, 1.0f);
        this.e.setPivotY(0.0f);
        this.e.setPivotX(0.0f);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setStartDelay(c193m.LJI);
        animatorSet3.setDuration(c193m.LJII);
        animatorSet3.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7).with(objectAnimatorOfFloat8);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.f, (Property<AdProgressButton, Float>) FrameLayout.ALPHA, 0.0f, 1.0f);
        AdProgressButton adProgressButton = this.f;
        Property property3 = FrameLayout.TRANSLATION_X;
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(adProgressButton, (Property<AdProgressButton, Float>) property3, -UIUtils.sp2px(context6, 34.0f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(this.f, (Property<AdProgressButton, Float>) FrameLayout.SCALE_X, 0.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(this.f, (Property<AdProgressButton, Float>) FrameLayout.SCALE_X, 0.5f, 1.0f);
        this.f.setPivotY(0.0f);
        this.f.setPivotX(0.0f);
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.setStartDelay(c193m.LJIIIIZZ);
        animatorSet4.setDuration(c193m.LJIIIZ);
        animatorSet4.play(objectAnimatorOfFloat9).with(objectAnimatorOfFloat10).with(objectAnimatorOfFloat11).with(objectAnimatorOfFloat12);
        TimonTransmit.android_animation_Animator_addListener(animatorSet4, this.q);
        List<? extends Animator> list = null;
        if (i == 3) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.i, (Property<SmartImageView, Float>) FrameLayout.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setStartDelay(c193m.LJIIIIZZ);
            objectAnimatorOfFloat.setDuration(c193m.LJIIIZ);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.193L
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.LJI(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    this.a.i.setAlpha(0.0f);
                    this.a.i.setVisibility(0);
                }
            });
        } else {
            objectAnimatorOfFloat = null;
        }
        List<? extends Animator> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat2, animatorSet, animatorSet2, animatorSet3, animatorSet4);
        if (objectAnimatorOfFloat != null) {
            listMutableListOf.add(objectAnimatorOfFloat);
        }
        this.j = listMutableListOf;
        if (listMutableListOf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnimatorList");
        } else {
            list = listMutableListOf;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).start();
        }
    }

    public final void LJIIIZ(View view, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 4.0f));
        gradientDrawable.setColor(i);
        view.setBackground(gradientDrawable);
    }

    public final void LJII(UrlModel urlModel, NewButtonInfo newButtonInfo) throws Resources.NotFoundException {
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.callerId("AdNewButton");
        lightenImageRequestBuilderLoad.into(this.i);
        lightenImageRequestBuilderLoad.display();
        AdDownloadModel adDownloadModel = null;
        if (newButtonInfo != null) {
            this.c.setText(newButtonInfo.getSource());
            this.e.setText(newButtonInfo.getTitle());
            AdProgressButton adProgressButton = this.f;
            String buttonText = newButtonInfo.getButtonText();
            String buttonBackgroundColor = newButtonInfo.getButtonBackgroundColor();
            Aweme aweme = this.f4487m;
            if (aweme != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            adProgressButton.LIZIZ(buttonText, buttonBackgroundColor, C193I.LJII(awemeRawAdLIZIZ2));
        }
        if (!this.n) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindDownloadListener  ");
            if (this.f4487m == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            this.n = true;
            IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
            ITTDownloader iTTDownloaderLJIIJ = iAdAppDownloadServiceLJIIL.LJIIJ();
            Context context = getContext();
            int iHashCode = hashCode();
            AdProgressButton adProgressButton2 = this.f;
            InterfaceC19773912Ic downloadDepend = iAdAppDownloadServiceLJIIL.getDownloadDepend();
            Context context2 = getContext();
            Aweme aweme2 = this.f4487m;
            if (aweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
            } else {
                awemeRawAdLIZIZ = null;
            }
            AdDownloadModel adDownloadModelCreateDownloadModel = downloadDepend.createDownloadModel(context2, awemeRawAdLIZIZ);
            if (adDownloadModelCreateDownloadModel != null) {
                adDownloadModelCreateDownloadModel.setSdkMonitorScene("ad_feed_new_button");
                adDownloadModel = adDownloadModelCreateDownloadModel;
            }
            iTTDownloaderLJIIJ.bind(context, iHashCode, adProgressButton2, adDownloadModel);
        }
    }
}
