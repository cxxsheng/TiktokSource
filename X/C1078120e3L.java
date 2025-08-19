package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e3L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078120e3L {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        eventMapBuilderNewBuilder.appendParam("account_type", UGCMonitor.EVENT_COMMENT);
        eventMapBuilderNewBuilder.appendParam("gather_type", "negative_comment");
        InterfaceC1078110e3K interfaceC1078110e3KLJJIJIIJI = SocialNoticeServiceImpl.LJJIJLIJ().LJJIJIIJI();
        if (TextUtils.equals(interfaceC1078110e3KLJJIJIIJI.LLLZZIL(), "personal_homepage_notification_page")) {
            eventMapBuilderNewBuilder.appendParam("enter_from", interfaceC1078110e3KLJJIJIIJI.LLLZZIL());
            eventMapBuilderNewBuilder.appendParam("previous_page", interfaceC1078110e3KLJJIJIIJI.LIZIZ());
            eventMapBuilderNewBuilder.appendParam("notice_type", 31);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_message_stop_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.notice.merge.CommentMergeMobStatisticsKt", "com.ss.android.ugc.aweme.notice.merge.CommentMergeMobStatisticsKt", "sendStopNoticeForCommentMerge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_stop_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.notice.merge.CommentMergeMobStatisticsKt", "com.ss.android.ugc.aweme.notice.merge.CommentMergeMobStatisticsKt", "sendStopNoticeForCommentMerge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZ(Comment comment, String actionType) {
        String awemeId;
        String awemeId2;
        String labelText;
        String uid;
        String labelText2;
        User user;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("account_type", UGCMonitor.EVENT_COMMENT);
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        Integer numValueOf = null;
        if (comment != null) {
            awemeId = comment.getAwemeId();
        } else {
            awemeId = null;
        }
        C1044620dBJ.LIZ("from_item_id", awemeId, eventMapBuilderNewBuilder);
        if (comment != null) {
            awemeId2 = comment.getAwemeId();
        } else {
            awemeId2 = null;
        }
        C1044620dBJ.LIZ("item_id", awemeId2, eventMapBuilderNewBuilder);
        if (comment != null) {
            labelText = comment.getLabelText();
        } else {
            labelText = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("explain_relation", labelText);
        if (comment != null && (user = comment.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        C1044620dBJ.LIZ("from_user_id", uid, eventMapBuilderNewBuilder);
        if (comment != null) {
            labelText2 = comment.getLabelText();
        } else {
            labelText2 = null;
        }
        C1044620dBJ.LIZ("explain_relation", labelText2, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("type", "31");
        if (comment != null) {
            numValueOf = Integer.valueOf(comment.getCommentType());
        }
        eventMapBuilderNewBuilder.appendParam("subtype", String.valueOf(numValueOf));
        InterfaceC1078110e3K interfaceC1078110e3KLJJIJIIJI = SocialNoticeServiceImpl.LJJIJLIJ().LJJIJIIJI();
        if (TextUtils.equals(interfaceC1078110e3KLJJIJIIJI.LLLZZIL(), "personal_homepage_notification_page")) {
            eventMapBuilderNewBuilder.appendParam("enter_from", interfaceC1078110e3KLJJIJIIJI.LLLZZIL());
            eventMapBuilderNewBuilder.appendParam("previous_page", interfaceC1078110e3KLJJIJIIJI.LIZIZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_notification_message_inner_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.notice.merge.CommentMergeMobStatisticsKt", "com.ss.android.ugc.aweme.notice.merge.CommentMergeMobStatisticsKt", "sendNotificationMsgInnerMsg", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", ProfileManager.VERSION);
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_message_inner_message", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.notice.merge.CommentMergeMobStatisticsKt", "com.ss.android.ugc.aweme.notice.merge.CommentMergeMobStatisticsKt", "sendNotificationMsgInnerMsg", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", ProfileManager.VERSION);
    }
}
