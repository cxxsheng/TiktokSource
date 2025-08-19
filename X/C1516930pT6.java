package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableArray;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMapKeySetIterator;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pT6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516930pT6 {
    public static final <T> JavaOnlyArray LIZ(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list instanceof JavaOnlyArray) {
            return (JavaOnlyArray) list;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            javaOnlyArray.add(LJ(it.next()));
        }
        return javaOnlyArray;
    }

    public static final <T> JavaOnlyMap LIZIZ(Map<String, ? extends T> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map instanceof JavaOnlyMap) {
            return (JavaOnlyMap) map;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        for (Map.Entry<String, ? extends T> entry : map.entrySet()) {
            javaOnlyMap.put(entry.getKey(), LJ(entry.getValue()));
        }
        return javaOnlyMap;
    }

    public static final Object LJ(Object obj) {
        if (obj instanceof Map) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
            return LIZIZ((Map) obj);
        }
        if (obj instanceof List) {
            return LIZ((List) obj);
        }
        if (obj instanceof JSONObject) {
            return LJI((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        return LJFF((JSONArray) obj);
    }

    public static final JSONArray LIZJ(ReadableArray readableArray) throws JSONException {
        Intrinsics.checkNotNullParameter(readableArray, "<this>");
        JSONArray jSONArray = new JSONArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray.getType(i);
            if (type != null) {
                switch (C1516980pTB.LIZ[type.ordinal()]) {
                    case 1:
                        jSONArray.put(readableArray.getBoolean(i));
                        break;
                    case 2:
                        jSONArray.put(readableArray.getLong(i));
                        break;
                    case 3:
                        jSONArray.put(readableArray.getDouble(i));
                        break;
                    case 4:
                        jSONArray.put(readableArray.getString(i));
                        break;
                    case 5:
                        ReadableMap map = readableArray.getMap(i);
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(i)");
                        jSONArray.put(LIZLLL(map));
                        break;
                    case 6:
                        ReadableArray array = readableArray.getArray(i);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(i)");
                        jSONArray.put(LIZJ(array));
                        break;
                    case 7:
                        jSONArray.put(JSONObject.NULL);
                        break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to convert type in ReadableMap: ");
            sb.append(type);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return jSONArray;
    }

    public static final JSONObject LIZLLL(ReadableMap readableMap) throws JSONException {
        Intrinsics.checkNotNullParameter(readableMap, "<this>");
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = readableMap.getType(strNextKey);
            if (type != null) {
                switch (C1516980pTB.LIZ[type.ordinal()]) {
                    case 1:
                        jSONObject.put(strNextKey, readableMap.getBoolean(strNextKey));
                        break;
                    case 2:
                        jSONObject.put(strNextKey, readableMap.getLong(strNextKey));
                        break;
                    case 3:
                        jSONObject.put(strNextKey, readableMap.getDouble(strNextKey));
                        break;
                    case 4:
                        jSONObject.put(strNextKey, readableMap.getString(strNextKey));
                        break;
                    case 5:
                        ReadableMap map = readableMap.getMap(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(key)");
                        jSONObject.put(strNextKey, LIZLLL(map));
                        break;
                    case 6:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(key)");
                        jSONObject.put(strNextKey, LIZJ(array));
                        break;
                    case 7:
                        jSONObject.put(strNextKey, JSONObject.NULL);
                        break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to convert type in ReadableMap: ");
            sb.append(type);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        return jSONObject;
    }

    public static final JavaOnlyArray LJFF(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (!(objOpt instanceof Float) && !(objOpt instanceof Double)) {
                if (objOpt instanceof Long) {
                    long j = JSONArrayProtectorUtils.getLong(jSONArray, i);
                    if (j <= 2147483647L && j >= -2147483648L) {
                        javaOnlyArray.pushInt((int) j);
                    } else {
                        javaOnlyArray.pushString(String.valueOf(j));
                    }
                } else if (objOpt instanceof Number) {
                    javaOnlyArray.pushInt(JSONArrayProtectorUtils.getInt(jSONArray, i));
                } else if (objOpt instanceof String) {
                    javaOnlyArray.pushString(JSONArrayProtectorUtils.getString(jSONArray, i));
                } else if (objOpt instanceof Boolean) {
                    javaOnlyArray.pushBoolean(JSONArrayProtectorUtils.getBoolean(jSONArray, i));
                } else if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(i)");
                    javaOnlyArray.pushMap(LJI(jSONObject));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(i)");
                    javaOnlyArray.pushArray(LJFF(jSONArray2));
                } else if (Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                    javaOnlyArray.pushNull();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to convert value ");
                    sb.append(objOpt);
                    sb.append(" of type ");
                    sb.append(objOpt.getClass());
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            } else {
                javaOnlyArray.pushDouble(JSONArrayProtectorUtils.getDouble(jSONArray, i));
            }
        }
        return javaOnlyArray;
    }

    public static final JavaOnlyMap LJI(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
            String str = next;
            Object objOpt = jSONObject.opt(str);
            if (!(objOpt instanceof Float) && !(objOpt instanceof Double)) {
                if (objOpt instanceof Long) {
                    long j = JSONObjectProtectorUtils.getLong(jSONObject, str);
                    if (j <= 2147483647L && j >= -2147483648L) {
                        javaOnlyMap.putInt(str, (int) j);
                    } else {
                        javaOnlyMap.putString(str, String.valueOf(j));
                    }
                } else if (objOpt instanceof Number) {
                    javaOnlyMap.putInt(str, JSONObjectProtectorUtils.getInt(jSONObject, str));
                } else if (objOpt instanceof String) {
                    javaOnlyMap.putString(str, JSONObjectProtectorUtils.getString(jSONObject, str));
                } else if (objOpt instanceof Boolean) {
                    javaOnlyMap.putBoolean(str, JSONObjectProtectorUtils.getBoolean(jSONObject, str));
                } else if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(key)");
                    javaOnlyMap.putMap(str, LJI(jSONObject2));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(key)");
                    javaOnlyMap.putArray(str, LJFF(jSONArray));
                } else if (Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                    javaOnlyMap.putNull(str);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to convert value ");
                    sb.append(objOpt);
                    sb.append(" of type ");
                    sb.append(objOpt.getClass());
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            } else {
                javaOnlyMap.putDouble(str, JSONObjectProtectorUtils.getDouble(jSONObject, str));
            }
        }
        return javaOnlyMap;
    }
}
