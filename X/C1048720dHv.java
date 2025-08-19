package X;

import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048720dHv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        if (C1038580d1Z.LIZIZ()) {
            return "bottom";
        }
        return null;
    }

    public static void LIZIZ(final FragmentActivity activity, final Fragment fragment, final Comment comment, final Aweme aweme, final String enterFrom, final int i, BravoCommengLongPanelConfig bravoCommengLongPanelConfig, int i2, int i3) {
        Comment commentM814clone;
        CommentRoot<?> commentRootLIZ;
        String aid;
        String strLIZIZ;
        String authorUid;
        String str;
        int awemeType;
        final int i4 = i2;
        BravoCommengLongPanelConfig bravoCommengLongPanelConfig2 = bravoCommengLongPanelConfig;
        String uid = null;
        if ((i3 & 128) != 0) {
            bravoCommengLongPanelConfig2 = null;
        }
        int i5 = 0;
        if ((i3 & 256) != 0) {
            i4 = 0;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            if (comment != null && (commentM814clone = comment.m814clone()) != null) {
                commentM814clone.setCommentViewHolderParam(comment.getCommentViewHolderParam());
                if (aweme != null) {
                    commentRootLIZ = C1050820dLJ.LIZ(aweme);
                } else {
                    commentRootLIZ = null;
                }
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, enterFrom, i, CommentListScene.UNKNOWN);
                videoCommentPageParam.setMobExtra("is_pic_inflow", 1);
                videoCommentPageParam.setExtra("is_pic_inflow", 1);
                String strLIZ = LIZ();
                if (strLIZ != null) {
                    videoCommentPageParam.setExtra("inflow_icon_position", strLIZ);
                    videoCommentPageParam.setMobExtra("inflow_icon_position", strLIZ);
                }
                videoCommentPageParam.setInFlow(true);
                videoCommentPageParam.setLongPressItemGroupStrategy("IN_FLOW");
                videoCommentPageParam.setInFlowExposedShare(true);
                videoCommentPageParam.setBravoLongPanelConfig(bravoCommengLongPanelConfig2);
                CommentService.LIZ.getClass();
                CommentServiceImpl.LLLL().LLFFF(activity, fragment, commentM814clone, commentRootLIZ, videoCommentPageParam, i4);
                if (commentRootLIZ != null) {
                    String cid = commentM814clone.getCid();
                    String strLJIIIIZZ = C1044620dBJ.LJIIIIZZ(commentM814clone);
                    User user = commentM814clone.getUser();
                    if (user != null) {
                        strLIZIZ = C1035290cwG.LIZIZ(user);
                    } else {
                        strLIZIZ = null;
                    }
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    boolean zEquals = TextUtils.equals(authorUid, AccountProxyService.userService().getCurUserId());
                    boolean zEquals2 = TextUtils.equals(AccountProxyService.userService().getCurUserId(), C1044620dBJ.LJIIIIZZ(commentM814clone));
                    if (commentM814clone.getCommentType() != 304 && commentM814clone.getCommentType() != 305 && commentM814clone.getCommentType() != 306) {
                        str = null;
                    } else {
                        str = "comment_tree";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                    eventMapBuilderNewBuilder.appendParam("group_id", commentRootLIZ.LIZ);
                    User userLIZIZ = commentRootLIZ.LIZIZ();
                    if (userLIZIZ != null) {
                        uid = userLIZIZ.getUid();
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", uid);
                    eventMapBuilderNewBuilder.appendParam("comment_id", cid);
                    if (aweme != null) {
                        awemeType = aweme.getAwemeType();
                    } else {
                        awemeType = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
                    eventMapBuilderNewBuilder.appendParam("is_author", zEquals ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("is_pic_inflow", 1);
                    eventMapBuilderNewBuilder.appendParam("comment_user_id", strLJIIIIZZ);
                    eventMapBuilderNewBuilder.appendParam("is_comment_author", zEquals2 ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("comment_relation_tag", strLIZIZ);
                    eventMapBuilderNewBuilder.appendParam("panel_type", str);
                    eventMapBuilderNewBuilder.appendParam("is_high_quality_comment", C1044620dBJ.LJIILIIL(commentM814clone));
                    eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
                    if (commentM814clone.isVisitorFirstCmt()) {
                        i5 = 1;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_first_comment", i5);
                    String strLIZ2 = LIZ();
                    if (strLIZ2 != null) {
                        eventMapBuilderNewBuilder.appendParam("inflow_icon_position", strLIZ2);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("tap_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.commentfeed.CommentFeedLongClickShareUtils", "com.ss.android.ugc.aweme.comment.commentfeed.CommentFeedLongClickShareUtils", "mobMenuShowInnerStream", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;)V", ProfileManager.VERSION);
                    return;
                }
                return;
            }
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cyZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1048720dHv.LIZIZ(activity, fragment, comment, aweme, enterFrom, i, null, i4, 192);
            }
        });
    }
}
