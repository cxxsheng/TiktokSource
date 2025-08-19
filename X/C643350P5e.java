package X;

import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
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
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.AudioDumpStatus;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.PerformanceAlarmMode;
import com.ss.bytertc.engine.type.PerformanceAlarmReason;
import com.ss.bytertc.engine.type.PublicStreamErrorCode;
import com.ss.bytertc.engine.type.RemoteStreamSwitch;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RtcUser;
import com.ss.bytertc.engine.type.SourceWantedData;
import com.ss.bytertc.engine.type.VideoDeviceType;
import com.ss.bytertc.engine.utils.LogUtil;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* renamed from: X.0P5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643350P5e extends IRTCEngineEventHandler {
    public final WeakReference<IRTCEngineEventHandler> a;
    public final String b = "RTCHandlerProxy_xrcallback";

    public final IRTCEngineEventHandler LJIILL() {
        WeakReference<IRTCEngineEventHandler> weakReference = this.a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioDumpStateChanged(AudioDumpStatus audioDumpStatus) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onAudioDumpStateChanged(audioDumpStatus);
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
    public final void onError(int i) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onError(i);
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
    public final void onNetworkTypeChanged(int i) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onNetworkTypeChanged(i);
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

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalAudioFrame(StreamIndex streamIndex) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstLocalAudioFrame, streamIndex = ");
        sb.append(streamIndex.toString());
        xrRtcLogger.LIZJ(str, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onFirstLocalAudioFrame(streamIndex);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstRemoteAudioFrame, remoteStreamKey = ");
        sb.append(remoteStreamKey.toString());
        xrRtcLogger.LIZJ(str, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onFirstRemoteAudioFrame(remoteStreamKey);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onActiveSpeaker(String str, String str2) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onActiveSpeaker(str, str2);
        }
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

    public C643350P5e(IRTCEngineEventHandler iRTCEngineEventHandler, C0P0E c0p0e) {
        this.a = new WeakReference<>(iRTCEngineEventHandler);
        new WeakReference(c0p0e);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameDecoded(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstRemoteVideoFrameDecoded, remoteStreamKey = ");
        sb.append(remoteStreamKey);
        sb.append(",frameInfo = ");
        sb.append(videoFrameInfo);
        xrRtcLogger.LIZJ(str, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onFirstRemoteVideoFrameDecoded(remoteStreamKey, videoFrameInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameRendered(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstRemoteVideoFrameRendered, remoteStreamKey = ");
        sb.append(remoteStreamKey);
        sb.append(",frameInfo = ");
        sb.append(videoFrameInfo);
        xrRtcLogger.LIZJ(str, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onFirstRemoteVideoFrameRendered(remoteStreamKey, videoFrameInfo);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalAudioStateChanged(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLocalAudioStateChanged, state = ");
        sb.append(localAudioStreamState);
        sb.append("error = ");
        sb.append(localAudioStreamError);
        xrRtcLogger.LIZJ(str, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLocalAudioStateChanged(localAudioStreamState, localAudioStreamError);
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
    public final void onLoggerMessage(LogUtil.LogLevel logLevel, String str, Throwable th) {
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLoggerMessage(logLevel, str, th);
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
    public final void onAudioFramePlayStateChanged(String str, RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioFramePlayStateChanged, user = ");
        sb.append(rtcUser.toString());
        sb.append("state = ");
        sb.append(firstFramePlayState);
        xrRtcLogger.LIZJ(str2, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onAudioFramePlayStateChanged(str, rtcUser, firstFramePlayState);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioFrameSendStateChanged(String str, RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioFrameSendStateChanged, user = ");
        sb.append(rtcUser);
        sb.append(",state = ");
        sb.append(firstFrameSendState);
        xrRtcLogger.LIZJ(str2, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onAudioFrameSendStateChanged(str, rtcUser, firstFrameSendState);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalVideoStateChanged(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLocalVideoStateChanged, state = ");
        sb.append(localVideoStreamState);
        sb.append("，error = ");
        sb.append(localVideoStreamError);
        sb.append("，streamIndex = ");
        sb.append(streamIndex);
        xrRtcLogger.LIZJ(str, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onLocalVideoStateChanged(streamIndex, localVideoStreamState, localVideoStreamError);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioStateChanged(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoteAudioStateChanged, state = ");
        sb.append(remoteAudioState);
        sb.append("，key = ");
        sb.append(remoteStreamKey);
        sb.append("，reason = ");
        sb.append(remoteAudioStateChangeReason);
        xrRtcLogger.LIZJ(str, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onRemoteAudioStateChanged(remoteStreamKey, remoteAudioState, remoteAudioStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteVideoStateChanged(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoteVideoStateChanged, streamKey = ");
        sb.append(remoteStreamKey);
        sb.append(",videoState = ");
        sb.append(remoteVideoState);
        sb.append(", videoStateReason = ");
        sb.append(remoteVideoStateChangeReason);
        xrRtcLogger.LIZJ(str, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onRemoteVideoStateChanged(remoteStreamKey, remoteVideoState, remoteVideoStateChangeReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoFrameSendStateChanged(String str, RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoFrameSendStateChanged, user = ");
        sb.append(rtcUser.toString());
        sb.append("state = ");
        sb.append(firstFrameSendState);
        xrRtcLogger.LIZJ(str2, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onVideoFrameSendStateChanged(str, rtcUser, firstFrameSendState);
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
    public final void onAudioDeviceStateChanged(String str, AudioDeviceType audioDeviceType, int i, int i2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioDeviceStateChanged, device_id = ");
        sb.append(str);
        sb.append(",device_type = ");
        sb.append(audioDeviceType);
        sb.append(", device_state = ");
        sb.append(i);
        xrRtcLogger.LIZJ(str2, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onAudioDeviceStateChanged(str, audioDeviceType, i, i2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoDeviceStateChanged(String str, VideoDeviceType videoDeviceType, int i, int i2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoDeviceStateChanged, device_id = ");
        sb.append(str);
        sb.append(",device_type = ");
        sb.append(videoDeviceType);
        sb.append(", device_state = ");
        sb.append(i);
        xrRtcLogger.LIZJ(str2, StringBuilderCache.release(sb));
        IRTCEngineEventHandler iRTCEngineEventHandlerLJIILL = LJIILL();
        if (iRTCEngineEventHandlerLJIILL != null) {
            iRTCEngineEventHandlerLJIILL.onVideoDeviceStateChanged(str, videoDeviceType, i, i2);
        }
    }
}
