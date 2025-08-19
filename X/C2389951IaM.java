package X;

import com.bytedance.kmp.aweme.SeriesPaidTypeEnum;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1IaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2389951IaM implements KSerializer<SeriesPaidTypeEnum> {
    public final SeriesPaidTypeEnum[] LIZ = SeriesPaidTypeEnum.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(SeriesPaidTypeEnum.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        SeriesPaidTypeEnum[] seriesPaidTypeEnumArr = this.LIZ;
        int length = seriesPaidTypeEnumArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            SeriesPaidTypeEnum seriesPaidTypeEnum = seriesPaidTypeEnumArr[i];
            if (seriesPaidTypeEnum.getValue() == iDecodeInt) {
                if (seriesPaidTypeEnum != null) {
                    return seriesPaidTypeEnum;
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
        encoder.encodeInt(((SeriesPaidTypeEnum) value).getValue());
    }
}
