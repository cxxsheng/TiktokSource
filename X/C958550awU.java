package X;

import com.bytedance.kmp.performance.DropFrameMobData;
import com.bytedance.scene.Scene;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0awU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C958550awU implements GeneratedSerializer<DropFrameMobData> {
    public static final C958550awU LIZ;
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
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        return new KSerializer[]{stringSerializer, stringSerializer, longSerializer, BooleanSerializer.INSTANCE, intSerializer, longSerializer, intSerializer, longSerializer, intSerializer, longSerializer, intSerializer, longSerializer, intSerializer};
    }

    static {
        C958550awU c958550awU = new C958550awU();
        LIZ = c958550awU;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.performance.DropFrameMobData", c958550awU, 13);
        pluginGeneratedSerialDescriptor.addElement(Scene.SCENE_SERVICE, false);
        pluginGeneratedSerialDescriptor.addElement("device_model", false);
        pluginGeneratedSerialDescriptor.addElement("duration", false);
        pluginGeneratedSerialDescriptor.addElement("is_tracing", false);
        pluginGeneratedSerialDescriptor.addElement("tracing_times", true);
        pluginGeneratedSerialDescriptor.addElement("drop_1_duration", true);
        pluginGeneratedSerialDescriptor.addElement("drop_1_count", true);
        pluginGeneratedSerialDescriptor.addElement("drop_3_duration", true);
        pluginGeneratedSerialDescriptor.addElement("drop_3_count", true);
        pluginGeneratedSerialDescriptor.addElement("drop_7_duration", true);
        pluginGeneratedSerialDescriptor.addElement("drop_7_count", true);
        pluginGeneratedSerialDescriptor.addElement("drop_25_duration", true);
        pluginGeneratedSerialDescriptor.addElement("drop_25_count", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        String strDecodeStringElement;
        String strDecodeStringElement2;
        int iDecodeIntElement;
        int iDecodeIntElement2;
        int iDecodeIntElement3;
        int iDecodeIntElement4;
        long jDecodeLongElement;
        long jDecodeLongElement2;
        long jDecodeLongElement3;
        long jDecodeLongElement4;
        long jDecodeLongElement5;
        boolean zDecodeBooleanElement;
        int iDecodeIntElement5;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
            strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 1);
            jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 2);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 3);
            iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 4);
            jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 5);
            iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 6);
            jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 7);
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 8);
            jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 9);
            iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 10);
            jDecodeLongElement5 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 11);
            iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 12);
            i = 8191;
        } else {
            strDecodeStringElement = null;
            strDecodeStringElement2 = null;
            iDecodeIntElement = 0;
            iDecodeIntElement2 = 0;
            iDecodeIntElement3 = 0;
            iDecodeIntElement4 = 0;
            jDecodeLongElement = 0;
            jDecodeLongElement2 = 0;
            jDecodeLongElement3 = 0;
            jDecodeLongElement4 = 0;
            jDecodeLongElement5 = 0;
            zDecodeBooleanElement = false;
            iDecodeIntElement5 = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
                        i |= 1;
                        continue;
                    case 1:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 1);
                        i |= 2;
                        continue;
                    case 2:
                        jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 2);
                        i |= 4;
                        break;
                    case 3:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 3);
                        i |= 8;
                        break;
                    case 4:
                        iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 4);
                        i |= 16;
                        break;
                    case 5:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 5);
                        i |= 32;
                        break;
                    case 6:
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 6);
                        i |= 64;
                        break;
                    case 7:
                        jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 7);
                        i |= 128;
                        break;
                    case 8:
                        iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 8);
                        i |= 256;
                        break;
                    case 9:
                        jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 9);
                        i |= 512;
                        break;
                    case 10:
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 10);
                        i |= 1024;
                        break;
                    case 11:
                        jDecodeLongElement5 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 11);
                        i |= 2048;
                        break;
                    case 12:
                        iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 12);
                        i |= 4096;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                if (1 != 0) {
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new DropFrameMobData(i, strDecodeStringElement, strDecodeStringElement2, jDecodeLongElement3, zDecodeBooleanElement, iDecodeIntElement5, jDecodeLongElement2, iDecodeIntElement2, jDecodeLongElement, iDecodeIntElement, jDecodeLongElement4, iDecodeIntElement4, jDecodeLongElement5, iDecodeIntElement3);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        DropFrameMobData value = (DropFrameMobData) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 0, value.LIZ);
        compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 1, value.LIZIZ);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 2, value.LIZJ);
        compositeEncoderBeginStructure.encodeBooleanElement(pluginGeneratedSerialDescriptor, 3, value.LIZLLL);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJ != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 4, value.LJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJFF != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 5, value.LJFF);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || value.LJI != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 6, value.LJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 7) || value.LJII != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 7, value.LJII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 8) || value.LJIIIIZZ != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 8, value.LJIIIIZZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 9) || value.LJIIIZ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 9, value.LJIIIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 10) || value.LJIIJ != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 10, value.LJIIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 11) || value.LJIIJJI != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 11, value.LJIIJJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 12) || value.LJIIL != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 12, value.LJIIL);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
