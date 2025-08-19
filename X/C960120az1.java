package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.performance.model.KPerfMemoryData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0az1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C960120az1 implements GeneratedSerializer<KPerfMemoryData> {
    public static final C960120az1 LIZ;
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
        DoubleSerializer doubleSerializer = DoubleSerializer.INSTANCE;
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        return new KSerializer[]{StringSerializer.INSTANCE, IntSerializer.INSTANCE, doubleSerializer, doubleSerializer, doubleSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer, longSerializer};
    }

    static {
        C960120az1 c960120az1 = new C960120az1();
        LIZ = c960120az1;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.performance.model.KPerfMemoryData", c960120az1, 22);
        pluginGeneratedSerialDescriptor.addElement(Scene.SCENE_SERVICE, true);
        pluginGeneratedSerialDescriptor.addElement("epoch", false);
        pluginGeneratedSerialDescriptor.addElement("duration", false);
        pluginGeneratedSerialDescriptor.addElement("pause_time", false);
        pluginGeneratedSerialDescriptor.addElement("second_pause_time", false);
        pluginGeneratedSerialDescriptor.addElement("mark_count", false);
        pluginGeneratedSerialDescriptor.addElement("root_thread_local_ref_count", false);
        pluginGeneratedSerialDescriptor.addElement("root_stack_ref_count", false);
        pluginGeneratedSerialDescriptor.addElement("root_global_ref_count", false);
        pluginGeneratedSerialDescriptor.addElement("root_stable_ref_count", false);
        pluginGeneratedSerialDescriptor.addElement("memory_usage_before_heap", false);
        pluginGeneratedSerialDescriptor.addElement("memory_usage_after_heap", false);
        pluginGeneratedSerialDescriptor.addElement("heap_swept_count", false);
        pluginGeneratedSerialDescriptor.addElement("heap_kept_count", false);
        pluginGeneratedSerialDescriptor.addElement("extra_swept_count", false);
        pluginGeneratedSerialDescriptor.addElement("extra_kept_count", false);
        pluginGeneratedSerialDescriptor.addElement("system_total_mem", true);
        pluginGeneratedSerialDescriptor.addElement("system_free_mem", true);
        pluginGeneratedSerialDescriptor.addElement("system_available_mem", true);
        pluginGeneratedSerialDescriptor.addElement("app_native_rss", true);
        pluginGeneratedSerialDescriptor.addElement("app_native_pss", true);
        pluginGeneratedSerialDescriptor.addElement("app_native_shared_dirty", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        String strDecodeStringElement;
        long jDecodeLongElement;
        double dDecodeDoubleElement;
        double dDecodeDoubleElement2;
        double dDecodeDoubleElement3;
        long jDecodeLongElement2;
        long jDecodeLongElement3;
        long jDecodeLongElement4;
        long jDecodeLongElement5;
        long jDecodeLongElement6;
        long jDecodeLongElement7;
        long jDecodeLongElement8;
        long jDecodeLongElement9;
        long jDecodeLongElement10;
        long jDecodeLongElement11;
        long jDecodeLongElement12;
        long jDecodeLongElement13;
        long jDecodeLongElement14;
        long jDecodeLongElement15;
        long jDecodeLongElement16;
        long jDecodeLongElement17;
        int iDecodeIntElement;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i2 = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 1);
            dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 2);
            dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 3);
            dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 4);
            jDecodeLongElement9 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 5);
            jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 6);
            jDecodeLongElement10 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 7);
            jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 8);
            jDecodeLongElement11 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 9);
            jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 10);
            jDecodeLongElement12 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 11);
            jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 12);
            jDecodeLongElement13 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 13);
            jDecodeLongElement8 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 14);
            jDecodeLongElement14 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 15);
            jDecodeLongElement7 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 16);
            jDecodeLongElement15 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 17);
            jDecodeLongElement6 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 18);
            jDecodeLongElement16 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 19);
            jDecodeLongElement5 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 20);
            jDecodeLongElement17 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 21);
            i2 = 4194303;
        } else {
            int i3 = 21;
            strDecodeStringElement = null;
            jDecodeLongElement = 0;
            dDecodeDoubleElement = 0.0d;
            dDecodeDoubleElement2 = 0.0d;
            dDecodeDoubleElement3 = 0.0d;
            jDecodeLongElement2 = 0;
            jDecodeLongElement3 = 0;
            jDecodeLongElement4 = 0;
            jDecodeLongElement5 = 0;
            jDecodeLongElement6 = 0;
            jDecodeLongElement7 = 0;
            jDecodeLongElement8 = 0;
            jDecodeLongElement9 = 0;
            jDecodeLongElement10 = 0;
            jDecodeLongElement11 = 0;
            jDecodeLongElement12 = 0;
            jDecodeLongElement13 = 0;
            jDecodeLongElement14 = 0;
            jDecodeLongElement15 = 0;
            jDecodeLongElement16 = 0;
            jDecodeLongElement17 = 0;
            iDecodeIntElement = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
                        i2 |= 1;
                        i3 = 21;
                        if (1 == 0) {
                            break;
                        }
                    case 1:
                        iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 1);
                        i2 |= 2;
                        i3 = 21;
                    case 2:
                        dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 2);
                        i2 |= 4;
                        i3 = 21;
                    case 3:
                        dDecodeDoubleElement3 = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 3);
                        i2 |= 8;
                        i3 = 21;
                    case 4:
                        dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 4);
                        i2 |= 16;
                        i3 = 21;
                    case 5:
                        jDecodeLongElement9 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 5);
                        i2 |= 32;
                        i3 = 21;
                    case 6:
                        jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 6);
                        i2 |= 64;
                        i3 = 21;
                    case 7:
                        jDecodeLongElement10 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 7);
                        i2 |= 128;
                        i3 = 21;
                    case 8:
                        jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 8);
                        i2 |= 256;
                        i3 = 21;
                    case 9:
                        jDecodeLongElement11 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 9);
                        i2 |= 512;
                        i3 = 21;
                    case 10:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 10);
                        i2 |= 1024;
                        i3 = 21;
                    case 11:
                        jDecodeLongElement12 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 11);
                        i2 |= 2048;
                        i3 = 21;
                    case 12:
                        jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 12);
                        i2 |= 4096;
                        i3 = 21;
                    case 13:
                        jDecodeLongElement13 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 13);
                        i2 |= 8192;
                        i3 = 21;
                    case 14:
                        jDecodeLongElement8 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 14);
                        i2 |= 16384;
                        i3 = 21;
                    case 15:
                        jDecodeLongElement14 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 15);
                        i2 |= 32768;
                        i3 = 21;
                    case 16:
                        jDecodeLongElement7 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 16);
                        i2 |= LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                        i3 = 21;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        jDecodeLongElement15 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 17);
                        i2 |= 131072;
                        i3 = 21;
                    case 18:
                        jDecodeLongElement6 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 18);
                        i2 |= 262144;
                        i3 = 21;
                    case 19:
                        jDecodeLongElement16 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 19);
                        i2 |= 524288;
                        i3 = 21;
                    case 20:
                        jDecodeLongElement5 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 20);
                        i = 1048576;
                        i2 |= i;
                        i3 = 21;
                    case 21:
                        jDecodeLongElement17 = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, i3);
                        i = 2097152;
                        i2 |= i;
                        i3 = 21;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new KPerfMemoryData(i2, strDecodeStringElement, iDecodeIntElement, dDecodeDoubleElement2, dDecodeDoubleElement3, dDecodeDoubleElement, jDecodeLongElement9, jDecodeLongElement3, jDecodeLongElement10, jDecodeLongElement4, jDecodeLongElement11, jDecodeLongElement2, jDecodeLongElement12, jDecodeLongElement, jDecodeLongElement13, jDecodeLongElement8, jDecodeLongElement14, jDecodeLongElement7, jDecodeLongElement15, jDecodeLongElement6, jDecodeLongElement16, jDecodeLongElement5, jDecodeLongElement17);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        KPerfMemoryData value = (KPerfMemoryData) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || !Intrinsics.areEqual(value.LIZ, "")) {
            compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 0, value.LIZ);
        }
        compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 1, value.LIZIZ);
        compositeEncoderBeginStructure.encodeDoubleElement(pluginGeneratedSerialDescriptor, 2, value.LIZJ);
        compositeEncoderBeginStructure.encodeDoubleElement(pluginGeneratedSerialDescriptor, 3, value.LIZLLL);
        compositeEncoderBeginStructure.encodeDoubleElement(pluginGeneratedSerialDescriptor, 4, value.LJ);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 5, value.LJFF);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 6, value.LJI);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 7, value.LJII);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 8, value.LJIIIIZZ);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 9, value.LJIIIZ);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 10, value.LJIIJ);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 11, value.LJIIJJI);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 12, value.LJIIL);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 13, value.LJIILIIL);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 14, value.LJIILJJIL);
        compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 15, value.LJIILL);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 16) || value.LJIILLIIL != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 16, value.LJIILLIIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 17) || value.LJIIZILJ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 17, value.LJIIZILJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 18) || value.LJIJ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 18, value.LJIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 19) || value.LJIJI != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 19, value.LJIJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 20) || value.LJIJJ != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 20, value.LJIJJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 21) || value.LJIJJLI != 0) {
            compositeEncoderBeginStructure.encodeLongElement(pluginGeneratedSerialDescriptor, 21, value.LJIJJLI);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
