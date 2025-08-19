package X;

import io.github.alexzhirkevich.compottie.internal.helpers.text.TextGrouping;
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
/* renamed from: X.0EUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C369630EUk implements GeneratedSerializer<TextGrouping> {
    public static final C369630EUk LIZ;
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
        C369630EUk c369630EUk = new C369630EUk();
        LIZ = c369630EUk;
        InlineClassDescriptor inlineClassDescriptor = new InlineClassDescriptor("io.github.alexzhirkevich.compottie.internal.helpers.text.TextGrouping", c369630EUk);
        inlineClassDescriptor.addElement("type", false);
        LIZIZ = inlineClassDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new TextGrouping(decoder.decodeInline(LIZIZ).decodeInt());
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        int i = ((TextGrouping) obj).LIZ;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Encoder encoderEncodeInline = encoder.encodeInline(LIZIZ);
        if (encoderEncodeInline != null) {
            encoderEncodeInline.encodeInt(i);
        }
    }
}
