package X;

import com.bytedance.android.live.profile.monitor.LifecycleType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BZS {
    public static void LIZ(Map map) {
        C0BZV c0bzv = C0BZV.LIZ;
        map.put("delay_time", String.valueOf(c0bzv.getValue().LIZ()));
        map.put("sampling", String.valueOf(c0bzv.getValue().LJII()));
        map.put("predict_pre_request", C279740Ar3.LIZIZ(c0bzv.getValue().LJFF()));
        map.put("predict_delay_time", String.valueOf(c0bzv.getValue().LJ()));
    }

    @JvmStatic
    public static void LIZJ(ProfileMonitor profileMonitor, ComponentType componentType, LifecycleType lifecycleType, Function0 action) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(lifecycleType, "lifecycleType");
        Intrinsics.checkNotNullParameter(action, "action");
        if (profileMonitor != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            action.invoke();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Map map = (Map) ((LinkedHashMap) profileMonitor.LJ).get(componentType);
            if (map == null) {
                profileMonitor.LJ.put(componentType, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(lifecycleType, Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis))));
                return;
            } else {
                map.put(lifecycleType, Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                return;
            }
        }
        action.invoke();
    }

    public static void LIZIZ(long j, String preRequestUid, String currentId, String anchorId, String logId) {
        Intrinsics.checkNotNullParameter(preRequestUid, "preRequestUid");
        Intrinsics.checkNotNullParameter(currentId, "currentId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("pre_uid", String.valueOf(preRequestUid)), TuplesKt.to("current_id", currentId), TuplesKt.to("anchor_id", anchorId), TuplesKt.to("room_id", String.valueOf(j)), TuplesKt.to("log_id", logId));
        LIZ(mapMutableMapOf);
        MiddlewareLiveLogger.inst().sendLog("livesdk_profile_pre_request_success", mapMutableMapOf, new Object[0]);
    }
}
