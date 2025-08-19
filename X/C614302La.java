package X;

import com.bytedance.ies.abmock.ConfigCenter;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Collection;

/* renamed from: X.02La, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C614302La {
    public static String LIZ(String str) {
        Object objLIZIZ = LIZIZ(str);
        if (objLIZIZ != null) {
            return objLIZIZ.toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZIZ(java.lang.String r11) {
        /*
            r10 = 0
            r5 = r11
            if (r5 != 0) goto L5
            return r10
        L5:
            java.util.Map<java.lang.String, java.lang.Object> r1 = com.ss.android.ugc.aweme.search.op.impl.SearchSettingsImpl.LIZJ
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r5)
            if (r0 == 0) goto L14
            java.lang.Object r0 = r1.get(r5)
            return r0
        L14:
            java.lang.Object r4 = LIZJ(r5)
            java.lang.String r0 = "."
            java.lang.String[] r6 = new java.lang.String[]{r0}
            r7 = 0
            r9 = 6
            r8 = r7
            java.util.List r2 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)
            if (r4 != 0) goto L66
            int r0 = r2.size()
            r1 = 1
            if (r0 <= r1) goto L66
            java.lang.Object r0 = r2.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r4 = LIZJ(r0)
            if (r4 == 0) goto L60
            int r0 = r2.size()
            java.util.List r0 = r2.subList(r1, r0)
            java.util.Iterator r2 = r0.iterator()
        L46:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = r4 instanceof org.json.JSONObject
            if (r0 == 0) goto L60
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            if (r4 == 0) goto L60
            java.lang.Object r4 = r4.opt(r1)
            if (r4 != 0) goto L46
        L60:
            java.util.Map<java.lang.String, java.lang.Object> r0 = com.ss.android.ugc.aweme.search.op.impl.SearchSettingsImpl.LIZJ
            r0.put(r5, r10)
            return r10
        L66:
            java.lang.String r0 = "{}"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L77
            java.lang.String r0 = "[]"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L94
        L77:
            X.0h1x r3 = X.C1192580h1x.LIZIZ
            java.lang.String r1 = "status"
            java.lang.String r0 = "2106282053"
            org.json.JSONObject r2 = r3.put(r10, r1, r0)
            java.lang.String r0 = "key"
            org.json.JSONObject r1 = r3.put(r10, r0, r5)
            java.lang.String r0 = "value"
            r3.put(r1, r0, r4)
            java.lang.String r0 = "search_debug"
            com.bytedance.apm.ApmAgent.monitorEvent(r0, r2, r10, r1)
        L94:
            r10 = r4
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C614302La.LIZIZ(java.lang.String):java.lang.Object");
    }

    public static Object LIZJ(String str) {
        Object valueByKey = ConfigCenter.getInstance().getValueByKey(str, false);
        if (valueByKey == null) {
            return null;
        }
        if (valueByKey instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) valueByKey;
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            if (jsonPrimitive.isNumber()) {
                return Double.valueOf(jsonPrimitive.getAsDouble());
            }
            return jsonPrimitive.getAsString();
        }
        if (valueByKey instanceof JsonArray) {
            C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
            return c1192580h1x.jsonArray(c1192580h1x.toJson(valueByKey));
        }
        if (valueByKey instanceof JsonObject) {
            return C1192580h1x.LIZIZ.anyToJsonObject(valueByKey, null);
        }
        if (!valueByKey.getClass().isPrimitive() && !(valueByKey instanceof Integer) && !(valueByKey instanceof Double) && !(valueByKey instanceof Float) && !(valueByKey instanceof Long) && !(valueByKey instanceof String) && !(valueByKey instanceof Boolean)) {
            if (!valueByKey.getClass().isArray() && !(valueByKey instanceof Collection) && !(valueByKey instanceof Object[])) {
                return C1192580h1x.LIZIZ.anyToJsonObject(valueByKey, null);
            }
            C1192580h1x c1192580h1x2 = C1192580h1x.LIZIZ;
            return c1192580h1x2.jsonArray(c1192580h1x2.toJson(valueByKey));
        }
        return valueByKey;
    }
}
