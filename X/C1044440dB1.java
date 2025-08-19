package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentIntentionStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dB1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044440dB1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(CommentIntentionStruct commentIntentionStruct, VideoCommentPageParam videoCommentPageParam, Integer num, String str, String str2) {
        String enterFrom;
        String groupId;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String bizType = null;
        if (videoCommentPageParam != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParamIfNotNull("comment_id", str2);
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
        eventMapBuilderNewBuilder.appendParam("is_author", num);
        eventMapBuilderNewBuilder.appendParam("trigger_action", str);
        if (commentIntentionStruct != null) {
            bizType = commentIntentionStruct.getBizType();
        }
        eventMapBuilderNewBuilder.appendParam("popuplink_type", bizType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_popuplink_disappear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtPopupLinkStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtPopupLinkStatistics", "sendCmtPopoupLinkDisappearEvent", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/CommentIntentionStruct;)V", ProfileManager.VERSION);
    }
}
