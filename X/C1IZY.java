package X;

import com.bytedance.kmp.aweme.QuestionSourceV2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1IZY, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IZY implements KSerializer<QuestionSourceV2> {
    public final QuestionSourceV2[] LIZ = QuestionSourceV2.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(QuestionSourceV2.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        QuestionSourceV2[] questionSourceV2Arr = this.LIZ;
        int length = questionSourceV2Arr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            QuestionSourceV2 questionSourceV2 = questionSourceV2Arr[i];
            if (questionSourceV2.getValue() == iDecodeInt) {
                if (questionSourceV2 != null) {
                    return questionSourceV2;
                }
            } else {
                i++;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid integer value ");
        sb.append(iDecodeInt);
        sb.append(" for ");
        sb.append(this.LIZIZ);
        throw new Exception(StringBuilderCache.release(sb));
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        Enum value = (Enum) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.encodeInt(((QuestionSourceV2) value).getValue());
    }
}
