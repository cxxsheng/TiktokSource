package X;

import android.content.Context;
import android.util.Log;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.VideoStreamDescription;
import com.ss.bytertc.engine.audio.IAudioEffectPlayer;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.IVideoEffect;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0xY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1827490xY0 {
    public volatile RTCEngine LIZ;
    public C1824170xSe LIZIZ;

    public final IAudioEffectPlayer LIZ() {
        if (this.LIZ != null) {
            return this.LIZ.getAudioEffectPlayer();
        }
        return null;
    }

    public final AudioRoute LIZIZ() {
        if (this.LIZ != null) {
            return this.LIZ.getAudioRoute();
        }
        return null;
    }

    public final IVideoEffect LIZJ() {
        if (this.LIZ != null) {
            return this.LIZ.getVideoEffectInterface();
        }
        return null;
    }

    public final void LJFF(String str) {
        if (this.LIZ != null) {
            this.LIZ.setBusinessId(str);
        }
    }

    public final void LJ(AudioScenarioType audioScenarioType) {
        if (this.LIZ != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAudioScenario audioScenario:");
            sb.append(audioScenarioType);
            xrRtcLogger.LJI("RTCVideoProxy", StringBuilderCache.release(sb));
            this.LIZ.setAudioScenario(audioScenarioType);
        }
    }

    public final void LJIIIIZZ(JSONObject jSONObject) {
        try {
            if (this.LIZ != null) {
                this.LIZ.setRuntimeParameters(jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.bu.new6.rtc9", "serunpar2", "java/lang/Throwable", ProfileManager.VERSION);
            Log.getStackTraceString(th);
            LogUtil.i("LiveLink RTCVideoProxy", th.getStackTrace().toString());
        }
    }

    public final int LJI(StreamIndex streamIndex, VideoCanvas videoCanvas) {
        if (this.LIZ != null) {
            return this.LIZ.setLocalVideoCanvas(streamIndex, videoCanvas);
        }
        return 0;
    }

    public final int LIZLLL(AudioRoute audioRoute, boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioRouteAndCheckDefault audioRoute:");
        sb.append(audioRoute);
        xrRtcLogger.LJI("RTCVideoProxy", StringBuilderCache.release(sb));
        if (this.LIZ != null) {
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setDefaultAudioRoute audioRoute:");
                sb2.append(audioRoute);
                xrRtcLogger.LJI("RTCVideoProxy", StringBuilderCache.release(sb2));
                return this.LIZ.setDefaultAudioRoute(audioRoute);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setAudioRoute audioRoute:");
            sb3.append(audioRoute);
            xrRtcLogger.LJI("RTCVideoProxy", StringBuilderCache.release(sb3));
            return this.LIZ.setAudioRoute(audioRoute);
        }
        return 0;
    }

    public final int LJIIIZ(boolean z, List list) {
        if (this.LIZ != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoEncoderConfig--->");
            sb.append(list.get(0));
            sb.append(",   needRecord-->");
            sb.append(z);
            xrRtcLogger.LJI("xr_economy_opt_strategy", StringBuilderCache.release(sb));
            C1824170xSe c1824170xSe = this.LIZIZ;
            if (c1824170xSe != null) {
                c1824170xSe.LIZIZ = list;
                if (z) {
                    C1824170xSe c1824170xSe2 = this.LIZIZ;
                    c1824170xSe2.getClass();
                    c1824170xSe2.LIZ = list;
                }
            }
            VideoEncoderConfig videoEncoderConfig = new VideoEncoderConfig();
            if (list.size() > 0) {
                VideoStreamDescription videoStreamDescription = (VideoStreamDescription) list.get(0);
                videoEncoderConfig.encodePreference = VideoEncoderConfig.EncoderPreference.convertFromInt(videoStreamDescription.encodePreference.getValue());
                videoEncoderConfig.height = ((Integer) videoStreamDescription.videoSize.second).intValue();
                videoEncoderConfig.width = ((Integer) videoStreamDescription.videoSize.first).intValue();
                videoEncoderConfig.frameRate = videoStreamDescription.frameRate;
                videoEncoderConfig.maxBitrate = videoStreamDescription.maxKbps;
                videoEncoderConfig.minBitrate = videoStreamDescription.minKbps;
                return this.LIZ.setVideoEncoderConfig(videoEncoderConfig);
            }
        }
        return 0;
    }

    public final int LJII(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, VideoPixelFormat videoPixelFormat) {
        if (this.LIZ != null) {
            RemoteVideoSinkConfig remoteVideoSinkConfig = new RemoteVideoSinkConfig();
            remoteVideoSinkConfig.pixelFormat = videoPixelFormat;
            return this.LIZ.setRemoteVideoSink(remoteStreamKey, iVideoSink, remoteVideoSinkConfig);
        }
        return 0;
    }

    public C1827490xY0(Context context, String str, IRTCEngineEventHandler iRTCEngineEventHandler, Object obj, JSONObject jSONObject) {
        EngineConfig engineConfig = new EngineConfig();
        engineConfig.context = context;
        engineConfig.appID = str;
        engineConfig.eglContext = obj;
        engineConfig.parameters = jSONObject;
        this.LIZ = RTCEngine.createRTCEngine(engineConfig, iRTCEngineEventHandler);
        XrRtcLogger.LIZ.LJI("RTCVideoProxy", "RTCEngine.createRTCEngine");
    }
}
