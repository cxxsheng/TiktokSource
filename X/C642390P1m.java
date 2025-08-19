package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import com.ss.bytertc.engine.data.ForwardStreamInfo;
import com.ss.bytertc.engine.data.RemoteVideoConfig;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.type.SubtitleConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642390P1m implements C0P20 {
    public final RTCRoomEx LIZ;

    @Override // X.C0P20
    public final /* synthetic */ void destroy() {
    }

    @Override // X.C0P20
    public final ISpatialAudio LJFF() {
        return this.LIZ.getSpatialAudio();
    }

    @Override // X.C0P20
    public final int LJI() {
        C0P9S.LIZJ("RTCRoomWrapper", "pauseAllSubscribedStreamVideo");
        return this.LIZ.pauseAllSubscribedStreamVideo();
    }

    @Override // X.C0P20
    public final int LJIIIZ() {
        C0P9S.LIZJ("RTCRoomWrapper", "pauseAllSubscribedStreamAudio");
        return this.LIZ.pauseAllSubscribedStreamAudio();
    }

    @Override // X.C0P20
    public final int LJIIJ() {
        C0P9S.LIZJ("RTCRoomWrapper", "resumeAllSubscribedStreamVideo");
        return this.LIZ.resumeAllSubscribedStreamVideo();
    }

    @Override // X.C0P20
    public final int LJIILJJIL() {
        C0P9S.LIZJ("RTCRoomWrapper", "resumeAllSubscribedStreamAudio");
        return this.LIZ.resumeAllSubscribedStreamAudio();
    }

    @Override // X.C0P20
    public final int LJJLIIIJJIZ() {
        C0P9S.LIZJ("RTCRoomWrapper", "stopForwardStreamToRooms ");
        return this.LIZ.stopForwardStreamToRooms();
    }

    @Override // X.C0P20
    public final int LJLJLLL() {
        C0P9S.LIZJ("RTCRoomWrapper", "stopSubtitle");
        return this.LIZ.stopSubtitle();
    }

    @Override // X.C0P20
    public final int LLFZ() {
        C0P9S.LIZJ("RTCRoomWrapper", "pauseForwardStreamToAllRooms ");
        return this.LIZ.pauseForwardStreamToAllRooms();
    }

    @Override // X.C0P20
    public final int LLILIL() {
        C0P9S.LIZJ("RTCRoomWrapper", "resumeForwardStreamToAllRooms ");
        return this.LIZ.resumeForwardStreamToAllRooms();
    }

    @Override // X.C0P20
    public final String getRoomId() {
        String roomId = this.LIZ.getRoomId();
        Intrinsics.checkNotNullExpressionValue(roomId, "rtcRoom.roomId");
        return roomId;
    }

    @Override // X.C0P20
    public final int leaveRoom() {
        C0P9S.LIZJ("RTCRoomWrapper", "leaveRoom");
        return this.LIZ.leaveRoom();
    }

    @Override // X.C0P20
    public final long LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return this.LIZ.sendRoomMessage(message);
    }

    @Override // X.C0P20
    public final int setUserVisibility(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibility enable ");
        sb.append(z);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setUserVisibility(z);
    }

    @Override // X.C0P20
    public final int LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishStreamVideo roomId=");
        sb.append(this.LIZ.getRoomId());
        sb.append(" publish ");
        sb.append(z);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        return this.LIZ.publishStreamVideo(z);
    }

    @Override // X.C0P20
    public final int LJIIIIZZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishStreamAudio roomId=");
        sb.append(this.LIZ.getRoomId());
        sb.append(" publish ");
        sb.append(z);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        return this.LIZ.publishStreamAudio(z);
    }

    @Override // X.C0P20
    public final int LJJLIL(SubtitleConfig subtitleConfig) {
        Intrinsics.checkNotNullParameter(subtitleConfig, "subtitleConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startSubtitle subtitleConfig ");
        sb.append(subtitleConfig);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        return this.LIZ.startSubtitle(subtitleConfig);
    }

    public C642390P1m(InterfaceC642410P1o rtcEngine, String roomId) {
        Intrinsics.checkNotNullParameter(rtcEngine, "rtcEngine");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        RTCRoomEx rTCRoomExCreateRTCRoomEx = ((C0P0O) rtcEngine).LIZ.createRTCRoomEx(roomId);
        Intrinsics.checkNotNullExpressionValue(rTCRoomExCreateRTCRoomEx, "rtcEngineEx.createRTCRoomEx(roomId)");
        this.LIZ = rTCRoomExCreateRTCRoomEx;
    }

    @Override // X.C0P20
    public final void LIZJ(StreamIndex streamIndex, MediaStreamType mediaStreamType) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(mediaStreamType, "mediaStreamType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unpublishStream streamIndex ");
        sb.append(streamIndex);
        sb.append(" streamType ");
        sb.append(mediaStreamType);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        this.LIZ.unpublishStream(streamIndex, mediaStreamType);
    }

    @Override // X.C0P20
    public final int LJLLL(List<? extends ForwardStreamInfo> infos, String str) {
        Intrinsics.checkNotNullParameter(infos, "infos");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startForwardStreamToRooms infos ");
        sb.append(infos);
        sb.append(" roomGroupId ");
        sb.append(str);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        return this.LIZ.startForwardStreamToRooms(infos, str);
    }

    @Override // X.C0P20
    public final int LLIIIJ(List<? extends ForwardStreamInfo> infos, String str) {
        Intrinsics.checkNotNullParameter(infos, "infos");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateForwardStreamToRooms infos ");
        sb.append(infos);
        sb.append(" roomGroupId ");
        sb.append(str);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        return this.LIZ.updateForwardStreamToRooms(infos, str);
    }

    @Override // X.C0P20
    public final void LIZLLL(StreamIndex streamIndex, MediaStreamType mediaStreamType) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(mediaStreamType, "mediaStreamType");
        int iPublishStream = this.LIZ.publishStream(streamIndex, mediaStreamType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishStream roomId=");
        sb.append(this.LIZ.getRoomId());
        sb.append(" streamIndex ");
        sb.append(streamIndex);
        sb.append(" streamType ");
        sb.append(mediaStreamType);
        sb.append(" result=");
        sb.append(iPublishStream);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
    }

    @Override // X.C0P20
    public final long LIZIZ(String interactId, String message, MessageConfig config) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendUserMessage message ");
        sb.append(message);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        return this.LIZ.sendUserMessage(interactId, message, config);
    }

    @Override // X.C0P20
    public final void LJ(String uid, StreamIndex streamIndex, MediaStreamType mediaStreamType) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(mediaStreamType, "mediaStreamType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeStream uid ");
        sb.append(uid);
        sb.append(" streamIndex ");
        sb.append(streamIndex);
        sb.append(" streamType ");
        sb.append(mediaStreamType);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        this.LIZ.subscribeStream(uid, streamIndex, mediaStreamType);
    }

    @Override // X.C0P20
    public final int LJIIJJI(String str, StreamIndex streamIndex, RemoteVideoConfig remoteVideoConfig) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVideoConfig userId ");
        sb.append(str);
        sb.append(" streamIndex ");
        sb.append(streamIndex);
        sb.append(" remoteVideoConfig ");
        sb.append(remoteVideoConfig);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        return this.LIZ.setRemoteVideoConfig(str, streamIndex, remoteVideoConfig);
    }

    @Override // X.C0P20
    public final void LJIILIIL(String uid, StreamIndex streamIndex, MediaStreamType mediaStreamType) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(mediaStreamType, "mediaStreamType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsubscribeStream uid ");
        sb.append(uid);
        sb.append(" streamIndex ");
        sb.append(streamIndex);
        sb.append(" streamType ");
        sb.append(mediaStreamType);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        this.LIZ.unsubscribeStream(uid, streamIndex, mediaStreamType);
    }

    @Override // X.C0P20
    public final int LJIIL(String token, UserInfo userInfo, boolean z, RTCRoomConfig roomConfig) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(roomConfig, "roomConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinRoom token ");
        sb.append(token);
        sb.append(" userInfo ");
        sb.append(userInfo);
        sb.append(" userVisibility");
        sb.append(z);
        sb.append(" roomConfig ");
        sb.append(roomConfig);
        C0P9S.LIZJ("RTCRoomWrapper", StringBuilderCache.release(sb));
        return this.LIZ.joinRoom(token, userInfo, z, roomConfig);
    }
}
