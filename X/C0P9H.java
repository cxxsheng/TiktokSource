package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.RTCStream;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AVSyncState;
import com.ss.bytertc.engine.data.AudioPropertiesInfo;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioState;
import com.ss.bytertc.engine.data.RemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0P9H, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P9H {
    public final Context LIZ;
    public final C0P9J LIZIZ;
    public final InterfaceC643310P5a LIZJ;
    public C0P9L LIZLLL;
    public boolean LJ;
    public List<C0P9K> LJFF;
    public List<C0P9K> LJI;
    public RTCEngine LJII;
    public RTCRoomImpl LJIIIIZZ;
    public final C0P9I LJIIIZ;
    public final C0P5Z LJIIJ;

    public final void LIZIZ() {
        ALogger.i("ProfitRTCEngine", "rtc leaveRoom");
        RTCRoomImpl rTCRoomImpl = this.LJIIIIZZ;
        if (rTCRoomImpl != null) {
            rTCRoomImpl.leaveRoom();
        }
        RTCRoomImpl rTCRoomImpl2 = this.LJIIIIZZ;
        if (rTCRoomImpl2 != null) {
            ALogger.i("ProfitRTCEngine", "destroyRtcRoom");
            rTCRoomImpl2.destroy();
        }
        this.LJIIIIZZ = null;
        RTCEngine.destroyRTCEngine();
    }

    public final long LIZJ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        RTCRoomImpl rTCRoomImpl = this.LJIIIIZZ;
        if (rTCRoomImpl != null) {
            return rTCRoomImpl.sendRoomMessage(content);
        }
        return -99L;
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            RTCEngine rTCEngine = this.LJII;
            if (rTCEngine != null) {
                rTCEngine.startAudioCapture();
            }
        } else {
            RTCEngine rTCEngine2 = this.LJII;
            if (rTCEngine2 != null) {
                rTCEngine2.stopAudioCapture();
            }
        }
        this.LJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLocalAudioCaptureStatus:");
        sb.append(z);
        ALogger.i("ProfitRTCEngine", StringBuilderCache.release(sb));
    }

    public final boolean LIZ(C0P9L config) {
        String str;
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            this.LIZLLL = config;
            JSONObject jSONObject = new JSONObject();
            C460901k4.LIZ(jSONObject, "rtc.device_id", ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getServerDeviceId());
            C460901k4.LIZ(jSONObject, "rtc.audio_mode_strategy", new JSONObject("{\"Default\":1,\"ChatRoom\":1,\"GameStreaming\":1,\"Chorus\":1}"));
            ALogger.i("ProfitRTCEngine", "createRTCVideo");
            EngineConfig engineConfig = new EngineConfig();
            engineConfig.context = this.LIZ;
            engineConfig.appID = config.LIZ;
            engineConfig.parameters = jSONObject;
            RTCEngine rTCEngineCreateRTCEngine = RTCEngine.createRTCEngine(engineConfig, this.LJIIIZ);
            this.LJII = rTCEngineCreateRTCEngine;
            if (rTCEngineCreateRTCEngine != null) {
                rTCEngineCreateRTCEngine.setAudioScenario(AudioScenarioType.CHATROOM);
            }
            RTCEngine rTCEngine = this.LJII;
            if (rTCEngine != null) {
                rTCEngine.setBusinessId(config.LJ);
            }
            RTCEngine rTCEngine2 = this.LJII;
            if (rTCEngine2 != null) {
                RTCRoomImpl rTCRoomImpl = this.LJIIIIZZ;
                String str2 = null;
                if (rTCRoomImpl != null) {
                    ALogger.i("ProfitRTCEngine", "destroyRtcRoom");
                    rTCRoomImpl.destroy();
                    this.LJIIIIZZ = null;
                }
                ALogger.i("ProfitRTCEngine", "createRTCRoom");
                RTCRoom rTCRoomCreateRTCRoom = rTCEngine2.createRTCRoom(config.LIZJ);
                Intrinsics.checkNotNull(rTCRoomCreateRTCRoom, "null cannot be cast to non-null type com.ss.bytertc.engine.RTCRoomImpl");
                RTCRoomImpl rTCRoomImpl2 = (RTCRoomImpl) rTCRoomCreateRTCRoom;
                this.LJIIIIZZ = rTCRoomImpl2;
                if (rTCRoomImpl2 != null) {
                    rTCRoomImpl2.setRTCRoomEventHandler(this.LJIIJ);
                }
                RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.LIVE, false, false, true, false);
                C0P9L c0p9l = this.LIZLLL;
                if (c0p9l != null) {
                    str = c0p9l.LIZLLL;
                } else {
                    str = null;
                }
                UserInfo userInfoCreate = UserInfo.create(str, "");
                RTCRoomImpl rTCRoomImpl3 = this.LJIIIIZZ;
                if (rTCRoomImpl3 != null) {
                    C0P9L c0p9l2 = this.LIZLLL;
                    if (c0p9l2 != null) {
                        str2 = c0p9l2.LIZIZ;
                    }
                    Integer numValueOf = Integer.valueOf(rTCRoomImpl3.joinRoom(str2, userInfoCreate, true, rTCRoomConfig));
                    if (numValueOf != null) {
                        numValueOf.intValue();
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.rt.eng.ProfitRTCEngine", "initAndJoin", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("ProfitRTCEngine", e.getMessage());
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0P9I] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0P5Z] */
    public C0P9H(Context context, C0P9J c0p9j, InterfaceC643310P5a interfaceC643310P5a) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = c0p9j;
        this.LIZJ = interfaceC643310P5a;
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        C0QE9.LIZJ.getValue(null, C0QE9.LIZ[1]);
        this.LJIIIZ = new IRTCEngineEventHandler() { // from class: X.0P9I
            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstLocalAudioFrame(StreamIndex streamIndex) {
                super.onFirstLocalAudioFrame(streamIndex);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onError(int i) {
                super.onError(i);
                InterfaceC643310P5a interfaceC643310P5a2 = this.a.LIZJ;
                if (interfaceC643310P5a2 != null) {
                    interfaceC643310P5a2.LIZJ(i);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
                String str;
                C0P9J c0p9j2 = this.a.LIZIZ;
                if (c0p9j2 != null) {
                    if (remoteStreamKey == null || (str = remoteStreamKey.userId) == null) {
                        str = "";
                    }
                    c0p9j2.onFirstRemoteAudioFrame(str);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onLocalAudioPropertiesReport(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
                String str;
                super.onLocalAudioPropertiesReport(localAudioPropertiesInfoArr);
                if (localAudioPropertiesInfoArr != null && localAudioPropertiesInfoArr.length != 0) {
                    LocalAudioPropertiesInfo localAudioPropertiesInfo = localAudioPropertiesInfoArr[0];
                    C0P9L c0p9l = this.a.LIZLLL;
                    if (c0p9l == null || (str = c0p9l.LIZLLL) == null) {
                        str = "";
                    }
                    AudioPropertiesInfo audioPropertiesInfo = localAudioPropertiesInfo.audioPropertiesInfo;
                    this.a.LJFF = CollectionsKt__CollectionsKt.mutableListOf(new C0P9K(str, audioPropertiesInfo.linearVolume, audioPropertiesInfo.vad));
                    C0P9H c0p9h = this.a;
                    List<C0P9K> list = c0p9h.LJFF;
                    List<C0P9K> list2 = c0p9h.LJI;
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list);
                    arrayList.addAll(list2);
                    C0P9J c0p9j2 = this.a.LIZIZ;
                    if (c0p9j2 != null) {
                        c0p9j2.LIZJ(arrayList);
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstRemoteVideoFrameRendered(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
                C0P9J c0p9j2 = this.a.LIZIZ;
                if (c0p9j2 != null) {
                    c0p9j2.LIZ();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onSEIMessageReceived(RemoteStreamKey remoteStreamKey, ByteBuffer byteBuffer) {
                C0P9J c0p9j2;
                C0P9H c0p9h = this.a;
                if (remoteStreamKey != null && byteBuffer != null && (c0p9j2 = c0p9h.LIZIZ) != null) {
                    c0p9j2.LIZIZ(remoteStreamKey, byteBuffer);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onLocalAudioStateChanged(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLocalAudioStateChanged, state:");
                sb.append(localAudioStreamState);
                sb.append(", error:");
                sb.append(localAudioStreamError);
                C0P9R.LIZ(this, StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onRemoteAudioPropertiesReport(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr, int i) {
                super.onRemoteAudioPropertiesReport(remoteAudioPropertiesInfoArr, i);
                if (remoteAudioPropertiesInfoArr == null) {
                    return;
                }
                C0P9H c0p9h = this.a;
                ArrayList arrayList = new ArrayList(remoteAudioPropertiesInfoArr.length);
                for (RemoteAudioPropertiesInfo remoteAudioPropertiesInfo : remoteAudioPropertiesInfoArr) {
                    String userId = remoteAudioPropertiesInfo.streamKey.userId;
                    Intrinsics.checkNotNullExpressionValue(userId, "userId");
                    AudioPropertiesInfo audioPropertiesInfo = remoteAudioPropertiesInfo.audioPropertiesInfo;
                    arrayList.add(new C0P9K(userId, audioPropertiesInfo.linearVolume, audioPropertiesInfo.vad));
                }
                c0p9h.LJI = arrayList;
                C0P9H c0p9h2 = this.a;
                List<C0P9K> list = c0p9h2.LJFF;
                List<C0P9K> list2 = c0p9h2.LJI;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(list);
                arrayList2.addAll(list2);
                C0P9J c0p9j2 = this.a.LIZIZ;
                if (c0p9j2 != null) {
                    c0p9j2.LIZJ(arrayList2);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onRemoteAudioStateChanged(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRemoteAudioStateChanged, key:");
                sb.append(remoteStreamKey);
                sb.append(", state:");
                sb.append(remoteAudioState);
                sb.append(", reason:");
                sb.append(remoteAudioStateChangeReason);
                C0P9R.LIZ(this, StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onAudioDeviceStateChanged(String str, AudioDeviceType audioDeviceType, int i, int i2) {
                C0P9J c0p9j2;
                super.onAudioDeviceStateChanged(str, audioDeviceType, i, i2);
                if (i2 != 0 || audioDeviceType != AudioDeviceType.AUDIO_DEVICE_TYPE_CAPTURE_DEVICE) {
                    return;
                }
                if (i != 1) {
                    if (i == 2 && (c0p9j2 = this.a.LIZIZ) != null) {
                        c0p9j2.LIZLLL();
                        return;
                    }
                    return;
                }
                C0P9J c0p9j3 = this.a.LIZIZ;
                if (c0p9j3 == null) {
                    return;
                }
                c0p9j3.LIZLLL();
            }
        };
        this.LJIIJ = new IRTCRoomEventHandler() { // from class: X.0P5Z
            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onTokenWillExpire() {
                super.onTokenWillExpire();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onAVSyncStateChange(AVSyncState aVSyncState) {
                super.onAVSyncStateChange(aVSyncState);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onLocalStreamStats(LocalStreamStats localStreamStats) {
                super.onLocalStreamStats(localStreamStats);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRemoteStreamStats(RemoteStreamStats remoteStreamStats) {
                super.onRemoteStreamStats(remoteStreamStats);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStats(RTCRoomStats rTCRoomStats) {
                super.onRoomStats(rTCRoomStats);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomWarning(int i) {
                super.onRoomWarning(i);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamAdd(RTCStream rTCStream) {
                super.onStreamAdd(rTCStream);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserJoined(UserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                InterfaceC643310P5a interfaceC643310P5a2 = this.LIZ.LIZJ;
                if (interfaceC643310P5a2 != null) {
                    interfaceC643310P5a2.LIZ(userInfo.uid);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onAudioStreamBanned(String str, boolean z) {
                super.onAudioStreamBanned(str, z);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
                super.onRoomBinaryMessageReceived(str, byteBuffer);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamPublishSuccess(String str, boolean z) {
                super.onStreamPublishSuccess(str, z);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamRemove(RTCStream rTCStream, StreamRemoveReason streamRemoveReason) {
                super.onStreamRemove(rTCStream, streamRemoveReason);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
                super.onUserBinaryMessageReceived(str, byteBuffer);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onVideoStreamBanned(String str, boolean z) {
                super.onVideoStreamBanned(str, z);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomMessageReceived(String str, String str2) {
                super.onRoomMessageReceived(str, str2);
                InterfaceC643310P5a interfaceC643310P5a2 = this.LIZ.LIZJ;
                if (interfaceC643310P5a2 != null) {
                    interfaceC643310P5a2.onRoomMessageReceived(str, str2);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserLeave(String str, int i) {
                super.onUserLeave(str, i);
                InterfaceC643310P5a interfaceC643310P5a2 = this.LIZ.LIZJ;
                if (interfaceC643310P5a2 != null) {
                    interfaceC643310P5a2.LIZIZ(str);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserMessageReceived(String str, String str2) {
                InterfaceC643310P5a interfaceC643310P5a2 = this.LIZ.LIZJ;
                if (interfaceC643310P5a2 != null) {
                    interfaceC643310P5a2.LJI();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserMessageSendResult(long j, int i) {
                ALogger.i("ProfitRTCEngine", "onUserMessageSendResult");
                InterfaceC643310P5a interfaceC643310P5a2 = this.LIZ.LIZJ;
                if (interfaceC643310P5a2 != null) {
                    interfaceC643310P5a2.LJII();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomMessageSendResult(long j, int i) {
                super.onRoomMessageSendResult(j, i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomMessageSendResult, msgid:");
                sb.append(j);
                sb.append(", error: ");
                sb.append(i);
                ALogger.i("ProfitRTCEngine", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
                InterfaceC643310P5a interfaceC643310P5a2;
                InterfaceC643310P5a interfaceC643310P5a3;
                String strName;
                if (roomState == RoomState.LEFT) {
                    this.LIZ.getClass();
                    InterfaceC643310P5a interfaceC643310P5a4 = this.LIZ.LIZJ;
                    if (interfaceC643310P5a4 != null) {
                        if (roomStateChangeReason == null || (strName = roomStateChangeReason.name()) == null) {
                            strName = "未知原因";
                        }
                        interfaceC643310P5a4.LJFF(strName);
                        return;
                    }
                    return;
                }
                if (roomState == RoomState.JOIN_SUCCESS) {
                    this.LIZ.getClass();
                    if (str == null || str2 == null || (interfaceC643310P5a3 = this.LIZ.LIZJ) == null) {
                        return;
                    }
                    interfaceC643310P5a3.LIZLLL(str, str2);
                    return;
                }
                if (roomState != RoomState.JOIN_FAILED) {
                    return;
                }
                this.LIZ.getClass();
                if (roomStateChangeReason == null || (interfaceC643310P5a2 = this.LIZ.LIZJ) == null) {
                    return;
                }
                interfaceC643310P5a2.LJ(roomStateChangeReason.value(), roomStateChangeReason.name());
            }
        };
    }
}
