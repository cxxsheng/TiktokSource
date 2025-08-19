package com.bytedance.android.live.broadcastgame.common.ui;

import X.C06QI;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C1870107Ea;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.common.BottomConfirmAlertDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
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
public final class GameExitConformDialog extends BottomConfirmAlertDialog implements C06QI {
    public static final C1870107Ea Companion = new Object() { // from class: X.07Ea
    };
    public final String from;

    @Override // com.bytedance.android.livesdk.common.BottomConfirmAlertDialog, com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d393f;
    }

    public final String getFrom() {
        return this.from;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show exit dialog from ");
        sb.append(this.from);
        ALogger.i("GameExitConformDialog", StringBuilderCache.release(sb));
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public void setOnCancelBtnClickListener(View.OnClickListener onClickListener) {
        setClickCancelListener(onClickListener);
    }

    @Override // X.C06QI
    public void setOnExitBtnClickListener(View.OnClickListener onClickListener) {
        setClickConfirmListener(onClickListener);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomConfirmAlertDialog bottomConfirmAlertDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomConfirmAlertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomConfirmAlertDialog bottomConfirmAlertDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomConfirmAlertDialog);
        C1254790ieI.LIZ(bottomConfirmAlertDialog);
    }

    public void setCancelAttr(boolean z) {
        setCancelable(z);
        setCanceledOnTouchOutside(z);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomConfirmAlertDialog bottomConfirmAlertDialog) {
        Intrinsics.checkNotNull(bottomConfirmAlertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomConfirmAlertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomConfirmAlertDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomConfirmAlertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomConfirmAlertDialog bottomConfirmAlertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomConfirmAlertDialog);
        } else {
            ModalEventMonitor.record(3, bottomConfirmAlertDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomConfirmAlertDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomConfirmAlertDialog bottomConfirmAlertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomConfirmAlertDialog);
        if (bottomConfirmAlertDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomConfirmAlertDialog instanceof BottomSheetDialog) || (bottomConfirmAlertDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomConfirmAlertDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomConfirmAlertDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomConfirmAlertDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomConfirmAlertDialog bottomConfirmAlertDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_common_ui_GameExitConformDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomConfirmAlertDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomConfirmAlertDialog instanceof Dialog) && bottomConfirmAlertDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomConfirmAlertDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomConfirmAlertDialog instanceof Dialog) && bottomConfirmAlertDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomConfirmAlertDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomConfirmAlertDialog instanceof Dialog) && bottomConfirmAlertDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomConfirmAlertDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomConfirmAlertDialog instanceof Dialog) && bottomConfirmAlertDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomConfirmAlertDialog));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameExitConformDialog(Context context, String from) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1197be);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1197bd);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f1197bc);
        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
        super(context, strLJJIII, strLJJIII2, strLJJIII3);
        this.from = from;
    }
}
