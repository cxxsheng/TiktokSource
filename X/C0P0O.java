package X;

import android.content.Context;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusVideoSinkManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.NetworkTimeInfo;
import com.ss.bytertc.engine.RTCEngineEx;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.AudioFormat;
import com.ss.bytertc.engine.data.AudioFrameCallbackMethod;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.AudioRenderType;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.AudioSourceType;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.SEICountPerFrame;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoDenoiseMode;
import com.ss.bytertc.engine.data.VideoFrameData;
import com.ss.bytertc.engine.data.VideoSourceType;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.live.ChorusCacheSyncConfig;
import com.ss.bytertc.engine.live.ClientMixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetType;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.ss.bytertc.engine.type.MediaTypeEnhancementConfig;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import com.ss.bytertc.engine.video.VideoCaptureConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0P0O, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P0O implements InterfaceC642410P1o {
    public final RTCEngineEx LIZ;

    @Override // X.InterfaceC642410P1o
    public final void destroy() {
        RTCEngineEx.destroyRTCEngineEx();
    }

    @Override // X.InterfaceC642410P1o
    public final IWTNStream LJIIJ() {
        return this.LIZ.getWTNStream();
    }

    @Override // X.InterfaceC642410P1o
    public final NetworkTimeInfo LLIIIZ() {
        return this.LIZ.getNetworkTimeInfo();
    }

    @Override // X.InterfaceC642410P1o
    public final int LJJZ() {
        C0P9S.LIZJ("RTCEngineWrapper", "stopChorusCacheSync");
        return this.LIZ.stopChorusCacheSync();
    }

    @Override // X.InterfaceC642410P1o
    public final int startAudioCapture() {
        C0P9S.LIZJ("RTCEngineWrapper", "startAudioCapture");
        return this.LIZ.startAudioCapture();
    }

    @Override // X.InterfaceC642410P1o
    public final int stopAudioCapture() {
        C0P9S.LIZJ("RTCEngineWrapper", "stopAudioCapture");
        return this.LIZ.stopAudioCapture();
    }

    @Override // X.InterfaceC642410P1o
    public final int stopNetworkDetection() {
        C0P9S.LIZJ("RTCEngineWrapper", "stopNetworkDetection");
        return this.LIZ.stopNetworkDetection();
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIJI(VideoCaptureConfig videoCaptureConfig) {
        return this.LIZ.setVideoCaptureConfig(videoCaptureConfig);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJJIFFI(VideoFrameData frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return this.LIZ.pushExternalVideoFrame(frame);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJLJJI(int i) {
        C0P9S.LIZJ("RTCEngineWrapper", "startNetworkDetection");
        return this.LIZ.startNetworkDetection(true, i, false, 0);
    }

    @Override // X.InterfaceC642410P1o
    public final void LIZLLL(AudioPropertiesConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioPropertiesReport config ");
        sb.append(config);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        this.LIZ.enableAudioPropertiesReport(config);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIILL(AudioFrameCallbackMethod audioFrameCallbackMethod) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableAudioFrameCallback method ");
        sb.append(audioFrameCallbackMethod);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.disableAudioFrameCallback(audioFrameCallbackMethod);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJJI(C642240P0x c642240P0x) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerAudioFrameObserver observer ");
        sb.append(c642240P0x);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.registerAudioFrameObserver(c642240P0x);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJLIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioAEDReport interval ");
        sb.append(i);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.enableAudioAEDReport(i);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJLILLLLZI(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioVADReport interval ");
        sb.append(i);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.enableAudioVADReport(i);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJLJJL(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNetBandwidthCompetitionBackgroupLoss lossGain ");
        sb.append(f);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setNetBandwidthCompetitionBackgroupLoss(f);
    }

    @Override // X.InterfaceC642410P1o
    public final int LLF(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayBackVolume volume ");
        sb.append(i);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setPlaybackVolume(i);
    }

    @Override // X.InterfaceC642410P1o
    public final int LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRuntimeParams params ");
        sb.append(params);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setRuntimeParameters(params);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJ(VideoDenoiseMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoDenoiser mode");
        sb.append(mode);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setVideoDenoiser(mode);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJI(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopClientMixedStream taskId ");
        sb.append(taskId);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.stopClientMixedStream(taskId);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIIJJI(AudioScenarioType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioScenario type ");
        sb.append(type);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setAudioScenario(type);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIILLIIL(C642370P1k observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setClientMixedStreamObserver observer ");
        sb.append(observer);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setClientMixedStreamObserver(observer);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIIZILJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBusinessId ");
        sb.append(businessId);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setBusinessId(businessId);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIJJ(AudioSourceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioSourceType type ");
        sb.append(type);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setAudioSourceType(type);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIJJLI(AudioRoute audioRoute) {
        Intrinsics.checkNotNullParameter(audioRoute, "audioRoute");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioRoute audioRoute ");
        sb.append(audioRoute);
        sb.append(' ');
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setAudioRoute(audioRoute);
    }

    @Override // X.InterfaceC642410P1o
    public final int setAudioRenderType(AudioRenderType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioRenderType type ");
        sb.append(type);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setAudioRenderType(type);
    }

    @Override // X.InterfaceC642410P1o
    public final int setCellularEnhancement(MediaTypeEnhancementConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCellularEnhancement config ");
        sb.append(config);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setCellularEnhancement(config);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJLIIL(byte[] data, StreamSycnInfoConfig config) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.sendStreamSyncInfo(data, config);
    }

    @Override // X.InterfaceC642410P1o
    public final int LIZIZ(RemoteStreamKey streamKey, AudioAlignmentMode mode) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(mode, "mode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioAlignmentProperty streamKey ");
        sb.append(streamKey);
        sb.append(" mode");
        sb.append(mode);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setAudioAlignmentProperty(streamKey, mode);
    }

    @Override // X.InterfaceC642410P1o
    public final int LIZJ(StreamIndex streamIndex, VideoSourceType videoSourceType) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(videoSourceType, "videoSourceType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoSource streamIndex ");
        sb.append(streamIndex);
        sb.append(" videoSourceType ");
        sb.append(videoSourceType);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setVideoSourceType(streamIndex, videoSourceType);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJFF(RemoteStreamKey streamKey, int i) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteAudioPlaybackVolume streamKey");
        sb.append(streamKey);
        sb.append(" volume ");
        sb.append(i);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setRemoteAudioPlaybackVolume(streamKey, i);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJII(AudioFrameCallbackMethod audioFrameCallbackMethod, AudioFormat audioFormat) {
        Intrinsics.checkNotNullParameter(audioFormat, "audioFormat");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioFrameCallBack method ");
        sb.append(audioFrameCallbackMethod);
        sb.append(" audioFormat ");
        sb.append(audioFormat);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.enableAudioFrameCallback(audioFrameCallbackMethod, audioFormat);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIIL(String taskId, MixedStreamPushTargetType targetType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(targetType, "targetType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPushMixedStream taskId ");
        sb.append(taskId);
        sb.append(" targetType ");
        sb.append(targetType);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.stopPushMixedStream(taskId, targetType);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIJ(RemoteStreamKey streamKey, VideoSuperResolutionMode mode) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(mode, "mode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVideoSuperResolution streamKey ");
        sb.append(streamKey);
        sb.append(" mode ");
        sb.append(mode);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setRemoteVideoSuperResolution(streamKey, mode);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIL(ChorusCacheSyncConfig chorusCacheSyncConfig, ChorusVideoSinkManager observer) {
        Intrinsics.checkNotNullParameter(chorusCacheSyncConfig, "chorusCacheSyncConfig");
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startChorusCacheSync chorusCacheSyncConfig ");
        sb.append(chorusCacheSyncConfig);
        sb.append(" observer");
        sb.append(observer);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.startChorusCacheSync(chorusCacheSyncConfig, observer);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJJIII(VideoEncoderConfig encoderConfig, String source) {
        Intrinsics.checkNotNullParameter(encoderConfig, "encoderConfig");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoEncoderConfig config ");
        sb.append(encoderConfig);
        sb.append(" source ");
        sb.append(source);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setVideoEncoderConfig(encoderConfig);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJJIIJ(StreamIndex streamIndex, AudioContentTypeConfig config) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioContentType streamIndex ");
        sb.append(streamIndex);
        sb.append(" config");
        sb.append(config);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setAudioContentType(streamIndex, config);
    }

    @Override // X.InterfaceC642410P1o
    public final void LJJLJ(StreamIndex streamIndex, AudioEncodeConfig audioConfig) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(audioConfig, "audioConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioEncodeConfig streamIndex ");
        sb.append(streamIndex);
        sb.append(" audioConfig");
        sb.append(audioConfig);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        this.LIZ.setAudioEncodeConfig(streamIndex, audioConfig);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJJII(StreamIndex streamIndex, byte[] message, SEICountPerFrame seiCountPerFrame) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(seiCountPerFrame, "seiCountPerFrame");
        return this.LIZ.sendSEIMessage(streamIndex, message, 0, seiCountPerFrame);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIIIIZZ(String taskId, MixedStreamConfig mixedConfig, ClientMixedStreamConfig extraConfig) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(mixedConfig, "mixedConfig");
        Intrinsics.checkNotNullParameter(extraConfig, "extraConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startClientMixedStream taskId ");
        sb.append(taskId);
        sb.append(" mixedConfig ");
        sb.append(mixedConfig);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.startClientMixedStream(taskId, mixedConfig, extraConfig);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIIIZ(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePushMixedStream taskId ");
        sb.append(str);
        sb.append(" pushTargetConfig ");
        sb.append(mixedStreamPushTargetConfig);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.updatePushMixedStream(str, mixedStreamPushTargetConfig, mixedStreamConfig);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIILIIL(String taskId, MixedStreamPushTargetConfig pushTargetConfig, MixedStreamConfig config) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(pushTargetConfig, "pushTargetConfig");
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPushMixedStream taskId ");
        sb.append(taskId);
        sb.append(" pushTargetConfig ");
        sb.append(pushTargetConfig);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.startPushMixedStream(taskId, pushTargetConfig, config);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJIILJJIL(String taskId, MixedStreamConfig mixedConfig, ClientMixedStreamConfig extraConfig) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(mixedConfig, "mixedConfig");
        Intrinsics.checkNotNullParameter(extraConfig, "extraConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateClientMixedStream taskId ");
        sb.append(taskId);
        sb.append(" mixedConfig ");
        sb.append(mixedConfig);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.updateClientMixedStream(taskId, mixedConfig, extraConfig);
    }

    @Override // X.InterfaceC642410P1o
    public final int LJJ(RemoteStreamKey streamKey, IVideoSink iVideoSink, RemoteVideoSinkConfig config) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVideoSink streamKey ");
        sb.append(streamKey);
        sb.append(" videoSink ");
        sb.append(iVideoSink);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setRemoteVideoSink(streamKey, iVideoSink, config);
    }

    public C0P0O(Context context, String appId, C0P5U c0p5u, C0P2K c0p2k, Object eglContext, JSONObject parameters) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(eglContext, "eglContext");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        EngineConfig engineConfig = new EngineConfig();
        engineConfig.context = context;
        engineConfig.appID = appId;
        engineConfig.eglContext = eglContext;
        engineConfig.parameters = parameters;
        RTCEngineEx rTCEngineExCreateRTCEngineEx = RTCEngineEx.createRTCEngineEx(engineConfig, c0p5u, c0p2k);
        Intrinsics.checkNotNullExpressionValue(rTCEngineExCreateRTCEngineEx, "createRTCEngineEx(Engine…   }, handler, handlerEx)");
        this.LIZ = rTCEngineExCreateRTCEngineEx;
    }
}
