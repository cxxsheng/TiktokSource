package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SpecialSticker;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.18l3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21417818l3 {
    public static final String LIZ(QModel qModel) {
        C21417318ky c21417318ky;
        Aweme aweme;
        String type;
        UrlModel redImageUrl;
        List<String> urlList;
        String redSourceUrl = null;
        if ((qModel instanceof C21417318ky) && (c21417318ky = (C21417318ky) qModel) != null && (aweme = c21417318ky.c) != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                type = awemeRawAdLIZIZ.getType();
                redImageUrl = awemeRawAdLIZIZ.getRedImageUrl();
                redSourceUrl = awemeRawAdLIZIZ.getRedSourceUrl();
            } else {
                type = null;
                redImageUrl = null;
            }
            if (C193I.LJIILJJIL(redImageUrl, type, redSourceUrl)) {
                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getRedSourceType() == 1) {
                    return "12";
                }
                return "11";
            }
            if (aweme.getActivityPendant() != null) {
                CommerceActivityStruct activityPendant = aweme.getActivityPendant();
                Intrinsics.checkNotNull(activityPendant);
                UrlModel image = activityPendant.getImage();
                String sourceUrlLottie = activityPendant.getSourceUrlLottie();
                if ((image != null && (urlList = image.getUrlList()) != null && !urlList.isEmpty()) || !TextUtils.isEmpty(sourceUrlLottie)) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    if (jCurrentTimeMillis >= activityPendant.getStartTime() && jCurrentTimeMillis <= activityPendant.getEndTime()) {
                        CommerceActivityStruct activityPendant2 = aweme.getActivityPendant();
                        if (activityPendant2 != null && activityPendant2.getSourceUrlType() == 1) {
                            return "22";
                        }
                        return "21";
                    }
                }
            }
            C193J.LIZIZ.getClass();
            if (aweme.getActivityPendant() != null) {
                CommerceActivityStruct activityPendant3 = aweme.getActivityPendant();
                Intrinsics.checkNotNull(activityPendant3);
                UrlModel image2 = activityPendant3.getImage();
                if (image2 != null && !CollectionUtils.isEmpty(image2.getUrlList()) && activityPendant3.getActType() == 3) {
                    return "31";
                }
            }
            SpecialSticker specialSticker = aweme.getSpecialSticker();
            if (specialSticker != null && specialSticker.getStickerType() == 2) {
                return "41";
            }
            return "";
        }
        return "";
    }

    public static final boolean LIZIZ(String str, String type) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        return StringsKt__StringsJVMKt.startsWith$default(str, type, false, 2, null);
    }
}
