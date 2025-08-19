package X;

import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import java.util.Iterator;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516320pS7 {
    public static final JavaOnlyArray LIZ(JSONArray jSONArray) {
        int length;
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        if (jSONArray != null && (length = jSONArray.length()) != 0 && length >= 0) {
            int i = 0;
            while (true) {
                Object objOpt = jSONArray.opt(i);
                if (objOpt instanceof JSONObject) {
                    javaOnlyArray.pushMap(LIZIZ((JSONObject) objOpt));
                }
                if (objOpt instanceof JSONArray) {
                    javaOnlyArray.pushArray(LIZ((JSONArray) objOpt));
                }
                if (objOpt instanceof Integer) {
                    javaOnlyArray.pushInt(((Number) objOpt).intValue());
                }
                if (objOpt instanceof String) {
                    javaOnlyArray.pushString((String) objOpt);
                }
                if (objOpt instanceof Long) {
                    javaOnlyArray.pushLong(((Number) objOpt).longValue());
                }
                if (objOpt instanceof Double) {
                    javaOnlyArray.pushDouble(((Number) objOpt).doubleValue());
                }
                if (objOpt instanceof Boolean) {
                    javaOnlyArray.pushBoolean(((Boolean) objOpt).booleanValue());
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return javaOnlyArray;
    }

    public static final JavaOnlyMap LIZIZ(JSONObject jSONObject) {
        Iterator<String> itKeys;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && !StringsKt__StringsKt.isBlank(next)) {
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt instanceof JSONObject) {
                        javaOnlyMap.putMap(next, LIZIZ((JSONObject) objOpt));
                    }
                    if (objOpt instanceof JSONArray) {
                        javaOnlyMap.putArray(next, LIZ((JSONArray) objOpt));
                    }
                    if (objOpt instanceof Integer) {
                        javaOnlyMap.putInt(next, ((Number) objOpt).intValue());
                    }
                    if (objOpt instanceof Long) {
                        javaOnlyMap.putLong(next, ((Number) objOpt).longValue());
                    }
                    if (objOpt instanceof Double) {
                        javaOnlyMap.putDouble(next, ((Number) objOpt).doubleValue());
                    }
                    if (objOpt instanceof String) {
                        javaOnlyMap.putString(next, (String) objOpt);
                    }
                    if (objOpt instanceof Boolean) {
                        javaOnlyMap.putBoolean(next, ((Boolean) objOpt).booleanValue());
                    }
                }
            }
        }
        return javaOnlyMap;
    }
}
