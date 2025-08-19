package com.alibaba.alibclinkpartner.simple.a;

import android.content.Context;
import com.GlobalProxyLancet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b {
    public static String a(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String a(Map<String, Object> map) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(b(map));
    }

    public static JSONArray a(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object objB : list) {
            if (objB instanceof Map) {
                objB = b((Map) objB);
            }
            jSONArray.put(objB);
        }
        return jSONArray;
    }

    public static JSONArray a(Object[] objArr) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object objB : objArr) {
            if (objB instanceof Map) {
                objB = b((Map) objB);
            }
            jSONArray.put(objB);
        }
        return jSONArray;
    }

    public static boolean a(Context context, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public static JSONObject b(Map<String, ? extends Object> map) throws JSONException {
        String key;
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof Map) {
                        key = entry.getKey();
                        value = b((Map) value);
                    } else if (value instanceof List) {
                        key = entry.getKey();
                        value = a((List) value);
                    } else if (value.getClass().isArray()) {
                        key = entry.getKey();
                        value = a((Object[]) value);
                    } else {
                        key = entry.getKey();
                    }
                    jSONObject.put(key, value);
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
