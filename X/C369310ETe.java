package X;

import io.github.alexzhirkevich.compottie.internal.helpers.DashType;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0ETe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C369310ETe implements GeneratedSerializer<DashType> {
    public static final C369310ETe LIZ;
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
        return new KSerializer[]{StringSerializer.INSTANCE};
    }

    static {
        C369310ETe c369310ETe = new C369310ETe();
        LIZ = c369310ETe;
        InlineClassDescriptor inlineClassDescriptor = new InlineClassDescriptor("io.github.alexzhirkevich.compottie.internal.helpers.DashType", c369310ETe);
        inlineClassDescriptor.addElement("type", false);
        LIZIZ = inlineClassDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        String type = decoder.decodeInline(LIZIZ).decodeString();
        Intrinsics.checkNotNullParameter(type, "type");
        return new DashType(type);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        String value = ((DashType) obj).LIZ;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Encoder encoderEncodeInline = encoder.encodeInline(LIZIZ);
        if (encoderEncodeInline != null) {
            encoderEncodeInline.encodeString(value);
        }
    }
}
