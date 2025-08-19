package com.bytedance.android.livelinksdk.livertc;

import android.content.Intent;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.GameRoomConfig;
import com.ss.bytertc.engine.IAudioFrameObserver;
import com.ss.bytertc.engine.IAudioFrameProcessor;
import com.ss.bytertc.engine.IGameRoom;
import com.ss.bytertc.engine.IRTCAudioDeviceManager;
import com.ss.bytertc.engine.IRemoteEncodedAudioFrameObserver;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.NetworkTimeInfo;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCEngineEx;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.RTSRoom;
import com.ss.bytertc.engine.RemoteVideoRenderConfig;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.audio.IAudioEffectPlayer;
import com.ss.bytertc.engine.audio.IMediaPlayer;
import com.ss.bytertc.engine.audio.ISimilaritySingScoringManager;
import com.ss.bytertc.engine.audio.ISingScoringManager;
import com.ss.bytertc.engine.data.AlphaLayout;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.AudioFormat;
import com.ss.bytertc.engine.data.AudioFrameCallbackMethod;
import com.ss.bytertc.engine.data.AudioProcessorMethod;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.AudioRecordingConfig;
import com.ss.bytertc.engine.data.AudioRenderType;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.AudioSourceType;
import com.ss.bytertc.engine.data.CameraId;
import com.ss.bytertc.engine.data.CloudProxyInfo;
import com.ss.bytertc.engine.data.EarMonitorMode;
import com.ss.bytertc.engine.data.EchoTestConfig;
import com.ss.bytertc.engine.data.EffectBeautyMode;
import com.ss.bytertc.engine.data.MirrorType;
import com.ss.bytertc.engine.data.RecordingConfig;
import com.ss.bytertc.engine.data.RemoteMirrorType;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.SEICountPerFrame;
import com.ss.bytertc.engine.data.ScreenMediaType;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoCodecType;
import com.ss.bytertc.engine.data.VideoDenoiseMode;
import com.ss.bytertc.engine.data.VideoFrameData;
import com.ss.bytertc.engine.data.VideoOrientation;
import com.ss.bytertc.engine.data.VideoRotation;
import com.ss.bytertc.engine.data.VideoRotationMode;
import com.ss.bytertc.engine.data.VideoSimulcastMode;
import com.ss.bytertc.engine.data.VideoSourceType;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.data.ZoomConfigType;
import com.ss.bytertc.engine.data.ZoomDirectionType;
import com.ss.bytertc.engine.handler.IExternalVideoEncoderEventHandler;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.RTCEncryptHandler;
import com.ss.bytertc.engine.live.ChorusCacheSyncConfig;
import com.ss.bytertc.engine.live.ClientMixedStreamConfig;
import com.ss.bytertc.engine.live.IChorusCacheSyncObserver;
import com.ss.bytertc.engine.live.IClientMixedStreamObserver;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetType;
import com.ss.bytertc.engine.live.PushSingleStreamParam;
import com.ss.bytertc.engine.mediaio.ILocalEncodedVideoFrameObserver;
import com.ss.bytertc.engine.mediaio.IRemoteEncodedVideoFrameObserver;
import com.ss.bytertc.engine.mediaio.RTCEncodedVideoFrame;
import com.ss.bytertc.engine.type.AnsMode;
import com.ss.bytertc.engine.type.AudioProfileType;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.ss.bytertc.engine.type.LocalProxyConfiguration;
import com.ss.bytertc.engine.type.MediaTypeEnhancementConfig;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.type.ProblemFeedbackInfo;
import com.ss.bytertc.engine.type.ProblemFeedbackOption;
import com.ss.bytertc.engine.type.PublishFallbackOption;
import com.ss.bytertc.engine.type.RecordingType;
import com.ss.bytertc.engine.type.RemoteUserPriority;
import com.ss.bytertc.engine.type.SubscribeFallbackOptions;
import com.ss.bytertc.engine.type.TorchState;
import com.ss.bytertc.engine.type.VoiceChangerType;
import com.ss.bytertc.engine.type.VoiceEqualizationConfig;
import com.ss.bytertc.engine.type.VoiceReverbConfig;
import com.ss.bytertc.engine.type.VoiceReverbType;
import com.ss.bytertc.engine.utils.AudioFrame;
import com.ss.bytertc.engine.utils.EncodedAudioFrameData;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.ISnapshotResultCallback;
import com.ss.bytertc.engine.video.IVideoDeviceManager;
import com.ss.bytertc.engine.video.IVideoEffect;
import com.ss.bytertc.engine.video.IVideoProcessor;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.LocalVideoSinkConfig;
import com.ss.bytertc.engine.video.RTCWatermarkConfig;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import com.ss.bytertc.engine.video.VideoCaptureConfig;
import com.ss.bytertc.engine.video.VideoDecoderConfig;
import com.ss.bytertc.engine.video.VideoPreprocessorConfig;
import com.ss.bytertc.ktv.IKTVManager;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class RTCEngineProxy extends RTCEngine {
    public static RTCEngineEx LIZIZ;
    public static RTCEngineProxy LIZJ;
    public boolean LIZ = true;

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IRTCAudioDeviceManager getAudioDeviceManager() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getAudioDeviceManager();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IAudioEffectPlayer getAudioEffectPlayer() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getAudioEffectPlayer();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final AudioRoute getAudioRoute() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getAudioRoute();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final float getCameraZoomMaxRatio() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getCameraZoomMaxRatio();
        }
        return 0.0f;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IKTVManager getKTVManager() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getKTVManager();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long getNativeHandle() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getNativeHandle();
        }
        return 0L;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final NetworkTimeInfo getNetworkTimeInfo() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getNetworkTimeInfo();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final ISimilaritySingScoringManager getSimilaritySingScoringManager() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getSimilaritySingScoringManager();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final ISingScoringManager getSingScoringManager() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getSingScoringManager();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IVideoDeviceManager getVideoDeviceManager() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getVideoDeviceManager();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IVideoEffect getVideoEffectInterface() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getVideoEffectInterface();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IWTNStream getWTNStream() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getWTNStream();
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final boolean isCameraExposurePositionSupported() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.isCameraExposurePositionSupported();
        }
        return false;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final boolean isCameraFocusPositionSupported() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.isCameraFocusPositionSupported();
        }
        return false;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final boolean isCameraTorchSupported() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.isCameraTorchSupported();
        }
        return false;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final boolean isCameraZoomSupported() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.isCameraZoomSupported();
        }
        return false;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int logout() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.logout();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startAudioCapture() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startAudioCapture();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startVideoCapture() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startVideoCapture();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopAudioCapture() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopAudioCapture();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopAudioRecording() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopAudioRecording();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopChorusCacheSync() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopChorusCacheSync();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopCloudProxy() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopCloudProxy();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopEchoTest() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopEchoTest();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopHardwareEchoDetection() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopHardwareEchoDetection();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopNetworkDetection() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopNetworkDetection();
        }
        return -1;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopScreenCapture() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopScreenCapture();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopVideoCapture() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopVideoCapture();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopVideoDigitalZoomControl() {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopVideoDigitalZoomControl();
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int clearVideoWatermark(StreamIndex streamIndex) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.clearVideoWatermark(streamIndex);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final RTCRoom createRTCRoom(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.createRTCRoom(str);
        }
        return null;
    }

    public final RTCRoomEx createRTCRoomEx(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.createRTCRoomEx(str);
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final RTSRoom createRTSRoom(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.createRTSRoom(str);
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int disableAlphaChannelVideoEncode(StreamIndex streamIndex) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.disableAlphaChannelVideoEncode(streamIndex);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int disableAudioFrameCallback(AudioFrameCallbackMethod audioFrameCallbackMethod) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.disableAudioFrameCallback(audioFrameCallbackMethod);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int disableAudioProcessor(AudioProcessorMethod audioProcessorMethod) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.disableAudioProcessor(audioProcessorMethod);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioAEDReport(int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableAudioAEDReport(i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final void enableAudioDecoding(boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            rTCEngineEx.enableAudioDecoding(z);
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final void enableAudioEncoding(boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            rTCEngineEx.enableAudioEncoding(z);
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioPropertiesReport(AudioPropertiesConfig audioPropertiesConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableAudioPropertiesReport(audioPropertiesConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioVADReport(int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableAudioVADReport(i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableCameraAutoExposureFaceMode(boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableCameraAutoExposureFaceMode(z);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableEffectBeauty(boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableEffectBeauty(z);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableExternalSoundCard(boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableExternalSoundCard(z);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableHardWareDecoder(boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableHardWareDecoder(z);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableLocalVoiceReverb(boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableLocalVoiceReverb(z);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enablePlaybackDucking(boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enablePlaybackDucking(z);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableVocalInstrumentBalance(boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableVocalInstrumentBalance(z);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IMediaPlayer getMediaPlayer(int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getMediaPlayer(i);
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int getPeerOnlineStatus(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.getPeerOnlineStatus(str);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pullExternalAudioFrame(AudioFrame audioFrame) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.pullExternalAudioFrame(audioFrame);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushExternalAudioFrame(AudioFrame audioFrame) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.pushExternalAudioFrame(audioFrame);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushExternalEncodedAudioFrame(EncodedAudioFrameData encodedAudioFrameData) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.pushExternalEncodedAudioFrame(encodedAudioFrameData);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushExternalVideoFrame(VideoFrameData videoFrameData) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.pushExternalVideoFrame(videoFrameData);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushReferenceAudioPCMData(AudioFrame audioFrame) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.pushReferenceAudioPCMData(audioFrame);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushScreenAudioFrame(AudioFrame audioFrame) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.pushScreenAudioFrame(audioFrame);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushScreenVideoFrame(VideoFrameData videoFrameData) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.pushScreenVideoFrame(videoFrameData);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerAudioFrameObserver(IAudioFrameObserver iAudioFrameObserver) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.registerAudioFrameObserver(iAudioFrameObserver);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerAudioProcessor(IAudioFrameProcessor iAudioFrameProcessor) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.registerAudioProcessor(iAudioFrameProcessor);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerLocalEncodedVideoFrameObserver(ILocalEncodedVideoFrameObserver iLocalEncodedVideoFrameObserver) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.registerLocalEncodedVideoFrameObserver(iLocalEncodedVideoFrameObserver);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final void registerRemoteEncodedAudioFrameObserver(IRemoteEncodedAudioFrameObserver iRemoteEncodedAudioFrameObserver) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            rTCEngineEx.registerRemoteEncodedAudioFrameObserver(iRemoteEncodedAudioFrameObserver);
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerRemoteEncodedVideoFrameObserver(IRemoteEncodedVideoFrameObserver iRemoteEncodedVideoFrameObserver) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.registerRemoteEncodedVideoFrameObserver(iRemoteEncodedVideoFrameObserver);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int requestRemoteVideoKeyFrame(RemoteStreamKey remoteStreamKey) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.requestRemoteVideoKeyFrame(remoteStreamKey);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long sendServerBinaryMessage(byte[] bArr) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.sendServerBinaryMessage(bArr);
        }
        return 0L;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long sendServerMessage(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.sendServerMessage(str);
        }
        return 0L;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAnsMode(AnsMode ansMode) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setAnsMode(ansMode);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioProfile(AudioProfileType audioProfileType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setAudioProfile(audioProfileType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioRenderType(AudioRenderType audioRenderType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setAudioRenderType(audioRenderType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioRoute(AudioRoute audioRoute) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setAudioRoute(audioRoute);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioScenario(AudioScenarioType audioScenarioType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setAudioScenario(audioScenarioType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioSourceType(AudioSourceType audioSourceType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setAudioSourceType(audioSourceType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setBusinessId(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setBusinessId(str);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraAdaptiveMinimumFrameRate(int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setCameraAdaptiveMinimumFrameRate(i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraExposureCompensation(float f) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setCameraExposureCompensation(f);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraTorch(TorchState torchState) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setCameraTorch(torchState);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraZoomRatio(float f) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setCameraZoomRatio(f);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCellularEnhancement(MediaTypeEnhancementConfig mediaTypeEnhancementConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setCellularEnhancement(mediaTypeEnhancementConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setClientMixedStreamObserver(IClientMixedStreamObserver iClientMixedStreamObserver) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setClientMixedStreamObserver(iClientMixedStreamObserver);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCustomizeEncryptHandler(RTCEncryptHandler rTCEncryptHandler) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setCustomizeEncryptHandler(rTCEncryptHandler);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setDefaultAudioRoute(AudioRoute audioRoute) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setDefaultAudioRoute(audioRoute);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setDouyinUserId(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setDouyinUserId(str);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setDummyCaptureImagePath(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setDummyCaptureImagePath(str);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setEarMonitorVolume(int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setEarMonitorVolume(i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setExternalVideoEncoderEventHandler(IExternalVideoEncoderEventHandler iExternalVideoEncoderEventHandler) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setExternalVideoEncoderEventHandler(iExternalVideoEncoderEventHandler);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalProxy(List<LocalProxyConfiguration> list) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalProxy(list);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVideoMirrorType(MirrorType mirrorType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalVideoMirrorType(mirrorType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVoiceEqualization(VoiceEqualizationConfig voiceEqualizationConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalVoiceEqualization(voiceEqualizationConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVoicePitch(int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalVoicePitch(i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVoiceReverbParam(VoiceReverbConfig voiceReverbConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalVoiceReverbParam(voiceReverbConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setNetBandwidthCompetitionBackgroupLoss(float f) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setNetBandwidthCompetitionBackgroupLoss(f);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setPlaybackVolume(int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setPlaybackVolume(i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setPublishFallbackOption(PublishFallbackOption publishFallbackOption) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setPublishFallbackOption(publishFallbackOption);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRtcVideoEventHandler(IRTCEngineEventHandler iRTCEngineEventHandler) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setRtcVideoEventHandler(iRTCEngineEventHandler);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setScreenAudioSourceType(AudioSourceType audioSourceType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setScreenAudioSourceType(audioSourceType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setScreenAudioStreamIndex(StreamIndex streamIndex) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setScreenAudioStreamIndex(streamIndex);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setScreenVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setScreenVideoEncoderConfig(videoEncoderConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setSubscribeFallbackOption(SubscribeFallbackOptions subscribeFallbackOptions) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setSubscribeFallbackOption(subscribeFallbackOptions);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoCaptureConfig(VideoCaptureConfig videoCaptureConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoCaptureConfig(videoCaptureConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoCaptureRotation(VideoRotation videoRotation) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoCaptureRotation(videoRotation);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoDenoiser(VideoDenoiseMode videoDenoiseMode) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoDenoiser(videoDenoiseMode);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoDigitalZoomControl(ZoomDirectionType zoomDirectionType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoDigitalZoomControl(zoomDirectionType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoEncoderConfig(videoEncoderConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoOrientation(VideoOrientation videoOrientation) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoOrientation(videoOrientation);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoRotationMode(VideoRotationMode videoRotationMode) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoRotationMode(videoRotationMode);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVoiceChangerType(VoiceChangerType voiceChangerType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVoiceChangerType(voiceChangerType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVoiceReverbType(VoiceReverbType voiceReverbType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVoiceReverbType(voiceReverbType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startAudioRecording(AudioRecordingConfig audioRecordingConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startAudioRecording(audioRecordingConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startCloudProxy(List<CloudProxyInfo> list) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startCloudProxy(list);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startHardwareEchoDetection(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startHardwareEchoDetection(str);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startVideoDigitalZoomControl(ZoomDirectionType zoomDirectionType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startVideoDigitalZoomControl(zoomDirectionType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopClientMixedStream(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopClientMixedStream(str);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopFileRecording(StreamIndex streamIndex) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopFileRecording(streamIndex);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopPushSingleStream(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopPushSingleStream(str);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int switchCamera(CameraId cameraId) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.switchCamera(cameraId);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateLoginToken(String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.updateLoginToken(str);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateScreenCapture(ScreenMediaType screenMediaType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.updateScreenCapture(screenMediaType);
        }
        return 0;
    }

    public static void interruptedByOther(String str) {
        if (LIZJ == null) {
            LIZJ = new RTCEngineProxy();
        }
        LIZJ.LIZ = false;
        LIZIZ = null;
        RTCEngineEx.destroyRTCEngineEx();
        AVLog.ioi("LiveLink interruptedByOther", "RTCVideoEx.destroyRTCVideoEx()");
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setEarMonitorMode(EarMonitorMode earMonitorMode) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setEarMonitorMode(earMonitorMode);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalSimulcastMode(VideoSimulcastMode videoSimulcastMode) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalSimulcastMode(videoSimulcastMode);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRuntimeParameters(JSONObject jSONObject) {
        RTCEngineEx rTCEngineEx;
        try {
            if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
                return rTCEngineEx.setRuntimeParameters(jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv6.livertc.RTCEngineProxy", "serunpar2", "java/lang/Throwable", ProfileManager.VERSION);
            Log.getStackTraceString(th);
            AVLog.debugTrace(new Object[0]);
            AVLog.ioi("LiveLink RTCVideoProxy", th.getStackTrace().toString());
            LogUtil.i("LiveLink RTCVideoProxy", th.getStackTrace().toString());
        }
        return 0;
    }

    public final void LIZ(StreamIndex streamIndex, AudioEncodeConfig audioEncodeConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            rTCEngineEx.setAudioEncodeConfig(streamIndex, audioEncodeConfig);
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IGameRoom createGameRoom(String str, GameRoomConfig gameRoomConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.createGameRoom(str, gameRoomConfig);
        }
        return null;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAlphaChannelVideoEncode(StreamIndex streamIndex, AlphaLayout alphaLayout) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableAlphaChannelVideoEncode(streamIndex, alphaLayout);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioFrameCallback(AudioFrameCallbackMethod audioFrameCallbackMethod, AudioFormat audioFormat) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableAudioFrameCallback(audioFrameCallbackMethod, audioFormat);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioProcessor(AudioProcessorMethod audioProcessorMethod, AudioFormat audioFormat) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableAudioProcessor(audioProcessorMethod, audioFormat);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableHardWareDecoderByCodec(VideoCodecType videoCodecType, boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.enableHardWareDecoderByCodec(videoCodecType, z);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int feedback(List<ProblemFeedbackOption> list, ProblemFeedbackInfo problemFeedbackInfo) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.feedback(list, problemFeedbackInfo);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int login(String str, String str2) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.login(str, str2);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int muteAudioCapture(StreamIndex streamIndex, boolean z) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.muteAudioCapture(streamIndex, z);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushClientMixedStreamExternalVideoFrame(String str, VideoFrameData videoFrameData) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.pushClientMixedStreamExternalVideoFrame(str, videoFrameData);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerLocalVideoProcessor(IVideoProcessor iVideoProcessor, VideoPreprocessorConfig videoPreprocessorConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.registerLocalVideoProcessor(iVideoProcessor, videoPreprocessorConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int sendStreamSyncInfo(byte[] bArr, StreamSycnInfoConfig streamSycnInfoConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.sendStreamSyncInfo(bArr, streamSycnInfoConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioAlignmentProperty(RemoteStreamKey remoteStreamKey, AudioAlignmentMode audioAlignmentMode) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setAudioAlignmentProperty(remoteStreamKey, audioAlignmentMode);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setBeautyIntensity(EffectBeautyMode effectBeautyMode, float f) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setBeautyIntensity(effectBeautyMode, f);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraExposurePosition(float f, float f2) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setCameraExposurePosition(f, f2);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraFocusPosition(float f, float f2) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setCameraFocusPosition(f, f2);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCaptureVolume(StreamIndex streamIndex, int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setCaptureVolume(streamIndex, i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setEarMonitorMode(EarMonitorMode earMonitorMode, int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setEarMonitorMode(earMonitorMode, i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setEncryptInfo(int i, String str) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setEncryptInfo(i, str);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalSimulcastMode(VideoSimulcastMode videoSimulcastMode, VideoEncoderConfig[] videoEncoderConfigArr) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalSimulcastMode(videoSimulcastMode, videoEncoderConfigArr);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVideoCanvas(StreamIndex streamIndex, VideoCanvas videoCanvas) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalVideoCanvas(streamIndex, videoCanvas);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteAudioPlaybackVolume(RemoteStreamKey remoteStreamKey, int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setRemoteAudioPlaybackVolume(remoteStreamKey, i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoCanvas(RemoteStreamKey remoteStreamKey, VideoCanvas videoCanvas) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setRemoteVideoCanvas(remoteStreamKey, videoCanvas);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoMirrorType(RemoteStreamKey remoteStreamKey, RemoteMirrorType remoteMirrorType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setRemoteVideoMirrorType(remoteStreamKey, remoteMirrorType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoSuperResolution(RemoteStreamKey remoteStreamKey, VideoSuperResolutionMode videoSuperResolutionMode) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setRemoteVideoSuperResolution(remoteStreamKey, videoSuperResolutionMode);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setServerParams(String str, String str2) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setServerParams(str, str2);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoDecoderConfig(RemoteStreamKey remoteStreamKey, VideoDecoderConfig videoDecoderConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoDecoderConfig(remoteStreamKey, videoDecoderConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoDigitalZoomConfig(ZoomConfigType zoomConfigType, float f) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoDigitalZoomConfig(zoomConfigType, f);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoSourceType(StreamIndex streamIndex, VideoSourceType videoSourceType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoSourceType(streamIndex, videoSourceType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startChorusCacheSync(ChorusCacheSyncConfig chorusCacheSyncConfig, IChorusCacheSyncObserver iChorusCacheSyncObserver) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startChorusCacheSync(chorusCacheSyncConfig, iChorusCacheSyncObserver);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startEchoTest(EchoTestConfig echoTestConfig, int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startEchoTest(echoTestConfig, i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startPushSingleStream(String str, PushSingleStreamParam pushSingleStreamParam) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startPushSingleStream(str, pushSingleStreamParam);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startScreenCapture(ScreenMediaType screenMediaType, Intent intent) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startScreenCapture(screenMediaType, intent);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopPushMixedStream(String str, MixedStreamPushTargetType mixedStreamPushTargetType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.stopPushMixedStream(str, mixedStreamPushTargetType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long takeLocalSnapshot(StreamIndex streamIndex, ISnapshotResultCallback iSnapshotResultCallback) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.takeLocalSnapshot(streamIndex, iSnapshotResultCallback);
        }
        return 0L;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long takeRemoteSnapshot(RemoteStreamKey remoteStreamKey, ISnapshotResultCallback iSnapshotResultCallback) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.takeRemoteSnapshot(remoteStreamKey, iSnapshotResultCallback);
        }
        return 0L;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateRemoteStreamVideoCanvas(RemoteStreamKey remoteStreamKey, RemoteVideoRenderConfig remoteVideoRenderConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.updateRemoteStreamVideoCanvas(remoteStreamKey, remoteVideoRenderConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig, JSONObject jSONObject) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoEncoderConfig(videoEncoderConfig, jSONObject);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushExternalEncodedVideoFrame(StreamIndex streamIndex, int i, RTCEncodedVideoFrame rTCEncodedVideoFrame) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.pushExternalEncodedVideoFrame(streamIndex, i, rTCEncodedVideoFrame);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int sendSEIMessage(StreamIndex streamIndex, byte[] bArr, int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.sendSEIMessage(streamIndex, bArr, i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long sendUserBinaryMessageOutsideRoom(String str, byte[] bArr, MessageConfig messageConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.sendUserBinaryMessageOutsideRoom(str, bArr, messageConfig);
        }
        return 0L;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long sendUserMessageOutsideRoom(String str, String str2, MessageConfig messageConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.sendUserMessageOutsideRoom(str, str2, messageConfig);
        }
        return 0L;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVideoSink(StreamIndex streamIndex, IVideoSink iVideoSink, LocalVideoSinkConfig localVideoSinkConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalVideoSink(streamIndex, iVideoSink, localVideoSinkConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteUserPriority(String str, String str2, RemoteUserPriority remoteUserPriority) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setRemoteUserPriority(str, str2, remoteUserPriority);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoSink(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setRemoteVideoSink(remoteStreamKey, iVideoSink, i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoWatermark(StreamIndex streamIndex, String str, RTCWatermarkConfig rTCWatermarkConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setVideoWatermark(streamIndex, str, rTCWatermarkConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startClientMixedStream(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startClientMixedStream(str, mixedStreamConfig, clientMixedStreamConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startFileRecording(StreamIndex streamIndex, RecordingConfig recordingConfig, RecordingType recordingType) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startFileRecording(streamIndex, recordingConfig, recordingType);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startPushMixedStream(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startPushMixedStream(str, mixedStreamPushTargetConfig, mixedStreamConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateClientMixedStream(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.updateClientMixedStream(str, mixedStreamConfig, clientMixedStreamConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateLocalVideoCanvas(StreamIndex streamIndex, int i, int i2) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.updateLocalVideoCanvas(streamIndex, i, i2);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updatePushMixedStream(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.updatePushMixedStream(str, mixedStreamPushTargetConfig, mixedStreamConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVideoSink(StreamIndex streamIndex, IVideoSink iVideoSink, int i) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setLocalVideoSink(streamIndex, iVideoSink, i);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoSink(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, RemoteVideoSinkConfig remoteVideoSinkConfig) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.setRemoteVideoSink(remoteStreamKey, iVideoSink, remoteVideoSinkConfig);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateRemoteStreamVideoCanvas(RemoteStreamKey remoteStreamKey, int i, int i2) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.updateRemoteStreamVideoCanvas(remoteStreamKey, i, i2);
        }
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startNetworkDetection(boolean z, int i, boolean z2, int i2) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.startNetworkDetection(z, i, z2, i2);
        }
        return -1;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int sendSEIMessage(StreamIndex streamIndex, byte[] bArr, int i, SEICountPerFrame sEICountPerFrame) {
        RTCEngineEx rTCEngineEx;
        if (this.LIZ && (rTCEngineEx = LIZIZ) != null) {
            return rTCEngineEx.sendSEIMessage(streamIndex, bArr, i, sEICountPerFrame);
        }
        return 0;
    }
}
