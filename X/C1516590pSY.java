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

/* renamed from: X.0pSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516590pSY {
    public static final JSONArray LIZ(ReadableArray readableArray) throws JSONException {
        Intrinsics.checkNotNullParameter(readableArray, "<this>");
        JSONArray jSONArray = new JSONArray();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableType type = readableArray.getType(i);
            if (type != null) {
                switch (C1516160pRr.LIZ[type.ordinal()]) {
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
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                        jSONArray.put(LIZIZ(map));
                        break;
                    case 6:
                        ReadableArray array = readableArray.getArray(i);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(...)");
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
                switch (C1516160pRr.LIZ[type.ordinal()]) {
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
                        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                        jSONObject.put(strNextKey, LIZIZ(map));
                        break;
                    case 6:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        Intrinsics.checkNotNullExpressionValue(array, "getArray(...)");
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
        WritableArray writableArrayCreateArray = Arguments.createArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (!(objOpt instanceof Float) && !(objOpt instanceof Double)) {
                if (objOpt instanceof Long) {
                    long j = JSONArrayProtectorUtils.getLong(jSONArray, i);
                    if (C21203117rW.LIZ.getValue().booleanValue()) {
                        if (j <= 2147483647L && j >= -2147483648L) {
                            writableArrayCreateArray.pushInt((int) j);
                        } else {
                            writableArrayCreateArray.pushString(String.valueOf(j));
                        }
                    } else {
                        writableArrayCreateArray.pushString(String.valueOf(j));
                    }
                } else if (objOpt instanceof Number) {
                    writableArrayCreateArray.pushInt(JSONArrayProtectorUtils.getInt(jSONArray, i));
                } else if (objOpt instanceof String) {
                    writableArrayCreateArray.pushString(JSONArrayProtectorUtils.getString(jSONArray, i));
                } else if (objOpt instanceof Boolean) {
                    writableArrayCreateArray.pushBoolean(JSONArrayProtectorUtils.getBoolean(jSONArray, i));
                } else if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    writableArrayCreateArray.pushMap(LIZLLL(jSONObject));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
                    writableArrayCreateArray.pushArray(LIZJ(jSONArray2));
                } else if (Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                    writableArrayCreateArray.pushNull();
                }
            } else {
                writableArrayCreateArray.pushDouble(JSONArrayProtectorUtils.getDouble(jSONArray, i));
            }
        }
        Intrinsics.checkNotNull(writableArrayCreateArray);
        return writableArrayCreateArray;
    }

    public static final WritableMap LIZLLL(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        WritableMap writableMapCreateMap = Arguments.createMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
            String str = next;
            Object objOpt = jSONObject.opt(str);
            if (!(objOpt instanceof Float) && !(objOpt instanceof Double)) {
                if (objOpt instanceof Long) {
                    long j = JSONObjectProtectorUtils.getLong(jSONObject, str);
                    if (C21203117rW.LIZ.getValue().booleanValue()) {
                        if (j <= 2147483647L && j >= -2147483648L) {
                            writableMapCreateMap.putInt(str, (int) j);
                        } else {
                            writableMapCreateMap.putString(str, String.valueOf(j));
                        }
                    } else {
                        writableMapCreateMap.putString(str, String.valueOf(j));
                    }
                } else if (objOpt instanceof Number) {
                    writableMapCreateMap.putInt(str, JSONObjectProtectorUtils.getInt(jSONObject, str));
                } else if (objOpt instanceof String) {
                    writableMapCreateMap.putString(str, JSONObjectProtectorUtils.getString(jSONObject, str));
                } else if (objOpt instanceof Boolean) {
                    writableMapCreateMap.putBoolean(str, JSONObjectProtectorUtils.getBoolean(jSONObject, str));
                } else if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                    writableMapCreateMap.putMap(str, LIZLLL(jSONObject2));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                    writableMapCreateMap.putArray(str, LIZJ(jSONArray));
                } else if (Intrinsics.areEqual(objOpt, JSONObject.NULL)) {
                    writableMapCreateMap.putNull(str);
                }
            } else {
                writableMapCreateMap.putDouble(str, JSONObjectProtectorUtils.getDouble(jSONObject, str));
            }
        }
        Intrinsics.checkNotNull(writableMapCreateMap);
        return writableMapCreateMap;
    }
}
