package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031230cpi {
    public static void LIZ(VideoCommentPageParam videoCommentPageParam, String action) {
        String enterFrom;
        String groupId;
        String authorUid;
        Intrinsics.checkNotNullParameter(action, "action");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String authorUid2 = null;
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
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
        if (videoCommentPageParam != null) {
            authorUid2 = videoCommentPageParam.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(authorUid2) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("action_type", action);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_fold_msg", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.adapter.vh.holders.CommentFoldTipsViewHolder", "com.ss.android.ugc.aweme.comment.adapter.vh.holders.CommentFoldTipsViewHolder$Companion", "mobCommentFoldTipsEvent", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Ljava/lang/String;)V", "0");
    }
}
