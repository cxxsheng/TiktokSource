package X;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.kmp.performance.model.KPerfFrameTraceData;
import com.bytedance.kmp.performance.model.PerformanceMetrics;
import com.bytedance.scene.Scene;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.1IhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public /* synthetic */ class C2394261IhJ implements GeneratedSerializer<PerformanceMetrics> {
    public static final C2394261IhJ LIZ;
    public static final PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    static {
        C2394261IhJ c2394261IhJ = new C2394261IhJ();
        LIZ = c2394261IhJ;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.performance.model.PerformanceMetrics", c2394261IhJ, 38);
        pluginGeneratedSerialDescriptor.addElement("timestamp", true);
        pluginGeneratedSerialDescriptor.addElement("frame_total_duration", true);
        pluginGeneratedSerialDescriptor.addElement("frame_interval_duration", true);
        pluginGeneratedSerialDescriptor.addElement("display_refresh_rate", true);
        pluginGeneratedSerialDescriptor.addElement("gc_stw_duration", true);
        pluginGeneratedSerialDescriptor.addElement("forgotten_count", true);
        pluginGeneratedSerialDescriptor.addElement("remembered_count", true);
        pluginGeneratedSerialDescriptor.addElement("ffi_duration", true);
        pluginGeneratedSerialDescriptor.addElement("forgotten_duration", true);
        pluginGeneratedSerialDescriptor.addElement("remembered_duration", true);
        pluginGeneratedSerialDescriptor.addElement("root_layout_duration", true);
        pluginGeneratedSerialDescriptor.addElement("set_content", true);
        pluginGeneratedSerialDescriptor.addElement("async_image_forgotten_count", true);
        pluginGeneratedSerialDescriptor.addElement("async_image_forgotten_duration", true);
        pluginGeneratedSerialDescriptor.addElement("async_image_remembered_count", true);
        pluginGeneratedSerialDescriptor.addElement("async_image_remembered_duration", true);
        pluginGeneratedSerialDescriptor.addElement("compose_applychange_count", true);
        pluginGeneratedSerialDescriptor.addElement("compose_applychange_duration", true);
        pluginGeneratedSerialDescriptor.addElement("compose_recompose_count", true);
        pluginGeneratedSerialDescriptor.addElement("recomposer_recompose_count", true);
        pluginGeneratedSerialDescriptor.addElement("recomposer_recompose_duration", true);
        pluginGeneratedSerialDescriptor.addElement("animation_duration", true);
        pluginGeneratedSerialDescriptor.addElement("compose_recompose_duration", true);
        pluginGeneratedSerialDescriptor.addElement("root_draw_duration", true);
        pluginGeneratedSerialDescriptor.addElement("input_duration", true);
        pluginGeneratedSerialDescriptor.addElement("compose_resource_duration", true);
        pluginGeneratedSerialDescriptor.addElement("compose_resource_count", true);
        pluginGeneratedSerialDescriptor.addElement(Scene.SCENE_SERVICE, true);
        pluginGeneratedSerialDescriptor.addElement("fps", true);
        pluginGeneratedSerialDescriptor.addElement("total_frames", true);
        pluginGeneratedSerialDescriptor.addElement("drop_1_count", true);
        pluginGeneratedSerialDescriptor.addElement("drop_3_count", true);
        pluginGeneratedSerialDescriptor.addElement("drop_6_count", true);
        pluginGeneratedSerialDescriptor.addElement("drop_25_count", true);
        pluginGeneratedSerialDescriptor.addElement("hitch_ratio", true);
        pluginGeneratedSerialDescriptor.addElement("hitch_time", true);
        pluginGeneratedSerialDescriptor.addElement("hitch_count", true);
        pluginGeneratedSerialDescriptor.addElement("touch_ratio", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        DoubleSerializer doubleSerializer = DoubleSerializer.INSTANCE;
        return new KSerializer[]{LongSerializer.INSTANCE, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, StringSerializer.INSTANCE, doubleSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, doubleSerializer, intSerializer, intSerializer, FloatSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        String strDecodeStringElement;
        int iDecodeIntElement;
        int iDecodeIntElement2;
        int iDecodeIntElement3;
        int iDecodeIntElement4;
        int iDecodeIntElement5;
        int iDecodeIntElement6;
        int iDecodeIntElement7;
        int iDecodeIntElement8;
        int iDecodeIntElement9;
        int iDecodeIntElement10;
        int iDecodeIntElement11;
        int iDecodeIntElement12;
        int iDecodeIntElement13;
        int iDecodeIntElement14;
        int iDecodeIntElement15;
        int iDecodeIntElement16;
        int iDecodeIntElement17;
        int iDecodeIntElement18;
        int iDecodeIntElement19;
        int iDecodeIntElement20;
        int iDecodeIntElement21;
        int iDecodeIntElement22;
        int iDecodeIntElement23;
        int iDecodeIntElement24;
        int iDecodeIntElement25;
        int iDecodeIntElement26;
        int iDecodeIntElement27;
        int iDecodeIntElement28;
        int i;
        long jDecodeLongElement;
        double dDecodeDoubleElement;
        double dDecodeDoubleElement2;
        float fDecodeFloatElement;
        int iDecodeIntElement29;
        int iDecodeIntElement30;
        int iDecodeIntElement31;
        int iDecodeIntElement32;
        int iDecodeIntElement33;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i4 = 0;
        int i5 = 5;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 0);
            iDecodeIntElement29 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 1);
            iDecodeIntElement19 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 2);
            iDecodeIntElement18 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 3);
            iDecodeIntElement20 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 4);
            iDecodeIntElement16 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 5);
            iDecodeIntElement22 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 6);
            iDecodeIntElement23 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 7);
            iDecodeIntElement21 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 8);
            iDecodeIntElement17 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 9);
            iDecodeIntElement26 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 10);
            iDecodeIntElement25 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 11);
            iDecodeIntElement24 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 12);
            iDecodeIntElement27 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 13);
            iDecodeIntElement28 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 14);
            iDecodeIntElement30 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 15);
            iDecodeIntElement31 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 16);
            iDecodeIntElement14 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 17);
            iDecodeIntElement10 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 18);
            iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 19);
            iDecodeIntElement8 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 20);
            iDecodeIntElement7 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 21);
            iDecodeIntElement33 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 22);
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 23);
            iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 24);
            iDecodeIntElement12 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 25);
            iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 26);
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 27);
            dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 28);
            iDecodeIntElement13 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 29);
            iDecodeIntElement11 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 30);
            iDecodeIntElement15 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 31);
            iDecodeIntElement9 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 32);
            iDecodeIntElement32 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 33);
            dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 34);
            iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 35);
            iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 36);
            fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 37);
            i4 = -1;
            i = 63;
        } else {
            strDecodeStringElement = null;
            iDecodeIntElement = 0;
            iDecodeIntElement2 = 0;
            iDecodeIntElement3 = 0;
            iDecodeIntElement4 = 0;
            iDecodeIntElement5 = 0;
            iDecodeIntElement6 = 0;
            iDecodeIntElement7 = 0;
            iDecodeIntElement8 = 0;
            iDecodeIntElement9 = 0;
            iDecodeIntElement10 = 0;
            iDecodeIntElement11 = 0;
            iDecodeIntElement12 = 0;
            iDecodeIntElement13 = 0;
            iDecodeIntElement14 = 0;
            iDecodeIntElement15 = 0;
            iDecodeIntElement16 = 0;
            iDecodeIntElement17 = 0;
            iDecodeIntElement18 = 0;
            iDecodeIntElement19 = 0;
            iDecodeIntElement20 = 0;
            iDecodeIntElement21 = 0;
            iDecodeIntElement22 = 0;
            iDecodeIntElement23 = 0;
            iDecodeIntElement24 = 0;
            iDecodeIntElement25 = 0;
            iDecodeIntElement26 = 0;
            iDecodeIntElement27 = 0;
            iDecodeIntElement28 = 0;
            i = 0;
            jDecodeLongElement = 0;
            dDecodeDoubleElement = 0.0d;
            dDecodeDoubleElement2 = 0.0d;
            fDecodeFloatElement = 0.0f;
            iDecodeIntElement29 = 0;
            iDecodeIntElement30 = 0;
            iDecodeIntElement31 = 0;
            iDecodeIntElement32 = 0;
            iDecodeIntElement33 = 0;
            do {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(pluginGeneratedSerialDescriptor, 0);
                        i4 |= 1;
                        i5 = 5;
                        break;
                    case 1:
                        iDecodeIntElement29 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 1);
                        i4 |= 2;
                        i5 = 5;
                        break;
                    case 2:
                        iDecodeIntElement19 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 2);
                        i4 |= 4;
                        i5 = 5;
                        break;
                    case 3:
                        iDecodeIntElement18 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 3);
                        i4 |= 8;
                        i5 = 5;
                        break;
                    case 4:
                        iDecodeIntElement20 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 4);
                        i4 |= 16;
                        i5 = 5;
                        break;
                    case 5:
                        iDecodeIntElement16 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, i5);
                        i4 |= 32;
                        i5 = 5;
                        break;
                    case 6:
                        iDecodeIntElement22 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 6);
                        i4 |= 64;
                        i5 = 5;
                        break;
                    case 7:
                        iDecodeIntElement23 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 7);
                        i4 |= 128;
                        i5 = 5;
                        break;
                    case 8:
                        iDecodeIntElement21 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 8);
                        i4 |= 256;
                        i5 = 5;
                        break;
                    case 9:
                        iDecodeIntElement17 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 9);
                        i4 |= 512;
                        i5 = 5;
                        break;
                    case 10:
                        iDecodeIntElement26 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 10);
                        i4 |= 1024;
                        i5 = 5;
                        break;
                    case 11:
                        iDecodeIntElement25 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 11);
                        i4 |= 2048;
                        i5 = 5;
                        break;
                    case 12:
                        iDecodeIntElement24 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 12);
                        i4 |= 4096;
                        i5 = 5;
                        break;
                    case 13:
                        iDecodeIntElement27 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 13);
                        i4 |= 8192;
                        i5 = 5;
                        break;
                    case 14:
                        iDecodeIntElement28 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 14);
                        i4 |= 16384;
                        i5 = 5;
                        break;
                    case 15:
                        iDecodeIntElement30 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 15);
                        i2 = 32768;
                        i4 |= i2;
                        i5 = 5;
                        break;
                    case 16:
                        iDecodeIntElement31 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 16);
                        i2 = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                        i4 |= i2;
                        i5 = 5;
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        iDecodeIntElement14 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 17);
                        i2 = 131072;
                        i4 |= i2;
                        i5 = 5;
                        break;
                    case 18:
                        iDecodeIntElement10 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 18);
                        i2 = 262144;
                        i4 |= i2;
                        i5 = 5;
                        break;
                    case 19:
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 19);
                        i2 = 524288;
                        i4 |= i2;
                        i5 = 5;
                        break;
                    case 20:
                        iDecodeIntElement8 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 20);
                        i3 = 1048576;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case 21:
                        iDecodeIntElement7 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 21);
                        i3 = 2097152;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        iDecodeIntElement33 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 22);
                        i3 = 4194304;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 23);
                        i3 = 8388608;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case 24:
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 24);
                        i3 = ViewCompat.MEASURED_STATE_TOO_SMALL;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        iDecodeIntElement12 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 25);
                        i3 = a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case 26:
                        iDecodeIntElement6 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 26);
                        i3 = 67108864;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 27);
                        i3 = 134217728;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case 28:
                        dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 28);
                        i3 = 268435456;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case 29:
                        iDecodeIntElement13 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 29);
                        i3 = 536870912;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case 30:
                        iDecodeIntElement11 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 30);
                        i3 = 1073741824;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case 31:
                        iDecodeIntElement15 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 31);
                        i3 = Integer.MIN_VALUE;
                        i4 |= i3;
                        i5 = 5;
                        break;
                    case 32:
                        iDecodeIntElement9 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 32);
                        i |= 1;
                        i5 = 5;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        iDecodeIntElement32 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 33);
                        i |= 2;
                        i5 = 5;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(pluginGeneratedSerialDescriptor, 34);
                        i |= 4;
                        i5 = 5;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        iDecodeIntElement5 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 35);
                        i |= 8;
                        i5 = 5;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 36);
                        i |= 16;
                        i5 = 5;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 37);
                        i |= 32;
                        i5 = 5;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            } while (1 != 0);
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new PerformanceMetrics(i4, i, jDecodeLongElement, iDecodeIntElement29, iDecodeIntElement19, iDecodeIntElement18, iDecodeIntElement20, iDecodeIntElement16, iDecodeIntElement22, iDecodeIntElement23, iDecodeIntElement21, iDecodeIntElement17, iDecodeIntElement26, iDecodeIntElement25, iDecodeIntElement24, iDecodeIntElement27, iDecodeIntElement28, iDecodeIntElement30, iDecodeIntElement31, iDecodeIntElement14, iDecodeIntElement10, iDecodeIntElement2, iDecodeIntElement8, iDecodeIntElement7, iDecodeIntElement33, iDecodeIntElement, iDecodeIntElement4, iDecodeIntElement12, iDecodeIntElement6, strDecodeStringElement, dDecodeDoubleElement, iDecodeIntElement13, iDecodeIntElement11, iDecodeIntElement15, iDecodeIntElement9, iDecodeIntElement32, dDecodeDoubleElement2, iDecodeIntElement5, iDecodeIntElement3, fDecodeFloatElement);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        PerformanceMetrics value = (PerformanceMetrics) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        KPerfFrameTraceData.LIZIZ(value, compositeEncoderBeginStructure, pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 27) || !Intrinsics.areEqual(value.LJJIII, "")) {
            compositeEncoderBeginStructure.encodeStringElement(pluginGeneratedSerialDescriptor, 27, value.LJJIII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 28) || Double.compare(value.LJJIIJZLJL, 0.0d) != 0) {
            compositeEncoderBeginStructure.encodeDoubleElement(pluginGeneratedSerialDescriptor, 28, value.LJJIIJZLJL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 29) || value.LJJIIZ != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 29, value.LJJIIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 30) || value.LJJIIZI != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 30, value.LJJIIZI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 31) || value.LJJIJ != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 31, value.LJJIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 32) || value.LJJIJIIJI != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 32, value.LJJIJIIJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 33) || value.LJJIJIIJIL != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 33, value.LJJIJIIJIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 34) || Double.compare(value.LJJIJIL, 0.0d) != 0) {
            compositeEncoderBeginStructure.encodeDoubleElement(pluginGeneratedSerialDescriptor, 34, value.LJJIJIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 35) || value.LJJIJL != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 35, value.LJJIJL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 36) || value.LJJIJLIJ != 0) {
            compositeEncoderBeginStructure.encodeIntElement(pluginGeneratedSerialDescriptor, 36, value.LJJIJLIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 37) || Float.compare(value.LJJIL, 0.0f) != 0) {
            compositeEncoderBeginStructure.encodeFloatElement(pluginGeneratedSerialDescriptor, 37, value.LJJIL);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
