package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.launch.register.DeviceIdChangedRegisterKt;
import com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.AudioPropertiesInfo;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12U8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12U8 implements IHamletRtcWrapper {
    public static final TransmitHandler LIZIZ;
    public static C12UE LIZLLL;
    public static C12UM LJ;
    public static RTCEngine LJFF;
    public static RTCRoom LJI;
    public static String LJII;
    public static String LJIIIIZZ;
    public static String LJIIIZ;
    public static String LJIIJ;
    public static boolean LJIILIIL;
    public static boolean LJIILJJIL;
    public static boolean LJIILL;
    public static boolean LJIILLIIL;
    public static final C12U8 LIZ = new C12U8();
    public static final ArrayList<C12UB> LJIIJJI = new ArrayList<>();
    public static final ArrayList<C12UP> LJIIL = new ArrayList<>();
    public static volatile boolean LIZJ = false;

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final String curAppId() {
        return LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final String curChannelId() {
        return LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final String curToken() {
        return LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final String curUserId() {
        return LJII;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean hasJoinedRoom() {
        return LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean isEnableLocalAudio() {
        return LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean isMuteAllRemoteAudio() {
        return LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean isMuteLocalAudio() {
        return LJIILLIIL;
    }

    public static boolean LJIIIIZZ() {
        if (!LIZJ && LJFF != null) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ() {
        if (!LIZJ && LJI != null) {
            return true;
        }
        return false;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HamletRtcWrapperImplForDouYin_<clinit>_mRuntimeHandler");
        LIZIZ = transmitHandler;
    }

    public static void LIZIZ() {
        RTCRoom rTCRoom = LJI;
        if (rTCRoom == null) {
            return;
        }
        try {
            rTCRoom.leaveRoom();
            RTCRoom rTCRoom2 = LJI;
            if (rTCRoom2 != null) {
                rTCRoom2.setRTCRoomEventHandler(null);
            }
            RTCRoom rTCRoom3 = LJI;
            if (rTCRoom3 != null) {
                rTCRoom3.destroy();
            }
            LJI = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "forceLeaveChannel", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "forceLeaveChannel error " + e);
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean leaveChannel() {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveChannel uid: ");
        sb.append(LJII);
        LogUtil.LIZLLL("HamletWorldRtcImpl", StringBuilderCache.release(sb));
        if (!LJIIIIZZ()) {
            return false;
        }
        LIZIZ();
        return true;
    }

    public static void LIZ() {
        try {
            if (C12R8.LJIIL()) {
                RTCEngine rTCEngine = LJFF;
                if (rTCEngine != null) {
                    rTCEngine.setAudioScenario(AudioScenarioType.GAMESTREAMING);
                }
                LogUtil.LIZLLL("HamletWorldRtcImpl", "setAudioScenario:GAMESTREAMING");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "configAudioScenario", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "configAudioScenario error " + e);
            WorldTechMonitor.monitorException("configAudioScenario", "failed:" + e.getMessage());
        }
    }

    public static void LJI() {
        try {
            if (C12R8.LJIIJ() && C12R8.LJIIL() && !C12TL.LIZ()) {
                RTCEngine rTCEngine = LJFF;
                if (rTCEngine != null) {
                    rTCEngine.setAudioScenario(AudioScenarioType.GAMESTREAMING);
                }
                LogUtil.LIZLLL("HamletWorldRtcImpl", "setAudioScenario:GAMESTREAMING");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "resetAudioScenario", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "resetAudioScenario error " + e);
            WorldTechMonitor.monitorException("resetAudioScenario", "failed:" + e.getMessage());
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final synchronized boolean destroyEngine() {
        try {
            LIZJ = true;
            LJIILIIL = false;
            LJIILL = false;
            LJIILJJIL = false;
            LJIILLIIL = false;
            RTCEngine rTCEngine = LJFF;
            if (rTCEngine != null) {
                rTCEngine.stopAudioCapture();
                LIZIZ();
                RTCEngine.destroyRTCEngineMulti(LJFF);
                LJFF = null;
                LogUtil.LIZLLL("HamletWorldRtcImpl", "destroy set engine null");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "destroyEngine", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "destroy engine error " + e);
            WorldTechMonitor.monitorException("destroyRtcEngine", "destroy engine error " + e);
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean muteAllRemoteAudioStream() {
        Integer numValueOf;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "muteAllRemoteAudioStream");
        if (!LJIIIZ()) {
            WorldTechMonitor.monitorException("muteAllRemoteAudioStreamRtc", "failed");
            return false;
        }
        try {
            RTCRoom rTCRoom = LJI;
            if (rTCRoom != null) {
                numValueOf = Integer.valueOf(rTCRoom.subscribeAllStreamsAudio(false));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    LJIILJJIL = true;
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("muteAllRemoteAudioStreamRtc", "failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "muteAllRemoteAudioStream", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "muteAllRemoteAudioStream error " + e);
            WorldTechMonitor.monitorException("muteAllRemoteAudioStreamRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean unmuteAllRemoteAudioStream() {
        Integer numValueOf;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "unmuteAllRemoteAudioStream");
        if (!LJIIIZ()) {
            WorldTechMonitor.monitorException("unmuteAllRemoteAudioStreamRtc", "failed");
            return false;
        }
        try {
            RTCRoom rTCRoom = LJI;
            if (rTCRoom != null) {
                numValueOf = Integer.valueOf(rTCRoom.subscribeAllStreamsAudio(true));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    LJIILJJIL = false;
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("unmuteAllRemoteAudioStreamRtc", "failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "unmuteAllRemoteAudioStream", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "unmuteAllRemoteAudioStream error " + e);
            WorldTechMonitor.monitorException("unmuteAllRemoteAudioStreamRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean disableLocalAudio() {
        Integer numValueOf;
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "disableLocalAudio uid: " + LJII);
        if (!LJIIIIZZ()) {
            return false;
        }
        try {
            LJI();
            RTCEngine rTCEngine = LJFF;
            if (rTCEngine != null) {
                numValueOf = Integer.valueOf(rTCEngine.stopAudioCapture());
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    LJIILL = false;
                    LIZLLL(false);
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("disableLocalAudioRtc", "failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "disableLocalAudio", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "disableLocalAudio error " + e);
            WorldTechMonitor.monitorException("disableLocalAudioRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean enableLocalAudio() {
        Integer numValueOf;
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "enableLocalAudio uid: " + LJII);
        if (!LJIIIIZZ()) {
            WorldTechMonitor.monitorException("enableLocalAudioRtc", "failed");
            return false;
        }
        try {
            LIZ();
            RTCEngine rTCEngine = LJFF;
            if (rTCEngine != null) {
                numValueOf = Integer.valueOf(rTCEngine.startAudioCapture());
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    LJIILL = true;
                    LIZLLL(true);
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("enableLocalAudioRtc", "failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "enableLocalAudio", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "enableLocalAudio error " + e);
            WorldTechMonitor.monitorException("enableLocalAudioRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean muteLocalAudioStream() {
        Integer numValueOf;
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "muteLocalAudioStream uid: " + LJII);
        if (!LJIIIZ()) {
            WorldTechMonitor.monitorException("muteLocalAudioStreamRtc", "failed");
            return false;
        }
        try {
            RTCRoom rTCRoom = LJI;
            if (rTCRoom != null) {
                numValueOf = Integer.valueOf(rTCRoom.publishStreamAudio(false));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    LJIILLIIL = true;
                    LJ(true);
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("muteLocalAudioStreamRtc", "failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "muteLocalAudioStream", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "muteLocalAudioStream error " + e);
            WorldTechMonitor.monitorException("muteLocalAudioStreamRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean unmuteLocalAudioStream() {
        Integer numValueOf;
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "unmuteLocalAudioStream uid: " + LJII);
        if (!LJIIIZ()) {
            WorldTechMonitor.monitorException("unmuteLocalAudioStreamRtc", "failed");
            return false;
        }
        try {
            RTCRoom rTCRoom = LJI;
            if (rTCRoom != null) {
                numValueOf = Integer.valueOf(rTCRoom.publishStreamAudio(true));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    LJIILLIIL = false;
                    LJ(false);
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("unmuteLocalAudioStreamRtc", "failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "unmuteLocalAudioStream", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "unmuteLocalAudioStream error " + e);
            WorldTechMonitor.monitorException("unmuteLocalAudioStreamRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    public static void LJII(Runnable runnable) {
        TransmitHandler transmitHandler = LIZIZ;
        if (transmitHandler != null) {
            transmitHandler.post(runnable);
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final void removeEngineEventCallback(C12UB callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJIIJJI.remove(callback);
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final void removeRtcRoomEventCallback(C12UP callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJIIL.remove(callback);
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final void addEngineEventCallback(C12UB callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList<C12UB> arrayList = LJIIJJI;
        if (arrayList.contains(callback)) {
            return;
        }
        arrayList.add(callback);
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final void addRtcRoomEventCallback(C12UP callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList<C12UP> arrayList = LJIIL;
        if (arrayList.contains(callback)) {
            return;
        }
        arrayList.add(callback);
    }

    public static void LIZLLL(boolean z) {
        Iterator<C12UP> it = LJIIL.iterator();
        while (it.hasNext()) {
            it.next().LJIIL(z);
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyOnLocalAudioEnableChanged ");
        sb.append(z);
        LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb));
    }

    public static void LJ(boolean z) {
        Iterator<C12UP> it = LJIIL.iterator();
        while (it.hasNext()) {
            it.next().LJII(z);
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyOnLocalAudioMuteChanged ");
        sb.append(z);
        LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean adjustPlaybackSignalVolume(int i) {
        Integer numValueOf;
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "adjustPlaybackSignalVolume " + i);
        if (!LJIIIIZZ()) {
            WorldTechMonitor.monitorException("adjustPlaybackSignalVolumeRtc", "failed");
            return false;
        }
        try {
            RTCEngine rTCEngine = LJFF;
            if (rTCEngine != null) {
                if (i < 0) {
                    i = 0;
                } else if (i > 400) {
                    i = 400;
                }
                numValueOf = Integer.valueOf(rTCEngine.setPlaybackVolume(i));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("adjustPlaybackSignalVolumeRtc", "failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "adjustPlaybackSignalVolume", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "adjustPlaybackSignalVolume error " + e);
            WorldTechMonitor.monitorException("adjustPlaybackSignalVolumeRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean adjustRecordingSignalVolume(int i) {
        Integer numValueOf;
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "adjustRecordingSignalVolume " + i);
        if (!LJIIIIZZ()) {
            WorldTechMonitor.monitorException("adjustRecordingSignalVolumeRtc", "failed");
            return false;
        }
        try {
            RTCEngine rTCEngine = LJFF;
            if (rTCEngine != null) {
                StreamIndex streamIndex = StreamIndex.STREAM_INDEX_MAIN;
                if (i < 0) {
                    i = 0;
                } else if (i > 400) {
                    i = 400;
                }
                numValueOf = Integer.valueOf(rTCEngine.setCaptureVolume(streamIndex, i));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("adjustRecordingSignalVolumeRtc", "failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "adjustRecordingSignalVolume", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "adjustRecordingSignalVolume error " + e);
            WorldTechMonitor.monitorException("adjustRecordingSignalVolumeRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.12UE] */
    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean createEngine(String appId) throws JSONException {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (LJFF != null && !LIZJ) {
            return true;
        }
        LJIIIZ = appId;
        EngineConfig engineConfig = new EngineConfig();
        engineConfig.context = C1223300hpV.LIZ();
        engineConfig.appID = appId;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("Default", 1);
            jSONObject2.put("ChatRoom", 1);
            jSONObject2.put("GameStreaming", 1);
            jSONObject2.put("Chorus", 1);
            jSONObject.put("rtc.audio_mode_strategy", jSONObject2);
            String str = DeviceIdChangedRegisterKt.LIZ;
            if (str == null) {
                str = "";
            }
            jSONObject.put("rtc.device_id", str);
            engineConfig.parameters = jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "ceng", "org/json/JSONException", ProfileManager.VERSION);
            Lazy lazy = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "Create engine param error " + e);
        }
        try {
            if (LIZLLL == null) {
                LIZLLL = new IRTCEngineEventHandler() { // from class: X.12UE
                    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
                    public final void onError(final int i) {
                        super.onError(i);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12U9
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    C12U8 c12u82 = C12U8.LIZ;
                                    int i2 = i;
                                    Iterator<C12UB> it = C12U8.LJIIJJI.iterator();
                                    while (it.hasNext()) {
                                        it.next().LJIILIIL(i2);
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("err:");
                                    sb.append(i2);
                                    WorldTechMonitor.monitorException("onRtcEngineError", StringBuilderCache.release(sb));
                                    Lazy lazy2 = LogUtil.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("notifyOnError ");
                                    sb2.append(i2);
                                    LogUtil.LIZIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb2));
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
                    public final void onWarning(final int i) {
                        super.onWarning(i);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UA
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    C12U8 c12u82 = C12U8.LIZ;
                                    int i2 = i;
                                    Iterator<C12UB> it = C12U8.LJIIJJI.iterator();
                                    while (it.hasNext()) {
                                        it.next().LIZ(i2);
                                    }
                                    if (i2 != -5002) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("warn:");
                                        sb.append(i2);
                                        WorldTechMonitor.monitorException("onRtcEngineWarning", StringBuilderCache.release(sb));
                                        Lazy lazy2 = LogUtil.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("notifyOnWarning ");
                                        sb2.append(i2);
                                        LogUtil.LIZIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb2));
                                    }
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
                    public final void onFirstLocalAudioFrame(final StreamIndex streamIndex) {
                        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
                        super.onFirstLocalAudioFrame(streamIndex);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    String str2 = C12U8.LJIIIIZZ;
                                    int iValue = streamIndex.value();
                                    Iterator<C12UB> it = C12U8.LJIIJJI.iterator();
                                    while (it.hasNext()) {
                                        it.next().LJIIJJI(iValue, str2);
                                    }
                                    Lazy lazy2 = LogUtil.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("notifyOnFirstLocalAudioFrame ");
                                    sb.append(str2);
                                    sb.append(", ");
                                    sb.append(iValue);
                                    LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb));
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
                    public final void onFirstRemoteAudioFrame(final RemoteStreamKey remoteStreamKey) {
                        Intrinsics.checkNotNullParameter(remoteStreamKey, "remoteStreamKey");
                        super.onFirstRemoteAudioFrame(remoteStreamKey);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    String str2 = C12U8.LJIIIIZZ;
                                    String userId = remoteStreamKey.getUserId();
                                    Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                                    int iValue = remoteStreamKey.getStreamIndex().value();
                                    Iterator<C12UB> it = C12U8.LJIIJJI.iterator();
                                    while (it.hasNext()) {
                                        it.next().LJI(iValue, str2, userId);
                                    }
                                    Lazy lazy2 = LogUtil.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("notifyOnFirstRemoteAudioFrame ");
                                    sb.append(str2);
                                    sb.append(", ");
                                    sb.append(userId);
                                    sb.append(" ,");
                                    sb.append(iValue);
                                    LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb));
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
                    public final void onLocalAudioPropertiesReport(final LocalAudioPropertiesInfo[] audioPropertiesInfos) {
                        Intrinsics.checkNotNullParameter(audioPropertiesInfos, "audioPropertiesInfos");
                        super.onLocalAudioPropertiesReport(audioPropertiesInfos);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr = audioPropertiesInfos;
                                    int length = localAudioPropertiesInfoArr.length;
                                    int length2 = localAudioPropertiesInfoArr.length;
                                    for (int i = 0; i < length2; i++) {
                                        LocalAudioPropertiesInfo localAudioPropertiesInfo = localAudioPropertiesInfoArr[i];
                                        C12U8 c12u82 = C12U8.LIZ;
                                        String str2 = C12U8.LJIIIIZZ;
                                        String str3 = C12U8.LJII;
                                        AudioPropertiesInfo audioPropertiesInfo = localAudioPropertiesInfo.audioPropertiesInfo;
                                        C12U8.LIZJ(length, i, audioPropertiesInfo.linearVolume, audioPropertiesInfo.nonlinearVolume, str2, str3);
                                    }
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
                    public final void onRemoteAudioPropertiesReport(final RemoteAudioPropertiesInfo[] audioPropertiesInfos, int i) {
                        Intrinsics.checkNotNullParameter(audioPropertiesInfos, "audioPropertiesInfos");
                        super.onRemoteAudioPropertiesReport(audioPropertiesInfos, i);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UF
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr = audioPropertiesInfos;
                                    int length = remoteAudioPropertiesInfoArr.length;
                                    int length2 = remoteAudioPropertiesInfoArr.length;
                                    for (int i2 = 0; i2 < length2; i2++) {
                                        RemoteAudioPropertiesInfo remoteAudioPropertiesInfo = remoteAudioPropertiesInfoArr[i2];
                                        C12U8 c12u82 = C12U8.LIZ;
                                        String str2 = C12U8.LJIIIIZZ;
                                        String userId = remoteAudioPropertiesInfo.streamKey.getUserId();
                                        AudioPropertiesInfo audioPropertiesInfo = remoteAudioPropertiesInfo.audioPropertiesInfo;
                                        C12U8.LIZJ(length, i2, audioPropertiesInfo.linearVolume, audioPropertiesInfo.nonlinearVolume, str2, userId);
                                    }
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
                    public final void onUserStartAudioCapture(final String roomId, final String uid) {
                        Intrinsics.checkNotNullParameter(roomId, "roomId");
                        Intrinsics.checkNotNullParameter(uid, "uid");
                        super.onUserStartAudioCapture(roomId, uid);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UH
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    C12U8 c12u82 = C12U8.LIZ;
                                    C12U8.LJFF(roomId, uid, true);
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
                    public final void onUserStopAudioCapture(final String roomId, final String uid) {
                        Intrinsics.checkNotNullParameter(roomId, "roomId");
                        Intrinsics.checkNotNullParameter(uid, "uid");
                        super.onUserStopAudioCapture(roomId, uid);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    C12U8 c12u82 = C12U8.LIZ;
                                    C12U8.LJFF(roomId, uid, false);
                                }
                            }
                        });
                    }
                };
            }
            RTCEngine rTCEngineCreateRTCEngineMulti = RTCEngine.createRTCEngineMulti(engineConfig, LIZLLL);
            LJFF = rTCEngineCreateRTCEngineMulti;
            if (rTCEngineCreateRTCEngineMulti == null) {
                LogUtil.LIZIZ("HamletWorldRtcImpl", "Create engine failed");
                WorldTechMonitor.monitorException("createRtcEngine", "create engine failed");
                return false;
            }
            LIZJ = false;
            LogUtil.LIZLLL("HamletWorldRtcImpl", "Create engine success");
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "ceng", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "create engine error " + e2);
            WorldTechMonitor.monitorException("createRtcEngine", "create engine error " + e2);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean enableAudioVolumeIndication(int i) {
        Integer numValueOf;
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "enableAudioVolumeIndication " + i);
        if (!LJIIIIZZ()) {
            WorldTechMonitor.monitorException("enableAudioVolumeIndicationRtc", "failed");
            return false;
        }
        try {
            RTCEngine rTCEngine = LJFF;
            if (rTCEngine != null) {
                numValueOf = Integer.valueOf(rTCEngine.enableAudioPropertiesReport(new AudioPropertiesConfig(i)));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("enableAudioVolumeIndicationRtc", "failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "enableAudioVolumeIndication", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "enableAudioVolumeIndication error " + e);
            WorldTechMonitor.monitorException("enableAudioVolumeIndicationRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean muteRemoteAudioStream(String userId) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "muteRemoteAudioStream uid: " + userId);
        if (!LJIIIZ()) {
            WorldTechMonitor.monitorException("muteRemoteAudioStreamRtc", "failed");
            return false;
        }
        try {
            RTCRoom rTCRoom = LJI;
            if (rTCRoom != null) {
                numValueOf = Integer.valueOf(rTCRoom.subscribeStreamAudio(userId, false));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("muteRemoteAudioStreamRtc", "userId:" + userId + ",failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "muteRemoteAudioStream", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "muteRemoteAudioStream error " + e);
            WorldTechMonitor.monitorException("muteRemoteAudioStreamRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean unmuteRemoteAudioStream(String userId) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZLLL("HamletWorldRtcImpl", "unmuteRemoteAudioStream uid: " + userId);
        if (!LJIIIZ()) {
            WorldTechMonitor.monitorException("unmuteRemoteAudioStreamRtc", "failed");
            return false;
        }
        try {
            RTCRoom rTCRoom = LJI;
            if (rTCRoom != null) {
                numValueOf = Integer.valueOf(rTCRoom.subscribeStreamAudio(userId, true));
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    return true;
                }
            } else {
                numValueOf = null;
            }
            WorldTechMonitor.monitorException("unmuteRemoteAudioStreamRtc", "userId:" + userId + ",failed: " + numValueOf);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "unmuteRemoteAudioStream", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            LogUtil.LIZIZ("HamletWorldRtcImpl", "unmuteRemoteAudioStream error " + e);
            WorldTechMonitor.monitorException("unmuteRemoteAudioStreamRtc", "failed:" + e.getMessage());
            return false;
        }
    }

    public static void LJFF(String str, String str2, boolean z) {
        Iterator<C12UB> it = LJIIJJI.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(str, str2, z);
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyOnUserEnableLocalAudio ");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(z);
        LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.12UM] */
    @Override // com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper
    public final boolean joinChannel(String channelId, String userId, String token) {
        RTCRoom rTCRoomCreateRTCRoom;
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(token, "token");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinChannel: ");
        sb.append(channelId);
        sb.append(" uid: ");
        sb.append(userId);
        LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb));
        if (!LJIIIIZZ()) {
            return false;
        }
        try {
            RTCEngine rTCEngine = LJFF;
            if (rTCEngine != null) {
                rTCEngine.stopVideoCapture();
            }
            RTCEngine rTCEngine2 = LJFF;
            if (rTCEngine2 != null) {
                rTCEngine2.startAudioCapture();
            }
            LJII = userId;
            LJIIIIZZ = channelId;
            LJIIJ = token;
            RTCEngine rTCEngine3 = LJFF;
            Integer numValueOf = null;
            if (rTCEngine3 != null) {
                rTCRoomCreateRTCRoom = rTCEngine3.createRTCRoom(channelId);
            } else {
                rTCRoomCreateRTCRoom = null;
            }
            LJI = rTCRoomCreateRTCRoom;
            if (rTCRoomCreateRTCRoom == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createRTCRoom failed ");
                sb2.append(channelId);
                LogUtil.LIZIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("createRTCRoom failed ");
                sb3.append(channelId);
                WorldTechMonitor.monitorException("joinRtcChannel", StringBuilderCache.release(sb3));
                return false;
            }
            if (LJ == null) {
                LJ = new IRTCRoomEventHandler() { // from class: X.12UM
                    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onUserJoined(final UserInfo userInfo) {
                        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onUserJoined ");
                        sb4.append(userInfo.getUid());
                        LogUtil.LIZLLL("HamletWorldRtcImpl", StringBuilderCache.release(sb4));
                        super.onUserJoined(userInfo);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    String str = C12U8.LJIIIIZZ;
                                    String uid = userInfo.getUid();
                                    Intrinsics.checkNotNullExpressionValue(uid, "getUid(...)");
                                    Iterator<C12UP> it = C12U8.LJIIL.iterator();
                                    while (it.hasNext()) {
                                        it.next().LJIIJ(str, uid);
                                    }
                                    Lazy lazy3 = LogUtil.LIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("notifyOnUserJoined ");
                                    sb5.append(str);
                                    sb5.append(", ");
                                    sb5.append(uid);
                                    LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb5));
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onNetworkQuality(final NetworkQualityStats localQuality, final NetworkQualityStats[] remoteQualities) {
                        Intrinsics.checkNotNullParameter(localQuality, "localQuality");
                        Intrinsics.checkNotNullParameter(remoteQualities, "remoteQualities");
                        super.onNetworkQuality(localQuality, remoteQualities);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    C12U8 c12u82 = C12U8.LIZ;
                                    String str = C12U8.LJIIIIZZ;
                                    String str2 = C12U8.LJII;
                                    NetworkQualityStats networkQualityStats = localQuality;
                                    int i = networkQualityStats.txQuality;
                                    int i2 = networkQualityStats.rxQuality;
                                    Iterator<C12UP> it = C12U8.LJIIL.iterator();
                                    while (it.hasNext()) {
                                        it.next().LJ(i, i2, str, str2);
                                    }
                                    for (NetworkQualityStats networkQualityStats2 : remoteQualities) {
                                        C12U8 c12u83 = C12U8.LIZ;
                                        String str3 = C12U8.LJIIIIZZ;
                                        String str4 = networkQualityStats2.uid;
                                        int i3 = networkQualityStats2.txQuality;
                                        int i4 = networkQualityStats2.rxQuality;
                                        Iterator<C12UP> it2 = C12U8.LJIIL.iterator();
                                        while (it2.hasNext()) {
                                            it2.next().LJ(i3, i4, str3, str4);
                                        }
                                    }
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onUserLeave(final String userId2, final int i) {
                        Intrinsics.checkNotNullParameter(userId2, "userId");
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onUserLeave ");
                        sb4.append(userId2);
                        LogUtil.LIZLLL("HamletWorldRtcImpl", StringBuilderCache.release(sb4));
                        super.onUserLeave(userId2, i);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    String str = C12U8.LJIIIIZZ;
                                    String str2 = userId2;
                                    int i2 = i;
                                    Iterator<C12UP> it = C12U8.LJIIL.iterator();
                                    while (it.hasNext()) {
                                        it.next().LJIIIIZZ(i2, str, str2);
                                    }
                                    Lazy lazy3 = LogUtil.LIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("notifyOnUserLeave ");
                                    sb5.append(str);
                                    sb5.append(", ");
                                    sb5.append(str2);
                                    sb5.append(", ");
                                    sb5.append(i2);
                                    LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb5));
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onUserPublishStreamAudio(final String roomId, final String uid, final boolean z) {
                        Intrinsics.checkNotNullParameter(roomId, "roomId");
                        Intrinsics.checkNotNullParameter(uid, "uid");
                        super.onUserPublishStreamAudio(roomId, uid, z);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    C12U8 c12u82 = C12U8.LIZ;
                                    String str = roomId;
                                    String str2 = uid;
                                    boolean z2 = !z;
                                    Iterator<C12UP> it = C12U8.LJIIL.iterator();
                                    while (it.hasNext()) {
                                        it.next().LIZLLL(str, str2, z2);
                                    }
                                    Lazy lazy2 = LogUtil.LIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("notifyOnUserMuteAudio ");
                                    sb4.append(str);
                                    sb4.append(", ");
                                    sb4.append(str2);
                                    sb4.append(", ");
                                    sb4.append(z2);
                                    LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb4));
                                }
                            }
                        });
                    }

                    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
                    public final void onRoomStateChangedWithReason(final String roomId, final String userId2, final RoomState state, final RoomStateChangeReason reason) {
                        Intrinsics.checkNotNullParameter(roomId, "roomId");
                        Intrinsics.checkNotNullParameter(userId2, "userId");
                        Intrinsics.checkNotNullParameter(state, "state");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onRoomStateChanged room:");
                        sb4.append(roomId);
                        sb4.append(" userId:");
                        sb4.append(userId2);
                        sb4.append(" state:");
                        sb4.append(state);
                        sb4.append(" reason:");
                        sb4.append(reason);
                        LogUtil.LIZLLL("HamletWorldRtcImpl", StringBuilderCache.release(sb4));
                        super.onRoomStateChangedWithReason(roomId, userId2, state, reason);
                        C12U8 c12u8 = C12U8.LIZ;
                        C12U8.LJII(new Runnable() { // from class: X.12UN
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!C12U8.LIZJ) {
                                    C12U8 c12u82 = C12U8.LIZ;
                                    String str = roomId;
                                    String str2 = userId2;
                                    int iValue = state.value();
                                    int iValue2 = reason.value();
                                    if (iValue == RoomState.JOIN_SUCCESS.value()) {
                                        C12U8.LJIILIIL = true;
                                        C12U8.LJIILL = true;
                                    }
                                    Iterator<C12UP> it = C12U8.LJIIL.iterator();
                                    while (it.hasNext()) {
                                        it.next().LJIIIZ(iValue, iValue2, str, str2);
                                    }
                                    Lazy lazy3 = LogUtil.LIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("notifyOnChannelStateChanged ");
                                    sb5.append(str);
                                    sb5.append(", ");
                                    sb5.append(str2);
                                    sb5.append(", ");
                                    sb5.append(iValue);
                                    sb5.append(", ");
                                    sb5.append(iValue2);
                                    LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb5));
                                    if (state == RoomState.LEFT) {
                                        C12U8 c12u83 = C12U8.LIZ;
                                        String str3 = roomId;
                                        Iterator<C12UP> it2 = C12U8.LJIIL.iterator();
                                        while (it2.hasNext()) {
                                            it2.next().LIZJ(str3);
                                        }
                                        C12U8.LJIILIIL = false;
                                        Lazy lazy4 = LogUtil.LIZ;
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("notifyOnLeaveChannel ");
                                        sb6.append(str3);
                                        LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb6));
                                    }
                                }
                            }
                        });
                    }
                };
            }
            RTCRoom rTCRoom = LJI;
            if (rTCRoom != null) {
                rTCRoom.setRTCRoomEventHandler(LJ);
            }
            RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.COMMUNICATION, true, false, true, false);
            RTCRoom rTCRoom2 = LJI;
            if (rTCRoom2 != null && (numValueOf = Integer.valueOf(rTCRoom2.joinRoom(token, UserInfo.create(userId, null), true, rTCRoomConfig))) != null && numValueOf.intValue() == 0) {
                WorldTechMonitor.containerFlow(0L, "join_rtc_result", "success", null);
                LogUtil.LIZLLL("HamletWorldRtcImpl", "joinRoom success");
                return true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("joinRoom failed ");
            sb4.append(numValueOf);
            LogUtil.LIZIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("joinRoom failed ");
            sb5.append(numValueOf);
            WorldTechMonitor.monitorException("joinRtcChannel", StringBuilderCache.release(sb5));
            WorldTechMonitor.containerFlow(0L, "join_rtc_result", "failed", null);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.rt.HamletRtcWrapperImplForDouYin", "joinChannel", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("joinRoom error ");
            sb6.append(e);
            LogUtil.LIZIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("joinRoom error ");
            sb7.append(e);
            WorldTechMonitor.monitorException("joinRtcChannel", StringBuilderCache.release(sb7));
            WorldTechMonitor.containerFlow(0L, "join_rtc_result", "failed", null);
            return false;
        }
    }

    public static void LIZJ(int i, int i2, int i3, int i4, String str, String str2) {
        Iterator<C12UB> it = LJIIJJI.iterator();
        while (it.hasNext()) {
            it.next().LJFF(i, i2, i3, i4, str, str2);
        }
    }
}
