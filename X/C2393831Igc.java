package X;

import com.bytedance.kmp.aweme.DouplusToastTypeV3;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1Igc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2393831Igc implements KSerializer<DouplusToastTypeV3> {
    public final DouplusToastTypeV3[] LIZ = DouplusToastTypeV3.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(DouplusToastTypeV3.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        DouplusToastTypeV3[] douplusToastTypeV3Arr = this.LIZ;
        int length = douplusToastTypeV3Arr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            DouplusToastTypeV3 douplusToastTypeV3 = douplusToastTypeV3Arr[i];
            if (douplusToastTypeV3.getValue() == iDecodeInt) {
                if (douplusToastTypeV3 != null) {
                    return douplusToastTypeV3;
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
        encoder.encodeInt(((DouplusToastTypeV3) value).getValue());
    }
}
