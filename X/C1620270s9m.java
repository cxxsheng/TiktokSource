package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveTraceLogger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620270s9m {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("StrategyCepNfa_timer", info);
    }

    public static void LIZIZ(String str, Map map) {
        MiddlewareLiveTraceLogger.inst().LJIIJJI(str, map);
    }

    public static void LIZJ(String roomId, String eventName, String patternName, String reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(patternName, "patternName");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZIZ("StrategyCepNfa_pattern", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", roomId), TuplesKt.to("event_name", eventName), TuplesKt.to("pattern_name", patternName), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
    }

    public static void LIZ(long j, long j2, String roomId, String name, String reason) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZIZ("StrategyCepNfa_flow_remove", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", roomId), TuplesKt.to("nfa_name", name), TuplesKt.to("startTime", Long.valueOf(j)), TuplesKt.to("lastTime", Long.valueOf(j2)), TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
    }
}
