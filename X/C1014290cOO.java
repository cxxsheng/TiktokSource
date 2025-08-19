package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.IScreenSizeView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014290cOO extends FrameLayout implements IScreenSizeView {
    public View a;
    public String b;
    public boolean c;
    public long d;

    public final View getView() {
        View view = this.a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            LIZJ();
        }
    }

    private final String getCurrentPageTitle() {
        String str = this.b;
        if (Intrinsics.areEqual(str, "uikit_loading_logo_anim.json")) {
            return "douyin_music";
        }
        if (Intrinsics.areEqual(str, "shopping_loading_bg_slogan_target_dylite.json")) {
            return "shopping";
        }
        return "red_blue_dot";
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a)).cancelAnimation();
    }

    public final void LIZJ() {
        TrackerAttributionWrapper.LIZJ("homepage_ecom_merge_load_show", "com.ss.android.ugc.aweme.feed.ui.CommonTabLoadingBgView", "com.ss.android.ugc.aweme.feed.ui.CommonTabLoadingBgView", "reportExposureEvent", "()V", "0", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_title", getCurrentPageTitle())));
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a)).playAnimation();
    }

    public final void LIZLLL() {
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a)).setFailureListener(new LottieListener() { // from class: X.0cOQ
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                String message;
                Throwable th = (Throwable) obj;
                C1014290cOO c1014290cOO = this.LIZ;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                c1014290cOO.LIZIZ("failed", message);
            }
        });
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a)).addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: X.0cOP
            @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
            public final void onCompositionLoaded(LottieComposition lottieComposition) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                this.LIZ.LIZIZ("success", null);
                View view = this.LIZ.getView();
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p9a);
                }
                LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (lottieAnimationView != null) {
                    lottieAnimationView.removeLottieOnCompositionLoadedListener(this);
                }
            }
        });
        this.b = "";
        LIZIZ("start", null);
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a)).setAnimation("");
    }

    public final void LIZ() {
        if (!this.c) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (Intrinsics.areEqual("uikit_loading_logo_anim.json", this.b)) {
            layoutParams2.width = DensityUtil.dip2px(getContext(), 120.0f);
            layoutParams2.height = DensityUtil.dip2px(getContext(), 120.0f);
            layoutParams2.gravity = 17;
            layoutParams2.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a), layoutParams2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a).requestLayout();
            return;
        }
        if (!Intrinsics.areEqual("shopping_loading_bg_slogan_target_dylite.json", this.b)) {
            return;
        }
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.topMargin = DensityUtil.dip2px(getContext(), 195.0f);
        layoutParams2.setMarginStart(DensityUtil.dip2px(getContext(), 85.0f));
        layoutParams2.setMarginEnd(DensityUtil.dip2px(getContext(), 85.0f));
        layoutParams2.gravity = 49;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a), layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a).requestLayout();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.IScreenSizeView
    public void setUseScreenHeight(int i) {
        this.c = true;
        LIZ();
    }

    public final void setView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.a = view;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            LIZJ();
        } else {
            ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a)).cancelAnimation();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.CommonTabLoadingBgView", "com_ss_android_ugc_aweme_feed_ui_CommonTabLoadingBgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1014290cOO(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d09d0, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a)).setRepeatCount(-1);
        ((LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p9a)).setRepeatMode(1);
    }

    public final void LIZIZ(String str, String str2) {
        long jElapsedRealtime;
        if (Intrinsics.areEqual(str, "start")) {
            this.d = SystemClock.elapsedRealtime();
            jElapsedRealtime = 0;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        }
        TrackerAttributionWrapper.LIZJ("loading_lottie", "com.ss.android.ugc.aweme.feed.ui.CommonTabLoadingBgView", "com.ss.android.ugc.aweme.feed.ui.CommonTabLoadingBgView", "reportLottieEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0", MapsKt__MapsKt.mapOf(TuplesKt.to("status", str), TuplesKt.to("page_title", getCurrentPageTitle()), TuplesKt.to("error_msg", str2), TuplesKt.to("duration", String.valueOf(jElapsedRealtime))));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
    }
}
