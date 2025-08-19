package com.bytedance.android.annie.param;

import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* loaded from: classes25.dex */
public final class UtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(0));

    public static final GsonMap LJIIIIZZ(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        return new GsonMap(jsonObject);
    }

    public static final Map<String, Object> toImmutableDelegatedMap(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        return new ReadonlyJSONObjectMap(jSONObject);
    }

    public static final Object LJFF(Object obj) {
        if (obj instanceof JSONObject) {
            return new ReadonlyJSONObjectMap((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            final JSONArray jSONArray = (JSONArray) obj;
            return new AbstractList<Object>(jSONArray) { // from class: X.0ocg
                public final JSONArray a;
                public final int b;

                @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
                public final int getSize() {
                    return this.b;
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                public final Object get(int i) {
                    Object objOpt = this.a.opt(i);
                    if (objOpt != null) {
                        return UtilsKt.LJFF(objOpt);
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(jSONArray, "delegate");
                    this.a = jSONArray;
                    this.b = jSONArray.length();
                }
            };
        }
        if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
            return null;
        }
        return obj;
    }

    public static final <T extends JsonElement> String LJII(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        jsonWriter.setLenient(true);
        ((TypeAdapter) LIZ.getValue()).write(jsonWriter, t2);
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringWriter.toString()");
        return string;
    }

    public static final Object LJ(JsonElement jsonElement) {
        if (jsonElement instanceof JsonNull) {
            return null;
        }
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElement;
            Intrinsics.checkNotNullParameter(jsonObject, "<this>");
            return new JsGsonMap(jsonObject);
        }
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray) jsonElement;
            Intrinsics.checkNotNullParameter(jsonArray, "<this>");
            return new GsonList(jsonArray);
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isNumber()) {
                Number asNumber = jsonPrimitive.getAsNumber();
                if (!(asNumber instanceof LazilyParsedNumber)) {
                    return asNumber;
                }
                return Double.valueOf(asNumber.doubleValue());
            }
            if (jsonPrimitive.isString()) {
                return jsonPrimitive.getAsString();
            }
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown JsonPrimitive type: ");
            sb.append(jsonElement.getClass().getCanonicalName());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unknown JsonElement type: ");
        sb2.append(jsonElement.getClass().getCanonicalName());
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public static final Object LJI(JsonElement jsonElement) {
        if (jsonElement instanceof JsonNull) {
            return null;
        }
        if (jsonElement instanceof JsonObject) {
            return LJIIIIZZ((JsonObject) jsonElement);
        }
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray) jsonElement;
            Intrinsics.checkNotNullParameter(jsonArray, "<this>");
            return new GsonList(jsonArray);
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isNumber()) {
                return jsonPrimitive.getAsNumber();
            }
            if (jsonPrimitive.isString()) {
                return jsonPrimitive.getAsString();
            }
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown JsonPrimitive type: ");
            sb.append(jsonElement.getClass().getCanonicalName());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unknown JsonElement type: ");
        sb2.append(jsonElement.getClass().getCanonicalName());
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public static final JSONArray LIZ(JSONArray jSONArray, JSONArray jSONArray2, JSONObject jSONObject) throws JSONException {
        int length;
        int iOptInt = jSONObject.optInt("_length", -1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("_filter_keys");
        if (iOptInt > -1) {
            length = RangesKt___RangesKt.coerceAtMost(iOptInt, jSONArray.length());
        } else {
            length = jSONArray.length();
        }
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (objOpt instanceof JSONObject) {
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    LIZIZ((JSONObject) objOpt, jSONObject2, jSONObjectOptJSONObject);
                    objOpt = jSONObject2;
                }
                jSONArray2.put(objOpt);
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArray3 = (JSONArray) objOpt;
                if (jSONObjectOptJSONObject != null) {
                    JSONArray jSONArray4 = new JSONArray();
                    LIZ(jSONArray3, jSONArray4, jSONObjectOptJSONObject);
                    jSONArray3 = jSONArray4;
                }
                jSONArray2.put(jSONArray3);
            } else {
                jSONArray2.put(objOpt);
            }
        }
        return jSONArray2;
    }

    public static final JSONObject LIZIZ(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        Iterator<String> itKeys = jSONObject3.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "filterParams.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof JSONObject) {
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject(next);
                JSONObject jSONObject4 = (JSONObject) objOpt;
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObject5 = new JSONObject();
                    LIZIZ(jSONObject4, jSONObject5, jSONObjectOptJSONObject);
                    jSONObject4 = jSONObject5;
                }
                jSONObject2.put(next, jSONObject4);
            } else if (objOpt instanceof JSONArray) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject(next);
                JSONArray jSONArray = (JSONArray) objOpt;
                if (jSONObjectOptJSONObject2 != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    LIZ(jSONArray, jSONArray2, jSONObjectOptJSONObject2);
                    jSONArray = jSONArray2;
                }
                jSONObject2.put(next, jSONArray);
            } else {
                jSONObject2.put(next, objOpt);
            }
        }
        return jSONObject2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(org.json.JSONArray r9, org.json.JSONStringer r10, org.json.JSONObject r11) throws org.json.JSONException {
        /*
            r10.array()
            r1 = -1
            if (r11 == 0) goto L5e
            java.lang.String r0 = "_length"
            int r6 = r11.optInt(r0, r1)
            java.lang.String r0 = "_filter_keys"
            org.json.JSONObject r7 = r11.optJSONObject(r0)
        L12:
            if (r6 > r1) goto L18
            int r6 = r9.length()
        L18:
            r5 = 0
        L19:
            if (r5 >= r6) goto L61
            java.lang.Object r8 = r9.opt(r5)
            boolean r0 = r8 instanceof org.json.JSONObject
            if (r0 == 0) goto L2b
            org.json.JSONObject r8 = (org.json.JSONObject) r8
            LIZLLL(r8, r10, r7)
        L28:
            int r5 = r5 + 1
            goto L19
        L2b:
            boolean r0 = r8 instanceof org.json.JSONArray
            if (r0 == 0) goto L35
            org.json.JSONArray r8 = (org.json.JSONArray) r8
            LIZJ(r8, r10, r7)
            goto L28
        L35:
            if (r8 == 0) goto L3b
            boolean r0 = r8 instanceof java.lang.Long
            if (r0 == 0) goto L5a
        L3b:
            r0 = r8
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L5a
            long r3 = r0.longValue()
            r1 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L52
            r1 = -2147483648(0xffffffff80000000, double:NaN)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L5a
        L52:
            java.lang.String r0 = r8.toString()
            r10.value(r0)
            goto L28
        L5a:
            r10.value(r8)
            goto L28
        L5e:
            r6 = -1
            r7 = 0
            goto L12
        L61:
            r10.endArray()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.param.UtilsKt.LIZJ(org.json.JSONArray, org.json.JSONStringer, org.json.JSONObject):void");
    }

    public static final void LIZLLL(JSONObject jSONObject, JSONStringer stringer, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys;
        Long l;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(stringer, "stringer");
        stringer.object();
        if (jSONObject2 == null || (itKeys = jSONObject2.keys()) == null) {
            itKeys = jSONObject.keys();
        }
        Intrinsics.checkNotNullExpressionValue(itKeys, "filterParams?.keys() ?: keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            JSONObject jSONObjectOptJSONObject = null;
            if (objOpt instanceof JSONObject) {
                stringer.key(next);
                JSONObject jSONObject3 = (JSONObject) objOpt;
                if (jSONObject2 != null) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                }
                LIZLLL(jSONObject3, stringer, jSONObjectOptJSONObject);
            } else if (objOpt instanceof JSONArray) {
                stringer.key(next);
                JSONArray jSONArray = (JSONArray) objOpt;
                if (jSONObject2 != null) {
                    jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                }
                LIZJ(jSONArray, stringer, jSONObjectOptJSONObject);
            } else {
                if ((objOpt == null || (objOpt instanceof Long)) && (l = (Long) objOpt) != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue >= 2147483647L || jLongValue <= -2147483648L) {
                        stringer.key(next).value(objOpt.toString());
                    }
                }
                stringer.key(next).value(objOpt);
            }
        }
        stringer.endObject();
    }
}
