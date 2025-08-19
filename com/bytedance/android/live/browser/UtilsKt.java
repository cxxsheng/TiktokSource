package com.bytedance.android.live.browser;

import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.StringWriter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class UtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(245));

    public static final GsonMap LIZLLL(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        return new GsonMap(jsonObject);
    }

    public static final Object LIZ(Object obj) {
        if (obj instanceof JSONObject) {
            return new ReadonlyJSONObjectMap((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            final JSONArray jSONArray = (JSONArray) obj;
            return new AbstractList<Object>(jSONArray) { // from class: X.0ocf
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
                        return UtilsKt.LIZ(objOpt);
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

    public static final <T extends JsonElement> String LIZJ(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        jsonWriter.setLenient(true);
        ((TypeAdapter) LIZ.getValue()).write(jsonWriter, t2);
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final Object LIZIZ(JsonElement jsonElement) {
        if (jsonElement instanceof JsonNull) {
            return null;
        }
        if (jsonElement instanceof JsonObject) {
            return LIZLLL((JsonObject) jsonElement);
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
}
