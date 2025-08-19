package X;

import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape;
import io.github.alexzhirkevich.compottie.internal.helpers.Mask;
import io.github.alexzhirkevich.compottie.internal.helpers.MaskMode;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0EUP, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0EUP implements GeneratedSerializer<Mask> {
    public static final C0EUP LIZ;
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
        C0EUP c0eup = new C0EUP();
        LIZ = c0eup;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.github.alexzhirkevich.compottie.internal.helpers.Mask", c0eup, 6);
        pluginGeneratedSerialDescriptor.addElement("inv", true);
        pluginGeneratedSerialDescriptor.addElement("pt", true);
        pluginGeneratedSerialDescriptor.addElement("o", true);
        pluginGeneratedSerialDescriptor.addElement("mode", true);
        pluginGeneratedSerialDescriptor.addElement("cl", true);
        pluginGeneratedSerialDescriptor.addElement("x", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        C0ES2 c0es2 = C0ES2.LIZ;
        return new KSerializer[]{booleanSerializer, BuiltinSerializersKt.getNullable(C0ES6.LIZ), BuiltinSerializersKt.getNullable(c0es2), C0EUQ.LIZ, BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(c0es2)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        AnimatedNumber animatedNumber;
        Boolean bool;
        AnimatedNumber animatedNumber2;
        String str;
        boolean zDecodeBooleanElement;
        int i;
        MaskMode maskMode;
        AnimatedShape animatedShape;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i2 = 4;
        AnimatedShape animatedShape2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 0);
            animatedShape = (AnimatedShape) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C0ES6.LIZ, null);
            C0ES2 c0es2 = C0ES2.LIZ;
            animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, c0es2, null);
            MaskMode maskMode2 = (MaskMode) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C0EUQ.LIZ, null);
            if (maskMode2 != null) {
                str = maskMode2.LIZ;
            } else {
                str = null;
            }
            bool = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, BooleanSerializer.INSTANCE, null);
            animatedNumber2 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, c0es2, null);
            i = 63;
        } else {
            animatedNumber = null;
            bool = null;
            animatedNumber2 = null;
            str = null;
            zDecodeBooleanElement = false;
            i = 0;
            do {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        animatedShape = animatedShape2;
                        break;
                    case 0:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 0);
                        i |= 1;
                        break;
                    case 1:
                        animatedShape2 = (AnimatedShape) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C0ES6.LIZ, animatedShape2);
                        i |= 2;
                        break;
                    case 2:
                        animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C0ES2.LIZ, animatedNumber);
                        i |= 4;
                        break;
                    case 3:
                        C0EUQ c0euq = C0EUQ.LIZ;
                        if (str != null) {
                            maskMode = new MaskMode(str);
                        } else {
                            maskMode = null;
                        }
                        MaskMode maskMode3 = (MaskMode) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, c0euq, maskMode);
                        if (maskMode3 != null) {
                            str = maskMode3.LIZ;
                        } else {
                            str = null;
                        }
                        i |= 8;
                        break;
                    case 4:
                        bool = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i2, BooleanSerializer.INSTANCE, bool);
                        i |= 16;
                        break;
                    case 5:
                        animatedNumber2 = (AnimatedNumber) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C0ES2.LIZ, animatedNumber2);
                        i |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 4;
            } while (1 != 0);
            animatedShape = animatedShape2;
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Mask(i, zDecodeBooleanElement, animatedShape, animatedNumber, str, bool, animatedNumber2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r7, java.lang.Object r8) {
        /*
            r6 = this;
            io.github.alexzhirkevich.compottie.internal.helpers.Mask r8 = (io.github.alexzhirkevich.compottie.internal.helpers.Mask) r8
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r3 = X.C0EUP.LIZIZ
            kotlinx.serialization.encoding.CompositeEncoder r4 = r7.beginStructure(r3)
            r1 = 0
            boolean r0 = r4.shouldEncodeElementDefault(r3, r1)
            r2 = 1
            if (r0 != 0) goto L1e
            boolean r0 = r8.LIZ
            if (r0 == 0) goto L23
        L1e:
            boolean r0 = r8.LIZ
            r4.encodeBooleanElement(r3, r1, r0)
        L23:
            boolean r0 = r4.shouldEncodeElementDefault(r3, r2)
            if (r0 != 0) goto L2d
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape r0 = r8.LIZIZ
            if (r0 == 0) goto L34
        L2d:
            X.0ES6 r1 = X.C0ES6.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedShape r0 = r8.LIZIZ
            r4.encodeNullableSerializableElement(r3, r2, r1, r0)
        L34:
            r2 = 2
            boolean r0 = r4.shouldEncodeElementDefault(r3, r2)
            if (r0 != 0) goto L3f
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r0 = r8.LIZJ
            if (r0 == 0) goto L46
        L3f:
            X.0ES2 r1 = X.C0ES2.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r0 = r8.LIZJ
            r4.encodeNullableSerializableElement(r3, r2, r1, r0)
        L46:
            r5 = 3
            boolean r0 = r4.shouldEncodeElementDefault(r3, r5)
            if (r0 != 0) goto L5c
            java.lang.String r1 = r8.LIZLLL
            io.github.alexzhirkevich.compottie.internal.helpers.MaskMode$Companion r0 = io.github.alexzhirkevich.compottie.internal.helpers.MaskMode.Companion
            r0.getClass()
            java.lang.String r0 = io.github.alexzhirkevich.compottie.internal.helpers.MaskMode.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L68
        L5c:
            X.0EUQ r2 = X.C0EUQ.LIZ
            java.lang.String r1 = r8.LIZLLL
            io.github.alexzhirkevich.compottie.internal.helpers.MaskMode r0 = new io.github.alexzhirkevich.compottie.internal.helpers.MaskMode
            r0.<init>(r1)
            r4.encodeSerializableElement(r3, r5, r2, r0)
        L68:
            r2 = 4
            boolean r0 = r4.shouldEncodeElementDefault(r3, r2)
            if (r0 != 0) goto L73
            java.lang.Boolean r0 = r8.LJ
            if (r0 == 0) goto L7a
        L73:
            kotlinx.serialization.internal.BooleanSerializer r1 = kotlinx.serialization.internal.BooleanSerializer.INSTANCE
            java.lang.Boolean r0 = r8.LJ
            r4.encodeNullableSerializableElement(r3, r2, r1, r0)
        L7a:
            r2 = 5
            boolean r0 = r4.shouldEncodeElementDefault(r3, r2)
            if (r0 != 0) goto L85
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r0 = r8.LJFF
            if (r0 == 0) goto L8c
        L85:
            X.0ES2 r1 = X.C0ES2.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r0 = r8.LJFF
            r4.encodeNullableSerializableElement(r3, r2, r1, r0)
        L8c:
            r4.endStructure(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0EUP.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
