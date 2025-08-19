package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ddb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062160ddb {
    @JvmStatic
    public static final void LIZ(C1062190dde param) {
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", param.LIZ);
        eventMapBuilderNewBuilder.appendParam("service_id", param.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("jsb_name", param.LIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_jsb_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentJsbStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentJsbStatistics", "sendCommentJsvEvent", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentJsbMobParams;)V", ProfileManager.VERSION);
    }
}
