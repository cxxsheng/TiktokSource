package X;

import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import org.json.JSONObject;

/* renamed from: X.19hV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21650619hV {
    public static void LIZ(EventStage eventStage, String str, String str2, JSONObject jSONObject) {
        StageEventType stageEventType;
        if (jSONObject == null || jSONObject.optInt("_applog_sdk_event_stained") <= 0) {
            return;
        }
        long jOptLong = jSONObject.optLong("_applog_sdk_monitor_id");
        long jOptLong2 = jSONObject.optLong("event_v3_reserved_field_time_stamp", System.currentTimeMillis());
        C20469114wQ c20469114wQ = C21657319ia.LIZ;
        String strValueOf = String.valueOf(jOptLong);
        if ("event_v3".equals(str)) {
            stageEventType = StageEventType.V3_EVENT;
        } else {
            stageEventType = StageEventType.V1_EVENT;
        }
        c20469114wQ.LJIILLIIL(eventStage, str2, strValueOf, jOptLong2, stageEventType);
    }
}
