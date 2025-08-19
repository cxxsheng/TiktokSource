package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livelinksdk.statistic.RemoteUserStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.core.IAudioDeviceControl;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AVSyncState;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.ForwardStreamEventInfo;
import com.ss.bytertc.engine.data.ForwardStreamStateInfo;
import com.ss.bytertc.engine.data.PublishState;
import com.ss.bytertc.engine.data.PublishStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.LocalAudioStats;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.SetRoomExtraInfoResult;
import com.ss.bytertc.engine.type.SubtitleErrorCode;
import com.ss.bytertc.engine.type.SubtitleMessage;
import com.ss.bytertc.engine.type.SubtitleState;
import com.ss.bytertc.engine.type.UserVisibilityChangeError;
import com.ss.bytertc.engine.utils.AudioFrame;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C641110OyY extends IRTCRoomEventHandler {
    public final /* synthetic */ C641090OyW LIZ;

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAVSyncStateChange(AVSyncState aVSyncState) {
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onAudioStreamBanned(String str, boolean z) {
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onPublishPrivilegeTokenWillExpire() {
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomExtraInfoUpdate(String str, String str2, String str3, long j) {
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSetRoomExtraInfoResult(long j, SetRoomExtraInfoResult setRoomExtraInfoResult) {
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSubscribePrivilegeTokenWillExpire() {
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onTokenWillExpire() {
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserVisibilityChanged(boolean z, UserVisibilityChangeError userVisibilityChangeError) {
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onVideoStreamBanned(String str, boolean z) {
    }

    public C641110OyY(C641090OyW c641090OyW) {
        this.LIZ = c641090OyW;
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSubtitleMessageReceived(SubtitleMessage[] subtitleMessageArr) {
        C641090OyW c641090OyW = this.LIZ;
        C640450OxU c640450OxU = c641090OyW.LJLLLL;
        if (c640450OxU != null) {
            c640450OxU.LJJLJLI(c641090OyW, 602, 0L, subtitleMessageArr);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public void onForwardStreamEvent(ForwardStreamEventInfo[] forwardStreamEventInfoArr) {
        AVLog.debugTrace(new Object[0]);
        this.LIZ.LJLLLLLL.onForwardStreamEvent(forwardStreamEventInfoArr);
        C640450OxU c640450OxU = this.LIZ.LJLLLL;
        if (c640450OxU != null) {
            for (ForwardStreamEventInfo forwardStreamEventInfo : forwardStreamEventInfoArr) {
                c640450OxU.LJJLJLI(this.LIZ, 304, 0L, forwardStreamEventInfo.event, forwardStreamEventInfo.roomId);
            }
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onForwardStreamStateChanged(ForwardStreamStateInfo[] forwardStreamStateInfoArr) {
        AVLog.debugTrace(new Object[0]);
        this.LIZ.LJLLLLLL.getClass();
        C640450OxU c640450OxU = this.LIZ.LJLLLL;
        if (c640450OxU != null) {
            for (ForwardStreamStateInfo forwardStreamStateInfo : forwardStreamStateInfoArr) {
                int i = C642300P1d.LIZIZ[forwardStreamStateInfo.state.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            c640450OxU.LJJLJLI(this.LIZ, 303, 0L, forwardStreamStateInfo.error, forwardStreamStateInfo.roomId);
                        }
                    } else {
                        c640450OxU.LJJLJLI(this.LIZ, 302, 0L, forwardStreamStateInfo.error, forwardStreamStateInfo.roomId);
                    }
                } else {
                    c640450OxU.LJJLJLI(this.LIZ, 301, 0L, forwardStreamStateInfo.error, forwardStreamStateInfo.roomId);
                }
            }
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRemoteStreamStats(RemoteStreamStats remoteStreamStats) {
        this.LIZ.LJLLLLLL.getClass();
        RemoteUserStatistics remoteUserStatistics = this.LIZ.LJIIIIZZ.LIZIZ;
        if (remoteUserStatistics != null) {
            remoteUserStatistics.onRemoteVideoStats(remoteStreamStats);
        }
        RemoteUserStatistics remoteUserStatistics2 = this.LIZ.LJIIIIZZ.LIZIZ;
        if (remoteUserStatistics2 != null) {
            remoteUserStatistics2.onRemoteAudioStats(remoteStreamStats);
        }
        C641090OyW c641090OyW = this.LIZ;
        InterfaceC640760Oxz interfaceC640760Oxz = c641090OyW.LJJIL;
        if (interfaceC640760Oxz != null) {
            ((C640750Oxy) interfaceC640760Oxz).LIZ(c641090OyW, c641090OyW.LJJJJZI, 12, remoteStreamStats.uid, Integer.valueOf(remoteStreamStats.txQuality), Integer.valueOf(remoteStreamStats.rxQuality));
        }
        C641090OyW c641090OyW2 = this.LIZ;
        c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 12, 0L, remoteStreamStats.uid, Integer.valueOf(remoteStreamStats.txQuality), Integer.valueOf(remoteStreamStats.rxQuality));
        C641090OyW c641090OyW3 = this.LIZ;
        c641090OyW3.LJLLLL.LJJLJLI(c641090OyW3, 1, remoteStreamStats.audioStats.jitterBufferDelay, new Object[0]);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomStats(RTCRoomStats rTCRoomStats) {
        AVLog.debugTrace(new Object[0]);
        this.LIZ.LJLLLLLL.getClass();
        C641280Oyp c641280Oyp = this.LIZ.LJIIIIZZ.LIZ;
        if (c641280Oyp != null) {
            synchronized (c641280Oyp) {
                float f = rTCRoomStats.txAudioKBitRate;
                float f2 = c641280Oyp.LIZJ;
                int i = c641280Oyp.LIZIZ;
                float f3 = i;
                int i2 = i + 1;
                float f4 = i2;
                c641280Oyp.LIZJ = (f + (f2 * f3)) / f4;
                c641280Oyp.LIZLLL = (rTCRoomStats.rxAudioKBitRate + (c641280Oyp.LIZLLL * f3)) / f4;
                c641280Oyp.LJ = (rTCRoomStats.txVideoKBitRate + (c641280Oyp.LJ * f3)) / f4;
                c641280Oyp.LJFF = (rTCRoomStats.rxVideoKBitRate + (c641280Oyp.LJFF * f3)) / f4;
                c641280Oyp.LJI = rTCRoomStats.users;
                c641280Oyp.LIZIZ = i2;
            }
        }
        C641090OyW c641090OyW = this.LIZ;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 2, rTCRoomStats.txVideoKBitRate, Integer.valueOf(rTCRoomStats.txAudioKBitRate));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserJoined(final UserInfo userInfo) {
        AVLog.debugTrace(userInfo.getUid());
        this.LIZ.LJLLLLLL.LJFF(userInfo);
        if (userInfo.getUid().equals(this.LIZ.LJJJJZI)) {
            AVLog.iow("ClientImpl", "Received my onUserJoined");
            return;
        }
        if (this.LIZ.LJIIIZ) {
            AVLog.logKibana(6, "ClientImpl", "client has been disposed,should not handle callback", null);
        }
        this.LIZ.LJII.LJIILL(userInfo.getUid(), true);
        C641220Oyj c641220Oyj = this.LIZ.LJIIIIZZ;
        String uid = userInfo.getUid();
        RemoteUserStatistics remoteUserStatistics = c641220Oyj.LIZIZ;
        if (remoteUserStatistics != null) {
            remoteUserStatistics.addUser(uid);
        }
        this.LIZ.LJJII(userInfo.getUid(), true);
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OxO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C640280OxD c640280OxD;
                C639910Owc c639910Owc;
                C641090OyW c641090OyW = this.b.LIZ;
                if (c641090OyW.LJIIJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("already stop, not deal with userjoin message[");
                    sb.append(this);
                    sb.append("]");
                    AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                    return;
                }
                if (c641090OyW.LJIIZILJ != null) {
                    try {
                        C640320OxH c640320OxH = new C640320OxH(userInfo.getUid());
                        C641090OyW c641090OyW2 = this.b.LIZ;
                        c640320OxH.LIZJ = c641090OyW2.LJIIZILJ;
                        c640320OxH.LIZIZ = c641090OyW2.LIZIZ;
                        c640320OxH.LJIIIZ = c641090OyW2.LJIIIIZZ;
                        C641020OyP c641020OyP = c641090OyW2.LJIIJJI;
                        c640320OxH.LJII = c641020OyP.LJJLIIIJJI;
                        c640320OxH.LIZLLL = c641020OyP.LJJIZ;
                        c640320OxH.LJI = c641020OyP.LJIIL;
                        c640320OxH.LJFF = c641090OyW2.LJJJI;
                        c640320OxH.LJIIJ = c641090OyW2.LL;
                        c640320OxH.LJ = c641090OyW2.LJII;
                        c640320OxH.LJIIIIZZ = C640690Oxs.LIZJ();
                        C641090OyW c641090OyW3 = this.b.LIZ;
                        c640320OxH.LJIIJJI = c641090OyW3.LJJJJLL;
                        c640320OxH.LJIIL = c641090OyW3.LJIIJJI;
                        c640280OxD = new C640280OxD(new C640310OxG(c640320OxH));
                        AVLog.ioi("ClientImpl", "setupRemoteVideoRender after receive onUserJoined");
                        c640280OxD.e = this.b.LIZ.LJIL;
                        RemoteStreamKey remoteStreamKey = new RemoteStreamKey(this.b.LIZ.LJJLIIIJJI, userInfo.getUid(), StreamIndex.STREAM_INDEX_MAIN);
                        AVLog.debugTrace(new Object[0]);
                        if (!c640280OxD.b) {
                            c640280OxD.a = true;
                            c640280OxD.d = true;
                            c640280OxD.r = true;
                        }
                        RemoteVideoSinkConfig remoteVideoSinkConfig = new RemoteVideoSinkConfig();
                        C641090OyW c641090OyW4 = this.b.LIZ;
                        remoteVideoSinkConfig.pixelFormat = c641090OyW4.LJJZ;
                        c641090OyW4.LIZJ.setRemoteVideoSink(remoteStreamKey, c640280OxD, remoteVideoSinkConfig);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$43$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        c640280OxD = null;
                    }
                    C641090OyW c641090OyW5 = this.b.LIZ;
                    if (!c641090OyW5.LJJJJLI && c640280OxD != null && ((c639910Owc = c640280OxD.g) == null || !c639910Owc.LJIIIIZZ)) {
                        c640280OxD.LIZIZ();
                        AVLog.ioe("ClientImpl", "View is null. Maybe received user join when releasing livecore.");
                        return;
                    }
                    synchronized (c641090OyW5.LJIJJ) {
                        if (this.b.LIZ.LJIJJ != null && userInfo.getUid() != null) {
                            if (c640280OxD != null) {
                                if (!((ConcurrentHashMap) this.b.LIZ.LJIJJ).containsKey(userInfo.getUid())) {
                                    ((ConcurrentHashMap) this.b.LIZ.LJIJJ).put(userInfo.getUid(), c640280OxD);
                                    boolean z = this.b.LIZ.LJIJJLI;
                                    c640280OxD.f = z;
                                    C639910Owc c639910Owc2 = c640280OxD.g;
                                    if (c639910Owc2 != null) {
                                        c639910Owc2.LJ(z);
                                    }
                                }
                                c640280OxD.LIZIZ();
                            }
                        } else if (c640280OxD != null) {
                            c640280OxD.LIZIZ();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Already received onUserJoined of ");
                        sb2.append(userInfo.getUid());
                        AVLog.ioe("ClientImpl", StringBuilderCache.release(sb2));
                        return;
                    }
                }
                this.b.LIZ.LJJIJIIJI(true, false);
                C641090OyW c641090OyW6 = this.b.LIZ;
                c641090OyW6.LJLLLL.LJJLJLI(c641090OyW6, 7, 0L, userInfo.getUid());
            }
        });
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onLocalStreamStats(LocalStreamStats localStreamStats) {
        this.LIZ.LJLLLLLL.getClass();
        C641220Oyj c641220Oyj = this.LIZ.LJIIIIZZ;
        int i = localStreamStats.txQuality;
        C641280Oyp c641280Oyp = c641220Oyj.LIZ;
        if (c641280Oyp != null) {
            synchronized (c641280Oyp) {
                c641280Oyp.LJIIJ = i;
            }
        }
        this.LIZ.LJIIIIZZ.LJ(localStreamStats.videoStats);
        this.LIZ.LJIIIIZZ.LIZJ();
        C641090OyW c641090OyW = this.LIZ;
        InterfaceC640760Oxz interfaceC640760Oxz = c641090OyW.LJJIL;
        LocalAudioStats localAudioStats = localStreamStats.audioStats;
        if (localAudioStats != null) {
            int i2 = localAudioStats.audioDeviceLoopDelay;
            InterfaceC316300CLh interfaceC316300CLh = c641090OyW.LJJJZ;
            if (interfaceC316300CLh != null) {
                interfaceC316300CLh.LJJLJLI(c641090OyW, 18, 0L, c641090OyW.LJJJJZI, Integer.valueOf(i2));
            }
        }
        if (interfaceC640760Oxz != null) {
            C641090OyW c641090OyW2 = this.LIZ;
            String str = c641090OyW2.LJJJJZI;
            ((C640750Oxy) interfaceC640760Oxz).LIZ(c641090OyW2, str, 12, str, Integer.valueOf(localStreamStats.txQuality), Integer.valueOf(localStreamStats.rxQuality));
        }
        C641090OyW c641090OyW3 = this.LIZ;
        c641090OyW3.LJLLLL.LJJLJLI(c641090OyW3, 12, 0L, c641090OyW3.LJJJJZI, Integer.valueOf(localStreamStats.txQuality), Integer.valueOf(localStreamStats.rxQuality));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onNetworkQuality(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
        C641090OyW c641090OyW = this.LIZ;
        C640450OxU c640450OxU = c641090OyW.LJLLLL;
        if (c640450OxU != null) {
            c640450OxU.LJJLJLI(c641090OyW, 26, 0L, networkQualityStats, networkQualityStatsArr);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
        this.LIZ.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.LIZ;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 21, 0L, str, byteBuffer);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomMessageReceived(String str, String str2) {
        AVLog.debugTrace(new Object[0]);
        this.LIZ.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.LIZ;
        C640450OxU c640450OxU = c641090OyW.LJLLLL;
        if (c640450OxU != null) {
            c640450OxU.LJJLJLI(c641090OyW, 204, 0L, str, str2, 0);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomMessageSendResult(long j, int i) {
        AVLog.debugTrace(new Object[0]);
        this.LIZ.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.LIZ;
        C640450OxU c640450OxU = c641090OyW.LJLLLL;
        if (c640450OxU != null) {
            c640450OxU.LJJLJLI(c641090OyW, 203, 0L, Long.valueOf(j), Integer.valueOf(i), 0);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onStreamPublishSuccess(String str, boolean z) {
        AVLog.debugTrace(new Object[0]);
        this.LIZ.LJLLLLLL.LJ();
        C641090OyW c641090OyW = this.LIZ;
        C640450OxU c640450OxU = c641090OyW.LJLLLL;
        if (c640450OxU != null) {
            c640450OxU.LJJLJLI(c641090OyW, 105, 0L, str, 0, 0);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserMessageReceived(String str, String str2) {
        AVLog.debugTrace(new Object[0]);
        this.LIZ.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.LIZ;
        C640450OxU c640450OxU = c641090OyW.LJLLLL;
        if (c640450OxU != null) {
            c640450OxU.LJJLJLI(c641090OyW, 202, 0L, str, str2, 0);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserMessageSendResult(long j, int i) {
        AVLog.debugTrace(new Object[0]);
        this.LIZ.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.LIZ;
        C640450OxU c640450OxU = c641090OyW.LJLLLL;
        if (c640450OxU != null) {
            c640450OxU.LJJLJLI(c641090OyW, 201, 0L, Long.valueOf(j), Integer.valueOf(i), 0);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserLeave(final String str, final int i) {
        AVLog.debugTrace(str, Integer.valueOf(i));
        this.LIZ.LJLLLLLL.LJI(str, i);
        if (str.equals(this.LIZ.LJJJJZI)) {
            AVLog.iow("ClientImpl", "Received my onUserOffline");
            return;
        }
        this.LIZ.LJII.LJIILL(str, false);
        RemoteUserStatistics remoteUserStatistics = this.LIZ.LJIIIIZZ.LIZIZ;
        if (remoteUserStatistics != null) {
            remoteUserStatistics.removeUser(str);
        }
        this.LIZ.LJJII(str, false);
        ((ConcurrentHashMap) this.LIZ.LJJIJ).remove(str);
        ((ConcurrentHashMap) this.LIZ.LJJIJIIJI).remove(str);
        if (((ConcurrentHashMap) this.LIZ.LJJIIJZLJL).containsKey(str)) {
            Long l = (Long) ((ConcurrentHashMap) this.LIZ.LJJIIJZLJL).get(str);
            if (l != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                if (jCurrentTimeMillis > 0) {
                    this.LIZ.LJJIIZ.addAndGet(jCurrentTimeMillis);
                }
            }
            ((ConcurrentHashMap) this.LIZ.LJJIIJZLJL).remove(str);
        }
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OxR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.c.LIZ;
                if (c641090OyW.LJIIZILJ != null) {
                    synchronized (c641090OyW.LJIJJ) {
                        C640280OxD c640280OxD = (C640280OxD) ((ConcurrentHashMap) this.c.LIZ.LJIJJ).remove(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remove sink uid:");
                        sb.append(str);
                        sb.append(",[");
                        sb.append(this);
                        sb.append("]");
                        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                        if (c640280OxD != null) {
                            c640280OxD.LIZIZ();
                        }
                    }
                }
                this.c.LIZ.LJJIJIIJI(true, false);
                C641090OyW c641090OyW2 = this.c.LIZ;
                c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 8, i, str);
            }
        });
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onSubtitleStateChanged(SubtitleState subtitleState, SubtitleErrorCode subtitleErrorCode, String str) {
        C641090OyW c641090OyW = this.LIZ;
        C640450OxU c640450OxU = c641090OyW.LJLLLL;
        if (c640450OxU != null) {
            c640450OxU.LJJLJLI(c641090OyW, 601, 0L, subtitleState, subtitleErrorCode, str);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserPublishStreamVideo(String str, String str2, boolean z) {
        if (z) {
            this.LIZ.LJLLLLLL.LJII(str2, MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO);
            C641090OyW c641090OyW = this.LIZ;
            c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 15, 0L, str2, Boolean.FALSE);
            this.LIZ.LJII.LJIIL(0, "onUserPublishStreamVideo", str2);
            this.LIZ.LJJIJIIJI(true, false);
            return;
        }
        C641090OyW c641090OyW2 = this.LIZ;
        c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 15, 0L, str2, Boolean.TRUE);
        this.LIZ.LJII.LJIIL(1, "onUserUnPublishStreamVideo", str2);
        this.LIZ.LJJIJIIJI(true, false);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onUserPublishStreamAudio(String str, String str2, boolean z) {
        if (z) {
            AbstractC641380Oyz abstractC641380Oyz = this.LIZ.LJLLLLLL;
            MediaStreamType mediaStreamType = MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO;
            abstractC641380Oyz.LJII(str2, mediaStreamType);
            C641090OyW c641090OyW = this.LIZ;
            c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 16, 0L, str2, Boolean.FALSE);
            this.LIZ.LJII.LJIIL(0, "onUserPublishStreamAudio", str2);
            C641090OyW c641090OyW2 = this.LIZ;
            if (c641090OyW2.LJLIL && !TextUtils.isEmpty(c641090OyW2.LJLIIL) && str2.equals(this.LIZ.LJLIIL)) {
                C641090OyW c641090OyW3 = this.LIZ;
                if (c641090OyW3.LJLJJI == Client.ChorusRole.CHORUS_AUDIENCE) {
                    c641090OyW3.LJLLLL(c641090OyW3.LJLIIL, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING);
                }
                if (this.LIZ.LJIJJ()) {
                    C641090OyW c641090OyW4 = this.LIZ;
                    c641090OyW4.LJJIJ(c641090OyW4.LJLIIL, false, mediaStreamType);
                    return;
                }
                return;
            }
            return;
        }
        AbstractC641380Oyz abstractC641380Oyz2 = this.LIZ.LJLLLLLL;
        MediaStreamType mediaStreamType2 = MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO;
        abstractC641380Oyz2.LJIIIIZZ(str2, mediaStreamType2, null);
        C641090OyW c641090OyW5 = this.LIZ;
        c641090OyW5.LJLLLL.LJJLJLI(c641090OyW5, 16, 0L, str2, Boolean.TRUE);
        this.LIZ.LJII.LJIIL(1, "onUserUnPublishStreamAudio", str2);
        C641090OyW c641090OyW6 = this.LIZ;
        if (!c641090OyW6.LJLIL || TextUtils.isEmpty(c641090OyW6.LJLIIL) || !str2.equals(this.LIZ.LJLIIL)) {
            return;
        }
        C641090OyW c641090OyW7 = this.LIZ;
        if (c641090OyW7.LJLJJI == Client.ChorusRole.CHORUS_AUDIENCE) {
            c641090OyW7.LJLLLL(c641090OyW7.LJLIIL, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING);
        }
        C641090OyW c641090OyW8 = this.LIZ;
        if (c641090OyW8.LJLJJI != Client.ChorusRole.VICE_SINGER) {
            return;
        }
        c641090OyW8.LJJIJ(c641090OyW8.LJLIIL, false, mediaStreamType2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onVideoPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
        C641090OyW c641090OyW = this.LIZ;
        InterfaceC640760Oxz interfaceC640760Oxz = c641090OyW.LJJIL;
        if (interfaceC640760Oxz != null) {
            ((C640750Oxy) interfaceC640760Oxz).LIZ(c641090OyW, c641090OyW.LJJJJZI, 35, str, str2, Integer.valueOf(publishState.value()), Integer.valueOf(publishStateChangeReason.value()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
    public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
        int i;
        C640090Owu c640090Owu;
        final long jCurrentTimeMillis;
        final long jCurrentTimeMillis2 = 0;
        if (roomState == RoomState.LEFT) {
            AVLog.debugTrace(new Object[0]);
            this.LIZ.LJLLLLLL.getClass();
            final C640610Oxk c640610Oxk = this.LIZ.LJII;
            c640610Oxk.LJIIL = true;
            c640610Oxk.LJIIJJI = true;
            if (c640610Oxk.LJI != 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - c640610Oxk.LJI;
                c640610Oxk.LJI = 0L;
            } else {
                jCurrentTimeMillis = 0;
            }
            final long jCurrentTimeMillis3 = System.currentTimeMillis();
            C640690Oxs.LJ(new Runnable() { // from class: X.0Oil
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis3, "rtc_leave_channel_callback");
                    if (jSONObjectLIZ == null) {
                        return;
                    }
                    try {
                        jSONObjectLIZ.put("elapsed", jCurrentTimeMillis);
                        c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$11", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                    }
                }
            });
            C641660OzR c641660OzRLIZIZ = this.LIZ.LJIIIIZZ.LIZIZ();
            if (c641660OzRLIZIZ != null && c641660OzRLIZIZ.LJ == 0) {
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                c641660OzRLIZIZ.LJ = jCurrentTimeMillis4;
                long j = c641660OzRLIZIZ.LIZLLL;
                if (j != 0) {
                    c641660OzRLIZIZ.LJFF = jCurrentTimeMillis4 - j;
                }
            }
            final long[] jArr = new long[2];
            C641660OzR c641660OzRLIZIZ2 = this.LIZ.LJIIIIZZ.LIZIZ();
            if (c641660OzRLIZIZ2 != null) {
                jArr[0] = c641660OzRLIZIZ2.LIZJ;
                jArr[1] = c641660OzRLIZIZ2.LJFF;
            }
            final C640610Oxk c640610Oxk2 = this.LIZ.LJII;
            c640610Oxk2.getClass();
            final long jCurrentTimeMillis5 = System.currentTimeMillis();
            C640690Oxs.LJ(new Runnable() { // from class: X.0Oib
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectLIZ = c640610Oxk2.LIZ(jCurrentTimeMillis5, "interact_connection_time");
                    if (jSONObjectLIZ == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("from_live_broadcast_to_interact", jArr[0]).put("from_interact_to_live_broadcast", jArr[1]);
                        jSONObjectLIZ.put("message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        c640610Oxk2.LJIIZILJ(jSONObjectLIZ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$26", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                    }
                }
            });
            if (roomStateChangeReason != RoomStateChangeReason.LEAVE_ROOM) {
                C641090OyW c641090OyW = this.LIZ;
                C640450OxU c640450OxU = c641090OyW.LJLLLL;
                long jValue = roomStateChangeReason.value();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onJoinRoomResult error, code: ");
                sb.append(roomState);
                c640450OxU.LJJZ(c641090OyW, -4, jValue, new Exception(StringBuilderCache.release(sb)));
                return;
            }
            return;
        }
        if (roomState == RoomState.JOIN_FAILED) {
            C641090OyW c641090OyW2 = this.LIZ;
            C640450OxU c640450OxU2 = c641090OyW2.LJLLLL;
            long jValue2 = roomStateChangeReason.value();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onJoinRoomResult error, code: ");
            sb2.append(roomState);
            c640450OxU2.LJJZ(c641090OyW2, -3, jValue2, new Exception(StringBuilderCache.release(sb2)));
            final C640610Oxk c640610Oxk3 = this.LIZ.LJII;
            final int iValue = roomStateChangeReason.value();
            c640610Oxk3.getClass();
            final long jCurrentTimeMillis6 = System.currentTimeMillis();
            C640690Oxs.LJ(new Runnable() { // from class: X.0Orm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectLIZ = c640610Oxk3.LIZ(jCurrentTimeMillis6, "rtc_join_channel_failed");
                    if (jSONObjectLIZ != null) {
                        try {
                            jSONObjectLIZ.put("failed_reason", iValue).put("account", O.C("", c640610Oxk3.LIZ.LJ));
                            c640610Oxk3.LJIIZILJ(jSONObjectLIZ);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$4", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                        }
                    }
                }
            });
            return;
        }
        if (roomState == RoomState.JOIN_SUCCESS) {
            if (roomStateChangeReason == RoomStateChangeReason.JOIN_ROOM) {
                final C640610Oxk c640610Oxk4 = this.LIZ.LJII;
                if (c640610Oxk4.LJI != 0) {
                    jCurrentTimeMillis2 = System.currentTimeMillis() - c640610Oxk4.LJI;
                    c640610Oxk4.LJIILL = jCurrentTimeMillis2;
                }
                final long jCurrentTimeMillis7 = System.currentTimeMillis();
                C640690Oxs.LJ(new Runnable() { // from class: X.0Orl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLIZ = c640610Oxk4.LIZ(jCurrentTimeMillis7, "rtc_join_channel_success");
                        if (jSONObjectLIZ != null) {
                            try {
                                jSONObjectLIZ.put("elapsed", jCurrentTimeMillis2).put("account", O.C("", c640610Oxk4.LIZ.LJ)).put("first_joined", c640610Oxk4.LJIIJ);
                                c640610Oxk4.LJIIZILJ(jSONObjectLIZ);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$3", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                            }
                        }
                    }
                });
                c640610Oxk4.LJIIJ = false;
            } else if (roomStateChangeReason == RoomStateChangeReason.RECONNECT) {
                final C640610Oxk c640610Oxk5 = this.LIZ.LJII;
                c640610Oxk5.getClass();
                final long jCurrentTimeMillis8 = System.currentTimeMillis();
                C640690Oxs.LJ(new Runnable() { // from class: X.0Oim
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ long b = 0;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLIZ = c640610Oxk5.LIZ(jCurrentTimeMillis8, "rtc_reconnected");
                        if (jSONObjectLIZ == null) {
                            return;
                        }
                        try {
                            jSONObjectLIZ.put("elapsed", this.b);
                            c640610Oxk5.LJIIZILJ(jSONObjectLIZ);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$16", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                        }
                    }
                });
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onRoomStateChanged[roomId:");
        sb3.append(str);
        sb3.append("uid:");
        sb3.append(str2);
        sb3.append("RoomState: ");
        sb3.append(roomState.value());
        sb3.append("RoomStateChangeReason: ");
        sb3.append(roomStateChangeReason.value());
        AVLog.iod("ClientImpl", StringBuilderCache.release(sb3));
        this.LIZ.LJLLLLLL.LIZLLL(str, str2, roomState, roomStateChangeReason);
        C641090OyW c641090OyW3 = this.LIZ;
        C641020OyP c641020OyP = c641090OyW3.LJIIJJI;
        if (c641020OyP.LJJLIIIJL) {
            if (c641090OyW3.LJJJJJ && c641020OyP.LJJIJIIJI == Config.MixStreamType.RTC_CLIENT_MIX) {
                AVLog.iow("ClientImpl", "Start Client mix in onRoomStateChanged");
                this.LIZ.LJIIL.LIZJ();
            }
            i = 0;
            this.LIZ.LJJJJJ = false;
        } else {
            i = 0;
        }
        C641090OyW c641090OyW4 = this.LIZ;
        c641090OyW4.LJLLLL.LJJLJLI(c641090OyW4, 4, 0L, new Object[i]);
        this.LIZ.LJJIJIIJI(true, i);
        C641090OyW c641090OyW5 = this.LIZ;
        if (c641090OyW5.LJIIJJI.LJIIJ == Config.Type.VIDEO && (c640090Owu = c641090OyW5.LJIJI) != null) {
            synchronized (c640090Owu) {
                if (c640090Owu == this.LIZ.LJIJI) {
                    c640090Owu.c = false;
                    InterfaceC640100Owv interfaceC640100Owv = c640090Owu.b;
                    if (interfaceC640100Owv != null) {
                        ((C640860Oy9) interfaceC640100Owv).LJFF.LJJJJ = "";
                    }
                    c640090Owu.c = true;
                }
            }
        }
        C640040Owp c640040Owp = this.LIZ.LJJ;
        if (c640040Owp != null) {
            synchronized (c640040Owp) {
                if (c640040Owp == this.LIZ.LJJ) {
                    InterfaceC640060Owr interfaceC640060Owr = c640040Owp.a;
                    if (interfaceC640060Owr != null) {
                        ((C640050Owq) interfaceC640060Owr).LIZLLL.LJJJJI = "";
                    }
                    c640040Owp.d = true;
                }
            }
        }
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Own
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LJIILIIL();
                final C640000Owl c640000Owl = this.a.LIZ.LJJI;
                if (c640000Owl != null) {
                    AVLog.debugTrace(new Object[0]);
                    if (c640000Owl.LIZ && !c640000Owl.LIZIZ) {
                        c640000Owl.LIZIZ = true;
                        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: X.0Owm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws InterruptedException {
                                AudioSampleRate audioSampleRate;
                                AudioChannel audioChannel;
                                ByteBuffer byteBufferAllocateDirect;
                                while (true) {
                                    C640000Owl c640000Owl2 = c640000Owl;
                                    if (c640000Owl2.LIZ && c640000Owl2.LIZIZ) {
                                        long jCurrentTimeMs = TimeUtils.currentTimeMs();
                                        C640000Owl c640000Owl3 = c640000Owl;
                                        long j2 = c640000Owl3.LJII + (c640000Owl3.LJIIIIZZ * c640000Owl3.LJ);
                                        if (Math.abs(jCurrentTimeMs - j2) > 500) {
                                            C640000Owl c640000Owl4 = c640000Owl;
                                            c640000Owl4.LJII = jCurrentTimeMs;
                                            c640000Owl4.LJIIIIZZ = 0L;
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("Reset the fetch audio timer at ");
                                            sb4.append(jCurrentTimeMs);
                                            AVLog.logToIODevice2(5, "AudioSinkWrapper", StringBuilderCache.release(sb4), (Throwable) null, "Client.AudioSinkWrapper$?run", 10000);
                                        } else {
                                            jCurrentTimeMs = j2;
                                        }
                                        C640000Owl c640000Owl5 = c640000Owl;
                                        int i2 = c640000Owl5.LIZJ;
                                        int i3 = (c640000Owl5.LJ * i2) / 1000;
                                        int i4 = c640000Owl5.LIZLLL;
                                        int i5 = i3 * i4 * 2;
                                        byte[] bArr = c640000Owl5.LJFF;
                                        if (bArr == null || bArr.length < i5) {
                                            c640000Owl5.LJFF = new byte[i5];
                                        }
                                        if (i2 != 8000) {
                                            if (i2 != 16000) {
                                                if (i2 != 32000) {
                                                    if (i2 != 44100) {
                                                        if (i2 != 48000) {
                                                            audioSampleRate = AudioSampleRate.AUDIO_SAMPLE_RATE_16000;
                                                        } else {
                                                            audioSampleRate = AudioSampleRate.AUDIO_SAMPLE_RATE_48000;
                                                        }
                                                    } else {
                                                        audioSampleRate = AudioSampleRate.AUDIO_SAMPLE_RATE_44100;
                                                    }
                                                } else {
                                                    audioSampleRate = AudioSampleRate.AUDIO_SAMPLE_RATE_32000;
                                                }
                                            } else {
                                                audioSampleRate = AudioSampleRate.AUDIO_SAMPLE_RATE_16000;
                                            }
                                        } else {
                                            audioSampleRate = AudioSampleRate.AUDIO_SAMPLE_RATE_8000;
                                        }
                                        if (i4 != -1) {
                                            if (i4 != 2) {
                                                audioChannel = AudioChannel.AUDIO_CHANNEL_MONO;
                                            } else {
                                                audioChannel = AudioChannel.AUDIO_CHANNEL_STEREO;
                                            }
                                        } else {
                                            audioChannel = AudioChannel.AUDIO_CHANNEL_AUTO;
                                        }
                                        AudioFrame audioFrame = new AudioFrame();
                                        audioFrame.buffer = c640000Owl5.LJFF;
                                        audioFrame.samples = i3;
                                        audioFrame.sampleRate = audioSampleRate;
                                        audioFrame.channel = audioChannel;
                                        if (c640000Owl5.LJIIJ.LJIIIIZZ() != null) {
                                            c640000Owl5.LJIIJ.LJIIIIZZ().pullExternalAudioFrame(audioFrame);
                                        }
                                        C639990Owk c639990Owk = c640000Owl5.LJIIJJI;
                                        if (c639990Owk != null) {
                                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(audioFrame.buffer);
                                            int i6 = audioFrame.samples;
                                            int i7 = c640000Owl5.LIZJ;
                                            int i8 = c640000Owl5.LIZLLL;
                                            byteBufferWrap.position(0);
                                            if (!byteBufferWrap.isDirect()) {
                                                byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBufferWrap.capacity());
                                                byteBufferWrap.position(0);
                                                byteBufferAllocateDirect.position(0);
                                                byteBufferAllocateDirect.put(byteBufferWrap);
                                            } else {
                                                byteBufferAllocateDirect = byteBufferWrap;
                                            }
                                            long j3 = jCurrentTimeMs * 1000;
                                            IAudioDeviceControl.IAudioTrack iAudioTrack = c639990Owk.LIZJ;
                                            if (iAudioTrack != null) {
                                                AVLog.logToIODevice2(4, "InteractAudioSink", "onPlaybackAudioFrame", (Throwable) null, "Client.java:onPlaybackAudioFrame", 10000);
                                                iAudioTrack.onData(byteBufferAllocateDirect, i7, i8, i6, j3 * 1000);
                                            }
                                        }
                                        C640000Owl c640000Owl6 = c640000Owl;
                                        long j4 = c640000Owl6.LJIIIIZZ + 1;
                                        c640000Owl6.LJIIIIZZ = j4;
                                        long jCurrentTimeMs2 = (c640000Owl6.LJII + (j4 * c640000Owl6.LJ)) - TimeUtils.currentTimeMs();
                                        if (jCurrentTimeMs2 > 0) {
                                            try {
                                                Thread.sleep(jCurrentTimeMs2);
                                            } catch (InterruptedException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.liv6.au.AudioSinkWrapper$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                        }
                                    } else {
                                        return;
                                    }
                                }
                            }
                        });
                        c640000Owl.LJI = transmitThread;
                        ThreadMethodProxy.setName(transmitThread, "ByteRtcAudioSinkThread");
                        ThreadMethodProxy.start(c640000Owl.LJI);
                    }
                }
            }
        });
        C641090OyW c641090OyW6 = this.LIZ;
        if (c641090OyW6.LJIILIIL == null) {
            c641090OyW6.LJIILIIL = new RunnableC641160Oyd(c641090OyW6);
        }
        RunnableC641160Oyd runnableC641160Oyd = c641090OyW6.LJIILIIL;
        runnableC641160Oyd.getClass();
        AVLog.debugTrace(runnableC641160Oyd, Boolean.valueOf(runnableC641160Oyd.a));
        if (!runnableC641160Oyd.a) {
            runnableC641160Oyd.a = true;
            if (runnableC641160Oyd.b.LJIIJJI.LIZ != null) {
                C640690Oxs.LJFF(runnableC641160Oyd);
            }
        }
    }
}
