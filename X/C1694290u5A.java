package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.SourceType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694290u5A {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, VideoItemParams videoItemParams, String stage, boolean z, Integer num, String str, Map map) {
        String str2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(stage, "stage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("stage", stage);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("status", str2);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -2;
        }
        linkedHashMap.put("error_code", String.valueOf(iIntValue));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("error_msg", str);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue().toString());
            }
        }
        C1695620u7J.LIZIZ.LJIIIZ(aweme, videoItemParams, SourceType.CLIENT_AUTO_UNLOCK.getType(), linkedHashMap);
    }

    public static void LIZJ(Aweme aweme, VideoItemParams videoItemParams, boolean z, int i, long j, String str, Integer num, String str2) {
        String str3;
        int iIntValue;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("status", str3);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -2;
        }
        linkedHashMap.put("error_code", String.valueOf(iIntValue));
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("error_msg", str2);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        linkedHashMap.put("aweme_id", aid);
        linkedHashMap.put("series_name", C1695870u7i.LIZLLL(aweme));
        linkedHashMap.put("current_episode", String.valueOf(aweme.getSeriesCurrentEpisode()));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("request_id", str);
        linkedHashMap.put("retry_count", String.valueOf(i));
        linkedHashMap.put("request_cost", String.valueOf(j));
        C1695620u7J.LIZIZ.LJI(aweme, videoItemParams, SourceType.CLIENT_AUTO_UNLOCK.getType(), linkedHashMap);
    }

    public static void LIZLLL(Aweme aweme, VideoItemParams videoItemParams, boolean z, int i, long j, String str, Integer num, String str2) {
        String str3;
        int iIntValue;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("status", str3);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -2;
        }
        linkedHashMap.put("error_code", String.valueOf(iIntValue));
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("error_msg", str2);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        linkedHashMap.put("aweme_id", aid);
        linkedHashMap.put("series_name", C1695870u7i.LIZLLL(aweme));
        linkedHashMap.put("current_episode", String.valueOf(aweme.getSeriesCurrentEpisode()));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("request_id", str);
        linkedHashMap.put("retry_count", String.valueOf(i));
        linkedHashMap.put("request_cost", String.valueOf(j));
        C1695620u7J.LIZIZ.LJIJJLI(aweme, videoItemParams, SourceType.CLIENT_AUTO_UNLOCK.getType(), linkedHashMap);
    }
}
