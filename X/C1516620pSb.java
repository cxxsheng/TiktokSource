package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.lynx.jsbridge.Arguments;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pSb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516620pSb {
    public static final JSONArray LIZ(ReadableArray readableArray) throws JSONException {
        Intrinsics.checkNotNullParameter(readableArray, "<this>");
        JSONArray jSONArray = new JSONArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray.getType(i);
            if (type != null) {
                switch (C1516200pRv.LIZ[type.ordinal()]) {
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
                        jSONArray.put(LIZIZ(map));
                        break;
                    case 6:
                        ReadableArray array = readableArray.getArray(i);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(i)");
                        jSONArray.put(LIZ(array));
                        break;
                    case 7:
                        jSONArray.put(JSONObject.NULL);
                        break;
                }
            }
        }
        return jSONArray;
    }

    public static final JSONObject LIZIZ(ReadableMap readableMap) throws JSONException {
        Intrinsics.checkNotNullParameter(readableMap, "<this>");
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableType type = readableMap.getType(strNextKey);
            if (type != null) {
                switch (C1516200pRv.LIZ[type.ordinal()]) {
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
                        jSONObject.put(strNextKey, LIZIZ(map));
                        break;
                    case 6:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(key)");
                        jSONObject.put(strNextKey, LIZ(array));
                        break;
                    case 7:
                        jSONObject.put(strNextKey, JSONObject.NULL);
                        break;
                }
            }
        }
        return jSONObject;
    }

    public static final WritableArray LIZJ(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        WritableArray writableArray = Arguments.createArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (!(objOpt instanceof Float) && !(objOpt instanceof Double)) {
                if (objOpt instanceof Long) {
                    long j = JSONArrayProtectorUtils.getLong(jSONArray, i);
                    if (j <= 2147483647L && j >= -2147483648L) {
                        writableArray.pushInt((int) j);
                    } else {
                        writableArray.pushString(String.valueOf(j));
                    }
                } else if (objOpt instanceof Number) {
                    writableArray.pushInt(JSONArrayProtectorUtils.getInt(jSONArray, i));
                } else if (objOpt instanceof String) {
                    writableArray.pushString(JSONArrayProtectorUtils.getString(jSONArray, i));
                } else if (objOpt instanceof Boolean) {
                    writableArray.pushBoolean(JSONArrayProtectorUtils.getBoolean(jSONArray, i));
                } else if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(i)");
                    writableArray.pushMap(LIZLLL(jSONObject));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(i)");
                    writableArray.pushArray(LIZJ(jSONArray2));
                } else if (Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                    writableArray.pushNull();
                }
            } else {
                writableArray.pushDouble(JSONArrayProtectorUtils.getDouble(jSONArray, i));
            }
        }
        Intrinsics.checkNotNullExpressionValue(writableArray, "writableArray");
        return writableArray;
    }

    public static final WritableMap LIZLLL(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        WritableMap writableMap = Arguments.createMap();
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
                        writableMap.putInt(str, (int) j);
                    } else {
                        writableMap.putString(str, String.valueOf(j));
                    }
                } else if (objOpt instanceof Number) {
                    writableMap.putInt(str, JSONObjectProtectorUtils.getInt(jSONObject, str));
                } else if (objOpt instanceof String) {
                    writableMap.putString(str, JSONObjectProtectorUtils.getString(jSONObject, str));
                } else if (objOpt instanceof Boolean) {
                    writableMap.putBoolean(str, JSONObjectProtectorUtils.getBoolean(jSONObject, str));
                } else if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(key)");
                    writableMap.putMap(str, LIZLLL(jSONObject2));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(key)");
                    writableMap.putArray(str, LIZJ(jSONArray));
                } else if (Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                    writableMap.putNull(str);
                }
            } else {
                writableMap.putDouble(str, JSONObjectProtectorUtils.getDouble(jSONObject, str));
            }
        }
        Intrinsics.checkNotNullExpressionValue(writableMap, "writableMap");
        return writableMap;
    }
}
