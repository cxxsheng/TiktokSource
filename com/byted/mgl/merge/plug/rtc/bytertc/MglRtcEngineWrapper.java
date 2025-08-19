package com.byted.mgl.merge.plug.rtc.bytertc;

import com.byted.mgl.merge.service.api.rtc.IMglRtcEngine;
import com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AVSyncState;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class MglRtcEngineWrapper implements IMglRtcEngine {
    public static final Companion Companion = new Companion();
    public final IMglRtcEventHandler mglRtcHandler;
    public RTCEngine rtcEngine;
    public RTCRoom rtcRoom;
    public final MglRtcEngineWrapper$rtcRoomEventHandler$1 rtcRoomEventHandler = new IRTCRoomEventHandler() { // from class: com.byted.mgl.merge.plug.rtc.bytertc.MglRtcEngineWrapper$rtcRoomEventHandler$1
        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onAVSyncStateChange(AVSyncState aVSyncState) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onAudioStreamBanned(String str, boolean z) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onLocalStreamStats(LocalStreamStats localStreamStats) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onRemoteStreamStats(RemoteStreamStats remoteStreamStats) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onRoomBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onRoomMessageReceived(String str, String str2) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onRoomMessageSendResult(long j, int i) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onRoomStats(RTCRoomStats rTCRoomStats) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onTokenWillExpire() {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onUserMessageReceived(String str, String str2) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onUserMessageSendResult(long j, int i) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onVideoStreamBanned(String str, boolean z) {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onUserJoined(UserInfo userInfo) {
            String str;
            IMglRtcEventHandler mglRtcHandler = this.this$0.getMglRtcHandler();
            if (mglRtcHandler != null) {
                if (userInfo != null) {
                    str = userInfo.uid;
                } else {
                    str = null;
                }
                mglRtcHandler.onUserJoined(str);
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onStreamPublishSuccess(String str, boolean z) {
            IMglRtcEventHandler mglRtcHandler = this.this$0.getMglRtcHandler();
            if (mglRtcHandler != null) {
                mglRtcHandler.onStreamPublishSucceed();
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onUserLeave(String str, int i) {
            IMglRtcEventHandler mglRtcHandler = this.this$0.getMglRtcHandler();
            if (mglRtcHandler != null) {
                mglRtcHandler.onUserOffline(str, i);
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onNetworkQuality(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
            IMglRtcEventHandler mglRtcHandler;
            if (networkQualityStats != null && (mglRtcHandler = this.this$0.getMglRtcHandler()) != null) {
                mglRtcHandler.onNetworkQuality("", networkQualityStats.txQuality, networkQualityStats.rxQuality);
            }
            if (networkQualityStatsArr != null) {
                MglRtcEngineWrapper mglRtcEngineWrapper = this.this$0;
                for (NetworkQualityStats networkQualityStats2 : networkQualityStatsArr) {
                    IMglRtcEventHandler mglRtcHandler2 = mglRtcEngineWrapper.getMglRtcHandler();
                    if (mglRtcHandler2 != null) {
                        mglRtcHandler2.onNetworkQuality("", networkQualityStats2.txQuality, networkQualityStats2.rxQuality);
                    }
                }
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onUserPublishStreamAudio(String str, String str2, boolean z) {
            IMglRtcEventHandler mglRtcHandler = this.this$0.getMglRtcHandler();
            if (mglRtcHandler != null) {
                mglRtcHandler.onUserMuteAudio(str2, !z);
            }
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
            IMglRtcEventHandler mglRtcHandler;
            if (roomState != null) {
                if (roomState.value() == 2) {
                    IMglRtcEventHandler mglRtcHandler2 = this.this$0.getMglRtcHandler();
                    if (mglRtcHandler2 != null) {
                        mglRtcHandler2.onLeaveChannel();
                        return;
                    }
                    return;
                }
                if (roomState.value() == 0) {
                    if (roomStateChangeReason == null) {
                        return;
                    }
                    if (roomStateChangeReason.value() == 0) {
                        IMglRtcEventHandler mglRtcHandler3 = this.this$0.getMglRtcHandler();
                        if (mglRtcHandler3 == null) {
                            return;
                        }
                        mglRtcHandler3.onJoinChannelSuccess(str2);
                        return;
                    }
                    if (roomStateChangeReason.value() != 1 || (mglRtcHandler = this.this$0.getMglRtcHandler()) == null) {
                        return;
                    }
                    mglRtcHandler.onRejoinChannelSuccess(str2);
                    return;
                }
                if (roomState.value() != 1 || roomStateChangeReason == null) {
                    return;
                }
                int iValue = roomStateChangeReason.value();
                IMglRtcEventHandler mglRtcHandler4 = this.this$0.getMglRtcHandler();
                if (mglRtcHandler4 == null) {
                    return;
                }
                mglRtcHandler4.onError(iValue);
            }
        }
    };

    public static final class Companion {
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int extraEvent(JSONObject jSONObject) {
        return 1;
    }

    public final IMglRtcEventHandler getMglRtcHandler() {
        return this.mglRtcHandler;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int leaveChannel() {
        RTCRoom rTCRoom = this.rtcRoom;
        if (rTCRoom != null) {
            rTCRoom.leaveRoom();
            return 0;
        }
        return 1;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int destroy() {
        RTCEngine rTCEngine = this.rtcEngine;
        if (rTCEngine != null) {
            rTCEngine.stopAudioCapture();
        }
        int iLeaveChannel = leaveChannel();
        RTCRoom rTCRoom = this.rtcRoom;
        if (rTCRoom != null) {
            rTCRoom.destroy();
        }
        RTCEngine.destroyRTCEngine();
        this.rtcEngine = null;
        return iLeaveChannel;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int adjustPlaybackSignalVolume(int i) {
        RTCEngine rTCEngine = this.rtcEngine;
        if (rTCEngine != null) {
            rTCEngine.setPlaybackVolume(i);
            return 0;
        }
        return 1;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int adjustRecordingSignalVolume(int i) {
        RTCEngine rTCEngine = this.rtcEngine;
        if (rTCEngine != null) {
            rTCEngine.setCaptureVolume(StreamIndex.STREAM_INDEX_MAIN, i);
            return 0;
        }
        return 1;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int enableAudioVolumeIndication(int i) {
        RTCEngine rTCEngine = this.rtcEngine;
        if (rTCEngine != null) {
            rTCEngine.enableAudioPropertiesReport(new AudioPropertiesConfig(i));
            return 0;
        }
        return 1;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int muteAllRemoteAudioStream(boolean z) {
        RTCRoom rTCRoom = this.rtcRoom;
        if (rTCRoom == null) {
            return 1;
        }
        if (z) {
            rTCRoom.subscribeAllStreamsAudio(false);
            return 0;
        }
        rTCRoom.subscribeAllStreamsAudio(true);
        return 0;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int muteLocalAudioStream(boolean z) {
        RTCRoom rTCRoom = this.rtcRoom;
        if (rTCRoom == null) {
            return 1;
        }
        if (z) {
            rTCRoom.publishStreamAudio(false);
            return 0;
        }
        rTCRoom.publishStreamAudio(true);
        return 0;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int setEnableAudio(boolean z) {
        if (this.rtcEngine == null) {
            return 1;
        }
        setEnableLocalAudio(z);
        muteLocalAudioStream(!z);
        muteAllRemoteAudioStream(!z);
        return 0;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int setEnableLocalAudio(boolean z) {
        RTCEngine rTCEngine = this.rtcEngine;
        if (rTCEngine != null) {
            if (z) {
                rTCEngine.startAudioCapture();
                return 0;
            }
            rTCEngine.stopAudioCapture();
            return 0;
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.byted.mgl.merge.plug.rtc.bytertc.MglRtcEngineWrapper$rtcRoomEventHandler$1] */
    public MglRtcEngineWrapper(RTCEngine rTCEngine, IMglRtcEventHandler iMglRtcEventHandler) {
        this.rtcEngine = rTCEngine;
        this.mglRtcHandler = iMglRtcEventHandler;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int adjustRemotePlaybackSignalVolume(String str, int i) {
        RTCEngine rTCEngine;
        RTCRoom rTCRoom = this.rtcRoom;
        if (rTCRoom == null || (rTCEngine = this.rtcEngine) == null) {
            return 1;
        }
        Intrinsics.checkNotNull(rTCRoom);
        rTCEngine.setRemoteAudioPlaybackVolume(new RemoteStreamKey(rTCRoom.getRoomId(), str, StreamIndex.STREAM_INDEX_MAIN), i);
        return 0;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int muteRemoteAudioStream(String str, boolean z) {
        RTCRoom rTCRoom;
        if (str == null || StringsKt__StringsKt.isBlank(str) || (rTCRoom = this.rtcRoom) == null) {
            return 1;
        }
        if (z) {
            rTCRoom.subscribeStreamAudio(str, false);
            return 0;
        }
        rTCRoom.subscribeStreamAudio(str, true);
        return 0;
    }

    @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEngine
    public int joinChannel(String str, String str2, String str3) {
        RTCEngine rTCEngine = this.rtcEngine;
        if (rTCEngine == null) {
            return 1;
        }
        UserInfo userInfo = new UserInfo(str3, "");
        RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.GAME, true, true, true, false);
        RTCRoom rTCRoomCreateRTCRoom = rTCEngine.createRTCRoom(str2);
        this.rtcRoom = rTCRoomCreateRTCRoom;
        if (rTCRoomCreateRTCRoom != null) {
            rTCRoomCreateRTCRoom.setRTCRoomEventHandler(this.rtcRoomEventHandler);
        }
        RTCRoom rTCRoom = this.rtcRoom;
        if (rTCRoom == null) {
            return 1;
        }
        return rTCRoom.joinRoom(str, userInfo, true, rTCRoomConfig);
    }
}
