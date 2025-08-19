package X;

import com.bytedance.kmp.aweme.PoiAwemeTagRateBottomBarType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1Id4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2391631Id4 implements KSerializer<PoiAwemeTagRateBottomBarType> {
    public final PoiAwemeTagRateBottomBarType[] LIZ = PoiAwemeTagRateBottomBarType.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(PoiAwemeTagRateBottomBarType.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        PoiAwemeTagRateBottomBarType[] poiAwemeTagRateBottomBarTypeArr = this.LIZ;
        int length = poiAwemeTagRateBottomBarTypeArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            PoiAwemeTagRateBottomBarType poiAwemeTagRateBottomBarType = poiAwemeTagRateBottomBarTypeArr[i];
            if (poiAwemeTagRateBottomBarType.getValue() == iDecodeInt) {
                if (poiAwemeTagRateBottomBarType != null) {
                    return poiAwemeTagRateBottomBarType;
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
        encoder.encodeInt(((PoiAwemeTagRateBottomBarType) value).getValue());
    }
}
