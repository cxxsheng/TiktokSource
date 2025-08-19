package X;

import O.O;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.manager.XrFrameMonitorV2$tryLogFirstFrameEvent$1;
import com.bytedance.android.xr.business.manager.XrFrameMonitorV2$tryLogLocalFirstFrameSendEvent$1;
import com.bytedance.android.xr.business.manager.XrFrameMonitorV2$tryRecordStateByDelay1S$1;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.RtcUser;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0xS5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823820xS5 extends AbstractC1812650xA4 {
    public int A;
    public boolean B;
    public boolean C;
    public String C1;
    public boolean D;
    public boolean E;
    public boolean F;
    public final Set<String> G;
    public final Set<String> H;
    public long H0;
    public String H1;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f3768J;
    public boolean K;
    public boolean L;
    public long L0;
    public long L1;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final String f3769O;
    public boolean P;
    public int P0;
    public long Q;
    public boolean R;
    public long S;
    public boolean T;
    public boolean U;
    public boolean V;
    public int V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f3770X;

    /* renamed from: Y, reason: collision with root package name */
    public int f3771Y;
    public int Z;
    public final XrRoomInfo a;
    public long b;
    public int b1;
    public final ReentrantLock c;
    public boolean d;
    public boolean e;
    public volatile boolean f;
    public volatile boolean g;
    public boolean g1;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3772m;
    public String n;
    public String o;
    public boolean p;
    public boolean p1;
    public boolean q;
    public final Set<String> r;
    public final Set<String> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3773t;
    public boolean u;
    public int u1;
    public long v;
    public int v1;
    public long w;
    public long x;
    public int x1;
    public long y;
    public int y1;
    public final Set<String> z;

    public final boolean LJIILL() {
        if (this.b > 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIJ(String str) {
        return Intrinsics.areEqual(this.f3769O, str);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalAudioFrame(StreamIndex streamIndex) {
        XrRtcLogger.LIZ.LJI("XrFrameMonitorV2", "onFirstLocalAudioFrame");
        this.p1 = true;
    }

    public C1823820xS5(XrRoomInfo roomInfo) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        this.a = roomInfo;
        this.c = new ReentrantLock();
        this.n = "";
        this.o = "";
        this.r = new LinkedHashSet();
        this.s = new LinkedHashSet();
        this.v = -1L;
        this.w = -1L;
        this.x = -1L;
        this.y = -1L;
        this.z = new LinkedHashSet();
        this.G = new LinkedHashSet();
        this.H = new LinkedHashSet();
        this.f3769O = String.valueOf(XrUserManager.LIZJ());
        this.f3771Y = -1;
        this.Z = -1;
        this.P0 = -1;
        this.V0 = -1;
        this.b1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.C1 = "";
        this.H1 = "";
        this.L1 = -1L;
    }

    public final Map<String, String> LJIILLIIL(EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("voip_session_id", this.a.LJI.getVoipSessionId());
        eventMapBuilder.appendParam("room_id", this.a.LJIIZILJ());
        String lowerCase = this.a.LIZ.name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilder.appendParam("rtc_user_role", lowerCase);
        eventMapBuilder.appendParam("rtc_media_type", this.a.LJIILIIL());
        eventMapBuilder.appendParam("time_stamp", System.currentTimeMillis());
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
        String str;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        String str2 = null;
        if (remoteStreamKey != null) {
            str = remoteStreamKey.userId;
            str2 = remoteStreamKey.roomId;
        } else {
            str = null;
        }
        XrRtcLogger.LIZ.LJI("XrFrameMonitorV2", O.C("onFirstRemoteAudioFrame, uid = ", str, ", roomId = ", str2, ", duration = ", Long.valueOf(jElapsedRealtime)));
        try {
            this.c.lock();
            if (!this.R) {
                this.R = true;
                this.S = jElapsedRealtime;
            }
            this.c.unlock();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("media_type", "audio");
            eventMapBuilderNewBuilder.appendParam("user_id", str);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_voip_first_frame_decode_result", LJIILLIIL(eventMapBuilderNewBuilder), "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "onFirstRemoteAudioFrame", "(Lcom/ss/bytertc/engine/data/RemoteStreamKey;)V", "0");
        } catch (Throwable th) {
            this.c.unlock();
            throw th;
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalVideoFrameCaptured(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
        XrRtcLogger.LIZ.LJI("XrFrameMonitorV2", "onFirstLocalVideoFrameCaptured");
        this.g1 = true;
        if (videoFrameInfo != null) {
            this.V0 = videoFrameInfo.getHeight();
            this.P0 = videoFrameInfo.getWidth();
            this.b1 = videoFrameInfo.rotation.value();
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalAudioStateChanged(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
        int iValue;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLocalAudioStateChanged, state = ");
        sb.append(localAudioStreamState);
        sb.append(", error = ");
        sb.append(localAudioStreamError);
        xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb));
        if (localAudioStreamState != null) {
            int i = C1819530xLA.LIZ[localAudioStreamState.ordinal()];
            if (i != 1) {
                if (i == 2 && localAudioStreamError != null && (iValue = localAudioStreamError.value()) > 0) {
                    this.x1 = iValue;
                    return;
                }
                return;
            }
            this.v1 = 1;
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartAudioCapture(String str, String str2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserStartAudioCapture, uid = ");
        sb.append(str2);
        xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb));
        if (str2 == null || Intrinsics.areEqual(str2, this.f3769O)) {
            return;
        }
        this.r.add(str2);
        if (LJIILL()) {
            this.u = true;
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartVideoCapture(String str, String str2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserStartVideoCapture, uid = ");
        sb.append(str2);
        xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb));
        if (str2 == null || Intrinsics.areEqual(str2, this.f3769O)) {
            return;
        }
        this.s.add(str2);
        if (LJIILL()) {
            this.f3773t = true;
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopAudioCapture(String str, String str2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserStopAudioCapture, uid = ");
        sb.append(str2);
        xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb));
        if (str2 == null || Intrinsics.areEqual(str2, this.f3769O)) {
            return;
        }
        this.r.remove(str2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopVideoCapture(String str, String str2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserStopVideoCapture, uid = ");
        sb.append(str2);
        xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb));
        if (str2 == null || Intrinsics.areEqual(str2, this.f3769O)) {
            return;
        }
        this.s.remove(str2);
    }

    public final void LJIJI(String str, boolean z) {
        long jElapsedRealtime;
        XrRtcLogger.LIZ.LJI("XrFrameMonitorV2", "joinRtcRoomResult, success = " + z + ", extra = " + str);
        this.C = z;
        if (this.L1 > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.L1;
        } else {
            jElapsedRealtime = -1;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_success", String.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, str);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_voip_join_rtc_room_result", LJIILLIIL(eventMapBuilderNewBuilder), "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "joinRtcRoomResult", "(ZLjava/lang/String;)V", "0");
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameDecoded(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        String str;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        String str2 = null;
        if (remoteStreamKey != null) {
            str = remoteStreamKey.userId;
            str2 = remoteStreamKey.roomId;
        } else {
            str = null;
        }
        XrRtcLogger.LIZ.LJI("XrFrameMonitorV2", O.C("onFirstRemoteVideoFrameDecoded, uid = ", str, ", roomId = ", str2, ", duration = ", Long.valueOf(jElapsedRealtime)));
        try {
            this.c.lock();
            if (!this.P) {
                this.P = true;
                this.Q = jElapsedRealtime;
            }
            this.c.unlock();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("media_type", UGCMonitor.TYPE_VIDEO);
            eventMapBuilderNewBuilder.appendParam("user_id", str);
            eventMapBuilderNewBuilder.appendParam("is_success", "true");
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_voip_first_frame_decode_result", LJIILLIIL(eventMapBuilderNewBuilder), "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "onFirstRemoteVideoFrameDecoded", "(Lcom/ss/bytertc/engine/data/RemoteStreamKey;Lcom/ss/bytertc/engine/data/VideoFrameInfo;)V", "0");
        } catch (Throwable th) {
            this.c.unlock();
            throw th;
        }
    }

    @Override // X.AbstractC1812650xA4, X.InterfaceC1816770xGi
    public final void LJII(long j, String str, boolean z) {
        if (!z) {
            this.e = true;
            this.g = true;
        }
    }

    @Override // X.AbstractC1812650xA4, X.InterfaceC1816770xGi
    public final void LIZJ(String str, long j, CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == CameraState.OPEN) {
            this.d = true;
            this.f = true;
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioFrameSendStateChanged(String str, RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
        String str2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = new StringBuilder("onAudioFrameSendStateChanged, state = ");
        sb.append(firstFrameSendState);
        sb.append(", uid = ");
        String str3 = null;
        if (rtcUser != null) {
            str2 = rtcUser.userId;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", isSelf = ");
        if (rtcUser != null) {
            str3 = rtcUser.userId;
        }
        sb.append(LJIJ(str3));
        xrRtcLogger.LJI("XrFrameMonitorV2", sb.toString());
        if (firstFrameSendState == FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENT) {
            this.q = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("media_type", "audio");
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_voip_first_frame_send_result", LJIILLIIL(eventMapBuilderNewBuilder), "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "onAudioFrameSendStateChanged", "(Ljava/lang/String;Lcom/ss/bytertc/engine/type/RtcUser;Lcom/ss/bytertc/engine/type/FirstFrameSendState;)V", "0");
            if (this.y <= 0) {
                this.y = SystemClock.elapsedRealtime() - this.b;
            }
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalVideoStateChanged(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
        int iValue;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLocalVideoStateChanged, streamIndex = ");
        sb.append(streamIndex);
        sb.append(", state = ");
        sb.append(localVideoStreamState);
        sb.append(", error = ");
        sb.append(localVideoStreamError);
        xrRtcLogger.LJI("XrFrameMonitorV2", StringBuilderCache.release(sb));
        if (localVideoStreamState != null) {
            int i = C1819530xLA.LIZIZ[localVideoStreamState.ordinal()];
            if (i != 1) {
                if (i == 2 && localVideoStreamError != null && (iValue = localVideoStreamError.value()) > 0) {
                    this.y1 = iValue;
                    return;
                }
                return;
            }
            this.u1 = 1;
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoFrameSendStateChanged(String str, RtcUser rtcUser, FirstFrameSendState firstFrameSendState) {
        String str2;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = new StringBuilder("onVideoFrameSendStateChanged, state = ");
        sb.append(firstFrameSendState);
        sb.append(", uid = ");
        String str3 = null;
        if (rtcUser != null) {
            str2 = rtcUser.userId;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", isSelf = ");
        if (rtcUser != null) {
            str3 = rtcUser.userId;
        }
        sb.append(LJIJ(str3));
        xrRtcLogger.LJI("XrFrameMonitorV2", sb.toString());
        if (firstFrameSendState == FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENT) {
            this.p = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("media_type", UGCMonitor.TYPE_VIDEO);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_voip_first_frame_send_result", LJIILLIIL(eventMapBuilderNewBuilder), "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "onVideoFrameSendStateChanged", "(Ljava/lang/String;Lcom/ss/bytertc/engine/type/RtcUser;Lcom/ss/bytertc/engine/type/FirstFrameSendState;)V", "0");
            if (this.x <= 0) {
                this.x = SystemClock.elapsedRealtime() - this.b;
            }
        }
    }

    @Override // X.AbstractC1812650xA4, X.InterfaceC1823580xRh
    public final void LJIIZILJ(int i, Boolean bool, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (LJIILL() && z) {
            this.f3770X = true;
        }
    }

    @Override // X.AbstractC1812650xA4, X.InterfaceC1823580xRh
    public final void LJIL(int i, Boolean bool, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (LJIILL() && z) {
            this.W = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    @Override // X.AbstractC1812650xA4, X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo roomInfo, RoomState fromState, RoomState toState, Object obj) {
        ?? EmptyList;
        boolean z;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        if (toState == RoomState.ACCEPTED) {
            XrRtcLogger.LIZ.LJI("XrFrameMonitorV2", "onAccepted");
            this.b = SystemClock.elapsedRealtime();
            this.D = this.C;
            this.E = this.B;
            List<ServerRoomParticipant> listLJIILLIIL = roomInfo.LJIILLIIL(Long.valueOf(XrUserManager.LIZJ()));
            boolean z2 = false;
            if (listLJIILLIIL != null) {
                EmptyList = new ArrayList();
                for (ServerRoomParticipant serverRoomParticipant : listLJIILLIIL) {
                    ServerRoomParticipant serverRoomParticipant2 = serverRoomParticipant;
                    if (serverRoomParticipant2.isHost() || serverRoomParticipant2.isOnTheCall() || serverRoomParticipant2.isAccepted()) {
                        EmptyList.add(serverRoomParticipant);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator it = EmptyList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!((ServerRoomParticipant) next).isMicOff()) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
            this.h = z;
            Iterator it2 = EmptyList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (!((ServerRoomParticipant) next2).isCameraOff()) {
                    if (next2 != null) {
                        z2 = true;
                    }
                }
            }
            this.i = z2;
            this.I = !this.G.isEmpty();
            this.f3768J = !this.H.isEmpty();
            this.d = this.i;
            this.e = this.h;
            this.M = !this.G.isEmpty();
            this.N = !this.H.isEmpty();
            this.f3773t = !this.s.isEmpty();
            this.u = !this.r.isEmpty();
            this.T = !(!C1818670xJm.LIZIZ);
            boolean zLIZLLL = roomInfo.LJIIIZ().LIZLLL();
            this.V = zLIZLLL;
            this.f3770X = zLIZLLL;
            boolean zLJ = roomInfo.LJIIIZ().LJ();
            this.U = zLJ;
            this.W = zLJ;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new XrFrameMonitorV2$tryRecordStateByDelay1S$1(this, roomInfo, null), 3, null);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("self_join_rtc_room_before_accepted", String.valueOf(this.D));
            eventMapBuilderNewBuilder.appendParam("other_join_rtc_room_before_accepted", String.valueOf(this.E));
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_voip_accepted", LJIILLIIL(eventMapBuilderNewBuilder), "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "com.bytedance.android.xr.business.manager.XrFrameMonitorV2", "onAccepted", "(Lcom/bytedance/android/xr/group/room/XrRoomInfo;)V", "0");
            return;
        }
        RoomState.Companion.getClass();
        if (C1814930xDk.LIZIZ(toState)) {
            if (this.b > 0) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new XrFrameMonitorV2$tryLogFirstFrameEvent$1(this, roomInfo, SystemClock.elapsedRealtime() - this.b, null), 3, null);
            }
            if (this.b > 0) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new XrFrameMonitorV2$tryLogLocalFirstFrameSendEvent$1(this, roomInfo, SystemClock.elapsedRealtime() - this.b, null), 3, null);
            }
            this.b = 0L;
            roomInfo.LJJJJJ(this);
            roomInfo.LJIIIZ().LJI(this);
        }
    }
}
