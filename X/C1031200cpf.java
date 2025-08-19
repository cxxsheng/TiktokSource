package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0cpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031200cpf {
    public static long LIZ;
    public static C1056410dUK LIZIZ;

    @JvmStatic
    public static final void LIZ(VideoCommentPageParam videoCommentPageParam, String str, Integer num, long j) {
        String enterFrom;
        String groupId;
        if (j - LIZ < 50) {
            return;
        }
        LIZ = j;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String authorUid = null;
        if (videoCommentPageParam != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", enterFrom);
        if (videoCommentPageParam != null) {
            groupId = videoCommentPageParam.getGroupId();
        } else {
            groupId = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", groupId);
        if (videoCommentPageParam != null) {
            authorUid = videoCommentPageParam.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("msg_type", num);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_cmt_summary_page_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentSummaryTipsStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentSummaryTipsStatistics", "sendCmtSummaryTipsEvent", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Ljava/lang/String;Ljava/lang/Integer;J)V", ProfileManager.VERSION);
    }
}
