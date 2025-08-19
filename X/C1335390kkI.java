package X;

import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.ugc.aweme.TrendsInfo;

/* renamed from: X.0kkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335390kkI {
    public static final TrendCollectInfoStruct LIZ(TrendsDetailActivityPageData trendsDetailActivityPageData) {
        TrendsInfo trendsInfo = trendsDetailActivityPageData.getTrendsInfo();
        if (trendsInfo == null) {
            return new TrendCollectInfoStruct(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
        String str = trendsInfo.title;
        String strValueOf = String.valueOf(trendsInfo.id);
        String str2 = trendsInfo.flashMobId;
        String strValueOf2 = String.valueOf(trendsInfo.musicId);
        long j = trendsInfo.ugId;
        String str3 = trendsInfo.flashMobTitle;
        long j2 = trendsInfo.useCount;
        return new TrendCollectInfoStruct(strValueOf, str2, strValueOf2, Long.valueOf(j), null, trendsInfo.originalMaterials, null, str, Long.valueOf(j2), null, null, str3, null, null, Long.valueOf(trendsInfo.majorUgId), Long.valueOf(trendsInfo.minorUgId), null, null);
    }
}
