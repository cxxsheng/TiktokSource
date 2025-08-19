package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0frY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final /* synthetic */ class C1147690frY {
    static {
        Map<Integer, String> map = InterfaceC1147250fqq.LIZ;
    }

    public static Map<Integer, String> LIZIZ() {
        HashMap map = new HashMap();
        map.put(0, "IFeedListType.RECOMMEND");
        map.put(1, "IFeedListType.FOLLOW");
        map.put(2, "IFeedListType.TIMELINE");
        map.put(5, "IFeedListType.CHALLENGE");
        map.put(6, "IFeedListType.MUSIC");
        map.put(7, "IFeedListType.NEARBY");
        map.put(8, "IFeedListType.STUB");
        map.put(9, "IFeedListType.SEARCH");
        map.put(10, "IFeedListType.POI");
        map.put(11, "IFeedListType.POI_TYPE_FEEDS");
        map.put(12, "IFeedListType.ROAMING");
        map.put(13, "IFeedListType.HOT_SEARCH");
        map.put(14, "IFeedListType.REC_FOLLOW");
        map.put(15, "IFeedListType.SEARCH_STAGGERED");
        map.put(16, "IFeedListType.SIMILAR_FEEDS");
        map.put(17, "IFeedListType.POTENTIAL_FRIENDS");
        map.put(18, "IFeedListType.VISUAL_SEARCH");
        map.put(19, "IFeedListType.MIX_DETAIL");
        map.put(20, "IFeedListType.POI_RATE_LIST");
        map.put(21, "IFeedListType.POI_SPU_RATE_LIST");
        map.put(22, "IFeedListType.FAMILIAR");
        map.put(23, "IFeedListType.POI_NEARBY_HOT_AWEME_LIST");
        map.put(25, "IFeedListType.CLOUD_GAME");
        map.put(26, "IFeedListType.LONGER_VIDEO");
        map.put(27, "IFeedListType.LEARN");
        map.put(28, "IFeedListType.SEARCH_USER_PROFILE");
        map.put(29, "IFeedListType.NEARBY_CIRCLE_FEED");
        map.put(30, "IFeedListType.XTAB");
        map.put(31, "IFeedListType.LEARNING");
        map.put(36, "IFeedListType.MALL");
        map.put(37, "IFeedListType.HOME_PAGE_MALL");
        map.put(50, "IFeedListType.HOME_PAGE_PAD_GAME");
        map.put(53, "IFeedListType.HOME_PAGE_PAD_CAMPAIGN");
        map.put(54, "IFeedListType.HOME_PAGE_PAD_HOT");
        map.put(55, "IFeedListType.HOME_PAGE_PAD_WEB");
        map.put(49, "IFeedListType.HOMEPAGE_TAB_LIVE");
        map.put(39, "IFeedListType.HANGOUT");
        map.put(51, "IFeedListType.ACTIVITY_TOPIC_TAB");
        map.put(61, "IFeedListType.ACTIVITY2_TOPIC_TAB");
        map.put(62, "IFeedListType.ACTIVITY3_TOPIC_TAB");
        map.put(57, "IFeedListType.HOME_PAGE_PAD_CINEMA");
        map.put(73, "IFeedListType.HOME_PAGE_PAD_KIDS");
        map.put(63, "IFeedListType.HOME_PAGE_MONEY_LITE");
        map.put(52, "IFeedListType.HOME_PAGE_SHOPPING_LITE");
        map.put(64, "IFeedListType.HOME_PAGE_NOVEL_LITE");
        map.put(70, "IFeedListType.HOME_PAGE_MULTIPLE_CONTENT");
        map.put(71, "IFeedListType.XTAB_HOMEPAGE_VIDEO");
        map.put(72, "IFeedListType.HOTSOON_VIDEO");
        map.put(74, "IFeedListType.HOME_PAGE_MEDIUM_VIDEO");
        map.put(76, "homepage_groupon");
        map.put(81, "IFeedListType.HOME_PAGE_THEATER");
        return map;
    }

    public static int LIZ(String str) {
        try {
            for (Map.Entry entry : ((HashMap) InterfaceC1147250fqq.LIZ).entrySet()) {
                if (str != null && str.equals(entry.getValue())) {
                    return ((Integer) entry.getKey()).intValue();
                }
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.api.con55.tet1", "gfelitybna", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("getFeedListType error:" + ((HashMap) InterfaceC1147250fqq.LIZ).size());
            return -1;
        }
    }
}
