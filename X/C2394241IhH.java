package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.aweme.ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0;
import com.bytedance.kmp.aweme.AwemeStatusStructV2;
import com.bytedance.kmp.aweme.EditAwemeBarInfoV2;
import com.bytedance.kmp.aweme.ReviewResultStruct;
import com.bytedance.kmp.aweme.VideoMuteStruct;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.1IhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public /* synthetic */ class C2394241IhH implements GeneratedSerializer<AwemeStatusStructV2> {
    public static final C2394241IhH LIZ;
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
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(C958270aw2.LIZ), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(longSerializer), BuiltinSerializersKt.getNullable(longSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(longSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(C0EOI.LIZ), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(C0ELE.LIZ), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(intSerializer)};
    }

    static {
        C2394241IhH c2394241IhH = new C2394241IhH();
        LIZ = c2394241IhH;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.aweme.AwemeStatusStructV2", c2394241IhH, 37);
        pluginGeneratedSerialDescriptor.addElement("aweme_id", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1));
        pluginGeneratedSerialDescriptor.addElement("is_delete", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(2));
        pluginGeneratedSerialDescriptor.addElement("allow_share", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(3));
        pluginGeneratedSerialDescriptor.addElement("allow_comment", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(4));
        pluginGeneratedSerialDescriptor.addElement("is_private", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(5));
        pluginGeneratedSerialDescriptor.addElement("with_goods", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(6));
        pluginGeneratedSerialDescriptor.addElement("private_status", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(7));
        pluginGeneratedSerialDescriptor.addElement("with_fusion_goods", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(8));
        pluginGeneratedSerialDescriptor.addElement("in_reviewing", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(9));
        pluginGeneratedSerialDescriptor.addElement("reviewed", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(10));
        pluginGeneratedSerialDescriptor.addElement("self_see", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(11));
        pluginGeneratedSerialDescriptor.addElement("is_prohibited", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(12));
        pluginGeneratedSerialDescriptor.addElement("download_status", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(13));
        pluginGeneratedSerialDescriptor.addElement("dont_share_status", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(14));
        pluginGeneratedSerialDescriptor.addElement("video_hide_search", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(15));
        pluginGeneratedSerialDescriptor.addElement("aweme_edit_info", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(16));
        pluginGeneratedSerialDescriptor.addElement("reviewed_friend_see", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(17));
        pluginGeneratedSerialDescriptor.addElement("part_see", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(18));
        pluginGeneratedSerialDescriptor.addElement("item_version", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(19));
        pluginGeneratedSerialDescriptor.addElement("listen_video_status", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(20));
        pluginGeneratedSerialDescriptor.addElement("allow_friend_recommend", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(21));
        pluginGeneratedSerialDescriptor.addElement("allow_self_recommend_to_friend", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(22));
        pluginGeneratedSerialDescriptor.addElement("allow_friend_recommend_guide", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(23));
        pluginGeneratedSerialDescriptor.addElement("yumme_hit_n1", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(24));
        pluginGeneratedSerialDescriptor.addElement("user_status", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(25));
        pluginGeneratedSerialDescriptor.addElement("user_status_filtered", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(26));
        pluginGeneratedSerialDescriptor.addElement("privacy_panel_version", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(27));
        pluginGeneratedSerialDescriptor.addElement("downgrade_user_status", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(28));
        pluginGeneratedSerialDescriptor.addElement("delete_status", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(29));
        pluginGeneratedSerialDescriptor.addElement("soft_expire_time", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(31));
        pluginGeneratedSerialDescriptor.addElement("enable_soft_delete", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(32));
        pluginGeneratedSerialDescriptor.addElement("review_result", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1014));
        pluginGeneratedSerialDescriptor.addElement("music_edit_status", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1015));
        pluginGeneratedSerialDescriptor.addElement("video_mute", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1018));
        pluginGeneratedSerialDescriptor.addElement("not_allow_soft_del_reason", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1037));
        pluginGeneratedSerialDescriptor.addElement("not_allow_soft_recovery_reason", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1038));
        pluginGeneratedSerialDescriptor.addElement("disable_soft_recovery", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1039));
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        int i2;
        ReviewResultStruct reviewResultStruct;
        String str;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        String str2;
        Integer num8;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        String str3;
        Boolean bool5;
        Integer num9;
        Boolean bool6;
        Boolean bool7;
        Integer num10;
        Boolean bool8;
        Boolean bool9;
        Integer num11;
        Integer num12;
        Integer num13;
        EditAwemeBarInfoV2 editAwemeBarInfoV2;
        Boolean bool10;
        Integer num14;
        Long l;
        Long l2;
        Boolean bool11;
        Boolean bool12;
        Boolean bool13;
        Boolean bool14;
        Long l3;
        int i3;
        int i4;
        VideoMuteStruct videoMuteStruct;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        VideoMuteStruct videoMuteStruct2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            bool = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, booleanSerializer, null);
            bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, booleanSerializer, null);
            bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, booleanSerializer, null);
            bool4 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, booleanSerializer, null);
            bool5 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, booleanSerializer, null);
            IntSerializer intSerializer = IntSerializer.INSTANCE;
            num9 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, intSerializer, null);
            bool6 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, booleanSerializer, null);
            bool7 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, booleanSerializer, null);
            num10 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 9, intSerializer, null);
            bool8 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 10, booleanSerializer, null);
            bool9 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 11, booleanSerializer, null);
            num11 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 12, intSerializer, null);
            num12 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 13, intSerializer, null);
            num13 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 14, intSerializer, null);
            editAwemeBarInfoV2 = (EditAwemeBarInfoV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 15, C958270aw2.LIZ, null);
            bool10 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 16, booleanSerializer, null);
            num14 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 17, intSerializer, null);
            LongSerializer longSerializer = LongSerializer.INSTANCE;
            l = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 18, longSerializer, null);
            l2 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 19, longSerializer, null);
            bool11 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 20, booleanSerializer, null);
            bool13 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 21, booleanSerializer, null);
            bool14 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 22, booleanSerializer, null);
            bool12 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 23, booleanSerializer, null);
            num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 24, intSerializer, null);
            num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 25, intSerializer, null);
            num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 26, intSerializer, null);
            num8 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 27, intSerializer, null);
            num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 28, intSerializer, null);
            l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 29, longSerializer, null);
            num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 30, intSerializer, null);
            reviewResultStruct = (ReviewResultStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 31, C0EOI.LIZ, null);
            num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 32, intSerializer, null);
            videoMuteStruct = (VideoMuteStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 33, C0ELE.LIZ, null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 34, stringSerializer, null);
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 35, stringSerializer, null);
            num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 36, intSerializer, null);
            i = -1;
            i2 = 31;
        } else {
            i = 0;
            i2 = 0;
            reviewResultStruct = null;
            str = null;
            num = null;
            num2 = null;
            num3 = null;
            num4 = null;
            num5 = null;
            num6 = null;
            num7 = null;
            str2 = null;
            num8 = null;
            bool = null;
            bool2 = null;
            bool3 = null;
            bool4 = null;
            str3 = null;
            bool5 = null;
            num9 = null;
            bool6 = null;
            bool7 = null;
            num10 = null;
            bool8 = null;
            bool9 = null;
            num11 = null;
            num12 = null;
            num13 = null;
            editAwemeBarInfoV2 = null;
            bool10 = null;
            num14 = null;
            l = null;
            l2 = null;
            bool11 = null;
            bool12 = null;
            bool13 = null;
            bool14 = null;
            boolean z = true;
            l3 = null;
            do {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, str3);
                        i |= 1;
                        break;
                    case 1:
                        bool = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, BooleanSerializer.INSTANCE, bool);
                        i |= 2;
                        break;
                    case 2:
                        bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, BooleanSerializer.INSTANCE, bool2);
                        i |= 4;
                        break;
                    case 3:
                        bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, BooleanSerializer.INSTANCE, bool3);
                        i |= 8;
                        break;
                    case 4:
                        bool4 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, BooleanSerializer.INSTANCE, bool4);
                        i |= 16;
                        break;
                    case 5:
                        bool5 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, BooleanSerializer.INSTANCE, bool5);
                        i |= 32;
                        break;
                    case 6:
                        num9 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, IntSerializer.INSTANCE, num9);
                        i |= 64;
                        break;
                    case 7:
                        bool6 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, BooleanSerializer.INSTANCE, bool6);
                        i |= 128;
                        break;
                    case 8:
                        bool7 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, BooleanSerializer.INSTANCE, bool7);
                        i |= 256;
                        break;
                    case 9:
                        num10 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 9, IntSerializer.INSTANCE, num10);
                        i |= 512;
                        break;
                    case 10:
                        bool8 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 10, BooleanSerializer.INSTANCE, bool8);
                        i |= 1024;
                        break;
                    case 11:
                        bool9 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 11, BooleanSerializer.INSTANCE, bool9);
                        i |= 2048;
                        break;
                    case 12:
                        num11 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 12, IntSerializer.INSTANCE, num11);
                        i |= 4096;
                        break;
                    case 13:
                        num12 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 13, IntSerializer.INSTANCE, num12);
                        i |= 8192;
                        break;
                    case 14:
                        num13 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 14, IntSerializer.INSTANCE, num13);
                        i |= 16384;
                        break;
                    case 15:
                        editAwemeBarInfoV2 = (EditAwemeBarInfoV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 15, C958270aw2.LIZ, editAwemeBarInfoV2);
                        i |= 32768;
                        break;
                    case 16:
                        bool10 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 16, BooleanSerializer.INSTANCE, bool10);
                        i |= LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        num14 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 17, IntSerializer.INSTANCE, num14);
                        i |= 131072;
                        break;
                    case 18:
                        l = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 18, LongSerializer.INSTANCE, l);
                        i |= 262144;
                        break;
                    case 19:
                        l2 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 19, LongSerializer.INSTANCE, l2);
                        i |= 524288;
                        break;
                    case 20:
                        bool11 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 20, BooleanSerializer.INSTANCE, bool11);
                        i |= 1048576;
                        break;
                    case 21:
                        bool13 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 21, BooleanSerializer.INSTANCE, bool13);
                        i3 = 2097152;
                        i |= i3;
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        bool14 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 22, BooleanSerializer.INSTANCE, bool14);
                        i3 = 4194304;
                        i |= i3;
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        bool12 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 23, BooleanSerializer.INSTANCE, bool12);
                        i |= 8388608;
                        break;
                    case 24:
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 24, IntSerializer.INSTANCE, num5);
                        i = 16777216 | i;
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 25, IntSerializer.INSTANCE, num6);
                        i = 33554432 | i;
                        break;
                    case 26:
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 26, IntSerializer.INSTANCE, num3);
                        i4 = 67108864;
                        i |= i4;
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        num8 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 27, IntSerializer.INSTANCE, num8);
                        i4 = 134217728;
                        i |= i4;
                        break;
                    case 28:
                        num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 28, IntSerializer.INSTANCE, num7);
                        i4 = 268435456;
                        i |= i4;
                        break;
                    case 29:
                        l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 29, LongSerializer.INSTANCE, l3);
                        i4 = 536870912;
                        i |= i4;
                        break;
                    case 30:
                        num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 30, IntSerializer.INSTANCE, num);
                        i4 = 1073741824;
                        i |= i4;
                        break;
                    case 31:
                        reviewResultStruct = (ReviewResultStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 31, C0EOI.LIZ, reviewResultStruct);
                        i4 = Integer.MIN_VALUE;
                        i |= i4;
                        break;
                    case 32:
                        num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 32, IntSerializer.INSTANCE, num4);
                        i2 |= 1;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        videoMuteStruct2 = (VideoMuteStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 33, C0ELE.LIZ, videoMuteStruct2);
                        i2 |= 2;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 34, StringSerializer.INSTANCE, str);
                        i2 |= 4;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 35, StringSerializer.INSTANCE, str2);
                        i2 |= 8;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 36, IntSerializer.INSTANCE, num2);
                        i2 |= 16;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            } while (z);
            videoMuteStruct = videoMuteStruct2;
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new AwemeStatusStructV2(i, i2, str3, bool, bool2, bool3, bool4, bool5, num9, bool6, bool7, num10, bool8, bool9, num11, num12, num13, editAwemeBarInfoV2, bool10, num14, l, l2, bool11, bool13, bool14, bool12, num5, num6, num3, num8, num7, l3, num, reviewResultStruct, num4, videoMuteStruct, str, str2, num2);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        AwemeStatusStructV2 value = (AwemeStatusStructV2) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 0) || value.LIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, value.LIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 1) || value.LIZIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, BooleanSerializer.INSTANCE, value.LIZIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 2) || value.LIZJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, BooleanSerializer.INSTANCE, value.LIZJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 3) || value.LIZLLL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, BooleanSerializer.INSTANCE, value.LIZLLL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 4) || value.LJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, BooleanSerializer.INSTANCE, value.LJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 5) || value.LJFF != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, BooleanSerializer.INSTANCE, value.LJFF);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 6) || value.LJI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, IntSerializer.INSTANCE, value.LJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 7) || value.LJII != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, BooleanSerializer.INSTANCE, value.LJII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 8) || value.LJIIIIZZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, BooleanSerializer.INSTANCE, value.LJIIIIZZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 9) || value.LJIIIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 9, IntSerializer.INSTANCE, value.LJIIIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 10) || value.LJIIJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 10, BooleanSerializer.INSTANCE, value.LJIIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 11) || value.LJIIJJI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 11, BooleanSerializer.INSTANCE, value.LJIIJJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 12) || value.LJIIL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 12, IntSerializer.INSTANCE, value.LJIIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 13) || value.LJIILIIL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 13, IntSerializer.INSTANCE, value.LJIILIIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 14) || value.LJIILJJIL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 14, IntSerializer.INSTANCE, value.LJIILJJIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 15) || value.LJIILL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 15, C958270aw2.LIZ, value.LJIILL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 16) || value.LJIILLIIL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 16, BooleanSerializer.INSTANCE, value.LJIILLIIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 17) || value.LJIIZILJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 17, IntSerializer.INSTANCE, value.LJIIZILJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 18) || value.LJIJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 18, LongSerializer.INSTANCE, value.LJIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 19) || value.LJIJI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 19, LongSerializer.INSTANCE, value.LJIJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 20) || value.LJIJJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 20, BooleanSerializer.INSTANCE, value.LJIJJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 21) || value.LJIJJLI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 21, BooleanSerializer.INSTANCE, value.LJIJJLI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 22) || value.LJIL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 22, BooleanSerializer.INSTANCE, value.LJIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 23) || value.LJJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 23, BooleanSerializer.INSTANCE, value.LJJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 24) || value.LJJI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 24, IntSerializer.INSTANCE, value.LJJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 25) || value.LJJIFFI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 25, IntSerializer.INSTANCE, value.LJJIFFI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 26) || value.LJJII != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 26, IntSerializer.INSTANCE, value.LJJII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 27) || value.LJJIII != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 27, IntSerializer.INSTANCE, value.LJJIII);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 28) || value.LJJIIJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 28, IntSerializer.INSTANCE, value.LJJIIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 29) || value.LJJIIJZLJL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 29, LongSerializer.INSTANCE, value.LJJIIJZLJL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 30) || value.LJJIIZ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 30, IntSerializer.INSTANCE, value.LJJIIZ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 31) || value.LJJIIZI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 31, C0EOI.LIZ, value.LJJIIZI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 32) || value.LJJIJ != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 32, IntSerializer.INSTANCE, value.LJJIJ);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 33) || value.LJJIJIIJI != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 33, C0ELE.LIZ, value.LJJIJIIJI);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 34) || value.LJJIJIIJIL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 34, StringSerializer.INSTANCE, value.LJJIJIIJIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 35) || value.LJJIJIL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 35, StringSerializer.INSTANCE, value.LJJIJIL);
        }
        if (compositeEncoderBeginStructure.shouldEncodeElementDefault(pluginGeneratedSerialDescriptor, 36) || value.LJJIJL != null) {
            compositeEncoderBeginStructure.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 36, IntSerializer.INSTANCE, value.LJJIJL);
        }
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
