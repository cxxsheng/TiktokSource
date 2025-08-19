package com.bytedance.android.format.live.rips.stream;

import X.C0USQ;
import X.C0UUA;
import X.C1E0F;
import X.C2268301Djd;
import X.C2277361DyF;
import X.C2277441DyN;
import X.C2277931DzA;
import X.C2278321Dzn;
import X.C2278491E0e;
import X.C959380axp;
import X.C960280azH;
import X.InterfaceC1702306eo;
import X.InterfaceC2278411Dzw;
import X.InterfaceC952910anO;
import Y.AUListenerS231S0100000_49;
import android.animation.ValueAnimator;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.live.rips.stream.FormatRtcStreamAudioLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes46.dex */
public final class FormatRtcStreamAudioLogic extends BasicRipsLogic<C0UUA> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2278491E0e Companion;
    public boolean firstFrameRendered;
    public final Lazy formatRoomContext$delegate;
    public final Lazy formatRtcService$delegate;
    public final ReadOnlyProperty formatRtcServiceLogic$delegate;
    public boolean hasPaused;
    public boolean isAvatarAlive;
    public boolean isEnterWithRtcService;
    public boolean isServerAlive;
    public boolean isXplayRoom;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public Object muteModeChangeListener;
    public final C2278321Dzn rtcListener;
    public final ValueAnimator.AnimatorUpdateListener volumeChangeListener;

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final C2277931DzA getFormatRoomContext() {
        return (C2277931DzA) this.formatRoomContext$delegate.getValue();
    }

    public final InterfaceC2278411Dzw getFormatRtcService() {
        return (InterfaceC2278411Dzw) this.formatRtcService$delegate.getValue();
    }

    public final FormatLiveRtcServiceLogic getFormatRtcServiceLogic() {
        return (FormatLiveRtcServiceLogic) this.formatRtcServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        init();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        this.hasPaused = true;
        stopPlayLive$default(this, "page pause", true, false, 4, null);
        unsubscribeAnchorSpeakStream(true);
    }

    public final void mobStreamFirstFrame() {
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
            logServiceLogic.LJIJ("format_live_tech_rtc_remote_first_frame_render", null);
        }
        FormatLiveLogServiceLogic logServiceLogic2 = getLogServiceLogic();
        if (logServiceLogic2 != null) {
            logServiceLogic2.LJIL(FormatLiveMonitorData.RTC_REMOTE_FIRST_FRAME_RENDER, null, 0, "");
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1E0e] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatRtcStreamAudioLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatRtcStreamAudioLogic.class, "formatRtcServiceLogic", "getFormatRtcServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveRtcServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatRtcStreamAudioLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.1E0e
        };
    }

    private final boolean getDouyinMuteState() {
        Boolean boolValueOf;
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            boolValueOf = Boolean.valueOf(iHostAction.getMuteStatus());
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("douyinMuteState: ");
        sb.append(boolValueOf);
        ALogger.i("FormatRtcStreamAudioLogic", StringBuilderCache.release(sb));
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        stopPlayLive$default(this, "page destroy", this.isEnterWithRtcService, false, 4, null);
        unsubscribeAnchorSpeakStream(this.isXplayRoom);
        InterfaceC2278411Dzw formatRtcService = getFormatRtcService();
        if (formatRtcService != null) {
            formatRtcService.LIZJ(this.rtcListener);
        }
        this.isAvatarAlive = false;
        this.isServerAlive = false;
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            iHostAction.removeMuteStatusChangeListener(this.muteModeChangeListener);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoRl1;
        boolean z = false;
        this.hasPaused = false;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1702306eoRl1 = formatRoomContext.rl1()) != null && interfaceC1702306eoRl1.getValue().booleanValue()) {
            z = true;
        }
        startPlayLive(!z);
        subscribeAnchorSpeakStream();
    }

    public final void subscribeAnchorSpeakStream() {
        if (!this.isServerAlive) {
            return;
        }
        if (!getDouyinMuteState() && !this.hasPaused) {
            InterfaceC2278411Dzw formatRtcService = getFormatRtcService();
            if (formatRtcService != null) {
                formatRtcService.LJIIJ("subscribeAnchorSpeakStream", false);
            }
        } else {
            InterfaceC2278411Dzw formatRtcService2 = getFormatRtcService();
            if (formatRtcService2 != null) {
                formatRtcService2.LJIIJ("subscribeAnchorSpeakStream", true);
            }
        }
        InterfaceC2278411Dzw formatRtcService3 = getFormatRtcService();
        if (formatRtcService3 != null) {
            formatRtcService3.LJ("subscribeAnchorSpeakStream", false);
        }
    }

    public final void init() {
        boolean z;
        Object objAddMuteStatusChangeListener;
        C2277931DzA formatRoomContext = getFormatRoomContext();
        boolean z2 = false;
        if (formatRoomContext != null && C2277361DyF.LIZ(formatRoomContext)) {
            z = true;
        } else {
            z = false;
        }
        this.isEnterWithRtcService = z;
        C2277931DzA formatRoomContext2 = getFormatRoomContext();
        if (formatRoomContext2 != null && C2277361DyF.LIZLLL(formatRoomContext2)) {
            z2 = true;
        }
        this.isXplayRoom = z2;
        if (this.isEnterWithRtcService) {
            FormatUtil.LJIIZILJ("带RTC进房，直接开始播放流");
            this.isAvatarAlive = true;
            this.isServerAlive = true;
        }
        InterfaceC2278411Dzw formatRtcService = getFormatRtcService();
        if (formatRtcService != null) {
            formatRtcService.LJIIL(this.rtcListener);
        }
        EventBusWrapper.register(this);
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction != null) {
            objAddMuteStatusChangeListener = iHostAction.addMuteStatusChangeListener(new InterfaceC952910anO() { // from class: X.1E08
                @Override // X.InterfaceC952910anO
                public final void LIZ(boolean z3) {
                    boolean z4;
                    InterfaceC1702306eo<Boolean> interfaceC1702306eoRl1;
                    if (!z3) {
                        FormatUtil.LJIIZILJ("全局静音状态改变");
                        InterfaceC2278411Dzw formatRtcService2 = this.LIZ.getFormatRtcService();
                        if (formatRtcService2 != null) {
                            C2277931DzA formatRoomContext3 = this.LIZ.getFormatRoomContext();
                            if (formatRoomContext3 != null && (interfaceC1702306eoRl1 = formatRoomContext3.rl1()) != null && interfaceC1702306eoRl1.getValue().booleanValue()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            formatRtcService2.LJIILJJIL("onMuteModeStatusChanged", !z4);
                        }
                        this.LIZ.subscribeAnchorSpeakStream();
                    }
                }
            });
        } else {
            objAddMuteStatusChangeListener = null;
        }
        this.muteModeChangeListener = objAddMuteStatusChangeListener;
    }

    public final void switchStream() {
        boolean z;
        InterfaceC1702306eo<Long> interfaceC1702306eoKl1;
        if (!this.isAvatarAlive) {
            return;
        }
        ALogger.i("FormatRtcStreamAudioLogic", "switchStream");
        if (!getDouyinMuteState() && !this.hasPaused) {
            z = false;
        } else {
            z = true;
        }
        InterfaceC2278411Dzw formatRtcService = getFormatRtcService();
        if (formatRtcService != null) {
            formatRtcService.LJIILJJIL("switchStream", z);
        }
        if (z) {
            FormatUtil.LJIIZILJ("保持拉流静音");
        } else {
            FormatUtil.LJIIZILJ("取消拉流静音");
        }
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1702306eoKl1 = formatRoomContext.kl1()) != null) {
            interfaceC1702306eoKl1.LIZLLL(Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277441DyN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onDestroy();
    }

    private final void unsubscribeAnchorSpeakStream(boolean z) {
        InterfaceC2278411Dzw formatRtcService;
        if (!this.isServerAlive) {
            return;
        }
        if (!z && (formatRtcService = getFormatRtcService()) != null) {
            formatRtcService.LJ("unsubscribeAnchorSpeakStream", true);
        }
        InterfaceC2278411Dzw formatRtcService2 = getFormatRtcService();
        if (formatRtcService2 != null) {
            formatRtcService2.LJIIJ("unsubscribeAnchorSpeakStream", true);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(FormatLiveEvent$FormatCommonEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C2268301Djd.LIZ[event.LIZ.ordinal()] == 1) {
            switchStream();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0USQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (SettingsManager.getInstance().getBooleanValue("enable_format_live_interrupt_voice", true)) {
            if (event.LIZ) {
                ALogger.i("FormatRtcStreamAudioLogic", "FormatLiveInterruptSEIVoiceEvent mute");
                InterfaceC2278411Dzw formatRtcService = getFormatRtcService();
                if (formatRtcService != null) {
                    formatRtcService.LJII(0.0f);
                    return;
                }
                return;
            }
            ALogger.i("FormatRtcStreamAudioLogic", "FormatLiveInterruptSEIVoiceEvent unmute");
            InterfaceC2278411Dzw formatRtcService2 = getFormatRtcService();
            if (formatRtcService2 == null) {
                return;
            }
            formatRtcService2.LJII(1.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1Dzn] */
    public FormatRtcStreamAudioLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.liveServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.formatRoomContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 58));
        this.formatRtcServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveRtcServiceLogic.class, null);
        this.formatRtcService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 59));
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.volumeChangeListener = new AUListenerS231S0100000_49(this, 2);
        this.rtcListener = new C1E0F() { // from class: X.1Dzn
            @Override // X.C1E0F, X.C0P98
            public final void LIZ() {
                InterfaceC1702306eo<Boolean> interfaceC1702306eoRl1;
                this.LIZ.firstFrameRendered = true;
                EventBusWrapper.post(new Object() { // from class: X.1Dxt
                });
                FormatUtil.LJIIZILJ("首帧拉到啦！");
                C2277931DzA formatRoomContext = this.LIZ.getFormatRoomContext();
                if (formatRoomContext != null && (interfaceC1702306eoRl1 = formatRoomContext.rl1()) != null && interfaceC1702306eoRl1.getValue().booleanValue()) {
                    this.LIZ.switchStream();
                }
                this.LIZ.mobStreamFirstFrame();
            }

            @Override // X.C1E0F, X.C0P98
            public final void LIZIZ(String str) {
                String videoUid;
                InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
                FormatLiveRoom value;
                FormatLiveRoom.RtcInfo rtcInfo;
                C2277931DzA formatRoomContext = this.LIZ.getFormatRoomContext();
                if (formatRoomContext != null && (interfaceC1162704ZyPl1 = formatRoomContext.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (rtcInfo = value.getRtcInfo()) != null) {
                    videoUid = rtcInfo.getVideoUid();
                } else {
                    videoUid = null;
                }
                if (Intrinsics.areEqual(str, videoUid)) {
                    FormatRtcStreamAudioLogic.stopPlayLive$default(this.LIZ, "avatar leaved", false, false, 6, null);
                }
            }

            @Override // X.C1E0F, X.C0P98
            public final void onFirstRemoteAudioFrame(String str) {
                String serverUid;
                InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
                FormatLiveRoom value;
                FormatLiveRoom.RtcInfo rtcInfo;
                C2277931DzA formatRoomContext = this.LIZ.getFormatRoomContext();
                if (formatRoomContext != null && (interfaceC1162704ZyPl1 = formatRoomContext.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (rtcInfo = value.getRtcInfo()) != null) {
                    serverUid = rtcInfo.getServerUid();
                } else {
                    serverUid = null;
                }
                if (Intrinsics.areEqual(str, serverUid)) {
                    FormatUtil.LJIIZILJ("拉到讲解音频首帧");
                }
            }

            @Override // X.C1E0F, X.C0P98
            public final void onUserJoined(String s) {
                String videoUid;
                InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
                FormatLiveRoom value;
                FormatLiveRoom.RtcInfo rtcInfo;
                InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl12;
                FormatLiveRoom value2;
                FormatLiveRoom.RtcInfo rtcInfo2;
                Intrinsics.checkNotNullParameter(s, "s");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserJoined ");
                sb.append(s);
                ALogger.i("FormatRtcStreamAudioLogic", StringBuilderCache.release(sb));
                C2277931DzA formatRoomContext = this.LIZ.getFormatRoomContext();
                String serverUid = null;
                if (formatRoomContext != null && (interfaceC1162704ZyPl12 = formatRoomContext.pl1()) != null && (value2 = interfaceC1162704ZyPl12.getValue()) != null && (rtcInfo2 = value2.getRtcInfo()) != null) {
                    videoUid = rtcInfo2.getVideoUid();
                } else {
                    videoUid = null;
                }
                if (Intrinsics.areEqual(s, videoUid)) {
                    FormatRtcStreamAudioLogic formatRtcStreamAudioLogic = this.LIZ;
                    formatRtcStreamAudioLogic.isAvatarAlive = true;
                    formatRtcStreamAudioLogic.startPlayLive(true);
                }
                C2277931DzA formatRoomContext2 = this.LIZ.getFormatRoomContext();
                if (formatRoomContext2 != null && (interfaceC1162704ZyPl1 = formatRoomContext2.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (rtcInfo = value.getRtcInfo()) != null) {
                    serverUid = rtcInfo.getServerUid();
                }
                if (Intrinsics.areEqual(s, serverUid)) {
                    FormatRtcStreamAudioLogic formatRtcStreamAudioLogic2 = this.LIZ;
                    formatRtcStreamAudioLogic2.isServerAlive = true;
                    formatRtcStreamAudioLogic2.subscribeAnchorSpeakStream();
                }
            }
        };
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C960280azH event) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoRl1;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = false;
        if (event.LIZ) {
            ALogger.i("FormatRtcStreamAudioLogic", "FormatLiveMuteEvent start");
            stopPlayLive("FormatLiveMuteEvent", true, false);
            unsubscribeAnchorSpeakStream(true);
            return;
        }
        ALogger.i("FormatRtcStreamAudioLogic", "FormatLiveMuteEvent end");
        C2277931DzA formatRoomContext = getFormatRoomContext();
        if (formatRoomContext != null && (interfaceC1702306eoRl1 = formatRoomContext.rl1()) != null && interfaceC1702306eoRl1.getValue().booleanValue()) {
            z = true;
        }
        startPlayLive(!z);
        subscribeAnchorSpeakStream();
    }

    public final void startPlayLive(boolean z) {
        String str;
        boolean z2;
        if (!this.isAvatarAlive) {
            return;
        }
        if (z) {
            str = "静音";
        } else {
            str = "";
        }
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始");
        sb.append(str);
        sb.append("拉流");
        FormatUtil.LJIIZILJ(StringBuilderCache.release(sb));
        if (!z && !getDouyinMuteState()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            InterfaceC2278411Dzw formatRtcService = getFormatRtcService();
            if (formatRtcService != null) {
                formatRtcService.LJIILJJIL("startPlayLive", true);
            }
        } else {
            InterfaceC2278411Dzw formatRtcService2 = getFormatRtcService();
            if (formatRtcService2 != null) {
                formatRtcService2.LJIILJJIL("startPlayLive", false);
            }
        }
        InterfaceC2278411Dzw formatRtcService3 = getFormatRtcService();
        if (formatRtcService3 != null) {
            formatRtcService3.LJIIIZ("startPlayLive", false);
        }
        setState(AFLambdaS377S0000000_19.get$arr$(26));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C959380axp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.isAvatarAlive) {
            return;
        }
        if (event.LIZ) {
            ALogger.i("FormatRtcStreamAudioLogic", "onFormatLiveExplainSEIEvent start");
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            FormatUtil.LJIJI(1.0f, 0.3f, this.volumeChangeListener);
        } else {
            ALogger.i("FormatRtcStreamAudioLogic", "onFormatLiveExplainSEIEvent end");
            TransmitHandler transmitHandler2 = FormatUtil.LIZ;
            FormatUtil.LJIJI(0.3f, 1.0f, this.volumeChangeListener);
        }
    }

    private final void stopPlayLive(String str, boolean z, boolean z2) {
        InterfaceC2278411Dzw formatRtcService;
        InterfaceC2278411Dzw formatRtcService2;
        if (!this.isAvatarAlive) {
            return;
        }
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("暂停拉流: ");
        sb.append(str);
        FormatUtil.LJIIZILJ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopPlayLive, reason: ");
        sb2.append(str);
        ALogger.i("FormatRtcStreamAudioLogic", StringBuilderCache.release(sb2));
        InterfaceC2278411Dzw formatRtcService3 = getFormatRtcService();
        if (formatRtcService3 != null) {
            formatRtcService3.LJIILJJIL("stopPLayLive", true);
        }
        if (!z && (formatRtcService2 = getFormatRtcService()) != null) {
            formatRtcService2.LJIIIZ("stopPLayLive", true);
        }
        if (z2 && (formatRtcService = getFormatRtcService()) != null) {
            formatRtcService.LJIILIIL();
        }
    }

    public static /* synthetic */ void stopPlayLive$default(FormatRtcStreamAudioLogic formatRtcStreamAudioLogic, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        formatRtcStreamAudioLogic.stopPlayLive(str, z, z2);
    }
}
