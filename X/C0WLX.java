package X;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0WLX, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WLX {
    public static Map<String, Long> LIZ(long j, JSONArray jSONArray, String str, String str2) {
        HashMap map = new HashMap();
        if (jSONArray != null && jSONArray.length() > 0) {
            int i = 0;
            long j2 = -1;
            if ("nocaptcha".equals(str)) {
                HashMap map2 = new HashMap();
                if ("pre_collect".equals(str2)) {
                    long jOptLong = 0;
                    while (i < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            jOptLong += jSONObjectOptJSONObject.optLong("et");
                        }
                        i++;
                    }
                    if (j > 0) {
                        j2 = jOptLong / j;
                    }
                    map2.put("zenith", Long.valueOf(j2));
                } else if ("async_collect".equals(str2)) {
                    long jOptLong2 = 0;
                    while (i < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject2 != null) {
                            jOptLong2 += jSONObjectOptJSONObject2.optLong("t");
                        }
                        i++;
                    }
                    if (j > 0) {
                        j2 = jOptLong2 / j;
                    }
                    map2.put("tranquility", Long.valueOf(j2));
                    return map2;
                }
                return map2;
            }
            if ("nocaptcha_collect".equals(str)) {
                HashMap map3 = new HashMap();
                if ("pre_collect".equals(str2)) {
                    long jOptLong3 = 0;
                    while (i < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject3 != null) {
                            jOptLong3 += jSONObjectOptJSONObject3.optLong("et");
                        }
                        i++;
                    }
                    if (j > 0) {
                        j2 = jOptLong3 % j;
                    }
                    map3.put("renaissance", Long.valueOf(j2));
                } else if ("async_collect".equals(str2)) {
                    long jOptLong4 = 0;
                    while (i < jSONArray.length()) {
                        JSONObject jSONObjectOptJSONObject4 = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject4 != null) {
                            jOptLong4 += jSONObjectOptJSONObject4.optLong("t");
                        }
                        i++;
                    }
                    if (j > 0) {
                        j2 = jOptLong4 % j;
                    }
                    map3.put("miraculous", Long.valueOf(j2));
                    return map3;
                }
                return map3;
            }
        }
        return map;
    }
}
