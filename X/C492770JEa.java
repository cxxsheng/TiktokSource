package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarV2;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.minigame.merge.miniapp.experiment.MiniGameUIExperiment;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492770JEa extends RelativeLayout {
    public final String a;
    public final String b;
    public final RoundedImageView c;
    public final TextView d;
    public final View e;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        RoundedImageView roundedImageView = this.c;
        if (roundedImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
            roundedImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(roundedImageView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0JEb
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                RoundedImageView roundedImageView2 = this.a.c;
                TextView textView = null;
                if (roundedImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                    roundedImageView2 = null;
                }
                if (roundedImageView2.getMeasuredHeight() != 0) {
                    RoundedImageView roundedImageView3 = this.a.c;
                    if (roundedImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                        roundedImageView3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(roundedImageView3.getViewTreeObserver(), this);
                    if (MiniGameUIExperiment.LIZ().LIZIZ()) {
                        RoundedImageView roundedImageView4 = this.a.c;
                        if (roundedImageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView4 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = roundedImageView4.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                        this.a.getContext();
                        layoutParams2.width = (int) C496360JRv.LIZIZ(60.0f);
                        this.a.getContext();
                        layoutParams2.height = (int) C496360JRv.LIZIZ(60.0f);
                        this.a.getContext();
                        layoutParams2.topMargin = (int) C496360JRv.LIZIZ(8.0f);
                        RoundedImageView roundedImageView5 = this.a.c;
                        if (roundedImageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView5 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedImageView5, layoutParams2);
                        RoundedImageView roundedImageView6 = this.a.c;
                        if (roundedImageView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView6 = null;
                        }
                        RoundedImageView roundedImageView7 = this.a.c;
                        if (roundedImageView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView7 = null;
                        }
                        roundedImageView6.setCornerRadius(roundedImageView7.getHeight() / 2);
                    } else {
                        float microAppLogoCornerRadiusRatio = BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio();
                        RoundedImageView roundedImageView8 = this.a.c;
                        if (roundedImageView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView8 = null;
                        }
                        float height = microAppLogoCornerRadiusRatio * roundedImageView8.getHeight();
                        RoundedImageView roundedImageView9 = this.a.c;
                        if (roundedImageView9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView9 = null;
                        }
                        roundedImageView9.setCornerRadius((int) height);
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-723466);
                    String str = this.a.b;
                    if (str != null && str.length() != 0) {
                        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.a.b);
                        bdpLoadImageOptions.placeholder(gradientDrawable);
                        RoundedImageView roundedImageView10 = this.a.c;
                        if (roundedImageView10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView10 = null;
                        }
                        bdpLoadImageOptions.into(roundedImageView10);
                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.a.getContext(), bdpLoadImageOptions);
                    } else {
                        RoundedImageView roundedImageView11 = this.a.c;
                        if (roundedImageView11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView11 = null;
                        }
                        roundedImageView11.setBackground(gradientDrawable);
                    }
                    TextView textView2 = this.a.d;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNameTv");
                        textView2 = null;
                    }
                    textView2.setTypeface(Typeface.defaultFromStyle(1));
                    TextView textView3 = this.a.d;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mNameTv");
                    } else {
                        textView = textView3;
                    }
                    String str2 = this.a.a;
                    if (str2 == null) {
                        str2 = "小游戏";
                    }
                    textView.setText(str2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.nlv).setVisibility(8);
                }
            }
        });
    }

    public final void setOnClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(listener, 1241));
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.FakeLoadingView", "com_minigame_merge_miniapp_view_FakeLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C492770JEa(Context context, String str, String str2) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d258f, this);
        this.a = str;
        this.b = str2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nlo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.microa…efault_loading_container)");
        ViewGroup viewGroup4 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BdpTitleBarV2 bdpTitleBarV2LIZ = C0JEW.LIZ(null, null);
        bdpTitleBarV2LIZ.setId(RelativeLayout.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(bdpTitleBarV2LIZ, "com.minigame.merge.miniapp.view.FakeLoadingView.<init>()");
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDefaultLoadingContainer");
            viewGroup = null;
        } else {
            viewGroup = viewGroup4;
        }
        viewGroup.addView(bdpTitleBarV2LIZ.getRootView());
        BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(getContext(), bdpTitleBarV2LIZ.getRootView(), true);
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDefaultLoadingContainer");
            viewGroup2 = null;
        } else {
            viewGroup2 = viewGroup4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.nns);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "mDefaultLoadingContainer….microapp_m_loading_icon)");
        this.c = (RoundedImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDefaultLoadingContainer");
            viewGroup3 = null;
        } else {
            viewGroup3 = viewGroup4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.nkl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "mDefaultLoadingContainer…d.microapp_m_app_name_tv)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDefaultLoadingContainer");
            viewGroup4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.q90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "mDefaultLoadingContainer…game_m_loading_fix_point)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = C492840JEh.LIZIZ(context) / 3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.requestLayout();
    }
}
