package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.IWTNStreamEventHandler;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.RTCStream;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.audio.IMediaPlayer;
import com.ss.bytertc.engine.data.AVSyncState;
import com.ss.bytertc.engine.data.AudioMixingType;
import com.ss.bytertc.engine.data.DataMessageSourceType;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.WTNPlayState;
import com.ss.bytertc.engine.data.WTNPlayStateChangeReason;
import com.ss.bytertc.engine.data.WTNPushState;
import com.ss.bytertc.engine.data.WTNPushStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteAudioState;
import com.ss.bytertc.engine.data.WTNRemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteVideoState;
import com.ss.bytertc.engine.data.WTNRemoteVideoStateChangeReason;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteAudioStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteVideoStats;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I5Q, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I5Q implements InterfaceC2381801I5n {
    public final Context LIZ;
    public final C1I5S LIZIZ;
    public RTCEngine LIZJ;
    public RTCRoomImpl LIZLLL;
    public C1I5W LJ;
    public C1I5R LJFF;
    public C1I5N LJI;
    public C1I5M LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public List<C2374801Hr1> LJIIJ;
    public List<C2374801Hr1> LJIIJJI;
    public final C1I5O LJIIL;
    public final C2374791Hr0 LJIILIIL;
    public final C1I5P LJIILJJIL;

    @Override // X.InterfaceC2381801I5n
    public final boolean LJIIL() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC2381801I5n
    public final RTCEngine getRtcEngine() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2381801I5n
    public final void destroyEngine() {
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelDestroyRtcEngine, new JSONObject());
        RTCRoomImpl rTCRoomImpl = this.LIZLLL;
        if (rTCRoomImpl != null) {
            Intrinsics.checkNotNull(rTCRoomImpl);
            rTCRoomImpl.destroy();
            this.LIZLLL = null;
        }
        RTCEngine.destroyRTCEngine();
        this.LJIIIIZZ = false;
    }

    @Override // X.InterfaceC2381801I5n
    public final void LJII() throws JSONException {
        RTCRoomImpl rTCRoomImpl = this.LIZLLL;
        if (rTCRoomImpl != null) {
            rTCRoomImpl.leaveRoom();
        }
        Integer num = 0;
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            jSONObject.put("result", num.intValue());
        }
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelLeaveRtcRoom, jSONObject);
        C1E2J.l.getClass();
        InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
        if (interfaceC2381841I5rLIZ != null) {
            interfaceC2381841I5rLIZ.LJIILLIIL("LinkEngine", "leaveRtcRoom: result = $0");
        }
    }

    @Override // X.InterfaceC2381801I5n
    public final boolean LJIIJJI() throws JSONException {
        RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.LIVE, false, false, true, false);
        C1I5W c1i5w = this.LJ;
        Integer numValueOf = null;
        C1I5W c1i5w2 = null;
        if (c1i5w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c1i5w = null;
        }
        UserInfo userInfoCreate = UserInfo.create(c1i5w.LIZLLL, "");
        RTCRoomImpl rTCRoomImpl = this.LIZLLL;
        if (rTCRoomImpl != null) {
            C1I5W c1i5w3 = this.LJ;
            if (c1i5w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                c1i5w2 = c1i5w3;
            }
            numValueOf = Integer.valueOf(rTCRoomImpl.joinRoom(c1i5w2.LIZIZ, userInfoCreate, true, rTCRoomConfig));
        }
        JSONObject jSONObject = new JSONObject();
        if (numValueOf != null) {
            jSONObject.put("result", numValueOf.intValue());
        }
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelJoinRtcRoom, jSONObject);
        C1E2J.l.getClass();
        InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
        if (interfaceC2381841I5rLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("joinRtcRoom: result = ");
            sb.append(numValueOf);
            interfaceC2381841I5rLIZ.LJIILLIIL("LinkEngine", StringBuilderCache.release(sb));
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(C1I5U callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJI = callback;
    }

    public final void LJ(C1I5X callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJFF = callback;
    }

    public final void LJFF(C1I5T callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJII = callback;
    }

    @Override // X.InterfaceC2381801I5n
    public final void LIZ(int i) {
        IMediaPlayer mediaPlayer;
        if (i > 100) {
            i = 100;
        } else if (i < 0) {
            i = 0;
        }
        RTCEngine rTCEngine = this.LIZJ;
        if (rTCEngine != null && (mediaPlayer = rTCEngine.getMediaPlayer(0)) != null) {
            mediaPlayer.setVolume(i, AudioMixingType.AUDIO_MIXING_TYPE_PLAYOUT);
        }
    }

    @Override // X.InterfaceC2381801I5n
    public final void LIZJ(int i) {
        if (i > 100) {
            i = 100;
        } else if (i < 0) {
            i = 0;
        }
        RTCEngine rTCEngine = this.LIZJ;
        if (rTCEngine != null) {
            rTCEngine.setPlaybackVolume(i * 4);
        }
    }

    @Override // X.InterfaceC2381801I5n
    public final void LJIIIIZZ(boolean z) throws JSONException {
        IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRole;
        RTCRoomImpl rTCRoomImpl = this.LIZLLL;
        if (rTCRoomImpl != null) {
            rTCRoomImpl.setUserVisibility(z);
        }
        Integer num = 0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rtc_visible_state", z);
        if (num != null) {
            jSONObject.put("result", num.intValue());
        }
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelUpdateRtcVisibleState, jSONObject);
        C1I5R c1i5r = this.LJFF;
        if (c1i5r != null) {
            if (z) {
                rtcUserRole = IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser;
            } else {
                rtcUserRole = IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcGoneUser;
            }
            c1i5r.LIZ(rtcUserRole);
        }
        this.LJIIJ.clear();
    }

    @Override // X.InterfaceC2381801I5n
    public final void LJIIIZ(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_publish_open", z);
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelUpdateRtcAudioPublishState, jSONObject);
        if (z) {
            RTCRoomImpl rTCRoomImpl = this.LIZLLL;
            if (rTCRoomImpl != null) {
                rTCRoomImpl.publishStreamAudio(true);
            }
            C1I5N c1i5n = this.LJI;
            if (c1i5n != null) {
                c1i5n.LIZIZ(true);
            }
            if (!this.LJIIIZ) {
                LJIIJ(true);
                return;
            }
            return;
        }
        RTCRoomImpl rTCRoomImpl2 = this.LIZLLL;
        if (rTCRoomImpl2 != null) {
            rTCRoomImpl2.publishStreamAudio(false);
        }
        C1I5N c1i5n2 = this.LJI;
        if (c1i5n2 == null) {
            return;
        }
        c1i5n2.LIZIZ(false);
    }

    @Override // X.InterfaceC2381801I5n
    public final void LJIIJ(boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_capture_open", z);
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelUpdateRtcAudioCaptureState, jSONObject);
        if (z) {
            RTCEngine rTCEngine = this.LIZJ;
            if (rTCEngine != null) {
                rTCEngine.startAudioCapture();
            }
        } else {
            RTCEngine rTCEngine2 = this.LIZJ;
            if (rTCEngine2 != null) {
                rTCEngine2.stopAudioCapture();
            }
        }
        this.LJIIIZ = z;
    }

    @Override // X.InterfaceC2381801I5n
    public final void LIZIZ(String publicStreamId) throws JSONException {
        IWTNStream wTNStream;
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        RTCEngine rTCEngine = this.LIZJ;
        if (rTCEngine != null && (wTNStream = rTCEngine.getWTNStream()) != null) {
            wTNStream.startPlayWTN(publicStreamId, "", false, false);
        }
        Integer num = 0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("public_stream_id", publicStreamId);
        if (num != null) {
            jSONObject.put("result", num.intValue());
        }
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelStartPlayPublishStream, jSONObject);
        C1E2J.l.getClass();
        InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
        if (interfaceC2381841I5rLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPlayPublicStream:  publicStreamId = ");
            sb.append(publicStreamId);
            interfaceC2381841I5rLIZ.LJIILLIIL("LinkEngine", StringBuilderCache.release(sb));
        }
        C1I5R c1i5r = this.LJFF;
        if (c1i5r != null) {
            c1i5r.LIZ(IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.ChannelUser);
        }
    }

    @Override // X.InterfaceC2381801I5n
    public final void LJI(String publicStreamId) throws JSONException {
        IWTNStream wTNStream;
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        RTCEngine rTCEngine = this.LIZJ;
        if (rTCEngine != null && (wTNStream = rTCEngine.getWTNStream()) != null) {
            wTNStream.stopPlayWTN(publicStreamId);
        }
        Integer num = 0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("public_stream_id", publicStreamId);
        if (num != null) {
            jSONObject.put("result", num.intValue());
        }
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelStopPlayPublishStream, jSONObject);
        C1E2J.l.getClass();
        InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
        if (interfaceC2381841I5rLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopPlayPublicStream: publicStreamId = ");
            sb.append(publicStreamId);
            interfaceC2381841I5rLIZ.LJIILLIIL("LinkEngine", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1I5O] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Hr0] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1I5P] */
    public C1I5Q(Context mContext, C1I5S logUploader) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(logUploader, "logUploader");
        this.LIZ = mContext;
        this.LIZIZ = logUploader;
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new IRTCEngineEventHandler() { // from class: X.1I5O
            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstLocalAudioFrame(StreamIndex streamIndex) {
                super.onFirstLocalAudioFrame(streamIndex);
                C1I5N c1i5n = this.a.LJI;
                if (c1i5n != null) {
                    c1i5n.LJ();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
                super.onFirstRemoteAudioFrame(remoteStreamKey);
                C1I5N c1i5n = this.a.LJI;
                if (c1i5n != null) {
                    c1i5n.LJFF();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onError(int i) throws JSONException {
                super.onError(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rtc_error_code", i);
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelOnRtcError, jSONObject);
                C1I5R c1i5r = this.a.LJFF;
                if (c1i5r != null) {
                    c1i5r.LIZJ(i);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onWarning(int i) throws JSONException {
                super.onWarning(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rtc_warn_code", i);
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelOnRtcWarn, jSONObject);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onLocalAudioPropertiesReport(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
                super.onLocalAudioPropertiesReport(localAudioPropertiesInfoArr);
                if (localAudioPropertiesInfoArr != null && localAudioPropertiesInfoArr.length != 0) {
                    LocalAudioPropertiesInfo localAudioPropertiesInfo = localAudioPropertiesInfoArr[0];
                    C1I5W c1i5w = this.a.LJ;
                    if (c1i5w == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                        c1i5w = null;
                    }
                    String interactId = c1i5w.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(interactId, "interactId");
                    this.a.LJIIJ = CollectionsKt__CollectionsKt.mutableListOf(new C2374801Hr1(interactId, localAudioPropertiesInfo.audioPropertiesInfo.linearVolume));
                    C1I5Q c1i5q = this.a;
                    LJIILL(c1i5q.LJIIJ, c1i5q.LJIIJJI);
                }
            }

            public final void LJIILL(List<C2374801Hr1> list, List<C2374801Hr1> list2) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                arrayList.addAll(list2);
                C1I5N c1i5n = this.a.LJI;
                if (c1i5n != null) {
                    c1i5n.LIZJ(arrayList);
                }
                C1I5M c1i5m = this.a.LJII;
                if (c1i5m != null) {
                    c1i5m.LIZJ(arrayList);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onLogReport(String str, JSONObject jSONObject) {
                super.onLogReport(str, jSONObject);
                getClass();
                if (str != null && jSONObject != null) {
                    ((InterfaceC936960aNf) ServiceManager.LJIIJ(InterfaceC936960aNf.class)).monitorCommonLog(str, jSONObject);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onRemoteAudioPropertiesReport(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr, int i) {
                super.onRemoteAudioPropertiesReport(remoteAudioPropertiesInfoArr, i);
                if (remoteAudioPropertiesInfoArr == null) {
                    return;
                }
                C1I5Q c1i5q = this.a;
                ArrayList arrayList = new ArrayList(remoteAudioPropertiesInfoArr.length);
                for (RemoteAudioPropertiesInfo info : remoteAudioPropertiesInfoArr) {
                    SimpleDateFormat simpleDateFormat = C212667184g.LIZ;
                    Intrinsics.checkNotNullParameter(info, "info");
                    String userId = info.streamKey.userId;
                    Intrinsics.checkNotNullExpressionValue(userId, "userId");
                    arrayList.add(new C2374801Hr1(userId, info.audioPropertiesInfo.linearVolume));
                }
                c1i5q.LJIIJJI = arrayList;
                C1I5Q c1i5q2 = this.a;
                LJIILL(c1i5q2.LJIIJ, c1i5q2.LJIIJJI);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onAudioDeviceStateChanged(String str, AudioDeviceType audioDeviceType, int i, int i2) throws JSONException {
                C1I5N c1i5n;
                super.onAudioDeviceStateChanged(str, audioDeviceType, i, i2);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("device_id", str);
                if (audioDeviceType != null) {
                    jSONObject.put("device_type", audioDeviceType.name());
                }
                jSONObject.put("device_state", i);
                jSONObject.put("device_error", i2);
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelOnAudioDeviceStateChanged, jSONObject);
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAudioDeviceStateChanged: id = ");
                    sb.append(str);
                    sb.append(", type = ");
                    sb.append(audioDeviceType);
                    sb.append(", state = ");
                    sb.append(i);
                    sb.append(", error = ");
                    sb.append(i2);
                    interfaceC2381841I5rLIZ.LJIILLIIL("LinkEngine", StringBuilderCache.release(sb));
                }
                if (i2 != 0 || audioDeviceType != AudioDeviceType.AUDIO_DEVICE_TYPE_CAPTURE_DEVICE) {
                    return;
                }
                if (i != 1) {
                    if (i == 2 && (c1i5n = this.a.LJI) != null) {
                        c1i5n.LIZLLL(false);
                        return;
                    }
                    return;
                }
                C1I5N c1i5n2 = this.a.LJI;
                if (c1i5n2 == null) {
                    return;
                }
                c1i5n2.LIZLLL(true);
            }
        };
        this.LJIILIIL = new IWTNStreamEventHandler() { // from class: X.1Hr0
            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNFirstRemoteAudioFrame(String str) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNFirstRemoteVideoFrameDecoded(String str, VideoFrameInfo videoFrameInfo) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNPlayStateChanged(String str, WTNPlayState wTNPlayState, WTNPlayState wTNPlayState2, WTNPlayStateChangeReason wTNPlayStateChangeReason, int i) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNPushStateChanged(String str, WTNPushState wTNPushState, WTNPushState wTNPushState2, WTNPushStateChangeReason wTNPushStateChangeReason, int i) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteAudioStateChanged(String str, WTNRemoteAudioState wTNRemoteAudioState, WTNRemoteAudioStateChangeReason wTNRemoteAudioStateChangeReason) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteAudioStats(String str, RemoteAudioStats remoteAudioStats) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteVideoStateChanged(String str, WTNRemoteVideoState wTNRemoteVideoState, WTNRemoteVideoStateChangeReason wTNRemoteVideoStateChangeReason) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteVideoStats(String str, RemoteVideoStats remoteVideoStats) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNSEIMessageReceived(String str, int i, ByteBuffer byteBuffer) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v14, types: [X.1I5N] */
            /* JADX WARN: Type inference failed for: r0v15, types: [X.1I5M] */
            /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNDataMessageReceived(String str, ByteBuffer byteBuffer, DataMessageSourceType dataMessageSourceType) {
                ?? EmptyList;
                if (dataMessageSourceType == DataMessageSourceType.DATA_MESSAGE_SOURCE_TYPE_SYSTEM && byteBuffer != null) {
                    C1I5Q c1i5q = this.LIZ;
                    SimpleDateFormat simpleDateFormat = C212667184g.LIZ;
                    String strLIZ = C1GI2.LIZ(byteBuffer);
                    if (strLIZ == null) {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        try {
                            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(strLIZ), "VolumeInfos");
                            Intrinsics.checkNotNull(jSONArray);
                            Intrinsics.checkNotNullParameter(jSONArray, "<this>");
                            int length = jSONArray.length();
                            ArrayList arrayList = new ArrayList();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                                arrayList.add(jSONObject);
                            }
                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                JSONObject jSONObject2 = (JSONObject) it.next();
                                String string = JSONObjectProtectorUtils.getString(jSONObject2, "LinearVolume");
                                String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "UserId");
                                Intrinsics.checkNotNull(string2);
                                Intrinsics.checkNotNull(string);
                                EmptyList.add(new C2374801Hr1(string2, Integer.parseInt(string)));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.cha1.ut.cha19", "tlinauili", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("ChannelLinkService", e);
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                    }
                    ?? r0 = c1i5q.LJI;
                    if (r0 != 0) {
                        r0.LIZJ(EmptyList);
                    }
                    ?? r02 = c1i5q.LJII;
                    if (r02 != 0) {
                        r02.LIZJ(EmptyList);
                    }
                }
            }
        };
        this.LJIILJJIL = new IRTCRoomEventHandler() { // from class: X.1I5P
            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onAVSyncStateChange(AVSyncState aVSyncState) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onAudioStreamBanned(String str, boolean z) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onLocalStreamStats(LocalStreamStats localStreamStats) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRemoteStreamStats(RemoteStreamStats remoteStreamStats) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomMessageReceived(String str, String str2) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomMessageSendResult(long j, int i) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStats(RTCRoomStats rTCRoomStats) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomWarning(int i) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamAdd(RTCStream rTCStream) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamPublishSuccess(String str, boolean z) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onStreamRemove(RTCStream rTCStream, StreamRemoveReason streamRemoveReason) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onTokenWillExpire() {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserMessageReceived(String str, String str2) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserMessageSendResult(long j, int i) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onVideoStreamBanned(String str, boolean z) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserJoined(UserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                C1I5M c1i5m = this.LIZ.LJII;
                if (c1i5m != null) {
                    c1i5m.LIZ(userInfo.uid);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserLeave(String str, int i) {
                C1I5M c1i5m = this.LIZ.LJII;
                if (c1i5m != null) {
                    c1i5m.LIZIZ(str);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
                C1I5R c1i5r;
                C1I5R c1i5r2;
                if (roomState == RoomState.LEFT) {
                    this.LIZ.LJIIIIZZ = false;
                    C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelOnLeaveRtcRoomResult, new JSONObject());
                    C1I5R c1i5r3 = this.LIZ.LJFF;
                    if (c1i5r3 != null) {
                        c1i5r3.LJ();
                        return;
                    }
                    return;
                }
                if (roomState == RoomState.JOIN_SUCCESS) {
                    C1I5Q c1i5q = this.LIZ;
                    c1i5q.LJIIIIZZ = true;
                    if (str == null || str2 == null || (c1i5r2 = c1i5q.LJFF) == null) {
                        return;
                    }
                    c1i5r2.LIZLLL(str, str2);
                    return;
                }
                if (roomState != RoomState.JOIN_FAILED) {
                    return;
                }
                C1I5Q c1i5q2 = this.LIZ;
                c1i5q2.LJIIIIZZ = false;
                if (roomStateChangeReason == null || (c1i5r = c1i5q2.LJFF) == null) {
                    return;
                }
                c1i5r.LJFF(roomStateChangeReason.value());
            }
        };
    }
}
