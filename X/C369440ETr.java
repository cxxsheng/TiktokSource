package X;

import io.github.alexzhirkevich.compottie.internal.helpers.FillRule;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.IntSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0ETr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C369440ETr implements GeneratedSerializer<FillRule> {
    public static final C369440ETr LIZ;
    public static final InlineClassDescriptor LIZIZ;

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
        return new KSerializer[]{IntSerializer.INSTANCE};
    }

    static {
        C369440ETr c369440ETr = new C369440ETr();
        LIZ = c369440ETr;
        InlineClassDescriptor inlineClassDescriptor = new InlineClassDescriptor("io.github.alexzhirkevich.compottie.internal.helpers.FillRule", c369440ETr);
        inlineClassDescriptor.addElement("type", false);
        LIZIZ = inlineClassDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new FillRule(decoder.decodeInline(LIZIZ).decodeInt());
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        int i = ((FillRule) obj).LIZ;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Encoder encoderEncodeInline = encoder.encodeInline(LIZIZ);
        if (encoderEncodeInline != null) {
            encoderEncodeInline.encodeInt(i);
        }
    }
}
