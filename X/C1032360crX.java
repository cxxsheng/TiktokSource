package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0crX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032360crX {
    public static final /* synthetic */ int LIZ = 0;

    public static EventMapBuilder LIZ(String str, CommentRoot commentRoot, Comment comment, Integer num, Integer num2) {
        String str2;
        String uid;
        String strLJIILJJIL;
        String str3;
        String str4;
        int iIntValue;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String cid = null;
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null && commentRoot.LIZIZ() != null) {
            strLJIILJJIL = C1044620dBJ.LJIILJJIL(commentRoot);
        } else {
            strLJIILJJIL = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_author", strLJIILJJIL);
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        if (comment != null && comment.getReplyId() != null && !Intrinsics.areEqual(comment.getReplyId(), "0")) {
            str3 = "reply";
        } else {
            str3 = "post";
        }
        eventMapBuilderNewBuilder.appendParam("type", str3);
        if (C1047160dFP.LJ(comment)) {
            str4 = "fail";
        } else {
            str4 = "success";
        }
        eventMapBuilderNewBuilder.appendParam("com_status", str4);
        eventMapBuilderNewBuilder.appendParam("toast_type", num);
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("cmt_num", iIntValue);
        if (comment != null) {
            cid = comment.getCid();
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        return eventMapBuilderNewBuilder;
    }

    public static void LIZIZ(VideoCommentPageParam videoCommentPageParam, CommentRoot commentRoot, Comment comment, String str, Integer num, Integer num2) {
        String enterFrom;
        if (videoCommentPageParam != null) {
            enterFrom = videoCommentPageParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        EventMapBuilder eventMapBuilderLIZ = LIZ(enterFrom, commentRoot, comment, num, num2);
        eventMapBuilderLIZ.appendParam("disappear_action", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_health_toast_disappear", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.comment.util.CommentPublishTipsMober", "com.ss.android.ugc.aweme.comment.util.CommentPublishTipsMober", "mobTipsDismiss", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "0");
    }
}
