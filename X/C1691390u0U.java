package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailMonitorEnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u0U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691390u0U {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Aweme aweme, FeedParam feedParam, Map extra) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!PlayletPlayFailMonitorEnable.LIZ()) {
            return;
        }
        LJFF(aweme, feedParam, extra, "897_load_new_data_error", "monitorLoadNewAwemeFail", true);
    }

    public static void LIZJ(Aweme aweme, FeedParam feedParam, Map extra) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!PlayletPlayFailMonitorEnable.LIZ() || aweme == null) {
            return;
        }
        LJFF(aweme, feedParam, extra, "897_load_new_data_success", "monitorLoadNewAwemeSuccess", true);
    }

    public static void LIZ(Aweme aweme, FeedParam feedParam, Map extra) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!PlayletPlayFailMonitorEnable.LIZ()) {
            return;
        }
        LJFF(aweme, feedParam, extra, "897_load_new_data_start", "monitorLoadNewAweme", true);
    }

    public static void LIZLLL(Aweme aweme, FeedParam feedParam, Map extra) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!PlayletPlayFailMonitorEnable.LIZ()) {
            return;
        }
        LJFF(aweme, feedParam, extra, "897_check_can_play_intercept", "monitorCheckCanPlay", true);
    }

    public static void LJ(Aweme aweme, FeedParam feedParam, Map extra) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!PlayletPlayFailMonitorEnable.LIZ()) {
            return;
        }
        LJFF(aweme, feedParam, extra, "897_play_with_new_data", "monitorPlayWithNewData", true);
    }

    public static void LJFF(Aweme aweme, FeedParam feedParam, Map map, String str, String str2, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String eventType = feedParam.getEventType();
        String str3 = "";
        if (eventType == null) {
            eventType = "";
        }
        linkedHashMap.put("enter_from", eventType);
        String previousPage = feedParam.getPreviousPage();
        if (previousPage != null) {
            str3 = previousPage;
        }
        linkedHashMap.put("previous_page", str3);
        linkedHashMap2.putAll(map);
        C03O8 c03o8 = new C03O8();
        c03o8.LIZ(new C1692870u2s(aweme, str));
        c03o8.LIZ(new C8203032g(str));
        c03o8.LIZ(new C1692920u2x(aweme, str));
        c03o8.LIZ(new C1692960u31(str, aweme));
        Map<String, String> mapLIZIZ = c03o8.LIZIZ();
        Map<String, String> mapLJII = C1697090u9g.LJII(null, null, null, aweme, null, Boolean.FALSE);
        if (mapLJII != null) {
            mapLIZIZ.putAll(mapLJII);
        }
        linkedHashMap2.putAll(mapLIZIZ);
        if (z) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
            for (Map.Entry entry2 : map.entrySet()) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
            linkedHashMap3.putAll(linkedHashMap2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, linkedHashMap3, "com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailMonitor", "com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailMonitor", "trace", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/param/FeedParam;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
        }
        C1695430u70.LJI(aweme, str, str2, linkedHashMap, linkedHashMap2);
    }
}
