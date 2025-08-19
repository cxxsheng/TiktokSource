package X;

import io.github.alexzhirkevich.compottie.internal.assets.CharacterPath;
import io.github.alexzhirkevich.compottie.internal.helpers.Transform;
import io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer;
import io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer$$serializer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0ETz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C369520ETz implements GeneratedSerializer<CharacterPath.Precomp> {
    public static final C369520ETz LIZ;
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
        C369520ETz c369520ETz = new C369520ETz();
        LIZ = c369520ETz;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.github.alexzhirkevich.compottie.internal.assets.CharacterPath.Precomp", c369520ETz, 6);
        pluginGeneratedSerialDescriptor.addElement("refId", true);
        pluginGeneratedSerialDescriptor.addElement("tr", true);
        pluginGeneratedSerialDescriptor.addElement("ip", true);
        pluginGeneratedSerialDescriptor.addElement("op", true);
        pluginGeneratedSerialDescriptor.addElement("sr", true);
        pluginGeneratedSerialDescriptor.addElement("layer", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), C0EUC.LIZ, BuiltinSerializersKt.getNullable(floatSerializer), BuiltinSerializersKt.getNullable(floatSerializer), floatSerializer, BuiltinSerializersKt.getNullable(PrecompositionLayer$$serializer.LIZ)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        float fDecodeFloatElement;
        String str;
        Transform transform;
        Float f;
        Float f2;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i2 = 1;
        PrecompositionLayer precompositionLayer = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, null);
            transform = (Transform) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, C0EUC.LIZ, null);
            FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
            f2 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, floatSerializer, null);
            f = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, floatSerializer, null);
            fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 4);
            precompositionLayer = (PrecompositionLayer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, PrecompositionLayer$$serializer.LIZ, null);
            i = 63;
        } else {
            fDecodeFloatElement = 0.0f;
            str = null;
            transform = null;
            f = null;
            f2 = null;
            i = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, str);
                        i |= 1;
                        i2 = 1;
                        if (1 == 0) {
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        transform = (Transform) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i2, C0EUC.LIZ, transform);
                        i |= 2;
                        break;
                    case 2:
                        f2 = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, FloatSerializer.INSTANCE, f2);
                        i |= 4;
                        break;
                    case 3:
                        f = (Float) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, FloatSerializer.INSTANCE, f);
                        i |= 8;
                        break;
                    case 4:
                        fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 4);
                        i |= 16;
                        break;
                    case 5:
                        precompositionLayer = (PrecompositionLayer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, PrecompositionLayer$$serializer.LIZ, precompositionLayer);
                        i |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new CharacterPath.Precomp(i, str, transform, f2, f, fDecodeFloatElement, precompositionLayer);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r12, java.lang.Object r13) {
        /*
            r11 = this;
            io.github.alexzhirkevich.compottie.internal.assets.CharacterPath$Precomp r13 = (io.github.alexzhirkevich.compottie.internal.assets.CharacterPath.Precomp) r13
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r2 = X.C369520ETz.LIZIZ
            kotlinx.serialization.encoding.CompositeEncoder r3 = r12.beginStructure(r2)
            r5 = 0
            boolean r0 = r3.shouldEncodeElementDefault(r2, r5)
            r4 = 1
            if (r0 != 0) goto L1e
            java.lang.String r0 = r13.LIZ
            if (r0 == 0) goto L25
        L1e:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r0 = r13.LIZ
            r3.encodeNullableSerializableElement(r2, r5, r1, r0)
        L25:
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L38
            io.github.alexzhirkevich.compottie.internal.helpers.Transform r1 = r13.LIZIZ
            io.github.alexzhirkevich.compottie.internal.helpers.Transform r0 = new io.github.alexzhirkevich.compottie.internal.helpers.Transform
            r0.<init>(r5)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L3f
        L38:
            X.0EUC r1 = X.C0EUC.LIZ
            io.github.alexzhirkevich.compottie.internal.helpers.Transform r0 = r13.LIZIZ
            r3.encodeSerializableElement(r2, r4, r1, r0)
        L3f:
            r4 = 2
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L4a
            java.lang.Float r0 = r13.LIZJ
            if (r0 == 0) goto L51
        L4a:
            kotlinx.serialization.internal.FloatSerializer r1 = kotlinx.serialization.internal.FloatSerializer.INSTANCE
            java.lang.Float r0 = r13.LIZJ
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L51:
            r4 = 3
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L5c
            java.lang.Float r0 = r13.LIZLLL
            if (r0 == 0) goto L63
        L5c:
            kotlinx.serialization.internal.FloatSerializer r1 = kotlinx.serialization.internal.FloatSerializer.INSTANCE
            java.lang.Float r0 = r13.LIZLLL
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L63:
            r4 = 4
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L74
            float r1 = r13.LJ
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = java.lang.Float.compare(r1, r0)
            if (r0 == 0) goto L79
        L74:
            float r0 = r13.LJ
            r3.encodeFloatElement(r2, r4, r0)
        L79:
            r4 = 5
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L99
            io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer r0 = r13.LJFF
            java.lang.String r6 = r13.LIZ
            if (r6 == 0) goto La4
            io.github.alexzhirkevich.compottie.internal.helpers.Transform r10 = r13.LIZIZ
            java.lang.Float r7 = r13.LIZJ
            java.lang.Float r8 = r13.LIZLLL
            float r9 = r13.LJ
            io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer r5 = new io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer
            r5.<init>(r6, r7, r8, r9, r10)
        L93:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto La0
        L99:
            io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer$$serializer r1 = io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer$$serializer.LIZ
            io.github.alexzhirkevich.compottie.internal.layers.PrecompositionLayer r0 = r13.LJFF
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        La0:
            r3.endStructure(r2)
            return
        La4:
            r5 = 0
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C369520ETz.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
