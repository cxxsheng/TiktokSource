package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* renamed from: X.0bFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970590bFu implements KSerializer<Object> {
    public static final C970590bFu LIZ = new C970590bFu();
    public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.buildClassSerialDescriptor$default("Any", new SerialDescriptor[0], null, 4, null);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        JsonDecoder jsonDecoder;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if ((decoder instanceof JsonDecoder) && (jsonDecoder = (JsonDecoder) decoder) != null) {
            JsonElement jsonElementDecodeJsonElement = jsonDecoder.decodeJsonElement();
            if (jsonElementDecodeJsonElement instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElementDecodeJsonElement;
                if (jsonPrimitive.isString()) {
                    return jsonPrimitive.getContent();
                }
                if (JsonElementKt.getBooleanOrNull(jsonPrimitive) != null) {
                    return Boolean.valueOf(JsonElementKt.getBoolean(jsonPrimitive));
                }
                if (JsonElementKt.getLongOrNull(jsonPrimitive) != null) {
                    return Long.valueOf(JsonElementKt.getLong(jsonPrimitive));
                }
                if (JsonElementKt.getDoubleOrNull(jsonPrimitive) != null) {
                    return Double.valueOf(JsonElementKt.getDouble(jsonPrimitive));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown primitive type: ");
                sb.append(jsonElementDecodeJsonElement);
                throw new SerializationException(StringBuilderCache.release(sb));
            }
            boolean z = jsonElementDecodeJsonElement instanceof JsonArray;
            C970590bFu c970590bFu = LIZ;
            if (z) {
                Iterable iterable = (Iterable) jsonElementDecodeJsonElement;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    it.next();
                    arrayList.add(c970590bFu.deserialize(jsonDecoder));
                }
                return arrayList;
            }
            if (jsonElementDecodeJsonElement instanceof JsonObject) {
                Map map = (Map) jsonElementDecodeJsonElement;
                if (map.containsKey("type")) {
                    return jsonDecoder.getJson().decodeFromJsonElement(new PolymorphicSerializer(Reflection.getOrCreateKotlinClass(Object.class)), jsonElementDecodeJsonElement);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    linkedHashMap.put(((Map.Entry) it2.next()).getKey(), c970590bFu.deserialize(jsonDecoder));
                }
                return linkedHashMap;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unknown JSON element: ");
            sb2.append(jsonElementDecodeJsonElement);
            throw new SerializationException(StringBuilderCache.release(sb2));
        }
        throw new SerializationException("This class can be loaded only by Json");
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object value) {
        JsonEncoder jsonEncoder;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if ((encoder instanceof JsonEncoder) && (jsonEncoder = (JsonEncoder) encoder) != null) {
            jsonEncoder.encodeJsonElement(C971740bHl.LIZIZ(encoder, value));
            return;
        }
        throw new SerializationException("This class can be saved only by Json");
    }
}
