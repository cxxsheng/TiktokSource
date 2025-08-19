package com.bytedance.android.livesdk.gift.platform.business.effect.delete;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.annie.view.DoubleColorBallAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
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

/* loaded from: classes34.dex */
public final class AssetCacheCleaningDialog extends Dialog {
    public DoubleColorBallAnimationView mDoubleColorBallAnimationView;

    public void com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final DoubleColorBallAnimationView getMDoubleColorBallAnimationView() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.mDoubleColorBallAnimationView;
        if (doubleColorBallAnimationView != null) {
            return doubleColorBallAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDoubleColorBallAnimationView");
        return null;
    }

    private final void init() {
        setContentView(R.layout.__res_0x7f0d3c24);
        View viewFindViewById = findViewById(R.id.duk);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setMDoubleColorBallAnimationView((DoubleColorBallAnimationView) viewFindViewById);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity != null && !ownerActivity.isFinishing()) {
            try {
                super.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.del3.ass26", "dis", "java/lang/Exception", ProfileManager.VERSION);
            }
            DoubleColorBallAnimationView mDoubleColorBallAnimationView = getMDoubleColorBallAnimationView();
            mDoubleColorBallAnimationView.i = false;
            mDoubleColorBallAnimationView.g = false;
            mDoubleColorBallAnimationView.e = 0.0f;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        Activity ownerActivity;
        if (!isShowing() && (ownerActivity = getOwnerActivity()) != null && !ownerActivity.isFinishing()) {
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
            DoubleColorBallAnimationView mDoubleColorBallAnimationView = getMDoubleColorBallAnimationView();
            mDoubleColorBallAnimationView.LIZ();
            mDoubleColorBallAnimationView.i = true;
            mDoubleColorBallAnimationView.f = true;
            mDoubleColorBallAnimationView.postInvalidate();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        init();
    }

    public final void setMDoubleColorBallAnimationView(DoubleColorBallAnimationView doubleColorBallAnimationView) {
        Intrinsics.checkNotNullParameter(doubleColorBallAnimationView, "<set-?>");
        this.mDoubleColorBallAnimationView = doubleColorBallAnimationView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetCacheCleaningDialog(Activity context) {
        super(context, R.style.__res_0x7f12031e);
        Intrinsics.checkNotNullParameter(context, "context");
        setOwnerActivity(context);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AssetCacheCleaningDialog assetCacheCleaningDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(assetCacheCleaningDialog, false);
        }
        assetCacheCleaningDialog.com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AssetCacheCleaningDialog assetCacheCleaningDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(assetCacheCleaningDialog, true);
        }
        assetCacheCleaningDialog.com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AssetCacheCleaningDialog assetCacheCleaningDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(assetCacheCleaningDialog, false);
        }
        assetCacheCleaningDialog.com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_platform_business_effect_delete_AssetCacheCleaningDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
}
