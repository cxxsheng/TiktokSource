package X;

import com.bytedance.kmp.aweme.AnchorGeneralType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1IYE, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IYE implements KSerializer<AnchorGeneralType> {
    public final AnchorGeneralType[] LIZ = AnchorGeneralType.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(AnchorGeneralType.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        AnchorGeneralType[] anchorGeneralTypeArr = this.LIZ;
        int length = anchorGeneralTypeArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            AnchorGeneralType anchorGeneralType = anchorGeneralTypeArr[i];
            if (anchorGeneralType.getValue() == iDecodeInt) {
                if (anchorGeneralType != null) {
                    return anchorGeneralType;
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
        encoder.encodeInt(((AnchorGeneralType) value).getValue());
    }
}
