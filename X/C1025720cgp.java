package X;

import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.VideoType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuide;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuideEventParamsKey;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import kotlin.Lazy;

/* renamed from: X.0cgp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1025720cgp {
    public static Aweme LIZ;
    public static C1026570ciC LIZIZ;
    public static String LIZJ;

    public static String LIZ() {
        Long lLJIL;
        String typeName;
        Lazy lazy = BusinessTabLandGuide.LIZ;
        Aweme aweme = LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String value = BusinessTabLandGuideEventParamsKey.KEY_ECOM_CONTENT_TYPE.getValue();
        C1026570ciC c1026570ciC = LIZIZ;
        if (c1026570ciC != null) {
            lLJIL = c1026570ciC.LJIL();
        } else {
            lLJIL = null;
        }
        VideoType videoType = VideoType.INTENTION_VIDEO;
        long type = videoType.getType();
        if (lLJIL != null && lLJIL.longValue() == type) {
            typeName = videoType.getTypeName();
        } else {
            VideoType videoType2 = VideoType.CART_VIDEO;
            long type2 = videoType2.getType();
            if (lLJIL != null && lLJIL.longValue() == type2) {
                typeName = videoType2.getTypeName();
            } else {
                VideoType videoType3 = VideoType.CONFIG_VIDEO;
                long type3 = videoType3.getType();
                if (lLJIL != null && lLJIL.longValue() == type3) {
                    typeName = videoType3.getTypeName();
                } else {
                    VideoType videoType4 = VideoType.LIVE;
                    long type4 = videoType4.getType();
                    if (lLJIL != null && lLJIL.longValue() == type4) {
                        typeName = videoType4.getTypeName();
                    } else {
                        typeName = "other_video";
                    }
                }
            }
        }
        linkedHashMap.put(value, typeName);
        String str = LIZJ;
        if (str == null) {
            str = "";
        }
        return FormatExtensionKtKt.toJSONString(BusinessTabLandGuide.LIZJ(str, aweme, linkedHashMap).toMap());
    }
}
