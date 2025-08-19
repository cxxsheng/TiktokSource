package com.bytedance.android.live.core.setting.v2.helper;

import X.C937280aOB;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.LinkedTreeMap;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class MapDeserializerDoubleAsIntFix implements JsonDeserializer<Map<String, Object>> {
    public final Object LIZ(JsonElement jsonElement) {
        if (jsonElement.isJsonArray()) {
            ArrayList arrayList = new ArrayList();
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            if (asJsonArray != null) {
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    arrayList.add(LIZ(it.next()));
                }
            }
            return arrayList;
        }
        if (jsonElement.isJsonObject()) {
            LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject != null) {
                for (Map.Entry<String, JsonElement> entry : asJsonObject.entrySet()) {
                    linkedTreeMap.put(entry.getKey(), LIZ(entry.getValue()));
                }
            }
            return linkedTreeMap;
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (asJsonPrimitive.isBoolean()) {
                return Boolean.valueOf(asJsonPrimitive.getAsBoolean());
            }
            if (asJsonPrimitive.isString()) {
                return asJsonPrimitive.getAsString();
            }
            if (asJsonPrimitive.isNumber()) {
                Number asNumber = asJsonPrimitive.getAsNumber();
                if (Math.ceil(asNumber.doubleValue()) == asNumber.longValue()) {
                    if (asNumber.floatValue() < 0.0f && (asNumber instanceof LazilyParsedNumber) && new BigDecimal(asNumber.toString()).scale() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isFloat num= ");
                        sb.append(asNumber);
                        C937280aOB.LIZLLL("_GSON", StringBuilderCache.release(sb));
                        return Double.valueOf(asNumber.doubleValue());
                    }
                    return Long.valueOf(asNumber.longValue());
                }
                return Double.valueOf(asNumber.doubleValue());
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.Object>] */
    @Override // com.google.gson.JsonDeserializer
    public final Map<String, Object> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        ?? LIZ = LIZ(jsonElement);
        if (LIZ == 0) {
            return null;
        }
        return LIZ;
    }
}
