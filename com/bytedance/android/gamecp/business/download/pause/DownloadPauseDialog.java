package com.bytedance.android.gamecp.business.download.pause;

import O.O;
import X.C0WPF;
import X.C0WPG;
import X.C11RY;
import X.C11SF;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1866907Cu;
import X.C19540711Qk;
import X.C19542011Qx;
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
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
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
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DownloadPauseDialog extends Dialog {
    public static final C0WPF Companion = new Object() { // from class: X.0WPF
    };
    public final C19545211Sd convertDownloadInfo;
    public final C0WPG downloadListener;
    public View downloadManageContainer;
    public String downloadManageUrl;
    public View mRootView;
    public final int type;

    public void com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        C1866907Cu.LIZIZ().LIZ();
    }

    public void com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog__onStop$___twin___() {
        super.onStop();
        C1866907Cu.LIZIZ().LIZJ();
    }

    public final void initListener() {
        C19540711Qk.LIZ.LJIIIZ(getContext(), this.convertDownloadInfo, this.downloadListener, false);
    }

    @Override // android.app.Dialog
    public void show() {
        WindowManager.LayoutParams attributes;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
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
        String str;
        String str2;
        View view = this.mRootView;
        if (view != null) {
            if (this.type == 1) {
                str = "mobile_retrieve_page";
            } else {
                str = "wifi_retrieve_page";
            }
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            Intrinsics.checkNotNull(view);
            GamecpTracker.LJIJJLI(this, view, str, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), true, false);
            GamecpTracker.LJIILL(this);
            if (this.type == 1) {
                str2 = "wifi_continue_download";
            } else {
                str2 = "continue_download_btn";
            }
            View viewFindViewById = findViewById(R.id._1td_res_0x7f0ab4ce);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            GamecpTracker.LJIIZILJ(viewFindViewById, str2, MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.0WPC
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
            View viewFindViewById2 = findViewById(R.id._1tc_res_0x7f0ab4cd);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            GamecpTracker.LJIIZILJ(viewFindViewById2, "pause_download", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.0WPD
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
            View view2 = this.downloadManageContainer;
            Intrinsics.checkNotNull(view2);
            GamecpTracker.LJIIZILJ(view2, "manage_download_task", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.0WPE
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
    }

    private final void initView() {
        Long lValueOf;
        C19542011Qx c19542011Qx;
        C19542011Qx c19542011Qx2;
        if (this.type == 1) {
            ((TextView) findViewById(R.id.tv_title)).setText(C826900WPd.LJIIJ(R.string.__res_0x7f11352d));
            ((TextView) findViewById(R.id.tv_content)).setText(C826900WPd.LJIIJ(R.string.__res_0x7f11352a));
            ((TextView) findViewById(R.id._1tc_res_0x7f0ab4cd)).setText(C826900WPd.LJIIJ(R.string.__res_0x7f11352b));
            ((TextView) findViewById(R.id._1td_res_0x7f0ab4ce)).setText(C826900WPd.LJIIJ(R.string.__res_0x7f11352c));
        } else {
            TokenCert tokenCert = DownloadPauseManager.LIZ;
            C19545211Sd c19545211Sd = this.convertDownloadInfo;
            ProgressData progressData = null;
            if (c19545211Sd != null && (c19542011Qx2 = c19545211Sd.LJLJJLL) != null) {
                lValueOf = Long.valueOf(c19542011Qx2.LJIILIIL);
            } else {
                lValueOf = null;
            }
            C19545211Sd c19545211Sd2 = this.convertDownloadInfo;
            if (c19545211Sd2 != null && (c19542011Qx = c19545211Sd2.LJLJJLL) != null) {
                progressData = c19542011Qx.LJIIJ;
            }
            String strLIZIZ = DownloadPauseManager.LIZIZ(lValueOf, progressData, true);
            if (strLIZIZ.length() == 0) {
                strLIZIZ = C826900WPd.LJIIJ(R.string.__res_0x7f113526);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
            }
            ((TextView) findViewById(R.id.tv_title)).setText(C826900WPd.LJIIJ(R.string.__res_0x7f113538));
            ((TextView) findViewById(R.id.tv_content)).setText(strLIZIZ);
            ((TextView) findViewById(R.id._1tc_res_0x7f0ab4cd)).setText(C826900WPd.LJIIJ(R.string.__res_0x7f113537));
            ((TextView) findViewById(R.id._1td_res_0x7f0ab4ce)).setText(C826900WPd.LJIIJ(R.string.__res_0x7f113539));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1tc_res_0x7f0ab4cd), new ACListenerS57S0100000_20(this, 15));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1td_res_0x7f0ab4ce), new ACListenerS57S0100000_20(this, 16));
        this.downloadManageUrl = C11SF.LIZ.getValue().LIZ();
        GameCPLogger.LIZIZ("download_pause_dialog", O.C("config.downloadManageUrl=", this.downloadManageUrl));
        String str = this.downloadManageUrl;
        if (str == null || str.length() == 0) {
            this.downloadManageUrl = "https://apps.bytesfield.com/app/download?from_scene=dygame_pause_dialog";
        }
        View viewFindViewById = findViewById(R.id.ged);
        this.downloadManageContainer = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 82));
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DownloadPauseDialog downloadPauseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadPauseDialog, false);
        }
        downloadPauseDialog.com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DownloadPauseDialog downloadPauseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadPauseDialog, true);
        }
        downloadPauseDialog.com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DownloadPauseDialog downloadPauseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(downloadPauseDialog, false);
        }
        downloadPauseDialog.com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    private final C19545211Sd convertDownloadInfo(C19545211Sd c19545211Sd) {
        try {
            Object objFromJson = GsonHelper.get().fromJson(GsonHelper.get().toJson(c19545211Sd), C19545211Sd.class);
            DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
            ((C19545211Sd) objFromJson).LJIJI = Integer.valueOf(DownloadInfoFactory.LJFF());
            return (C19545211Sd) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.pau1.dow37", "con1dowi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13a1, (ViewGroup) null);
        this.mRootView = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        setContentView(viewInflate);
        initView();
        initTrack();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_download_pause_DownloadPauseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0WPG] */
    public DownloadPauseDialog(final Context context, int i, C19545211Sd c19545211Sd) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
        this.type = i;
        this.convertDownloadInfo = convertDownloadInfo(c19545211Sd);
        this.downloadListener = new C11RY() { // from class: X.0WPG
            public Integer b;

            @Override // X.C11RY, com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJIJJ(int i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("passThrough status = ");
                sb.append(i2);
                GameCPLogger.LIZ("DownloadPauseDialog", StringBuilderCache.release(sb));
                if (i2 == 2) {
                    C19545211Sd c19545211Sd2 = this.c.convertDownloadInfo;
                    if (c19545211Sd2 != null) {
                        c19545211Sd2.LJJZZI = true;
                    }
                    C19540711Qk.LIZ.LIZ(context, c19545211Sd2);
                }
                Integer num = this.b;
                if (num == null) {
                    this.b = Integer.valueOf(i2);
                } else if (i2 != num.intValue()) {
                    C19540711Qk.LIZ.LJIIJ(context, this.c.convertDownloadInfo);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }
        };
    }
}
