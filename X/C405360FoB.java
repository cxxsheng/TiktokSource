package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatisticsBackup;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405360FoB {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C405360FoB();
    }

    @JvmStatic
    public static final void LIZ(AwemeStatisticsBackup awemeStatisticsBackup, int i) {
        AwemeStatistics statistics;
        if (awemeStatisticsBackup == null) {
            return;
        }
        String aid = awemeStatisticsBackup.getAid();
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(aid);
        if (awemeById == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedBackupHelper find that aweme is null!");
            sb.append(aid);
            CrashlyticsWrapper.log(4, "FeedBackupHelper", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FeedBackupHelper start to update this aweme:");
        sb2.append(awemeStatisticsBackup);
        CrashlyticsWrapper.log(4, "FeedBackupHelper", StringBuilderCache.release(sb2));
        long jLongValue = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
            } else {
                if (awemeById.getStatistics() == null) {
                    awemeById.setStatistics(new AwemeStatistics());
                }
                Long commentCount = awemeStatisticsBackup.getCommentCount();
                if (commentCount == null || commentCount.longValue() <= 0 || (statistics = awemeById.getStatistics()) == null) {
                    return;
                }
                statistics.setAid(aid);
                Long commentCount2 = awemeStatisticsBackup.getCommentCount();
                if (commentCount2 != null) {
                    jLongValue = commentCount2.longValue();
                }
                statistics.setCommentCount(jLongValue);
                return;
            }
        }
        if (awemeById.getStatistics() == null) {
            awemeById.setStatistics(new AwemeStatistics());
        }
        AwemeStatistics statistics2 = awemeById.getStatistics();
        if (statistics2 == null) {
            return;
        }
        statistics2.setAid(awemeStatisticsBackup.getAid());
        Long commentCount3 = awemeStatisticsBackup.getCommentCount();
        if (commentCount3 != null && commentCount3.longValue() > 0) {
            Long commentCount4 = awemeStatisticsBackup.getCommentCount();
            Intrinsics.checkNotNull(commentCount4);
            statistics2.setCommentCount(commentCount4.longValue());
        }
        Long diggCount = awemeStatisticsBackup.getDiggCount();
        if (diggCount != null && diggCount.longValue() > 0) {
            Long diggCount2 = awemeStatisticsBackup.getDiggCount();
            Intrinsics.checkNotNull(diggCount2);
            statistics2.setDiggCount(diggCount2.longValue());
        }
        Long playCount = awemeStatisticsBackup.getPlayCount();
        if (playCount != null && playCount.longValue() > 0) {
            Long playCount2 = awemeStatisticsBackup.getPlayCount();
            Intrinsics.checkNotNull(playCount2);
            statistics2.setPlayCount(playCount2.longValue());
        }
        Long downloadCount = awemeStatisticsBackup.getDownloadCount();
        if (downloadCount != null && downloadCount.longValue() > 0) {
            Long downloadCount2 = awemeStatisticsBackup.getDownloadCount();
            Intrinsics.checkNotNull(downloadCount2);
            statistics2.setDownloadCount(downloadCount2.longValue());
        }
        Long shareCount = awemeStatisticsBackup.getShareCount();
        if (shareCount != null && shareCount.longValue() > 0) {
            Long shareCount2 = awemeStatisticsBackup.getShareCount();
            Intrinsics.checkNotNull(shareCount2);
            statistics2.setShareCount(shareCount2.longValue());
        }
        Long forwardCount = awemeStatisticsBackup.getForwardCount();
        if (forwardCount == null || forwardCount.longValue() <= 0) {
            return;
        }
        Long forwardCount2 = awemeStatisticsBackup.getForwardCount();
        Intrinsics.checkNotNull(forwardCount2);
        statistics2.setForwardCount(forwardCount2.longValue());
    }
}
