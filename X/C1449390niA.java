package X;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0niA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449390niA extends ActivityBaseTimeMonitor {
    public static final /* synthetic */ int LJI = 0;
    public boolean LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    public final void LJII() {
        LIZLLL("CORE_SCHEMA_END");
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final String LIZIZ() {
        if (this.LIZJ) {
            return "ttlive_core_schema_handle_duration";
        }
        return "ttlive_schema_process_duration";
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LIZJ() {
        JSONObject jSONObject = new JSONObject();
        String str = this.LIZLLL;
        if (str != null) {
            ActivityBaseTimeMonitor.LJFF(jSONObject, "schema_uri", str);
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LIZ() {
        JSONObject jSONObject = new JSONObject();
        if (this.LIZJ) {
            String str = this.LJFF;
            if (str != null) {
                ActivityBaseTimeMonitor.LJFF(jSONObject, "core_schema_name", str);
            }
        } else {
            String str2 = this.LJ;
            if (str2 != null) {
                ActivityBaseTimeMonitor.LJFF(jSONObject, "schema_host", str2);
                return jSONObject;
            }
        }
        return jSONObject;
    }

    public final void LJIIIIZZ(String schemaName) {
        Intrinsics.checkNotNullParameter(schemaName, "schemaName");
        if (!LiveInfraSettingKeys.LIVE_ACTIVIY_TIME_MONITOR_SWITCH.getValue().booleanValue()) {
            return;
        }
        this.LJFF = schemaName;
        this.LIZJ = true;
        this.LJ = null;
        LIZLLL("CORE_SCHEMA_START");
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LJ(Map<String, Long> timeEventMap) {
        Intrinsics.checkNotNullParameter(timeEventMap, "timeEventMap");
        JSONObject jSONObject = new JSONObject();
        if (this.LIZJ) {
            Long l = timeEventMap.get("CORE_SCHEMA_START");
            Long l2 = timeEventMap.get("CORE_SCHEMA_END");
            if (l != null && l2 != null) {
                long jLongValue = l2.longValue();
                long jLongValue2 = l.longValue();
                if (jLongValue2 > 0 && jLongValue > 0 && jLongValue >= jLongValue2) {
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "core_schema_cost_time", Long.valueOf(jLongValue - jLongValue2));
                }
            }
        } else {
            Long l3 = timeEventMap.get("HANDLE_SCHEMA_START");
            Long l4 = timeEventMap.get("GET_HANDLER_START");
            if (l3 != null && l4 != null) {
                long jLongValue3 = l4.longValue();
                long jLongValue4 = l3.longValue();
                if (jLongValue4 > 0 && jLongValue3 > 0 && jLongValue3 >= jLongValue4) {
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "get_handler_start_cost_time", Long.valueOf(jLongValue3 - jLongValue4));
                }
            }
            Long l5 = timeEventMap.get("GET_HANDLER_START");
            Long l6 = timeEventMap.get("GET_HANDLER_END");
            if (l5 != null && l6 != null) {
                long jLongValue5 = l6.longValue();
                long jLongValue6 = l5.longValue();
                if (jLongValue6 > 0 && jLongValue5 > 0 && jLongValue5 >= jLongValue6) {
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "get_handler_cost_time", Long.valueOf(jLongValue5 - jLongValue6));
                }
            }
            Long l7 = timeEventMap.get("GET_HANDLER_END");
            Long l8 = timeEventMap.get("START_HANDLE");
            if (l7 != null && l8 != null) {
                long jLongValue7 = l8.longValue();
                long jLongValue8 = l7.longValue();
                if (jLongValue8 > 0 && jLongValue7 > 0 && jLongValue7 >= jLongValue8) {
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "start_handle_cost_time", Long.valueOf(jLongValue7 - jLongValue8));
                }
            }
            Long l9 = timeEventMap.get("START_HANDLE");
            Long l10 = timeEventMap.get("END_HANDLE_METHOD");
            if (l9 != null && l10 != null) {
                long jLongValue9 = l10.longValue();
                long jLongValue10 = l9.longValue();
                if (jLongValue10 > 0 && jLongValue9 > 0 && jLongValue9 >= jLongValue10) {
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "handle_method_cost_time", Long.valueOf(jLongValue9 - jLongValue10));
                }
            }
            Long l11 = timeEventMap.get("HANDLE_SCHEMA_START");
            Long l12 = timeEventMap.get("END_HANDLE_METHOD");
            if (l11 != null && l12 != null) {
                long jLongValue11 = l12.longValue();
                long jLongValue12 = l11.longValue();
                if (jLongValue12 > 0 && jLongValue11 > 0 && jLongValue11 >= jLongValue12) {
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "total_cost_time", Long.valueOf(jLongValue11 - jLongValue12));
                    return jSONObject;
                }
            }
        }
        return jSONObject;
    }
}
