package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;

/* renamed from: X.0cbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022660cbt {
    public static long LIZ = -1;

    public static void LIZ(FeedFetchPresenter feedFetchPresenter, int i, int i2, String str, Map map) {
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZ;
        if (jCurrentTimeMillis < SettingsManager.getInstance().getIntValue("replace_unread_feed_gap_in_second", 10) * 1000) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("remain_count", i);
            eventMapBuilderNewBuilder.appendParam("from", i2);
            eventMapBuilderNewBuilder.appendParam("pull_scene", str);
            eventMapBuilderNewBuilder.appendParam("send", 0);
            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, "too_fast");
            eventMapBuilderNewBuilder.appendParam("gap", jCurrentTimeMillis / 1000);
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("partial_refresh_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.experiment.FeedMvpRefactorManager", "com.ss.android.ugc.aweme.feed.experiment.FeedMvpRefactorManager", "sendPartialRefreshRequest", "(Lcom/ss/android/ugc/aweme/feed/presenter/FeedFetchPresenter;IILjava/lang/String;Ljava/util/Map;)Z", ProfileManager.VERSION);
            return;
        }
        LIZ = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("remain_count", i);
        eventMapBuilderNewBuilder2.appendParam("from", i2);
        eventMapBuilderNewBuilder2.appendParam("pull_scene", str);
        eventMapBuilderNewBuilder2.appendParam("send", 1);
        eventMapBuilderNewBuilder2.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("partial_refresh_request", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.experiment.FeedMvpRefactorManager", "com.ss.android.ugc.aweme.feed.experiment.FeedMvpRefactorManager", "sendPartialRefreshRequest", "(Lcom/ss/android/ugc/aweme/feed/presenter/FeedFetchPresenter;IILjava/lang/String;Ljava/util/Map;)Z", ProfileManager.VERSION);
        ((C20208413vT) feedFetchPresenter).LJJLI(i2, new C1020570cYW(i, str, map));
    }
}
