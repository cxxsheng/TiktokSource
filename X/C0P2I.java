package X;

import com.ss.bytertc.engine.RTCStream;
import com.ss.bytertc.engine.SubscribeConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AVSyncEvent;
import com.ss.bytertc.engine.data.AVSyncState;
import com.ss.bytertc.engine.data.ForwardStreamEventInfo;
import com.ss.bytertc.engine.data.ForwardStreamStateInfo;
import com.ss.bytertc.engine.data.PublishState;
import com.ss.bytertc.engine.data.PublishStateChangeReason;
import com.ss.bytertc.engine.data.SubscribeState;
import com.ss.bytertc.engine.data.SubscribeStateChangeReason;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RoomEvent;
import com.ss.bytertc.engine.type.RoomEventInfo;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.SetRoomExtraInfoResult;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.ss.bytertc.engine.type.SubtitleErrorCode;
import com.ss.bytertc.engine.type.SubtitleMessage;
import com.ss.bytertc.engine.type.SubtitleState;
import com.ss.bytertc.engine.type.UserVisibilityChangeError;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2I, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2I extends IRTCRoomEventHandler {
    public Function2<? super String, ? super HashMap<String, Object>, Unit> LIZ;

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onPublishPrivilegeTokenWillExpire() {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onPublishPrivilegeTokenWillExpire", new HashMap());
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSubscribePrivilegeTokenWillExpire() {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onSubscribePrivilegeTokenWillExpire", new HashMap());
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onTokenWillExpire() {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onTokenWillExpire", new HashMap());
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAVSyncStateChange(AVSyncState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onAVSyncStateChange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("state", state)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onForwardStreamEvent(ForwardStreamEventInfo[] eventInfos) {
        Intrinsics.checkNotNullParameter(eventInfos, "eventInfos");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onForwardStreamEvent", MapsKt__MapsKt.hashMapOf(TuplesKt.to("eventInfos", eventInfos)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onForwardStreamStateChanged(ForwardStreamStateInfo[] stateInfos) {
        Intrinsics.checkNotNullParameter(stateInfos, "stateInfos");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onForwardStreamStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stateInfos", stateInfos)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onLeaveRoom(RTCRoomStats rTCRoomStats) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onLeaveRoom", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stats", rTCRoomStats)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onLocalStreamStats(LocalStreamStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onLocalStreamStats", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stats", stats)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRemoteStreamStats(RemoteStreamStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRemoteStreamStats", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stats", stats)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomStats(RTCRoomStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRoomStats", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stats", stats)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomWarning(int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRoomWarning", MapsKt__MapsKt.hashMapOf(TuplesKt.to("warn", Integer.valueOf(i))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onStreamAdd(RTCStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onStreamAdd", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stream", stream)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSubtitleMessageReceived(SubtitleMessage[] subtitles) {
        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onSubtitleMessageReceived", MapsKt__MapsKt.hashMapOf(TuplesKt.to("subtitles", subtitles)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserJoined(UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserJoined", MapsKt__MapsKt.hashMapOf(TuplesKt.to("userInfo", userInfo)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAudioStreamBanned(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onAudioStreamBanned", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("banned", Boolean.valueOf(z))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onNetworkQuality(NetworkQualityStats localQuality, NetworkQualityStats[] remoteQualities) {
        Intrinsics.checkNotNullParameter(localQuality, "localQuality");
        Intrinsics.checkNotNullParameter(remoteQualities, "remoteQualities");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onNetworkQuality", MapsKt__MapsKt.hashMapOf(TuplesKt.to("localQuality", localQuality), TuplesKt.to("remoteQualities", remoteQualities)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomBinaryMessageReceived(String uid, ByteBuffer message) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(message, "message");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRoomBinaryMessageReceived", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("message", message)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomMessageReceived(String uid, String message) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(message, "message");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRoomMessageReceived", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("message", message)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomMessageSendResult(long j, int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRoomMessageSendResult", MapsKt__MapsKt.hashMapOf(TuplesKt.to("msgid", Long.valueOf(j)), TuplesKt.to("error", Integer.valueOf(i))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSetRoomExtraInfoResult(long j, SetRoomExtraInfoResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onSetRoomExtraInfoResult", MapsKt__MapsKt.hashMapOf(TuplesKt.to("taskId", Long.valueOf(j)), TuplesKt.to("result", result)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onStreamPublishSuccess(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onStreamPublishSuccess", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("isScreen", Boolean.valueOf(z))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onStreamRemove(RTCStream stream, StreamRemoveReason reason) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onStreamRemove", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stream", stream), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserBinaryMessageReceived(String uid, ByteBuffer message) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(message, "message");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserBinaryMessageReceived", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("message", message)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserLeave(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserLeave", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserMessageReceived(String uid, String message) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(message, "message");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserMessageReceived", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("message", message)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserMessageSendResult(long j, int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserMessageSendResult", MapsKt__MapsKt.hashMapOf(TuplesKt.to("msgid", Long.valueOf(j)), TuplesKt.to("error", Integer.valueOf(i))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserPublishScreen(String uid, MediaStreamType type) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(type, "type");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserPublishScreen", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("type", type)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserPublishStream(String uid, MediaStreamType type) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(type, "type");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserPublishStream", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("type", type)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserVisibilityChanged(boolean z, UserVisibilityChangeError errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserVisibilityChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("currentUserVisibility", Boolean.valueOf(z)), TuplesKt.to("errorCode", errorCode)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onVideoStreamBanned(String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onVideoStreamBanned", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("banned", Boolean.valueOf(z))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onAVSyncEvent(String str, String str2, AVSyncEvent aVSyncEvent) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onAVSyncEvent", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", str), TuplesKt.to("uid", str2), TuplesKt.to("eventCode", aVSyncEvent)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onStreamSubscribed(int i, String userId, SubscribeConfig info) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(info, "info");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onStreamSubscribed", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stateCode", Integer.valueOf(i)), TuplesKt.to("userId", userId), TuplesKt.to("info", info)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSubtitleStateChanged(SubtitleState state, SubtitleErrorCode errorCode, String errorMessage) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onSubtitleStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("state", state), TuplesKt.to("errorCode", errorCode), TuplesKt.to("errorMessage", errorMessage)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserPublishScreenAudio(String roomId, String uid, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserPublishScreenAudio", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("isPublish", Boolean.valueOf(z))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserPublishScreenVideo(String roomId, String uid, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserPublishScreenVideo", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("isPublish", Boolean.valueOf(z))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserPublishStreamAudio(String roomId, String uid, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserPublishStreamAudio", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("isPublish", Boolean.valueOf(z))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserPublishStreamVideo(String roomId, String uid, boolean z) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserPublishStreamVideo", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("isPublish", Boolean.valueOf(z))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserUnpublishScreen(String uid, MediaStreamType type, StreamRemoveReason reason) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserUnpublishScreen", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("type", type), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserUnpublishStream(String uid, MediaStreamType type, StreamRemoveReason reason) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserUnpublishStream", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("type", type), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomStateChanged(String str, String str2, int i, String str3) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRoomStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", str), TuplesKt.to("uid", str2), TuplesKt.to("state", Integer.valueOf(i)), TuplesKt.to("extraInfo", str3)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRoomStateChangedWithReason", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", str), TuplesKt.to("uid", str2), TuplesKt.to("state", roomState), TuplesKt.to(MiPushCommandMessage.KEY_REASON, roomStateChangeReason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAudioPublishStateChanged(String roomId, String uid, PublishState state, PublishStateChangeReason reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onAudioPublishStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("state", state), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAudioSubscribeStateChanged(String roomId, String uid, SubscribeState state, SubscribeStateChangeReason reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onAudioSubscribeStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("state", state), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onRoomEvent(String roomId, String uid, RoomEvent state, RoomEventInfo info) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(info, "info");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRoomEvent", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("state", state), TuplesKt.to("info", info)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomExtraInfoUpdate(String key, String value, String lastUpdateUserId, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(lastUpdateUserId, "lastUpdateUserId");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onRoomExtraInfoUpdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("key", key), TuplesKt.to("value", value), TuplesKt.to("lastUpdateUserId", lastUpdateUserId), TuplesKt.to("lastUpdateTimeMs", Long.valueOf(j))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onScreenAudioPublishStateChanged(String roomId, String uid, PublishState state, PublishStateChangeReason reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onScreenAudioPublishStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("state", state), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onScreenAudioSubscribeStateChanged(String roomId, String uid, SubscribeState state, SubscribeStateChangeReason reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onScreenAudioSubscribeStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("state", state), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onScreenVideoPublishStateChanged(String roomId, String uid, PublishState state, PublishStateChangeReason reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onScreenVideoPublishStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("state", state), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onScreenVideoSubscribeStateChanged(String roomId, String uid, SubscribeState state, SubscribeStateChangeReason reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onScreenVideoSubscribeStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("state", state), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onVideoPublishStateChanged(String roomId, String uid, PublishState state, PublishStateChangeReason reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onVideoPublishStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("state", state), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onVideoSubscribeStateChanged(String roomId, String uid, SubscribeState state, SubscribeStateChangeReason reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onVideoSubscribeStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid), TuplesKt.to("state", state), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
        }
    }
}
