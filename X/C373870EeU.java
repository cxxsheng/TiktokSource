package X;

import com.bytedance.kmp.live.bean.live_tab.skylight.AppointmentData;
import com.bytedance.kmp.live.bean.live_tab.skylight.HistoryData;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabComponentData;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabFeedResponse;
import com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabTabData;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
/* renamed from: X.0EeU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373870EeU implements GeneratedSerializer<LiveTabComponentData> {
    public static final C373870EeU LIZ;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    static {
        C373870EeU c373870EeU = new C373870EeU();
        LIZ = c373870EeU;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.live.bean.live_tab.skylight.LiveTabComponentData", c373870EeU, 6);
        pluginGeneratedSerialDescriptor.addElement("often_watch_data", true);
        pluginGeneratedSerialDescriptor.addElement("paster_data", true);
        pluginGeneratedSerialDescriptor.addElement("operation_module_data", true);
        pluginGeneratedSerialDescriptor.addElement("tabs", true);
        pluginGeneratedSerialDescriptor.addElement("appointment_data", true);
        pluginGeneratedSerialDescriptor.addElement("history_data", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<Object>[] kSerializerArr = LiveTabComponentData.LJI;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(C372430EcA.LIZ), BuiltinSerializersKt.getNullable(kSerializerArr[1]), BuiltinSerializersKt.getNullable(kSerializerArr[2]), BuiltinSerializersKt.getNullable(kSerializerArr[3]), BuiltinSerializersKt.getNullable(C373880EeV.LIZ), BuiltinSerializersKt.getNullable(C371950EbO.LIZ)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        AppointmentData appointmentData;
        LiveTabTabData[] liveTabTabDataArr;
        List list;
        List list2;
        LiveTabFeedResponse liveTabFeedResponse;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = LiveTabComponentData.LJI;
        int i2 = 1;
        HistoryData historyData = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            liveTabFeedResponse = (LiveTabFeedResponse) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C372430EcA.LIZ, null);
            list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], null);
            list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], null);
            liveTabTabDataArr = (LiveTabTabData[]) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], null);
            appointmentData = (AppointmentData) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C373880EeV.LIZ, null);
            historyData = (HistoryData) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C371950EbO.LIZ, null);
            i = 63;
        } else {
            i = 0;
            appointmentData = null;
            liveTabTabDataArr = null;
            list = null;
            list2 = null;
            liveTabFeedResponse = null;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        liveTabFeedResponse = (LiveTabFeedResponse) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C372430EcA.LIZ, liveTabFeedResponse);
                        i |= 1;
                        i2 = 1;
                        if (1 == 0) {
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i2, kSerializerArr[i2], list2);
                        i |= 2;
                        break;
                    case 2:
                        list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], list);
                        i |= 4;
                        break;
                    case 3:
                        liveTabTabDataArr = (LiveTabTabData[]) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], liveTabTabDataArr);
                        i |= 8;
                        break;
                    case 4:
                        appointmentData = (AppointmentData) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C373880EeV.LIZ, appointmentData);
                        i |= 16;
                        break;
                    case 5:
                        historyData = (HistoryData) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C371950EbO.LIZ, historyData);
                        i |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new LiveTabComponentData(i, liveTabFeedResponse, list2, list, liveTabTabDataArr, appointmentData, historyData);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        LiveTabComponentData value = (LiveTabComponentData) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = LiveTabComponentData.LJI;
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C372430EcA.LIZ, value.LIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || value.LIZIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], value.LIZIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || value.LIZJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], value.LIZJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || value.LIZLLL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C373880EeV.LIZ, value.LJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJFF != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C371950EbO.LIZ, value.LJFF);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
