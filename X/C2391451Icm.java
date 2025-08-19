package X;

import com.bytedance.kmp.aweme.RelationDynamicLabelSubTypeV2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1Icm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2391451Icm implements KSerializer<RelationDynamicLabelSubTypeV2> {
    public final RelationDynamicLabelSubTypeV2[] LIZ = RelationDynamicLabelSubTypeV2.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(RelationDynamicLabelSubTypeV2.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        RelationDynamicLabelSubTypeV2[] relationDynamicLabelSubTypeV2Arr = this.LIZ;
        int length = relationDynamicLabelSubTypeV2Arr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            RelationDynamicLabelSubTypeV2 relationDynamicLabelSubTypeV2 = relationDynamicLabelSubTypeV2Arr[i];
            if (relationDynamicLabelSubTypeV2.getValue() == iDecodeInt) {
                if (relationDynamicLabelSubTypeV2 != null) {
                    return relationDynamicLabelSubTypeV2;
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
        encoder.encodeInt(((RelationDynamicLabelSubTypeV2) value).getValue());
    }
}
