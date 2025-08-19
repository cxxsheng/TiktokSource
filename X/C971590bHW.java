package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;

/* renamed from: X.0bHW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971590bHW implements KSerializer<String> {
    public static final C971590bHW LIZ = new C971590bHW();
    public static final SerialDescriptor LIZIZ = SerialDescriptorsKt.PrimitiveSerialDescriptor("StringAsRawSerializer", PrimitiveKind.STRING.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        if (decoder instanceof JsonDecoder) {
            return ((JsonDecoder) decoder).decodeJsonElement().toString();
        }
        return decoder.decodeString();
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        String value = (String) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (encoder instanceof JsonEncoder) {
            if ((StringsKt__StringsJVMKt.startsWith$default(value, "{\"", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(value, "}", false, 2, null)) || (StringsKt__StringsJVMKt.startsWith$default(value, "[", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(value, "]", false, 2, null))) {
                ((JsonEncoder) encoder).encodeJsonElement(JsonElementKt.JsonUnquotedLiteral(value));
                return;
            } else {
                encoder.encodeString(value);
                return;
            }
        }
        encoder.encodeString(value);
    }
}
