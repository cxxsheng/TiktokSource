package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageEditInfo;
import com.ss.android.ugc.aweme.images.ImageOriginInfo;
import com.ss.android.ugc.aweme.images.ImagePublishInfo;
import com.ss.android.ugc.aweme.images.ImageQualityInfo;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Tbf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754320Tbf {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(String str) {
        String strQueryMediadata;
        if (str == null || (strQueryMediadata = TEImageInterface.queryMediadata(false, true, str, Boolean.TRUE)) == null || strQueryMediadata.length() == 0) {
            return null;
        }
        Object objFromJson = GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), strQueryMediadata, new TypeToken<HashMap<String, HashMap<String, String>>>() { // from class: X.08BJ
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Map) ((HashMap) objFromJson).get(str);
    }

    public static boolean LIZIZ(ImageEditBean imageEditBean) {
        ImageOriginInfo imageOriginInfo;
        Integer numValueOf;
        ImageQualityInfo imageQualityInfo = imageEditBean.getImageQualityInfo();
        if (imageQualityInfo != null && (imageOriginInfo = imageQualityInfo.getImageOriginInfo()) != null && (numValueOf = Integer.valueOf(imageOriginInfo.getSourceDegree())) != null) {
            if (numValueOf.intValue() == 90 || numValueOf.intValue() == 270) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZJ(ImageQualityInfo imageQualityInfo, Map map, PublishImageModel publishImageModel, ImageEditBean imageEditBean) throws NumberFormatException {
        Object obj;
        Object obj2;
        long j;
        int i;
        Map mapLIZ;
        long j2;
        int i2;
        int i3 = 1;
        int i4 = 0;
        if (imageQualityInfo != null && imageQualityInfo.getImageOriginInfo() == null) {
            if (!Intrinsics.areEqual(imageEditBean.getEditPath(), imageEditBean.getOriginalImageInfo().getOriginFilePath())) {
                mapLIZ = LIZ(imageEditBean.getOriginalImageInfo().getOriginFilePath());
                if (mapLIZ == null) {
                    mapLIZ = MapsKt__MapsKt.emptyMap();
                }
            } else {
                mapLIZ = map;
            }
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) String.valueOf(mapLIZ.get("source_resolution")), new String[]{"x"}, false, 0, 6, (Object) null);
            String originFilePath = imageEditBean.getOriginalImageInfo().getOriginFilePath();
            int i5 = Integer.parseInt((String) listSplit$default.get(0));
            int i6 = Integer.parseInt((String) listSplit$default.get(1));
            String str = (String) mapLIZ.get("source_file_size");
            if (str != null) {
                j2 = Long.parseLong(str);
            } else {
                j2 = 0;
            }
            String str2 = (String) mapLIZ.get("source_bit_depth");
            String str3 = (String) mapLIZ.get("source_color_format");
            String str4 = (String) mapLIZ.get("source_color_space");
            String str5 = (String) mapLIZ.get("source_encode_type");
            String str6 = (String) mapLIZ.get("source_rotation");
            if (str6 != null) {
                i2 = Integer.parseInt(str6);
            } else {
                i2 = 0;
            }
            imageQualityInfo.setImageOriginInfo(new ImageOriginInfo(originFilePath, str2, i5, i6, str5, j2, str3, str4, i2));
        }
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) String.valueOf(map.get("resize_resolution")), new String[]{"x"}, false, 0, 6, (Object) null);
        String editPath = imageEditBean.getEditPath();
        int i7 = Integer.parseInt((String) listSplit$default2.get(0));
        int i8 = Integer.parseInt((String) listSplit$default2.get(1));
        String str7 = (String) map.get("resize_format");
        String str8 = (String) map.get("resize_decode_type");
        String str9 = (String) map.get("resize_mode");
        String str10 = (String) map.get("display_colorspace");
        String str11 = "bt709";
        if (str10 == null) {
            str10 = "bt709";
        }
        imageQualityInfo.setImageEditInfo(new ImageEditInfo(editPath, i7, i8, str7, str8, str9, str10, (String) map.get("display_format"), (String) map.get("display_depth")));
        String sourceEncodeType = null;
        List listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) String.valueOf(map.get("encode_resolution")), new String[]{"x"}, false, 0, 6, (Object) null);
        String sourceBitDepth = null;
        if (Intrinsics.areEqual(map.get("encode_type"), "source")) {
            ImageOriginInfo imageOriginInfo = imageQualityInfo.getImageOriginInfo();
            if (imageOriginInfo != null) {
                sourceEncodeType = imageOriginInfo.getSourceEncodeType();
            }
        } else {
            sourceEncodeType = (String) map.get("encode_type");
        }
        if (Intrinsics.areEqual(map.get("encode_depth"), "source")) {
            ImageOriginInfo imageOriginInfo2 = imageQualityInfo.getImageOriginInfo();
            if (imageOriginInfo2 != null) {
                sourceBitDepth = imageOriginInfo2.getSourceBitDepth();
            }
        } else {
            sourceBitDepth = (String) map.get("encode_depth");
        }
        String path = publishImageModel.getPath();
        if (LIZIZ(imageEditBean)) {
            obj = listSplit$default3.get(1);
        } else {
            obj = listSplit$default3.get(0);
        }
        int i9 = Integer.parseInt((String) obj);
        if (LIZIZ(imageEditBean)) {
            obj2 = listSplit$default3.get(0);
        } else {
            obj2 = listSplit$default3.get(1);
        }
        int i10 = Integer.parseInt((String) obj2);
        String str12 = (String) map.get("encode_size");
        if (str12 != null) {
            j = Long.parseLong(str12);
        } else {
            j = 0;
        }
        String str13 = (String) map.get("encode_format");
        String str14 = (String) map.get("encode_colorspace");
        if (str14 != null) {
            str11 = str14;
        }
        String str15 = (String) map.get("encode_api");
        String str16 = (String) map.get("encode_isreencode");
        if (str16 != null) {
            i3 = Integer.parseInt(str16);
        }
        String str17 = (String) map.get("encode_quality");
        if (str17 != null) {
            i = Integer.parseInt(str17);
        } else {
            i = 0;
        }
        String str18 = (String) map.get("encode_quality_ori");
        if (str18 != null) {
            i4 = Integer.parseInt(str18);
        }
        imageQualityInfo.setImagePublishInfo(new ImagePublishInfo(path, i9, i10, j, sourceEncodeType, sourceBitDepth, str13, str11, str15, i3, i, i4));
    }
}
