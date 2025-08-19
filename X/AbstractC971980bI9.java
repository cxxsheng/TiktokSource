package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObjectBuilder;

/* renamed from: X.0bI9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC971980bI9<T> implements KSerializer<T> {
    public final KClass<T> LIZ;
    public final Gson LIZIZ;
    public final SerialDescriptor LIZJ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    public AbstractC971980bI9(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        this.LIZ = kClass;
        this.LIZIZ = new Gson();
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.LIZJ = SerialDescriptorsKt.buildClassSerialDescriptor$default(name, new SerialDescriptor[0], null, 4, null);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final T deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (decoder instanceof JsonDecoder) {
            try {
                T t2 = (T) this.LIZIZ.fromJson(LIZIZ(((JsonDecoder) decoder).decodeJsonElement()), (Class) JvmClassMappingKt.getJavaClass((KClass) this.LIZ));
                Intrinsics.checkNotNull(t2);
                return t2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.km.serialize.BaseDtoSerializer", "des2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                throw e;
            }
        }
        "BaseDtoSerializer deserialize can only be used with JsonDecoder".toString();
        throw new IllegalArgumentException("BaseDtoSerializer deserialize can only be used with JsonDecoder");
    }

    public static JsonElement LIZ(com.google.gson.JsonElement jsonElement) {
        if (jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            Set<Map.Entry<String, com.google.gson.JsonElement>> setEntrySet = asJsonObject.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Intrinsics.checkNotNull(entry);
                String str = (String) entry.getKey();
                com.google.gson.JsonElement jsonElement2 = (com.google.gson.JsonElement) entry.getValue();
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(jsonElement2);
                jsonObjectBuilder.put(str, LIZ(jsonElement2));
            }
            return jsonObjectBuilder.build();
        }
        if (jsonElement.isJsonArray()) {
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
            Intrinsics.checkNotNull(asJsonArray);
            Iterator<com.google.gson.JsonElement> it2 = asJsonArray.iterator();
            while (it2.hasNext()) {
                com.google.gson.JsonElement next = it2.next();
                Intrinsics.checkNotNull(next);
                jsonArrayBuilder.add(LIZ(next));
            }
            return jsonArrayBuilder.build();
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (asJsonPrimitive.isBoolean()) {
                return JsonElementKt.JsonPrimitive(Boolean.valueOf(asJsonPrimitive.getAsBoolean()));
            }
            if (asJsonPrimitive.isNumber()) {
                return JsonElementKt.JsonPrimitive(asJsonPrimitive.getAsNumber().toString());
            }
            return JsonElementKt.JsonPrimitive(asJsonPrimitive.getAsString());
        }
        if (jsonElement.isJsonNull()) {
            return JsonNull.INSTANCE;
        }
        throw new IllegalArgumentException("Unknown Gson element type");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static com.google.gson.JsonElement LIZIZ(JsonElement jsonElement) {
        if (jsonElement instanceof kotlinx.serialization.json.JsonObject) {
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry entry : ((Map) jsonElement).entrySet()) {
                jsonObject.add((String) entry.getKey(), LIZIZ((JsonElement) entry.getValue()));
            }
            return jsonObject;
        }
        if (jsonElement instanceof kotlinx.serialization.json.JsonArray) {
            JsonArray jsonArray = new JsonArray();
            Iterator<T> it = ((Iterable) jsonElement).iterator();
            while (it.hasNext()) {
                jsonArray.add(LIZIZ((JsonElement) it.next()));
            }
            return jsonArray;
        }
        if (jsonElement instanceof kotlinx.serialization.json.JsonPrimitive) {
            kotlinx.serialization.json.JsonPrimitive jsonPrimitive = (kotlinx.serialization.json.JsonPrimitive) jsonElement;
            if (jsonPrimitive.isString()) {
                return new JsonPrimitive(jsonPrimitive.getContent());
            }
            if (!Intrinsics.areEqual(jsonPrimitive.getContent(), "true") && !Intrinsics.areEqual(jsonPrimitive.getContent(), "false")) {
                try {
                    return new JsonPrimitive((Number) Long.valueOf(Long.parseLong(((kotlinx.serialization.json.JsonPrimitive) jsonElement).getContent())));
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.km.serialize.BaseDtoSerializer", "convertKotlinxToGson", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    try {
                        return new JsonPrimitive((Number) Double.valueOf(Double.parseDouble(((kotlinx.serialization.json.JsonPrimitive) jsonElement).getContent())));
                    } catch (NumberFormatException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.km.serialize.BaseDtoSerializer", "convertKotlinxToGson", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        return new JsonPrimitive(jsonPrimitive.getContent());
                    }
                }
            }
            return new JsonPrimitive(Boolean.valueOf(Boolean.parseBoolean(jsonPrimitive.getContent())));
        }
        if (Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
            com.google.gson.JsonNull INSTANCE = com.google.gson.JsonNull.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
            return INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (encoder instanceof JsonEncoder) {
            com.google.gson.JsonElement jsonTree = GsonProtectorUtils.toJsonTree(this.LIZIZ, value);
            Intrinsics.checkNotNull(jsonTree);
            ((JsonEncoder) encoder).encodeJsonElement(LIZ(jsonTree));
            return;
        }
        "BaseDtoSerializer serialize can only be used with JsonEncoder".toString();
        throw new IllegalArgumentException("BaseDtoSerializer serialize can only be used with JsonEncoder");
    }
}
