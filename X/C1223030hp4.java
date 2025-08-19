package X;

import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223030hp4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Integer num, String str, Integer num2, String str2, String str3, String str4, String str5) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", str);
        jSONObject.put("request_status", str2);
        jSONObject.put("load_type", str3);
        jSONObject.put("status", num);
        jSONObject.put("error_code", num2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("request_id", str4);
        jSONObject2.put("filtered_items", str5);
        ApmAgent.monitorEvent("story_page_load_status", jSONObject, null, jSONObject2);
    }

    public static void LIZ(Integer num, String str, Integer num2, String str2, String str3, String str4, String str5) {
        String string;
        HashMap map = new HashMap();
        map.put("enter_from", str);
        map.put("request_status", str2);
        map.put("load_type", str3);
        String string2 = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        map.put("status", string);
        if (num2 != null) {
            string2 = num2.toString();
        }
        map.put("error_code", string2);
        map.put("request_id", str4);
        map.put("filtered_items", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("story_page_load_status", map, "com.ss.android.ugc.aweme.aggregation.story.monitor.StoryMonitorExtensions", "com.ss.android.ugc.aweme.aggregation.story.monitor.StoryMonitorExtensions", "mobStoryPageLoadStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
