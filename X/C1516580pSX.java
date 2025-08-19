package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516580pSX {
    public static final JavaOnlyArray LIZ(JSONArray jSONArray) {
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
                    javaOnlyArray.pushMap(LIZIZ(jSONObject));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray2 = JSONArrayProtectorUtils.getJSONArray(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(i)");
                    javaOnlyArray.pushArray(LIZ(jSONArray2));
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

    public static final JavaOnlyMap LIZIZ(JSONObject jSONObject) {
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
                    javaOnlyMap.putMap(str, LIZIZ(jSONObject2));
                } else if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                    Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(key)");
                    javaOnlyMap.putArray(str, LIZ(jSONArray));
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
