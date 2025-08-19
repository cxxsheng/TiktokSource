package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2028507qK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String eventType, int i, long j, String fromGroupId, long j2) {
        String requestId;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(fromGroupId, "fromGroupId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
        eventMapBuilderNewBuilder.appendParam("from_group_id", fromGroupId);
        eventMapBuilderNewBuilder.appendParam("report_method", i);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("stay_time", j2);
        eventMapBuilderNewBuilder.appendParam("local_time_ms", System.currentTimeMillis());
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_panel_remain_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.event.PadCommentSplitEvent", "com.ss.android.ugc.aweme.pad_impl.multi_screen.comment_split.event.PadCommentSplitEvent", "sendCommentPanelRemainDuration", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;IJLjava/lang/String;J)V", "0");
    }
}
