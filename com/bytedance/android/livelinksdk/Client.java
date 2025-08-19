package com.bytedance.android.livelinksdk;

import X.AbstractC641380Oyz;
import X.C0CCD;
import X.C0P0R;
import X.C640750Oxy;
import X.C641020OyP;
import X.C641780Ozd;
import X.C641840Ozj;
import X.C641890Ozo;
import X.C641940Ozt;
import X.C641990Ozy;
import X.C643370P5g;
import X.C644630PAc;
import X.InterfaceC316300CLh;
import X.InterfaceC640360OxL;
import X.InterfaceC644820PAv;
import android.graphics.Bitmap;
import android.opengl.EGLContext;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.NetworkTimeInfo;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.audio.ISimilaritySingScoringManager;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.live.ChorusCacheSyncMode;
import com.ss.bytertc.engine.type.SubtitleConfig;
import com.ss.bytertc.engine.video.IVideoSink;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public interface Client {

    public enum ChorusRole {
        UNKNOWN,
        LEADER_SINGER,
        VICE_SINGER,
        CHORUS_AUDIENCE,
        SILENT_VICE_SINGER
    }

    public enum ChorusSpatialAudioLayout {
        HORIZONTAL_LAYOUT,
        RING_LAYOUT
    }

    public enum FrameType {
        DEFAULT_OCCUPY,
        METADATA,
        SEI,
        METADATA_SEI
    }

    public enum PerformanceProfile {
        PERFORMANCE_PROFILE_LOW,
        PERFORMANCE_PROFILE_MID,
        PERFORMANCE_PROFILE_HIGH
    }

    public static class RTCWaterMarkRegion {
        public float LIZ;
        public float LIZIZ;
        public float LIZJ;
        public float LIZLLL;
        public int LJ;
        public final float LJFF;
        public final TranscoderImageRenderMode LJI;
        public Bitmap LJII;

        public enum TranscoderImageRenderMode {
            RENDER_UNKNOWN(0),
            RENDER_HIDDEN(1),
            RENDER_FIT(2),
            RENDER_ADAPTIVE(3);

            public int renderMode;

            public int getValue() {
                return this.renderMode;
            }

            TranscoderImageRenderMode(int i) {
                this.renderMode = i;
            }
        }

        public RTCWaterMarkRegion() {
            this.LJFF = 1.0f;
            TranscoderImageRenderMode transcoderImageRenderMode = TranscoderImageRenderMode.RENDER_FIT;
            this.LJI = transcoderImageRenderMode;
            this.LJFF = 1.0f;
            this.LJI = transcoderImageRenderMode;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RTCWaterMarkRegion{x=");
            sb.append(this.LIZ);
            sb.append(", y=");
            sb.append(this.LIZIZ);
            sb.append(", w=");
            sb.append(this.LIZJ);
            sb.append(", h=");
            sb.append(this.LIZLLL);
            sb.append(", zOrder=");
            sb.append(this.LJ);
            sb.append(", alpha=");
            sb.append(this.LJFF);
            sb.append(", renderMode=");
            sb.append(this.LJI);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public enum RtcBusinessType {
        UNKNOWN,
        PK_CLOUD_GAME,
        REAL_TIME_CHORUS,
        GAME_BARRAGE_LINKER
    }

    void LIZ(String str);

    int LIZIZ(String str);

    void LIZJ(boolean z);

    void LIZLLL();

    void LJFF();

    int LJI(String str);

    void LJII(boolean z);

    void LJIIIIZZ(String str);

    void LJIIIZ(String str, boolean z, String str2);

    void LJIIJ(Config.InteractMode interactMode);

    void LJIIJJI(String str);

    void LJJLIIIJILLIZJL();

    void LJJLIIIJJI(String str, boolean z);

    void LJJLIIIJJIZ();

    int LJJLIIIJL(String str);

    int LJJLIIIJLJLI();

    int LJJLIIIJLLLLLLLZ();

    void LJJLIIJ();

    int LJJLIL(SubtitleConfig subtitleConfig);

    void LJJLJ(StreamIndex streamIndex, AudioEncodeConfig audioEncodeConfig);

    boolean LJJLL();

    int LJJZ();

    boolean LJJZZI();

    void LJLI(boolean z);

    void LJLIIIL();

    void LJLIIL(byte[] bArr, StreamSycnInfoConfig streamSycnInfoConfig);

    void LJLIL(int i);

    void LJLILLLLZI(int i);

    void LJLJI(String str, int i, String str2);

    int LJLJJI(int i);

    int LJLJJL(float f);

    void LJLJLJ(boolean z, String str);

    int LJLJLLL();

    void LJLL();

    void LJLLI(boolean z);

    int LJLLILLLL();

    void LJLLJ();

    int LJLLL(List<C641940Ozt> list, String str);

    void LJLLLL(String str, AudioAlignmentMode audioAlignmentMode);

    void LJLZ(boolean z);

    int LJZ(ChorusCacheSyncMode chorusCacheSyncMode);

    boolean LJZI();

    void LJZL();

    void LL(String str, boolean z);

    void LLD();

    void LLF(int i);

    void LLFF(boolean z);

    void LLFFF(String str, String str2);

    void LLFII(List<String> list);

    void LLFZ();

    C641990Ozy LLI();

    void LLIFFJFJJ(String str, String str2);

    void LLII(boolean z);

    void LLIIIILZ(boolean z);

    int LLIIIJ(List<C641940Ozt> list, String str);

    void LLIIIL();

    NetworkTimeInfo LLIIIZ();

    void LLIIJI(boolean z, String str);

    void LLIIJLIL(String str, String str2);

    void LLIIL(boolean z);

    void LLIILII(String str, String str2);

    void LLIILZL();

    void LLIIZ(String str, boolean z);

    int LLIL(boolean z, boolean z2);

    int LLILII(String str, VideoCanvas videoCanvas);

    void LLILIL();

    void LLILL(int i, int i2, int i3, int i4);

    void LLILLIZIL();

    void LLILLJJLI(boolean z, String str);

    void LLILLL(boolean z);

    void LLILZ(boolean z);

    void LLILZIL(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener);

    void LLILZLL(AudioContentTypeConfig audioContentTypeConfig);

    void LLIZ();

    void LLIZLLLIL(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener);

    void LLJ(String str, InterfaceC640360OxL interfaceC640360OxL);

    void LLJI(boolean z);

    void LLJIJIL(ChorusSpatialAudioLayout chorusSpatialAudioLayout, int i);

    void LLJILJIL(boolean z);

    void LLJILJILJ(String str, String str2, boolean z);

    void LLJILLL(String str, IVideoSink iVideoSink, VideoPixelFormat videoPixelFormat);

    void LLJJ(boolean z);

    void LLJJI(AbstractC641380Oyz abstractC641380Oyz);

    void LLJJIII(Map<String, Integer> map);

    void LLJJIJI(String str);

    int LLJJIJIIJIL(C641840Ozj c641840Ozj);

    void LLJJIJIL(JSONObject jSONObject, FrameType frameType);

    void LLJJJ(EGLContext eGLContext, int i, boolean z, float[] fArr, int i2, int i3, long j, Object... objArr);

    void LLJJJIL(RTCRoomConfig rTCRoomConfig, C641780Ozd c641780Ozd, C644630PAc c644630PAc, C643370P5g c643370P5g, RtcBusinessType rtcBusinessType, boolean z);

    int LLJJJJ(List<C641940Ozt> list);

    InterfaceC644820PAv LLJJJJJIL();

    ISimilaritySingScoringManager LLJJJJLIIL();

    void LLJJL(boolean z);

    int LLJJLIIIJLLLLLLLZ(String str, RTCWaterMarkRegion rTCWaterMarkRegion, long j);

    void LLJL(AudioFrameCallbackType audioFrameCallbackType, int i, C0P0R c0p0r);

    void LLJLIL(String str, C0CCD c0ccd, int i);

    void LLJLILLLLZIIL(boolean z, boolean z2, boolean z3, boolean z4, boolean z5);

    void LLJLL(ChorusRole chorusRole, Boolean bool);

    int LLJLLIL(String str, C641840Ozj c641840Ozj);

    void LLJLLL(ByteBuffer byteBuffer, long j, Object... objArr);

    void LLJZ(InterfaceC316300CLh interfaceC316300CLh);

    void LLJZIJLIL(String str, C0CCD c0ccd);

    RTCRoomEx LLL();

    void LLLF(Boolean bool, String str);

    void LLLFF(boolean z);

    void LLLFFI(String str, StreamIndex streamIndex, int i, int i2, int i3);

    void LLLFZ(Config.MixStreamType mixStreamType);

    void LLLI(boolean z);

    int LLLII(boolean z);

    int LLLIIII(List<C641940Ozt> list);

    void LLLIIIIL(C640750Oxy c640750Oxy);

    void LLLIIIL(boolean z);

    int LLLIIL(C641890Ozo c641890Ozo, VideoSuperResolutionMode videoSuperResolutionMode);

    int LLLIILIL(Config.ChorusCharacter chorusCharacter, String str);

    void LLLIL(String str);

    void LLLILZ(JSONObject jSONObject);

    void LLLILZJ(boolean z);

    void disableRemoteOrientation();

    void dispose();

    C641020OyP getConfig();

    JSONObject getDebugInfo();

    RTCEngine getRtcEngine();

    RTCRoom getRtcRoom();

    String getRtcRoomId();

    void pause();

    int removeRemotePosition(String str);

    void resume();

    void sendSdkControlMsg(String str);

    void setAudioScenario(int i);

    void setRemoteAudioPlaybackVolume(String str, int i);

    void setRuntimeParameters(String str);

    void setUserVisibility(boolean z);

    void start();

    void stop();

    void stop(boolean z);

    int stopNetworkDetection();

    void updateSdkParams(String str);

    public enum AudioFrameCallbackType {
        AUDIO_FRAME_CALLBACK_RECORD(0),
        AUDIO_FRAME_CALLBACK_PLAYBACK(1),
        AUDIO_FRAME_CALLBACK_MIXED(2),
        AUDIO_FRAME_CALLBACK_REMOTE_USER(3),
        AUDIO_FRAME_CALLBACK_CAPTURE_MIXED(5);

        public int value;

        public int value() {
            return this.value;
        }

        public static AudioFrameCallbackType fromId(int i) {
            for (AudioFrameCallbackType audioFrameCallbackType : values()) {
                if (audioFrameCallbackType.value() == i) {
                    return audioFrameCallbackType;
                }
            }
            return null;
        }

        AudioFrameCallbackType(int i) {
            this.value = i;
        }
    }

    public enum RTCStreamIndex {
        STREAM_INDEX_MAIN(0),
        STREAM_INDEX_SCREEN(1);

        public int value;

        public int value() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            if (this == STREAM_INDEX_MAIN) {
                return "kStreamIndexMain";
            }
            return "kStreamIndexScreen";
        }

        RTCStreamIndex(int i) {
            this.value = i;
        }
    }
}
