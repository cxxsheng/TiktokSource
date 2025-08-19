package X;

import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentOptForCommentTrack;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "")
/* renamed from: X.0dee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062810dee {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZIZ(Comment comment) {
        if (comment == null) {
            return "original";
        }
        if (comment.getCommentType() == 0) {
            return "reply";
        }
        String replyId = comment.getReplyId();
        if (TextUtils.isEmpty(replyId) || TextUtils.equals(replyId, "0")) {
            return "reply";
        }
        return "reply_to_reply";
    }

    public static void LJI(String str) {
        if (!TextUtils.isEmpty(str)) {
            ArrayList arrayList = (ArrayList) C1062960det.LIZ;
            if (!arrayList.isEmpty()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "comment_user");
                eventMapBuilderNewBuilder.appendParam("search_id", str);
                eventMapBuilderNewBuilder.appendParam("user_list", arrayList.toString());
                eventMapBuilderNewBuilder.appendParam("token_type", "person");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendSearchUserShow", "(Ljava/lang/String;)V", "0");
            }
        }
        ((ArrayList) C1062960det.LIZ).clear();
    }

    public static void LJII(C1062850dei params) {
        String str;
        User userLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        C1918430zug c1918430zug = params.LJIIJJI;
        if (c1918430zug != null && !TextUtils.isEmpty(c1918430zug.LJIILL())) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", params.LJIIIIZZ);
            eventMapBuilderNewBuilder.appendParam("show_type", params.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("impr_id", params.LJ);
            CommentRoot<?> commentRoot = params.LIZJ;
            String uid = null;
            if (commentRoot != null) {
                str = commentRoot.LIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            CommentRoot<?> commentRoot2 = params.LIZJ;
            if (commentRoot2 != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            eventMapBuilderNewBuilder.appendParam("to_user_id", params.LJIIJJI.LJIILL());
            eventMapBuilderNewBuilder.appendParam("search_keyword", params.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("relation_tag", params.LJIIJJI.LJI());
            eventMapBuilderNewBuilder.appendParam("impr_position", params.LJFF);
            eventMapBuilderNewBuilder.appendParam("enter_method", params.LIZ);
            int i = params.LJII;
            if (i == 1) {
                eventMapBuilderNewBuilder.appendParam("is_fullpage", i);
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, params.LJIIIZ, SupportedCmtTrackChainEvents.COMMENT_AT_SHOW);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_at_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendSearchUserShowPage", "(Lcom/ss/android/ugc/aweme/comment/statistics/SearchUserShowPageMobParams;)V", "0");
        }
    }

    public static EventMapBuilder LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str2);
        if (awemeById != null) {
            eventMapBuilderNewBuilder.appendParam("author_id", awemeById.getAuthorUid());
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    @JvmStatic
    public static final String LIZJ(Comment comment, boolean z) {
        String replyId;
        if (z) {
            return "original";
        }
        String replyId2 = null;
        if (comment != null && (replyId = comment.getReplyId()) != null && replyId.length() != 0) {
            if (comment != null) {
                replyId2 = comment.getReplyId();
            }
            if (!Intrinsics.areEqual(replyId2, "0")) {
                return "reply_to_reply";
            }
            return "reply";
        }
        return "reply";
    }

    public static void LJFF(SugMonitorBean sugMonitorBean, C1055690dTA c1055690dTA) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("words_source", "mention_sug");
        eventMapBuilderNewBuilder.appendParam("search_position", UGCMonitor.EVENT_COMMENT);
        eventMapBuilderNewBuilder.appendParam("impr_id", sugMonitorBean.getImprId());
        eventMapBuilderNewBuilder.appendParam("query_id", sugMonitorBean.getQueryId());
        eventMapBuilderNewBuilder.appendParam("raw_query", sugMonitorBean.getRawQuery());
        eventMapBuilderNewBuilder.appendParam("sug_session_id", sugMonitorBean.getSugSessionId());
        eventMapBuilderNewBuilder.appendParam("group_id", sugMonitorBean.getGroupId());
        eventMapBuilderNewBuilder.appendParam("words_content", sugMonitorBean.getWordContent());
        eventMapBuilderNewBuilder.appendParam("words_position", sugMonitorBean.getWordPosition());
        if (CommentOptForCommentTrack.LIZ()) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, c1055690dTA, SupportedCmtTrackChainEvents.TRENDING_WORDS_SHOW);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendSearchTrendingWordsShow", "(Lcom/ss/android/ugc/aweme/friends/model/SugMonitorBean;Lcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", "0");
    }

    public static void LIZLLL(final Comment comment, final String str, final String str2, final String str3) {
        Task.call(new Callable() { // from class: X.0d7r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String cid;
                String sortTags;
                String str4 = str;
                String str5 = str2;
                String str6 = str3;
                Comment comment2 = comment;
                EventMapBuilder eventMapBuilderLIZ = C1062810dee.LIZ(str4, str5);
                eventMapBuilderLIZ.appendParam("enter_from", str4);
                eventMapBuilderLIZ.appendParam("group_id", str5);
                eventMapBuilderLIZ.appendParam("author_id", str6);
                if (comment2 != null) {
                    cid = comment2.getCid();
                } else {
                    cid = null;
                }
                eventMapBuilderLIZ.appendParam("comment_id", cid);
                if (comment2 != null) {
                    sortTags = comment2.getSortTags();
                } else {
                    sortTags = null;
                }
                eventMapBuilderLIZ.appendParam("sort_tags", sortTags);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("creator_like_comment_show", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendCreatorLikeCommentShowEventInternal", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }

    public static void LJ(String str, String str2, String str3, boolean z, boolean z2, Integer num, int i, InterfaceC1051350dMA interfaceC1051350dMA) {
        String str4;
        EventMapBuilder eventMapBuilderLIZ = LIZ(str, str2);
        eventMapBuilderLIZ.appendParam("parent_comment_id", str3);
        eventMapBuilderLIZ.appendParam("if_author_reply", z2 ? 1 : 0);
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderLIZ.appendParam("is_bottom", str4);
        eventMapBuilderLIZ.appendParam("contain_audio", num);
        eventMapBuilderLIZ.appendParam("contain_live_image", i);
        C1053220dPB.LIZ(eventMapBuilderLIZ, interfaceC1051350dMA, SupportedCmtTrackChainEvents.HIDE_ALL_REPLY);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hide_all_reply", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendHideAllReplyEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;ILcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", "0");
    }
}
