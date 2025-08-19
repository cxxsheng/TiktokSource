package com.bytedance.android.live.revlink.impl.pk.ui;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1752906my;
import X.C1865307Ce;
import X.C1944407cl;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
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

/* loaded from: classes34.dex */
public final class LinkAlertDialog extends Dialog {
    public final int WIDTH;
    public final C1944407cl mBuilder;

    public void com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void show() {
        WindowManager.LayoutParams attributes;
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (getWindow() != null) {
            Window window = getWindow();
            if (window != null) {
                attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.width = (int) C1752906my.LIZ(getContext(), this.WIDTH);
                    attributes.height = -2;
                    attributes.gravity = 17;
                }
            } else {
                attributes = null;
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LinkAlertDialog linkAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(linkAlertDialog, false);
        }
        linkAlertDialog.com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LinkAlertDialog linkAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(linkAlertDialog, true);
        }
        linkAlertDialog.com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LinkAlertDialog linkAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(linkAlertDialog, false);
        }
        linkAlertDialog.com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_live_revlink_impl_pk_ui_LinkAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a55, (ViewGroup) null);
        setContentView(viewInflate);
        setCancelable(false);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title)).setText(this.mBuilder.LIZIZ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nhr)).setText(this.mBuilder.LIZJ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cjz)).setText(this.mBuilder.LJ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cnd)).setText(this.mBuilder.LJI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cjz), new ACListenerS41S0100000_3(this, 471));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cnd), new ACListenerS41S0100000_3(this, 472));
    }

    public LinkAlertDialog(Context context, C1944407cl c1944407cl) {
        super(context, R.style.__res_0x7f120bfa);
        this.mBuilder = c1944407cl;
        this.WIDTH = 280;
    }

    public static final void onCreate$lambda$0(LinkAlertDialog linkAlertDialog, View view) {
        DialogInterface.OnClickListener onClickListener = linkAlertDialog.mBuilder.LIZLLL;
        if (onClickListener != null) {
            onClickListener.onClick(linkAlertDialog, 0);
        }
    }

    public static final void onCreate$lambda$1(LinkAlertDialog linkAlertDialog, View view) {
        DialogInterface.OnClickListener onClickListener = linkAlertDialog.mBuilder.LJFF;
        if (onClickListener != null) {
            onClickListener.onClick(linkAlertDialog, 1);
        }
    }
}
