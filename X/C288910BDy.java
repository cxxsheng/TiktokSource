package X;

import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0BDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288910BDy {
    @JvmStatic
    public static final void LIZJ(int i, String str, String str2, JSONObject jSONObject) throws JSONException {
        String str3;
        Map<String, String> map;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("args", jSONObject);
        jSONObject2.put("msg", str);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null || (str3 = map.get("enter_from_merge")) == null) {
            str3 = "";
        }
        if (!C459601jr.LIZ(str3)) {
            str3 = "";
        }
        ActivityMonitor.report("ttlive_jsb_enter_room_result", i, jSONObject2, null, str3, null, str2);
    }

    @JvmStatic
    public static final void LIZ(int i, JsonObject jsonObject, String str, String str2, String str3, String str4) throws JSONException {
        String str5;
        Map<String, String> map;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", str);
        jSONObject.put("params", jsonObject);
        jSONObject.put("msg", str3);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null || (str5 = map.get("enter_from_merge")) == null) {
            str5 = "";
        }
        if (!C459601jr.LIZ(str5)) {
            str5 = "";
        }
        ActivityMonitor.report("ttlive_jsb_fetch_result", i, jSONObject, str2, str5, null, str4);
    }

    @JvmStatic
    public static final void LIZIZ(int i, String str, String str2, String str3, String str4, JSONObject jSONObject) throws JSONException {
        String str5;
        Map<String, String> map;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("url", str);
        jSONObject2.put("params", jSONObject);
        jSONObject2.put("msg", str3);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null || (str5 = map.get("enter_from_merge")) == null) {
            str5 = "";
        }
        if (!C459601jr.LIZ(str5)) {
            str5 = "";
        }
        ActivityMonitor.report("ttlive_jsb_fetch_result", i, jSONObject2, str2, str5, null, str4);
    }
}
