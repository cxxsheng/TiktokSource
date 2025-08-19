package X;

import com.bytedance.android.live.core.activity.ActivityHybridMonitor$ContainerType;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0aaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944770aaG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, Integer num, String str, String str2) {
        String str3;
        Map<String, String> map;
        if (ActivityMonitor.enableSLReport()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str2);
            jSONObject.put("room_id", str);
            jSONObject.put("biz_id", num);
            jSONObject.put("msg", "onFallback");
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter == null || (map = filter.getMap()) == null || (str3 = map.get("enter_from_merge")) == null) {
                str3 = "";
            }
            if (!C459601jr.LIZ(str3)) {
                str3 = "";
            }
            ActivityMonitor.report("ttlive_activity_downgrade_webView", i, jSONObject, "", str3, null, "");
        }
    }

    public static void LIZIZ(int i, String str, ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType, String str2, int i2, String str3, String str4, String str5, long j) {
        String type;
        String str6;
        String str7;
        String type2;
        Map<String, String> map;
        Map<String, String> map2;
        String str8 = str4;
        String str9 = "";
        if (ActivityMonitor.enableSLReport()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str8);
            jSONObject.put("room_id", str3);
            jSONObject.put("biz_id", i2);
            jSONObject.put("msg", str);
            jSONObject.put("live_activity", str5);
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter == null || (map2 = filter.getMap()) == null || (str6 = map2.get("enter_method")) == null) {
                str6 = "";
            }
            if (filter == null || (map = filter.getMap()) == null || (str7 = map.get("enter_from_merge")) == null) {
                str7 = "";
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status_code", i);
            if (activityHybridMonitor$ContainerType != null) {
                type2 = activityHybridMonitor$ContainerType.getType();
            } else {
                type2 = null;
            }
            jSONObject2.put("category_1", type2);
            jSONObject2.put("category_2", str2);
            jSONObject2.put("enter_method", str6);
            jSONObject2.put("enter_from_merge", str7);
            jSONObject2.put("short_touch_type", i2);
            ActivityMonitor.report("ttlive_activity_short_touch_container_show", jSONObject2, null, jSONObject);
        }
        if (ActivityMonitor.enableTEAReport()) {
            HashMap map3 = new HashMap();
            if (str8 == null) {
                str8 = "";
            }
            map3.put("url", str8);
            map3.put("icon_name", String.valueOf(i2));
            map3.put("status_code", String.valueOf(i));
            map3.put("tti", String.valueOf(j));
            if (activityHybridMonitor$ContainerType != null && (type = activityHybridMonitor$ContainerType.getType()) != null) {
                str9 = type;
            }
            map3.put("container_type", str9);
            MiddlewareLiveLogger.inst().sendLog("short_touch_icon_show", map3, IRoom.class, C274780Aj3.class);
        }
    }
}
