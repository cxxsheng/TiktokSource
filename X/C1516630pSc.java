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

/* renamed from: X.0pSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516630pSc {
    public static final /* synthetic */ int LIZ = 0;

    public static WritableArray LIZ(JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        WritableArray writableArrayCreateArray = Arguments.createArray();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jsonArray.get(i);
            if (!(obj instanceof Float) && !(obj instanceof Double)) {
                if (obj instanceof Long) {
                    writableArrayCreateArray.pushDouble(JSONArrayProtectorUtils.getLong(jsonArray, i));
                } else if (obj instanceof Number) {
                    writableArrayCreateArray.pushInt(JSONArrayProtectorUtils.getInt(jsonArray, i));
                } else if (obj instanceof String) {
                    writableArrayCreateArray.pushString(JSONArrayProtectorUtils.getString(jsonArray, i));
                } else if (obj instanceof Boolean) {
                    writableArrayCreateArray.pushBoolean(JSONArrayProtectorUtils.getBoolean(jsonArray, i));
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jsonArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    writableArrayCreateArray.pushMap(LIZIZ(jSONObject));
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray = JSONArrayProtectorUtils.getJSONArray(jsonArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                    writableArrayCreateArray.pushArray(LIZ(jSONArray));
                } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                    writableArrayCreateArray.pushNull();
                }
            } else {
                writableArrayCreateArray.pushDouble(JSONArrayProtectorUtils.getDouble(jsonArray, i));
            }
        }
        Intrinsics.checkNotNull(writableArrayCreateArray);
        return writableArrayCreateArray;
    }

    public static WritableMap LIZIZ(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        WritableMap writableMapCreateMap = Arguments.createMap();
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
            String str = next;
            Object obj = jsonObject.get(str);
            if (!(obj instanceof Float) && !(obj instanceof Double)) {
                if (obj instanceof Long) {
                    writableMapCreateMap.putDouble(str, JSONObjectProtectorUtils.getLong(jsonObject, str));
                } else if (obj instanceof Number) {
                    writableMapCreateMap.putInt(str, JSONObjectProtectorUtils.getInt(jsonObject, str));
                } else if (obj instanceof String) {
                    writableMapCreateMap.putString(str, JSONObjectProtectorUtils.getString(jsonObject, str));
                } else if (obj instanceof Boolean) {
                    writableMapCreateMap.putBoolean(str, JSONObjectProtectorUtils.getBoolean(jsonObject, str));
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jsonObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    writableMapCreateMap.putMap(str, LIZIZ(jSONObject));
                } else if (obj instanceof JSONArray) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jsonObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                    writableMapCreateMap.putArray(str, LIZ(jSONArray));
                } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                    writableMapCreateMap.putNull(str);
                }
            } else {
                writableMapCreateMap.putDouble(str, JSONObjectProtectorUtils.getDouble(jsonObject, str));
            }
        }
        Intrinsics.checkNotNull(writableMapCreateMap);
        return writableMapCreateMap;
    }
}
