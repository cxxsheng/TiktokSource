package X;

import Y.ACListenerS16S0200000_2;
import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.CommonFallbackSettings;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kK3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319120kK3 extends BaseUserMaskLayout {
    public final DuxImageView A;
    public final C1319220kKD B;
    public final FrameLayout y;
    public final ConstraintLayout z;

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final int LJII() {
        return R.layout.__res_0x7f0d0a82;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout, X.InterfaceC1321880kOV
    public final void release() {
        super.release();
        C1319220kKD c1319220kKD = this.B;
        Animator animator = c1319220kKD.LJIIIIZZ;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = c1319220kKD.LJIIIZ;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LIZIZ() {
        int screenWidth = UIUtils.getScreenWidth(getContext());
        int screenHeight = UIUtils.getScreenHeight(getContext());
        if (screenWidth > 0 && screenHeight > 0) {
            double d = screenHeight;
            LayoutParamExtensionsKt.LJII((int) ((12 / 812.0d) * d), getRouteBtn());
            double d2 = screenWidth;
            int i = (int) ((315 / 375.0d) * d2);
            int i2 = (int) ((LivePhotoEditExperiments.DEFAULT / 812.0d) * d);
            int i3 = (int) ((55 / 812.0d) * d);
            ConstraintLayout constraintLayout = this.z;
            constraintLayout.getLayoutParams().width = i;
            constraintLayout.getLayoutParams().height = i2;
            LayoutParamExtensionsKt.LJII(i3, constraintLayout);
            FrameLayout frameLayout = this.y;
            frameLayout.getLayoutParams().width = screenWidth;
            int i4 = (int) (i2 * 1.2d);
            frameLayout.getLayoutParams().height = i4;
            LayoutParamExtensionsKt.LJII(i3 - ((int) (i4 * 0.035d)), frameLayout);
            C1319220kKD c1319220kKD = this.B;
            c1319220kKD.LJIILL = i3;
            c1319220kKD.LJIILLIIL = i;
            c1319220kKD.LJIIZILJ = i2;
            getMainTitle().setMaxWidth((int) ((295 / 375.0d) * d2));
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LJIIJ(boolean z) {
        if (z) {
            this.B.LIZ(1000L);
        } else {
            this.B.LIZ(0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LJFF(C1316760kGF model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LJFF(model);
        FrameLayout videoContainer = getVideoContainer();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoContainer, new ACListenerS16S0200000_2(videoContainer, this, 1250));
        DuxImageView duxImageView = this.A;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 1251));
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LJI(C1316760kGF model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LJI(model);
        getMainTitle().setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000"));
        getSubTitle().setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000"));
        getTitleBgMask().setBackground(C1103904Di.LIZ(GradientDrawable.Orientation.TOP_BOTTOM, "#D6000000", "#00000000"));
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.mas.us.wi.WindowUserMaskLayout", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_mask_user_window_WindowUserMaskLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1319120kK3(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32i_res_0x7f0ac2db);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.y = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32j_res_0x7f0ac2dc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.z = constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._31y_res_0x7f0ac2c3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.A = duxImageView;
        this.B = new C1319220kKD(getRoot(), frameLayout, getVideoFrame(), getVideoContainer(), getVideoCover(), constraintLayout, getOperateFrame(), duxImageView);
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LIZ(C1316760kGF model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LIZ(model, z);
        if (z) {
            DuxImageView duxImageView = this.A;
            LayoutParamExtensionsKt.LJII(LayoutParamExtensionsKt.LIZIZ(duxImageView) + getStatusBarHeight(), duxImageView);
            int iLIZIZ = LayoutParamExtensionsKt.LIZIZ(this.z) + getStatusBarHeight();
            LayoutParamExtensionsKt.LJII(iLIZIZ, this.z);
            this.B.LJIILL = iLIZIZ;
            FrameLayout frameLayout = this.y;
            LayoutParamExtensionsKt.LJII(LayoutParamExtensionsKt.LIZIZ(frameLayout) + getStatusBarHeight(), frameLayout);
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LJIIJJI(int i, int i2, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (i2 < getRoot().getHeight() && ((C959510ay2) CommonFallbackSettings.LIZIZ.getValue()).LIZJ()) {
            return;
        }
        C1319220kKD c1319220kKD = this.B;
        c1319220kKD.getClass();
        if (aweme.getVideo() != null) {
            int i3 = c1319220kKD.LJIILLIIL;
            c1319220kKD.LJIIJJI = i;
            c1319220kKD.LJIIL = i2;
            c1319220kKD.LJIILIIL = i3 - i;
            c1319220kKD.LJIILJJIL = ((int) ((r3.getHeight() / r3.getWidth()) * i3)) - i2;
        }
    }
}
