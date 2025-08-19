package X;

import io.github.alexzhirkevich.compottie.internal.helpers.text.TextCaps;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextJustify;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0ETB, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0ETB implements GeneratedSerializer<TextDocument> {
    public static final C0ETB LIZ;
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
        C0ETB c0etb = new C0ETB();
        LIZ = c0etb;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument", c0etb, 14);
        pluginGeneratedSerialDescriptor.addElement("f", true);
        pluginGeneratedSerialDescriptor.addElement("fc", true);
        pluginGeneratedSerialDescriptor.addElement("sc", true);
        pluginGeneratedSerialDescriptor.addElement("sw", true);
        pluginGeneratedSerialDescriptor.addElement("of", true);
        pluginGeneratedSerialDescriptor.addElement("s", true);
        pluginGeneratedSerialDescriptor.addElement("lh", true);
        pluginGeneratedSerialDescriptor.addElement("sz", true);
        pluginGeneratedSerialDescriptor.addElement("ps", true);
        pluginGeneratedSerialDescriptor.addElement("t", true);
        pluginGeneratedSerialDescriptor.addElement("j", true);
        pluginGeneratedSerialDescriptor.addElement("ca", true);
        pluginGeneratedSerialDescriptor.addElement("tr", true);
        pluginGeneratedSerialDescriptor.addElement("ls", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<Object>[] kSerializerArr = TextDocument.LJIILJJIL;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(kSerializerArr[1]), BuiltinSerializersKt.getNullable(kSerializerArr[2]), floatSerializer, BooleanSerializer.INSTANCE, floatSerializer, floatSerializer, BuiltinSerializersKt.getNullable(kSerializerArr[7]), BuiltinSerializersKt.getNullable(kSerializerArr[8]), BuiltinSerializersKt.getNullable(stringSerializer), C0ETE.LIZ, C0ETD.LIZ, BuiltinSerializersKt.getNullable(floatSerializer), BuiltinSerializersKt.getNullable(floatSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        String str;
        TextCaps textCaps;
        List list;
        List list2;
        Float f;
        String str2;
        float fDecodeFloatElement;
        float fDecodeFloatElement2;
        float fDecodeFloatElement3;
        List list3;
        List list4;
        TextJustify textJustify;
        boolean zDecodeBooleanElement;
        Float f2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = TextDocument.LJIILJJIL;
        Float f3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
            list4 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], null);
            list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], null);
            fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 3);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 4);
            fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 5);
            fDecodeFloatElement3 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 6);
            list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], null);
            list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, kSerializerArr[8], null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 9, stringSerializer, null);
            textJustify = (TextJustify) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 10, C0ETE.LIZ, null);
            textCaps = (TextCaps) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 11, C0ETD.LIZ, null);
            FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
            f2 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 12, floatSerializer, null);
            f = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 13, floatSerializer, null);
            i = 16383;
        } else {
            int i2 = 13;
            i = 0;
            str = null;
            textCaps = null;
            list = null;
            list2 = null;
            f = null;
            str2 = null;
            fDecodeFloatElement = 0.0f;
            fDecodeFloatElement2 = 0.0f;
            fDecodeFloatElement3 = 0.0f;
            list3 = null;
            list4 = null;
            textJustify = null;
            zDecodeBooleanElement = false;
            do {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        f2 = f3;
                        break;
                    case 0:
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, str2);
                        i |= 1;
                        break;
                    case 1:
                        list4 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], list4);
                        i |= 2;
                        break;
                    case 2:
                        list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], list3);
                        i |= 4;
                        break;
                    case 3:
                        fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 3);
                        i |= 8;
                        break;
                    case 4:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 4);
                        i |= 16;
                        break;
                    case 5:
                        fDecodeFloatElement2 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 5);
                        i |= 32;
                        break;
                    case 6:
                        fDecodeFloatElement3 = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 6);
                        i |= 64;
                        break;
                    case 7:
                        list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], list);
                        i |= 128;
                        break;
                    case 8:
                        list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, kSerializerArr[8], list2);
                        i |= 256;
                        break;
                    case 9:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 9, StringSerializer.INSTANCE, str);
                        i |= 512;
                        break;
                    case 10:
                        textJustify = (TextJustify) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 10, C0ETE.LIZ, textJustify);
                        i |= 1024;
                        break;
                    case 11:
                        textCaps = (TextCaps) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 11, C0ETD.LIZ, textCaps);
                        i |= 2048;
                        break;
                    case 12:
                        f3 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 12, FloatSerializer.INSTANCE, f3);
                        i |= 4096;
                        break;
                    case 13:
                        f = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i2, FloatSerializer.INSTANCE, f);
                        i |= 8192;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 13;
            } while (1 != 0);
            f2 = f3;
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new TextDocument(i, str2, list4, list3, fDecodeFloatElement, zDecodeBooleanElement, fDecodeFloatElement2, fDecodeFloatElement3, list, list2, str, textJustify, textCaps, f2, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012c  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ETB.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
