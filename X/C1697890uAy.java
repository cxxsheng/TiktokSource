package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.playlet.FeedAdForcePlayletExtraInfo;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesOutflowContinuePlayInfo;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697890uAy {
    public static String LIZJ(Aweme model) {
        Intrinsics.checkNotNullParameter(model, "model");
        GrantByStrategyConfig grantByStrategyConfig = model.grantByStrategyConfig;
        if (grantByStrategyConfig != null) {
            return grantByStrategyConfig.grantStrategyType;
        }
        return null;
    }

    public static String LJ(Aweme model) {
        Intrinsics.checkNotNullParameter(model, "model");
        SeriesStructV2 seriesStructV2 = model.seriesInfo;
        if (seriesStructV2 != null) {
            return seriesStructV2.seriesId;
        }
        return null;
    }

    public static Long LIZIZ(Aweme model) {
        SeriesStatsStruct seriesStatsStruct;
        Intrinsics.checkNotNullParameter(model, "model");
        SeriesStructV2 seriesStructV2 = model.seriesInfo;
        if (seriesStructV2 != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
            return Long.valueOf(seriesStatsStruct.currentEpisode);
        }
        return null;
    }

    public static Long LIZLLL(Aweme model) {
        SeriesOutflowContinuePlayInfo seriesOutflowContinuePlayInfo;
        Intrinsics.checkNotNullParameter(model, "model");
        SeriesPlayDetailInfo seriesPlayDetailInfo = model.seriesPlayInfo;
        if (seriesPlayDetailInfo != null && (seriesOutflowContinuePlayInfo = seriesPlayDetailInfo.outflowContinuePlayInfo) != null) {
            return Long.valueOf(seriesOutflowContinuePlayInfo.nextItemEpisode);
        }
        return null;
    }

    public static long LIZ(Aweme model) {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.seriesPlayInfo == null) {
            Long lLIZIZ = LIZIZ(model);
            if (lLIZIZ != null) {
                jLongValue2 = lLIZIZ.longValue();
            } else {
                jLongValue2 = 1;
            }
            return jLongValue2 - 1;
        }
        Long lLIZLLL = LIZLLL(model);
        if (lLIZLLL != null) {
            jLongValue = lLIZLLL.longValue();
        } else {
            jLongValue = 1;
        }
        return jLongValue - 1;
    }

    public static void LJFF(Aweme model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo = new FeedAdForcePlayletExtraInfo(false, false, false);
        if (model.getFeedAdForcePlayletExtraInfo() != null) {
            feedAdForcePlayletExtraInfo = model.getFeedAdForcePlayletExtraInfo();
            Intrinsics.checkNotNull(feedAdForcePlayletExtraInfo);
        }
        feedAdForcePlayletExtraInfo.setForceVideo(z);
        model.setFeedAdForcePlayletExtraInfo(feedAdForcePlayletExtraInfo);
    }

    public static void LJI(Aweme model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        FeedAdForcePlayletExtraInfo feedAdForcePlayletExtraInfo = new FeedAdForcePlayletExtraInfo(false, false, false);
        if (model.getFeedAdForcePlayletExtraInfo() != null) {
            feedAdForcePlayletExtraInfo = model.getFeedAdForcePlayletExtraInfo();
            Intrinsics.checkNotNull(feedAdForcePlayletExtraInfo);
        }
        feedAdForcePlayletExtraInfo.setForceVideoNatureSlide(z);
        model.setFeedAdForcePlayletExtraInfo(feedAdForcePlayletExtraInfo);
    }
}
