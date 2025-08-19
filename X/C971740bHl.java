package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObjectBuilder;

/* renamed from: X.0bHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971740bHl {
    public static final JsonArray LIZ(Collection collection, Encoder encoder) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            jsonArrayBuilder.add(LIZIZ(encoder, it.next()));
        }
        return jsonArrayBuilder.build();
    }

    public static final JsonElement LIZIZ(Encoder encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (obj == null) {
            return JsonNull.INSTANCE;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Intrinsics.checkNotNullParameter(map, "<this>");
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key instanceof String) {
                    jsonObjectBuilder.put((String) key, LIZIZ(encoder, value));
                } else {
                    "Only string keys are supported for maps".toString();
                    throw new IllegalStateException("Only string keys are supported for maps");
                }
            }
            return jsonObjectBuilder.build();
        }
        int i = 0;
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
            int length = objArr.length;
            while (i < length) {
                jsonArrayBuilder.add(LIZIZ(encoder, objArr[i]));
                i++;
            }
            return jsonArrayBuilder.build();
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            Intrinsics.checkNotNullParameter(zArr, "<this>");
            JsonArrayBuilder jsonArrayBuilder2 = new JsonArrayBuilder();
            int length2 = zArr.length;
            while (i < length2) {
                jsonArrayBuilder2.add(JsonElementKt.JsonPrimitive(Boolean.valueOf(zArr[i])));
                i++;
            }
            return jsonArrayBuilder2.build();
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            JsonArrayBuilder jsonArrayBuilder3 = new JsonArrayBuilder();
            int length3 = bArr.length;
            while (i < length3) {
                jsonArrayBuilder3.add(JsonElementKt.JsonPrimitive(Byte.valueOf(bArr[i])));
                i++;
            }
            return jsonArrayBuilder3.build();
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            Intrinsics.checkNotNullParameter(cArr, "<this>");
            JsonArrayBuilder jsonArrayBuilder4 = new JsonArrayBuilder();
            int length4 = cArr.length;
            while (i < length4) {
                jsonArrayBuilder4.add(JsonElementKt.JsonPrimitive(Integer.valueOf(cArr[i])));
                i++;
            }
            return jsonArrayBuilder4.build();
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            JsonArrayBuilder jsonArrayBuilder5 = new JsonArrayBuilder();
            int length5 = sArr.length;
            while (i < length5) {
                jsonArrayBuilder5.add(JsonElementKt.JsonPrimitive(Short.valueOf(sArr[i])));
                i++;
            }
            return jsonArrayBuilder5.build();
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            JsonArrayBuilder jsonArrayBuilder6 = new JsonArrayBuilder();
            int length6 = iArr.length;
            while (i < length6) {
                jsonArrayBuilder6.add(JsonElementKt.JsonPrimitive(Integer.valueOf(iArr[i])));
                i++;
            }
            return jsonArrayBuilder6.build();
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            JsonArrayBuilder jsonArrayBuilder7 = new JsonArrayBuilder();
            int length7 = jArr.length;
            while (i < length7) {
                jsonArrayBuilder7.add(JsonElementKt.JsonPrimitive(Long.valueOf(jArr[i])));
                i++;
            }
            return jsonArrayBuilder7.build();
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            Intrinsics.checkNotNullParameter(fArr, "<this>");
            JsonArrayBuilder jsonArrayBuilder8 = new JsonArrayBuilder();
            int length8 = fArr.length;
            while (i < length8) {
                jsonArrayBuilder8.add(JsonElementKt.JsonPrimitive(Float.valueOf(fArr[i])));
                i++;
            }
            return jsonArrayBuilder8.build();
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            Intrinsics.checkNotNullParameter(dArr, "<this>");
            JsonArrayBuilder jsonArrayBuilder9 = new JsonArrayBuilder();
            int length9 = dArr.length;
            while (i < length9) {
                jsonArrayBuilder9.add(JsonElementKt.JsonPrimitive(Double.valueOf(dArr[i])));
                i++;
            }
            return jsonArrayBuilder9.build();
        }
        if (obj instanceof UByteArray) {
            byte[] toJsonElement = ((UByteArray) obj).m1951unboximpl();
            Intrinsics.checkNotNullParameter(toJsonElement, "$this$toJsonElement");
            JsonArrayBuilder jsonArrayBuilder10 = new JsonArrayBuilder();
            Iterator<UByte> it = UByteArray.m1935boximpl(toJsonElement).iterator();
            while (it.hasNext()) {
                jsonArrayBuilder10.add(JsonElementKt.m3594JsonPrimitive7apg3OU(it.next().m1934unboximpl()));
            }
            return jsonArrayBuilder10.build();
        }
        if (obj instanceof UShortArray) {
            short[] toJsonElement2 = ((UShortArray) obj).m2214unboximpl();
            Intrinsics.checkNotNullParameter(toJsonElement2, "$this$toJsonElement");
            JsonArrayBuilder jsonArrayBuilder11 = new JsonArrayBuilder();
            Iterator<UShort> it2 = UShortArray.m2198boximpl(toJsonElement2).iterator();
            while (it2.hasNext()) {
                jsonArrayBuilder11.add(JsonElementKt.m3597JsonPrimitivexj2QHRw(it2.next().m2197unboximpl()));
            }
            return jsonArrayBuilder11.build();
        }
        if (obj instanceof UIntArray) {
            int[] toJsonElement3 = ((UIntArray) obj).m2030unboximpl();
            Intrinsics.checkNotNullParameter(toJsonElement3, "$this$toJsonElement");
            JsonArrayBuilder jsonArrayBuilder12 = new JsonArrayBuilder();
            Iterator<UInt> it3 = UIntArray.m2014boximpl(toJsonElement3).iterator();
            while (it3.hasNext()) {
                jsonArrayBuilder12.add(JsonElementKt.m3596JsonPrimitiveWZ4Q5Ns(it3.next().m2013unboximpl()));
            }
            return jsonArrayBuilder12.build();
        }
        if (obj instanceof ULongArray) {
            long[] toJsonElement4 = ((ULongArray) obj).m2109unboximpl();
            Intrinsics.checkNotNullParameter(toJsonElement4, "$this$toJsonElement");
            JsonArrayBuilder jsonArrayBuilder13 = new JsonArrayBuilder();
            Iterator<ULong> it4 = ULongArray.m2093boximpl(toJsonElement4).iterator();
            while (it4.hasNext()) {
                jsonArrayBuilder13.add(JsonElementKt.m3595JsonPrimitiveVKZWuLQ(it4.next().m2092unboximpl()));
            }
            return jsonArrayBuilder13.build();
        }
        if (obj instanceof Collection) {
            return LIZ((Collection) obj, encoder);
        }
        if (obj instanceof Boolean) {
            return JsonElementKt.JsonPrimitive((Boolean) obj);
        }
        if (obj instanceof Number) {
            return JsonElementKt.JsonPrimitive((Number) obj);
        }
        if (obj instanceof String) {
            return JsonElementKt.JsonPrimitive((String) obj);
        }
        if (obj instanceof Enum) {
            return JsonElementKt.JsonPrimitive(Integer.valueOf(((Enum) obj).ordinal()));
        }
        if (obj instanceof Pair) {
            return LIZ(TuplesKt.toList((Pair) obj), encoder);
        }
        if (obj instanceof Triple) {
            return LIZ(TuplesKt.toList((Triple) obj), encoder);
        }
        if (obj instanceof JsonElement) {
            return (JsonElement) obj;
        }
        KSerializer kSerializerSerializerOrNull = SerializersKt.serializerOrNull(Reflection.getOrCreateKotlinClass(obj.getClass()));
        if ((kSerializerSerializerOrNull instanceof KSerializer) && kSerializerSerializerOrNull != null) {
            return ((JsonEncoder) encoder).getJson().encodeToJsonElement(kSerializerSerializerOrNull, obj);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Serializer for ");
        sb.append(Reflection.getOrCreateKotlinClass(obj.getClass()));
        sb.append(" is not found");
        throw new SerializationException(StringBuilderCache.release(sb));
    }
}
