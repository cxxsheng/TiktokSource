package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.lynx.jsbridge.Arguments;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pSW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516570pSW {
    public static final /* synthetic */ int LIZ = 0;

    public static WritableArray LIZ(JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        WritableArray writableArray = Arguments.createArray();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jsonArray.get(i);
            if (!(obj instanceof Float) && !(obj instanceof Double)) {
                if (obj instanceof Long) {
                    writableArray.pushDouble(JSONArrayProtectorUtils.getLong(jsonArray, i));
                } else if (obj instanceof Number) {
                    writableArray.pushInt(JSONArrayProtectorUtils.getInt(jsonArray, i));
                } else if (obj instanceof String) {
                    writableArray.pushString(JSONArrayProtectorUtils.getString(jsonArray, i));
                } else if (obj instanceof Boolean) {
                    writableArray.pushBoolean(JSONArrayProtectorUtils.getBoolean(jsonArray, i));
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jsonArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonArray.getJSONObject(i)");
                    writableArray.pushMap(LIZIZ(jSONObject));
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray = JSONArrayProtectorUtils.getJSONArray(jsonArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonArray.getJSONArray(i)");
                    writableArray.pushArray(LIZ(jSONArray));
                } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                    writableArray.pushNull();
                }
            } else {
                writableArray.pushDouble(JSONArrayProtectorUtils.getDouble(jsonArray, i));
            }
        }
        Intrinsics.checkNotNullExpressionValue(writableArray, "writableArray");
        return writableArray;
    }

    public static WritableMap LIZIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        WritableMap writableMap = Arguments.createMap();
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
            String str = next;
            Object obj = jsonObject.get(str);
            if (!(obj instanceof Float) && !(obj instanceof Double)) {
                if (obj instanceof Long) {
                    writableMap.putDouble(str, JSONObjectProtectorUtils.getLong(jsonObject, str));
                } else if (obj instanceof Number) {
                    writableMap.putInt(str, JSONObjectProtectorUtils.getInt(jsonObject, str));
                } else if (obj instanceof String) {
                    writableMap.putString(str, JSONObjectProtectorUtils.getString(jsonObject, str));
                } else if (obj instanceof Boolean) {
                    writableMap.putBoolean(str, JSONObjectProtectorUtils.getBoolean(jsonObject, str));
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jsonObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject.getJSONObject(key)");
                    writableMap.putMap(str, LIZIZ(jSONObject));
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jsonObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonObject.getJSONArray(key)");
                    writableMap.putArray(str, LIZ(jSONArray));
                } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                    writableMap.putNull(str);
                }
            } else {
                writableMap.putDouble(str, JSONObjectProtectorUtils.getDouble(jsonObject, str));
            }
        }
        Intrinsics.checkNotNullExpressionValue(writableMap, "writableMap");
        return writableMap;
    }
}
