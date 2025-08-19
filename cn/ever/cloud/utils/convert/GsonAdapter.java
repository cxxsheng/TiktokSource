package cn.ever.cloud.utils.convert;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.internal.C$Gson$Types;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GsonAdapter {
    public static final Gson GSON_DISABLE_HTML_ESCAPING;
    public static final GsonAdapter INSTANCE = new GsonAdapter();
    public static final Object TYPE_ADAPTER = new JsonDeserializer<Map<?, ?>>() { // from class: cn.ever.cloud.utils.convert.GsonAdapter$TYPE_ADAPTER$1
        @Override // com.google.gson.JsonDeserializer
        public final Map<?, ?> deserialize(JsonElement json, Type type, JsonDeserializationContext jsonDeserializationContext) {
            Intrinsics.checkNotNullParameter(json, "json");
            HashMap map = new HashMap();
            for (Map.Entry<String, JsonElement> entry : json.getAsJsonObject().entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "value");
                if (value.isJsonPrimitive()) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    String asString = value.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "value.asString");
                    map.put(key, asString);
                } else {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, value);
                }
            }
            return map;
        }
    };
    public static final Gson GSON = new GsonBuilder().create();

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.disableHtmlEscaping();
        GSON_DISABLE_HTML_ESCAPING = gsonBuilder.create();
    }

    public final Type canonicalize(Type type) {
        Type typeCanonicalize = C$Gson$Types.canonicalize(type);
        Intrinsics.checkNotNullExpressionValue(typeCanonicalize, "`$Gson$Types`.canonicalize(type)");
        return typeCanonicalize;
    }

    public final <T> T fromJson(String str, Type type) {
        return (T) GsonProtectorUtils.fromJson(GSON, str, type);
    }

    public final <T> T fromJson(String str, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(GSON, str, (Class) cls);
    }

    public final <T> String toJson(Object obj, Type type) {
        String json = GsonProtectorUtils.toJson(GSON, obj, type);
        Intrinsics.checkNotNullExpressionValue(json, "GSON.toJson(src, type)");
        return json;
    }

    public final String toJson(Object obj, boolean z) {
        String json;
        String str;
        if (z) {
            json = GsonProtectorUtils.toJson(GSON, obj);
            str = "GSON.toJson(src)";
        } else {
            json = GsonProtectorUtils.toJson(GSON_DISABLE_HTML_ESCAPING, obj);
            str = "GSON_DISABLE_HTML_ESCAPING.toJson(src)";
        }
        Intrinsics.checkNotNullExpressionValue(json, str);
        return json;
    }
}
