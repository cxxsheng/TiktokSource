package com.bytedance.android.livesdk.gift.platform.business.effect.giftview;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1621630sBy;
import X.C1638910sdq;
import X.C1640800sgt;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C315110CGs;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.gl.common.CommonTextureAnimationScene;
import com.bytedance.android.live.core.gl.common.FullScreenWithoutStatusBar;
import com.bytedance.android.live.core.gl.core.FpsStabilizer;
import com.bytedance.android.live.core.gl.core.RenderConstKt;
import com.bytedance.android.live.core.gl.primitive.Color;
import com.bytedance.android.live.core.gl.util.ExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FlyMicDialog extends Dialog {
    public static final C315110CGs Companion = new Object() { // from class: X.0CGs
    };
    public FpsStabilizer fpsStabilizerFront;
    public FrameLayout layout;
    public CommonTextureAnimationScene mGLFlyMicOverMP4Scene;
    public GLSurfaceView mGLFlyMicOverMP4View;

    public void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final FrameLayout getLayoutView() {
        return this.layout;
    }

    private final void destroyRenderView() {
        FpsStabilizer fpsStabilizer = this.fpsStabilizerFront;
        if (fpsStabilizer != null) {
            fpsStabilizer.onPause();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        destroyRenderView();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C1638910sdq.LIZ("FlyMicDialog", "dismiss: dismiss dialog");
        super.dismiss();
    }

    public final GLSurfaceView getRenderView() {
        GLSurfaceView gLSurfaceView = this.mGLFlyMicOverMP4View;
        if (gLSurfaceView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4View");
            return null;
        }
        return gLSurfaceView;
    }

    @Override // android.app.Dialog
    public void show() {
        WindowManager.LayoutParams attributes;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window2 = getWindow();
        if (window2 != null) {
            attributes = window2.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
            }
        } else {
            attributes = null;
        }
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setGravity(80);
        }
        if (((Boolean) C1640800sgt.LJJIFFI.getValue(null, C1640800sgt.LIZ[24])).booleanValue() && (window = getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setAttributes(attributes);
        }
    }

    private final void initRenderView() {
        GLSurfaceView gLSurfaceView = null;
        this.mGLFlyMicOverMP4Scene = new CommonTextureAnimationScene(null, 1, null);
        View viewFindViewById = findViewById(R.id.sti);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        GLSurfaceView gLSurfaceView2 = (GLSurfaceView) viewFindViewById;
        this.mGLFlyMicOverMP4View = gLSurfaceView2;
        if (gLSurfaceView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4View");
            gLSurfaceView2 = null;
        }
        UtilityKotlinExtentionsKt.LJIL(gLSurfaceView2);
        CommonTextureAnimationScene commonTextureAnimationScene = this.mGLFlyMicOverMP4Scene;
        if (commonTextureAnimationScene == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4Scene");
            commonTextureAnimationScene = null;
        }
        GLSurfaceView gLSurfaceView3 = this.mGLFlyMicOverMP4View;
        if (gLSurfaceView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4View");
            gLSurfaceView3 = null;
        }
        commonTextureAnimationScene.setOpenGLScreen(new FullScreenWithoutStatusBar(gLSurfaceView3));
        GLSurfaceView gLSurfaceView4 = this.mGLFlyMicOverMP4View;
        if (gLSurfaceView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4View");
            gLSurfaceView4 = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommonTextureAnimationScene commonTextureAnimationScene2 = this.mGLFlyMicOverMP4Scene;
        if (commonTextureAnimationScene2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4Scene");
            commonTextureAnimationScene2 = null;
        }
        ExtensionsKt.initSurfaceTransparent(gLSurfaceView4, context, commonTextureAnimationScene2, new Color(0.0f, 0.0f, 0.0f, 0.0f));
        GLSurfaceView gLSurfaceView5 = this.mGLFlyMicOverMP4View;
        if (gLSurfaceView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4View");
            gLSurfaceView5 = null;
        }
        this.fpsStabilizerFront = new FpsStabilizer(gLSurfaceView5, 60.0f);
        CommonTextureAnimationScene commonTextureAnimationScene3 = this.mGLFlyMicOverMP4Scene;
        if (commonTextureAnimationScene3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4Scene");
            commonTextureAnimationScene3 = null;
        }
        GLSurfaceView gLSurfaceView6 = this.mGLFlyMicOverMP4View;
        if (gLSurfaceView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4View");
            gLSurfaceView6 = null;
        }
        RenderConstKt.setScene(gLSurfaceView6, commonTextureAnimationScene3);
        FpsStabilizer fpsStabilizer = this.fpsStabilizerFront;
        if (fpsStabilizer != null) {
            GLSurfaceView gLSurfaceView7 = this.mGLFlyMicOverMP4View;
            if (gLSurfaceView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGLFlyMicOverMP4View");
            } else {
                gLSurfaceView = gLSurfaceView7;
            }
            RenderConstKt.setFpsStabilizer(gLSurfaceView, fpsStabilizer);
        }
        FpsStabilizer fpsStabilizer2 = this.fpsStabilizerFront;
        if (fpsStabilizer2 != null) {
            fpsStabilizer2.onResume();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FlyMicDialog flyMicDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(flyMicDialog, false);
        }
        flyMicDialog.com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FlyMicDialog flyMicDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(flyMicDialog, true);
        }
        flyMicDialog.com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FlyMicDialog flyMicDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(flyMicDialog, false);
        }
        flyMicDialog.com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlyMicDialog(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_giftview_FlyMicDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3fa2);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 16);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 8);
        }
        if (C1640800sgt.LJ() && (window = getWindow()) != null) {
            window.setType(1);
        }
        this.layout = (FrameLayout) findViewById(R.id.jzc);
        if (((Boolean) C1640800sgt.LJJIIZI.getValue(null, C1640800sgt.LIZ[30])).booleanValue()) {
            initRenderView();
        }
    }
}
