package X;

import com.bytedance.kmp.aweme.AwemeV1FlashmobCollectAllRequest$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0;
import com.bytedance.kmp.aweme.BackReturn;
import com.bytedance.kmp.aweme.ColData;
import com.bytedance.kmp.aweme.EffectReturn;
import com.bytedance.kmp.aweme.MusicReturn;
import com.bytedance.kmp.aweme.TempleteReturn;
import com.bytedance.kmp.aweme.TrendsReturn;
import com.bytedance.kmp.aweme.UlikeTempleteReturn;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0ENi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C367790ENi implements GeneratedSerializer<ColData> {
    public static final C367790ENi LIZ;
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
        return new KSerializer[]{BuiltinSerializersKt.getNullable(C367760ENf.LIZ), BuiltinSerializersKt.getNullable(C367770ENg.LIZ), BuiltinSerializersKt.getNullable(C367800ENj.LIZ), BuiltinSerializersKt.getNullable(C367780ENh.LIZ), BuiltinSerializersKt.getNullable(C367810ENk.LIZ), BuiltinSerializersKt.getNullable(C367750ENe.LIZ)};
    }

    static {
        C367790ENi c367790ENi = new C367790ENi();
        LIZ = c367790ENi;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.aweme.ColData", c367790ENi, 6);
        pluginGeneratedSerialDescriptor.addElement("effect", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new AwemeV1FlashmobCollectAllRequest$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1));
        pluginGeneratedSerialDescriptor.addElement("music", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new AwemeV1FlashmobCollectAllRequest$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(2));
        pluginGeneratedSerialDescriptor.addElement("trends", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new AwemeV1FlashmobCollectAllRequest$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(3));
        pluginGeneratedSerialDescriptor.addElement("templete", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new AwemeV1FlashmobCollectAllRequest$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(4));
        pluginGeneratedSerialDescriptor.addElement("uliketemplete", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new AwemeV1FlashmobCollectAllRequest$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(5));
        pluginGeneratedSerialDescriptor.addElement("back", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new AwemeV1FlashmobCollectAllRequest$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(6));
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        EffectReturn effectReturn;
        TempleteReturn templeteReturn;
        TrendsReturn trendsReturn;
        MusicReturn musicReturn;
        UlikeTempleteReturn ulikeTempleteReturn;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i2 = 1;
        BackReturn backReturn = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            effectReturn = (EffectReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C367760ENf.LIZ, null);
            musicReturn = (MusicReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C367770ENg.LIZ, null);
            trendsReturn = (TrendsReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C367800ENj.LIZ, null);
            templeteReturn = (TempleteReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C367780ENh.LIZ, null);
            ulikeTempleteReturn = (UlikeTempleteReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C367810ENk.LIZ, null);
            backReturn = (BackReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C367750ENe.LIZ, null);
            i = 63;
        } else {
            i = 0;
            effectReturn = null;
            templeteReturn = null;
            trendsReturn = null;
            musicReturn = null;
            ulikeTempleteReturn = null;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        effectReturn = (EffectReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C367760ENf.LIZ, effectReturn);
                        i |= 1;
                        i2 = 1;
                        if (1 == 0) {
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        musicReturn = (MusicReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i2, C367770ENg.LIZ, musicReturn);
                        i |= 2;
                        break;
                    case 2:
                        trendsReturn = (TrendsReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C367800ENj.LIZ, trendsReturn);
                        i |= 4;
                        break;
                    case 3:
                        templeteReturn = (TempleteReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C367780ENh.LIZ, templeteReturn);
                        i |= 8;
                        break;
                    case 4:
                        ulikeTempleteReturn = (UlikeTempleteReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C367810ENk.LIZ, ulikeTempleteReturn);
                        i |= 16;
                        break;
                    case 5:
                        backReturn = (BackReturn) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C367750ENe.LIZ, backReturn);
                        i |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new ColData(i, effectReturn, musicReturn, trendsReturn, templeteReturn, ulikeTempleteReturn, backReturn);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        ColData value = (ColData) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, C367760ENf.LIZ, value.LIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || value.LIZIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, C367770ENg.LIZ, value.LIZIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || value.LIZJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, C367800ENj.LIZ, value.LIZJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || value.LIZLLL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, C367780ENh.LIZ, value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, C367810ENk.LIZ, value.LJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJFF != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C367750ENe.LIZ, value.LJFF);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
