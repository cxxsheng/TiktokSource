package X;

import com.bytedance.bdp.serviceapi.hostimpl.rtc.BdpNetworkQualityStats;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom;
import com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoomEventHandler;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AVSyncState;
import com.ss.bytertc.engine.data.PublishState;
import com.ss.bytertc.engine.data.PublishStateChangeReason;
import com.ss.bytertc.engine.data.SubscribeState;
import com.ss.bytertc.engine.data.SubscribeStateChangeReason;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0P2F, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2F implements IBdpRtcRoom {
    public RTCRoom LIZ;
    public final List<IBdpRtcRoomEventHandler> LIZIZ = new CopyOnWriteArrayList();

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final void clearRtcRoomEventHandler() {
        ((CopyOnWriteArrayList) this.LIZIZ).clear();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final void destroy() {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            rTCRoom.destroy();
            this.LIZ = null;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final int leaveRoom() {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            return rTCRoom.leaveRoom();
        }
        return -1001;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final void removeRtcRoomEventHandler(IBdpRtcRoomEventHandler iBdpRtcRoomEventHandler) {
        ((CopyOnWriteArrayList) this.LIZIZ).remove(iBdpRtcRoomEventHandler);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final int setUserVisibility(boolean z) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            return rTCRoom.setUserVisibility(z);
        }
        return -1001;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final int updateToken(String str) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            return rTCRoom.updateToken(str);
        }
        return -1001;
    }

    public C0P2F(RTCRoom rTCRoom) {
        this.LIZ = rTCRoom;
        this.LIZ.setRTCRoomEventHandler(new IRTCRoomEventHandler() { // from class: X.0P8a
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
            public final void onStreamPublishSuccess(String str, boolean z) {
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
            public final void onPublishPrivilegeTokenWillExpire() {
                super.onPublishPrivilegeTokenWillExpire();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onTokenWillExpire() {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onTokenWillExpire();
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserJoined(UserInfo userInfo) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onUserJoined(userInfo.getUid());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserLeave(String str, int i) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onUserLeave(str, i);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onNetworkQuality(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
                ArrayList<BdpNetworkQualityStats> arrayList;
                BdpNetworkQualityStats bdpNetworkQualityStats = null;
                if (networkQualityStatsArr != null) {
                    arrayList = new ArrayList<>();
                    for (NetworkQualityStats networkQualityStats2 : networkQualityStatsArr) {
                        arrayList.add(new BdpNetworkQualityStats(networkQualityStats2.uid, networkQualityStats2.fractionLost, networkQualityStats2.rtt, networkQualityStats2.totalBandwidth, networkQualityStats2.txQuality, networkQualityStats2.rxQuality));
                    }
                } else {
                    arrayList = null;
                }
                if (networkQualityStats != null) {
                    bdpNetworkQualityStats = new BdpNetworkQualityStats(networkQualityStats.uid, networkQualityStats.fractionLost, networkQualityStats.rtt, networkQualityStats.totalBandwidth, networkQualityStats.txQuality, networkQualityStats.rxQuality);
                }
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onNetworkQuality(bdpNetworkQualityStats, arrayList);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserPublishScreenAudio(String str, String str2, boolean z) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onUserPublishScreenVideo(str, str2, z);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserPublishScreenVideo(String str, String str2, boolean z) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onUserPublishScreenVideo(str, str2, z);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserPublishStreamAudio(String str, String str2, boolean z) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onUserPublishStreamAudio(str, str2, z);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onUserPublishStreamVideo(String str, String str2, boolean z) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onUserPublishStreamVideo(str, str2, z);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onAudioPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onPublishStreamStateChanged(true, false, true, str, str2, publishState.value(), publishStateChangeReason.value());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onAudioSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onSubscribeStreamStateChanged(true, false, false, str, str2, subscribeState.value(), subscribeStateChangeReason.value());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onRoomStateChangedWithReason(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onRoomStateChanged(str, str2, roomState.value(), roomStateChangeReason.value());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onScreenAudioPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onPublishStreamStateChanged(true, false, false, str, str2, publishState.value(), publishStateChangeReason.value());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onScreenAudioSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onSubscribeStreamStateChanged(true, false, true, str, str2, subscribeState.value(), subscribeStateChangeReason.value());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onScreenVideoPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onPublishStreamStateChanged(false, true, true, str, str2, publishState.value(), publishStateChangeReason.value());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onScreenVideoSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onSubscribeStreamStateChanged(false, true, true, str, str2, subscribeState.value(), subscribeStateChangeReason.value());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onVideoPublishStateChanged(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onPublishStreamStateChanged(false, true, false, str, str2, publishState.value(), publishStateChangeReason.value());
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
            public final void onVideoSubscribeStateChanged(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.LIZIZ).iterator();
                while (it.hasNext()) {
                    ((IBdpRtcRoomEventHandler) it.next()).onSubscribeStreamStateChanged(false, true, false, str, str2, subscribeState.value(), subscribeStateChangeReason.value());
                }
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final void addRtcRoomEventHandler(IBdpRtcRoomEventHandler iBdpRtcRoomEventHandler) {
        if (!((CopyOnWriteArrayList) this.LIZIZ).contains(iBdpRtcRoomEventHandler)) {
            ((CopyOnWriteArrayList) this.LIZIZ).add(iBdpRtcRoomEventHandler);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final void publishScreen(int i) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO.value == i) {
                rTCRoom.publishScreenAudio(true);
                return;
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO.value == i) {
                rTCRoom.publishScreenVideo(true);
            } else {
                if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH.value != i) {
                    return;
                }
                rTCRoom.publishScreenAudio(true);
                this.LIZ.publishScreenVideo(true);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final int publishStream(int i) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO.value == i) {
                return rTCRoom.publishStreamAudio(true);
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO.value == i) {
                return rTCRoom.publishStreamVideo(true);
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH.value == i) {
                int iPublishStreamAudio = rTCRoom.publishStreamAudio(true);
                if (iPublishStreamAudio == 0) {
                    return this.LIZ.publishStreamVideo(true);
                }
                return iPublishStreamAudio;
            }
            return -1001;
        }
        return -1001;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final void unPublishScreen(int i) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO.value == i) {
                rTCRoom.publishScreenAudio(false);
                return;
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO.value == i) {
                rTCRoom.publishScreenVideo(false);
            } else {
                if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH.value != i) {
                    return;
                }
                rTCRoom.publishScreenAudio(false);
                this.LIZ.publishScreenVideo(false);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final int unPublishStream(int i) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO.value == i) {
                return rTCRoom.publishStreamAudio(false);
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO.value == i) {
                return rTCRoom.publishStreamVideo(false);
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH.value == i) {
                int iPublishStreamAudio = rTCRoom.publishStreamAudio(false);
                if (iPublishStreamAudio == 0) {
                    return this.LIZ.publishStreamVideo(false);
                }
                return iPublishStreamAudio;
            }
            return -1001;
        }
        return -1001;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final void subscribeScreen(String str, int i) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO.value == i) {
                rTCRoom.subscribeScreenAudio(str, true);
                return;
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO.value == i) {
                rTCRoom.subscribeScreenVideo(str, true);
            } else {
                if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH.value != i) {
                    return;
                }
                rTCRoom.subscribeScreenAudio(str, true);
                this.LIZ.subscribeScreenVideo(str, true);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final int subscribeStream(String str, int i) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO.value == i) {
                return rTCRoom.subscribeStreamAudio(str, true);
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO.value == i) {
                return rTCRoom.subscribeStreamVideo(str, true);
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH.value == i) {
                int iSubscribeStreamAudio = rTCRoom.subscribeStreamAudio(str, true);
                if (iSubscribeStreamAudio == 0) {
                    return this.LIZ.subscribeStreamVideo(str, true);
                }
                return iSubscribeStreamAudio;
            }
            return -1001;
        }
        return -1001;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final void unSubscribeScreen(String str, int i) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO.value == i) {
                rTCRoom.subscribeScreenAudio(str, false);
                return;
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO.value == i) {
                rTCRoom.subscribeScreenVideo(str, false);
            } else {
                if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH.value != i) {
                    return;
                }
                rTCRoom.subscribeScreenAudio(str, false);
                this.LIZ.subscribeScreenVideo(str, false);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final int unSubscribeStream(String str, int i) {
        RTCRoom rTCRoom = this.LIZ;
        if (rTCRoom != null) {
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO.value == i) {
                return rTCRoom.subscribeStreamAudio(str, false);
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO.value == i) {
                return rTCRoom.subscribeStreamVideo(str, false);
            }
            if (MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH.value == i) {
                int iSubscribeStreamAudio = rTCRoom.subscribeStreamAudio(str, false);
                if (iSubscribeStreamAudio == 0) {
                    return this.LIZ.subscribeStreamVideo(str, false);
                }
                return iSubscribeStreamAudio;
            }
            return -1001;
        }
        return -1001;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.rtc.IBdpRtcRoom
    public final int joinRoom(String str, String str2, boolean z, boolean z2, int i) {
        if (this.LIZ != null) {
            return this.LIZ.joinRoom(str, new UserInfo(str2, ""), true, new RTCRoomConfig(RoomProfile.fromId(i), z, z, z2, z2));
        }
        return -1001;
    }
}
