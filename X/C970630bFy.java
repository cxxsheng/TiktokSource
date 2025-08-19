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

/* renamed from: X.0bFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970630bFy implements KSerializer<DateTimeUnit.DayBased> {
    public static final C970630bFy LIZ = new C970630bFy();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS31S0000000_23(7));

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) LIZIZ.getValue();
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int iDecodeIntElement;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
        boolean zDecodeSequentially = compositeDecoderBeginStructure.decodeSequentially();
        C970630bFy c970630bFy = LIZ;
        boolean z = true;
        if (zDecodeSequentially) {
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(c970630bFy.getDescriptor(), 0);
        } else {
            iDecodeIntElement = 0;
            z = false;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(c970630bFy.getDescriptor());
                if (iDecodeElementIndex == -1) {
                    break;
                }
                if (iDecodeElementIndex == 0) {
                    iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(c970630bFy.getDescriptor(), 0);
                    z = true;
                } else {
                    C970600bFv.LIZ(iDecodeElementIndex);
                    throw null;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(descriptor);
        if (z) {
            return new DateTimeUnit.DayBased(iDecodeIntElement);
        }
        throw new MissingFieldException("days", getDescriptor().getSerialName());
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        DateTimeUnit.DayBased value = (DateTimeUnit.DayBased) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
        compositeEncoderBeginStructure.encodeIntElement(LIZ.getDescriptor(), 0, value.LIZ);
        compositeEncoderBeginStructure.endStructure(descriptor);
    }
}
