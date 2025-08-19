package X;

import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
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
/* renamed from: X.0EUC, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0EUC implements GeneratedSerializer<Transform> {
    public static final C0EUC LIZ;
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
        C0ES4 c0es4 = C0ES4.LIZ;
        C0ES2 c0es2 = C0ES2.LIZ;
        return new KSerializer[]{c0es4, c0es4, c0es4, c0es2, BuiltinSerializersKt.getNullable(c0es2), BuiltinSerializersKt.getNullable(c0es2), BuiltinSerializersKt.getNullable(c0es2), c0es2, c0es2, c0es2};
    }

    static {
        C0EUC c0euc = new C0EUC();
        LIZ = c0euc;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.github.alexzhirkevich.compottie.internal.helpers.Transform", c0euc, 10);
        pluginGeneratedSerialDescriptor.addElement("a", true);
        pluginGeneratedSerialDescriptor.addElement("p", true);
        pluginGeneratedSerialDescriptor.addElement("s", true);
        pluginGeneratedSerialDescriptor.addElement("r", true);
        pluginGeneratedSerialDescriptor.addElement("rx", true);
        pluginGeneratedSerialDescriptor.addElement("ry", true);
        pluginGeneratedSerialDescriptor.addElement("rz", true);
        pluginGeneratedSerialDescriptor.addElement("o", true);
        pluginGeneratedSerialDescriptor.addElement("sk", true);
        pluginGeneratedSerialDescriptor.addElement("sa", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        AnimatedNumber animatedNumber;
        AnimatedNumber animatedNumber2;
        AnimatedNumber animatedNumber3;
        AnimatedVector2 animatedVector2;
        AnimatedNumber animatedNumber4;
        AnimatedNumber animatedNumber5;
        AnimatedNumber animatedNumber6;
        AnimatedNumber animatedNumber7;
        AnimatedVector2 animatedVector22;
        AnimatedVector2 animatedVector23;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i2 = 8;
        int i3 = 7;
        AnimatedVector2 animatedVector24 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            C0ES4 c0es4 = C0ES4.LIZ;
            animatedVector23 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, c0es4, null);
            animatedVector22 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, c0es4, null);
            animatedVector2 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 2, c0es4, null);
            C0ES2 c0es2 = C0ES2.LIZ;
            animatedNumber6 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, c0es2, null);
            animatedNumber7 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, c0es2, null);
            animatedNumber3 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, c0es2, null);
            animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, c0es2, null);
            animatedNumber2 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 7, c0es2, null);
            animatedNumber4 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 8, c0es2, null);
            animatedNumber5 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 9, c0es2, null);
            i = 1023;
        } else {
            i = 0;
            animatedNumber = null;
            animatedNumber2 = null;
            animatedNumber3 = null;
            animatedVector2 = null;
            animatedNumber4 = null;
            animatedNumber5 = null;
            animatedNumber6 = null;
            animatedNumber7 = null;
            animatedVector22 = null;
            do {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        animatedVector23 = animatedVector24;
                        break;
                    case 0:
                        animatedVector24 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, C0ES4.LIZ, animatedVector24);
                        i |= 1;
                        break;
                    case 1:
                        animatedVector22 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, C0ES4.LIZ, animatedVector22);
                        i |= 2;
                        break;
                    case 2:
                        animatedVector2 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 2, C0ES4.LIZ, animatedVector2);
                        i |= 4;
                        break;
                    case 3:
                        animatedNumber6 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C0ES2.LIZ, animatedNumber6);
                        i |= 8;
                        break;
                    case 4:
                        animatedNumber7 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ES2.LIZ, animatedNumber7);
                        i |= 16;
                        break;
                    case 5:
                        animatedNumber3 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C0ES2.LIZ, animatedNumber3);
                        i |= 32;
                        break;
                    case 6:
                        animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, C0ES2.LIZ, animatedNumber);
                        i |= 64;
                        break;
                    case 7:
                        animatedNumber2 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i3, C0ES2.LIZ, animatedNumber2);
                        i |= 128;
                        break;
                    case 8:
                        animatedNumber4 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i2, C0ES2.LIZ, animatedNumber4);
                        i |= 256;
                        break;
                    case 9:
                        animatedNumber5 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 9, C0ES2.LIZ, animatedNumber5);
                        i |= 512;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 8;
                i3 = 7;
            } while (1 != 0);
            animatedVector23 = animatedVector24;
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Transform(i, animatedVector23, animatedVector22, animatedVector2, animatedNumber6, animatedNumber7, animatedNumber3, animatedNumber, animatedNumber2, animatedNumber4, animatedNumber5);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        Transform value = (Transform) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || !Intrinsics.areEqual(value.LJFF, C0EUE.LIZIZ(AnimatedVector2.Companion))) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 0, C0ES4.LIZ, value.LJFF);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || !Intrinsics.areEqual(value.LJI, C0EUE.LIZJ(AnimatedVector2.Companion))) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, C0ES4.LIZ, value.LJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || !Intrinsics.areEqual(value.LJII, C0EUE.LIZLLL(AnimatedVector2.Companion))) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 2, C0ES4.LIZ, value.LJII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || !Intrinsics.areEqual(value.LJIIIIZZ, C0EU7.LIZJ(AnimatedNumber.Companion))) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C0ES2.LIZ, value.LJIIIIZZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJIIIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ES2.LIZ, value.LJIIIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJIIJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C0ES2.LIZ, value.LJIIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || value.LJIIJJI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, C0ES2.LIZ, value.LJIIJJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 7) || !Intrinsics.areEqual(value.LJIIL, C0EU7.LIZ(AnimatedNumber.Companion))) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 7, C0ES2.LIZ, value.LJIIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 8) || !Intrinsics.areEqual(value.LJIILIIL, C0EU7.LJ(AnimatedNumber.Companion))) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 8, C0ES2.LIZ, value.LJIILIIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 9) || !Intrinsics.areEqual(value.LJIILJJIL, C0EU7.LJFF(AnimatedNumber.Companion))) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 9, C0ES2.LIZ, value.LJIILJJIL);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
