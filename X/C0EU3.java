package X;

import io.github.alexzhirkevich.compottie.internal.helpers.MatteMode;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ByteSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0EU3, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0EU3 implements GeneratedSerializer<MatteMode> {
    public static final C0EU3 LIZ;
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
        return new KSerializer[]{ByteSerializer.INSTANCE};
    }

    static {
        C0EU3 c0eu3 = new C0EU3();
        LIZ = c0eu3;
        InlineClassDescriptor inlineClassDescriptor = new InlineClassDescriptor("io.github.alexzhirkevich.compottie.internal.helpers.MatteMode", c0eu3);
        inlineClassDescriptor.addElement("mode", false);
        LIZIZ = inlineClassDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new MatteMode(decoder.decodeInline(LIZIZ).decodeByte());
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        byte b = ((MatteMode) obj).LIZ;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Encoder encoderEncodeInline = encoder.encodeInline(LIZIZ);
        if (encoderEncodeInline != null) {
            encoderEncodeInline.encodeByte(b);
        }
    }
}
