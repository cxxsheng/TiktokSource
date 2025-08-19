package com.bytedance.android.live.revenue.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class JsonObjectAccessor {
    public final JsonObject LIZ;

    public JsonObjectAccessor(JsonObject target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
    }

    public static final class JsonAdapter<T extends JsonObjectAccessor> implements JsonSerializer<T>, JsonDeserializer<T> {
        @Override // com.google.gson.JsonSerializer
        public final JsonElement serialize(Object obj, Type typeOfSrc, JsonSerializationContext context) {
            JsonObjectAccessor jsonObjectAccessor = (JsonObjectAccessor) obj;
            Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
            Intrinsics.checkNotNullParameter(context, "context");
            if (jsonObjectAccessor == null) {
                return null;
            }
            return jsonObjectAccessor.LIZ.deepCopy();
        }

        @Override // com.google.gson.JsonDeserializer
        public final Object deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Class cls;
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            if (json.isJsonNull()) {
                return null;
            }
            if (json.isJsonObject()) {
                JsonObject asJsonObject = json.getAsJsonObject();
                if ((typeOfT instanceof Class) && (cls = (Class) typeOfT) != null) {
                    Constructor declaredConstructor = cls.getDeclaredConstructor(JsonObject.class);
                    declaredConstructor.setAccessible(true);
                    Object objNewInstance = declaredConstructor.newInstance(asJsonObject);
                    Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type T of com.bytedance.android.live.revenue.common.JsonObjectAccessor.JsonAdapter");
                    return objNewInstance;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cannot determine class from type: ");
                sb.append(typeOfT);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Expected JsonObject but got ");
            sb2.append(json.getClass().getSimpleName());
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
    }
}
