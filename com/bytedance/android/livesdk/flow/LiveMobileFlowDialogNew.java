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
import Y.ACListenerS43S0100000_6;
import Y.ATListenerS616S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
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
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class LiveMobileFlowDialogNew extends Dialog {
    public View buyFlowView;
    public final Cert cert;
    public List<ViewPropertyAnimator> mAnimators;
    public View mContentView;
    public Handler mHandler;
    public View mRootView;
    public Runnable mRunnable;

    public void com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        for (ViewPropertyAnimator viewPropertyAnimator : this.mAnimators) {
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
        }
        super.dismiss();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (isShowing()) {
            dismiss();
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.mRunnable);
        }
    }

    private void initView() {
        this.mContentView = findViewById(R.id.d0e);
        View viewFindViewById = findViewById(R.id._09y_res_0x7f0ab11e);
        this.buyFlowView = viewFindViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS43S0100000_6(this, 244));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.buyFlowView, new ATListenerS616S0100000_6(this, 8));
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        sendEvent("no_wifi_toast");
        this.mRootView.setAlpha(0.0f);
        this.mContentView.setTranslationY(C1752906my.LIZ(getContext(), 20.0f));
        this.mAnimators.add(this.mRootView.animate().alpha(1.0f).setDuration(300L));
        this.mAnimators.add(this.mContentView.animate().translationY(0.0f).setDuration(300L));
        for (ViewPropertyAnimator viewPropertyAnimator : this.mAnimators) {
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.start();
            }
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.postDelayed(this.mRunnable, 4000L);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveMobileFlowDialogNew liveMobileFlowDialogNew) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveMobileFlowDialogNew, false);
        }
        liveMobileFlowDialogNew.com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveMobileFlowDialogNew liveMobileFlowDialogNew) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveMobileFlowDialogNew, true);
        }
        liveMobileFlowDialogNew.com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveMobileFlowDialogNew liveMobileFlowDialogNew) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveMobileFlowDialogNew, false);
        }
        liveMobileFlowDialogNew.com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public LiveMobileFlowDialogNew(Context context) {
        super(context, R.style.__res_0x7f120c24);
        this.mRunnable = new Runnable() { // from class: X.0Bcz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        };
        this.mAnimators = new ArrayList();
        this.cert = TokenCert.with("bpea-live_mobile_flow_new");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveMobileFlowDialogNew_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
        this.mRootView = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a2d, (ViewGroup) null);
        if (getWindow() != null) {
            getWindow().setLayout(-2, -2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 8);
            getWindow().setDimAmount(0.0f);
        }
        setContentView(this.mRootView);
        initView();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_flow_LiveMobileFlowDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.flo.liv579", "sene", "java/lang/Exception", ProfileManager.VERSION);
            map.put("url", "");
        }
        map.put("telecom_carrier", C444040HMp.LIZ(getContext(), this.cert));
        map.put("enter_from", "live");
        if (TextUtils.equals(str, "no_wifi_byte_free")) {
            map.put("alert_type", "toast");
        }
        C2359291HGy.LIZLLL().sendLog(str, map, new C274780Aj3());
    }
}
