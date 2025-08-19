package X;

import io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0ETV, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0ETV implements GeneratedSerializer<LottieFontAsset> {
    public static final C0ETV LIZ;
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
        C0ETV c0etv = new C0ETV();
        LIZ = c0etv;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset", c0etv, 7);
        pluginGeneratedSerialDescriptor.addElement("fFamily", false);
        pluginGeneratedSerialDescriptor.addElement("fName", false);
        pluginGeneratedSerialDescriptor.addElement("fStyle", false);
        pluginGeneratedSerialDescriptor.addElement("fPath", true);
        pluginGeneratedSerialDescriptor.addElement("origin", true);
        pluginGeneratedSerialDescriptor.addElement("ascent", false);
        pluginGeneratedSerialDescriptor.addElement("font", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<Object>[] kSerializerArr = LottieFontAsset.LJIIJ;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(C0ETK.LIZ), FloatSerializer.INSTANCE, BuiltinSerializersKt.getNullable(kSerializerArr[6])};
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e A[SYNTHETIC] */
    @Override // kotlinx.serialization.DeserializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deserialize(kotlinx.serialization.encoding.Decoder r21) {
        /*
            r20 = this;
            java.lang.String r0 = "decoder"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r9 = X.C0ETV.LIZIZ
            kotlinx.serialization.encoding.CompositeDecoder r8 = r1.beginStructure(r9)
            kotlinx.serialization.KSerializer<java.lang.Object>[] r11 = io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset.LJIIJ
            boolean r10 = r8.decodeSequentially()
            r7 = 4
            r2 = 0
            r1 = 1
            r0 = 2
            r6 = 5
            r5 = 3
            r4 = 6
            r3 = 0
            if (r10 == 0) goto L56
            java.lang.String r13 = r8.decodeStringElement(r9, r2)
            java.lang.String r14 = r8.decodeStringElement(r9, r1)
            java.lang.String r15 = r8.decodeStringElement(r9, r0)
            kotlinx.serialization.internal.StringSerializer r0 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.Object r1 = r8.decodeNullableSerializableElement(r9, r5, r0, r3)
            java.lang.String r1 = (java.lang.String) r1
            X.0ETK r0 = X.C0ETK.LIZ
            java.lang.Object r2 = r8.decodeNullableSerializableElement(r9, r7, r0, r3)
            io.github.alexzhirkevich.compottie.internal.assets.FontOrigin r2 = (io.github.alexzhirkevich.compottie.internal.assets.FontOrigin) r2
            float r18 = r8.decodeFloatElement(r9, r6)
            r0 = r11[r4]
            java.lang.Object r0 = r8.decodeNullableSerializableElement(r9, r4, r0, r3)
            X.0FC8 r0 = (X.C0FC8) r0
            r12 = 127(0x7f, float:1.78E-43)
        L47:
            r8.endStructure(r9)
            io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset r11 = new io.github.alexzhirkevich.compottie.internal.assets.LottieFontAsset
            r16 = r1
            r17 = r2
            r19 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
            return r11
        L56:
            r18 = 0
            r14 = r3
            r15 = r3
            r13 = r3
            r2 = r3
            r12 = 0
            r0 = r3
        L5e:
            int r1 = r8.decodeElementIndex(r9)
            switch(r1) {
                case -1: goto Laf;
                case 0: goto La4;
                case 1: goto L9c;
                case 2: goto L94;
                case 3: goto L88;
                case 4: goto L7d;
                case 5: goto L76;
                case 6: goto L6b;
                default: goto L65;
            }
        L65:
            kotlinx.serialization.UnknownFieldException r0 = new kotlinx.serialization.UnknownFieldException
            r0.<init>(r1)
            throw r0
        L6b:
            r1 = r11[r4]
            java.lang.Object r0 = r8.decodeNullableSerializableElement(r9, r4, r1, r0)
            X.0FC8 r0 = (X.C0FC8) r0
            r12 = r12 | 64
            goto L92
        L76:
            float r18 = r8.decodeFloatElement(r9, r6)
            r12 = r12 | 32
            goto L92
        L7d:
            X.0ETK r1 = X.C0ETK.LIZ
            java.lang.Object r2 = r8.decodeNullableSerializableElement(r9, r7, r1, r2)
            io.github.alexzhirkevich.compottie.internal.assets.FontOrigin r2 = (io.github.alexzhirkevich.compottie.internal.assets.FontOrigin) r2
            r12 = r12 | 16
            goto L92
        L88:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.Object r3 = r8.decodeNullableSerializableElement(r9, r5, r1, r3)
            java.lang.String r3 = (java.lang.String) r3
            r12 = r12 | 8
        L92:
            r1 = 1
            goto Lac
        L94:
            r1 = 2
            java.lang.String r15 = r8.decodeStringElement(r9, r1)
            r12 = r12 | 4
            goto L5e
        L9c:
            r1 = 1
            java.lang.String r14 = r8.decodeStringElement(r9, r1)
            r12 = r12 | 2
            goto L5e
        La4:
            r1 = 0
            java.lang.String r13 = r8.decodeStringElement(r9, r1)
            r12 = r12 | 1
            r1 = 1
        Lac:
            if (r1 == 0) goto Laf
            goto L5e
        Laf:
            r1 = r3
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ETV.deserialize(kotlinx.serialization.encoding.Decoder):java.lang.Object");
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        LottieFontAsset value = (LottieFontAsset) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = LottieFontAsset.LJIIJ;
        compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 0, value.LIZ);
        compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 1, value.LIZIZ);
        compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 2, value.LIZJ);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || value.LIZLLL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, StringSerializer.INSTANCE, value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ETK.LIZ, value.LJ);
        }
        compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 5, value.LJFF);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || value.LJIIIIZZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], value.LJIIIIZZ);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
