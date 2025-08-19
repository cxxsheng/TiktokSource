package X;

import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.PerformanceAlarmMode;
import com.ss.bytertc.engine.type.PerformanceAlarmReason;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteStreamSwitch;
import com.ss.bytertc.engine.type.SourceWantedData;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2K, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2K extends IRTCEngineEventHandlerEx {
    public Function2<? super String, ? super HashMap<String, Object>, Unit> LIZ;

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
    public final void onLocalStreamStats(StreamIndex index, LocalStreamStats stats) {
        Intrinsics.checkNotNullParameter(index, "index");
        Intrinsics.checkNotNullParameter(stats, "stats");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandlerEx");
            function2 = null;
        }
        function2.invoke("onLocalStreamStats", MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", index), TuplesKt.to("stats", stats)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
    public final void onRemoteStreamStats(StreamKey streamKey, RemoteStreamStats stats) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(stats, "stats");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandlerEx");
            function2 = null;
        }
        function2.invoke("onRemoteStreamStats", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", streamKey), TuplesKt.to("stats", stats)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
    public final void onSimulcastSubscribeFallback(StreamKey streamKey, RemoteStreamSwitch event) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(event, "event");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandlerEx");
            function2 = null;
        }
        function2.invoke("onSimulcastSubscribeFallback", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", streamKey), TuplesKt.to("event", event)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
    public final void onAudioFramePlayStateChanged(StreamKey streamKey, String metaData, FirstFramePlayState state) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandlerEx");
            function2 = null;
        }
        function2.invoke("onAudioFramePlayStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", streamKey), TuplesKt.to("metaData", metaData), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
    public final void onAudioFrameSendStateChanged(StreamKey streamKey, String metaData, FirstFrameSendState state) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandlerEx");
            function2 = null;
        }
        function2.invoke("onAudioFrameSendStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", streamKey), TuplesKt.to("metaData", metaData), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
    public final void onVideoFramePlayStateChanged(StreamKey streamKey, String metaData, FirstFramePlayState state) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandlerEx");
            function2 = null;
        }
        function2.invoke("onVideoFramePlayStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", streamKey), TuplesKt.to("metaData", metaData), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
    public final void onVideoFrameSendStateChanged(StreamKey streamKey, String metaData, FirstFrameSendState state) {
        Intrinsics.checkNotNullParameter(streamKey, "streamKey");
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(state, "state");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandlerEx");
            function2 = null;
        }
        function2.invoke("onVideoFrameSendStateChanged", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamKey", streamKey), TuplesKt.to("metaData", metaData), TuplesKt.to("state", state)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
    public final void onPerformanceAlarms(StreamIndex streamIndex, PerformanceAlarmMode mode, PerformanceAlarmReason reason, SourceWantedData data) {
        Intrinsics.checkNotNullParameter(streamIndex, "streamIndex");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(data, "data");
        Function2<? super String, ? super HashMap<String, Object>, Unit> function2 = this.LIZ;
        if (function2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rtcEventHandlerEx");
            function2 = null;
        }
        function2.invoke("onPerformanceAlarms", MapsKt__MapsKt.hashMapOf(TuplesKt.to("streamIndex", streamIndex), TuplesKt.to("mode", mode), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason), TuplesKt.to("data", data)));
    }
}
