package X;

import com.bytedance.kmp.aweme.ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0;
import com.bytedance.kmp.aweme.MainImageTag;
import com.bytedance.kmp.aweme.TagInfo;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0EOS, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0EOS implements GeneratedSerializer<MainImageTag> {
    public static final C0EOS LIZ;
    public static final PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        C0EOT c0eot = C0EOT.LIZ;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(c0eot), BuiltinSerializersKt.getNullable(c0eot)};
    }

    static {
        C0EOS c0eos = new C0EOS();
        LIZ = c0eos;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.aweme.MainImageTag", c0eos, 2);
        pluginGeneratedSerialDescriptor.addElement("new_product", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1));
        pluginGeneratedSerialDescriptor.addElement("search_feed_card", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(2));
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        TagInfo tagInfo;
        TagInfo tagInfo2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        TagInfo tagInfo3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            C0EOT c0eot = C0EOT.LIZ;
            tagInfo2 = (TagInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, c0eot, null);
            tagInfo = (TagInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, c0eot, null);
            i = 3;
        } else {
            i = 0;
            tagInfo = null;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                if (iDecodeElementIndex != -1) {
                    if (iDecodeElementIndex != 0) {
                        if (iDecodeElementIndex == 1) {
                            tagInfo = (TagInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C0EOT.LIZ, tagInfo);
                            i |= 2;
                        } else {
                            throw new UnknownFieldException(iDecodeElementIndex);
                        }
                    } else {
                        tagInfo3 = (TagInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C0EOT.LIZ, tagInfo3);
                        i |= 1;
                    }
                } else {
                    tagInfo2 = tagInfo3;
                    break;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new MainImageTag(i, tagInfo2, tagInfo);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        MainImageTag value = (MainImageTag) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C0EOT.LIZ, value.LIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || value.LIZIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C0EOT.LIZ, value.LIZIZ);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
