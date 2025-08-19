package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting;

import X.AnonymousClass0731;
import X.C1254790ieI;
import X.C1283204tP;
import X.C1678306aw;
import X.C1704406f9;
import X.C1721806hx;
import X.C1738106ka;
import X.C1740206kv;
import X.C183P;
import X.C183Q;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC1705106fG;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayLandscapeBarrageSettingBaseDialog;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSetting;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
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
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSLandscapeBarrageSettingDialog extends ReplayLandscapeBarrageSettingBaseDialog implements InterfaceC1705106fG {
    public Button defaultButton;
    public final Context mContext;
    public Disposable mDisposable;
    public NestedScrollView mSettingScrollView;
    public long mStartTime;
    public ReplayBarrageSetting setting;
    public View tvBlankArea;

    public final Context getMContext() {
        return this.mContext;
    }

    @Override // X.InterfaceC1705106fG
    public void onDestroy() {
        Disposable disposable = this.mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayLandscapeBarrageSettingBaseDialog
    public int getLayoutId() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        return ((C1738106ka) ReplayRoomFragmentScopeUtil.LIZ(C1738106ka.class)).LJIIZILJ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayLandscapeBarrageSettingBaseDialog, android.app.Dialog
    public void onStop() {
        storeLocalSetting(this.setting);
        super.onStop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1705106fG
    public boolean isDialogShowing() {
        if (this instanceof DialogFragment) {
            return ((Fragment) this).isVisible();
        }
        return isShowing();
    }

    public final void sendBarrageSettingDefultClick() {
        C1721806hx.LIZ(getDataCenter()).LIZLLL("landscape_barrage_settings_default_setting_click", null, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayLandscapeBarrageSettingBaseDialog, android.app.Dialog, android.content.DialogInterface, X.InterfaceC1705106fG
    public void dismiss() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        ReplayCommentStatisticLog.LJI(System.currentTimeMillis() - this.mStartTime, getDataCenter());
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ != null && (interfaceC1162204ZtBl1 = replayBarrageSettingDataContextLIZ.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(Boolean.FALSE);
        }
        super.dismiss();
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayLandscapeBarrageSettingBaseDialog, android.app.Dialog
    public void show() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.mStartTime = System.currentTimeMillis();
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL("shield_comments_set_panel_show", ReplayCommentStatisticLog.LIZ(dataCenter), new Object[0]);
        }
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ != null && (interfaceC1162204ZtBl1 = replayBarrageSettingDataContextLIZ.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(Boolean.TRUE);
        }
    }

    private final void init() {
        ReplayBarrageSetting replayBarrageSetting;
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        Pair pairLIZ = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(117));
        ReplayBarrageSettingDataContext replayBarrageSettingDataContext = (ReplayBarrageSettingDataContext) pairLIZ.getFirst();
        this.mDisposable = (Disposable) pairLIZ.getSecond();
        C183Q.LIZ("ReplayBarrageSettingDataContext", replayBarrageSettingDataContext);
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = getDataCenter();
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) replayBarrageSettingDataContext.c.LIZ(replayBarrageSettingDataContext, ReplayBarrageSettingDataContext.g[1]);
        C1678306aw value = null;
        if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
            value = interfaceC1702406epBl1.getValue();
        }
        interfaceC1702506eq.LIZLLL(value);
        ReplayBarrageSetting replayBarrageSettingLIZ = AnonymousClass0731.LJIIIIZZ.LIZ();
        this.setting = replayBarrageSettingLIZ;
        if (replayBarrageSettingLIZ == null || Intrinsics.areEqual(Float.valueOf(replayBarrageSettingLIZ.getBarrageArea()), 0.0f) || (replayBarrageSetting = this.setting) == null || replayBarrageSetting.getFontSize() == null) {
            this.setting = ReplayBarrageSettingDataContext.al1();
        }
        replayBarrageSettingDataContext.Zk1().setValue(this.setting);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(ReplayLandscapeBarrageSettingBaseDialog replayLandscapeBarrageSettingBaseDialog) {
        super.show();
        DialogLancet.injectIfEnable(replayLandscapeBarrageSettingBaseDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(ReplayLandscapeBarrageSettingBaseDialog replayLandscapeBarrageSettingBaseDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(replayLandscapeBarrageSettingBaseDialog);
        C1254790ieI.LIZ(replayLandscapeBarrageSettingBaseDialog);
    }

    public final void storeLocalSetting(ReplayBarrageSetting replayBarrageSetting) {
        if (replayBarrageSetting != null) {
            PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
            PluginProperty<ReplayBarrageSetting> pluginProperty2 = AnonymousClass0731.LJIIIIZZ;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, replayBarrageSetting);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(ReplayLandscapeBarrageSettingBaseDialog replayLandscapeBarrageSettingBaseDialog) {
        Intrinsics.checkNotNull(replayLandscapeBarrageSettingBaseDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(replayLandscapeBarrageSettingBaseDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(replayLandscapeBarrageSettingBaseDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(replayLandscapeBarrageSettingBaseDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(ReplayLandscapeBarrageSettingBaseDialog replayLandscapeBarrageSettingBaseDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(replayLandscapeBarrageSettingBaseDialog);
        } else {
            ModalEventMonitor.record(3, replayLandscapeBarrageSettingBaseDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(replayLandscapeBarrageSettingBaseDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(ReplayLandscapeBarrageSettingBaseDialog replayLandscapeBarrageSettingBaseDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(replayLandscapeBarrageSettingBaseDialog);
        if (replayLandscapeBarrageSettingBaseDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((replayLandscapeBarrageSettingBaseDialog instanceof BottomSheetDialog) || (replayLandscapeBarrageSettingBaseDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (replayLandscapeBarrageSettingBaseDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(replayLandscapeBarrageSettingBaseDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(replayLandscapeBarrageSettingBaseDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(ReplayLandscapeBarrageSettingBaseDialog replayLandscapeBarrageSettingBaseDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_VSLandscapeBarrageSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(replayLandscapeBarrageSettingBaseDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((replayLandscapeBarrageSettingBaseDialog instanceof Dialog) && replayLandscapeBarrageSettingBaseDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(replayLandscapeBarrageSettingBaseDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (replayLandscapeBarrageSettingBaseDialog instanceof Dialog) && replayLandscapeBarrageSettingBaseDialog != null) {
                c2252541CzJ.LJIIIIZZ(replayLandscapeBarrageSettingBaseDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (replayLandscapeBarrageSettingBaseDialog instanceof Dialog) && replayLandscapeBarrageSettingBaseDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(replayLandscapeBarrageSettingBaseDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (replayLandscapeBarrageSettingBaseDialog instanceof Dialog) && replayLandscapeBarrageSettingBaseDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(replayLandscapeBarrageSettingBaseDialog));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.base.ReplayLandscapeBarrageSettingBaseDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        init();
        super.onCreate(bundle);
        this.tvBlankArea = findViewById(R.id._09c_res_0x7f0ab108);
        this.defaultButton = (Button) findViewById(R.id.o1__res_0x7f0a6438);
        this.mSettingScrollView = (NestedScrollView) findViewById(R.id.xyz);
        Button button = this.defaultButton;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS41S0100000_3(this, NitaOptAB.OPEN_ALL));
        }
        View view = this.tvBlankArea;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 574));
        }
        C1283204tP.LIZ(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSLandscapeBarrageSettingDialog(Context mContext, DataCenter dataCenter) {
        super(mContext, dataCenter);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.mContext = mContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1705106fG
    public void showDialog(FragmentManager fragmentManager, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this instanceof DialogFragment) {
            if (fragmentManager != null) {
                ((DialogFragment) this).show(fragmentManager, tag);
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this);
    }
}
