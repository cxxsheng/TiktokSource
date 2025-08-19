package X;

import com.bytedance.live.livelink.kmp.api.core.audio.AudioMode;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.AudioFrameCallbackMethod;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import java.util.Map;

/* renamed from: X.0P1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC642480P1v {
    String LIZ();

    void LIZIZ(RemoteStreamKey remoteStreamKey, AudioAlignmentMode audioAlignmentMode);

    void LIZJ(boolean z);

    void LIZLLL(String str, StreamIndex streamIndex, String str2, int i);

    void LJ(String str, boolean z);

    void LJFF(AudioMode audioMode);

    void LJI(String str, String str2, boolean z);

    void LJII(String str, StreamIndex streamIndex, String str2, boolean z, String str3);

    void LJIIIIZZ(String str, StreamIndex streamIndex, Map<String, Integer> map);

    void LJIIIZ(String str, StreamIndex streamIndex, AudioContentTypeConfig audioContentTypeConfig);

    void LJIIJ(StreamIndex streamIndex, String str);

    void LJIIJJI(String str);

    boolean LJIIL(String str);

    void LJIILIIL(int i);

    void LJIILJJIL();

    void LJIILL(AudioFrameCallbackMethod audioFrameCallbackMethod, AudioSampleRate audioSampleRate, AudioChannel audioChannel, Object obj);

    void LJJLIIJ();

    void LJJLJ(StreamIndex streamIndex, AudioEncodeConfig audioEncodeConfig);

    boolean LJJZZI();

    void LJLIIIL();

    void LJLIL(int i);

    void LJLILLLLZI(int i);

    void LJLLI(boolean z);

    void LLD();

    void LLFF(boolean z);

    void LLIIIL();

    void LLIILII(String str, String str2);

    void LLIIZ(String str, boolean z);

    void setAudioScenario(int i);

    void start(boolean z);

    void stop();
}
