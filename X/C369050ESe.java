package X;

import com.bytedance.kmp.live.common.ui.staticimage.config.Style;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0ESe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C369050ESe implements GeneratedSerializer<Style> {
    public static final C369050ESe LIZ;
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
        return new KSerializer[]{Style.LIZIZ[0]};
    }

    static {
        C369050ESe c369050ESe = new C369050ESe();
        LIZ = c369050ESe;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.common.ui.staticimage.config.Style", c369050ESe, 1);
        pluginGeneratedSerialDescriptor.addElement("value", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = Style.LIZIZ;
        int i = 1;
        List list = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], null);
        } else {
            i = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                if (iDecodeElementIndex == -1) {
                    break;
                }
                if (iDecodeElementIndex == 0) {
                    list = (List) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, kSerializerArr[0], list);
                    i |= 1;
                } else {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Style(i, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r8, java.lang.Object r9) {
        /*
            r7 = this;
            com.bytedance.kmp.live.common.ui.staticimage.config.Style r9 = (com.bytedance.kmp.live.common.ui.staticimage.config.Style) r9
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r6 = X.C369050ESe.LIZIZ
            kotlinx.serialization.encoding.CompositeEncoder r5 = r8.beginStructure(r6)
            kotlinx.serialization.KSerializer<java.lang.Object>[] r4 = com.bytedance.kmp.live.common.ui.staticimage.config.Style.LIZIZ
            r3 = 0
            boolean r0 = r5.shouldEncodeElementDefault(r6, r3)
            if (r0 != 0) goto L30
            java.util.List<com.bytedance.kmp.live.common.ui.staticimage.config.StyleBiz> r2 = r9.LIZ
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.bytedance.kmp.live.common.ui.staticimage.config.StyleBiz r0 = new com.bytedance.kmp.live.common.ui.staticimage.config.StyleBiz
            r0.<init>(r3)
            r1.add(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 != 0) goto L37
        L30:
            r1 = r4[r3]
            java.util.List<com.bytedance.kmp.live.common.ui.staticimage.config.StyleBiz> r0 = r9.LIZ
            r5.encodeSerializableElement(r6, r3, r1, r0)
        L37:
            r5.endStructure(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C369050ESe.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
