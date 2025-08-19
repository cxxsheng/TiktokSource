package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBarConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBubbleUiRes;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabLabelUiRes;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import com.ss.android.ugc.aweme.activitytab.data.ExtraInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309381FKz {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Pair<Integer, String> LIZLLL(ActivityTopicTabInfo tabInfo) {
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        ActivityTopicTabConfig tabConfig = tabInfo.getTabConfig();
        if (tabConfig == null) {
            return TuplesKt.to(2, "channel_info is null");
        }
        Pair<Integer, String> pairLIZJ = LIZJ(tabConfig);
        if (pairLIZJ.getFirst().intValue() > 0) {
            return pairLIZJ;
        }
        return new Pair<>(0, "");
    }

    @JvmStatic
    public static final Pair<Integer, String> LIZ(ActivityTabLabelUiRes res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.getStartTime() > 0 && res.getEndTime() > 0) {
            return new Pair<>(0, "");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("badge time invalid, start time:");
        sb.append(res.getStartTime());
        sb.append(", end time:");
        sb.append(res.getEndTime());
        return TuplesKt.to(13, StringBuilderCache.release(sb));
    }

    public static Pair LIZIZ(ActivityTabBubbleUiRes res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.getCid().length() == 0) {
            return TuplesKt.to(15, "bubble cid is empty");
        }
        if (res.getStartTime() > 0 && res.getEndTime() > 0) {
            return new Pair(0, "");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubble time invalid, start time:");
        sb.append(res.getStartTime());
        sb.append(", end time:");
        sb.append(res.getEndTime());
        return TuplesKt.to(16, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final Pair<Integer, String> LJ(ActivityTabBarConfig.ActivityTabBarUiRes res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.getStartTime() > 0 && res.getEndTime() > 0) {
            return new Pair<>(0, "");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time invalid, start time:");
        sb.append(res.getStartTime());
        sb.append(", end time:");
        sb.append(res.getEndTime());
        return TuplesKt.to(6, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final Pair<Integer, String> LIZJ(ActivityTopicTabConfig tabConfig) {
        String activitySchema;
        String title;
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        if (TextUtils.isEmpty(tabConfig.getActivityId())) {
            return TuplesKt.to(3, "activity_id is empty");
        }
        ExtraInfo extraInfo = tabConfig.getExtraInfo();
        List<ActivityTabBarConfig.ActivityTabBarUiRes> tabBarUiRes = null;
        if (extraInfo != null) {
            activitySchema = extraInfo.getActivitySchema();
        } else {
            activitySchema = null;
        }
        if (TextUtils.isEmpty(activitySchema)) {
            return TuplesKt.to(4, "activity_schema is empty");
        }
        ActivityTabBarConfig tabBarUiConfig = tabConfig.getTabBarUiConfig();
        if (tabBarUiConfig != null) {
            title = tabBarUiConfig.getTitle();
        } else {
            title = null;
        }
        if (TextUtils.isEmpty(title)) {
            return TuplesKt.to(5, "title is empty");
        }
        ActivityTabBarConfig tabBarUiConfig2 = tabConfig.getTabBarUiConfig();
        if (tabBarUiConfig2 != null) {
            tabBarUiRes = tabBarUiConfig2.getTabBarUiRes();
        }
        if (tabBarUiRes != null && !tabBarUiRes.isEmpty()) {
            Iterator<T> it = tabBarUiRes.iterator();
            while (it.hasNext()) {
                Pair<Integer, String> pairLJ = LJ((ActivityTabBarConfig.ActivityTabBarUiRes) it.next());
                if (pairLJ.getFirst().intValue() != 0) {
                    return pairLJ;
                }
            }
        }
        List<ActivityTabLabelUiRes> labelUiConfig = tabConfig.getLabelUiConfig();
        if (labelUiConfig != null && !labelUiConfig.isEmpty()) {
            Iterator<T> it2 = labelUiConfig.iterator();
            while (it2.hasNext()) {
                Pair<Integer, String> pairLIZ = LIZ((ActivityTabLabelUiRes) it2.next());
                if (pairLIZ.getFirst().intValue() != 0) {
                    return pairLIZ;
                }
            }
        }
        List<ActivityTabBubbleUiRes> bubbleConfig = tabConfig.getBubbleConfig();
        if (bubbleConfig != null && !bubbleConfig.isEmpty()) {
            Iterator<T> it3 = bubbleConfig.iterator();
            while (it3.hasNext()) {
                Pair<Integer, String> pairLIZIZ = LIZIZ((ActivityTabBubbleUiRes) it3.next());
                if (pairLIZIZ.getFirst().intValue() != 0) {
                    return pairLIZIZ;
                }
            }
        }
        return new Pair<>(0, "");
    }
}
