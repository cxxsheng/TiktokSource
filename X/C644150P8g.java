package X;

import android.content.Context;
import android.view.TextureView;
import com.ss.bytertc.engine.IAudioFrameObserver;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.RTCStream;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.data.AVSyncState;
import com.ss.bytertc.engine.data.AudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.SubscribeState;
import com.ss.bytertc.engine.data.SubscribeStateChangeReason;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.ss.bytertc.engine.utils.IAudioFrame;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0P8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644150P8g {
    public final Context LIZ;
    public final InterfaceC644110P8c LIZIZ;
    public final InterfaceC644140P8f LIZJ;
    public final InterfaceC644200P8l LIZLLL;
    public RTCEngine LJ;
    public RTCRoomImpl LJFF;
    public C644160P8h LJI;
    public List<C644130P8e> LJII;
    public List<C644130P8e> LJIIIIZZ;
    public TextureView LJIIIZ;
    public final C644270P8s LJIIJ;
    public final C644120P8d LJIIJJI;
    public final C644100P8b LJIIL;
    public final C644180P8j LJIILIIL;

    public final void LIZ() {
        RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.LIVE, false, false, false, false);
        C644160P8h c644160P8h = this.LJI;
        C644160P8h c644160P8h2 = null;
        if (c644160P8h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c644160P8h = null;
        }
        String str = c644160P8h.LIZLLL;
        C644160P8h c644160P8h3 = this.LJI;
        if (c644160P8h3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c644160P8h3 = null;
        }
        String str2 = c644160P8h3.LJFF;
        if (str2 == null) {
            str2 = "";
        }
        UserInfo userInfoCreate = UserInfo.create(str, str2);
        RTCRoomImpl rTCRoomImpl = this.LJFF;
        if (rTCRoomImpl != null) {
            C644160P8h c644160P8h4 = this.LJI;
            if (c644160P8h4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                c644160P8h2 = c644160P8h4;
            }
            Integer numValueOf = Integer.valueOf(rTCRoomImpl.joinRoom(c644160P8h2.LIZIZ, userInfoCreate, true, rTCRoomConfig));
            if (numValueOf != null) {
                numValueOf.intValue();
            }
        }
    }

    public final void LIZIZ(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C644160P8h c644160P8h = this.LJI;
        if (c644160P8h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c644160P8h = null;
        }
        RemoteStreamKey remoteStreamKey = new RemoteStreamKey(c644160P8h.LIZJ, uid, StreamIndex.STREAM_INDEX_MAIN);
        RTCEngine rTCEngine = this.LJ;
        if (rTCEngine != null) {
            rTCEngine.setRemoteAudioPlaybackVolume(remoteStreamKey, i);
        }
    }

    public final void LIZJ(String str, TextureView textureView) {
        RTCEngine rTCEngine = this.LJ;
        if (rTCEngine != null) {
            VideoCanvas videoCanvas = new VideoCanvas();
            videoCanvas.renderView = textureView;
            videoCanvas.renderMode = 1;
            C644160P8h c644160P8h = this.LJI;
            if (c644160P8h == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
                c644160P8h = null;
            }
            rTCEngine.setRemoteVideoCanvas(new RemoteStreamKey(c644160P8h.LIZJ, str, StreamIndex.STREAM_INDEX_MAIN), videoCanvas);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0P8d] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0P8b] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0P8j] */
    public C644150P8g(Context mContext, C0P90 c0p90, C644310P8w c644310P8w, C0P99 c0p99) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mContext;
        this.LIZIZ = c0p90;
        this.LIZJ = c644310P8w;
        this.LIZLLL = c0p99;
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIJ = new C644270P8s(16000, 1);
        this.LJIIJJI = new IRTCEngineEventHandler() { // from class: X.0P8d
            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onWarning(int i) {
                super.onWarning(i);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onError(int i) {
                super.onError(i);
                InterfaceC644110P8c interfaceC644110P8c = this.a.LIZIZ;
                if (interfaceC644110P8c != null) {
                    interfaceC644110P8c.LIZJ(i);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstLocalAudioFrame(StreamIndex streamIndex) {
                super.onFirstLocalAudioFrame(streamIndex);
                InterfaceC644140P8f interfaceC644140P8f = this.a.LIZJ;
                if (interfaceC644140P8f != null) {
                    interfaceC644140P8f.LJ();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
                String str;
                super.onFirstRemoteAudioFrame(remoteStreamKey);
                InterfaceC644140P8f interfaceC644140P8f = this.a.LIZJ;
                if (interfaceC644140P8f != null) {
                    if (remoteStreamKey == null || (str = remoteStreamKey.userId) == null) {
                        str = "";
                    }
                    interfaceC644140P8f.onFirstRemoteAudioFrame(str);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onLocalAudioPropertiesReport(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
                super.onLocalAudioPropertiesReport(localAudioPropertiesInfoArr);
                if (localAudioPropertiesInfoArr != null && localAudioPropertiesInfoArr.length != 0) {
                    LocalAudioPropertiesInfo localAudioPropertiesInfo = localAudioPropertiesInfoArr[0];
                    C644160P8h c644160P8h = this.a.LJI;
                    if (c644160P8h == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("config");
                        c644160P8h = null;
                    }
                    String str = c644160P8h.LIZLLL;
                    AudioPropertiesInfo audioPropertiesInfo = localAudioPropertiesInfo.audioPropertiesInfo;
                    this.a.LJII = CollectionsKt__CollectionsKt.mutableListOf(new C644130P8e(str, audioPropertiesInfo.linearVolume, audioPropertiesInfo.vad));
                    C644150P8g c644150P8g = this.a;
                    List<C644130P8e> list = c644150P8g.LJII;
                    List<C644130P8e> list2 = c644150P8g.LJIIIIZZ;
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list);
                    arrayList.addAll(list2);
                    InterfaceC644140P8f interfaceC644140P8f = this.a.LIZJ;
                    if (interfaceC644140P8f != null) {
                        interfaceC644140P8f.LIZJ(arrayList);
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onLogReport(String str, JSONObject jSONObject) {
                super.onLogReport(str, jSONObject);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onFirstRemoteVideoFrameRendered(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
                super.onFirstRemoteVideoFrameRendered(remoteStreamKey, videoFrameInfo);
                InterfaceC644140P8f interfaceC644140P8f = this.a.LIZJ;
                if (interfaceC644140P8f != null) {
                    interfaceC644140P8f.LIZ();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onSEIMessageReceived(RemoteStreamKey remoteStreamKey, ByteBuffer byteBuffer) {
                InterfaceC644140P8f interfaceC644140P8f;
                if (remoteStreamKey != null && byteBuffer != null && (interfaceC644140P8f = this.a.LIZJ) != null) {
                    interfaceC644140P8f.LIZIZ(remoteStreamKey, byteBuffer);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onRemoteAudioPropertiesReport(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr, int i) {
                super.onRemoteAudioPropertiesReport(remoteAudioPropertiesInfoArr, i);
                if (remoteAudioPropertiesInfoArr == null) {
                    return;
                }
                C644150P8g c644150P8g = this.a;
                ArrayList arrayList = new ArrayList(remoteAudioPropertiesInfoArr.length);
                for (RemoteAudioPropertiesInfo info : remoteAudioPropertiesInfoArr) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    String userId = info.streamKey.userId;
                    Intrinsics.checkNotNullExpressionValue(userId, "userId");
                    AudioPropertiesInfo audioPropertiesInfo = info.audioPropertiesInfo;
                    arrayList.add(new C644130P8e(userId, audioPropertiesInfo.linearVolume, audioPropertiesInfo.vad));
                }
                c644150P8g.LJIIIIZZ = arrayList;
                C644150P8g c644150P8g2 = this.a;
                List<C644130P8e> list = c644150P8g2.LJII;
                List<C644130P8e> list2 = c644150P8g2.LJIIIIZZ;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(list);
                arrayList2.addAll(list2);
                InterfaceC644140P8f interfaceC644140P8f = this.a.LIZJ;
                if (interfaceC644140P8f != null) {
                    interfaceC644140P8f.LIZJ(arrayList2);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onRemoteVideoStateChanged(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
                super.onRemoteVideoStateChanged(remoteStreamKey, remoteVideoState, remoteVideoStateChangeReason);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onAudioDeviceStateChanged(String str, AudioDeviceType audioDeviceType, int i, int i2) {
                InterfaceC644140P8f interfaceC644140P8f;
                super.onAudioDeviceStateChanged(str, audioDeviceType, i, i2);
                if (i2 != 0 || audioDeviceType != AudioDeviceType.AUDIO_DEVICE_TYPE_CAPTURE_DEVICE) {
                    return;
                }
                if (i != 1) {
                    if (i == 2 && (interfaceC644140P8f = this.a.LIZJ) != null) {
                        interfaceC644140P8f.LIZLLL();
                        return;
                    }
                    return;
                }
                InterfaceC644140P8f interfaceC644140P8f2 = this.a.LIZJ;
                if (interfaceC644140P8f2 == null) {
                    return;
                }
                interfaceC644140P8f2.LIZLLL();
            }
        };
        this.LJIIL = new IRTCRoomEventHandler() { // from class: X.0P8b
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
            public final void onVideoStreamBanned(String str, boolean z) {
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserJoined(UserInfo userInfo) {
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                InterfaceC644110P8c interfaceC644110P8c = this.LIZ.LIZIZ;
                if (interfaceC644110P8c != null) {
                    interfaceC644110P8c.LIZ(userInfo.uid);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomMessageReceived(String str, String str2) {
                super.onRoomMessageReceived(str, str2);
                InterfaceC644110P8c interfaceC644110P8c = this.LIZ.LIZIZ;
                if (interfaceC644110P8c != null) {
                    interfaceC644110P8c.onRoomMessageReceived(str, str2);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserLeave(String str, int i) {
                InterfaceC644110P8c interfaceC644110P8c = this.LIZ.LIZIZ;
                if (interfaceC644110P8c != null) {
                    interfaceC644110P8c.LIZIZ(str);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserMessageReceived(String str, String str2) {
                InterfaceC644110P8c interfaceC644110P8c = this.LIZ.LIZIZ;
                if (interfaceC644110P8c != null) {
                    interfaceC644110P8c.onUserMessageReceived(str, str2);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserMessageSendResult(long j, int i) {
                InterfaceC644110P8c interfaceC644110P8c = this.LIZ.LIZIZ;
                if (interfaceC644110P8c != null) {
                    interfaceC644110P8c.onUserMessageSendResult(j, i);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onVideoSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
                Integer numValueOf;
                super.onVideoSubscribeStateChanged(str, str2, subscribeState, subscribeStateChangeReason);
                InterfaceC644110P8c interfaceC644110P8c = this.LIZ.LIZIZ;
                if (interfaceC644110P8c != null) {
                    if (subscribeState != null) {
                        numValueOf = Integer.valueOf(subscribeState.value());
                    } else {
                        numValueOf = null;
                    }
                    if (subscribeStateChangeReason != null) {
                        subscribeStateChangeReason.value();
                    }
                    interfaceC644110P8c.LJI(numValueOf, str2);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
                InterfaceC644110P8c interfaceC644110P8c;
                InterfaceC644110P8c interfaceC644110P8c2;
                String strName;
                if (roomState == RoomState.LEFT) {
                    this.LIZ.getClass();
                    InterfaceC644110P8c interfaceC644110P8c3 = this.LIZ.LIZIZ;
                    if (interfaceC644110P8c3 != null) {
                        if (roomStateChangeReason == null || (strName = roomStateChangeReason.name()) == null) {
                            strName = "未知原因";
                        }
                        interfaceC644110P8c3.LJFF(strName);
                        return;
                    }
                    return;
                }
                if (roomState == RoomState.JOIN_SUCCESS) {
                    this.LIZ.getClass();
                    if (str == null || str2 == null || (interfaceC644110P8c2 = this.LIZ.LIZIZ) == null) {
                        return;
                    }
                    interfaceC644110P8c2.LIZLLL(str, str2);
                    return;
                }
                if (roomState != RoomState.JOIN_FAILED) {
                    return;
                }
                this.LIZ.getClass();
                if (roomStateChangeReason == null || (interfaceC644110P8c = this.LIZ.LIZIZ) == null) {
                    return;
                }
                interfaceC644110P8c.LJ(roomStateChangeReason.value(), roomStateChangeReason.name());
            }
        };
        this.LJIILIIL = new IAudioFrameObserver() { // from class: X.0P8j
            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onCaptureMixedAudioFrame(IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onMixedAudioFrame(IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onPlaybackAudioFrame(IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRemoteUserAudioFrame(RemoteStreamKey remoteStreamKey, IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRecordAudioFrame(IAudioFrame iAudioFrame) {
                if (iAudioFrame == null || iAudioFrame.getDataBuffer() == null) {
                    return;
                }
                C2179691ACe c2179691ACeLIZJ = C643510P5u.LIZJ(iAudioFrame);
                ByteBuffer dataBuffer = iAudioFrame.getDataBuffer();
                Intrinsics.checkNotNullExpressionValue(dataBuffer, "getDataBuffer(...)");
                byte[] bArrLIZIZ = C643510P5u.LIZIZ(dataBuffer);
                Intrinsics.checkNotNullParameter(bArrLIZIZ, "<this>");
                ByteBuffer.wrap(bArrLIZIZ).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(new short[bArrLIZIZ.length / 2]);
                c2179691ACeLIZJ.LJFF = C643510P5u.LIZ(r2) / 60.0f;
                InterfaceC644200P8l interfaceC644200P8l = this.LIZ.LIZLLL;
                if (interfaceC644200P8l != null) {
                    interfaceC644200P8l.LIZ(c2179691ACeLIZJ);
                }
            }
        };
    }
}
