package X;

import com.ss.android.ugc.aweme.feed.alien_card.ab.FeedAlienCardControlBizSettings;
import com.ss.android.ugc.aweme.feed.alien_card.ab.FeedAlienCardControlSettings;
import com.ss.android.ugc.aweme.feed.alien_card.ab.OtherFeedAlienCardControlSetting;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ud9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780720Ud9 {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1675590tb0 LIZJ(String str) {
        if (Intrinsics.areEqual(str, "homepage_hot")) {
            return FeedAlienCardControlSettings.LIZ;
        }
        return OtherFeedAlienCardControlSetting.LIZ;
    }

    public static boolean LIZLLL(String str) {
        FeedAlienCardControlBizSettings feedAlienCardControlBizSettings = FeedAlienCardControlBizSettings.LIZ;
        if (((FeedAlienCardControlBizSettings.ConfigMap) FeedAlienCardControlBizSettings.LIZJ.getValue()).size() > 0) {
            return true;
        }
        return LIZJ(str).LJ(str, null);
    }

    public static String LIZ(Aweme aweme) {
        String businessId = null;
        if (aweme == null) {
            return null;
        }
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        if (feedEventCardInfo == null || (businessId = feedEventCardInfo.businessId) == null) {
            if (aweme.getPoiMallCardStruct() != null) {
                businessId = BusinessIdModel.POI_MAIL_CARD.getBusinessId();
            }
            if (aweme.getFeedShopCardStruct() != null) {
                return BusinessIdModel.POI_SHOP_CARD.getBusinessId();
            }
            return businessId;
        }
        return businessId;
    }

    public static InterfaceC1675590tb0 LIZIZ(String str, String str2) {
        if (str2 != null) {
            FeedAlienCardControlBizSettings feedAlienCardControlBizSettings = FeedAlienCardControlBizSettings.LIZ;
            if (FeedAlienCardControlBizSettings.LJI().get((Object) str2) != null) {
                return feedAlienCardControlBizSettings;
            }
        }
        return LIZJ(str);
    }

    public static boolean LJ(Aweme aweme, String str) {
        if (FeedAlienCardControlBizSettings.LIZ.LJ(LIZ(aweme), null)) {
            return true;
        }
        return LIZJ(str).LJ(str, null);
    }

    public static float LJFF(Aweme aweme, String str) {
        return LIZIZ(str, LIZ(aweme)).LIZIZ(str, LIZ(aweme));
    }
}
