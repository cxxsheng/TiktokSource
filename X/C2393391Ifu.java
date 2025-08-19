package X;

import com.bytedance.kmp.aweme.SchoolVisibleType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1Ifu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2393391Ifu implements KSerializer<SchoolVisibleType> {
    public final SchoolVisibleType[] LIZ = SchoolVisibleType.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(SchoolVisibleType.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        SchoolVisibleType[] schoolVisibleTypeArr = this.LIZ;
        int length = schoolVisibleTypeArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            SchoolVisibleType schoolVisibleType = schoolVisibleTypeArr[i];
            if (schoolVisibleType.getValue() == iDecodeInt) {
                if (schoolVisibleType != null) {
                    return schoolVisibleType;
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
        encoder.encodeInt(((SchoolVisibleType) value).getValue());
    }
}
