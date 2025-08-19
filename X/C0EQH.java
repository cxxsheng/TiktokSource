package X;

import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.BaseResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServerTimeExtra;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePop;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePopResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0EQH, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0EQH implements GeneratedSerializer<SubscribePopResponse> {
    public static final C0EQH LIZ;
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
        C0EQH c0eqh = new C0EQH();
        LIZ = c0eqh;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePopResponse", c0eqh, 4);
        pluginGeneratedSerialDescriptor.addElement("status_code", true);
        pluginGeneratedSerialDescriptor.addElement("status_msg", true);
        pluginGeneratedSerialDescriptor.addElement(MiPushMessage.KEY_EXTRA, true);
        pluginGeneratedSerialDescriptor.addElement("common_subscribe_pops", true);
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(C0EQC.LIZ), BuiltinSerializersKt.getNullable(C0EQI.LIZ)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int iDecodeIntElement;
        ServerTimeExtra serverTimeExtra;
        SubscribePop subscribePop;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        String str2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 0);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, null);
            serverTimeExtra = (ServerTimeExtra) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C0EQC.LIZ, null);
            subscribePop = (SubscribePop) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C0EQI.LIZ, null);
            i = 15;
        } else {
            iDecodeIntElement = 0;
            serverTimeExtra = null;
            subscribePop = null;
            i = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                if (iDecodeElementIndex != -1) {
                    if (iDecodeElementIndex != 0) {
                        if (iDecodeElementIndex != 1) {
                            if (iDecodeElementIndex != 2) {
                                if (iDecodeElementIndex == 3) {
                                    subscribePop = (SubscribePop) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C0EQI.LIZ, subscribePop);
                                    i |= 8;
                                } else {
                                    throw new UnknownFieldException(iDecodeElementIndex);
                                }
                            } else {
                                serverTimeExtra = (ServerTimeExtra) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C0EQC.LIZ, serverTimeExtra);
                                i |= 4;
                            }
                        } else {
                            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, str2);
                            i |= 2;
                        }
                    } else {
                        iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 0);
                        i |= 1;
                    }
                } else {
                    str = str2;
                    break;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new SubscribePopResponse(i, iDecodeIntElement, str, serverTimeExtra, subscribePop);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        SubscribePopResponse value = (SubscribePopResponse) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        BaseResponse.LIZ(value, compositeEncoderBeginStructure, pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || value.LIZLLL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C0EQI.LIZ, value.LIZLLL);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
