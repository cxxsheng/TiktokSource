package X;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.kmp.aweme.ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0;
import com.bytedance.kmp.aweme.AddressStructV2;
import com.bytedance.kmp.aweme.AnchorPostExtStruct;
import com.bytedance.kmp.aweme.LifeVideoRestrictStruct;
import com.bytedance.kmp.aweme.NearbyTradingDecisionInfo;
import com.bytedance.kmp.aweme.PoiBackendTypeStructV2;
import com.bytedance.kmp.aweme.PoiCardStructV2;
import com.bytedance.kmp.aweme.PoiDouLandlordInfoStruct;
import com.bytedance.kmp.aweme.PoiFavRstInfoStruct;
import com.bytedance.kmp.aweme.PoiLifeCommerceInfo;
import com.bytedance.kmp.aweme.PoiLynxStruct;
import com.bytedance.kmp.aweme.PoiPopupWindow;
import com.bytedance.kmp.aweme.PoiProductSimpleStruct;
import com.bytedance.kmp.aweme.PoiScoreInfo;
import com.bytedance.kmp.aweme.PoiSearhCommissionInfoTagStruct;
import com.bytedance.kmp.aweme.PoiStructV2;
import com.bytedance.kmp.aweme.PoiTrackParams;
import com.bytedance.kmp.aweme.ShareStructV2;
import com.bytedance.kmp.aweme.VirtualPoiTypeStruct;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongArraySerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* renamed from: X.0EI4, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0EI4 implements GeneratedSerializer<PoiStructV2> {
    public static final C0EI4 LIZ;
    public static final PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        int i2;
        int i3;
        int i4;
        Boolean bool;
        Boolean bool2;
        List list;
        Boolean bool3;
        LifeVideoRestrictStruct lifeVideoRestrictStruct;
        PoiTrackParams poiTrackParams;
        PoiSearhCommissionInfoTagStruct poiSearhCommissionInfoTagStruct;
        PoiLifeCommerceInfo poiLifeCommerceInfo;
        String str;
        String str2;
        VirtualPoiTypeStruct virtualPoiTypeStruct;
        String str3;
        String str4;
        Integer num;
        ShareStructV2 shareStructV2;
        UrlModel urlModel;
        String str5;
        String str6;
        Integer num2;
        Boolean bool4;
        PoiCardStructV2 poiCardStructV2;
        Integer num3;
        String str7;
        PoiDouLandlordInfoStruct poiDouLandlordInfoStruct;
        String str8;
        List list2;
        String str9;
        String str10;
        Integer num4;
        String str11;
        Boolean bool5;
        String str12;
        String str13;
        List list3;
        Boolean bool6;
        List list4;
        List list5;
        long[] jArr;
        long[] jArr2;
        PoiPopupWindow poiPopupWindow;
        Boolean bool7;
        PoiScoreInfo poiScoreInfo;
        Double d;
        Double d2;
        Double d3;
        String str14;
        String str15;
        AddressStructV2 addressStructV2;
        List list6;
        UrlModel urlModel2;
        Integer num5;
        String str16;
        Integer num6;
        UrlModel urlModel3;
        String str17;
        Boolean bool8;
        Boolean bool9;
        NearbyTradingDecisionInfo nearbyTradingDecisionInfo;
        Integer num7;
        UrlModel urlModel4;
        UrlModel urlModel5;
        String str18;
        Boolean bool10;
        String str19;
        Boolean bool11;
        Double d4;
        Double d5;
        Boolean bool12;
        UrlModel urlModel6;
        String str20;
        List list7;
        PoiFavRstInfoStruct poiFavRstInfoStruct;
        List list8;
        String str21;
        AnchorPostExtStruct anchorPostExtStruct;
        Integer num8;
        List list9;
        PoiBackendTypeStructV2 poiBackendTypeStructV2;
        PoiProductSimpleStruct poiProductSimpleStruct;
        Boolean bool13;
        List list10;
        Double d6;
        List list11;
        PoiLynxStruct poiLynxStruct;
        Boolean bool14;
        Integer num9;
        Integer num10;
        Boolean bool15;
        Integer num11;
        List list12;
        String str22;
        Integer num12;
        UrlModel urlModel7;
        String str23;
        Boolean bool16;
        Integer num13;
        Integer num14;
        Integer num15;
        UrlModel urlModel8;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = PoiStructV2.LLD;
        String str24 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
            str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
            str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, stringSerializer, null);
            IntSerializer intSerializer = IntSerializer.INSTANCE;
            num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, intSerializer, null);
            num8 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, intSerializer, null);
            shareStructV2 = (ShareStructV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C2394211IhE.LIZ, null);
            urlModel8 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], null);
            urlModel6 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], null);
            urlModel3 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, kSerializerArr[8], null);
            urlModel2 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 9, kSerializerArr[9], null);
            str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 10, stringSerializer, null);
            addressStructV2 = (AddressStructV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 11, C958360awB.LIZ, null);
            num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 12, intSerializer, null);
            num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 13, intSerializer, null);
            DoubleSerializer doubleSerializer = DoubleSerializer.INSTANCE;
            d = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 14, doubleSerializer, null);
            d3 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 15, doubleSerializer, null);
            num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 16, intSerializer, null);
            urlModel = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 17, kSerializerArr[17], null);
            urlModel4 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 18, kSerializerArr[18], null);
            urlModel5 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 19, kSerializerArr[19], null);
            num10 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 20, intSerializer, null);
            str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 21, stringSerializer, null);
            d6 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 22, doubleSerializer, null);
            d2 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 23, doubleSerializer, null);
            str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 24, stringSerializer, null);
            str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 25, stringSerializer, null);
            BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
            bool12 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 26, booleanSerializer, null);
            str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 27, stringSerializer, null);
            str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 28, stringSerializer, null);
            str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 29, stringSerializer, null);
            num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 30, intSerializer, null);
            bool4 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 31, booleanSerializer, null);
            poiCardStructV2 = (PoiCardStructV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 32, C0EGF.LIZ, null);
            num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 33, intSerializer, null);
            list11 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 34, kSerializerArr[34], null);
            num12 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 35, intSerializer, null);
            list9 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 36, kSerializerArr[36], null);
            poiBackendTypeStructV2 = (PoiBackendTypeStructV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 37, C365720EFj.LIZ, null);
            urlModel7 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 38, kSerializerArr[38], null);
            bool15 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 39, booleanSerializer, null);
            bool10 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 40, booleanSerializer, null);
            str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 41, stringSerializer, null);
            str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 42, stringSerializer, null);
            bool8 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 43, booleanSerializer, null);
            str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 44, stringSerializer, null);
            bool9 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 45, booleanSerializer, null);
            bool16 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 46, booleanSerializer, null);
            list7 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 47, kSerializerArr[47], null);
            str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 48, stringSerializer, null);
            num15 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 49, intSerializer, null);
            poiDouLandlordInfoStruct = (PoiDouLandlordInfoStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 50, C0E94.LIZ, null);
            poiProductSimpleStruct = (PoiProductSimpleStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 51, C0EHI.LIZ, null);
            num11 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 52, intSerializer, null);
            poiFavRstInfoStruct = (PoiFavRstInfoStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 53, C0EJS.LIZ, null);
            list8 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 54, kSerializerArr[54], null);
            list12 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 55, kSerializerArr[55], null);
            poiLynxStruct = (PoiLynxStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 56, C0EI2.LIZ, null);
            nearbyTradingDecisionInfo = (NearbyTradingDecisionInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 57, C0EL5.LIZ, null);
            str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 58, stringSerializer, null);
            str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 59, stringSerializer, null);
            num13 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 60, intSerializer, null);
            list6 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 61, kSerializerArr[61], null);
            list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 62, kSerializerArr[62], null);
            str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 63, stringSerializer, null);
            str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 64, stringSerializer, null);
            num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 65, intSerializer, null);
            bool11 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 66, booleanSerializer, null);
            str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 67, stringSerializer, null);
            bool5 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 68, booleanSerializer, null);
            str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 69, stringSerializer, null);
            str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 70, stringSerializer, null);
            num14 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 71, intSerializer, null);
            bool13 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 72, booleanSerializer, null);
            anchorPostExtStruct = (AnchorPostExtStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 73, C0EI7.LIZ, null);
            bool14 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 74, booleanSerializer, null);
            d4 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 75, doubleSerializer, null);
            d5 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 76, doubleSerializer, null);
            num9 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 77, intSerializer, null);
            list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 78, kSerializerArr[78], null);
            list10 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 79, kSerializerArr[79], null);
            bool6 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 80, booleanSerializer, null);
            list4 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 81, kSerializerArr[81], null);
            list5 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 82, kSerializerArr[82], null);
            LongArraySerializer longArraySerializer = LongArraySerializer.INSTANCE;
            jArr = (long[]) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 83, longArraySerializer, null);
            jArr2 = (long[]) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 84, longArraySerializer, null);
            poiPopupWindow = (PoiPopupWindow) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 85, C0EI5.LIZ, null);
            bool7 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 86, booleanSerializer, null);
            poiScoreInfo = (PoiScoreInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 87, C0EIE.LIZ, null);
            list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 88, kSerializerArr[88], null);
            poiTrackParams = (PoiTrackParams) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 89, C0EI6.LIZ, null);
            lifeVideoRestrictStruct = (LifeVideoRestrictStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 90, C366400EHz.LIZ, null);
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 91, stringSerializer, null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 92, stringSerializer, null);
            bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 93, booleanSerializer, null);
            poiLifeCommerceInfo = (PoiLifeCommerceInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 94, C366250EHk.LIZ, null);
            poiSearhCommissionInfoTagStruct = (PoiSearhCommissionInfoTagStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 95, C0EH1.LIZ, null);
            virtualPoiTypeStruct = (VirtualPoiTypeStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 96, C0EI3.LIZ, null);
            bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 97, booleanSerializer, null);
            bool = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 98, booleanSerializer, null);
            str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 99, stringSerializer, null);
            i3 = -1;
            i4 = 15;
            i = -1;
            i2 = -1;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            boolean z = true;
            bool = null;
            bool2 = null;
            list = null;
            bool3 = null;
            lifeVideoRestrictStruct = null;
            poiTrackParams = null;
            poiSearhCommissionInfoTagStruct = null;
            poiLifeCommerceInfo = null;
            str = null;
            str2 = null;
            virtualPoiTypeStruct = null;
            str3 = null;
            str4 = null;
            num = null;
            shareStructV2 = null;
            urlModel = null;
            str5 = null;
            str6 = null;
            num2 = null;
            bool4 = null;
            poiCardStructV2 = null;
            num3 = null;
            str7 = null;
            poiDouLandlordInfoStruct = null;
            str8 = null;
            list2 = null;
            str9 = null;
            str10 = null;
            num4 = null;
            str11 = null;
            bool5 = null;
            str12 = null;
            str13 = null;
            list3 = null;
            bool6 = null;
            list4 = null;
            list5 = null;
            jArr = null;
            jArr2 = null;
            poiPopupWindow = null;
            bool7 = null;
            poiScoreInfo = null;
            d = null;
            d2 = null;
            d3 = null;
            str14 = null;
            str15 = null;
            addressStructV2 = null;
            list6 = null;
            urlModel2 = null;
            num5 = null;
            str16 = null;
            num6 = null;
            urlModel3 = null;
            str17 = null;
            bool8 = null;
            bool9 = null;
            nearbyTradingDecisionInfo = null;
            num7 = null;
            urlModel4 = null;
            urlModel5 = null;
            str18 = null;
            bool10 = null;
            str19 = null;
            bool11 = null;
            d4 = null;
            d5 = null;
            bool12 = null;
            urlModel6 = null;
            str20 = null;
            list7 = null;
            poiFavRstInfoStruct = null;
            list8 = null;
            str21 = null;
            anchorPostExtStruct = null;
            num8 = null;
            list9 = null;
            poiBackendTypeStructV2 = null;
            poiProductSimpleStruct = null;
            bool13 = null;
            list10 = null;
            d6 = null;
            list11 = null;
            poiLynxStruct = null;
            bool14 = null;
            num9 = null;
            num10 = null;
            bool15 = null;
            num11 = null;
            list12 = null;
            str22 = null;
            num12 = null;
            urlModel7 = null;
            str23 = null;
            bool16 = null;
            num13 = null;
            num14 = null;
            num15 = null;
            urlModel8 = null;
            do {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                int i13 = 524288;
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, str16);
                        i2 |= 1;
                        break;
                    case 1:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, str3);
                        i2 |= 2;
                        break;
                    case 2:
                        str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, str4);
                        i2 |= 4;
                        break;
                    case 3:
                        num = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, IntSerializer.INSTANCE, num);
                        i2 |= 8;
                        break;
                    case 4:
                        num8 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, IntSerializer.INSTANCE, num8);
                        i2 |= 16;
                        break;
                    case 5:
                        shareStructV2 = (ShareStructV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, C2394211IhE.LIZ, shareStructV2);
                        i2 |= 32;
                        break;
                    case 6:
                        urlModel8 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, kSerializerArr[6], urlModel8);
                        i2 |= 64;
                        break;
                    case 7:
                        urlModel6 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], urlModel6);
                        i2 |= 128;
                        break;
                    case 8:
                        urlModel3 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, kSerializerArr[8], urlModel3);
                        i2 |= 256;
                        break;
                    case 9:
                        urlModel2 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 9, kSerializerArr[9], urlModel2);
                        i2 |= 512;
                        break;
                    case 10:
                        str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 10, StringSerializer.INSTANCE, str17);
                        i2 |= 1024;
                        break;
                    case 11:
                        addressStructV2 = (AddressStructV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 11, C958360awB.LIZ, addressStructV2);
                        i2 |= 2048;
                        break;
                    case 12:
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 12, IntSerializer.INSTANCE, num5);
                        i2 |= 4096;
                        break;
                    case 13:
                        num7 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 13, IntSerializer.INSTANCE, num7);
                        i2 |= 8192;
                        break;
                    case 14:
                        d = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 14, DoubleSerializer.INSTANCE, d);
                        i2 |= 16384;
                        break;
                    case 15:
                        d3 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 15, DoubleSerializer.INSTANCE, d3);
                        i2 |= 32768;
                        break;
                    case 16:
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 16, IntSerializer.INSTANCE, num6);
                        i2 |= LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        urlModel = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 17, kSerializerArr[17], urlModel);
                        i2 |= 131072;
                        break;
                    case 18:
                        urlModel4 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 18, kSerializerArr[18], urlModel4);
                        i13 = 262144;
                        i2 |= i13;
                        break;
                    case 19:
                        urlModel5 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 19, kSerializerArr[19], urlModel5);
                        i2 |= i13;
                        break;
                    case 20:
                        num10 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 20, IntSerializer.INSTANCE, num10);
                        i5 = 1048576;
                        i2 |= i5;
                        break;
                    case 21:
                        str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 21, StringSerializer.INSTANCE, str14);
                        i6 = 2097152;
                        i2 |= i6;
                        break;
                    case MotionEventCompat.AXIS_GAS /* 22 */:
                        d6 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 22, DoubleSerializer.INSTANCE, d6);
                        i5 = 4194304;
                        i2 |= i5;
                        break;
                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                        d2 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 23, DoubleSerializer.INSTANCE, d2);
                        i7 = 8388608;
                        i2 |= i7;
                        break;
                    case 24:
                        str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 24, StringSerializer.INSTANCE, str23);
                        i7 = ViewCompat.MEASURED_STATE_TOO_SMALL;
                        i2 |= i7;
                        break;
                    case MotionEventCompat.AXIS_TILT /* 25 */:
                        str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 25, StringSerializer.INSTANCE, str22);
                        i7 = a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
                        i2 |= i7;
                        break;
                    case 26:
                        bool12 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 26, BooleanSerializer.INSTANCE, bool12);
                        i7 = 67108864;
                        i2 |= i7;
                        break;
                    case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                        str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 27, StringSerializer.INSTANCE, str18);
                        i6 = 134217728;
                        i2 |= i6;
                        break;
                    case 28:
                        str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 28, StringSerializer.INSTANCE, str5);
                        i2 |= 268435456;
                        break;
                    case 29:
                        str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 29, StringSerializer.INSTANCE, str6);
                        i2 |= 536870912;
                        break;
                    case 30:
                        num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 30, IntSerializer.INSTANCE, num2);
                        i2 |= 1073741824;
                        break;
                    case 31:
                        bool4 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 31, BooleanSerializer.INSTANCE, bool4);
                        i7 = Integer.MIN_VALUE;
                        i2 |= i7;
                        break;
                    case 32:
                        poiCardStructV2 = (PoiCardStructV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 32, C0EGF.LIZ, poiCardStructV2);
                        i3 |= 1;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 33, IntSerializer.INSTANCE, num3);
                        i3 |= 2;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                        list11 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 34, kSerializerArr[34], list11);
                        i3 |= 4;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                        num12 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 35, IntSerializer.INSTANCE, num12);
                        i3 |= 8;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        list9 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 36, kSerializerArr[36], list9);
                        i3 |= 16;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        poiBackendTypeStructV2 = (PoiBackendTypeStructV2) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 37, C365720EFj.LIZ, poiBackendTypeStructV2);
                        i3 |= 32;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        urlModel7 = (UrlModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 38, kSerializerArr[38], urlModel7);
                        i3 |= 64;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                        bool15 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 39, BooleanSerializer.INSTANCE, bool15);
                        i3 |= 128;
                        break;
                    case 40:
                        bool10 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 40, BooleanSerializer.INSTANCE, bool10);
                        i3 |= 256;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                        str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 41, StringSerializer.INSTANCE, str7);
                        i3 |= 512;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 42, StringSerializer.INSTANCE, str15);
                        i3 |= 1024;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                        bool8 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 43, BooleanSerializer.INSTANCE, bool8);
                        i3 |= 2048;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                        str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 44, StringSerializer.INSTANCE, str20);
                        i3 |= 4096;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                        bool9 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 45, BooleanSerializer.INSTANCE, bool9);
                        i3 |= 8192;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                        bool16 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 46, BooleanSerializer.INSTANCE, bool16);
                        i3 |= 16384;
                        break;
                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                        list7 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 47, kSerializerArr[47], list7);
                        i3 |= 32768;
                        break;
                    case 48:
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 48, StringSerializer.INSTANCE, str19);
                        i3 |= LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                        break;
                    case 49:
                        num15 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 49, IntSerializer.INSTANCE, num15);
                        i3 |= 131072;
                        break;
                    case 50:
                        poiDouLandlordInfoStruct = (PoiDouLandlordInfoStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 50, C0E94.LIZ, poiDouLandlordInfoStruct);
                        i3 |= 262144;
                        break;
                    case 51:
                        poiProductSimpleStruct = (PoiProductSimpleStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 51, C0EHI.LIZ, poiProductSimpleStruct);
                        i3 |= 524288;
                        break;
                    case 52:
                        num11 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 52, IntSerializer.INSTANCE, num11);
                        i3 |= 1048576;
                        break;
                    case 53:
                        poiFavRstInfoStruct = (PoiFavRstInfoStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 53, C0EJS.LIZ, poiFavRstInfoStruct);
                        i3 |= 2097152;
                        break;
                    case 54:
                        list8 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 54, kSerializerArr[54], list8);
                        i3 |= 4194304;
                        break;
                    case 55:
                        list12 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 55, kSerializerArr[55], list12);
                        i3 |= 8388608;
                        break;
                    case 56:
                        poiLynxStruct = (PoiLynxStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 56, C0EI2.LIZ, poiLynxStruct);
                        i3 |= ViewCompat.MEASURED_STATE_TOO_SMALL;
                        break;
                    case 57:
                        nearbyTradingDecisionInfo = (NearbyTradingDecisionInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 57, C0EL5.LIZ, nearbyTradingDecisionInfo);
                        i3 |= a.PARSE_IS_REMOVABLE_PREINSTALLED_APK;
                        break;
                    case 58:
                        str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 58, StringSerializer.INSTANCE, str8);
                        i3 |= 67108864;
                        break;
                    case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                        str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 59, StringSerializer.INSTANCE, str21);
                        i3 |= 134217728;
                        break;
                    case 60:
                        num13 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 60, IntSerializer.INSTANCE, num13);
                        i3 |= 268435456;
                        break;
                    case 61:
                        list6 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 61, kSerializerArr[61], list6);
                        i3 |= 536870912;
                        break;
                    case BaseNotice.CREATOR /* 62 */:
                        list2 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 62, kSerializerArr[62], list2);
                        i3 |= 1073741824;
                        break;
                    case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                        str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 63, StringSerializer.INSTANCE, str9);
                        i3 |= Integer.MIN_VALUE;
                        break;
                    case 64:
                        str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 64, StringSerializer.INSTANCE, str10);
                        i |= 1;
                        break;
                    case 65:
                        num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 65, IntSerializer.INSTANCE, num4);
                        i |= 2;
                        break;
                    case 66:
                        bool11 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 66, BooleanSerializer.INSTANCE, bool11);
                        i8 = i | 4;
                        i = i8;
                        break;
                    case 67:
                        str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 67, StringSerializer.INSTANCE, str11);
                        i9 = i | 8;
                        i8 = i9;
                        i = i8;
                        break;
                    case 68:
                        bool5 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 68, BooleanSerializer.INSTANCE, bool5);
                        i10 = i | 16;
                        i8 = i10;
                        i = i8;
                        break;
                    case 69:
                        str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 69, StringSerializer.INSTANCE, str12);
                        i10 = i | 32;
                        i8 = i10;
                        i = i8;
                        break;
                    case 70:
                        str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 70, StringSerializer.INSTANCE, str13);
                        i9 = i | 64;
                        i8 = i9;
                        i = i8;
                        break;
                    case 71:
                        num14 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 71, IntSerializer.INSTANCE, num14);
                        i9 = i | 128;
                        i8 = i9;
                        i = i8;
                        break;
                    case 72:
                        bool13 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 72, BooleanSerializer.INSTANCE, bool13);
                        i9 = i | 256;
                        i8 = i9;
                        i = i8;
                        break;
                    case 73:
                        anchorPostExtStruct = (AnchorPostExtStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 73, C0EI7.LIZ, anchorPostExtStruct);
                        i9 = i | 512;
                        i8 = i9;
                        i = i8;
                        break;
                    case 74:
                        bool14 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 74, BooleanSerializer.INSTANCE, bool14);
                        i11 = i | 1024;
                        i8 = i11;
                        i = i8;
                        break;
                    case 75:
                        d4 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 75, DoubleSerializer.INSTANCE, d4);
                        i9 = i | 2048;
                        i8 = i9;
                        i = i8;
                        break;
                    case 76:
                        d5 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 76, DoubleSerializer.INSTANCE, d5);
                        i9 = i | 4096;
                        i8 = i9;
                        i = i8;
                        break;
                    case 77:
                        num9 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 77, IntSerializer.INSTANCE, num9);
                        i8 = i | 8192;
                        i = i8;
                        break;
                    case 78:
                        list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 78, kSerializerArr[78], list3);
                        i9 = i | 16384;
                        i8 = i9;
                        i = i8;
                        break;
                    case 79:
                        list10 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 79, kSerializerArr[79], list10);
                        i9 = i | 32768;
                        i8 = i9;
                        i = i8;
                        break;
                    case 80:
                        bool6 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 80, BooleanSerializer.INSTANCE, bool6);
                        i9 = i | LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                        i8 = i9;
                        i = i8;
                        break;
                    case 81:
                        list4 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 81, kSerializerArr[81], list4);
                        i10 = i | 131072;
                        i8 = i10;
                        i = i8;
                        break;
                    case 82:
                        list5 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 82, kSerializerArr[82], list5);
                        i8 = i | 262144;
                        i = i8;
                        break;
                    case 83:
                        jArr = (long[]) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 83, LongArraySerializer.INSTANCE, jArr);
                        i11 = i | 524288;
                        i8 = i11;
                        i = i8;
                        break;
                    case 84:
                        jArr2 = (long[]) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 84, LongArraySerializer.INSTANCE, jArr2);
                        i8 = 1048576 | i;
                        i = i8;
                        break;
                    case 85:
                        poiPopupWindow = (PoiPopupWindow) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 85, C0EI5.LIZ, poiPopupWindow);
                        i8 = 2097152 | i;
                        i = i8;
                        break;
                    case 86:
                        bool7 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 86, BooleanSerializer.INSTANCE, bool7);
                        i8 = 4194304 | i;
                        i = i8;
                        break;
                    case 87:
                        poiScoreInfo = (PoiScoreInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 87, C0EIE.LIZ, poiScoreInfo);
                        i8 = 8388608 | i;
                        i = i8;
                        break;
                    case 88:
                        list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 88, kSerializerArr[88], list);
                        i8 = 16777216 | i;
                        i = i8;
                        break;
                    case 89:
                        poiTrackParams = (PoiTrackParams) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 89, C0EI6.LIZ, poiTrackParams);
                        i8 = 33554432 | i;
                        i = i8;
                        break;
                    case 90:
                        lifeVideoRestrictStruct = (LifeVideoRestrictStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 90, C366400EHz.LIZ, lifeVideoRestrictStruct);
                        i12 = 67108864;
                        i |= i12;
                        break;
                    case 91:
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 91, StringSerializer.INSTANCE, str2);
                        i12 = 134217728;
                        i |= i12;
                        break;
                    case 92:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 92, StringSerializer.INSTANCE, str);
                        i12 = 268435456;
                        i |= i12;
                        break;
                    case 93:
                        bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 93, BooleanSerializer.INSTANCE, bool3);
                        i12 = 536870912;
                        i |= i12;
                        break;
                    case 94:
                        poiLifeCommerceInfo = (PoiLifeCommerceInfo) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 94, C366250EHk.LIZ, poiLifeCommerceInfo);
                        i12 = 1073741824;
                        i |= i12;
                        break;
                    case 95:
                        poiSearhCommissionInfoTagStruct = (PoiSearhCommissionInfoTagStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 95, C0EH1.LIZ, poiSearhCommissionInfoTagStruct);
                        i12 = Integer.MIN_VALUE;
                        i |= i12;
                        break;
                    case BalanceExecutionNormalHighType0.ID /* 96 */:
                        virtualPoiTypeStruct = (VirtualPoiTypeStruct) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 96, C0EI3.LIZ, virtualPoiTypeStruct);
                        i4 |= 1;
                        break;
                    case 97:
                        bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 97, BooleanSerializer.INSTANCE, bool2);
                        i4 |= 2;
                        break;
                    case 98:
                        bool = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 98, BooleanSerializer.INSTANCE, bool);
                        i4 |= 4;
                        break;
                    case 99:
                        str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 99, StringSerializer.INSTANCE, str24);
                        i4 |= 8;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            } while (z);
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new PoiStructV2(i2, i3, i, i4, str16, str3, str4, num, num8, shareStructV2, urlModel8, urlModel6, urlModel3, urlModel2, str17, addressStructV2, num5, num7, d, d3, num6, urlModel, urlModel4, urlModel5, num10, str14, d6, d2, str23, str22, bool12, str18, str5, str6, num2, bool4, poiCardStructV2, num3, list11, num12, list9, poiBackendTypeStructV2, urlModel7, bool15, bool10, str7, str15, bool8, str20, bool9, bool16, list7, str19, num15, poiDouLandlordInfoStruct, poiProductSimpleStruct, num11, poiFavRstInfoStruct, list8, list12, poiLynxStruct, nearbyTradingDecisionInfo, str8, str21, num13, list6, list2, str9, str10, num4, bool11, str11, bool5, str12, str13, num14, bool13, anchorPostExtStruct, bool14, d4, d5, num9, list3, list10, bool6, list4, list5, jArr, jArr2, poiPopupWindow, bool7, poiScoreInfo, list, poiTrackParams, lifeVideoRestrictStruct, str2, str, bool3, poiLifeCommerceInfo, poiSearhCommissionInfoTagStruct, virtualPoiTypeStruct, bool2, bool, str24);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<Object>[] kSerializerArr = PoiStructV2.LLD;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        DoubleSerializer doubleSerializer = DoubleSerializer.INSTANCE;
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        LongArraySerializer longArraySerializer = LongArraySerializer.INSTANCE;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(C2394211IhE.LIZ), BuiltinSerializersKt.getNullable(kSerializerArr[6]), BuiltinSerializersKt.getNullable(kSerializerArr[7]), BuiltinSerializersKt.getNullable(kSerializerArr[8]), BuiltinSerializersKt.getNullable(kSerializerArr[9]), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(C958360awB.LIZ), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(doubleSerializer), BuiltinSerializersKt.getNullable(doubleSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(kSerializerArr[17]), BuiltinSerializersKt.getNullable(kSerializerArr[18]), BuiltinSerializersKt.getNullable(kSerializerArr[19]), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(doubleSerializer), BuiltinSerializersKt.getNullable(doubleSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(C0EGF.LIZ), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(kSerializerArr[34]), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(kSerializerArr[36]), BuiltinSerializersKt.getNullable(C365720EFj.LIZ), BuiltinSerializersKt.getNullable(kSerializerArr[38]), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(kSerializerArr[47]), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(C0E94.LIZ), BuiltinSerializersKt.getNullable(C0EHI.LIZ), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(C0EJS.LIZ), BuiltinSerializersKt.getNullable(kSerializerArr[54]), BuiltinSerializersKt.getNullable(kSerializerArr[55]), BuiltinSerializersKt.getNullable(C0EI2.LIZ), BuiltinSerializersKt.getNullable(C0EL5.LIZ), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(kSerializerArr[61]), BuiltinSerializersKt.getNullable(kSerializerArr[62]), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(C0EI7.LIZ), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(doubleSerializer), BuiltinSerializersKt.getNullable(doubleSerializer), BuiltinSerializersKt.getNullable(intSerializer), BuiltinSerializersKt.getNullable(kSerializerArr[78]), BuiltinSerializersKt.getNullable(kSerializerArr[79]), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(kSerializerArr[81]), BuiltinSerializersKt.getNullable(kSerializerArr[82]), BuiltinSerializersKt.getNullable(longArraySerializer), BuiltinSerializersKt.getNullable(longArraySerializer), BuiltinSerializersKt.getNullable(C0EI5.LIZ), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(C0EIE.LIZ), BuiltinSerializersKt.getNullable(kSerializerArr[88]), BuiltinSerializersKt.getNullable(C0EI6.LIZ), BuiltinSerializersKt.getNullable(C366400EHz.LIZ), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(C366250EHk.LIZ), BuiltinSerializersKt.getNullable(C0EH1.LIZ), BuiltinSerializersKt.getNullable(C0EI3.LIZ), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(booleanSerializer), BuiltinSerializersKt.getNullable(stringSerializer)};
    }

    static {
        C0EI4 c0ei4 = new C0EI4();
        LIZ = c0ei4;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.bytedance.kmp.aweme.PoiStructV2", c0ei4, 100);
        pluginGeneratedSerialDescriptor.addElement("poi_id", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1));
        pluginGeneratedSerialDescriptor.addElement("poi_name", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(2));
        pluginGeneratedSerialDescriptor.addElement("type_code", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(3));
        pluginGeneratedSerialDescriptor.addElement("user_count", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(4));
        pluginGeneratedSerialDescriptor.addElement("item_count", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(5));
        pluginGeneratedSerialDescriptor.addElement("share_info", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(6));
        pluginGeneratedSerialDescriptor.addElement("cover_hd", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(7));
        pluginGeneratedSerialDescriptor.addElement("cover_large", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(8));
        pluginGeneratedSerialDescriptor.addElement("cover_medium", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(9));
        pluginGeneratedSerialDescriptor.addElement("cover_thumb", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(10));
        pluginGeneratedSerialDescriptor.addElement("distance", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(11));
        pluginGeneratedSerialDescriptor.addElement("address_info", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(12));
        pluginGeneratedSerialDescriptor.addElement("icon_type", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(13));
        pluginGeneratedSerialDescriptor.addElement("collect_stat", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(14));
        pluginGeneratedSerialDescriptor.addElement("poi_longitude", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(15));
        pluginGeneratedSerialDescriptor.addElement("poi_latitude", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(16));
        pluginGeneratedSerialDescriptor.addElement("expand_type", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(17));
        pluginGeneratedSerialDescriptor.addElement("icon_on_map", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(18));
        pluginGeneratedSerialDescriptor.addElement("icon_on_entry", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(19));
        pluginGeneratedSerialDescriptor.addElement("icon_on_info", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(20));
        pluginGeneratedSerialDescriptor.addElement("poi_type", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(21));
        pluginGeneratedSerialDescriptor.addElement("poi_voucher", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(22));
        pluginGeneratedSerialDescriptor.addElement("rating", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(23));
        pluginGeneratedSerialDescriptor.addElement("cost", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(24));
        pluginGeneratedSerialDescriptor.addElement("poi_rank_desc", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(25));
        pluginGeneratedSerialDescriptor.addElement("business_area_name", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(26));
        pluginGeneratedSerialDescriptor.addElement("is_local_city", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(27));
        pluginGeneratedSerialDescriptor.addElement("option_name", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(28));
        pluginGeneratedSerialDescriptor.addElement("poi_subtitle", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(29));
        pluginGeneratedSerialDescriptor.addElement("sp_source", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(30));
        pluginGeneratedSerialDescriptor.addElement("show_type", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(31));
        pluginGeneratedSerialDescriptor.addElement("is_candidate", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(32));
        pluginGeneratedSerialDescriptor.addElement("poi_card", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(33));
        pluginGeneratedSerialDescriptor.addElement("poi_subtitle_type", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(34));
        pluginGeneratedSerialDescriptor.addElement("voucher_release_areas", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(35));
        pluginGeneratedSerialDescriptor.addElement("is_show_halfcard", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(36));
        pluginGeneratedSerialDescriptor.addElement("poi_frontend_type", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(37));
        pluginGeneratedSerialDescriptor.addElement("poi_backend_type", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(38));
        pluginGeneratedSerialDescriptor.addElement("cover_item", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(39));
        pluginGeneratedSerialDescriptor.addElement("is_top_recommend", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(40));
        pluginGeneratedSerialDescriptor.addElement("is_admin_area", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(41));
        pluginGeneratedSerialDescriptor.addElement("collected_count", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(42));
        pluginGeneratedSerialDescriptor.addElement("view_count", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(43));
        pluginGeneratedSerialDescriptor.addElement("within_geo_fence", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(47));
        pluginGeneratedSerialDescriptor.addElement("ext_json", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(48));
        pluginGeneratedSerialDescriptor.addElement("is_food_group_buy", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(49));
        pluginGeneratedSerialDescriptor.addElement("is_at_call_back_collect", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(50));
        pluginGeneratedSerialDescriptor.addElement("icon_service_type_list", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1044));
        pluginGeneratedSerialDescriptor.addElement("item_tag", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1045));
        pluginGeneratedSerialDescriptor.addElement("guess_expect", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1046));
        pluginGeneratedSerialDescriptor.addElement("dou_landlord_info", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1049));
        pluginGeneratedSerialDescriptor.addElement("product_simple", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1050));
        pluginGeneratedSerialDescriptor.addElement("with_recommend_tag", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1051));
        pluginGeneratedSerialDescriptor.addElement("fav_rst_info", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1052));
        pluginGeneratedSerialDescriptor.addElement("effect_ids", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1053));
        pluginGeneratedSerialDescriptor.addElement("poi_detail_tags", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1054));
        pluginGeneratedSerialDescriptor.addElement("poi_feed_lynx_data", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1055));
        pluginGeneratedSerialDescriptor.addElement("trading_dec_info", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1056));
        pluginGeneratedSerialDescriptor.addElement("cps_detail_lynx_url", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1057));
        pluginGeneratedSerialDescriptor.addElement("popularity", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1059));
        pluginGeneratedSerialDescriptor.addElement("quality_score", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1061));
        pluginGeneratedSerialDescriptor.addElement("service_type_list", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1062));
        pluginGeneratedSerialDescriptor.addElement("poi_ranks", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1063));
        pluginGeneratedSerialDescriptor.addElement("poi_3class_type", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1064));
        pluginGeneratedSerialDescriptor.addElement("amway_reason", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1065));
        pluginGeneratedSerialDescriptor.addElement("spu_count", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1066));
        pluginGeneratedSerialDescriptor.addElement("is_commerce_intention", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1067));
        pluginGeneratedSerialDescriptor.addElement("video_spu_lynx_url", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1068));
        pluginGeneratedSerialDescriptor.addElement("is_cps", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1069));
        pluginGeneratedSerialDescriptor.addElement("search_tag", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1070));
        pluginGeneratedSerialDescriptor.addElement("search_right_conf", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1071));
        pluginGeneratedSerialDescriptor.addElement("cps_spu_count", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1072));
        pluginGeneratedSerialDescriptor.addElement("is_red_poi", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1073));
        pluginGeneratedSerialDescriptor.addElement("anchor_post_ext", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1074));
        pluginGeneratedSerialDescriptor.addElement("is_life_service", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1075));
        pluginGeneratedSerialDescriptor.addElement("poi_longitude_gcj02", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1076));
        pluginGeneratedSerialDescriptor.addElement("poi_latitude_gcj02", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1077));
        pluginGeneratedSerialDescriptor.addElement("collected_spu_count", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1078));
        pluginGeneratedSerialDescriptor.addElement("fulfill_task_list", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1079));
        pluginGeneratedSerialDescriptor.addElement("poi_search_tags", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1080));
        pluginGeneratedSerialDescriptor.addElement("trigger_key_user_block", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1081));
        pluginGeneratedSerialDescriptor.addElement("channel_exclusive", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1082));
        pluginGeneratedSerialDescriptor.addElement("staturated_tags", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1083));
        pluginGeneratedSerialDescriptor.addElement("cps_commission_value_range", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1084));
        pluginGeneratedSerialDescriptor.addElement("cps_commission_rate_range", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1085));
        pluginGeneratedSerialDescriptor.addElement("poi_popup_window", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1086));
        pluginGeneratedSerialDescriptor.addElement("is_collected_by_keyuser", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1087));
        pluginGeneratedSerialDescriptor.addElement("poi_score_info", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1088));
        pluginGeneratedSerialDescriptor.addElement("poi_search_tags_v2", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1089));
        pluginGeneratedSerialDescriptor.addElement("poi_track_params", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1090));
        pluginGeneratedSerialDescriptor.addElement("restrict_struct", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1091));
        pluginGeneratedSerialDescriptor.addElement("combo_default_config", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1092));
        pluginGeneratedSerialDescriptor.addElement("simple_address_str", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1093));
        pluginGeneratedSerialDescriptor.addElement("can_jump_poi_list_page", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1094));
        pluginGeneratedSerialDescriptor.addElement("life_commerce_info", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1095));
        pluginGeneratedSerialDescriptor.addElement("poi_search_commission_info_tag", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1096));
        pluginGeneratedSerialDescriptor.addElement("virtual_poi_type", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1097));
        pluginGeneratedSerialDescriptor.addElement("can_gen_footprint", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1098));
        pluginGeneratedSerialDescriptor.addElement("is_local_poi", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1099));
        pluginGeneratedSerialDescriptor.addElement("post_video_spu_lynx_url", true);
        pluginGeneratedSerialDescriptor.pushAnnotation(new ACLCommonStructV2$$serializer$annotationImpl$kotlinx_serialization_protobuf_ProtoNumber$0(1100));
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Object obj) {
        PoiStructV2 value = (PoiStructV2) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        PoiStructV2.LIZ(value, compositeEncoderBeginStructure, pluginGeneratedSerialDescriptor);
        compositeEncoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
    }
}
