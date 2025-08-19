package X;

import com.ss.ugc.aweme.AdSettingInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13HJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13HJ {
    public static final String LIZIZ(C19903112nK c19903112nK) {
        SeriesStructV2 seriesStructV2;
        AdSettingInfo adSettingInfo;
        String str;
        Intrinsics.checkNotNullParameter(c19903112nK, "<this>");
        if (c19903112nK.LIZIZ >= c19903112nK.LIZJ.size() || (seriesStructV2 = c19903112nK.LIZJ.get(c19903112nK.LIZIZ).seriesInfo) == null || (adSettingInfo = seriesStructV2.adSettingInfo) == null || (str = adSettingInfo.bizExtra) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9 A[PHI: r5
      0x00a9: PHI (r5v3 java.lang.Long) = (r5v1 java.lang.Long), (r5v6 java.lang.Long) binds: [B:26:0x009c, B:12:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(X.C19903112nK r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r1 = r6.LIZIZ
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r6.LIZJ
            int r0 = r0.size()
            if (r1 < r0) goto L12
            java.lang.String r0 = ""
            return r0
        L12:
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r6.LIZJ
            int r0 = r6.LIZIZ
            java.lang.Object r4 = r1.get(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.lang.String r1 = r6.LIZLLL
            java.lang.String r0 = "playlet"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 0
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo r0 = r4.getAdPlayletExtraInfo()
            if (r0 == 0) goto L88
            long r0 = r0.getLastAdRequestIndex()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L35:
            com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo r0 = r4.getAdPlayletExtraInfo()
            if (r0 == 0) goto La9
            long r0 = r0.getLastAdRequestTime()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L43:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r0 = "last_req_series_idx"
            r3.put(r0, r5)
            java.lang.String r0 = "last_ad_req_time"
            r3.put(r0, r1)
            com.ss.ugc.aweme.SeriesStructV2 r0 = r4.seriesInfo
            if (r0 == 0) goto L60
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r0.stats
            if (r0 == 0) goto L60
            long r0 = r0.totalEpisode
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L60:
            java.lang.String r0 = "series_count"
            r3.put(r0, r2)
            java.lang.String r2 = "current_series_idx"
            long r0 = r4.getSeriesCurrentEpisode()
            r3.put(r2, r0)
            float r0 = r6.LIZ
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "current_speed_ratio"
            r3.put(r0, r1)
            java.lang.String r1 = r6.LJFF
            java.lang.String r0 = "fast_or_slow"
            r3.put(r0, r1)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L88:
            r5 = r2
            goto L35
        L8a:
            com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo r0 = r4.getAdPlayletExtraInfo()
            if (r0 == 0) goto La7
            long r0 = r0.getLastContinueAdRequestIndex()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L98:
            com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo r0 = r4.getAdPlayletExtraInfo()
            if (r0 == 0) goto La9
            long r0 = r0.getLastContinueAdRequestTime()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto L43
        La7:
            r5 = r2
            goto L98
        La9:
            r1 = r2
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13HJ.LIZ(X.12nK):java.lang.String");
    }
}
