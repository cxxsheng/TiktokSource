package X;

import com.bytedance.kmp.aweme.PgcMusicType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1Ibg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2390771Ibg implements KSerializer<PgcMusicType> {
    public final PgcMusicType[] LIZ = PgcMusicType.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(PgcMusicType.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        PgcMusicType[] pgcMusicTypeArr = this.LIZ;
        int length = pgcMusicTypeArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            PgcMusicType pgcMusicType = pgcMusicTypeArr[i];
            if (pgcMusicType.getValue() == iDecodeInt) {
                if (pgcMusicType != null) {
                    return pgcMusicType;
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
        encoder.encodeInt(((PgcMusicType) value).getValue());
    }
}
