package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.AbstractC1578660r4f;
import X.C04YG;
import X.C05F3;
import X.C1254790ieI;
import X.C1353305Bg;
import X.C1408720meZ;
import X.C1580910r8I;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1578860r4z;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS554S0100000_30;
import Y.AConsumerS119S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.livesdk.LIVE_CHANNEL_LIVE_MIX_DEFAULT_VOLUME;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelMemberSettingDialog extends CommonStandardBottomDialog {
    public final InterfaceC1578860r4z channelListener;
    public final InterfaceC1579180r5V chatChannel;
    public Disposable chatChannelDisposable;
    public int lastLinkRtcVolumeValue;
    public int lastLiveRtcVolumeValue;
    public int linkRtcVolumeValue;
    public IChannelLinkService linkService;
    public Disposable linkServiceDisposable;
    public int liveMixVolumeValue;
    public final long roomId;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d411e;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public boolean shouldDisableSlide() {
        return true;
    }

    public final void unBindLinkService() {
        this.linkService = null;
    }

    private final void initLinkMicSwitchListener() {
        this.chatChannelDisposable = RxUtilKt.LJ(this.chatChannel.LIZJ()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 646), 294));
    }

    private final void initWindowStyle() {
        if (!PadConfigUtils.LIZJ()) {
            int iLJIL = C1621630sBy.LJIL() - C1621630sBy.LJJII();
            Window window = getWindow();
            if (window != null) {
                if (iLJIL == 0) {
                    iLJIL = -1;
                }
                window.setLayout(-1, iLJIL);
            }
        }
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

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(RoomContext.R9, null, this.roomId, 1));
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.ic0(this.channelListener);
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

    private final void initStyle() {
        if (PadConfigUtils.LIZJ()) {
            View viewFindViewById = findViewById(R.id.qph);
            int i = C1353305Bg.LIZ;
            viewFindViewById.setBackgroundResource(C1353305Bg.LIZLLL);
        } else {
            View viewFindViewById2 = findViewById(R.id.qph);
            int i2 = C1353305Bg.LIZ;
            viewFindViewById2.setBackgroundResource(C1353305Bg.LJFF);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        tryLogVolumeRegulate();
        ((ChannelSeekBarWithProgress) findViewById(R.id.ow6)).LIZJ();
        ((ChannelSeekBarWithProgress) findViewById(R.id.paj)).LIZJ();
        Disposable disposable = this.chatChannelDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.linkServiceDisposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(C04YG.LIZLLL(RoomContext.R9, null, this.roomId, 1));
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.Sr0(this.channelListener);
        }
    }

    public final void tryQuitChannel() {
        ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 234);
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
        builder.LIZ.LIZ = 4;
        builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f119310);
        builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11930f);
        builder.LJ(2.0f);
        builder.LIZIZ(1, R.string.__res_0x7f119309, new DialogInterface.OnClickListener() { // from class: X.0rGw
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZIZ(0, R.string.__res_0x7f119316, new ACListenerS554S0100000_30(aLambdaS863S0100000_32, 74));
        builder.LIZ.LJIIJ = false;
        builder.LJII();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView() {
        Integer value;
        boolean z;
        IChannelLinkService iChannelLinkService;
        int iLJFF;
        IChannelLinkService iChannelLinkService2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 724));
        boolean zBooleanValue = ((Boolean) this.chatChannel.LIZJ().c).booleanValue();
        LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH live_channel_audio_downgrade_switch = LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH.INSTANCE;
        Integer value2 = live_channel_audio_downgrade_switch.getValue();
        if ((value2 != null && value2.intValue() == 0) || ((value = live_channel_audio_downgrade_switch.getValue()) != null && value.intValue() == 1)) {
            z = true;
        } else {
            z = false;
        }
        if (zBooleanValue && z) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.ovr));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.ovr));
        }
        IChannelLinkService iChannelLinkService3 = this.linkService;
        if ((iChannelLinkService3 != null && iChannelLinkService3.LJIIL()) || (iChannelLinkService = this.linkService) == null) {
            iLJFF = 0;
        } else {
            iLJFF = iChannelLinkService.LJFF();
        }
        ((ChannelSeekBarWithProgress) findViewById(R.id.ow6)).LIZLLL(iLJFF);
        ((ChannelSeekBarWithProgress) findViewById(R.id.ow6)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0rGp
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z2) {
                IChannelLinkService iChannelLinkService4 = this.a.linkService;
                if (iChannelLinkService4 != null) {
                    iChannelLinkService4.LIZJ(i);
                }
                this.a.linkRtcVolumeValue = i;
            }
        });
        if (C1408720meZ.LIZ.getValue().booleanValue() && (iChannelLinkService2 = this.linkService) != null && iChannelLinkService2.LJIILL()) {
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.pak));
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.paj));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.pak));
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.paj));
        }
        ((ChannelSeekBarWithProgress) findViewById(R.id.paj)).LIZLLL(getLiveMixVolumeDefaultValue());
        ((ChannelSeekBarWithProgress) findViewById(R.id.paj)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.0rGl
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
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z2) {
                IChannelLinkService iChannelLinkService4 = this.a.linkService;
                if (iChannelLinkService4 != null) {
                    iChannelLinkService4.LIZ(i);
                }
                this.a.liveMixVolumeValue = i;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.h1l), C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 647)));
    }

    public final void bindLinkService(IChannelLinkService iChannelLinkService) {
        this.linkService = iChannelLinkService;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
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
        initWindowStyle();
        initLinkService(this.chatChannel.getChannelId());
        initView();
        initStyle();
        initLinkMicSwitchListener();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_chatchannel_widget_ChatChannelMemberSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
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
            r0 = 25
            r2.<init>(r6, r5, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 294(0x126, float:4.12E-43)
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelMemberSettingDialog.initLinkService(long):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatChannelMemberSettingDialog(Context context, long j, InterfaceC1579180r5V chatChannel) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        this.roomId = j;
        this.chatChannel = chatChannel;
        this.channelListener = new AbstractC1578660r4f() { // from class: X.0r5F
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
