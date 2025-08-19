package X;

import Y.ACListenerS40S0100000_2;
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
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JTd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496700JTd extends RelativeLayout {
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(roundedImageView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0JTc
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
                    RoundedImageView roundedImageView4 = this.a.c;
                    if (roundedImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                        roundedImageView4 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = roundedImageView4.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RoundedImageView roundedImageView5 = this.a.c;
                    if (roundedImageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                        roundedImageView5 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedImageView5, layoutParams);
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
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-723466);
                    String str = this.a.b;
                    if (str != null && str.length() != 0) {
                        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.a.b);
                        bdpLoadImageOptions.placeholder(gradientDrawable);
                        RoundedImageView roundedImageView8 = this.a.c;
                        if (roundedImageView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView8 = null;
                        }
                        bdpLoadImageOptions.into(roundedImageView8);
                        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.a.getContext(), bdpLoadImageOptions);
                    } else {
                        RoundedImageView roundedImageView9 = this.a.c;
                        if (roundedImageView9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mIconImg");
                            roundedImageView9 = null;
                        }
                        roundedImageView9.setBackground(gradientDrawable);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(listener, 3150));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.v.FakeLoadingView", "com_ss_android_ugc_aweme_minigame_impl_merge_bdp_view_FakeLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C496700JTd(BdpTransferActivity context, String str, String str2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d258e, this);
        this.a = str;
        this.b = str2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nlo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.nns);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (RoundedImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.nkl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.q90);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = UIUtils.getScreenHeight(context) / 3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.requestLayout();
    }
}
