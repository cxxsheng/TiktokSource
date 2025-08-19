package X;

import android.net.Uri;
import com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481970oYi extends ActivityBaseTimeMonitor {
    public Uri LIZJ;

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final String LIZIZ() {
        return "ttlive_activity_open_container_duration";
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LIZ() {
        String host;
        Uri uri = this.LIZJ;
        String str = null;
        if (uri != null && (host = uri.getHost()) != null) {
            int iHashCode = host.hashCode();
            if (iHashCode != 469921128) {
                if (iHashCode == 1435311181 && host.equals("webcast_webview")) {
                    str = "H5";
                }
            } else if (host.equals("webcast_lynxview")) {
                str = "LYNX";
            }
        }
        JSONObject jSONObject = new JSONObject();
        ActivityBaseTimeMonitor.LJFF(jSONObject, "containerType", str);
        return jSONObject;
    }

    @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
    public final JSONObject LJ(Map<String, Long> timeEventMap) {
        Intrinsics.checkNotNullParameter(timeEventMap, "timeEventMap");
        JSONObject jSONObject = new JSONObject();
        Long l = timeEventMap.get("OPEN_CONTAINER_START");
        Long l2 = timeEventMap.get("PREPARE_DATA");
        if (l != null && l2 != null) {
            long jLongValue = l2.longValue();
            long jLongValue2 = l.longValue();
            if (jLongValue2 > 0 && jLongValue > 0 && jLongValue >= jLongValue2) {
                ActivityBaseTimeMonitor.LJFF(jSONObject, "prepare_data_start_cost_time", Long.valueOf(jLongValue - jLongValue2));
            }
        }
        Long l3 = timeEventMap.get("PREPARE_DATA");
        Long l4 = timeEventMap.get("PREPARE_COMPONENT");
        if (l3 != null && l4 != null) {
            long jLongValue3 = l4.longValue();
            long jLongValue4 = l3.longValue();
            if (jLongValue4 > 0 && jLongValue3 > 0 && jLongValue3 >= jLongValue4) {
                ActivityBaseTimeMonitor.LJFF(jSONObject, "prepare_data_cost_time", Long.valueOf(jLongValue3 - jLongValue4));
            }
        }
        Long l5 = timeEventMap.get("PREPARE_COMPONENT");
        Long l6 = timeEventMap.get("LOAD_URL");
        if (l5 != null && l6 != null) {
            long jLongValue5 = l6.longValue();
            long jLongValue6 = l5.longValue();
            if (jLongValue6 > 0 && jLongValue5 > 0 && jLongValue5 >= jLongValue6) {
                ActivityBaseTimeMonitor.LJFF(jSONObject, "prepare_component_cost_time", Long.valueOf(jLongValue5 - jLongValue6));
            }
        }
        Long l7 = timeEventMap.get("LOAD_URL");
        Long l8 = timeEventMap.get("ON_PAGE_FINISH");
        if (l7 != null && l8 != null) {
            long jLongValue7 = l8.longValue();
            long jLongValue8 = l7.longValue();
            if (jLongValue8 > 0 && jLongValue7 > 0 && jLongValue7 >= jLongValue8) {
                ActivityBaseTimeMonitor.LJFF(jSONObject, "load_url_finish_cost_time", Long.valueOf(jLongValue7 - jLongValue8));
            }
        }
        Long l9 = timeEventMap.get("OPEN_CONTAINER_START");
        Long l10 = timeEventMap.get("ON_PAGE_FINISH");
        if (l9 != null && l10 != null) {
            long jLongValue9 = l10.longValue();
            long jLongValue10 = l9.longValue();
            if (jLongValue10 > 0 && jLongValue9 > 0 && jLongValue9 >= jLongValue10) {
                ActivityBaseTimeMonitor.LJFF(jSONObject, "open_container_cost_time", Long.valueOf(jLongValue9 - jLongValue10));
            }
        }
        return jSONObject;
    }
}
