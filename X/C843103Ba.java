package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C843103Ba {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_menu", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.flowfeed.statistics.FlowFeedStatistics", "com.ss.android.ugc.aweme.flowfeed.statistics.FlowFeedStatistics", "sendClickMoreMenuEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }
}
