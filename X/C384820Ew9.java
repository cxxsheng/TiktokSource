package X;

import com.bytedance.kmp.live.bean.SpliceLabel;
import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.kmp.live.bean.base.ImageModel$$serializer;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* renamed from: X.0Ew9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384820Ew9 implements GeneratedSerializer<SpliceLabel> {
    public static final C384820Ew9 LIZ;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    static {
        C384820Ew9 c384820Ew9 = new C384820Ew9();
        LIZ = c384820Ew9;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.bean.SpliceLabel", c384820Ew9, 11);
        pluginGeneratedSerialDescriptor.addElement("text", true);
        pluginGeneratedSerialDescriptor.addElement("text_color", true);
        pluginGeneratedSerialDescriptor.addElement("background_image", true);
        pluginGeneratedSerialDescriptor.addElement("icon_image", true);
        pluginGeneratedSerialDescriptor.addElement("icon_width", true);
        pluginGeneratedSerialDescriptor.addElement("icon_height", true);
        pluginGeneratedSerialDescriptor.addElement("icon_raduis", true);
        pluginGeneratedSerialDescriptor.addElement("text_front_size", true);
        pluginGeneratedSerialDescriptor.addElement("text_front_bold", true);
        pluginGeneratedSerialDescriptor.addElement("text_front_italic", true);
        pluginGeneratedSerialDescriptor.addElement("background_color", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        ImageModel$$serializer imageModel$$serializer = ImageModel$$serializer.LIZ;
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(imageModel$$serializer), BuiltinSerializersKt.getNullable(imageModel$$serializer), longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, BuiltinSerializersKt.getNullable(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        long jDecodeLongElement;
        int i;
        ImageModel imageModel;
        String str;
        String str2;
        String str3;
        long jDecodeLongElement2;
        long jDecodeLongElement3;
        long jDecodeLongElement4;
        long jDecodeLongElement5;
        long jDecodeLongElement6;
        ImageModel imageModel2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i2 = 8;
        int i3 = 9;
        ImageModel imageModel3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
            ImageModel$$serializer imageModel$$serializer = ImageModel$$serializer.LIZ;
            imageModel2 = (ImageModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, imageModel$$serializer, null);
            imageModel = (ImageModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, imageModel$$serializer, null);
            jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 4);
            jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 5);
            jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 6);
            jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 7);
            jDecodeLongElement5 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 8);
            jDecodeLongElement6 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 9);
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 10, stringSerializer, null);
            i = 2047;
        } else {
            jDecodeLongElement = 0;
            i = 0;
            imageModel = null;
            str = null;
            str2 = null;
            str3 = null;
            jDecodeLongElement2 = 0;
            jDecodeLongElement3 = 0;
            jDecodeLongElement4 = 0;
            jDecodeLongElement5 = 0;
            jDecodeLongElement6 = 0;
            do {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        imageModel2 = imageModel3;
                        break;
                    case 0:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, str3);
                        i |= 1;
                        break;
                    case 1:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, str);
                        i |= 2;
                        break;
                    case 2:
                        imageModel3 = (ImageModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, ImageModel$$serializer.LIZ, imageModel3);
                        i |= 4;
                        break;
                    case 3:
                        imageModel = (ImageModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, ImageModel$$serializer.LIZ, imageModel);
                        i |= 8;
                        break;
                    case 4:
                        jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 4);
                        i |= 16;
                        break;
                    case 5:
                        jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 5);
                        i |= 32;
                        break;
                    case 6:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 6);
                        i |= 64;
                        break;
                    case 7:
                        jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 7);
                        i |= 128;
                        break;
                    case 8:
                        jDecodeLongElement5 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, i2);
                        i |= 256;
                        break;
                    case 9:
                        jDecodeLongElement6 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, i3);
                        i |= 512;
                        break;
                    case 10:
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 10, StringSerializer.INSTANCE, str2);
                        i |= 1024;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 8;
                i3 = 9;
            } while (1 != 0);
            imageModel2 = imageModel3;
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new SpliceLabel(i, str3, str, imageModel2, imageModel, jDecodeLongElement3, jDecodeLongElement4, jDecodeLongElement2, jDecodeLongElement, jDecodeLongElement5, jDecodeLongElement6, str2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        SpliceLabel value = (SpliceLabel) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || !Intrinsics.areEqual(value.LIZ, "")) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, value.LIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || !Intrinsics.areEqual(value.LIZIZ, "")) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, value.LIZIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || value.LIZJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, ImageModel$$serializer.LIZ, value.LIZJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || value.LIZLLL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, ImageModel$$serializer.LIZ, value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 4, value.LJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJFF != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 5, value.LJFF);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || value.LJI != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 6, value.LJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 7) || value.LJII != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 7, value.LJII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 8) || value.LJIIIIZZ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 8, value.LJIIIIZZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 9) || value.LJIIIZ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 9, value.LJIIIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 10) || value.LJIIJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 10, StringSerializer.INSTANCE, value.LJIIJ);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
