package X;

import com.amap.api.col.s.cj;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedTextDocument;
import io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0ETA, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0ETA implements GeneratedSerializer<AnimatedTextDocument> {
    public static final C0ETA LIZ;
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
        C0ETA c0eta = new C0ETA();
        LIZ = c0eta;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("io.github.alexzhirkevich.compottie.internal.animation.AnimatedTextDocument", c0eta, 6);
        pluginGeneratedSerialDescriptor.addElement(cj.k, false);
        pluginGeneratedSerialDescriptor.addElement("x", true);
        pluginGeneratedSerialDescriptor.addElement("ix", true);
        pluginGeneratedSerialDescriptor.addElement("sid", true);
        pluginGeneratedSerialDescriptor.addElement("document", true);
        pluginGeneratedSerialDescriptor.addElement("evaluator", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?>[] kSerializerArr = AnimatedTextDocument.LJIIJJI;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{kSerializerArr[0], BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(stringSerializer), C0ETB.LIZ, BuiltinSerializersKt.getNullable(kSerializerArr[5])};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        List list;
        String str;
        Integer num;
        String str2;
        TextDocument textDocument;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = AnimatedTextDocument.LJIIJJI;
        int i2 = 1;
        C0ET7 c0et7 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], null);
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
            num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, IntSerializer.INSTANCE, null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, stringSerializer, null);
            textDocument = (TextDocument) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ETB.LIZ, null);
            c0et7 = (C0ET7) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], null);
            i = 63;
        } else {
            i = 0;
            list = null;
            str = null;
            num = null;
            str2 = null;
            textDocument = null;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        list = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], list);
                        i |= 1;
                        i2 = 1;
                        break;
                    case 1:
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i2, StringSerializer.INSTANCE, str2);
                        i |= 2;
                        break;
                    case 2:
                        num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, IntSerializer.INSTANCE, num);
                        i |= 4;
                        break;
                    case 3:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, StringSerializer.INSTANCE, str);
                        i |= 8;
                        break;
                    case 4:
                        textDocument = (TextDocument) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ETB.LIZ, textDocument);
                        i |= 16;
                        break;
                    case 5:
                        c0et7 = (C0ET7) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], c0et7);
                        i |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new AnimatedTextDocument(i, list, str2, num, str, textDocument, c0et7);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r8, java.lang.Object r9) {
        /*
            r7 = this;
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedTextDocument r9 = (io.github.alexzhirkevich.compottie.internal.animation.AnimatedTextDocument) r9
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r2 = X.C0ETA.LIZIZ
            kotlinx.serialization.encoding.CompositeEncoder r3 = r8.beginStructure(r2)
            kotlinx.serialization.KSerializer<java.lang.Object>[] r6 = io.github.alexzhirkevich.compottie.internal.animation.AnimatedTextDocument.LJIIJJI
            r5 = 0
            r1 = r6[r5]
            java.util.List<io.github.alexzhirkevich.compottie.internal.animation.TextDocumentKeyframe> r0 = r9.LIZ
            r3.encodeSerializableElement(r2, r5, r1, r0)
            r4 = 1
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L27
            java.lang.String r0 = r9.LIZIZ
            if (r0 == 0) goto L2e
        L27:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r0 = r9.LIZIZ
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L2e:
            r4 = 2
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L39
            java.lang.Integer r0 = r9.LIZJ
            if (r0 == 0) goto L40
        L39:
            kotlinx.serialization.internal.IntSerializer r1 = kotlinx.serialization.internal.IntSerializer.INSTANCE
            java.lang.Integer r0 = r9.LIZJ
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L40:
            r4 = 3
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L4b
            java.lang.String r0 = r9.LIZLLL
            if (r0 == 0) goto L52
        L4b:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r0 = r9.LIZLLL
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L52:
            r4 = 4
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L66
            io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument r1 = r9.LJ
            io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument r0 = new io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument
            r0.<init>(r5)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6d
        L66:
            X.0ETB r1 = X.C0ETB.LIZ
            io.github.alexzhirkevich.compottie.internal.helpers.text.TextDocument r0 = r9.LJ
            r3.encodeSerializableElement(r2, r4, r1, r0)
        L6d:
            r4 = 5
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L84
            X.0ET7 r1 = r9.LJFF
            java.lang.String r0 = r9.LIZIZ
            if (r0 == 0) goto L8f
            X.0EXI r0 = X.C0EXJ.LIZ(r0)
        L7e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8b
        L84:
            r1 = r6[r4]
            X.0ET7 r0 = r9.LJFF
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L8b:
            r3.endStructure(r2)
            return
        L8f:
            r0 = 0
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ETA.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
