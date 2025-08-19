package X;

import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import com.ss.bytertc.engine.data.ForwardStreamInfo;
import com.ss.bytertc.engine.data.RemoteVideoConfig;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.type.SubtitleConfig;
import java.util.List;

/* renamed from: X.0P20, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0P20 {
    long LIZ(String str);

    long LIZIZ(String str, String str2, MessageConfig messageConfig);

    void LIZJ(StreamIndex streamIndex, MediaStreamType mediaStreamType);

    void LIZLLL(StreamIndex streamIndex, MediaStreamType mediaStreamType);

    void LJ(String str, StreamIndex streamIndex, MediaStreamType mediaStreamType);

    ISpatialAudio LJFF();

    int LJI();

    int LJII(boolean z);

    int LJIIIIZZ(boolean z);

    int LJIIIZ();

    int LJIIJ();

    int LJIIJJI(String str, StreamIndex streamIndex, RemoteVideoConfig remoteVideoConfig);

    int LJIIL(String str, UserInfo userInfo, boolean z, RTCRoomConfig rTCRoomConfig);

    void LJIILIIL(String str, StreamIndex streamIndex, MediaStreamType mediaStreamType);

    int LJIILJJIL();

    int LJJLIIIJJIZ();

    int LJJLIL(SubtitleConfig subtitleConfig);

    int LJLJLLL();

    int LJLLL(List<? extends ForwardStreamInfo> list, String str);

    int LLFZ();

    int LLIIIJ(List<? extends ForwardStreamInfo> list, String str);

    int LLILIL();

    void destroy();

    String getRoomId();

    int leaveRoom();

    int setUserVisibility(boolean z);
}
