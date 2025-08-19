package X;

import com.ss.bytertc.engine.SubscribeConfig;
import com.ss.bytertc.engine.data.AVSyncEvent;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0P2H, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2H extends IRTCRoomEventHandlerEx {
    public Function2<? super String, ? super HashMap<String, Object>, Unit> LIZ;

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public void onAVSyncEvent(StreamKey streamKey, AVSyncEvent aVSyncEvent) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onAVSyncEvent", MapsKt__MapsKt.hashMapOf(TuplesKt.to("key", streamKey), TuplesKt.to("eventCode", aVSyncEvent)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onStreamPublishSuccess(String str, StreamIndex streamIndex, boolean z) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onStreamPublishSuccess", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uid", str), TuplesKt.to("streamIndex", streamIndex), TuplesKt.to("isScreen", Boolean.valueOf(z))));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onStreamStateChanged(StreamKey streamKey, int i, String str) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onStreamStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", streamKey), TuplesKt.to("state", Integer.valueOf(i)), TuplesKt.to("extraInfo", str)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onUserPublishStream(RemoteStreamKey remoteStreamKey, boolean z, MediaStreamType mediaStreamType) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserPublishStream", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", remoteStreamKey), TuplesKt.to("isScreen", Boolean.valueOf(z)), TuplesKt.to("type", mediaStreamType)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onUserUnpublishStream(RemoteStreamKey remoteStreamKey, MediaStreamType mediaStreamType, StreamRemoveReason streamRemoveReason) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onUserUnpublishStream", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", remoteStreamKey), TuplesKt.to("type", mediaStreamType), TuplesKt.to(MiPushCommandMessage.KEY_REASON, streamRemoveReason)));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
    public final void onStreamSubscribed(int i, String str, StreamIndex streamIndex, SubscribeConfig subscribeConfig) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke("onStreamSubscribed", MapsKt__MapsKt.hashMapOf(TuplesKt.to("stateCode", Integer.valueOf(i)), TuplesKt.to("userId", str), TuplesKt.to("streamIndex", streamIndex), TuplesKt.to("info", subscribeConfig)));
        }
    }
}
