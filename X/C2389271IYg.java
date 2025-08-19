package X;

import com.bytedance.kmp.aweme.FollowingListSecondaryInformationStructSecondaryInformationPriority;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1IYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2389271IYg implements KSerializer<FollowingListSecondaryInformationStructSecondaryInformationPriority> {
    public final FollowingListSecondaryInformationStructSecondaryInformationPriority[] LIZ = FollowingListSecondaryInformationStructSecondaryInformationPriority.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(FollowingListSecondaryInformationStructSecondaryInformationPriority.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        FollowingListSecondaryInformationStructSecondaryInformationPriority[] followingListSecondaryInformationStructSecondaryInformationPriorityArr = this.LIZ;
        int length = followingListSecondaryInformationStructSecondaryInformationPriorityArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            FollowingListSecondaryInformationStructSecondaryInformationPriority followingListSecondaryInformationStructSecondaryInformationPriority = followingListSecondaryInformationStructSecondaryInformationPriorityArr[i];
            if (followingListSecondaryInformationStructSecondaryInformationPriority.getValue() == iDecodeInt) {
                if (followingListSecondaryInformationStructSecondaryInformationPriority != null) {
                    return followingListSecondaryInformationStructSecondaryInformationPriority;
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
        encoder.encodeInt(((FollowingListSecondaryInformationStructSecondaryInformationPriority) value).getValue());
    }
}
