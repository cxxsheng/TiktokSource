package X;

import com.ss.bytertc.engine.SysStats;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.DeadLockMsg;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.RecordingInfo;
import com.ss.bytertc.engine.data.RecordingProgress;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioState;
import com.ss.bytertc.engine.data.RemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoDenoiseMode;
import com.ss.bytertc.engine.data.VideoDenoiseModeChangedReason;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.data.VideoSuperResolutionModeChangedReason;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.live.MixedStreamTaskErrorCode;
import com.ss.bytertc.engine.live.MixedStreamTaskEvent;
import com.ss.bytertc.engine.live.MixedStreamTaskInfo;
import com.ss.bytertc.engine.type.AudioAEDType;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.AudioRecordingErrorCode;
import com.ss.bytertc.engine.type.AudioRecordingState;
import com.ss.bytertc.engine.type.AudioVADType;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkDetectionStopReason;
import com.ss.bytertc.engine.type.PerformanceAlarmMode;
import com.ss.bytertc.engine.type.PerformanceAlarmReason;
import com.ss.bytertc.engine.type.PublicStreamErrorCode;
import com.ss.bytertc.engine.type.RecordingErrorCode;
import com.ss.bytertc.engine.type.RecordingState;
import com.ss.bytertc.engine.type.RemoteStreamSwitch;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RtcUser;
import com.ss.bytertc.engine.type.SEIStreamUpdateEvent;
import com.ss.bytertc.engine.type.SourceWantedData;
import com.ss.bytertc.engine.type.VideoDeviceType;
import com.ss.bytertc.engine.utils.LogUtil;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0P5U, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P5U extends IRTCEngineEventHandler {
    public Function2<? super String, ? super HashMap<String, Object>, Unit> a;

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkTimeSynchronized() {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onNetworkTimeSynchronized", new HashMap());
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioAEDStateUpdate(AudioAEDType audioAEDType) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[1];
        Object obj = audioAEDType;
        if (audioAEDType == null) {
            obj = new Object();
        }
        pairArr[0] = TuplesKt.to("state", obj);
        function2.invoke("onAudioAEDStateUpdate", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioRouteChanged(AudioRoute route) {
        Intrinsics.checkNotNullParameter(route, "route");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onAudioRouteChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("route", route)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioVADStateUpdate(AudioVADType audioVADType) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[1];
        Object obj = audioVADType;
        if (audioVADType == null) {
            obj = new Object();
        }
        pairArr[0] = TuplesKt.to("state", obj);
        function2.invoke("onAudioVADStateUpdate", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onDeadLockError(DeadLockMsg deadLockMsg) {
        Intrinsics.checkNotNullParameter(deadLockMsg, "deadLockMsg");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onDeadLockError", MapsKt__MapsKt.hashMapOf(TuplesKt.to("deadLockMsg", deadLockMsg)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onError(int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onError", MapsKt__MapsKt.hashMapOf(TuplesKt.to("err", Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalAudioFrame(StreamIndex streamIndex) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onFirstLocalAudioFrame", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamIndex", streamIndex)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
        Intrinsics.checkNotNullParameter(remoteStreamKey, "remoteStreamKey");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onFirstRemoteAudioFrame", MapsKt__MapsKt.hashMapOf(TuplesKt.to("remoteStreamKey", remoteStreamKey)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalAudioPropertiesReport(LocalAudioPropertiesInfo[] audioPropertiesInfos) {
        Intrinsics.checkNotNullParameter(audioPropertiesInfos, "audioPropertiesInfos");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onLocalAudioPropertiesReport", MapsKt__MapsKt.hashMapOf(TuplesKt.to("audioPropertiesInfos", audioPropertiesInfos)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLogout(int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onLogout", MapsKt__MapsKt.hashMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkDetectionStopped(NetworkDetectionStopReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onNetworkDetectionStopped", MapsKt__MapsKt.hashMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkTypeChanged(int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onNetworkTypeChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("type", Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioPropertiesReportEx(RemoteAudioPropertiesInfo[] audioPropertiesInfos) {
        Intrinsics.checkNotNullParameter(audioPropertiesInfos, "audioPropertiesInfos");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onRemoteAudioPropertiesReportEx", MapsKt__MapsKt.hashMapOf(TuplesKt.to("audioPropertiesInfos", audioPropertiesInfos)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onServerParamsSetResult(int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onServerParamsSetResult", MapsKt__MapsKt.hashMapOf(TuplesKt.to("error", Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onSimulcastSubscribeFallback(RemoteStreamSwitch event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onSimulcastSubscribeFallback", MapsKt__MapsKt.hashMapOf(TuplesKt.to("event", event)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onSysStats(SysStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onSysStats", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stats", stats)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onWarning(int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onWarning", MapsKt__MapsKt.hashMapOf(TuplesKt.to("warn", Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioRecordingStateUpdate(AudioRecordingState state, AudioRecordingErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onAudioRecordingStateUpdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("state", state), TuplesKt.to("errorCode", errorCode)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onConnectionStateChanged(int i, int i2) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onConnectionStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("state", Integer.valueOf(i)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, Integer.valueOf(i2))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onExtensionAccessError(String extensionName, String msg) {
        Intrinsics.checkNotNullParameter(extensionName, "extensionName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onExtensionAccessError", MapsKt__MapsKt.hashMapOf(TuplesKt.to("extensionName", extensionName), TuplesKt.to("msg", msg)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalVideoFrameCaptured(StreamIndex streamIndex, VideoFrameInfo frameInfo) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(frameInfo, "frameInfo");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onFirstLocalVideoFrameCaptured", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamIndex", streamIndex), TuplesKt.to("frameInfo", frameInfo)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalVideoFrameRendered(StreamIndex streamIndex, VideoFrameInfo frameInfo) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(frameInfo, "frameInfo");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onFirstLocalVideoFrameRendered", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamIndex", streamIndex), TuplesKt.to("frameInfo", frameInfo)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameDecoded(RemoteStreamKey remoteStreamKey, VideoFrameInfo frameInfo) {
        Intrinsics.checkNotNullParameter(remoteStreamKey, "remoteStreamKey");
        Intrinsics.checkNotNullParameter(frameInfo, "frameInfo");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onFirstRemoteVideoFrameDecoded", MapsKt__MapsKt.hashMapOf(TuplesKt.to("remoteStreamKey", remoteStreamKey), TuplesKt.to("frameInfo", frameInfo)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameRendered(RemoteStreamKey remoteStreamKey, VideoFrameInfo frameInfo) {
        Intrinsics.checkNotNullParameter(remoteStreamKey, "remoteStreamKey");
        Intrinsics.checkNotNullParameter(frameInfo, "frameInfo");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onFirstRemoteVideoFrameRendered", MapsKt__MapsKt.hashMapOf(TuplesKt.to("remoteStreamKey", remoteStreamKey), TuplesKt.to("frameInfo", frameInfo)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onGetPeerOnlineStatus(String peerUserId, int i) {
        Intrinsics.checkNotNullParameter(peerUserId, "peerUserId");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onGetPeerOnlineStatus", MapsKt__MapsKt.hashMapOf(TuplesKt.to("peerUserId", peerUserId), TuplesKt.to("status", Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalAudioStateChanged(LocalAudioStreamState state, LocalAudioStreamError error) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(error, "error");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onLocalAudioStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("state", state), TuplesKt.to("error", error)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalVideoSizeChanged(StreamIndex streamIndex, VideoFrameInfo frameInfo) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(frameInfo, "frameInfo");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onLocalVideoSizeChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamIndex", streamIndex), TuplesKt.to("frameInfo", frameInfo)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLogReport(String logType, JSONObject logContent) {
        Intrinsics.checkNotNullParameter(logType, "logType");
        Intrinsics.checkNotNullParameter(logContent, "logContent");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onLogReport", MapsKt__MapsKt.hashMapOf(TuplesKt.to("logType", logType), TuplesKt.to("logContent", logContent)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioPropertiesReport(RemoteAudioPropertiesInfo[] audioPropertiesInfos, int i) {
        Intrinsics.checkNotNullParameter(audioPropertiesInfos, "audioPropertiesInfos");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onRemoteAudioPropertiesReport", MapsKt__MapsKt.hashMapOf(TuplesKt.to("audioPropertiesInfos", audioPropertiesInfos), TuplesKt.to("totalRemoteVolume", Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteVideoSizeChanged(RemoteStreamKey remoteStreamKey, VideoFrameInfo frameInfo) {
        Intrinsics.checkNotNullParameter(remoteStreamKey, "remoteStreamKey");
        Intrinsics.checkNotNullParameter(frameInfo, "frameInfo");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onRemoteVideoSizeChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("remoteStreamKey", remoteStreamKey), TuplesKt.to("frameInfo", frameInfo)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onSEIMessageReceived(RemoteStreamKey remoteStreamKey, ByteBuffer message) {
        Intrinsics.checkNotNullParameter(remoteStreamKey, "remoteStreamKey");
        Intrinsics.checkNotNullParameter(message, "message");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onSEIMessageReceived", MapsKt__MapsKt.hashMapOf(TuplesKt.to("remoteStreamKey", remoteStreamKey), TuplesKt.to("message", message)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onSEIStreamUpdate(RemoteStreamKey remoteStreamKey, SEIStreamUpdateEvent event) {
        Intrinsics.checkNotNullParameter(remoteStreamKey, "remoteStreamKey");
        Intrinsics.checkNotNullParameter(event, "event");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onSEIStreamUpdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("remoteStreamKey", remoteStreamKey), TuplesKt.to("event", event)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserBinaryMessageReceivedOutsideRoom(String uid, ByteBuffer message) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(message, "message");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onUserBinaryMessageReceivedOutsideRoom", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("message", message)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserMessageReceivedOutsideRoom(String uid, String message) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(message, "message");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onUserMessageReceivedOutsideRoom", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("message", message)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserMessageSendResultOutsideRoom(long j, int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onUserMessageSendResultOutsideRoom", MapsKt__MapsKt.hashMapOf(TuplesKt.to("msgid", Long.valueOf(j)), TuplesKt.to("error", Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartAudioCapture(String roomId, String uid) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onUserStartAudioCapture", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartVideoCapture(String roomId, String uid) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onUserStartVideoCapture", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopAudioCapture(String roomId, String uid) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onUserStopAudioCapture", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopVideoCapture(String roomId, String uid) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onUserStopVideoCapture", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("uid", uid)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoDenoiseModeChanged(VideoDenoiseMode mode, VideoDenoiseModeChangedReason reason) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onVideoDenoiseModeChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("mode", mode), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioDeviceWarning(String deviceID, AudioDeviceType deviceType, int i) {
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onAudioDeviceWarning", MapsKt__MapsKt.hashMapOf(TuplesKt.to("deviceID", deviceID), TuplesKt.to("deviceType", deviceType), TuplesKt.to("deviceWarning", Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioFramePlayStateChanged(String roomId, RtcUser user, FirstFramePlayState state) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onAudioFramePlayStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("user", user), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioFrameSendStateChanged(String roomId, RtcUser user, FirstFrameSendState state) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onAudioFrameSendStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("user", user), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalVideoStateChanged(StreamIndex streamIndex, LocalVideoStreamState state, LocalVideoStreamError error) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(error, "error");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onLocalVideoStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamIndex", streamIndex), TuplesKt.to("state", state), TuplesKt.to("error", error)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLoggerMessage(LogUtil.LogLevel level, String msg, Throwable throwable) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onLoggerMessage", MapsKt__MapsKt.hashMapOf(TuplesKt.to("level", level), TuplesKt.to("msg", msg), TuplesKt.to("throwable", throwable)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLoginResult(String uid, int i, int i2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onLoginResult", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", uid), TuplesKt.to("errorCode", Integer.valueOf(i)), TuplesKt.to("elapsed", Integer.valueOf(i2))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRecordingProgressUpdate(StreamIndex type, RecordingProgress progress, RecordingInfo info) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(info, "info");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onRecordingProgressUpdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("type", type), TuplesKt.to("progress", progress), TuplesKt.to("info", info)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioStateChanged(RemoteStreamKey key, RemoteAudioState state, RemoteAudioStateChangeReason reason) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onRemoteAudioStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("key", key), TuplesKt.to("state", state), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteVideoStateChanged(RemoteStreamKey streamKey, RemoteVideoState videoState, RemoteVideoStateChangeReason videoStateReason) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(videoState, "videoState");
        Intrinsics.checkNotNullParameter(videoStateReason, "videoStateReason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onRemoteVideoStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", streamKey), TuplesKt.to("videoState", videoState), TuplesKt.to("videoStateReason", videoStateReason)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteVideoSuperResolutionModeChanged(RemoteStreamKey streamKey, VideoSuperResolutionMode mode, VideoSuperResolutionModeChangedReason reason) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onRemoteVideoSuperResolutionModeChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", streamKey), TuplesKt.to("mode", mode), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onScreenVideoFramePlayStateChanged(String roomId, RtcUser user, FirstFramePlayState state) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onScreenVideoFramePlayStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("user", user), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onScreenVideoFrameSendStateChanged(String roomId, RtcUser user, FirstFrameSendState state) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onScreenVideoFrameSendStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("user", user), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onServerMessageSendResult(long j, int i, ByteBuffer message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onServerMessageSendResult", MapsKt__MapsKt.hashMapOf(TuplesKt.to("msgid", Long.valueOf(j)), TuplesKt.to("error", Integer.valueOf(i)), TuplesKt.to("message", message)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoDeviceWarning(String deviceID, VideoDeviceType deviceType, int i) {
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onVideoDeviceWarning", MapsKt__MapsKt.hashMapOf(TuplesKt.to("deviceID", deviceID), TuplesKt.to("deviceType", deviceType), TuplesKt.to("deviceWarning", Integer.valueOf(i))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoFramePlayStateChanged(String roomId, RtcUser user, FirstFramePlayState state) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onVideoFramePlayStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("user", user), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoFrameSendStateChanged(String roomId, RtcUser user, FirstFrameSendState state) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onVideoFrameSendStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("roomId", roomId), TuplesKt.to("user", user), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public void onMixedStreamEvent(MixedStreamTaskInfo mixedStreamTaskInfo, MixedStreamTaskEvent mixedStreamTaskEvent, MixedStreamTaskErrorCode mixedStreamTaskErrorCode) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[3];
        Object obj = mixedStreamTaskInfo;
        if (mixedStreamTaskInfo == null) {
            obj = new Object();
        }
        pairArr[0] = TuplesKt.to("info", obj);
        Object obj2 = mixedStreamTaskEvent;
        if (mixedStreamTaskEvent == null) {
            obj2 = new Object();
        }
        pairArr[1] = TuplesKt.to("event", obj2);
        Object obj3 = mixedStreamTaskErrorCode;
        if (mixedStreamTaskErrorCode == null) {
            obj3 = new Object();
        }
        pairArr[2] = TuplesKt.to("error", obj3);
        function2.invoke("onMixedStreamEvent", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onPushPublicStreamResult(String str, String str2, PublicStreamErrorCode publicStreamErrorCode) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("roomId", String.valueOf(str));
        pairArr[1] = TuplesKt.to("publicStreamId", String.valueOf(str2));
        Object obj = publicStreamErrorCode;
        if (publicStreamErrorCode == null) {
            obj = new Object();
        }
        pairArr[2] = TuplesKt.to("error", obj);
        function2.invoke("onPushPublicStreamResult", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onStreamSyncInfoReceived(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[3];
        Object obj = remoteStreamKey;
        if (remoteStreamKey == null) {
            obj = new Object();
        }
        pairArr[0] = TuplesKt.to("streamKey", obj);
        Object obj2 = syncInfoStreamType;
        if (syncInfoStreamType == null) {
            obj2 = new Object();
        }
        pairArr[1] = TuplesKt.to("streamType", obj2);
        Object obj3 = byteBuffer;
        if (byteBuffer == null) {
            obj3 = new Object();
        }
        pairArr[2] = TuplesKt.to("data", obj3);
        function2.invoke("onStreamSyncInfoReceived", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioDeviceStateChanged(String deviceID, AudioDeviceType deviceType, int i, int i2) {
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onAudioDeviceStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("deviceID", deviceID), TuplesKt.to("deviceType", deviceType), TuplesKt.to("deviceState", Integer.valueOf(i)), TuplesKt.to("deviceError", Integer.valueOf(i2))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onPerformanceAlarms(PerformanceAlarmMode mode, String roomId, PerformanceAlarmReason reason, SourceWantedData data) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(data, "data");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onPerformanceAlarms", MapsKt__MapsKt.hashMapOf(TuplesKt.to("mode", mode), TuplesKt.to("roomId", roomId), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason), TuplesKt.to("data", data)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRecordingStateUpdate(StreamIndex type, RecordingState state, RecordingErrorCode errorCode, RecordingInfo info) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(info, "info");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onRecordingStateUpdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("type", type), TuplesKt.to("state", state), TuplesKt.to("errorCode", errorCode), TuplesKt.to("info", info)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoDeviceStateChanged(String deviceID, VideoDeviceType deviceType, int i, int i2) {
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onVideoDeviceStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("deviceID", deviceID), TuplesKt.to("deviceType", deviceType), TuplesKt.to("deviceState", Integer.valueOf(i)), TuplesKt.to("deviceError", Integer.valueOf(i2))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoSolutionDescription(int i, int i2, int i3, int i4, int i5) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onVideoSolutionDescription", MapsKt__MapsKt.hashMapOf(TuplesKt.to("width", Integer.valueOf(i)), TuplesKt.to("height", Integer.valueOf(i2)), TuplesKt.to("fps", Integer.valueOf(i3)), TuplesKt.to("max_send_kbps", Integer.valueOf(i4)), TuplesKt.to("min_send_kbps", Integer.valueOf(i5))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkDetectionDuringTheCallResult(int i, float f, int i2, int i3, float f2, int i4) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onNetworkDetectionDuringTheCallResult", MapsKt__MapsKt.hashMapOf(TuplesKt.to("rtt", Integer.valueOf(i)), TuplesKt.to("lost_rate", Float.valueOf(f)), TuplesKt.to("bitrate_bps", Integer.valueOf(i2)), TuplesKt.to("jitter", Integer.valueOf(i3)), TuplesKt.to("background_loss", Float.valueOf(f2)), TuplesKt.to("request_bitrate_bps_max", Integer.valueOf(i4))));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkDetectionResult(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
        Intrinsics.checkNotNullParameter(type, "type");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.a;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandler");
            function2 = null;
        }
        function2.invoke("onNetworkDetectionResult", MapsKt__MapsKt.hashMapOf(TuplesKt.to("type", type), TuplesKt.to("quality", Integer.valueOf(i)), TuplesKt.to("rtt", Integer.valueOf(i2)), TuplesKt.to("lostRate", Double.valueOf(d)), TuplesKt.to("bitrate", Integer.valueOf(i3)), TuplesKt.to("jitter", Integer.valueOf(i4))));
    }
}
