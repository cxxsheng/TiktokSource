package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.AbstractC1578660r4f;
import X.C04YG;
import X.C05F3;
import X.C1254790ieI;
import X.C1353305Bg;
import X.C1408720meZ;
import X.C1578730r4m;
import X.C1579190r5W;
import X.C1580910r8I;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1621510sBm;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS554S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.livesdk.LIVE_CHANNEL_LIVE_MIX_DEFAULT_VOLUME;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.config.LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.profilesdk.ProfileManager;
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
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelOwnerSettingDialog extends CommonStandardBottomDialog {
    public final String DIALOG_TAG;
    public final InterfaceC1578860r4z channelListener;
    public final InterfaceC1579180r5V chatChannel;
    public int lastLinkRtcVolumeValue;
    public int lastLiveRtcVolumeValue;
    public int linkRtcVolumeValue;
    public IChannelLinkService linkService;
    public Disposable linkServiceDisposable;
    public int liveMixVolumeValue;
    public boolean openSocialGroup;
    public final long roomId;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d411f;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public boolean shouldDisableSlide() {
        return true;
    }

    public final void unBindLinkService() {
        this.linkService = null;
    }

    private final void initPanelStyle() {
        int i = C1353305Bg.LIZ;
        C1353305Bg.LIZ(getWindow(), findViewById(R.id.sts), C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
    }

    private final void tryLogVolumeRegulate() {
        int i = this.liveMixVolumeValue;
        if (i != 0) {
            C1580910r8I.LIZJ(this.lastLiveRtcVolumeValue, i, "live");
        }
        int i2 = this.linkRtcVolumeValue;
        if (i2 != 0) {
            C1580910r8I.LIZJ(this.lastLinkRtcVolumeValue, i2, "chat");
        }
    }

    private final int getLiveMixVolumeDefaultValue() {
        Integer numLIZ;
        PluginProperty<Integer> pluginProperty = LivePluginProperties.CHAT_CHANNEL_LIVE_MIX_VOLUME_VALUE;
        Integer numLIZ2 = pluginProperty.LIZ();
        if (numLIZ2 != null && numLIZ2.intValue() == -1) {
            numLIZ = LIVE_CHANNEL_LIVE_MIX_DEFAULT_VOLUME.INSTANCE.getValue();
        } else {
            numLIZ = pluginProperty.LIZ();
        }
        Intrinsics.checkNotNull(numLIZ);
        return numLIZ.intValue();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C04YG c04yg = RoomContext.R9;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(c04yg, null, this.roomId, 1));
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.wz0(this, this.DIALOG_TAG);
        }
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ2 = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(c04yg, null, this.roomId, 1));
        if (interfaceC1579000r5DLIZIZ2 != null) {
            interfaceC1579000r5DLIZIZ2.ic0(this.channelListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void tryUpdateSettings() {
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ;
        boolean zIsChecked = ((LiveSwitchButton) findViewById(R.id.ows)).isChecked();
        boolean zIsChecked2 = ((LiveSwitchButton) findViewById(R.id.qpd)).isChecked();
        if ((((Boolean) this.chatChannel.LIZJ().c).booleanValue() != zIsChecked || ((Boolean) this.chatChannel.LJIJJLI().c).booleanValue() != zIsChecked2) && (interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(RoomContext.R9, null, this.roomId, 1))) != null) {
            interfaceC1579000r5DLIZIZ.Tk1(this.chatChannel.getChannelId(), zIsChecked, zIsChecked2);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        tryLogVolumeRegulate();
        ((ChannelSeekBarWithProgress) findViewById(R.id.ow6)).LIZJ();
        ((ChannelSeekBarWithProgress) findViewById(R.id.paj)).LIZJ();
        Disposable disposable = this.linkServiceDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        C04YG c04yg = RoomContext.R9;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(c04yg, null, this.roomId, 1));
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.wz0(null, this.DIALOG_TAG);
        }
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ2 = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(c04yg, null, this.roomId, 1));
        if (interfaceC1579000r5DLIZIZ2 != null) {
            interfaceC1579000r5DLIZIZ2.Sr0(this.channelListener);
        }
        tryUpdateSettings();
    }

    public final void tryDisbandChannel() {
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 235);
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
        builder.LIZ.LIZ = 4;
        builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11930b);
        builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11930a);
        builder.LJ(2.0f);
        builder.LIZIZ(1, R.string.__res_0x7f119309, new DialogInterface.OnClickListener() { // from class: X.0rGx
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZIZ(0, R.string.__res_0x7f119316, new ACListenerS554S0100000_30(aLambdaS863S0100000_32, 75));
        builder.LIZ.LJIIJ = false;
        builder.LJII();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView() {
        Object obj;
        LiveAccessibilityHelper.LIZ(findViewById(R.id.asb), "返回");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.asb), new ACListenerS40S0100000_2(this, 725));
        if (this.chatChannel.LJIILJJIL()) {
            LiveSwitchButton liveSwitchButton = (LiveSwitchButton) findViewById(R.id.qpd);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton, C05F3.LIZ(500L, new ALambdaS505S0200000_32(this, liveSwitchButton, 174)));
            liveSwitchButton.setEnableTouchEvent(false);
            liveSwitchButton.setAlpha(0.3f);
        } else {
            ((LiveSwitchButton) findViewById(R.id.qpd)).setChecked(((Boolean) this.chatChannel.LJIJJLI().c).booleanValue());
        }
        Integer value = LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH.INSTANCE.getValue();
        if (value != null && value.intValue() == 2) {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.owv));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.stq));
        } else {
            ((LiveSwitchButton) findViewById(R.id.ows)).setChecked(((Boolean) this.chatChannel.LIZJ().c).booleanValue());
            ((LiveSwitchButton) findViewById(R.id.ows)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0rGt
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton2, boolean z) {
                    this.a.updateLinkContainerView(z);
                }
            });
            updateLinkContainerView(((LiveSwitchButton) findViewById(R.id.ows)).isChecked());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.f7j), C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 648)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.va2), C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 649)));
        boolean zBooleanValue = ((Boolean) this.chatChannel.LIZJ().c).booleanValue();
        boolean zBooleanValue2 = ((Boolean) this.chatChannel.LJIJJLI().c).booleanValue();
        HashMap map = new HashMap();
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("voice_state", obj);
        if (!zBooleanValue2) {
            str = "0";
        }
        map.put("member_invite_state", str);
        C1578730r4m.LJII("livesdk_match_chat_channel_set_panel_show", map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tryQuitChannel() {
        boolean z;
        Object next;
        if (((Number) this.chatChannel.getMemberCount().c).longValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        User user = (User) this.chatChannel.getOwner().c;
        Iterator it = ((Iterable) this.chatChannel.LJ().c).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!TextUtils.equals(((User) next).getSecUid(), user.getSecUid())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        User user2 = (User) next;
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 237);
        ALambdaS863S0100000_32 aLambdaS863S0100000_322 = new ALambdaS863S0100000_32(this, 236);
        if (this.chatChannel.LJIIL() == 2 && ((Boolean) this.chatChannel.LIZ().c).booleanValue()) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
            builder.LIZ.LIZ = 4;
            builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f119314);
            builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f119312);
            builder.LJ(2.0f);
            builder.LIZIZ(1, R.string.__res_0x7f119309, new DialogInterface.OnClickListener() { // from class: X.0rGy
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.LIZIZ(0, R.string.__res_0x7f119311, new ACListenerS554S0100000_30(aLambdaS863S0100000_322, 76));
            builder.LIZ.LJIIJ = false;
            builder.LJII();
            return;
        }
        if (!z && user2 != null) {
            LiveDialog.Builder builder2 = new LiveDialog.Builder(getContext(), 0);
            builder2.LIZ.LIZ = 4;
            builder2.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f119314);
            builder2.LIZ.LIZLLL = C1621630sBy.LJJIIJ(R.string.__res_0x7f119313, user2.getNickName());
            builder2.LJ(2.0f);
            builder2.LIZIZ(1, R.string.__res_0x7f119309, new DialogInterface.OnClickListener() { // from class: X.0rGz
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder2.LIZIZ(0, R.string.__res_0x7f119316, new ACListenerS554S0100000_30(aLambdaS863S0100000_32, 77));
            builder2.LIZ.LJIIJ = false;
            builder2.LJII();
            return;
        }
        LiveDialog.Builder builder3 = new LiveDialog.Builder(getContext(), 0);
        builder3.LIZ.LIZ = 4;
        builder3.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f119314);
        builder3.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f119315);
        builder3.LJ(2.0f);
        builder3.LIZIZ(1, R.string.__res_0x7f119309, new DialogInterface.OnClickListener() { // from class: X.0rH0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder3.LIZIZ(0, R.string.__res_0x7f119316, new ACListenerS554S0100000_30(aLambdaS863S0100000_32, 78));
        builder3.LIZ.LJIIJ = false;
        builder3.LJII();
    }

    public final void bindLinkService(IChannelLinkService iChannelLinkService) {
        this.linkService = iChannelLinkService;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        }
    }

    private final void initLastVolumeValue(IChannelLinkService iChannelLinkService) {
        int iLJFF;
        if (iChannelLinkService.LJIIL()) {
            iLJFF = 0;
        } else {
            iLJFF = iChannelLinkService.LJFF();
        }
        this.lastLinkRtcVolumeValue = iLJFF;
        this.lastLiveRtcVolumeValue = getLiveMixVolumeDefaultValue();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initPanelStyle();
        initLinkService(this.chatChannel.getChannelId());
        initView();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelOwnerSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initLinkService(long r6) {
        /*
            r5 = this;
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 3
            r4 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r4, r1, r0)
            if (r0 == 0) goto L56
            X.0r7y r0 = X.C1578490r4O.LIZ(r0)
            if (r0 == 0) goto L56
            X.06ep r0 = r0.FG()
            if (r0 == 0) goto L56
            java.lang.Object r2 = r0.getValue()
            X.0r8E r2 = (X.InterfaceC1580870r8E) r2
            if (r2 == 0) goto L57
            java.lang.Object r1 = r2.KX0(r6)
        L24:
            boolean r0 = r1 instanceof com.bytedance.android.live.fifa.core.IChannelLinkService
            if (r0 == 0) goto L32
            com.bytedance.android.live.fifa.core.IChannelLinkService r1 = (com.bytedance.android.live.fifa.core.IChannelLinkService) r1
            if (r1 == 0) goto L32
            r5.initLastVolumeValue(r1)
            r5.bindLinkService(r1)
        L32:
            io.reactivex.disposables.Disposable r0 = r5.linkServiceDisposable
            if (r0 == 0) goto L39
            r0.dispose()
        L39:
            if (r2 == 0) goto L53
            com.bytedance.android.live.core.arch.mvvm.PropertyOwner r3 = r2.Xk()
            if (r3 == 0) goto L53
            kotlin.jvm.internal.ALambdaS58S0100100_32 r2 = new kotlin.jvm.internal.ALambdaS58S0100100_32
            r0 = 26
            r2.<init>(r6, r5, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 295(0x127, float:4.13E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r4 = r3.subscribe(r1)
        L53:
            r5.linkServiceDisposable = r4
            return
        L56:
            r2 = r4
        L57:
            r1 = r4
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelOwnerSettingDialog.initLinkService(long):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateLinkContainerView(boolean z) {
        boolean z2;
        IChannelLinkService iChannelLinkService;
        IChannelLinkService iChannelLinkService2;
        C1579190r5W config;
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(RoomContext.R9, null, this.roomId, 1));
        int iLJFF = 0;
        if (interfaceC1579000r5DLIZIZ != null && (config = interfaceC1579000r5DLIZIZ.getConfig()) != null && config.LJIIIIZZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.owv));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.stq));
        } else {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.owv));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.stq));
        }
        if (((Boolean) this.chatChannel.LIZJ().c).booleanValue() && z) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.ow7));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.ow6));
            if (C1408720meZ.LIZ.getValue().booleanValue() && (iChannelLinkService2 = this.linkService) != null && iChannelLinkService2.LJIILL()) {
                UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.pak));
                UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.paj));
            }
        } else {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ow7));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ow6));
            if (C1408720meZ.LIZ.getValue().booleanValue()) {
                UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.pak));
                UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.paj));
            }
        }
        IChannelLinkService iChannelLinkService3 = this.linkService;
        if ((iChannelLinkService3 == null || !iChannelLinkService3.LJIIL()) && (iChannelLinkService = this.linkService) != null) {
            iLJFF = iChannelLinkService.LJFF();
        }
        ((ChannelSeekBarWithProgress) findViewById(R.id.ow6)).LIZLLL(iLJFF);
        ((ChannelSeekBarWithProgress) findViewById(R.id.ow6)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0rGq
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z3) {
                IChannelLinkService iChannelLinkService4 = this.a.linkService;
                if (iChannelLinkService4 != null) {
                    iChannelLinkService4.LIZJ(i);
                }
                this.a.linkRtcVolumeValue = i;
            }
        });
        ((ChannelSeekBarWithProgress) findViewById(R.id.paj)).LIZLLL(getLiveMixVolumeDefaultValue());
        ((ChannelSeekBarWithProgress) findViewById(R.id.paj)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0rGm
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
                PluginProperty<Integer> pluginProperty = LivePluginProperties.CHAT_CHANNEL_LIVE_MIX_VOLUME_VALUE;
                Integer numValueOf = Integer.valueOf(this.a.liveMixVolumeValue);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, numValueOf);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z3) {
                IChannelLinkService iChannelLinkService4 = this.a.linkService;
                if (iChannelLinkService4 != null) {
                    iChannelLinkService4.LIZ(i);
                }
                this.a.liveMixVolumeValue = i;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatChannelOwnerSettingDialog(Context context, long j, InterfaceC1579180r5V chatChannel) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        this.roomId = j;
        this.chatChannel = chatChannel;
        this.DIALOG_TAG = "ChatChannelOwnerSettingDialog";
        this.channelListener = new AbstractC1578660r4f() { // from class: X.0r5G
            @Override // X.AbstractC1578660r4f
            public final void LIZ(InterfaceC1579180r5V chatChannel2, boolean z) {
                Intrinsics.checkNotNullParameter(chatChannel2, "chatChannel");
            }

            @Override // X.AbstractC1578660r4f
            public final void LIZIZ(long j2) {
                if (this.a.chatChannel.getChannelId() == j2) {
                    this.a.dismiss();
                }
            }
        };
    }
}
