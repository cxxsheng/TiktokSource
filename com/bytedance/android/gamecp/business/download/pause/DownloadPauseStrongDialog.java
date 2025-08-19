package com.bytedance.android.gamecp.business.download.pause;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1866907Cu;
import X.C19545211Sd;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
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
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DownloadPauseStrongDialog extends Dialog {
    public final C19545211Sd downloadInfo;
    public View mRootView;

    public void com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        C1866907Cu.LIZIZ().LIZ();
    }

    public void com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog__onStop$___twin___() {
        super.onStop();
        C1866907Cu.LIZIZ().LIZJ();
    }

    private final void initView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1tc_res_0x7f0ab4cd), new ACListenerS40S0100000_2(this, 83));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1td_res_0x7f0ab4ce), new ACListenerS57S0100000_20(this, 17));
    }

    @Override // android.app.Dialog
    public void show() {
        WindowManager.LayoutParams attributes;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = C826900WPd.LIZIZ(280.0f);
            }
        } else {
            attributes = null;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
    }

    private final void initTrack() {
        View view = this.mRootView;
        if (view != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            Intrinsics.checkNotNull(view);
            GamecpTracker.LJIJJLI(this, view, "remind_retrieve_page", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), true, false);
            GamecpTracker.LJIILL(this);
            View viewFindViewById = findViewById(R.id._1td_res_0x7f0ab4ce);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            GamecpTracker.LJIIZILJ(viewFindViewById, "remind_wifi_continue_download", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.07Yw
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
            View viewFindViewById2 = findViewById(R.id._1tc_res_0x7f0ab4cd);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            GamecpTracker.LJIIZILJ(viewFindViewById2, "not_used", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.07Yx
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DownloadPauseStrongDialog downloadPauseStrongDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadPauseStrongDialog, false);
        }
        downloadPauseStrongDialog.com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DownloadPauseStrongDialog downloadPauseStrongDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadPauseStrongDialog, true);
        }
        downloadPauseStrongDialog.com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DownloadPauseStrongDialog downloadPauseStrongDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadPauseStrongDialog, false);
        }
        downloadPauseStrongDialog.com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13a2, (ViewGroup) null);
        this.mRootView = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        setContentView(viewInflate);
        initView();
        initTrack();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseStrongDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadPauseStrongDialog(Context context, C19545211Sd c19545211Sd) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
        this.downloadInfo = c19545211Sd;
    }
}
