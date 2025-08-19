package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentOptForCommentTrack;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowPassDiffService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048920dIF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIIZ(Map eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("translate_comment", (Map<String, String>) eventMap, "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobTranslate", "(Ljava/util/Map;)V", "0");
    }

    @JvmStatic
    public static final void LIZJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("label_tag", "identity_tag");
        eventMapBuilderNewBuilder.appendParam("enter_from", UGCMonitor.EVENT_COMMENT);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("label_type", "friend");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_label", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobCommentFollowedLabel", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("label_tag", "relation_tag");
        eventMapBuilderNewBuilder.appendParam("enter_from", UGCMonitor.EVENT_COMMENT);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_label", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobCommentRelationLabel", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJIILIIL(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", UGCMonitor.EVENT_COMMENT);
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("label_tag", "identity_tag");
        eventMapBuilderNewBuilder.appendParam("label_type", "fans");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_label", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "sendLabelTextEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZLLL(C1048930dIG params) {
        String uid;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJII == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hyperlink_type", params.LIZ);
        eventMapBuilderNewBuilder.appendParam("hyperlink_sub_type", params.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", params.LJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LJI);
        eventMapBuilderNewBuilder.appendParam("author_id", params.LJFF);
        eventMapBuilderNewBuilder.appendParam("hyper_content", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("comment_id", params.LJII.getCid());
        User user = params.LJII.getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJJIFFI(params.LJII));
        eventMapBuilderNewBuilder.appendParam("hyper_link", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam("comment_category", C1044620dBJ.LJIIJ(params.LJII));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_hyperlink_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobCommentHyperLinkClick", "(Lcom/ss/android/ugc/aweme/comment/statistics/HyperLinkMobParams;)V", "0");
    }

    public static void LJIIJ(String actionType, String language) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(language, "language");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("language", language);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("translate_bubble", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobTranslatePop", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(VideoCommentPageParam videoCommentPageParam, String eventType, int i) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (i > 0) {
            eventMapBuilderNewBuilder.appendParam("comment_cnt", i);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_login_guide_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobCommentLoginButton", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Ljava/lang/String;I)V", "0");
    }

    @JvmStatic
    public static final void LJIIJJI(String str, String str2, String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("state", state);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_list_state_when_sending", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "sendCommentListState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(Comment comment, Aweme aweme, String str) {
        String cid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
        eventMapBuilderNewBuilder.appendParam("comment_category", C1044620dBJ.LJIIJ(comment));
        eventMapBuilderNewBuilder.appendParam("interact_type", str);
        eventMapBuilderNewBuilder.appendParam("is_pic_inflow", ProfileManager.VERSION);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_feed_title_interact", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobCommentFeedContentInteract", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJII(String str, String str2, String str3, Map<String, ? extends Object> map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("comment_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_full_screen", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobExitCleanMode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZ(CommentRoot commentRoot, String str, Comment comment, InterfaceC1051350dMA interfaceC1051350dMA) {
        String str2;
        String uid;
        String str3;
        User userLIZIZ;
        String uid2;
        if (comment == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str4 = "";
        if (commentRoot == null || (str2 = commentRoot.LIZ) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null && (uid2 = userLIZIZ.getUid()) != null) {
            str4 = uid2;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str4);
        User user = comment.getUser();
        Object objValueOf = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
        eventMapBuilderNewBuilder.appendParam("comment_category", C1044620dBJ.LJIIJ(comment));
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        eventMapBuilderNewBuilder.appendParam("is_waterfall_detail", FamiliarStoryFlowPassDiffService.INSTANCE.storyFlowDetailPageMob(null, Boolean.FALSE));
        eventMapBuilderNewBuilder.appendParam("contain_live_image", C1044620dBJ.LJJIJIL(comment) ? 1 : 0);
        if (C1044620dBJ.LJJJJ(comment)) {
            str3 = LiveAudienceAvatarConfig.DEFAULT;
        } else if (C1044620dBJ.LJJIII(comment)) {
            str3 = "camera_image";
        } else if (C1044620dBJ.LJJIIJZLJL(comment)) {
            str3 = "camera_video";
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("pic_type", str3);
        List<CommentImageStruct> imageList = comment.getImageList();
        if (imageList == null || imageList.size() != 0) {
            List<CommentImageStruct> imageList2 = comment.getImageList();
            if (imageList2 != null) {
                objValueOf = Integer.valueOf(imageList2.size());
            }
            eventMapBuilderNewBuilder.appendParam("pic_num", objValueOf);
        }
        if (CommentOptForCommentTrack.LIZ()) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, interfaceC1051350dMA, SupportedCmtTrackChainEvents.CLICK_PIC_COMMENT);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_pic_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobClickCommentImage", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", ProfileManager.VERSION);
    }

    public static void LJIIL(String str, CommentRoot commentRoot, String str2, String str3, FeedLiveShareParams feedLiveShareParams, CommentMobParameters commentMobParameters) {
        int awemeType;
        boolean z;
        String strLJIILIIL;
        String strLJIILJJIL;
        int i;
        String str4;
        String region;
        Aweme awemeLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
            awemeType = awemeLIZIZ.getAwemeType();
        } else {
            awemeType = -2;
        }
        boolean z2 = true;
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJIIJ(C1052020dNF.LIZIZ(commentRoot), str));
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJ(C1052020dNF.LIZIZ(commentRoot), str3));
        } else {
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
        }
        InterfaceC1051350dMA commentTrackNode = null;
        if (commentRoot != null) {
            strLJIILIIL = C1052020dNF.LJIILIIL(commentRoot);
        } else {
            strLJIILIIL = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_detail_page_trending_topic", strLJIILIIL);
        if (commentMobParameters != null) {
            Integer hasImageChallengeHint = commentMobParameters.getHasImageChallengeHint();
            if (hasImageChallengeHint != null) {
                eventMapBuilderNewBuilder.appendParam("pic_challenge_text_show", String.valueOf(hasImageChallengeHint.intValue()));
            }
            String picChallengeEnterMethod = commentMobParameters.getPicChallengeEnterMethod();
            if (picChallengeEnterMethod != null) {
                eventMapBuilderNewBuilder.appendParam("pic_challenge_enter_method", picChallengeEnterMethod);
            }
        }
        eventMapBuilderNewBuilder.appendParam("comment_category", str2);
        if (commentRoot != null && commentRoot.LIZIZ() != null) {
            strLJIILJJIL = C1044620dBJ.LJIILJJIL(commentRoot);
        } else {
            strLJIILJJIL = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_author", strLJIILJJIL);
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        if (Intrinsics.areEqual("homepage_country", str) && commentRoot != null && commentRoot.LIZIZ() != null) {
            User userLIZIZ = commentRoot.LIZIZ();
            if (userLIZIZ != null) {
                region = userLIZIZ.getRegion();
            } else {
                region = null;
            }
            eventMapBuilderNewBuilder.appendParam("country_name", region);
        }
        if (C1052020dNF.LJFF(commentRoot) == 0) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_zero_comment", i);
        if (commentMobParameters != null) {
            if (!TextUtils.isEmpty(commentMobParameters.getClickType())) {
                eventMapBuilderNewBuilder.appendParam("enter_method", commentMobParameters.getClickType());
            }
            eventMapBuilderNewBuilder.appendParam("is_quick_comment_method", "0");
            if (commentMobParameters.isQuickCommentMethod() != null) {
                eventMapBuilderNewBuilder.appendParam("is_quick_comment_method", commentMobParameters.isQuickCommentMethod());
            }
            if (!TextUtils.isEmpty(commentMobParameters.getCommentCategory())) {
                eventMapBuilderNewBuilder.appendParam("comment_category", commentMobParameters.getCommentCategory());
            }
            if (!TextUtils.isEmpty(commentMobParameters.getRelationTag())) {
                eventMapBuilderNewBuilder.appendParam("relation_tag", commentMobParameters.getRelationTag());
            }
            if (!TextUtils.isEmpty(commentMobParameters.getRelationTagReply())) {
                eventMapBuilderNewBuilder.appendParam("relation_tag_reply", commentMobParameters.getRelationTagReply());
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, commentMobParameters.getCommentTrackNode(), SupportedCmtTrackChainEvents.ENTER_TEXT);
        }
        if (feedLiveShareParams != null) {
            if (!TextUtils.isEmpty(feedLiveShareParams.getWatchType())) {
                eventMapBuilderNewBuilder.appendParam("watch_type", feedLiveShareParams.getWatchType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getRoomId())) {
                eventMapBuilderNewBuilder.appendParam("co_play_room_id", feedLiveShareParams.getRoomId());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getAnchorId())) {
                eventMapBuilderNewBuilder.appendParam("co_play_anchor_id", feedLiveShareParams.getAnchorId());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getPrivacyStatus())) {
                eventMapBuilderNewBuilder.appendParam("co_play_privacy_status", feedLiveShareParams.getPrivacyStatus());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayUserType())) {
                eventMapBuilderNewBuilder.appendParam("co_play_user_type", feedLiveShareParams.getCoPlayUserType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayBelongUserType())) {
                eventMapBuilderNewBuilder.appendParam("co_play_belong_user_type", feedLiveShareParams.getCoPlayBelongUserType());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayOperateUser())) {
                eventMapBuilderNewBuilder.appendParam("co_play_operate_user", feedLiveShareParams.getCoPlayOperateUser());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getTabName())) {
                eventMapBuilderNewBuilder.appendParam("tab_name", feedLiveShareParams.getTabName());
            }
            if (!TextUtils.isEmpty(feedLiveShareParams.getEnterFrom())) {
                eventMapBuilderNewBuilder.appendParam("enter_from", feedLiveShareParams.getEnterFrom());
            }
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (commentRoot != null) {
                str4 = commentRoot.LIZ;
            } else {
                str4 = null;
            }
            InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(currentActivity, str, str4);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            InterfaceC1067480dmB.h1.getClass();
            C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), CollectionsKt__CollectionsKt.emptyList());
        }
        if (commentRoot == null || !C1052020dNF.LJIILJJIL(commentRoot)) {
            z2 = false;
        }
        if (z2) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1028470clG.LIZ(eventMapBuilderNewBuilder, C1052020dNF.LIZIZ(commentRoot), "enter_text", str, false);
        }
        if (commentMobParameters != null) {
            commentTrackNode = commentMobParameters.getCommentTrackNode();
        }
        ArrayList<ITrackContext> arrayListLJFF = C1053220dPB.LJFF(commentTrackNode);
        arrayListLJFF.add(new C1056030dTi(str));
        arrayListLJFF.add(new C1048940dIH(commentRoot, commentMobParameters));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1053230dPC.LIZ("enter_text", mapBuilder, arrayListLJFF);
    }

    public static void LJ(String str, String str2, String str3, String str4, String str5, String str6, Comment comment) {
        String uid;
        if (comment == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hyperlink_type", str);
        eventMapBuilderNewBuilder.appendParam("hyperlink_sub_type", str2);
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        eventMapBuilderNewBuilder.appendParam("enter_from", str6);
        eventMapBuilderNewBuilder.appendParam("author_id", str5);
        eventMapBuilderNewBuilder.appendParam("hyper_content", str3);
        eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
        User user = comment.getUser();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJJIFFI(comment));
        eventMapBuilderNewBuilder.appendParam("comment_category", C1044620dBJ.LJIIJ(comment));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_hyperlink_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobCommentHyperLinkShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
    }

    @JvmStatic
    public static final void LJIIIIZZ(Aweme aweme, Comment comment, String str, String str2, String str3, String str4, Map<String, ? extends Object> map) {
        String cid;
        boolean z;
        String str5;
        User user;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String uid = null;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
        if (comment != null && (user = comment.getUser()) != null) {
            uid = user.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("comment_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("is_author", C16EO.LJIILL(aweme));
        eventMapBuilderNewBuilder.appendParam("comment_category", C1044620dBJ.LJIIJ(comment));
        eventMapBuilderNewBuilder.appendParam("pinch_type", str2);
        if (comment != null && C1044620dBJ.LJJIJIIJI(comment)) {
            z = true;
        } else {
            z = false;
        }
        String str6 = ProfileManager.VERSION;
        if (!z) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("contain_image", str5);
        if (comment == null || !C1044620dBJ.LJJJJL(comment)) {
            str6 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("contain_video", str6);
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        eventMapBuilderNewBuilder.appendParam("page_id", str4);
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pinch_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobPinchComment", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }
}
