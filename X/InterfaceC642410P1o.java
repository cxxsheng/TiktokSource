package X;

import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusVideoSinkManager;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.NetworkTimeInfo;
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
import org.json.JSONObject;

/* renamed from: X.0P1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC642410P1o {
    int LIZ(JSONObject jSONObject);

    int LIZIZ(RemoteStreamKey remoteStreamKey, AudioAlignmentMode audioAlignmentMode);

    int LIZJ(StreamIndex streamIndex, VideoSourceType videoSourceType);

    void LIZLLL(AudioPropertiesConfig audioPropertiesConfig);

    int LJ(VideoDenoiseMode videoDenoiseMode);

    int LJFF(RemoteStreamKey remoteStreamKey, int i);

    int LJI(String str);

    int LJII(AudioFrameCallbackMethod audioFrameCallbackMethod, AudioFormat audioFormat);

    int LJIIIIZZ(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig);

    int LJIIIZ(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig);

    IWTNStream LJIIJ();

    int LJIIJJI(AudioScenarioType audioScenarioType);

    int LJIIL(String str, MixedStreamPushTargetType mixedStreamPushTargetType);

    int LJIILIIL(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig);

    int LJIILJJIL(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig);

    int LJIILL(AudioFrameCallbackMethod audioFrameCallbackMethod);

    int LJIILLIIL(C642370P1k c642370P1k);

    int LJIIZILJ(String str);

    int LJIJ(RemoteStreamKey remoteStreamKey, VideoSuperResolutionMode videoSuperResolutionMode);

    int LJIJI(VideoCaptureConfig videoCaptureConfig);

    int LJIJJ(AudioSourceType audioSourceType);

    int LJIJJLI(AudioRoute audioRoute);

    int LJIL(ChorusCacheSyncConfig chorusCacheSyncConfig, ChorusVideoSinkManager chorusVideoSinkManager);

    int LJJ(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, RemoteVideoSinkConfig remoteVideoSinkConfig);

    int LJJI(C642240P0x c642240P0x);

    int LJJIFFI(VideoFrameData videoFrameData);

    int LJJII(StreamIndex streamIndex, byte[] bArr, SEICountPerFrame sEICountPerFrame);

    int LJJIII(VideoEncoderConfig videoEncoderConfig, String str);

    int LJJIIJ(StreamIndex streamIndex, AudioContentTypeConfig audioContentTypeConfig);

    void LJJLJ(StreamIndex streamIndex, AudioEncodeConfig audioEncodeConfig);

    int LJJZ();

    int LJLIIL(byte[] bArr, StreamSycnInfoConfig streamSycnInfoConfig);

    int LJLIL(int i);

    int LJLILLLLZI(int i);

    int LJLJJI(int i);

    int LJLJJL(float f);

    int LLF(int i);

    NetworkTimeInfo LLIIIZ();

    void destroy();

    int setAudioRenderType(AudioRenderType audioRenderType);

    int setCellularEnhancement(MediaTypeEnhancementConfig mediaTypeEnhancementConfig);

    int startAudioCapture();

    int stopAudioCapture();

    int stopNetworkDetection();
}
