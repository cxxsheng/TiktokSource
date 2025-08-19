package X;

import com.bytedance.kmp.live.common.ui.staticimage.config.Animation;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0ESj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C369100ESj implements GeneratedSerializer<Animation> {
    public static final C369100ESj LIZ;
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
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        return new KSerializer[]{IntSerializer.INSTANCE, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer};
    }

    static {
        C369100ESj c369100ESj = new C369100ESj();
        LIZ = c369100ESj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.common.ui.staticimage.config.Animation", c369100ESj, 11);
        pluginGeneratedSerialDescriptor.addElement("duration", true);
        pluginGeneratedSerialDescriptor.addElement("avatarScaleStart", true);
        pluginGeneratedSerialDescriptor.addElement("avatarScaleEnd", true);
        pluginGeneratedSerialDescriptor.addElement("staticCircleAlphaStart", true);
        pluginGeneratedSerialDescriptor.addElement("staticCircleAlphaEnd", true);
        pluginGeneratedSerialDescriptor.addElement("dynCircleAlphaStart", true);
        pluginGeneratedSerialDescriptor.addElement("dynCircleAlphaEnd", true);
        pluginGeneratedSerialDescriptor.addElement("dynCircleScaleStart", true);
        pluginGeneratedSerialDescriptor.addElement("dynCircleScaleEnd", true);
        pluginGeneratedSerialDescriptor.addElement("dynCircleWidthStart", true);
        pluginGeneratedSerialDescriptor.addElement("dynCircleWidthEnd", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        float fDecodeFloatElement;
        float fDecodeFloatElement2;
        float fDecodeFloatElement3;
        float fDecodeFloatElement4;
        float fDecodeFloatElement5;
        float fDecodeFloatElement6;
        float fDecodeFloatElement7;
        float fDecodeFloatElement8;
        float fDecodeFloatElement9;
        float fDecodeFloatElement10;
        int iDecodeIntElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 0);
            fDecodeFloatElement4 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 1);
            fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 2);
            fDecodeFloatElement5 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 3);
            fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 4);
            fDecodeFloatElement10 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 5);
            fDecodeFloatElement9 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 6);
            fDecodeFloatElement8 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 7);
            fDecodeFloatElement3 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 8);
            fDecodeFloatElement7 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 9);
            fDecodeFloatElement6 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 10);
            i = 2047;
        } else {
            fDecodeFloatElement = 0.0f;
            fDecodeFloatElement2 = 0.0f;
            fDecodeFloatElement3 = 0.0f;
            fDecodeFloatElement4 = 0.0f;
            fDecodeFloatElement5 = 0.0f;
            fDecodeFloatElement6 = 0.0f;
            fDecodeFloatElement7 = 0.0f;
            fDecodeFloatElement8 = 0.0f;
            fDecodeFloatElement9 = 0.0f;
            fDecodeFloatElement10 = 0.0f;
            iDecodeIntElement = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 0);
                        i |= 1;
                        continue;
                    case 1:
                        fDecodeFloatElement4 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 1);
                        i |= 2;
                        continue;
                    case 2:
                        fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 2);
                        i |= 4;
                        break;
                    case 3:
                        fDecodeFloatElement5 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 3);
                        i |= 8;
                        break;
                    case 4:
                        fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 4);
                        i |= 16;
                        break;
                    case 5:
                        fDecodeFloatElement10 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 5);
                        i |= 32;
                        break;
                    case 6:
                        fDecodeFloatElement9 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 6);
                        i |= 64;
                        break;
                    case 7:
                        fDecodeFloatElement8 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 7);
                        i |= 128;
                        break;
                    case 8:
                        fDecodeFloatElement3 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 8);
                        i |= 256;
                        break;
                    case 9:
                        fDecodeFloatElement7 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 9);
                        i |= 512;
                        break;
                    case 10:
                        fDecodeFloatElement6 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 10);
                        i |= 1024;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                if (1 != 0) {
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Animation(i, iDecodeIntElement, fDecodeFloatElement4, fDecodeFloatElement, fDecodeFloatElement5, fDecodeFloatElement2, fDecodeFloatElement10, fDecodeFloatElement9, fDecodeFloatElement8, fDecodeFloatElement3, fDecodeFloatElement7, fDecodeFloatElement6);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        Animation value = (Animation) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZIZ != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 0, value.LIZIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || Float.compare(value.LIZLLL, 1.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 1, value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || Float.compare(value.LJFF, 1.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 2, value.LJFF);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || Float.compare(value.LJII, 1.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 3, value.LJII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || Float.compare(value.LJIIIZ, 1.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 4, value.LJIIIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || Float.compare(value.LJIIJJI, 1.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 5, value.LJIIJJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || Float.compare(value.LJIILIIL, 1.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 6, value.LJIILIIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 7) || Float.compare(value.LJIILL, 1.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 7, value.LJIILL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 8) || Float.compare(value.LJIIZILJ, 1.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 8, value.LJIIZILJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 9) || Float.compare(value.LJIJI, 2.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 9, value.LJIJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 10) || Float.compare(value.LJIJJLI, 2.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 10, value.LJIJJLI);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
