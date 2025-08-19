package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base;

import X.AbstractC1711206gF;
import X.C07CN;
import X.C07F3;
import X.C07FE;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1283204tP;
import X.C1505605oB;
import X.C1669806Yz;
import X.C1724406iN;
import X.C1738106ka;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayAdaptiveDialogUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class ReplayLandscapeBarrageSettingBaseDialog extends Dialog implements C07FE {
    public static final C07CN Companion = new Object() { // from class: X.07CN
    };
    public final DataCenter dataCenter;
    public final String dialogTag;
    public final Lazy mEnableLayoutOpt$delegate;
    public View mRootView;

    public void com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog__onStop$___twin___() {
        super.onStop();
    }

    public abstract int getLayoutId();

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public String getDialogTag() {
        return this.dialogTag;
    }

    public final View getMRootView() {
        return this.mRootView;
    }

    public final void onResume() {
        C1505605oB.LIZJ(getWindow());
    }

    public final boolean getMEnableLayoutOpt() {
        return ((Boolean) this.mEnableLayoutOpt$delegate.getValue()).booleanValue();
    }

    @Override // android.app.Dialog, android.content.DialogInterface, X.InterfaceC1705106fG
    public void dismiss() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ((ReplayAdaptiveDialogUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class)).LJIILL(getDialogTag());
        super.dismiss();
        C07F3.LIZLLL().LJFF();
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ReplayRoomFragmentScopeUtil.LIZ(C1738106ka.class).getClass();
        return UtilityKotlinExtentionsKt.LIZJ(375);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C07F3.LIZLLL().LIZ();
        C1724406iN.LIZIZ(this.dataCenter);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
        String key = getDialogTag();
        abstractC1711206gFLIZ.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        if (abstractC1711206gFLIZ.LJIIIIZZ() && abstractC1711206gFLIZ.LJ()) {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            MatchRoomLandScapeAnimUtil.LJIJI(key, this, -1);
        }
    }

    public final void setMRootView(View view) {
        this.mRootView = view;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ReplayLandscapeBarrageSettingBaseDialog replayLandscapeBarrageSettingBaseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayLandscapeBarrageSettingBaseDialog, false);
        }
        replayLandscapeBarrageSettingBaseDialog.com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ReplayLandscapeBarrageSettingBaseDialog replayLandscapeBarrageSettingBaseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayLandscapeBarrageSettingBaseDialog, true);
        }
        replayLandscapeBarrageSettingBaseDialog.com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ReplayLandscapeBarrageSettingBaseDialog replayLandscapeBarrageSettingBaseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replayLandscapeBarrageSettingBaseDialog, false);
        }
        replayLandscapeBarrageSettingBaseDialog.com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_base_ReplayLandscapeBarrageSettingBaseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        super.onCreate(bundle);
        this.mRootView = LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) null);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1738106ka.class);
        View view = this.mRootView;
        boolean mEnableLayoutOpt = getMEnableLayoutOpt();
        if (abstractC1711206gFLIZ.LJII() && abstractC1711206gFLIZ.LJFF() && view != null) {
            view.setBackground(null);
        }
        if (mEnableLayoutOpt) {
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f086599);
            }
        } else if (Build.VERSION.SDK_INT > 23) {
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f0872c7);
            }
        } else if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f0863a4);
        }
        View view2 = this.mRootView;
        Intrinsics.checkNotNull(view2);
        setContentView(view2);
        AbstractC1711206gF abstractC1711206gFLIZ2 = ReplayRoomFragmentScopeUtil.LIZ(C1738106ka.class);
        Window window = getWindow();
        abstractC1711206gFLIZ2.getClass();
        if (window != null) {
            window.setLayout(UtilityKotlinExtentionsKt.LIZJ(375), -1);
            window.setDimAmount(0.0f);
            window.setGravity(8388613);
        }
        C1283204tP.LIZ(this);
        View view3 = this.mRootView;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d_f)) != null) {
            ((ReplayAdaptiveDialogUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class)).LJIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View view4 = this.mRootView;
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.f8__res_0x7f0a2c3e)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 575));
        }
        if (getMEnableLayoutOpt()) {
            View viewFindViewById = findViewById(R.id.d_f);
            if (viewFindViewById != null) {
                ReplayRoomFragmentScopeUtil.LIZ(C1738106ka.class).getClass();
                C1669806Yz.LJFF(viewFindViewById, UtilityKotlinExtentionsKt.LIZJ(375));
            }
            View viewFindViewById2 = findViewById(R.id._09c_res_0x7f0ab108);
            if (viewFindViewById2 != null) {
                C1669806Yz.LJFF(viewFindViewById2, UtilityKotlinExtentionsKt.LIZJ(0));
            }
            View viewFindViewById3 = findViewById(R.id._09c_res_0x7f0ab108);
            if (viewFindViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 576));
            }
        }
        AbstractC1711206gF abstractC1711206gFLIZ3 = ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
        getWindow();
        abstractC1711206gFLIZ3.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayLandscapeBarrageSettingBaseDialog(Context context, DataCenter dataCenter) {
        super(context, R.style.__res_0x7f120ba2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.dataCenter = dataCenter;
        this.dialogTag = "ReplayLandscapeBarrageSettingBaseDialog";
        this.mEnableLayoutOpt$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 138));
    }
}
