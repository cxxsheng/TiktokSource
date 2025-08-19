package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C599902Fm {
    public static final Object LIZ(Object obj) {
        if (obj instanceof Integer) {
            return Long.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof Float)) {
            return obj;
        }
        return Double.valueOf(((Number) obj).floatValue());
    }

    public static final JSONArray LJII(List<? extends Object> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public static final List<Object> LIZIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof Long) {
                arrayList.add(objOpt);
            } else if (objOpt instanceof Double) {
                arrayList.add(objOpt);
            } else if (objOpt instanceof Float) {
                arrayList.add(Double.valueOf(((Number) objOpt).floatValue()));
            } else if (objOpt instanceof Integer) {
                arrayList.add(Long.valueOf(((Number) objOpt).intValue()));
            } else if (objOpt instanceof String) {
                arrayList.add(objOpt);
            } else if (objOpt instanceof JSONObject) {
                arrayList.add(LIZJ((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                arrayList.add(LIZIZ((JSONArray) objOpt));
            } else if (objOpt instanceof Boolean) {
                arrayList.add(objOpt);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public static final List<String> LIZLLL(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof Long) {
                arrayList.add(objOpt.toString());
            } else if (objOpt instanceof Double) {
                arrayList.add(objOpt.toString());
            } else if (objOpt instanceof Float) {
                arrayList.add(String.valueOf(((Number) objOpt).floatValue()));
            } else if (objOpt instanceof Integer) {
                arrayList.add(String.valueOf(((Number) objOpt).intValue()));
            } else if (objOpt instanceof String) {
                arrayList.add(objOpt);
            } else if (objOpt instanceof JSONObject) {
                arrayList.add(objOpt.toString());
            } else if (objOpt instanceof JSONArray) {
                arrayList.add(objOpt.toString());
            } else if (objOpt instanceof Boolean) {
                arrayList.add(objOpt.toString());
            }
        }
        return arrayList;
    }

    public static final JSONObject LJI(Map<String, ?> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Long) {
                jSONObject.put(key, ((Number) value).longValue());
            } else if (value instanceof Float) {
                jSONObject.put(key, ((Number) value).floatValue());
            } else if (value instanceof Integer) {
                jSONObject.put(key, ((Number) value).intValue());
            } else if (value instanceof Double) {
                jSONObject.put(key, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                jSONObject.put(key, value);
            } else if (value instanceof Boolean) {
                jSONObject.put(key, ((Boolean) value).booleanValue());
            }
        }
        return jSONObject;
    }

    public static final Map<String, Object> LIZJ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object objOpt = jSONObject.opt(key);
            if (objOpt instanceof Long) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, objOpt);
            } else if (objOpt instanceof Double) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, objOpt);
            } else if (objOpt instanceof Float) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, Double.valueOf(((Number) objOpt).floatValue()));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, Long.valueOf(((Number) objOpt).intValue()));
            } else if (objOpt instanceof String) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, objOpt);
            } else if (objOpt instanceof JSONObject) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, LIZJ((JSONObject) objOpt));
            } else if (objOpt instanceof JSONArray) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, LIZIZ((JSONArray) objOpt));
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, objOpt);
            } else {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, null);
            }
        }
        return linkedHashMap;
    }

    public static final JSONArray LJ(List<?> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Float) {
                jSONArray.put(((Number) obj).floatValue());
            } else if (obj instanceof Long) {
                jSONArray.put(((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                jSONArray.put(((Number) obj).intValue());
            } else if (obj instanceof Double) {
                jSONArray.put(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                jSONArray.put(obj);
            } else if (obj instanceof Boolean) {
                jSONArray.put(((Boolean) obj).booleanValue());
            } else if (obj instanceof Map) {
                if (obj != null) {
                    jSONArray.put(LJFF((Map) obj));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                }
            } else if (obj instanceof List) {
                LJ((List) obj);
            }
        }
        return jSONArray;
    }

    public static final JSONObject LJFF(Map<String, ?> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Long) {
                jSONObject.put(key, ((Number) value).longValue());
            } else if (value instanceof Float) {
                jSONObject.put(key, ((Number) value).floatValue());
            } else if (value instanceof Integer) {
                jSONObject.put(key, ((Number) value).intValue());
            } else if (value instanceof Double) {
                jSONObject.put(key, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                jSONObject.put(key, value);
            } else if (value instanceof Boolean) {
                jSONObject.put(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Map) {
                jSONObject.put(key, LJFF((Map) value));
            } else if (value instanceof List) {
                jSONObject.put(key, LJ((List) value));
            }
        }
        return jSONObject;
    }
}
