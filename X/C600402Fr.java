package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02Fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C600402Fr {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(JSONArray json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ArrayList arrayList = new ArrayList();
        int length = json.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = json.opt(i);
            if (objOpt instanceof Long) {
                arrayList.add(Long.valueOf(json.optLong(i)));
            } else if (objOpt instanceof Double) {
                arrayList.add(Double.valueOf(json.optDouble(i)));
            } else if (objOpt instanceof Integer) {
                arrayList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(json, i)));
            } else if (objOpt instanceof String) {
                arrayList.add(json.optString(i));
            } else if (objOpt instanceof JSONObject) {
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "json.optJSONObject(index)");
                arrayList.add(LIZIZ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(i);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "json.optJSONArray(index)");
                arrayList.add(LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                arrayList.add(Boolean.valueOf(json.optBoolean(i)));
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public static Map LIZIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object objOpt = json.opt(key);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Long.valueOf(json.optLong(key)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Double.valueOf(json.optDouble(key)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Integer.valueOf(json.optInt(key)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, json.optString(key));
            } else if (objOpt instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(key);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "json.optJSONObject(key)");
                linkedHashMap.put(key, LIZIZ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(key);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "json.optJSONArray(key)");
                linkedHashMap.put(key, LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Boolean.valueOf(json.optBoolean(key)));
            } else {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, null);
            }
        }
        return linkedHashMap;
    }
}
