package X;

import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.kmp.live.bean.base.ImageModel$$serializer;
import com.bytedance.kmp.live.room.message.data.MessageText$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0;
import com.bytedance.kmp.live.room.message.data.TextPieceImage;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* renamed from: X.0Ec2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372350Ec2 implements GeneratedSerializer<TextPieceImage> {
    public static final C372350Ec2 LIZ;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor LIZIZ;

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
        return new KSerializer[]{BuiltinSerializersKt.getNullable(ImageModel$$serializer.LIZ), FloatSerializer.INSTANCE};
    }

    static {
        C372350Ec2 c372350Ec2 = new C372350Ec2();
        LIZ = c372350Ec2;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.room.message.data.TextPieceImage", c372350Ec2, 2);
        pluginGeneratedSerialDescriptor.addElement("image", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new MessageText$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1));
        pluginGeneratedSerialDescriptor.addElement("scaling_rate", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new MessageText$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(2));
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        float fDecodeFloatElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        ImageModel imageModel = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            imageModel = (ImageModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, ImageModel$$serializer.LIZ, null);
            fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 1);
            i = 3;
        } else {
            fDecodeFloatElement = 0.0f;
            i = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                if (iDecodeElementIndex == -1) {
                    break;
                }
                if (iDecodeElementIndex != 0) {
                    if (iDecodeElementIndex == 1) {
                        fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 1);
                        i |= 2;
                    } else {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                } else {
                    imageModel = (ImageModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, ImageModel$$serializer.LIZ, imageModel);
                    i |= 1;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new TextPieceImage(i, imageModel, fDecodeFloatElement);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        TextPieceImage value = (TextPieceImage) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, ImageModel$$serializer.LIZ, value.LIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || Float.compare(value.LIZIZ, 1.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 1, value.LIZIZ);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
