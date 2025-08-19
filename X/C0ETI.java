package X;

import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextRangeSelector;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextRangeUnits;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextShape;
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
/* renamed from: X.0ETI, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0ETI implements GeneratedSerializer<TextRangeSelector> {
    public static final C0ETI LIZ;
    public static final PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    static {
        C0ETI c0eti = new C0ETI();
        LIZ = c0eti;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.github.alexzhirkevich.compottie.internal.helpers.text.TextRangeSelector", c0eti, 6);
        pluginGeneratedSerialDescriptor.addElement("sm", true);
        pluginGeneratedSerialDescriptor.addElement("sh", false);
        pluginGeneratedSerialDescriptor.addElement("o", true);
        pluginGeneratedSerialDescriptor.addElement("r", true);
        pluginGeneratedSerialDescriptor.addElement("s", true);
        pluginGeneratedSerialDescriptor.addElement("e", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        C0ES2 c0es2 = C0ES2.LIZ;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(c0es2), C0ETH.LIZ, BuiltinSerializersKt.getNullable(c0es2), BuiltinSerializersKt.getNullable(C0ETG.LIZ), BuiltinSerializersKt.getNullable(c0es2), BuiltinSerializersKt.getNullable(c0es2)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        AnimatedNumber animatedNumber;
        TextRangeUnits textRangeUnits;
        AnimatedNumber animatedNumber2;
        TextShape textShape;
        AnimatedNumber animatedNumber3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i2 = 1;
        AnimatedNumber animatedNumber4 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            C0ES2 c0es2 = C0ES2.LIZ;
            animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, c0es2, null);
            textShape = (TextShape) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, C0ETH.LIZ, null);
            animatedNumber2 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, c0es2, null);
            textRangeUnits = (TextRangeUnits) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C0ETG.LIZ, null);
            animatedNumber3 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, c0es2, null);
            animatedNumber4 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, c0es2, null);
            i = 63;
        } else {
            i = 0;
            animatedNumber = null;
            textRangeUnits = null;
            animatedNumber2 = null;
            textShape = null;
            animatedNumber3 = null;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C0ES2.LIZ, animatedNumber);
                        i |= 1;
                        i2 = 1;
                        if (1 == 0) {
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        textShape = (TextShape) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i2, C0ETH.LIZ, textShape);
                        i |= 2;
                        break;
                    case 2:
                        animatedNumber2 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C0ES2.LIZ, animatedNumber2);
                        i |= 4;
                        break;
                    case 3:
                        textRangeUnits = (TextRangeUnits) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C0ETG.LIZ, textRangeUnits);
                        i |= 8;
                        break;
                    case 4:
                        animatedNumber3 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ES2.LIZ, animatedNumber3);
                        i |= 16;
                        break;
                    case 5:
                        animatedNumber4 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C0ES2.LIZ, animatedNumber4);
                        i |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new TextRangeSelector(i, animatedNumber, textShape, animatedNumber2, textRangeUnits, animatedNumber3, animatedNumber4);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        TextRangeSelector value = (TextRangeSelector) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C0ES2.LIZ, value.LIZ);
        }
        compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, C0ETH.LIZ, new TextShape(value.LIZIZ));
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || value.LIZJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C0ES2.LIZ, value.LIZJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || value.LIZLLL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C0ETG.LIZ, value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ES2.LIZ, value.LJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJFF != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C0ES2.LIZ, value.LJFF);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
