package X;

import com.bytedance.kmp.aweme.CollectScene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.1IYG, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IYG implements KSerializer<CollectScene> {
    public final CollectScene[] LIZ = CollectScene.values();
    public final String LIZIZ = Reflection.getOrCreateKotlinClass(CollectScene.class).getSimpleName();
    public final SerialDescriptor LIZJ = SerialDescriptorsKt.PrimitiveSerialDescriptor("EnumAsOrdinal", PrimitiveKind.INT.INSTANCE);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.LIZJ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iDecodeInt = decoder.decodeInt();
        CollectScene[] collectSceneArr = this.LIZ;
        int length = collectSceneArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            CollectScene collectScene = collectSceneArr[i];
            if (collectScene.getValue() == iDecodeInt) {
                if (collectScene != null) {
                    return collectScene;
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
        encoder.encodeInt(((CollectScene) value).getValue());
    }
}
