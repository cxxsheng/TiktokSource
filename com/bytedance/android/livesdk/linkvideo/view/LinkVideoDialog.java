package com.bytedance.android.livesdk.linkvideo.view;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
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
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LinkVideoDialog extends BaseLiveDialog {
    public final View contentView;
    public boolean isAttached;

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttached = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isAttached = false;
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!this.isAttached) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS834S0100000_3(this, 354));
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void onStart() {
        Window window;
        INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (getWindow() != null && (window = getWindow()) != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
    public void show() {
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (((Activity) context).isFinishing()) {
                return;
            }
        }
        if (isShowing()) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS834S0100000_3(this, 355));
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseLiveDialog baseLiveDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseLiveDialog);
        C1254790ieI.LIZ(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseLiveDialog baseLiveDialog) {
        Intrinsics.checkNotNull(baseLiveDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseLiveDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseLiveDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseLiveDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseLiveDialog baseLiveDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
        } else {
            ModalEventMonitor.record(3, baseLiveDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseLiveDialog);
        if (baseLiveDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseLiveDialog instanceof BottomSheetDialog) || (baseLiveDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseLiveDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseLiveDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseLiveDialog);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        ViewGroup viewGroup;
        super.onCreate(bundle);
        if (this.contentView.getParent() != null) {
            ViewParent parent = this.contentView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.contentView);
            }
        }
        setContentView(this.contentView);
        setCanceledOnTouchOutside(true);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseLiveDialog baseLiveDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_linkvideo_view_LinkVideoDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseLiveDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseLiveDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseLiveDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseLiveDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseLiveDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkVideoDialog(Context context, boolean z, View contentView) {
        super(context, z);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
    }
}
