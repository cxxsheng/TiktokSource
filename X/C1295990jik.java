package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.snapshot.DataResult;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotFeedDataMonitor;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295990jik {
    public static DataResult LIZ;

    public static DataResult LIZ(FeedItemList feedItemList) {
        String detail;
        if (LIZ == null) {
            DataResult dataResultLIZIZ = LIZIZ(feedItemList);
            LIZ = dataResultLIZIZ;
            if (dataResultLIZIZ != null && dataResultLIZIZ.getSuccess()) {
                SnapShotFeedDataMonitor.LIZJ = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkFeedCacheData: ");
            DataResult dataResult = LIZ;
            if (dataResult != null) {
                detail = dataResult.getDetail();
            } else {
                detail = null;
            }
            sb.append(detail);
            C1267060iy5.LIZIZ(StringBuilderCache.release(sb));
        }
        DataResult dataResult2 = LIZ;
        Intrinsics.checkNotNull(dataResult2);
        return dataResult2;
    }

    public static DataResult LIZIZ(FeedItemList feedItemList) {
        List<StoryStruct> storyList;
        if (feedItemList != null && !CollectionUtils.isEmpty(feedItemList.getItems())) {
            List<Aweme> items = feedItemList.getItems();
            Aweme aweme = null;
            if (items != null && CollectionsKt___CollectionsKt.first((List) items) != null) {
                List<Aweme> items2 = feedItemList.getItems();
                if (items2 != null) {
                    aweme = (Aweme) CollectionsKt___CollectionsKt.first((List) items2);
                }
                Intrinsics.checkNotNull(aweme);
                StoryGroupStruct storyGroup = aweme.getStoryGroup();
                if (storyGroup != null && (storyList = storyGroup.getStoryList()) != null && (!storyList.isEmpty())) {
                    return DataResult.STORY_VIDEO;
                }
                if (!SurfaceSnapShotAB.LIZ().getEnableCollection() && (aweme.isSeriesAweme() || C1699130uCy.LJIIIZ(aweme.getMixInfo()))) {
                    return DataResult.SERIES_MIX_VIDEO;
                }
                if (aweme.getAwemeType() != 0 && aweme.getAwemeType() != 4) {
                    return DataResult.ABNORMAL_VIDEO;
                }
                return DataResult.NORMAL_VIDEO;
            }
        }
        return DataResult.EMPTY_FEED_DATA;
    }
}
