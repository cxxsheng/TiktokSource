package X;

import com.ss.bytertc.engine.SysStats;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioState;
import com.ss.bytertc.engine.data.RemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.live.MixedStreamTaskErrorCode;
import com.ss.bytertc.engine.live.MixedStreamTaskEvent;
import com.ss.bytertc.engine.live.MixedStreamTaskInfo;
import com.ss.bytertc.engine.type.AudioAEDType;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.AudioVADType;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkDetectionStopReason;
import com.ss.bytertc.engine.type.PerformanceAlarmMode;
import com.ss.bytertc.engine.type.PerformanceAlarmReason;
import com.ss.bytertc.engine.type.PublicStreamErrorCode;
import com.ss.bytertc.engine.type.RemoteStreamSwitch;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.SourceWantedData;
import com.ss.bytertc.engine.type.VideoDeviceType;
import com.ss.bytertc.engine.utils.LogUtil;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* renamed from: X.0P5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643340P5d extends IRTCEngineEventHandler {
    public final WeakReference<IRTCEngineEventHandler> a;

    public final IRTCEngineEventHandler LJIILL() {
        WeakReference<IRTCEngineEventHandler> weakReference = this.a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkTimeSynchronized() {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onNetworkTimeSynchronized();
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioAEDStateUpdate(AudioAEDType audioAEDType) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onAudioAEDStateUpdate(audioAEDType);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioRouteChanged(AudioRoute audioRoute) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onAudioRouteChanged(audioRoute);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioVADStateUpdate(AudioVADType audioVADType) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onAudioVADStateUpdate(audioVADType);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onError(int i) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onError(i);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalAudioFrame(StreamIndex streamIndex) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onFirstLocalAudioFrame(streamIndex);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onFirstRemoteAudioFrame(remoteStreamKey);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalAudioPropertiesReport(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLocalAudioPropertiesReport(localAudioPropertiesInfoArr);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkDetectionStopped(NetworkDetectionStopReason networkDetectionStopReason) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onNetworkDetectionStopped(networkDetectionStopReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkTypeChanged(int i) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onNetworkTypeChanged(i);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioPropertiesReportEx(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onRemoteAudioPropertiesReportEx(remoteAudioPropertiesInfoArr);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onSimulcastSubscribeFallback(RemoteStreamSwitch remoteStreamSwitch) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onSimulcastSubscribeFallback(remoteStreamSwitch);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onSysStats(SysStats sysStats) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onSysStats(sysStats);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onWarning(int i) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onWarning(i);
        }
    }

    public C643340P5d(IRTCEngineEventHandler iRTCEngineEventHandler, InterfaceC641790Oze interfaceC641790Oze) {
        this.a = new WeakReference<>(iRTCEngineEventHandler);
        new WeakReference(interfaceC641790Oze);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onConnectionStateChanged(int i, int i2) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onConnectionStateChanged(i, i2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalVideoFrameCaptured(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onFirstLocalVideoFrameCaptured(streamIndex, videoFrameInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameDecoded(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onFirstRemoteVideoFrameDecoded(remoteStreamKey, videoFrameInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameRendered(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onFirstRemoteVideoFrameRendered(remoteStreamKey, videoFrameInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalAudioStateChanged(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLocalAudioStateChanged(localAudioStreamState, localAudioStreamError);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalVideoSizeChanged(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLocalVideoSizeChanged(streamIndex, videoFrameInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLogReport(String str, JSONObject jSONObject) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLogReport(str, jSONObject);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioPropertiesReport(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr, int i) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onRemoteAudioPropertiesReport(remoteAudioPropertiesInfoArr, i);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteVideoSizeChanged(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onRemoteVideoSizeChanged(remoteStreamKey, videoFrameInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onSEIMessageReceived(RemoteStreamKey remoteStreamKey, ByteBuffer byteBuffer) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onSEIMessageReceived(remoteStreamKey, byteBuffer);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserMessageReceivedOutsideRoom(String str, String str2) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onUserMessageReceivedOutsideRoom(str, str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartAudioCapture(String str, String str2) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onUserStartAudioCapture(str, str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartVideoCapture(String str, String str2) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onUserStartVideoCapture(str, str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopAudioCapture(String str, String str2) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onUserStopAudioCapture(str, str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopVideoCapture(String str, String str2) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onUserStopVideoCapture(str, str2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioDeviceWarning(String str, AudioDeviceType audioDeviceType, int i) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onAudioDeviceWarning(str, audioDeviceType, i);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalVideoStateChanged(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLocalVideoStateChanged(streamIndex, localVideoStreamState, localVideoStreamError);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLoggerMessage(LogUtil.LogLevel logLevel, String str, Throwable th) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLoggerMessage(logLevel, str, th);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLoginResult(String str, int i, int i2) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLoginResult(str, i, i2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public void onMixedStreamEvent(MixedStreamTaskInfo mixedStreamTaskInfo, MixedStreamTaskEvent mixedStreamTaskEvent, MixedStreamTaskErrorCode mixedStreamTaskErrorCode) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onMixedStreamEvent(mixedStreamTaskInfo, mixedStreamTaskEvent, mixedStreamTaskErrorCode);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onPushPublicStreamResult(String str, String str2, PublicStreamErrorCode publicStreamErrorCode) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onPushPublicStreamResult(str, str2, publicStreamErrorCode);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioStateChanged(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onRemoteAudioStateChanged(remoteStreamKey, remoteAudioState, remoteAudioStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteVideoStateChanged(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onRemoteVideoStateChanged(remoteStreamKey, remoteVideoState, remoteVideoStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onStreamSyncInfoReceived(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onStreamSyncInfoReceived(remoteStreamKey, syncInfoStreamType, byteBuffer);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onPerformanceAlarms(PerformanceAlarmMode performanceAlarmMode, String str, PerformanceAlarmReason performanceAlarmReason, SourceWantedData sourceWantedData) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onPerformanceAlarms(performanceAlarmMode, str, performanceAlarmReason, sourceWantedData);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoDeviceStateChanged(String str, VideoDeviceType videoDeviceType, int i, int i2) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onVideoDeviceStateChanged(str, videoDeviceType, i, i2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoSolutionDescription(int i, int i2, int i3, int i4, int i5) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onVideoSolutionDescription(i, i2, i3, i4, i5);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkDetectionDuringTheCallResult(int i, float f, int i2, int i3, float f2, int i4) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onNetworkDetectionDuringTheCallResult(i, f, i2, i3, f2, i4);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkDetectionResult(NetworkDetectionLinkType networkDetectionLinkType, int i, int i2, double d, int i3, int i4) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onNetworkDetectionResult(networkDetectionLinkType, i, i2, d, i3, i4);
        }
    }
}
