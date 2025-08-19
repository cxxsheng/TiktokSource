package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.lynx.jsbridge.Arguments;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pSV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516560pSV {
    @JvmStatic
    public static WritableArray LIZ(JSONArray jSONArray) throws JSONException {
        WritableArray writableArray = Arguments.createArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (!(obj instanceof Float) && !(obj instanceof Double)) {
                if (obj instanceof Long) {
                    writableArray.pushDouble(JSONArrayProtectorUtils.getLong(jSONArray, i));
                } else if (obj instanceof Number) {
                    writableArray.pushInt(JSONArrayProtectorUtils.getInt(jSONArray, i));
                } else if (obj instanceof String) {
                    writableArray.pushString(JSONArrayProtectorUtils.getString(jSONArray, i));
                } else if (obj instanceof Boolean) {
                    writableArray.pushBoolean(JSONArrayProtectorUtils.getBoolean(jSONArray, i));
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkExpressionValueIsNotNull(jSONObject, "jsonArray.getJSONObject(i)");
                    writableArray.pushMap(LIZIZ(jSONObject));
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i);
                    Intrinsics.checkExpressionValueIsNotNull(jSONArray2, "jsonArray.getJSONArray(i)");
                    writableArray.pushArray(LIZ(jSONArray2));
                } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                    writableArray.pushNull();
                }
            } else {
                writableArray.pushDouble(JSONArrayProtectorUtils.getDouble(jSONArray, i));
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(writableArray, "writableArray");
        return writableArray;
    }

    @JvmStatic
    public static WritableMap LIZIZ(JSONObject jSONObject) throws JSONException {
        WritableMap writableMap = Arguments.createMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                String str = next;
                Object obj = jSONObject.get(str);
                if (!(obj instanceof Float) && !(obj instanceof Double)) {
                    if (obj instanceof Long) {
                        writableMap.putDouble(str, JSONObjectProtectorUtils.getLong(jSONObject, str));
                    } else if (obj instanceof Number) {
                        writableMap.putInt(str, JSONObjectProtectorUtils.getInt(jSONObject, str));
                    } else if (obj instanceof String) {
                        writableMap.putString(str, JSONObjectProtectorUtils.getString(jSONObject, str));
                    } else if (obj instanceof Boolean) {
                        writableMap.putBoolean(str, JSONObjectProtectorUtils.getBoolean(jSONObject, str));
                    } else if (obj instanceof JSONObject) {
                        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, str);
                        Intrinsics.checkExpressionValueIsNotNull(jSONObject2, "jsonObject.getJSONObject(key)");
                        writableMap.putMap(str, LIZIZ(jSONObject2));
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                        Intrinsics.checkExpressionValueIsNotNull(jSONArray, "jsonObject.getJSONArray(key)");
                        writableMap.putArray(str, LIZ(jSONArray));
                    } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                        writableMap.putNull(str);
                    }
                } else {
                    writableMap.putDouble(str, JSONObjectProtectorUtils.getDouble(jSONObject, str));
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(writableMap, "writableMap");
        return writableMap;
    }

    @JvmStatic
    public static WritableArray LIZJ(List list) {
        WritableArray createArray = Arguments.createArray();
        for (Object obj : list) {
            if (obj instanceof Integer) {
                createArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                createArray.pushLong(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                createArray.pushDouble(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                createArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                createArray.pushString((String) obj);
            } else if (obj instanceof JSONObject) {
                createArray.pushMap(LIZIZ((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                createArray.pushArray(LIZ((JSONArray) obj));
            } else if (obj instanceof List) {
                createArray.pushArray(LIZJ((List) obj));
            } else if (obj instanceof Map) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    if (entry.getKey() instanceof String) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (entry2.getValue() != null) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                createArray.pushMap(LIZLLL(linkedHashMap2));
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(createArray, "createArray");
        return createArray;
    }

    @JvmStatic
    public static WritableMap LIZLLL(Map map) {
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                createMap.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Long) {
                createMap.putLong(str, ((Number) value).longValue());
            } else if (value instanceof Float) {
                createMap.putDouble(str, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                createMap.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                createMap.putString(str, (String) value);
            } else if (value instanceof JSONObject) {
                createMap.putMap(str, LIZIZ((JSONObject) value));
            } else if (value instanceof JSONArray) {
                createMap.putArray(str, LIZ((JSONArray) value));
            } else if (value instanceof List) {
                createMap.putArray(str, LIZJ((List) value));
            } else if (value instanceof Map) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry2 : ((Map) value).entrySet()) {
                    if (entry2.getKey() instanceof String) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    if (entry3.getValue() != null) {
                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                    }
                }
                createMap.putMap(str, LIZLLL(linkedHashMap2));
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(createMap, "createMap");
        return createMap;
    }
}
