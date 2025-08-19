package com.bytedance.android.live.room.discovery;

import X.C04YG;
import X.C0CMU;
import X.C0PM2;
import X.C0XNL;
import X.C1254790ieI;
import X.C1304804wt;
import X.C1450340njh;
import X.C1452080nmV;
import X.C1455840nsZ;
import X.C1456260ntF;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C633180Oll;
import X.InterfaceC1162204Zt;
import X.InterfaceC1394760mI3;
import X.InterfaceC1455860nsb;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC312150C5i;
import X.InterfaceC639450Ovs;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS52S0100000_15;
import Y.ACListenerS67S0100000_30;
import android.app.Activity;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategy;
import com.bytedance.android.live.broadcast.api.stable.TaskLevel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.discovery.AnchorPerfMonitorDialogNew;
import com.bytedance.android.live.room.discovery.presenter.SoundCardModeManager;
import com.bytedance.android.live.room.utils.UsbDeviceUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_SOUND_CARD_MODE_ENABLE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.linkvideo.DialogLifecycleOwner;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.dataguard.cacheinvalidate.Log;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorPerfMonitorDialogNew extends IAnchorPerMonitorDialog implements View.OnClickListener {
    public static final C1456260ntF Companion = new Object() { // from class: X.0ntF
    };
    public final int BAD;
    public final int GOOD;
    public final int POOR;
    public final int RESTART_MODE;
    public final int STABLE_MODE;
    public final int STABLE_OPENED;
    public final int STREAM_STUCK;
    public ArrayAdapter<String> adapter;
    public int curLevelMic;
    public int curLevelNet;
    public int curLevelStable;
    public int curLevelTemp;
    public int currentPerfLevel;
    public DataCenter dataCenter;
    public AnchorPerfMonitorDialogDetail dialogDetail;
    public final Map<Integer, Drawable> drawableCache;
    public boolean enableMic;
    public boolean hasFocus;
    public boolean hasStartCountDown;
    public boolean isEnableMicOptiExp;
    public final Lazy lifecycleOwner$delegate;
    public InterfaceC639450Ovs liveStream;
    public String productId;
    public CountDownTimer punishCountDownTimer;
    public List<String> records;
    public List<? extends CharSequence> recordsSpan;
    public final HashMap<String, String> resolutionMap;
    public Room room;
    public final C1450340njh soundCardConfig;
    public final BroadcastReceiver usbReceiver;

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    private final void shouldEnterStableMode() {
    }

    public void com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew__onClick$___twin___(View view) {
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3913;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final ArrayAdapter<String> getAdapter() {
        return this.adapter;
    }

    public final int getCurLevelMic() {
        return this.curLevelMic;
    }

    public final int getCurLevelNet() {
        return this.curLevelNet;
    }

    public final int getCurLevelStable() {
        return this.curLevelStable;
    }

    public final int getCurLevelTemp() {
        return this.curLevelTemp;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final AnchorPerfMonitorDialogDetail getDialogDetail() {
        return this.dialogDetail;
    }

    public final boolean getEnableMic() {
        return this.enableMic;
    }

    public final boolean getHasFocus() {
        return this.hasFocus;
    }

    public final List<String> getRecords() {
        return this.records;
    }

    public final List<CharSequence> getRecordsSpan() {
        return this.recordsSpan;
    }

    public final Room getRoom() {
        return this.room;
    }

    private final DialogLifecycleOwner getLifecycleOwner() {
        return (DialogLifecycleOwner) this.lifecycleOwner$delegate.getValue();
    }

    private final void initBarLayout() {
        showBarLayout();
        initSpeakerBarLayout();
        initMicBarLayout();
        initInternalBarLayout();
    }

    private final void initDialogUI() {
        DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS861S0100000_30(this, 632));
    }

    private final String getResolution() {
        HashMap<String, String> map = this.resolutionMap;
        AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
        anchorVideoResolutionManager.getClass();
        String str = map.get(AnchorVideoResolutionManager.LJII);
        if (str == null) {
            anchorVideoResolutionManager.getClass();
            return AnchorVideoResolutionManager.LJII;
        }
        return str;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        CountDownTimer countDownTimer = this.punishCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.hasStartCountDown = false;
        AnchorPerfMonitorDialogDetail anchorPerfMonitorDialogDetail = this.dialogDetail;
        if (anchorPerfMonitorDialogDetail != null) {
            anchorPerfMonitorDialogDetail.dismiss();
        }
        this.currentPerfLevel = -1;
    }

    public final InterfaceC639450Ovs getLiveStream() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (liveStream = roomContextLIZLLL.getLiveStream()) == null) {
            return null;
        }
        return liveStream.getValue();
    }

    private final void judgeIfNeedStartCountDown() {
        ILinkServiceExternal iLinkServiceExternal;
        C0CMU pkService;
        Long lValueOf;
        if (!this.hasStartCountDown && (iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)) != null && (pkService = iLinkServiceExternal.getPkService()) != null && (lValueOf = Long.valueOf(pkService.Ec())) != null) {
            long jLongValue = lValueOf.longValue();
            if (jLongValue > 0) {
                startCountDown(jLongValue);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        if (this.soundCardConfig.LIZ()) {
            try {
                ((LifecycleRegistry) getLifecycleOwner().a.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_START);
                registerUsbReceiver(getContext(), this.usbReceiver);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.anc11", "oatt1twi", "java/lang/Exception", ProfileManager.VERSION);
                Log.e("RegisterUsbReceiver", e.toString());
            }
        }
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        if (this.soundCardConfig.LIZ()) {
            try {
                unRegisterUsbReceiver(getContext(), this.usbReceiver);
                ((LifecycleRegistry) getLifecycleOwner().a.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.anc11", "odet2fwi", "java/lang/Exception", ProfileManager.VERSION);
                Log.e("unRegisterUsbReceiver", e.toString());
            }
        }
        super.onDetachedFromWindow();
    }

    public final void openMultilinkInteractPannel() {
        if (C633180Oll.LIZ.getValue().booleanValue() && this.curLevelMic == 5) {
            RxBus.LIZJ().LIZ(new Object() { // from class: X.0PxJ
            });
            dismiss();
        }
    }

    private final void initSoundCardView() {
        DuxSwitch duxSwitch;
        int i = 8;
        if (this.soundCardConfig.LIZ() && this.enableMic) {
            View viewFindViewById = findViewById(R.id.ypm);
            if (viewFindViewById != null) {
                if (UsbDeviceUtils.LIZ()) {
                    i = 0;
                }
                viewFindViewById.setVisibility(i);
            }
            View viewFindViewById2 = findViewById(R.id.ypo);
            if ((viewFindViewById2 instanceof DuxSwitch) && (duxSwitch = (DuxSwitch) viewFindViewById2) != null) {
                SoundCardModeManager soundCardModeManager = SoundCardModeManager.LIZ;
                duxSwitch.setChecked(SoundCardModeManager.LIZJ());
            }
            reportSoundCardButtonShowLog();
            SoundCardModeManager soundCardModeManager2 = SoundCardModeManager.LIZ;
            ((LiveData) SoundCardModeManager.LIZJ.getValue()).observe(getLifecycleOwner(), new C1304804wt(new ALambdaS914S0100000_30(this, 997)));
            View viewFindViewById3 = findViewById(R.id.ypo);
            if ((viewFindViewById3 instanceof DuxSwitch) && viewFindViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS52S0100000_15(this, 5));
                return;
            }
            return;
        }
        View viewFindViewById4 = findViewById(R.id.ypm);
        if (viewFindViewById4 == null) {
            return;
        }
        viewFindViewById4.setVisibility(8);
    }

    private final void initSpeakerBarLayout() {
        ALogger.d("AnchorVolumnOptiTAG", "initSpeakerBarLayout");
        AdjustPercentBar adjustPercentBar = (AdjustPercentBar) findViewById(R.id.yra);
        if (adjustPercentBar != null) {
            adjustPercentBar.LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061d63), C1621630sBy.LJ(R.color.__res_0x7f061d58), C1621630sBy.LJ(R.color.__res_0x7f061d63));
        }
        AdjustPercentBar adjustPercentBar2 = (AdjustPercentBar) findViewById(R.id.yra);
        if (adjustPercentBar2 != null) {
            adjustPercentBar2.LIZ();
        }
        AdjustPercentBar adjustPercentBar3 = (AdjustPercentBar) findViewById(R.id.yra);
        if (adjustPercentBar3 != null) {
            adjustPercentBar3.LIZLLL(100, 0, 100, true);
        }
        AdjustPercentBar adjustPercentBar4 = (AdjustPercentBar) findViewById(R.id.yra);
        if (adjustPercentBar4 != null) {
            adjustPercentBar4.setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0ntB
                @Override // X.InterfaceC1394760mI3
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZLLL(int i) {
                    TextView textView = (TextView) this.LIZ.findViewById(R.id.yrb);
                    if (textView != null) {
                        textView.setText(String.valueOf(i));
                    }
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZ(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("micbar-onFreeze(max:100)：");
                    float f = i / 100.0f;
                    sb.append(f);
                    ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
                    int iLIZ = (int) (f * C1456240ntD.LIZ(r1));
                    if (!C1456240ntD.LIZIZ(this.LIZ.getContext())) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(C1456240ntD.LIZ, 3, iLIZ, 8);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.ut.aud20", "semuvo", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    private final void refreshOptiMicBarLayoutUI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshOptiMicBarLayoutUI:");
        sb.append(this.curLevelMic);
        ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
        if (this.curLevelMic == 9) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                View viewFindViewById = findViewById(R.id.sn5);
                if (viewFindViewById != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewFindViewById);
                }
                View viewFindViewById2 = findViewById(R.id.sn9);
                if (viewFindViewById2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewFindViewById2);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return;
        }
        View viewFindViewById3 = findViewById(R.id.sn5);
        if (viewFindViewById3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById3);
        }
        View viewFindViewById4 = findViewById(R.id.sn9);
        if (viewFindViewById4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewFindViewById4);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    private final void showBarLayout() {
        ViewGroup.LayoutParams layoutParams;
        ALogger.d("AnchorVolumnOptiTAG", "showBarLayout");
        View viewFindViewById = findViewById(R.id.sn7);
        if (viewFindViewById != null) {
            UtilityKotlinExtentionsKt.LJIL(viewFindViewById);
        }
        View viewFindViewById2 = findViewById(R.id.sn5);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 498));
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            View viewFindViewById3 = findViewById(R.id.sn9);
            if (viewFindViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new View.OnClickListener() { // from class: X.04e9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1188604e9.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1188604e9 viewOnClickListenerC1188604e9, View view) {
                        String simpleName;
                        viewOnClickListenerC1188604e9.getClass();
                        ToastUtil.centerToast(R.string.__res_0x7f1151a4);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1188604e9.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.AnchorPerfMonitorDialogNew$showBarLayout$2$2$1", "com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew$showBarLayout$2$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        View viewFindViewById4 = findViewById(R.id.z_o);
        if (viewFindViewById4 != null) {
            layoutParams = viewFindViewById4.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = C1621630sBy.LIZJ(15.0f);
        View viewFindViewById5 = findViewById(R.id.z_o);
        if (viewFindViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById5, marginLayoutParams);
        }
    }

    public final void reportSoundCardButtonShowLog() {
        CompoundButton compoundButton;
        String str;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("event_page", "capability_panel");
        View viewFindViewById = findViewById(R.id.ypo);
        if (viewFindViewById instanceof DuxSwitch) {
            compoundButton = (CompoundButton) viewFindViewById;
        } else {
            compoundButton = null;
        }
        if (compoundButton != null && compoundButton.isChecked()) {
            str = "on";
        } else {
            str = "off";
        }
        pairArr[1] = TuplesKt.to("soundcard_button_status", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_soundcard_button_show", MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }

    @Override // com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog
    public void updateRecord() {
        if (!isShowing()) {
            return;
        }
        if (!this.records.isEmpty()) {
            if (this.isEnableMicOptiExp) {
                LayoutParamExtensionsKt.LJIIJ(findViewById(R.id.root_view), C1621630sBy.LIZJ(545.0f));
            }
            UtilityKotlinExtentionsKt.LJIL(findViewById(R.id.pp7));
        } else {
            if (this.isEnableMicOptiExp) {
                LayoutParamExtensionsKt.LJIIJ(findViewById(R.id.root_view), C1621630sBy.LIZJ(460.0f));
            }
            UtilityKotlinExtentionsKt.LJIJI(findViewById(R.id.pp7));
        }
    }

    private final void initInternalBarLayout() {
        Float fValueOf;
        LiveCore.Builder builderL;
        ALogger.d("AnchorVolumnOptiTAG", "initInternalBarLayout");
        if (!((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).isInAudioPlayBackCapture()) {
            View viewFindViewById = findViewById(R.id.l5q);
            if (viewFindViewById != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewFindViewById);
            }
            View viewFindViewById2 = findViewById(R.id.l5m);
            if (viewFindViewById2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewFindViewById2);
            }
            View viewFindViewById3 = findViewById(R.id.l5p);
            if (viewFindViewById3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewFindViewById3);
                return;
            }
            return;
        }
        AdjustPercentBar adjustPercentBar = (AdjustPercentBar) findViewById(R.id.l5m);
        if (adjustPercentBar != null) {
            adjustPercentBar.LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061d63), C1621630sBy.LJ(R.color.__res_0x7f061d58), C1621630sBy.LJ(R.color.__res_0x7f061d63));
        }
        AdjustPercentBar adjustPercentBar2 = (AdjustPercentBar) findViewById(R.id.l5m);
        if (adjustPercentBar2 != null) {
            adjustPercentBar2.LIZ();
        }
        AdjustPercentBar adjustPercentBar3 = (AdjustPercentBar) findViewById(R.id.l5m);
        if (adjustPercentBar3 != null) {
            adjustPercentBar3.LIZLLL(100, 1, 100, true);
        }
        AdjustPercentBar adjustPercentBar4 = (AdjustPercentBar) findViewById(R.id.l5m);
        if (adjustPercentBar4 != null) {
            adjustPercentBar4.setPercent(100);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveStream?.internalBuilder?.gameInnerVolume:");
        InterfaceC639450Ovs liveStream = getLiveStream();
        Integer numValueOf = null;
        if (liveStream != null && (builderL = liveStream.L()) != null) {
            fValueOf = Float.valueOf(builderL.getGameInnerVolume());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
        TextView textView = (TextView) findViewById(R.id.l5p);
        AdjustPercentBar adjustPercentBar5 = (AdjustPercentBar) findViewById(R.id.l5m);
        if (adjustPercentBar5 != null) {
            numValueOf = Integer.valueOf(adjustPercentBar5.getPercent());
        }
        textView.setText(String.valueOf(numValueOf));
        View viewFindViewById4 = findViewById(R.id.l5o);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new View.OnClickListener() { // from class: X.04e8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1188504e8.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1188504e8 viewOnClickListenerC1188504e8, View view) {
                    String simpleName;
                    viewOnClickListenerC1188504e8.getClass();
                    ToastUtil.centerToast(R.string.__res_0x7f1151a3);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1188504e8.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.AnchorPerfMonitorDialogNew$initInternalBarLayout$1", "com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew$initInternalBarLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        AdjustPercentBar adjustPercentBar6 = (AdjustPercentBar) findViewById(R.id.l5m);
        if (adjustPercentBar6 != null) {
            adjustPercentBar6.setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0ntC
                @Override // X.InterfaceC1394760mI3
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZLLL(int i) {
                    TextView textView2 = (TextView) this.LIZ.findViewById(R.id.l5p);
                    if (textView2 != null) {
                        textView2.setText(String.valueOf(i));
                    }
                }

                @Override // X.InterfaceC1394760mI3
                public final void LIZ(int i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Internal-onFreeze：");
                    float f = i / 100.0f;
                    sb2.append(f);
                    ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb2));
                    InterfaceC639450Ovs liveStream2 = this.LIZ.getLiveStream();
                    if (liveStream2 != null) {
                        liveStream2.z(f);
                    }
                }
            });
        }
    }

    private final void initMicBarLayout() {
        Float fValueOf;
        float fT;
        ALogger.d("AnchorVolumnOptiTAG", "initMicBarLayout");
        if (this.enableMic) {
            View viewFindViewById = findViewById(R.id.qyc);
            if (viewFindViewById != null) {
                UtilityKotlinExtentionsKt.LJIL(viewFindViewById);
            }
            View viewFindViewById2 = findViewById(R.id.qx__res_0x7f0a7027);
            if (viewFindViewById2 != null) {
                UtilityKotlinExtentionsKt.LJIL(viewFindViewById2);
            }
            View viewFindViewById3 = findViewById(R.id.qyb);
            if (viewFindViewById3 != null) {
                UtilityKotlinExtentionsKt.LJIL(viewFindViewById3);
            }
            AdjustPercentBar adjustPercentBar = (AdjustPercentBar) findViewById(R.id.qx__res_0x7f0a7027);
            if (adjustPercentBar != null) {
                adjustPercentBar.LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061d63), C1621630sBy.LJ(R.color.__res_0x7f061d58), C1621630sBy.LJ(R.color.__res_0x7f061d63));
            }
            AdjustPercentBar adjustPercentBar2 = (AdjustPercentBar) findViewById(R.id.qx__res_0x7f0a7027);
            if (adjustPercentBar2 != null) {
                adjustPercentBar2.LIZ();
            }
            AdjustPercentBar adjustPercentBar3 = (AdjustPercentBar) findViewById(R.id.qx__res_0x7f0a7027);
            if (adjustPercentBar3 != null) {
                adjustPercentBar3.LIZLLL(100, 1, 100, true);
            }
            AdjustPercentBar adjustPercentBar4 = (AdjustPercentBar) findViewById(R.id.qx__res_0x7f0a7027);
            if (adjustPercentBar4 != null) {
                InterfaceC639450Ovs liveStream = getLiveStream();
                if (liveStream != null) {
                    fT = liveStream.t();
                } else {
                    fT = 0.01f;
                }
                adjustPercentBar4.setPercent((int) (fT * 100));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("liveStream?.micVolume:");
            InterfaceC639450Ovs liveStream2 = getLiveStream();
            Integer numValueOf = null;
            if (liveStream2 != null) {
                fValueOf = Float.valueOf(liveStream2.t());
            } else {
                fValueOf = null;
            }
            sb.append(fValueOf);
            ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
            TextView textView = (TextView) findViewById(R.id.qyb);
            if (textView != null) {
                AdjustPercentBar adjustPercentBar5 = (AdjustPercentBar) findViewById(R.id.qx__res_0x7f0a7027);
                if (adjustPercentBar5 != null) {
                    numValueOf = Integer.valueOf(adjustPercentBar5.getPercent());
                }
                textView.setText(String.valueOf(numValueOf));
            }
            AdjustPercentBar adjustPercentBar6 = (AdjustPercentBar) findViewById(R.id.qx__res_0x7f0a7027);
            if (adjustPercentBar6 != null) {
                adjustPercentBar6.setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0nt8
                    @Override // X.InterfaceC1394760mI3
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1394760mI3
                    public final void LIZLLL(int i) {
                        TextView textView2 = (TextView) this.LIZ.findViewById(R.id.qyb);
                        if (textView2 != null) {
                            textView2.setText(String.valueOf(i));
                        }
                    }

                    @Override // X.InterfaceC1394760mI3
                    public final void LIZ(int i) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("micbar-onFreeze：");
                        float f = i / 100.0f;
                        sb2.append(f);
                        ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb2));
                        InterfaceC639450Ovs liveStream3 = this.LIZ.getLiveStream();
                        if (liveStream3 != null) {
                            liveStream3.N(f);
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Room room = this.LIZ.getRoom();
                        if (room != null) {
                            linkedHashMap.put("room_id", String.valueOf(room.getId()));
                            linkedHashMap.put("anchor_id", room.getOwnerUserIdString());
                        }
                        linkedHashMap.put("status", String.valueOf(i));
                        C2359291HGy.LIZLLL().sendLog("livesdk_quality_sound_click", linkedHashMap, new Object[0]);
                    }
                });
                return;
            }
            return;
        }
        View viewFindViewById4 = findViewById(R.id.qyc);
        if (viewFindViewById4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById4);
        }
        View viewFindViewById5 = findViewById(R.id.qx__res_0x7f0a7027);
        if (viewFindViewById5 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById5);
        }
        View viewFindViewById6 = findViewById(R.id.qyb);
        if (viewFindViewById6 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setSpeakerBarPercent() {
        /*
            r8 = this;
            java.lang.String r0 = "setSpeakerBarPercent"
            java.lang.String r6 = "AnchorVolumnOptiTAG"
            com.bytedance.android.live.core.log.ALogger.d(r6, r0)
            android.content.Context r0 = r8.getContext()
            int r0 = X.C1456240ntD.LIZ(r0)
            r7 = 0
            r5 = 2131403141(0x7f0aa185, float:1.8427212E38)
            if (r0 <= 0) goto L27
            android.content.Context r0 = r8.getContext()
            boolean r0 = X.C1456240ntD.LIZIZ(r0)
            if (r0 != 0) goto L40
            android.media.AudioManager r1 = X.C1456240ntD.LIZ     // Catch: java.lang.Exception -> L34
            r0 = 3
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(r1, r0)     // Catch: java.lang.Exception -> L34
            goto L41
        L27:
            android.view.View r1 = r8.findViewById(r5)
            com.bytedance.android.live.effect.base.AdjustPercentBar r1 = (com.bytedance.android.live.effect.base.AdjustPercentBar) r1
            if (r1 == 0) goto L81
            r0 = 1
            r1.setPercent(r0)
            goto L81
        L34:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.r.dis.ut.aud20"
            java.lang.String r0 = "gstr1vo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L40:
            r0 = -1
        L41:
            float r1 = (float) r0
            android.content.Context r0 = r8.getContext()
            int r0 = X.C1456240ntD.LIZ(r0)
            float r0 = (float) r0
            float r1 = r1 / r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r0
            int r1 = (int) r1
            android.view.View r0 = r8.findViewById(r5)
            com.bytedance.android.live.effect.base.AdjustPercentBar r0 = (com.bytedance.android.live.effect.base.AdjustPercentBar) r0
            if (r0 == 0) goto L5e
            if (r1 > 0) goto L5b
            r1 = 0
        L5b:
            r0.setPercent(r1)
        L5e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "speaker_bar?.percent:"
            r1.append(r0)
            android.view.View r0 = r8.findViewById(r5)
            com.bytedance.android.live.effect.base.AdjustPercentBar r0 = (com.bytedance.android.live.effect.base.AdjustPercentBar) r0
            if (r0 == 0) goto La4
            int r0 = r0.getPercent()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L77:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r6, r0)
        L81:
            r0 = 2131403142(0x7f0aa186, float:1.8427214E38)
            android.view.View r1 = r8.findViewById(r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto La3
            android.view.View r0 = r8.findViewById(r5)
            com.bytedance.android.live.effect.base.AdjustPercentBar r0 = (com.bytedance.android.live.effect.base.AdjustPercentBar) r0
            if (r0 == 0) goto L9c
            int r0 = r0.getPercent()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L9c:
            java.lang.String r0 = java.lang.String.valueOf(r7)
            r1.setText(r0)
        La3:
            return
        La4:
            r0 = r7
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.AnchorPerfMonitorDialogNew.setSpeakerBarPercent():void");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        Room currentRoom;
        String string;
        String anchorId;
        String str;
        String str2;
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        judgeIfNeedStartCountDown();
        updateRecord();
        switchMicStatus(this.curLevelMic, this.hasFocus);
        switchNetStatus(this.curLevelNet);
        switchTempStatus(this.curLevelTemp);
        switchStableMode(this.curLevelStable);
        initSoundCardView();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null) {
            currentRoom = iLiveRoomService.getCurrentRoom();
        } else {
            currentRoom = null;
        }
        String str3 = "";
        if (currentRoom == null || (string = Long.valueOf(currentRoom.getId()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("room_id", string);
        if (currentRoom == null || (anchorId = currentRoom.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("anchor_id", anchorId);
        int i = this.currentPerfLevel;
        String str4 = "high";
        if (i != this.GOOD) {
            if (i == this.POOR) {
                str4 = "medium";
            } else if (i == this.BAD || i == this.STABLE_OPENED || i == this.RESTART_MODE || i == this.STABLE_MODE) {
                str4 = "low";
            }
        }
        linkedHashMap.put("anchor_capability_status", str4);
        int i2 = this.currentPerfLevel;
        if (i2 != this.BAD && i2 != this.STABLE_OPENED && i2 != this.RESTART_MODE && i2 != this.STABLE_MODE) {
            str = "";
        } else {
            str = "stuck";
        }
        linkedHashMap.put("capability_issue", str);
        int i3 = this.currentPerfLevel;
        if (i3 == this.STABLE_OPENED) {
            str2 = "on";
        } else {
            str2 = "off";
            if (i3 != this.STABLE_MODE && i3 != this.RESTART_MODE) {
                str2 = "null";
            }
        }
        linkedHashMap.put("capability_button_status", str2);
        int i4 = this.currentPerfLevel;
        if (i4 != this.STABLE_OPENED && i4 != this.STABLE_MODE) {
            if (i4 == this.RESTART_MODE) {
                str3 = "restart";
            }
        } else {
            str3 = "stable_mode";
        }
        linkedHashMap.put("button_type", str3);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_capability_panel_show", linkedHashMap, C274780Aj3.class);
        if (this.isEnableMicOptiExp) {
            setSpeakerBarPercent();
        }
    }

    public final void updateTitleUI() {
        int i;
        int i2;
        int i3;
        int iIntValue;
        InterfaceC1702406ep<InterfaceC1455860nsb> interfaceC1702406epDl1;
        InterfaceC1455860nsb value;
        Integer numTQ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
        int i4 = this.curLevelStable;
        boolean z = true;
        if (i4 >= 4) {
            i = this.RESTART_MODE;
        } else if (i4 >= 3) {
            i = this.STABLE_MODE;
        } else if (i4 == 1) {
            i = this.STREAM_STUCK;
        } else {
            int i5 = this.curLevelMic;
            if (i5 != 7 && i5 != 5 && i5 != 9 && (i2 = this.curLevelNet) < 3 && (i3 = this.curLevelTemp) < 3) {
                if (i5 != 6 && i2 < 2 && i3 < 2) {
                    i = this.GOOD;
                } else {
                    i = this.POOR;
                }
            } else {
                i = this.BAD;
            }
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162204ZtVn1 = roomContextLIZLLL.vn1()) == null || !interfaceC1162204ZtVn1.getValue().booleanValue()) {
            z = false;
        }
        if (C1455840nsZ.LIZ()) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1702406epDl1 = roomContextLIZLLL2.dl1()) != null && (value = interfaceC1702406epDl1.getValue()) != null && (numTQ = value.tQ(AnchorStrategy.StableMode)) != null) {
                iIntValue = numTQ.intValue();
            } else {
                iIntValue = -1;
            }
            if (z && iIntValue == TaskLevel.P2.getLevel()) {
                i = this.STABLE_OPENED;
            }
        } else if (z) {
            i = this.STABLE_OPENED;
        }
        if (i != this.currentPerfLevel) {
            this.currentPerfLevel = i;
            View viewFindViewById = findViewById(R.id.v56);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            findViewById(R.id.yw3).setVisibility(8);
            int i6 = this.currentPerfLevel;
            if (i6 == this.RESTART_MODE) {
                findViewById(R.id.vx1).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086072));
                ((TextView) findViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151a9));
                findViewById(R.id.yw4).setVisibility(8);
                findViewById(R.id.v56).setVisibility(0);
                ((TextView) findViewById(R.id.yw0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151bc));
                return;
            }
            if (i6 == this.STABLE_OPENED) {
                findViewById(R.id.vx1).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086072));
                ((TextView) findViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151a9));
                findViewById(R.id.yw4).setVisibility(0);
                ((TextView) findViewById(R.id.yw4)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151b8));
                findViewById(R.id.yw4).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08652c));
                ((TextView) findViewById(R.id.yw0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151ba));
                ((TextView) findViewById(R.id.yw4)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061d51));
                return;
            }
            if (i6 == this.STABLE_MODE) {
                findViewById(R.id.vx1).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086072));
                ((TextView) findViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151a9));
                findViewById(R.id.yw4).setVisibility(0);
                ((TextView) findViewById(R.id.yw4)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151bb));
                ((TextView) findViewById(R.id.yw0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151b9));
                findViewById(R.id.yw4).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08652d));
                ((TextView) findViewById(R.id.yw4)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062201));
                return;
            }
            if (i6 == this.BAD) {
                findViewById(R.id.vx1).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086072));
                ((TextView) findViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151a9));
                if (this.isEnableMicOptiExp) {
                    ((TextView) findViewById(R.id.yw0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151ab));
                } else {
                    setSubTitle(this.BAD);
                }
                findViewById(R.id.yw4).setVisibility(8);
                return;
            }
            if (i6 != this.POOR && i6 != this.STREAM_STUCK) {
                if (i6 != this.GOOD) {
                    return;
                }
                findViewById(R.id.vx1).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086073));
                setSubTitle(this.GOOD);
                ((TextView) findViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151ae));
                findViewById(R.id.yw4).setVisibility(8);
                return;
            }
            findViewById(R.id.vx1).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086074));
            ((TextView) findViewById(R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151af));
            setSubTitle(this.currentPerfLevel);
            findViewById(R.id.yw4).setVisibility(8);
        }
    }

    public final void setAdapter(ArrayAdapter<String> arrayAdapter) {
        this.adapter = arrayAdapter;
    }

    public final void setCurLevelMic(int i) {
        this.curLevelMic = i;
    }

    public final void setCurLevelNet(int i) {
        this.curLevelNet = i;
    }

    public final void setCurLevelStable(int i) {
        this.curLevelStable = i;
    }

    public final void setCurLevelTemp(int i) {
        this.curLevelTemp = i;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setDialogDetail(AnchorPerfMonitorDialogDetail anchorPerfMonitorDialogDetail) {
        this.dialogDetail = anchorPerfMonitorDialogDetail;
    }

    public final void setEnableMic(boolean z) {
        this.enableMic = z;
    }

    public final void setHasFocus(boolean z) {
        this.hasFocus = z;
    }

    public final void setRoom(Room room) {
        this.room = room;
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        super.show();
        DialogLancet.injectIfEnable(iAnchorPerMonitorDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(iAnchorPerMonitorDialog);
        C1254790ieI.LIZ(iAnchorPerMonitorDialog);
    }

    public final void setRecords(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.records = list;
    }

    public final void setRecordsSpan(List<? extends CharSequence> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recordsSpan = list;
    }

    @Override // com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog
    public void switchStableMode(int i) {
        this.curLevelStable = i;
        updateTitleUI();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        Intrinsics.checkNotNull(iAnchorPerMonitorDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(iAnchorPerMonitorDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(iAnchorPerMonitorDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(iAnchorPerMonitorDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iAnchorPerMonitorDialog);
        } else {
            ModalEventMonitor.record(3, iAnchorPerMonitorDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(iAnchorPerMonitorDialog);
        }
    }

    private final void startCountDown(long j) {
        CountDownTimer countDownTimer = this.punishCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        final long j2 = j * 1000;
        CountDownTimer countDownTimer2 = new CountDownTimer(j2) { // from class: X.05JC
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j3) {
                long j4 = j3 / 1000;
                TextView textView = (TextView) this.LIZ.findViewById(R.id._2ox_res_0x7f0aba65);
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1151a1, Integer.valueOf((int) j4)));
                }
            }
        };
        this.punishCountDownTimer = countDownTimer2;
        android_os_CountDownTimer_fork_by_transmit_start(countDownTimer2);
        this.hasStartCountDown = true;
    }

    public final boolean hasUsbDevice(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("usb");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.usb.UsbManager");
        Intrinsics.checkNotNull(((UsbManager) systemService).getDeviceList());
        return !r0.isEmpty();
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(iAnchorPerMonitorDialog);
        if (iAnchorPerMonitorDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((iAnchorPerMonitorDialog instanceof BottomSheetDialog) || (iAnchorPerMonitorDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (iAnchorPerMonitorDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(iAnchorPerMonitorDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(iAnchorPerMonitorDialog);
    }

    public final void requestService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.r.dis.anc11", "reser", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("AnchorVolumnOptiTAG", th.getMessage());
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(IAnchorPerMonitorDialog iAnchorPerMonitorDialog) {
        INVOKESPECIAL_com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(iAnchorPerMonitorDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((iAnchorPerMonitorDialog instanceof Dialog) && iAnchorPerMonitorDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(iAnchorPerMonitorDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (iAnchorPerMonitorDialog instanceof Dialog) && iAnchorPerMonitorDialog != null) {
                c2252541CzJ.LJIIIIZZ(iAnchorPerMonitorDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (iAnchorPerMonitorDialog instanceof Dialog) && iAnchorPerMonitorDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(iAnchorPerMonitorDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (iAnchorPerMonitorDialog instanceof Dialog) && iAnchorPerMonitorDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(iAnchorPerMonitorDialog));
        }
    }

    public final void reportSoundCardModeClick(boolean z) {
        String str;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("event_page", "capability_panel");
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        pairArr[1] = TuplesKt.to("capability_button_action", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_soundcard_button_click", MapsKt__MapsKt.mapOf(pairArr), Room.class);
        if (z) {
            C2359291HGy.LIZLLL().sendLog("livesdk_live_soundcard_button_on", MapsKt__MapsKt.mapOf(TuplesKt.to("event_page", "capability_panel"), TuplesKt.to("capability_button_action", "on")), Room.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorPerfMonitorDialogNew(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.curLevelTemp = -1;
        this.curLevelNet = -1;
        this.curLevelMic = -1;
        this.curLevelStable = -1;
        this.records = new ArrayList();
        this.recordsSpan = new ArrayList();
        this.hasFocus = true;
        this.lifecycleOwner$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(370));
        this.soundCardConfig = LIVE_BROADCAST_SOUND_CARD_MODE_ENABLE.INSTANCE.getValue();
        this.productId = "";
        this.drawableCache = new LinkedHashMap();
        this.POOR = 1;
        this.BAD = 2;
        this.STABLE_MODE = 3;
        this.STABLE_OPENED = 4;
        this.RESTART_MODE = 5;
        this.STREAM_STUCK = 6;
        this.currentPerfLevel = -1;
        this.usbReceiver = new BroadcastReceiver() { // from class: X.0nsz
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                DuxSwitch duxSwitch;
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                AnchorPerfMonitorDialogNew anchorPerfMonitorDialogNew = this.LIZ;
                if (Intrinsics.areEqual("android.hardware.usb.action.USB_DEVICE_ATTACHED", intent.getAction())) {
                    UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
                    if (usbDevice != null) {
                        anchorPerfMonitorDialogNew.productId = UsbDeviceUtils.LIZJ(usbDevice);
                    }
                    View viewFindViewById = anchorPerfMonitorDialogNew.findViewById(R.id.ypm);
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(0);
                    }
                    View viewFindViewById2 = anchorPerfMonitorDialogNew.findViewById(R.id.ypo);
                    if ((viewFindViewById2 instanceof DuxSwitch) && (duxSwitch = (DuxSwitch) viewFindViewById2) != null) {
                        SoundCardModeManager soundCardModeManager = SoundCardModeManager.LIZ;
                        duxSwitch.setChecked(SoundCardModeManager.LIZJ());
                    }
                } else if (Intrinsics.areEqual("android.hardware.usb.action.USB_DEVICE_DETACHED", intent.getAction())) {
                    anchorPerfMonitorDialogNew.productId = "";
                    View viewFindViewById3 = anchorPerfMonitorDialogNew.findViewById(R.id.ypm);
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(8);
                    }
                }
                anchorPerfMonitorDialogNew.reportSoundCardButtonShowLog();
            }
        };
        this.resolutionMap = MapsKt__MapsKt.hashMapOf(TuplesKt.to("ld", "标清"), TuplesKt.to("sd", "高清"), TuplesKt.to("hd", "超清"), TuplesKt.to("uhd", "蓝光"));
    }

    @Override // com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog
    public void switchNetStatus(int i) {
        this.curLevelNet = i;
        if (!isShowing()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ImageView imageView = (ImageView) findViewById(R.id.kx4);
                        if (imageView != null) {
                            loadDrawable(imageView, R.drawable.__res_0x7f086a97);
                        }
                        TextView textView = (TextView) findViewById(R.id._2rl_res_0x7f0abad1);
                        if (textView != null) {
                            textView.setText("当前未连接网络");
                        }
                        TextView textView2 = (TextView) findViewById(R.id._2rm_res_0x7f0abad2);
                        if (textView2 != null) {
                            textView2.setText("请检查网络状态");
                        }
                    }
                } else {
                    ImageView imageView2 = (ImageView) findViewById(R.id.kx4);
                    if (imageView2 != null) {
                        loadDrawable(imageView2, R.drawable.__res_0x7f086a9d);
                    }
                    TextView textView3 = (TextView) findViewById(R.id._2rl_res_0x7f0abad1);
                    if (textView3 != null) {
                        textView3.setText("Wi-Fi/移动网络不佳");
                    }
                    TextView textView4 = (TextView) findViewById(R.id._2rm_res_0x7f0abad2);
                    if (textView4 != null) {
                        textView4.setText("建议切换网络");
                    }
                }
            } else {
                ImageView imageView3 = (ImageView) findViewById(R.id.kx4);
                if (imageView3 != null) {
                    loadDrawable(imageView3, R.drawable.__res_0x7f086a9b);
                }
                TextView textView5 = (TextView) findViewById(R.id._2rl_res_0x7f0abad1);
                if (textView5 != null) {
                    textView5.setText("Wi-Fi/移动网络波动");
                }
                TextView textView6 = (TextView) findViewById(R.id._2rm_res_0x7f0abad2);
                if (textView6 != null) {
                    textView6.setText("可能影响开播，请检查网络状态");
                }
            }
        } else {
            ImageView imageView4 = (ImageView) findViewById(R.id.kx4);
            if (imageView4 != null) {
                loadDrawable(imageView4, R.drawable.__res_0x7f086a99);
            }
            TextView textView7 = (TextView) findViewById(R.id._2rl_res_0x7f0abad1);
            if (textView7 != null) {
                textView7.setText("Wi-Fi/移动网络良好");
            }
            TextView textView8 = (TextView) findViewById(R.id._2rm_res_0x7f0abad2);
            if (textView8 != null) {
                textView8.setText("建议不要频繁切换网络");
            }
        }
        updateTitleUI();
    }

    @Override // com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog
    public void switchTempStatus(int i) {
        this.curLevelTemp = i;
        if (!isShowing()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ImageView imageView = (ImageView) findViewById(R.id.kyl);
                    if (imageView != null) {
                        loadDrawable(imageView, R.drawable.__res_0x7f086bd0);
                    }
                    TextView textView = (TextView) findViewById(R.id._3dx_res_0x7f0abef5);
                    if (textView != null) {
                        textView.setText("设备发热严重");
                    }
                    TextView textView2 = (TextView) findViewById(R.id._3dy_res_0x7f0abef6);
                    if (textView2 != null) {
                        textView2.setText("设备发热严重，建议采取降温措施");
                    }
                }
            } else {
                ImageView imageView2 = (ImageView) findViewById(R.id.kyl);
                if (imageView2 != null) {
                    loadDrawable(imageView2, R.drawable.__res_0x7f086bd2);
                }
                TextView textView3 = (TextView) findViewById(R.id._3dx_res_0x7f0abef5);
                if (textView3 != null) {
                    textView3.setText("设备发热明显");
                }
                TextView textView4 = (TextView) findViewById(R.id._3dy_res_0x7f0abef6);
                if (textView4 != null) {
                    textView4.setText("设备发热，可能影响开播，建议采取降温措施");
                }
            }
        } else {
            ImageView imageView3 = (ImageView) findViewById(R.id.kyl);
            if (imageView3 != null) {
                loadDrawable(imageView3, R.drawable.__res_0x7f086bd1);
            }
            TextView textView5 = (TextView) findViewById(R.id._3dx_res_0x7f0abef5);
            if (textView5 != null) {
                textView5.setText("设备温度正常");
            }
            TextView textView6 = (TextView) findViewById(R.id._3dy_res_0x7f0abef6);
            if (textView6 != null) {
                textView6.setText("建议适时检查，保障流畅开播");
            }
        }
        updateTitleUI();
    }

    private final void setSubTitle(int i) {
        LiveMode value;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null) {
            value = interfaceC1702306eoYl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.VIDEO && C0PM2.LIZ.getValue().booleanValue()) {
            if (i == this.STREAM_STUCK) {
                ((TextView) findViewById(R.id.yw0)).setText("画面轻微卡顿");
                findViewById(R.id.yw3).setVisibility(0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("实际清晰度：");
                sb.append(getResolution());
                ((TextView) findViewById(R.id.yw1)).setText(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.yw3), new ACListenerS40S0100000_2(this, 494));
                ((ImageView) findViewById(R.id.yw2)).setVisibility(0);
                return;
            }
            if (i == this.POOR) {
                ((TextView) findViewById(R.id.yw0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151ad));
                findViewById(R.id.yw3).setVisibility(0);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("实际清晰度：");
                sb2.append(getResolution());
                ((TextView) findViewById(R.id.yw1)).setText(StringBuilderCache.release(sb2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.yw3), new ACListenerS40S0100000_2(this, 495));
                ((ImageView) findViewById(R.id.yw2)).setVisibility(0);
                return;
            }
            if (i == this.BAD) {
                ((TextView) findViewById(R.id.yw0)).setText("难以流畅开播，请采取措施");
                findViewById(R.id.yw3).setVisibility(0);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("实际清晰度：");
                sb3.append(getResolution());
                ((TextView) findViewById(R.id.yw1)).setText(StringBuilderCache.release(sb3));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.yw3), new ACListenerS40S0100000_2(this, 496));
                ((ImageView) findViewById(R.id.yw2)).setVisibility(0);
                return;
            }
            if (i == this.GOOD) {
                ((TextView) findViewById(R.id.yw0)).setText("开播画面流畅");
                findViewById(R.id.yw3).setVisibility(0);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("实际清晰度：");
                sb4.append(getResolution());
                String strRelease = StringBuilderCache.release(sb4);
                if (strRelease != null) {
                    ((TextView) findViewById(R.id.yw1)).setText(strRelease);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.yw3), new ACListenerS40S0100000_2(this, 497));
                return;
            }
            findViewById(R.id.yw3).setVisibility(8);
            return;
        }
        if (i == this.BAD) {
            ((TextView) findViewById(R.id.yw0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151aa));
        } else if (i == this.POOR) {
            ((TextView) findViewById(R.id.yw0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151ad));
        } else if (i == this.GOOD) {
            ((TextView) findViewById(R.id.yw0)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151ac));
        }
        findViewById(R.id.yw3).setVisibility(8);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        Integer numValueOf;
        float fT;
        int i2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
        LiveMode value;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        super.onCreate(bundle);
        initDialogUI();
        View viewFindViewById = findViewById(R.id._24o_res_0x7f0abce0);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 493));
        }
        if (C1452080nmV.LIZ.getValue().booleanValue()) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null) {
                value = interfaceC1702306eoYl1.getValue();
            } else {
                value = null;
            }
            if (value == LiveMode.SCREEN_RECORD) {
                this.isEnableMicOptiExp = true;
            }
        }
        int i3 = 8;
        if (this.isEnableMicOptiExp) {
            initBarLayout();
            View viewFindViewById2 = findViewById(R.id.wci);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            View viewFindViewById3 = findViewById(R.id.pdf);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
        } else {
            AdjustPercentBar adjustPercentBar = (AdjustPercentBar) findViewById(R.id.ase);
            if (adjustPercentBar != null) {
                adjustPercentBar.LIZIZ(C1621630sBy.LJ(R.color.__res_0x7f061d63), C1621630sBy.LJ(R.color.__res_0x7f061d58), C1621630sBy.LJ(R.color.__res_0x7f061d63));
            }
            AdjustPercentBar adjustPercentBar2 = (AdjustPercentBar) findViewById(R.id.ase);
            if (adjustPercentBar2 != null) {
                adjustPercentBar2.LIZ();
            }
            AdjustPercentBar adjustPercentBar3 = (AdjustPercentBar) findViewById(R.id.ase);
            if (adjustPercentBar3 != null) {
                adjustPercentBar3.LIZLLL(100, 1, 100, true);
            }
            AdjustPercentBar adjustPercentBar4 = (AdjustPercentBar) findViewById(R.id.ase);
            if (adjustPercentBar4 != null) {
                InterfaceC639450Ovs liveStream = getLiveStream();
                if (liveStream != null) {
                    fT = liveStream.t();
                } else {
                    fT = 0.01f;
                }
                adjustPercentBar4.setPercent((int) (fT * 100));
            }
            TextView textView = (TextView) findViewById(R.id.lp_);
            if (textView != null) {
                AdjustPercentBar adjustPercentBar5 = (AdjustPercentBar) findViewById(R.id.ase);
                if (adjustPercentBar5 != null) {
                    numValueOf = Integer.valueOf(adjustPercentBar5.getPercent());
                } else {
                    numValueOf = null;
                }
                textView.setText(String.valueOf(numValueOf));
            }
            AdjustPercentBar adjustPercentBar6 = (AdjustPercentBar) findViewById(R.id.ase);
            if (adjustPercentBar6 != null) {
                adjustPercentBar6.setOnLevelChangeListener(new InterfaceC1394760mI3() { // from class: X.0ntA
                    @Override // X.InterfaceC1394760mI3
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1394760mI3
                    public final void LIZLLL(int i4) {
                        TextView textView2 = (TextView) this.LIZ.findViewById(R.id.lp_);
                        if (textView2 != null) {
                            textView2.setText(String.valueOf(i4));
                        }
                    }

                    @Override // X.InterfaceC1394760mI3
                    public final void LIZ(int i4) {
                        InterfaceC639450Ovs liveStream2 = this.LIZ.getLiveStream();
                        if (liveStream2 != null) {
                            liveStream2.N(i4 / 100.0f);
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Room room = this.LIZ.getRoom();
                        if (room != null) {
                            linkedHashMap.put("room_id", String.valueOf(room.getId()));
                            linkedHashMap.put("anchor_id", room.getOwnerUserIdString());
                        }
                        linkedHashMap.put("status", String.valueOf(i4));
                        C2359291HGy.LIZLLL().sendLog("livesdk_quality_sound_click", linkedHashMap, new Object[0]);
                    }
                });
            }
            View viewFindViewById4 = findViewById(R.id.wci);
            if (viewFindViewById4 != null) {
                if (this.enableMic) {
                    i = 0;
                } else {
                    i = 8;
                }
                viewFindViewById4.setVisibility(i);
            }
            View viewFindViewById5 = findViewById(R.id.pdf);
            if (viewFindViewById5 != null) {
                if (this.enableMic) {
                    i3 = 0;
                }
                viewFindViewById5.setVisibility(i3);
            }
        }
        TextView textView2 = (TextView) findViewById(R.id.yw4);
        if (textView2 != null) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL2.vn1()) != null && interfaceC1162204ZtVn1.getValue().booleanValue()) {
                i2 = R.string.__res_0x7f1151b8;
            } else {
                i2 = R.string.__res_0x7f1151bb;
            }
            textView2.setText(C1621630sBy.LJJIII(i2));
        }
        View viewFindViewById6 = findViewById(R.id.yw4);
        if (viewFindViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS67S0100000_30(this, 45));
        }
        View viewFindViewById7 = findViewById(R.id.v56);
        if (viewFindViewById7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById7, new View.OnClickListener() { // from class: X.06br
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1684006br.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1684006br viewOnClickListenerC1684006br, View view) {
                    Room currentRoom;
                    String string;
                    String anchorId;
                    viewOnClickListenerC1684006br.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
                    String simpleName = null;
                    if (iLiveRoomService != null) {
                        currentRoom = iLiveRoomService.getCurrentRoom();
                    } else {
                        currentRoom = null;
                    }
                    String str = "";
                    if (currentRoom == null || (string = Long.valueOf(currentRoom.getId()).toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("room_id", string);
                    if (currentRoom != null && (anchorId = currentRoom.getAnchorId()) != null) {
                        str = anchorId;
                    }
                    linkedHashMap.put("anchor_id", str);
                    linkedHashMap.put("anchor_capability_status", "low");
                    linkedHashMap.put("capability_issue", "stuck");
                    linkedHashMap.put("capability_button_action", "on");
                    linkedHashMap.put("event_page", "capability_panel");
                    linkedHashMap.put("button_type", "restart");
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_capability_button_click", linkedHashMap, C274780Aj3.class);
                    IBaseBroadcastService iBaseBroadcastService = (IBaseBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class);
                    Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                    iBaseBroadcastService.showRestartBroadcastConfirmDialog(topActivity);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1684006br.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.AnchorPerfMonitorDialogNew$onCreate$4", "com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void unRegisterUsbReceiver(Context context, BroadcastReceiver usbReceiver) {
        Intrinsics.checkNotNullParameter(usbReceiver, "usbReceiver");
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, usbReceiver);
        }
    }

    public static void com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnchorPerfMonitorDialogNew anchorPerfMonitorDialogNew, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anchorPerfMonitorDialogNew, view);
        } else {
            OperateMonitor.onClick(view, anchorPerfMonitorDialogNew.getClass().getName());
            com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anchorPerfMonitorDialogNew, view);
        }
    }

    private final void loadDrawable(ImageView imageView, int i) {
        if (!this.drawableCache.containsKey(Integer.valueOf(i))) {
            this.drawableCache.put(Integer.valueOf(i), C1621630sBy.LJIIJJI(i));
        }
        imageView.setImageDrawable(this.drawableCache.get(Integer.valueOf(i)));
    }

    public final void registerUsbReceiver(Context context, BroadcastReceiver usbReceiver) {
        Intrinsics.checkNotNullParameter(usbReceiver, "usbReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        if (context != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, usbReceiver, intentFilter);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.anc11", "regusbrec4", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("AnchorPerfMonitorWidget", "register usb Receiver fail " + e);
            }
        }
    }

    public static void com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnchorPerfMonitorDialogNew anchorPerfMonitorDialogNew, View view) {
        String simpleName;
        anchorPerfMonitorDialogNew.com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(anchorPerfMonitorDialogNew.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.anc11", "com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // com.bytedance.android.live.room.discovery.IAnchorPerMonitorDialog
    public void switchMicStatus(int i, boolean z) {
        View viewFindViewById;
        View viewFindViewById2;
        String str;
        C0CMU pkService;
        View viewFindViewById3;
        if (this.isEnableMicOptiExp && i == 6) {
            i = 4;
        }
        this.curLevelMic = i;
        this.hasFocus = z;
        if (!isShowing()) {
            return;
        }
        switch (i) {
            case 5:
                InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
                if (interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) {
                    str = "相机收音";
                } else {
                    str = "已设置静音";
                }
                ImageView imageView = (ImageView) findViewById(R.id.kx2);
                if (imageView != null) {
                    loadDrawable(imageView, R.drawable.__res_0x7f086a6f);
                }
                TextView textView = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
                if (textView != null) {
                    textView.setText(str);
                }
                TextView textView2 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                if (textView2 != null) {
                    textView2.setText(new SSettingKey<String>() { // from class: X.0ncu
                    }.getValue());
                }
                if (!this.isEnableMicOptiExp) {
                    View viewFindViewById4 = findViewById(R.id.wci);
                    if (viewFindViewById4 != null) {
                        UtilityKotlinExtentionsKt.LJIL(viewFindViewById4);
                    }
                    View viewFindViewById5 = findViewById(R.id.pdf);
                    if (viewFindViewById5 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(viewFindViewById5);
                    }
                }
                InterfaceC312150C5i interfaceC312150C5i2 = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
                if (interfaceC312150C5i2 != null && interfaceC312150C5i2.isConnected()) {
                    TextView textView3 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                    if (textView3 != null) {
                        textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151a7));
                    }
                } else if (C633180Oll.LIZ.getValue().booleanValue()) {
                    TextView textView4 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                    if (textView4 != null) {
                        textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151a8));
                    }
                    View viewFindViewById6 = findViewById(R.id._2ow_res_0x7f0aba64);
                    if (viewFindViewById6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS40S0100000_2(this, 499));
                    }
                    View viewFindViewById7 = findViewById(R.id._2ox_res_0x7f0aba65);
                    if (viewFindViewById7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById7, new ACListenerS40S0100000_2(this, LivePhotoEditExperiments.DEFAULT));
                    }
                }
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null && (pkService = iLinkServiceExternal.getPkService()) != null && pkService.Ec() > 0) {
                    judgeIfNeedStartCountDown();
                    ImageView imageView2 = (ImageView) findViewById(R.id.kx2);
                    if (imageView2 != null) {
                        loadDrawable(imageView2, R.drawable.__res_0x7f086a70);
                    }
                    TextView textView5 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
                    if (textView5 != null) {
                        textView5.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1151a0));
                        break;
                    }
                }
                break;
            case 6:
                ImageView imageView3 = (ImageView) findViewById(R.id.kx2);
                if (imageView3 != null) {
                    loadDrawable(imageView3, R.drawable.__res_0x7f086a6d);
                }
                TextView textView6 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
                if (textView6 != null) {
                    textView6.setText("音频音量过大");
                }
                TextView textView7 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                if (textView7 != null) {
                    textView7.setText("建议调低音量或调整麦克风距离");
                }
                if (!this.isEnableMicOptiExp && (viewFindViewById2 = findViewById(R.id.pdf)) != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewFindViewById2);
                    break;
                }
                break;
            case 7:
                ImageView imageView4 = (ImageView) findViewById(R.id.kx2);
                if (imageView4 != null) {
                    loadDrawable(imageView4, R.drawable.__res_0x7f086a6b);
                }
                if (z) {
                    TextView textView8 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
                    if (textView8 != null) {
                        textView8.setText("无声音输出");
                    }
                    TextView textView9 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                    if (textView9 != null) {
                        textView9.setText("建议检查音频设置");
                    }
                } else {
                    TextView textView10 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
                    if (textView10 != null) {
                        textView10.setText("音频无声音输出");
                    }
                    TextView textView11 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                    if (textView11 != null) {
                        textView11.setText("麦克风权限被抢占，建议关闭其他使用麦克风的应用");
                    }
                }
                if (!new SSettingKey<Boolean>() { // from class: X.0OpQ
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue() && (viewFindViewById = findViewById(R.id.pdf)) != null) {
                    UtilityKotlinExtentionsKt.LJIJI(viewFindViewById);
                    break;
                }
                break;
            case 8:
                if (!this.isEnableMicOptiExp) {
                    if (new SSettingKey<Boolean>() { // from class: X.0OpQ
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        View viewFindViewById8 = findViewById(R.id.wci);
                        if (viewFindViewById8 != null) {
                            UtilityKotlinExtentionsKt.LJIL(viewFindViewById8);
                            break;
                        }
                    } else {
                        View viewFindViewById9 = findViewById(R.id.wci);
                        if (viewFindViewById9 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(viewFindViewById9);
                            break;
                        }
                    }
                }
                break;
            case 9:
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    ImageView imageView5 = (ImageView) findViewById(R.id.kx2);
                    if (imageView5 != null) {
                        loadDrawable(imageView5, R.drawable.__res_0x7f086a6b);
                    }
                    TextView textView12 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
                    if (textView12 != null) {
                        textView12.setText("音频无声音");
                    }
                    TextView textView13 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                    if (textView13 != null) {
                        textView13.setText("麦克风被占用，建议开启无障碍功能");
                    }
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                break;
            default:
                if (!this.enableMic) {
                    return;
                }
                ImageView imageView6 = (ImageView) findViewById(R.id.kx2);
                if (imageView6 != null) {
                    loadDrawable(imageView6, R.drawable.__res_0x7f086a71);
                }
                TextView textView14 = (TextView) findViewById(R.id._2ow_res_0x7f0aba64);
                if (textView14 != null) {
                    textView14.setText("音频状态正常");
                }
                TextView textView15 = (TextView) findViewById(R.id._2ox_res_0x7f0aba65);
                if (textView15 != null) {
                    textView15.setText("适当的音量可以保障观众观看体验");
                }
                if (!this.isEnableMicOptiExp && (viewFindViewById3 = findViewById(R.id.pdf)) != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewFindViewById3);
                    break;
                }
                break;
        }
        updateTitleUI();
        if (this.isEnableMicOptiExp) {
            refreshOptiMicBarLayoutUI();
        }
    }
}
