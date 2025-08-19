package X;

import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.MuteState;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioState;
import com.ss.bytertc.engine.data.RemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RtcUser;
import com.ss.bytertc.engine.type.VideoDeviceType;

/* renamed from: X.0xRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1823600xRj {
    void LJLJL();

    void LJLJLJ();

    void LJLJLLL();

    void LJLL(String str, C1822660xQD c1822660xQD, String str2);

    void LJLLI(String str, C1822660xQD c1822660xQD, RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo);

    void LJLLILLLL(String str);

    void LJLLJ(String str, MuteState muteState);

    void LJLLL(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError);

    void LJLLLL(String str, String str2);

    void LJLLLLLL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState);

    void LJLZ(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason);

    void LJZ(String str);

    void LJZI();

    void LJZL(RemoteStreamStats remoteStreamStats);

    void LL();

    void LLD(AudioDeviceType audioDeviceType, int i);

    void LLF(boolean z);

    void LLFF(RtcUser rtcUser, FirstFramePlayState firstFramePlayState);

    void LLFFF(String str, boolean z);

    void LLFII(String str, boolean z);

    void LLFZ(String str, VideoDeviceType videoDeviceType, int i, int i2);

    void LLI(String str);

    void LLIFFJFJJ(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason);

    void LLII(String str, MuteState muteState);

    void LLIIII(String str);

    void LLIIIILZ(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError);

    void LLIIIJ(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr, int i);

    void LLIIIL();

    void LLIIIZ(String str);

    void LLIIJI(RtcUser rtcUser, FirstFramePlayState firstFramePlayState);

    void LLIIJLIL(LocalStreamStats localStreamStats);

    void LLIIL(String str, C1822660xQD c1822660xQD);

    void LLIILII(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr);

    void LLIILZL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState);

    void LLIIZ(int i, int i2, String str, boolean z);

    void LLIL(Boolean bool, Integer num, String str);

    void LLILII(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo);

    void LLILIL();

    void LLILL(int i, int i2, long j, String str, Object... objArr);

    void LLILLIZIL(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo);

    void LLILLJJLI(String str, boolean z);

    void LLILLL(String str, C1822660xQD c1822660xQD);

    void LLILZ(String str, MediaStreamType mediaStreamType);

    void onConnectionInterrupted();

    void onConnectionLost();

    void onConnectionStateChanged(int i, int i2);
}
