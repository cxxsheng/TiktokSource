package X;

import io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType;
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
/* renamed from: X.0ETL, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0ETL implements GeneratedSerializer<TrimPathType> {
    public static final C0ETL LIZ;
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
        C0ETL c0etl = new C0ETL();
        LIZ = c0etl;
        InlineClassDescriptor inlineClassDescriptor = new InlineClassDescriptor("io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType", c0etl);
        inlineClassDescriptor.addElement("type", false);
        LIZIZ = inlineClassDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return new TrimPathType(decoder.decodeInline(LIZIZ).decodeByte());
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        byte b = ((TrimPathType) obj).LIZ;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Encoder encoderEncodeInline = encoder.encodeInline(LIZIZ);
        if (encoderEncodeInline != null) {
            encoderEncodeInline.encodeByte(b);
        }
    }
}
