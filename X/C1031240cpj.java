package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.CommentDeleteData;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0cpj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031240cpj {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    @JvmStatic
    public static final void LIZ(CommentDeleteData commentDeleteData, String str) {
        String str2;
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str4 = null;
        if (commentDeleteData != null) {
            str2 = commentDeleteData.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str2);
        if (commentDeleteData != null) {
            str3 = commentDeleteData.LIZLLL;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", str3);
        if (commentDeleteData != null) {
            str4 = commentDeleteData.LIZJ;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", str4);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("author_limit_cmt_warning_toast_author", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtControlActionStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtControlActionStatistics", "sendAuthorCmtControlDialogShowEvent", "(Lcom/ss/android/ugc/aweme/comment/param/CommentDeleteData;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(VideoCommentPageParam videoCommentPageParam, String str, Integer num, long j) {
        String enterFrom;
        String groupId;
        String authorUid;
        if (j - LIZ < 50) {
            return;
        }
        LIZ = j;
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
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("msg_type", num);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("author_limit_cmt_warning_msg", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtControlActionStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtControlActionStatistics", "sendCmtControlTipsShowEvent", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Ljava/lang/String;Ljava/lang/Integer;J)V", ProfileManager.VERSION);
    }
}
