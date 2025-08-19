package X;

import com.ss.bytertc.engine.IWTNStreamEventHandler;
import com.ss.bytertc.engine.data.DataMessageSourceType;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.WTNPlayState;
import com.ss.bytertc.engine.data.WTNPlayStateChangeReason;
import com.ss.bytertc.engine.data.WTNPushState;
import com.ss.bytertc.engine.data.WTNPushStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteAudioState;
import com.ss.bytertc.engine.data.WTNRemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteVideoState;
import com.ss.bytertc.engine.data.WTNRemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RemoteAudioStats;
import com.ss.bytertc.engine.type.RemoteVideoStats;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P43, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P43 implements IWTNStreamEventHandler {
    public Function2<? super String, ? super HashMap<String, Object>, Unit> LIZ;

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNFirstRemoteAudioFrame(String str) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        function2.invoke("onWTNFirstRemoteAudioFrame", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamId", String.valueOf(str))));
    }

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNFirstRemoteVideoFrameDecoded(String str, VideoFrameInfo videoFrameInfo) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("streamId", String.valueOf(str));
        Object obj = videoFrameInfo;
        if (videoFrameInfo == null) {
            obj = new Object();
        }
        pairArr[1] = TuplesKt.to("info", obj);
        function2.invoke("onWTNFirstRemoteVideoFrameDecoded", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNRemoteAudioStats(String str, RemoteAudioStats remoteAudioStats) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("streamId", String.valueOf(str));
        Object obj = remoteAudioStats;
        if (remoteAudioStats == null) {
            obj = new Object();
        }
        pairArr[1] = TuplesKt.to("stats", obj);
        function2.invoke("onWTNRemoteAudioStats", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNRemoteVideoStats(String str, RemoteVideoStats remoteVideoStats) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("streamId", String.valueOf(str));
        Object obj = remoteVideoStats;
        if (remoteVideoStats == null) {
            obj = new Object();
        }
        pairArr[1] = TuplesKt.to("stats", obj);
        function2.invoke("onWTNRemoteVideoStats", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNDataMessageReceived(String str, ByteBuffer byteBuffer, DataMessageSourceType dataMessageSourceType) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("streamId", String.valueOf(str));
        Object obj = byteBuffer;
        if (byteBuffer == null) {
            obj = new Object();
        }
        pairArr[1] = TuplesKt.to("message", obj);
        Object obj2 = dataMessageSourceType;
        if (dataMessageSourceType == null) {
            obj2 = new Object();
        }
        pairArr[2] = TuplesKt.to("sourceType", obj2);
        function2.invoke("onWTNDataMessageReceived", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNRemoteAudioStateChanged(String str, WTNRemoteAudioState wTNRemoteAudioState, WTNRemoteAudioStateChangeReason wTNRemoteAudioStateChangeReason) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("streamId", String.valueOf(str));
        Object obj = wTNRemoteAudioState;
        if (wTNRemoteAudioState == null) {
            obj = new Object();
        }
        pairArr[1] = TuplesKt.to("state", obj);
        Object obj2 = wTNRemoteAudioStateChangeReason;
        if (wTNRemoteAudioStateChangeReason == null) {
            obj2 = new Object();
        }
        pairArr[2] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, obj2);
        function2.invoke("onWTNRemoteAudioStateChanged", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNRemoteVideoStateChanged(String str, WTNRemoteVideoState wTNRemoteVideoState, WTNRemoteVideoStateChangeReason wTNRemoteVideoStateChangeReason) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("streamId", String.valueOf(str));
        Object obj = wTNRemoteVideoState;
        if (wTNRemoteVideoState == null) {
            obj = new Object();
        }
        pairArr[1] = TuplesKt.to("state", obj);
        Object obj2 = wTNRemoteVideoStateChangeReason;
        if (wTNRemoteVideoStateChangeReason == null) {
            obj2 = new Object();
        }
        pairArr[2] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, obj2);
        function2.invoke("onWTNRemoteVideoStateChanged", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNSEIMessageReceived(String str, int i, ByteBuffer byteBuffer) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("streamId", String.valueOf(str));
        pairArr[1] = TuplesKt.to("channelId", String.valueOf(i));
        Object obj = byteBuffer;
        if (byteBuffer == null) {
            obj = new Object();
        }
        pairArr[2] = TuplesKt.to("message", obj);
        function2.invoke("onWTNSEIMessageReceived", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNPlayStateChanged(String str, WTNPlayState wTNPlayState, WTNPlayState wTNPlayState2, WTNPlayStateChangeReason wTNPlayStateChangeReason, int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("streamId", String.valueOf(str));
        Object obj = wTNPlayState;
        if (wTNPlayState == null) {
            obj = new Object();
        }
        pairArr[1] = TuplesKt.to("oldState", obj);
        Object obj2 = wTNPlayState2;
        if (wTNPlayState2 == null) {
            obj2 = new Object();
        }
        pairArr[2] = TuplesKt.to("newState", obj2);
        Object obj3 = wTNPlayStateChangeReason;
        if (wTNPlayStateChangeReason == null) {
            obj3 = new Object();
        }
        pairArr[3] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, obj3);
        pairArr[4] = TuplesKt.to("elapse", Integer.valueOf(i));
        function2.invoke("onWTNPlayStateChanged", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
    public final void onWTNPushStateChanged(String str, WTNPushState wTNPushState, WTNPushState wTNPushState2, WTNPushStateChangeReason wTNPushStateChangeReason, int i) {
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcWtnHandler");
            function2 = null;
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("streamId", String.valueOf(str));
        Object obj = wTNPushState;
        if (wTNPushState == null) {
            obj = new Object();
        }
        pairArr[1] = TuplesKt.to("oldState", obj);
        Object obj2 = wTNPushState2;
        if (wTNPushState2 == null) {
            obj2 = new Object();
        }
        pairArr[2] = TuplesKt.to("newState", obj2);
        Object obj3 = wTNPushStateChangeReason;
        if (wTNPushStateChangeReason == null) {
            obj3 = new Object();
        }
        pairArr[3] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, obj3);
        pairArr[4] = TuplesKt.to("elapse", Integer.valueOf(i));
        function2.invoke("onWTNPushStateChanged", MapsKt__MapsKt.hashMapOf(pairArr));
    }
}
