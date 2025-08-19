package X;

import Y.AConsumerS102S0100000_15;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.livertc.RTCEngineProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCEngineEx;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.SubscribeConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S0001100_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644670PAg {
    public final C0C8C LIZ;
    public final CompositeDisposable LIZIZ;
    public RTCRoomEx LIZJ;
    public boolean LIZLLL;
    public final C644640PAd LJ;
    public RemoteStreamKey LJFF;
    public final C644660PAf LJI;

    public final C0C8G LIZ() {
        return (C0C8G) this.LIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
    }

    public final void LIZIZ() {
        C0C8G c0c8gLIZ;
        C0CBI c0cbiLJLJLJ;
        Client client;
        C651630PaQ.f.getClass();
        if (C651620PaP.LIZLLL() && C309430Bxq.LJJI() && (c0c8gLIZ = LIZ()) != null && (c0cbiLJLJLJ = c0c8gLIZ.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            ALogger.i("XplayRTCManager", "invalidateSei");
            client.LIZLLL();
        }
    }

    public final void LIZLLL() {
        if (!this.LIZLLL) {
            return;
        }
        C0C44.LIZ.LIZ(0, "leaveXplayRTCRoom", "", true);
        this.LIZLLL = false;
        RTCRoomEx rTCRoomEx = this.LIZJ;
        if (rTCRoomEx != null) {
            rTCRoomEx.leaveRoom();
        }
        this.LJFF = null;
        this.LIZIZ.clear();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0PAd] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0PAf] */
    public C644670PAg(C0C8C scopeProvider) {
        Intrinsics.checkNotNullParameter(scopeProvider, "scopeProvider");
        this.LIZ = scopeProvider;
        this.LIZIZ = new CompositeDisposable();
        this.LJ = new IRTCRoomEventHandler() { // from class: X.0PAd
            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onLeaveRoom(RTCRoomStats rTCRoomStats) {
                super.onLeaveRoom(rTCRoomStats);
                ALogger.i("XplayRTCManager", "onLeaveRoom");
                C0C44.LIZ.LIZ(0, "onLeaveRoom", "", true);
                C644670PAg c644670PAg = this.LIZ;
                c644670PAg.LIZLLL = false;
                c644670PAg.LJFF = null;
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserJoined(UserInfo userInfo) {
                String str;
                super.onUserJoined(userInfo);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserJoined, userInfo: ");
                String str2 = null;
                if (userInfo != null) {
                    str = userInfo.uid;
                } else {
                    str = null;
                }
                sb.append(str);
                ALogger.i("XplayRTCManager", StringBuilderCache.release(sb));
                C0C44 c0c44 = C0C44.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("userInfo: ");
                if (userInfo != null) {
                    str2 = userInfo.uid;
                }
                sb2.append(str2);
                c0c44.LIZ(0, "onUserJoined", StringBuilderCache.release(sb2), true);
                this.LIZ.LIZIZ();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserLeave(String str, int i) {
                super.onUserLeave(str, i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLeave, rtcUserId: ");
                sb.append(str);
                sb.append(", reason: ");
                sb.append(i);
                ALogger.i("XplayRTCManager", StringBuilderCache.release(sb));
                C0C44 c0c44 = C0C44.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rtcUserId: ");
                sb2.append(str);
                sb2.append(", reason: ");
                sb2.append(i);
                c0c44.LIZ(0, "onUserLeave", StringBuilderCache.release(sb2), true);
                this.LIZ.LIZIZ();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
                super.onRoomStateChangedWithReason(str, str2, roomState, roomStateChangeReason);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomStateChangedWithReason, roomId: ");
                sb.append(str);
                sb.append(", rtcUserId: ");
                sb.append(str2);
                sb.append(", state: ");
                sb.append(roomState);
                sb.append(", reason: ");
                sb.append(roomStateChangeReason);
                String strRelease = StringBuilderCache.release(sb);
                ALogger.i("XplayRTCManager", strRelease);
                C0C44.LIZ.LIZ(0, "onRoomStateChangedWithReason", strRelease, true);
                if (roomState == RoomState.JOIN_SUCCESS && RoomStateChangeReason.JOIN_ROOM == roomStateChangeReason) {
                    ALogger.i("XplayRTCManager", "joinGameRtcRoom success");
                    this.LIZ.LIZLLL = true;
                } else if (roomState == RoomState.JOIN_FAILED) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("joinGameRtcRoom failed, reason: ");
                    sb2.append(roomStateChangeReason);
                    ALogger.e("XplayRTCManager", StringBuilderCache.release(sb2));
                    this.LIZ.LIZLLL = false;
                } else if (roomState == RoomState.LEFT) {
                    ALogger.i("XplayRTCManager", "leaveGameRtcRoom success");
                    C644670PAg c644670PAg = this.LIZ;
                    c644670PAg.LIZLLL = false;
                    c644670PAg.LJFF = null;
                }
                this.LIZ.LIZIZ();
            }
        };
        this.LJI = new IRTCRoomEventHandlerEx() { // from class: X.0PAf
            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onStreamPublishSuccess(String str, StreamIndex streamIndex, boolean z) {
                super.onStreamPublishSuccess(str, streamIndex, z);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamPublishSuccess, rtcUserId: ");
                sb.append(str);
                sb.append(", streamIndex: ");
                sb.append(streamIndex);
                sb.append(", isScreen: ");
                sb.append(z);
                ALogger.i("XplayRTCManager", StringBuilderCache.release(sb));
                this.LIZ.LIZIZ();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onStreamStateChanged(StreamKey streamKey, int i, String str) {
                super.onStreamStateChanged(streamKey, i, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamStateChanged, streamKey: ");
                sb.append(streamKey);
                sb.append(", state: ");
                sb.append(i);
                ALogger.i("XplayRTCManager", StringBuilderCache.release(sb));
                this.LIZ.LIZIZ();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onUserUnpublishStream(RemoteStreamKey remoteStreamKey, MediaStreamType mediaStreamType, StreamRemoveReason streamRemoveReason) {
                super.onUserUnpublishStream(remoteStreamKey, mediaStreamType, streamRemoveReason);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserUnpublishStream, streamKey: ");
                sb.append(remoteStreamKey);
                sb.append(", type: ");
                sb.append(mediaStreamType);
                sb.append(", reason: ");
                sb.append(streamRemoveReason);
                ALogger.i("XplayRTCManager", StringBuilderCache.release(sb));
                C0C44 c0c44 = C0C44.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("streamKey: ");
                sb2.append(remoteStreamKey);
                sb2.append(", type: ");
                sb2.append(mediaStreamType);
                sb2.append(", reason: ");
                sb2.append(streamRemoveReason);
                c0c44.LIZ(0, "onUserUnpublishStream", StringBuilderCache.release(sb2), true);
                if (mediaStreamType == MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO) {
                    this.LIZ.LJFF = null;
                }
                this.LIZ.LIZIZ();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onUserPublishStream(RemoteStreamKey remoteStreamKey, boolean z, MediaStreamType mediaStreamType) throws JSONException {
                super.onUserPublishStream(remoteStreamKey, z, mediaStreamType);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserPublishStream, streamKey: ");
                sb.append(remoteStreamKey);
                sb.append(", isScreen: ");
                sb.append(z);
                sb.append(", type: ");
                sb.append(mediaStreamType);
                ALogger.i("XplayRTCManager", StringBuilderCache.release(sb));
                C0C44 c0c44 = C0C44.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("streamKey: ");
                sb2.append(remoteStreamKey);
                sb2.append(", isScreen: ");
                sb2.append(z);
                sb2.append(", type: ");
                sb2.append(mediaStreamType);
                c0c44.LIZ(0, "onUserPublishStream", StringBuilderCache.release(sb2), true);
                if (mediaStreamType == MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO) {
                    C644670PAg c644670PAg = this.LIZ;
                    c644670PAg.LJFF = remoteStreamKey;
                    ALogger.i("XplayRTCManager", "onPodPublishStream");
                    c0c44.LIZ(0, "onPodPublishStream", "", true);
                    C0CKS c0cks = C0CKS.LIZ;
                    LinkMonitorData linkMonitorData = LinkMonitorData.MixStreamFirstFrameSuccess;
                    HashMap map = new HashMap();
                    map.put("xplay_mix_stream_type", 1);
                    c0cks.LIZ(linkMonitorData, null, null, 0, null, null, null, null, map);
                    int value = LinkApi.XplayInitCallbackStatus.STATUS_SUCCESS.getValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("notifyServerXplayInitCallback, status: ");
                    sb3.append(value);
                    ALogger.i("XplayRTCManager", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("initStatus: ");
                    sb4.append(value);
                    c0c44.LIZ(0, "notifyServerXplayInitCallback", StringBuilderCache.release(sb4), true);
                    long jLJJJJZ = C309430Bxq.LJJJJZ();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                    int value2 = LinkApi.XplayInitCallbackScene.SCENE_DANMU.getValue();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("isServerMerge", "true");
                    Observable<C12M5<Object>> observableXplayInitCallback = linkApi.xplayInitCallback(jLJJJJZ, value, value2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    RxUtilKt.LIZIZ(observableXplayInitCallback.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS3S0001100_15(value, jCurrentTimeMillis, 0), BuildConfig.VERSION_CODE), new AConsumerS102S0100000_15((Function1) new ALambdaS3S0001100_15(value, jCurrentTimeMillis, 1), BuildConfig.VERSION_CODE)), c644670PAg.LIZIZ);
                }
                this.LIZ.LIZIZ();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onStreamSubscribed(int i, String str, StreamIndex streamIndex, SubscribeConfig subscribeConfig) {
                Boolean boolValueOf;
                super.onStreamSubscribed(i, str, streamIndex, subscribeConfig);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamSubscribed, stateCode: ");
                sb.append(i);
                sb.append(", userId: ");
                sb.append(str);
                sb.append(", streamIndex: ");
                sb.append(streamIndex);
                sb.append(", subAudio: ");
                if (subscribeConfig != null) {
                    boolValueOf = Boolean.valueOf(subscribeConfig.subAudio);
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                ALogger.i("XplayRTCManager", StringBuilderCache.release(sb));
                this.LIZ.LIZIZ();
            }
        };
    }

    public final void LIZJ(String str) {
        String str2;
        C0CBI c0cbiLJLJLJ;
        C0CBI c0cbiLJLJLJ2;
        Client client;
        C641780Ozd c641780OzdLIZ;
        C0C8G c0c8gLIZ;
        C0CBI c0cbiLJLJLJ3;
        C0C8G c0c8gLIZ2;
        C0CBI c0cbiLJLJLJ4;
        Client client2;
        C0C8G c0c8gLIZ3;
        C0CBI c0cbiLJLJLJ5;
        C0C8G c0c8gLIZ4;
        C0CBI c0cbiLJLJLJ6;
        Client client3;
        RTCEngine rtcEngine;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinXplayRTCRoom, rtcExtInfo: ");
        sb.append(str);
        ALogger.i("XplayRTCManager", StringBuilderCache.release(sb));
        C0C44 c0c44 = C0C44.LIZ;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        c0c44.LIZ(0, "joinXplayRTCRoom", str2, true);
        C651630PaQ.f.getClass();
        if (!C651620PaP.LIZLLL()) {
            ALogger.e("XplayRTCManager", "joinXplayRTCRoom failed, cause: server merge disable");
            c0c44.LIZ(0, "joinXplayRTCRoomFailed", "joinXplayRTCRoom failed, cause: server merge disable", true);
            return;
        }
        C0CKS c0cks = C0CKS.LIZ;
        LinkMonitorData linkMonitorData = LinkMonitorData.StartMixStream;
        HashMap map = new HashMap();
        map.put("xplay_mix_stream_type", 1);
        RTCRoomEx rTCRoomExCreateRTCRoomEx = null;
        c0cks.LIZ(linkMonitorData, null, null, 0, null, null, null, null, map);
        C0C8G c0c8gLIZ5 = LIZ();
        if (c0c8gLIZ5 != null && (c0cbiLJLJLJ = c0c8gLIZ5.LJLJLJ()) != null && c0cbiLJLJLJ.getClient() != null) {
            C0C8G c0c8gLIZ6 = LIZ();
            if (c0c8gLIZ6 != null && (c0cbiLJLJLJ2 = c0c8gLIZ6.LJLJLJ()) != null && (client = c0cbiLJLJLJ2.getClient()) != null && client.getRtcEngine() != null) {
                if (str != null && (c641780OzdLIZ = C642000Ozz.LIZ(str)) != null && (c0c8gLIZ = LIZ()) != null && (c0cbiLJLJLJ3 = c0c8gLIZ.LJLJLJ()) != null && c0cbiLJLJLJ3.getClient() != null && (c0c8gLIZ2 = LIZ()) != null && (c0cbiLJLJLJ4 = c0c8gLIZ2.LJLJLJ()) != null && (client2 = c0cbiLJLJLJ4.getClient()) != null && client2.getRtcEngine() != null && (c0c8gLIZ3 = LIZ()) != null && (c0cbiLJLJLJ5 = c0c8gLIZ3.LJLJLJ()) != null && c0cbiLJLJLJ5.isEngineOn() && (c0c8gLIZ4 = LIZ()) != null && (c0cbiLJLJLJ6 = c0c8gLIZ4.LJLJLJ()) != null && (client3 = c0cbiLJLJLJ6.getClient()) != null && (rtcEngine = client3.getRtcEngine()) != null) {
                    RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.LIVE, false, false, false, false);
                    if (rtcEngine instanceof RTCEngineProxy) {
                        rTCRoomExCreateRTCRoomEx = ((RTCEngineProxy) rtcEngine).createRTCRoomEx(c641780OzdLIZ.LIZLLL);
                    } else if (rtcEngine instanceof RTCEngineEx) {
                        rTCRoomExCreateRTCRoomEx = ((RTCEngineEx) rtcEngine).createRTCRoomEx(c641780OzdLIZ.LIZLLL);
                    }
                    this.LIZJ = rTCRoomExCreateRTCRoomEx;
                    if (rTCRoomExCreateRTCRoomEx != null) {
                        int rTCRoomEventHandler = rTCRoomExCreateRTCRoomEx.setRTCRoomEventHandler(this.LJ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setRTCRoomEventHandler, result: ");
                        sb2.append(rTCRoomEventHandler);
                        ALogger.i("XplayRTCManager", StringBuilderCache.release(sb2));
                    }
                    RTCRoomEx rTCRoomEx = this.LIZJ;
                    if (rTCRoomEx != null) {
                        int rTCRoomEventHandlerEx = rTCRoomEx.setRTCRoomEventHandlerEx(this.LJI);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("setRTCRoomEventHandlerEx, result: ");
                        sb3.append(rTCRoomEventHandlerEx);
                        ALogger.i("XplayRTCManager", StringBuilderCache.release(sb3));
                    }
                    RTCRoomEx rTCRoomEx2 = this.LIZJ;
                    if (rTCRoomEx2 != null) {
                        int iJoinRoom = rTCRoomEx2.joinRoom(c641780OzdLIZ.LIZ, UserInfo.create(c641780OzdLIZ.LJFF, ""), false, rTCRoomConfig);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("joinXplayRTCRoom, result: ");
                        sb4.append(iJoinRoom);
                        ALogger.i("XplayRTCManager", StringBuilderCache.release(sb4));
                        return;
                    }
                    return;
                }
                return;
            }
            ALogger.e("XplayRTCManager", "joinXplayRTCRoom failed, cause: Client#rtcEngine is null");
            c0c44.LIZ(0, "joinXplayRTCRoomFailed", "joinXplayRTCRoom failed, cause: Client#rtcEngine is null", true);
            return;
        }
        ALogger.e("XplayRTCManager", "joinXplayRTCRoom failed, cause: Client is null");
        c0c44.LIZ(0, "joinXplayRTCRoomFailed", "joinXplayRTCRoom failed, cause: Client is null", true);
    }
}
