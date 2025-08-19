package X;

import com.bytedance.kmp.performance.model.KPerfFrameTraceData;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.1IhL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public /* synthetic */ class C2394281IhL implements GeneratedSerializer<KPerfFrameTraceData> {
    public static final C2394281IhL LIZ;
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
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        return new KSerializer[]{LongSerializer.INSTANCE, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer, intSerializer};
    }

    static {
        C2394281IhL c2394281IhL = new C2394281IhL();
        LIZ = c2394281IhL;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.performance.model.KPerfFrameTraceData", c2394281IhL, 27);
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
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f6 A[SYNTHETIC] */
    @Override // kotlinx.serialization.DeserializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deserialize(kotlinx.serialization.encoding.Decoder r46) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2394281IhL.deserialize(kotlinx.serialization.encoding.Decoder):java.lang.Object");
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        KPerfFrameTraceData value = (KPerfFrameTraceData) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        KPerfFrameTraceData.LIZIZ(value, compositeEncoderBeginStructure, pluginGeneratedSerialDescriptor);
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
