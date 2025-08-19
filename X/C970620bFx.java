package X;

import Y.AObjectS31S0000000_23;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.0bFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970620bFx implements KSerializer<DateTimeUnit.TimeBased> {
    public static final C970620bFx LIZ = new C970620bFx();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS31S0000000_23(9));

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) LIZIZ.getValue();
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        long jDecodeLongElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
        boolean zDecodeSequentially = compositeDecoderBeginStructure.decodeSequentially();
        C970620bFx c970620bFx = LIZ;
        boolean z = true;
        if (zDecodeSequentially) {
            jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(c970620bFx.getDescriptor(), 0);
        } else {
            jDecodeLongElement = 0;
            z = false;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(c970620bFx.getDescriptor());
                if (iDecodeElementIndex == -1) {
                    break;
                }
                if (iDecodeElementIndex == 0) {
                    jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(c970620bFx.getDescriptor(), 0);
                    z = true;
                } else {
                    C970600bFv.LIZ(iDecodeElementIndex);
                    throw null;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(descriptor);
        if (z) {
            return new DateTimeUnit.TimeBased(jDecodeLongElement);
        }
        throw new MissingFieldException("nanoseconds", getDescriptor().getSerialName());
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        DateTimeUnit.TimeBased value = (DateTimeUnit.TimeBased) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
        compositeEncoderBeginStructure.encodeLongElement(LIZ.getDescriptor(), 0, value.LIZ);
        compositeEncoderBeginStructure.endStructure(descriptor);
    }
}
