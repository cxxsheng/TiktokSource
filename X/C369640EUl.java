package X;

import io.github.alexzhirkevich.compottie.internal.Animation;
import io.github.alexzhirkevich.compottie.internal.assets.FontList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.collections.CollectionsKt__CollectionsKt;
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
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0EUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C369640EUl implements GeneratedSerializer<Animation> {
    public static final C369640EUl LIZ;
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
        C369640EUl c369640EUl = new C369640EUl();
        LIZ = c369640EUl;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.github.alexzhirkevich.compottie.internal.Animation", c369640EUl, 12);
        pluginGeneratedSerialDescriptor.addElement("fr", false);
        pluginGeneratedSerialDescriptor.addElement("w", false);
        pluginGeneratedSerialDescriptor.addElement("h", false);
        pluginGeneratedSerialDescriptor.addElement("ip", false);
        pluginGeneratedSerialDescriptor.addElement("op", false);
        pluginGeneratedSerialDescriptor.addElement("nm", true);
        pluginGeneratedSerialDescriptor.addElement("layers", true);
        pluginGeneratedSerialDescriptor.addElement("assets", true);
        pluginGeneratedSerialDescriptor.addElement("fonts", true);
        pluginGeneratedSerialDescriptor.addElement("chars", true);
        pluginGeneratedSerialDescriptor.addElement("markers", true);
        pluginGeneratedSerialDescriptor.addElement("slots", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = Animation.LJIILIIL;
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        return new KSerializer[]{floatSerializer, floatSerializer, floatSerializer, floatSerializer, floatSerializer, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), kSerializerArr[6], kSerializerArr[7], BuiltinSerializersKt.getNullable(C368980ERx.LIZ), kSerializerArr[9], kSerializerArr[10], BuiltinSerializersKt.getNullable(kSerializerArr[11])};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        float fDecodeFloatElement;
        FontList fontList;
        List list;
        List list2;
        List list3;
        int i;
        float fDecodeFloatElement2;
        float fDecodeFloatElement3;
        float fDecodeFloatElement4;
        float fDecodeFloatElement5;
        Map map;
        List list4;
        String str;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = Animation.LJIILIIL;
        String str2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 0);
            fDecodeFloatElement3 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 1);
            fDecodeFloatElement4 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 2);
            fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 3);
            fDecodeFloatElement5 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 4);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, StringSerializer.INSTANCE, null);
            list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], null);
            list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], null);
            fontList = (FontList) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, C368980ERx.LIZ, null);
            list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 9, kSerializerArr[9], null);
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 10, kSerializerArr[10], null);
            map = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 11, kSerializerArr[11], null);
            i = 4095;
        } else {
            int i2 = 11;
            fDecodeFloatElement = 0.0f;
            fontList = null;
            list = null;
            list2 = null;
            list3 = null;
            i = 0;
            fDecodeFloatElement2 = 0.0f;
            fDecodeFloatElement3 = 0.0f;
            fDecodeFloatElement4 = 0.0f;
            fDecodeFloatElement5 = 0.0f;
            map = null;
            list4 = null;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 0);
                        i |= 1;
                        break;
                    case 1:
                        fDecodeFloatElement3 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 1);
                        i |= 2;
                        break;
                    case 2:
                        fDecodeFloatElement4 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 2);
                        i |= 4;
                        break;
                    case 3:
                        fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 3);
                        i |= 8;
                        break;
                    case 4:
                        fDecodeFloatElement5 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 4);
                        i |= 16;
                        break;
                    case 5:
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, StringSerializer.INSTANCE, str2);
                        i |= 32;
                        break;
                    case 6:
                        list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], list2);
                        i |= 64;
                        break;
                    case 7:
                        list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], list4);
                        i |= 128;
                        break;
                    case 8:
                        fontList = (FontList) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, C368980ERx.LIZ, fontList);
                        i |= 256;
                        continue;
                    case 9:
                        list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 9, kSerializerArr[9], list3);
                        i |= 512;
                        break;
                    case 10:
                        list = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 10, kSerializerArr[10], list);
                        i |= 1024;
                        break;
                    case 11:
                        map = (Map) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i2, kSerializerArr[i2], map);
                        i |= 2048;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 11;
                if (1 != 0) {
                }
            }
            str = str2;
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Animation(i, fDecodeFloatElement, fDecodeFloatElement3, fDecodeFloatElement4, fDecodeFloatElement2, fDecodeFloatElement5, str, list2, list4, fontList, list3, list, map);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        Animation value = (Animation) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = Animation.LJIILIIL;
        compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 0, value.LIZ);
        compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 1, value.LIZIZ);
        compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 2, value.LIZJ);
        compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 3, value.LIZLLL);
        compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 4, value.LJ);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJFF != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, StringSerializer.INSTANCE, value.LJFF);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || !Intrinsics.areEqual(value.LJI, CollectionsKt__CollectionsKt.emptyList())) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], value.LJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 7) || !Intrinsics.areEqual(value.LJII, CollectionsKt__CollectionsKt.emptyList())) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], value.LJII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 8) || value.LJIIIIZZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, C368980ERx.LIZ, value.LJIIIIZZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 9) || !Intrinsics.areEqual(value.LJIIIZ, CollectionsKt__CollectionsKt.emptyList())) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 9, kSerializerArr[9], value.LJIIIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 10) || !Intrinsics.areEqual(value.LJIIJ, CollectionsKt__CollectionsKt.emptyList())) {
            compositeEncoderBeginStructure.encodeSerializableElement(pluginGeneratedSerialDescriptor, 10, kSerializerArr[10], value.LJIIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 11) || value.LJIIJJI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 11, kSerializerArr[11], value.LJIIJJI);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
