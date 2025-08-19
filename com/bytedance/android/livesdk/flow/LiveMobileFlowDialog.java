package com.bytedance.android.livesdk.flow;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1486070ofK;
import X.C1752906my;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C444040HMp;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ATListenerS616S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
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
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class LiveMobileFlowDialog extends Dialog {
    public static int sDURATION = 300;
    public View buyFlowView;
    public final Cert cert;
    public List<ViewPropertyAnimator> mAnimators;
    public View mContentView;
    public View mRootView;
    public TextView okView;

    public void com_bytedance_android_livesdk_flow_LiveMobileFlowDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_flow_LiveMobileFlowDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_flow_LiveMobileFlowDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        for (ViewPropertyAnimator viewPropertyAnimator : this.mAnimators) {
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
        }
    }

    private void initView() {
        this.mContentView = findViewById(R.id.d0e);
        this.okView = (TextView) findViewById(R.id._0_k_res_0x7f0ab160);
        this.buyFlowView = findViewById(R.id._09y_res_0x7f0ab11e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.okView, new ACListenerS40S0100000_2(this, 696));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.buyFlowView, new ACListenerS43S0100000_6(this, 243));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.okView, new ATListenerS616S0100000_6(this, 6));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.buyFlowView, new ATListenerS616S0100000_6(this, 7));
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        sendEvent("no_wifi_alert");
        this.mRootView.setAlpha(0.0f);
        this.mContentView.setTranslationY(C1752906my.LIZ(getContext(), 20.0f));
        this.mAnimators.add(this.mRootView.animate().alpha(1.0f).setDuration(sDURATION));
        this.mAnimators.add(this.mContentView.animate().translationY(0.0f).setDuration(sDURATION));
        for (ViewPropertyAnimator viewPropertyAnimator : this.mAnimators) {
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.start();
            }
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveMobileFlowDialog liveMobileFlowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveMobileFlowDialog, false);
        }
        liveMobileFlowDialog.com_bytedance_android_livesdk_flow_LiveMobileFlowDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveMobileFlowDialog liveMobileFlowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveMobileFlowDialog, true);
        }
        liveMobileFlowDialog.com_bytedance_android_livesdk_flow_LiveMobileFlowDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveMobileFlowDialog liveMobileFlowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveMobileFlowDialog, false);
        }
        liveMobileFlowDialog.com_bytedance_android_livesdk_flow_LiveMobileFlowDialog__onStop$___twin___();
    }

    public LiveMobileFlowDialog(Context context) {
        super(context, R.style.__res_0x7f120c24);
        this.mAnimators = new ArrayList();
        this.cert = TokenCert.with("bpea-live_mobile_flow_old");
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
        this.mRootView = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a2c, (ViewGroup) null);
        if (getWindow() != null) {
            getWindow().setLayout(-1, -1);
            getWindow().setDimAmount(0.0f);
        }
        setContentView(this.mRootView);
        initView();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public void sendEvent(String str) {
        String strLIZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZLLL().LLIIJI().LIZ();
        HashMap map = new HashMap();
        try {
            map.put("url", URLEncoder.encode(strLIZ, "UTF-8"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.flo.liv450", "sene", "java/lang/Throwable", ProfileManager.VERSION);
            map.put("url", "");
        }
        map.put("telecom_carrier", C444040HMp.LIZ(getContext(), this.cert));
        map.put("enter_from", "live");
        if (TextUtils.equals(str, "no_wifi_byte_free")) {
            map.put("alert_type", "popup");
        }
        C2359291HGy.LIZLLL().sendLog(str, map, new C274780Aj3());
    }
}
