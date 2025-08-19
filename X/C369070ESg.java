package X;

import com.bytedance.kmp.live.common.ui.staticimage.config.Animation;
import com.bytedance.kmp.live.common.ui.staticimage.config.Circle;
import com.bytedance.kmp.live.common.ui.staticimage.config.CircleLabel;
import com.bytedance.kmp.live.common.ui.staticimage.config.ImageUIOption;
import com.bytedance.kmp.live.common.ui.staticimage.config.Label;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.List;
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
/* renamed from: X.0ESg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C369070ESg implements GeneratedSerializer<ImageUIOption> {
    public static final C369070ESg LIZ;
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
        C369070ESg c369070ESg = new C369070ESg();
        LIZ = c369070ESg;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.common.ui.staticimage.config.ImageUIOption", c369070ESg, 7);
        pluginGeneratedSerialDescriptor.addElement("circle", true);
        pluginGeneratedSerialDescriptor.addElement("circle_config", true);
        pluginGeneratedSerialDescriptor.addElement("label_config", true);
        pluginGeneratedSerialDescriptor.addElement("circle_label", true);
        pluginGeneratedSerialDescriptor.addElement("animation_config", true);
        pluginGeneratedSerialDescriptor.addElement("actionListener", true);
        pluginGeneratedSerialDescriptor.addElement("onClickListener", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = ImageUIOption.LJIILL;
        C0EQP c0eqp = C0EQP.LIZ;
        return new KSerializer[]{c0eqp, BuiltinSerializersKt.getNullable(c0eqp), BuiltinSerializersKt.getNullable(C960200az9.LIZ), BuiltinSerializersKt.getNullable(C0EHR.LIZ), BuiltinSerializersKt.getNullable(C369100ESj.LIZ), kSerializerArr[5], BuiltinSerializersKt.getNullable(kSerializerArr[6])};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        List list;
        Animation animation;
        InterfaceC369090ESi interfaceC369090ESi;
        Circle circle;
        Label label;
        CircleLabel circleLabel;
        Circle circle2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = ImageUIOption.LJIILL;
        int i2 = 4;
        Circle circle3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            C0EQP c0eqp = C0EQP.LIZ;
            circle = (Circle) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, c0eqp, null);
            circle2 = (Circle) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, c0eqp, null);
            label = (Label) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C960200az9.LIZ, null);
            circleLabel = (CircleLabel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C0EHR.LIZ, null);
            animation = (Animation) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C369100ESj.LIZ, null);
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], null);
            interfaceC369090ESi = (InterfaceC369090ESi) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], null);
            i = NitaOptAB.OPEN_ALL;
        } else {
            i = 0;
            list = null;
            animation = null;
            interfaceC369090ESi = null;
            circle = null;
            label = null;
            circleLabel = null;
            do {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        circle2 = circle3;
                        break;
                    case 0:
                        circle = (Circle) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, C0EQP.LIZ, circle);
                        i |= 1;
                        break;
                    case 1:
                        circle3 = (Circle) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C0EQP.LIZ, circle3);
                        i |= 2;
                        break;
                    case 2:
                        label = (Label) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C960200az9.LIZ, label);
                        i |= 4;
                        break;
                    case 3:
                        circleLabel = (CircleLabel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C0EHR.LIZ, circleLabel);
                        i |= 8;
                        break;
                    case 4:
                        animation = (Animation) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i2, C369100ESj.LIZ, animation);
                        i |= 16;
                        break;
                    case 5:
                        list = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], list);
                        i |= 32;
                        break;
                    case 6:
                        interfaceC369090ESi = (InterfaceC369090ESi) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], interfaceC369090ESi);
                        i |= 64;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 4;
            } while (1 != 0);
            circle2 = circle3;
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new ImageUIOption(i, circle, circle2, label, circleLabel, animation, list, interfaceC369090ESi);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        ImageUIOption value = (ImageUIOption) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = ImageUIOption.LJIILL;
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || !Intrinsics.areEqual(value.LIZ, new Circle())) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 0, C0EQP.LIZ, value.LIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || value.LIZIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C0EQP.LIZ, value.LIZIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || value.LIZLLL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C960200az9.LIZ, value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || value.LJFF != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C0EHR.LIZ, value.LJFF);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJII != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C369100ESj.LIZ, value.LJII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || !Intrinsics.areEqual(value.LJIILIIL, new ArrayList())) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], value.LJIILIIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || value.LJIILJJIL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], value.LJIILJJIL);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
