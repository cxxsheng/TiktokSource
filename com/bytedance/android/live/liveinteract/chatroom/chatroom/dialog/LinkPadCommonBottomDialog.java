package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import X.C0CB7;
import X.C1254790ieI;
import X.C1295704vQ;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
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
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class LinkPadCommonBottomDialog extends CommonStandardBottomDialog {
    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        if (activityLIZ != null && activityLIZ.isFinishing()) {
            C0CB7.LJJJ(activityLIZ.toString());
        } else {
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkPadCommonBottomDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
        if (commonStandardBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonStandardBottomDialog instanceof BottomSheetDialog) || (commonStandardBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonStandardBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonStandardBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_LinkPadCommonBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonStandardBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonStandardBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonStandardBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonStandardBottomDialog));
        }
    }
}
