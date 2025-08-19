package X;

import com.ss.bytertc.engine.SubscribeConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import java.lang.ref.WeakReference;

/* renamed from: X.0P2C, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2C extends IRTCRoomEventHandlerEx {
    public final WeakReference<IRTCRoomEventHandlerEx> LIZ;

    public final IRTCRoomEventHandlerEx LIZ() {
        WeakReference<IRTCRoomEventHandlerEx> weakReference = this.LIZ;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public C0P2C(IRTCRoomEventHandlerEx iRTCRoomEventHandlerEx) {
        this.LIZ = new WeakReference<>(iRTCRoomEventHandlerEx);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onStreamPublishSuccess(String str, StreamIndex streamIndex, boolean z) {
        IRTCRoomEventHandlerEx iRTCRoomEventHandlerExLIZ = LIZ();
        if (iRTCRoomEventHandlerExLIZ != null) {
            iRTCRoomEventHandlerExLIZ.onStreamPublishSuccess(str, streamIndex, z);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onStreamStateChanged(StreamKey streamKey, int i, String str) {
        IRTCRoomEventHandlerEx iRTCRoomEventHandlerExLIZ = LIZ();
        if (iRTCRoomEventHandlerExLIZ != null) {
            iRTCRoomEventHandlerExLIZ.onStreamStateChanged(streamKey, i, str);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onUserPublishStream(RemoteStreamKey remoteStreamKey, boolean z, MediaStreamType mediaStreamType) {
        IRTCRoomEventHandlerEx iRTCRoomEventHandlerExLIZ = LIZ();
        if (iRTCRoomEventHandlerExLIZ != null) {
            iRTCRoomEventHandlerExLIZ.onUserPublishStream(remoteStreamKey, z, mediaStreamType);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onUserUnpublishStream(RemoteStreamKey remoteStreamKey, MediaStreamType mediaStreamType, StreamRemoveReason streamRemoveReason) {
        IRTCRoomEventHandlerEx iRTCRoomEventHandlerExLIZ = LIZ();
        if (iRTCRoomEventHandlerExLIZ != null) {
            iRTCRoomEventHandlerExLIZ.onUserUnpublishStream(remoteStreamKey, mediaStreamType, streamRemoveReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onStreamSubscribed(int i, String str, StreamIndex streamIndex, SubscribeConfig subscribeConfig) {
        IRTCRoomEventHandlerEx iRTCRoomEventHandlerExLIZ = LIZ();
        if (iRTCRoomEventHandlerExLIZ != null) {
            iRTCRoomEventHandlerExLIZ.onStreamSubscribed(i, str, streamIndex, subscribeConfig);
        }
    }
}
