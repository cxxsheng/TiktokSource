package X;

import com.ss.bytertc.engine.RTCStream;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AVSyncState;
import com.ss.bytertc.engine.data.ForwardStreamEventInfo;
import com.ss.bytertc.engine.data.ForwardStreamStateInfo;
import com.ss.bytertc.engine.data.PublishState;
import com.ss.bytertc.engine.data.PublishStateChangeReason;
import com.ss.bytertc.engine.data.SubscribeState;
import com.ss.bytertc.engine.data.SubscribeStateChangeReason;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.ss.bytertc.engine.type.SubtitleErrorCode;
import com.ss.bytertc.engine.type.SubtitleMessage;
import com.ss.bytertc.engine.type.SubtitleState;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* renamed from: X.0P5Y, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0P5Y extends IRTCRoomEventHandler {
    public final WeakReference<IRTCRoomEventHandler> LIZ;

    public final IRTCRoomEventHandler LIZ() {
        WeakReference<IRTCRoomEventHandler> weakReference = this.LIZ;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onPublishPrivilegeTokenWillExpire() {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onPublishPrivilegeTokenWillExpire();
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSubscribePrivilegeTokenWillExpire() {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onSubscribePrivilegeTokenWillExpire();
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onTokenWillExpire() {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onTokenWillExpire();
        }
    }

    public C0P5Y(IRTCRoomEventHandler iRTCRoomEventHandler) {
        this.LIZ = new WeakReference<>(iRTCRoomEventHandler);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAVSyncStateChange(AVSyncState aVSyncState) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onAVSyncStateChange(aVSyncState);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onForwardStreamEvent(ForwardStreamEventInfo[] forwardStreamEventInfoArr) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onForwardStreamEvent(forwardStreamEventInfoArr);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onForwardStreamStateChanged(ForwardStreamStateInfo[] forwardStreamStateInfoArr) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onForwardStreamStateChanged(forwardStreamStateInfoArr);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onLeaveRoom(RTCRoomStats rTCRoomStats) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onLeaveRoom(rTCRoomStats);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onLocalStreamStats(LocalStreamStats localStreamStats) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onLocalStreamStats(localStreamStats);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRemoteStreamStats(RemoteStreamStats remoteStreamStats) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onRemoteStreamStats(remoteStreamStats);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomStats(RTCRoomStats rTCRoomStats) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onRoomStats(rTCRoomStats);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomWarning(int i) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onRoomWarning(i);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onStreamAdd(RTCStream rTCStream) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onStreamAdd(rTCStream);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSubtitleMessageReceived(SubtitleMessage[] subtitleMessageArr) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onSubtitleMessageReceived(subtitleMessageArr);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onUserJoined(UserInfo userInfo) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onUserJoined(userInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAudioStreamBanned(String str, boolean z) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onAudioStreamBanned(str, z);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onNetworkQuality(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onNetworkQuality(networkQualityStats, networkQualityStatsArr);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onRoomBinaryMessageReceived(str, byteBuffer);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomMessageReceived(String str, String str2) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onRoomMessageReceived(str, str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomMessageSendResult(long j, int i) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onRoomMessageSendResult(j, i);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onStreamPublishSuccess(String str, boolean z) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onStreamPublishSuccess(str, z);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onStreamRemove(RTCStream rTCStream, StreamRemoveReason streamRemoveReason) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onStreamRemove(rTCStream, streamRemoveReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onUserBinaryMessageReceived(str, byteBuffer);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onUserLeave(String str, int i) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onUserLeave(str, i);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserMessageReceived(String str, String str2) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onUserMessageReceived(str, str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserMessageSendResult(long j, int i) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onUserMessageSendResult(j, i);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onVideoStreamBanned(String str, boolean z) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onVideoStreamBanned(str, z);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSubtitleStateChanged(SubtitleState subtitleState, SubtitleErrorCode subtitleErrorCode, String str) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onSubtitleStateChanged(subtitleState, subtitleErrorCode, str);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onUserPublishStreamAudio(String str, String str2, boolean z) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onUserPublishStreamAudio(str, str2, z);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserPublishStreamVideo(String str, String str2, boolean z) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onUserPublishStreamVideo(str, str2, z);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAudioPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onAudioPublishStateChanged(str, str2, publishState, publishStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAudioSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onAudioSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onRoomStateChangedWithReason(str, str2, roomState, roomStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onVideoPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onVideoPublishStateChanged(str, str2, publishState, publishStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onVideoSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
        IRTCRoomEventHandler iRTCRoomEventHandlerLIZ = LIZ();
        if (iRTCRoomEventHandlerLIZ != null) {
            iRTCRoomEventHandlerLIZ.onVideoSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
        }
    }
}
