package X;

import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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
import com.ss.bytertc.engine.type.LocalAudioStats;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.LocalVideoStats;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RtcUser;
import com.ss.bytertc.engine.type.VideoDeviceType;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817860xIT implements InterfaceC1823600xRj, InterfaceC1813980xCD {
    public long a;
    public final C1818600xJf b = new C1818600xJf();
    public final C1818610xJg c = new C1818610xJg();
    public final C1818940xKD d = new C1818940xKD();
    public final C1818950xKE e = new C1818950xKE();
    public final C1818580xJd f = new C1818580xJd();
    public final C1818590xJe g = new C1818590xJe();

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJLJ() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLJLLL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLL(String uid, C1822660xQD coreUser, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(coreUser, "coreUser");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLILLLL(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLLL(String str, String str2) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLLLLL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLZ(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZ(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZI() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLD(AudioDeviceType audioDeviceType, int i) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLF(boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFF(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFFF(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFII(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLFZ(String str, VideoDeviceType videoDeviceType, int i, int i2) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLI(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIFFJFJJ(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIII(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIZ(String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIJI(RtcUser rtcUser, FirstFramePlayState firstFramePlayState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIILII(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIILZL(RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIL(Boolean bool, Integer num, String str) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILII(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILIL() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLIZIL(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLJJLI(String str, boolean z) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILZ(String str, MediaStreamType mediaStreamType) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void onConnectionInterrupted() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void onConnectionLost() {
    }

    @Override // X.InterfaceC1823600xRj
    public final void onConnectionStateChanged(int i, int i2) {
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJZL(RemoteStreamStats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIJLIL(LocalStreamStats stats) {
        LocalVideoStats localVideoStats;
        LocalVideoStats localVideoStats2;
        LocalAudioStats localAudioStats;
        Intrinsics.checkNotNullParameter(stats, "stats");
        XRLiveCoreController.a.getClass();
        XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
        if (xrRoomInfo == null) {
            return;
        }
        long j = this.a;
        this.a = 1 + j;
        if (j < 2) {
            return;
        }
        C1818600xJf c1818600xJf = this.b;
        c1818600xJf.getClass();
        if (c1818600xJf.LIZ) {
            if (!xrRoomInfo.LJJ() && !xrRoomInfo.LJJIIZI() && (localAudioStats = stats.audioStats) != null && localAudioStats.sendKBitrate > 0.0f) {
                long j2 = c1818600xJf.LIZIZ;
                if (j2 > 0) {
                    if (j - j2 > c1818600xJf.LIZJ) {
                        c1818600xJf.LIZ = false;
                        c1818600xJf.LIZIZ = 0L;
                        C1819650xLM.LIZIZ("illegal_push_audio", xrRoomInfo);
                    }
                } else {
                    c1818600xJf.LIZIZ = j;
                }
            } else {
                c1818600xJf.LIZIZ = 0L;
            }
        }
        C1818610xJg c1818610xJg = this.c;
        c1818610xJg.getClass();
        if (c1818610xJg.LIZ) {
            if (!xrRoomInfo.LJJ() && !xrRoomInfo.LJJIIZI() && (localVideoStats2 = stats.videoStats) != null && localVideoStats2.sentKBitrate > 0.0f) {
                long j3 = c1818610xJg.LIZIZ;
                if (j3 > 0) {
                    if (j - j3 > c1818610xJg.LIZJ) {
                        c1818610xJg.LIZ = false;
                        c1818610xJg.LIZIZ = 0L;
                        C1819650xLM.LIZIZ("illegal_push_video", xrRoomInfo);
                    }
                } else {
                    c1818610xJg.LIZIZ = j;
                }
            } else {
                c1818610xJg.LIZIZ = 0L;
            }
        }
        C1818590xJe c1818590xJe = this.g;
        c1818590xJe.getClass();
        if (c1818590xJe.LIZ) {
            if (!xrRoomInfo.LJIIIZ().LIZLLL() && (localVideoStats = stats.videoStats) != null && localVideoStats.sentKBitrate > 0.0f) {
                long j4 = c1818590xJe.LIZIZ;
                if (j4 > 0) {
                    if (j - j4 > c1818590xJe.LIZJ) {
                        c1818590xJe.LIZ = false;
                        c1818590xJe.LIZIZ = 0L;
                        C1819650xLM.LIZIZ("illegal_capture_video_2", xrRoomInfo);
                    }
                } else {
                    c1818590xJe.LIZIZ = j;
                }
            } else {
                c1818590xJe.LIZIZ = 0L;
            }
        }
        C1818580xJd c1818580xJd = this.f;
        c1818580xJd.getClass();
        if (c1818580xJd.LIZ) {
            if (xrRoomInfo.LJIIIZ().LJ()) {
                c1818580xJd.LIZIZ = 0L;
                return;
            }
            LocalAudioStats localAudioStats2 = stats.audioStats;
            if (localAudioStats2 != null && localAudioStats2.sendKBitrate > 0.0f) {
                long j5 = c1818580xJd.LIZIZ;
                if (j5 > 0) {
                    if (j - j5 <= c1818580xJd.LIZJ) {
                        return;
                    }
                    c1818580xJd.LIZ = false;
                    c1818580xJd.LIZIZ = 0L;
                    C1819650xLM.LIZIZ("illegal_capture_audio_2", xrRoomInfo);
                    return;
                }
                c1818580xJd.LIZIZ = j;
                return;
            }
            c1818580xJd.LIZIZ = 0L;
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIL(String str, C1822660xQD c1822660xQD) {
        C1818280xJ9.LIZIZ(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILLL(String str, C1822660xQD c1822660xQD) {
        C1818280xJ9.LJ(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLJ(String str, MuteState muteState) {
        Intrinsics.checkNotNullParameter(muteState, "muteState");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLII(String str, MuteState muteState) {
        Intrinsics.checkNotNullParameter(muteState, "muteState");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIJ(RemoteAudioPropertiesInfo[] speakers, int i) {
        Intrinsics.checkNotNullParameter(speakers, "speakers");
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLL(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
        C1818940xKD c1818940xKD = this.d;
        c1818940xKD.getClass();
        if (localAudioStreamState == LocalAudioStreamState.LOCAL_AUDIO_STREAM_STATE_RECORDING && c1818940xKD.LIZ) {
            c1818940xKD.LIZ = false;
            XQContext.INSTANCE.getMainHandler().post(new Runnable() { // from class: X.0xCz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    XRLiveCoreController.a.getClass();
                    XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
                    if (xrRoomInfo != null && !xrRoomInfo.LJIIIZ().LJ()) {
                        C1819650xLM.LIZIZ("illegal_capture_audio", xrRoomInfo);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIIILZ(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
        C1818950xKE c1818950xKE = this.e;
        c1818950xKE.getClass();
        if (localVideoStreamState == LocalVideoStreamState.LOCAL_VIDEO_STREAM_STATE_RECORDING && c1818950xKE.LIZ) {
            c1818950xKE.LIZ = false;
            XQContext.INSTANCE.getMainHandler().post(new Runnable() { // from class: X.0xD0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    XRLiveCoreController.a.getClass();
                    XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
                    if (xrRoomInfo != null && !xrRoomInfo.LJIIIZ().LIZLLL()) {
                        C1819650xLM.LIZIZ("illegal_capture_video", xrRoomInfo);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LJLLI(String str, C1822660xQD c1822660xQD, RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        C1818280xJ9.LIZJ(str, c1822660xQD);
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLIIZ(int i, int i2, String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(final XrRoomInfo roomInfo, RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (C1813860xC1.LIZ[toState.ordinal()] == 1) {
            if (!roomInfo.LJJIFFI() && roomInfo.LIZ != RoomRole.JOINER) {
                return;
            }
            XQContext.INSTANCE.getMainHandler().postDelayed(new Runnable() { // from class: X.0xCy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1814490xD2 c1814490xD2;
                    String strLJIIZILJ = roomInfo.LJIIZILJ();
                    if (strLJIIZILJ != null && (c1814490xD2 = (C1814490xD2) ((LinkedHashMap) C1814480xD1.LIZIZ).get(strLJIIZILJ)) != null) {
                        c1814490xD2.LIZ(roomInfo, true);
                    }
                    if (!roomInfo.LJI.getHasClickAccept()) {
                        C1819650xLM.LIZIZ("no_accept_on_the_call_2", roomInfo);
                    }
                }
            }, 500L);
            return;
        }
        RoomState.Companion.getClass();
        if (C1814930xDk.LIZIZ(toState)) {
            String strLJIIZILJ = roomInfo.LJIIZILJ();
            if (strLJIIZILJ != null) {
                C1814480xD1.LIZIZ.remove(strLJIIZILJ);
            }
            roomInfo.LJJJJJ(this);
        }
    }

    @Override // X.InterfaceC1823600xRj
    public final void LLILL(int i, int i2, long j, String str, Object... objArr) {
        C1818280xJ9.LIZ(str, objArr);
    }
}
