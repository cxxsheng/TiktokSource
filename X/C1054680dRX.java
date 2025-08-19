package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054680dRX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_commercial_link_dislike_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobCmtCommercialLinkDislikeToast", "(Ljava/lang/String;)V", "0");
    }

    @JvmStatic
    public static final void LIZJ(C1054720dRb params) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", params.LIZJ);
        eventMapBuilderNewBuilder.appendParamIfNotNull("comment_id", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParamIfNotNull("multi_comment_id", params.LJ);
        if (params.LJII) {
            str = "success";
        } else {
            str = "fail";
        }
        eventMapBuilderNewBuilder.appendParam("result", str);
        Integer num = params.LJIIIIZZ;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("error_code", string);
        eventMapBuilderNewBuilder.appendParamIfNotNull("error_msg", params.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("aweme_type", params.LJI);
        eventMapBuilderNewBuilder.appendParam("type", params.LIZ);
        int i = params.LJFF;
        if (i > 0) {
            eventMapBuilderNewBuilder.appendParam("delete_count", i);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_action_sli", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobCommentActionSli", "(Lcom/ss/android/ugc/aweme/comment/statistics/CommentActionSliMobParams;)V", ProfileManager.VERSION);
    }

    public static void LJIIIZ(C1054690dRY params) {
        int iIsLandscapeStatus;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZ = C1054590dRO.LIZ(params.LIZ, params.LIZIZ);
        eventMapBuilderLIZ.appendParam("parent_comment_id", params.LIZJ);
        eventMapBuilderLIZ.appendParam("if_author_reply", params.LJ ? 1 : 0);
        Integer num = params.LIZLLL;
        if (num != null) {
            eventMapBuilderLIZ.appendParam("xigua_video_source", num);
        }
        VideoCommentPageParam videoCommentPageParam = params.LJIIIZ;
        if (videoCommentPageParam != null) {
            iIsLandscapeStatus = videoCommentPageParam.isLandscapeStatus();
        } else {
            iIsLandscapeStatus = 0;
        }
        eventMapBuilderLIZ.appendParam("is_landscape_status", iIsLandscapeStatus);
        VideoCommentPageParam videoCommentPageParam2 = params.LJIIIZ;
        if (videoCommentPageParam2 != null && videoCommentPageParam2.isLandscapeStatus() == 1) {
            VideoCommentPageParam videoCommentPageParam3 = params.LJIIIZ;
            Intrinsics.checkNotNull(videoCommentPageParam3);
            eventMapBuilderLIZ.appendParam("is_slide_video", videoCommentPageParam3.isLandscapeSlide() ? 1 : 0);
        }
        eventMapBuilderLIZ.appendParam("sort_log_id", params.LJFF);
        eventMapBuilderLIZ.appendParam("one_level_comment_id", params.LIZJ);
        eventMapBuilderLIZ.appendParam("is_high_quality_comment", params.LJI);
        eventMapBuilderLIZ.appendParam("comment_user_id", params.LJII);
        eventMapBuilderLIZ.appendParam("is_author", params.LJIIIIZZ ? 1 : 0);
        eventMapBuilderLIZ.appendParam("expand_page_index", params.LJIIJ);
        eventMapBuilderLIZ.appendParam("expand_default", params.LJIIJJI);
        eventMapBuilderLIZ.appendParamIfNotNull("comment_board_tab_name", params.LJIIL);
        eventMapBuilderLIZ.appendParamIfNotNull("review_id", params.LJIILIIL);
        eventMapBuilderLIZ.appendParamIfNotNull("creative_id", params.LJIILJJIL);
        eventMapBuilderLIZ.appendParam("contain_audio", params.LJIILLIIL);
        eventMapBuilderLIZ.appendParam("sort_tags", params.LJIJ);
        eventMapBuilderLIZ.appendParam("contain_image", params.LJIJI);
        eventMapBuilderLIZ.appendParam("comment_id", params.LJIJJ);
        eventMapBuilderLIZ.appendParam("reply_comment_total", params.LJIL);
        eventMapBuilderLIZ.appendParam("one_level_comment_index", params.LJJ);
        eventMapBuilderLIZ.appendParam("expanded_count", params.LJJI);
        eventMapBuilderLIZ.appendParam("request_offset", params.LJJIFFI);
        eventMapBuilderLIZ.appendParam("is_need_request", params.LJJII);
        eventMapBuilderLIZ.appendParam("is_preload", params.LJJIII);
        eventMapBuilderLIZ.appendParam("preload_type", params.LJJIIJ);
        String str = params.LJJIIJZLJL;
        if (str != null) {
            eventMapBuilderLIZ.appendParam("parent_comment_label_text", str);
            eventMapBuilderLIZ.appendParam("parent_comment_label_type", params.LJJIIZ);
        }
        Boolean bool = params.LJIILL;
        if (bool != null) {
            eventMapBuilderLIZ.appendParam("is_first_comment", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
            InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(currentActivity, params.LIZ, params.LIZIZ);
            c1067490dmC.getClass();
            C1068800doJ.LJFF(eventMapBuilderLIZ, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), CollectionsKt__CollectionsKt.emptyList());
        }
        eventMapBuilderLIZ.appendParam("contain_live_image", params.LJIIZILJ);
        C1053220dPB.LIZ(eventMapBuilderLIZ, params.LJIJJLI, SupportedCmtTrackChainEvents.SHOW_MORE_REPLY);
        ArrayList<ITrackContext> arrayListLJFF = C1053220dPB.LJFF(params.LJIJJLI);
        arrayListLJFF.add(new C1056030dTi(params.LIZ));
        arrayListLJFF.add(new C1054770dRg(params));
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1053230dPC.LIZ("show_more_reply", mapBuilder, arrayListLJFF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJII(C1054700dRZ param) {
        Object obj;
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        String enterFrom;
        String sortLogId;
        String sortTags;
        String firstCmtSendMethod;
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderLIZ = C1054590dRO.LIZ(param.LIZJ, param.LIZIZ);
        eventMapBuilderLIZ.appendParam("comment_id", param.LIZLLL);
        int i = param.LJIIIZ;
        if (i != -1) {
            eventMapBuilderLIZ.appendParam("secondary_position", i);
        }
        String str2 = param.LJIIJJI;
        if (str2 != null) {
            eventMapBuilderLIZ.appendParam("account_type", str2);
        }
        if (C1054590dRO.LJFF(param.LJIILIIL)) {
            eventMapBuilderLIZ.appendParam("is_long_comment", 1);
        }
        eventMapBuilderLIZ.appendParam("aweme_id", param.LIZIZ);
        eventMapBuilderLIZ.appendParam("is_multi_delete", param.LJIILJJIL);
        if (param.LJIILJJIL == 1) {
            eventMapBuilderLIZ.appendParam("multi_delete_cnt", param.LJIILL);
        }
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(param.LJIJI)) {
            eventMapBuilderLIZ.appendParam("trending_cmt_card_level", param.LJIJI);
        }
        Comment comment = param.LJIILIIL;
        int iAreEqual = 0;
        if (comment != null) {
            if (comment.getEmoji() != null) {
                Emoji emoji = comment.getEmoji();
                Intrinsics.checkNotNull(emoji);
                eventMapBuilderLIZ.appendParam("emoji_id", emoji.getId());
                eventMapBuilderLIZ.appendParam("is_contain_emoji", 1);
            } else {
                eventMapBuilderLIZ.appendParam("is_contain_emoji", 0);
            }
            if (comment.getServiceId() == 1201) {
                eventMapBuilderLIZ.appendParamIfNotNull("review_id", String.valueOf(comment.getGroupId()));
            }
            if (param.LJJIFFI == 1 && (firstCmtSendMethod = comment.getFirstCmtSendMethod()) != null) {
                eventMapBuilderLIZ.appendParam("first_cmt_send_method", firstCmtSendMethod);
                eventMapBuilderLIZ.appendParam("zero_cmt_send_text", comment.getText());
            }
        }
        eventMapBuilderLIZ.appendParamIfNotNull("review_id", param.LJJIJ);
        eventMapBuilderLIZ.appendParam("contain_audio", param.LJIJJLI);
        eventMapBuilderLIZ.appendParam("contain_live_image", C1044620dBJ.LJJIJIL(param.LJIILIIL) ? 1 : 0);
        Comment comment2 = param.LJIILIIL;
        if (comment2 != null && comment2.getEmoji() != null && !loaderUtil.isNotNullOrEmpty(comment2.getText()) && comment2.getImageList() == null && comment2.getVideoList() == null) {
            obj = ProfileManager.VERSION;
        } else {
            obj = 0;
        }
        eventMapBuilderLIZ.appendParam("is_pure_sticker", obj);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
            InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(currentActivity, param.LIZJ, param.LIZIZ);
            c1067490dmC.getClass();
            C1068800doJ.LJFF(eventMapBuilderLIZ, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ), CollectionsKt__CollectionsKt.emptyList());
        }
        int i2 = param.LJIL;
        if (i2 >= 0) {
            eventMapBuilderLIZ.appendParam("fans_num", i2);
        }
        int iLIZJ = C1042120d7H.LIZJ(comment);
        if (iLIZJ > 0) {
            eventMapBuilderLIZ.appendParam("timestamp_num", iLIZJ);
        }
        Comment comment3 = param.LJIILIIL;
        if (comment3 != null) {
            iAreEqual = Intrinsics.areEqual(comment3.getHasCreateItem(), Boolean.TRUE);
        }
        String str3 = param.LJJIII;
        if (str3 != null) {
            eventMapBuilderLIZ.appendParam("search_query", str3);
        }
        int i3 = param.LJJIIZ;
        if (i3 != 0) {
            eventMapBuilderLIZ.appendParam("contain_image", i3);
        }
        String str4 = param.LJJIIJ;
        if (str4 != null) {
            eventMapBuilderLIZ.appendParam("filter_choice", str4);
        }
        Integer num = param.LJJIIJZLJL;
        if (num != null) {
            eventMapBuilderLIZ.appendParam("inner_pic_inflow", num.intValue());
        }
        eventMapBuilderLIZ.appendParam("is_author", param.LJIIJ);
        eventMapBuilderLIZ.appendParam("author_id", param.LJ);
        String parentSortTags = null;
        if (comment != null) {
            numValueOf = Integer.valueOf(comment.getAiCloneComment());
        } else {
            numValueOf = null;
        }
        eventMapBuilderLIZ.appendParam("is_ai_comment", numValueOf);
        if (comment != null) {
            numValueOf2 = Integer.valueOf(comment.getReplyAiCloneComment());
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderLIZ.appendParam("is_reply_ai_comment", numValueOf2);
        if (TextUtils.isEmpty(param.LJFF)) {
            str = "";
        } else {
            str = param.LJFF;
        }
        eventMapBuilderLIZ.appendParam("comment_user_id", str);
        eventMapBuilderLIZ.appendParam("enter_method", param.LJJIIZI);
        if (comment != null) {
            enterFrom = comment.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderLIZ.appendParamIfNotNull("parent_enter_from", enterFrom);
        eventMapBuilderLIZ.appendParam("parent_position", param.LJIIIIZZ);
        eventMapBuilderLIZ.appendParam("parent_comment_id", param.LJI);
        eventMapBuilderLIZ.appendParam("comment_category", param.LJII);
        eventMapBuilderLIZ.appendParam("aweme_type", param.LJIILLIIL);
        eventMapBuilderLIZ.appendParam("fans_num_5000", C2241851Ci4.LIZ());
        eventMapBuilderLIZ.appendParam("fast_delete", param.LJIIL);
        Comment comment4 = param.LJIILIIL;
        if (comment4 != null) {
            sortLogId = comment4.getSortLogId();
        } else {
            sortLogId = null;
        }
        eventMapBuilderLIZ.appendParam("sort_log_id", sortLogId);
        eventMapBuilderLIZ.appendParam("one_level_comment_id", param.LJIJJ);
        eventMapBuilderLIZ.appendParamIfNotNull("comment_board_tab_name", param.LJIIZILJ);
        eventMapBuilderLIZ.appendParamIfNotNull("creative_id", param.LJIJ);
        eventMapBuilderLIZ.appendParam("relation_tag", param.LJJ);
        eventMapBuilderLIZ.appendParam("relation_tag_author", param.LJJI);
        eventMapBuilderLIZ.appendParam("is_zero_comment", param.LJJIFFI);
        eventMapBuilderLIZ.appendParam("is_pure_emoji", param.LJJII);
        eventMapBuilderLIZ.appendParam("is_comment_share", iAreEqual);
        Comment comment5 = param.LJIILIIL;
        if (comment5 != null) {
            sortTags = comment5.getSortTags();
        } else {
            sortTags = null;
        }
        eventMapBuilderLIZ.appendParam("sort_tags", sortTags);
        Comment comment6 = param.LJIILIIL;
        if (comment6 != null) {
            parentSortTags = comment6.getParentSortTags();
        }
        eventMapBuilderLIZ.appendParam("parent_sort_tags", parentSortTags);
        C1053220dPB.LIZ(eventMapBuilderLIZ, param.LJJIJIIJI, SupportedCmtTrackChainEvents.DELETE_COMMENT);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        ArrayList<ITrackContext> arrayListLJFF = C1053220dPB.LJFF(param.LJJIJIIJI);
        arrayListLJFF.add(new C1056030dTi(param.LIZJ));
        arrayListLJFF.add(new ITrackContext() { // from class: X.0dRm
        });
        Intrinsics.checkNotNull(mapBuilder);
        C1053230dPC.LIZ("delete_comment", mapBuilder, arrayListLJFF);
    }

    public static void LJIIIIZZ(C1054710dRa param) {
        String enterFrom;
        Integer numValueOf;
        String creativeIdStr;
        Integer numValueOf2;
        Integer numValueOf3;
        String sortTags;
        int i;
        String replyId;
        Integer numIsNoteComment;
        String uid;
        String region;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = param.LIZ;
        CommentRoot<?> commentRoot = param.LIZIZ;
        Comment comment = param.LJFF;
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJIIJ(C1052020dNF.LIZIZ(commentRoot), str));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJII(C1052020dNF.LIZIZ(commentRoot), str));
        eventMapBuilderNewBuilder.appendParam("comment_id", param.LIZJ);
        String parentSortTags = null;
        if (comment != null) {
            enterFrom = comment.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("parent_enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", param.LJ);
        if (commentRoot != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
            numValueOf = Integer.valueOf(awemeLIZIZ.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJ(C1052020dNF.LIZIZ(commentRoot), param.LIZLLL));
        Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot);
        if (awemeLIZIZ2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ2)) != null) {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        eventMapBuilderNewBuilder.appendParam("creative_id", creativeIdStr);
        eventMapBuilderNewBuilder.appendParam("parent_comment_id", C1044620dBJ.LJIJ(comment));
        eventMapBuilderNewBuilder.appendParam("contain_audio", C1044620dBJ.LJ(comment));
        eventMapBuilderNewBuilder.appendParam("contain_image", C1044620dBJ.LIZLLL(comment));
        eventMapBuilderNewBuilder.appendParam("contain_live_image", C1044620dBJ.LJJIJIL(comment) ? 1 : 0);
        if (comment != null) {
            numValueOf2 = Integer.valueOf(comment.getAiCloneComment());
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_ai_comment", numValueOf2);
        if (comment != null) {
            numValueOf3 = Integer.valueOf(comment.getReplyAiCloneComment());
        } else {
            numValueOf3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_reply_ai_comment", numValueOf3);
        if (Intrinsics.areEqual("homepage_country", str) && commentRoot != null && commentRoot.LIZIZ() != null) {
            User userLIZIZ = commentRoot.LIZIZ();
            if (userLIZIZ != null) {
                region = userLIZIZ.getRegion();
            } else {
                region = null;
            }
            eventMapBuilderNewBuilder.appendParam("country_name", region);
        }
        String str2 = param.LJI;
        if (str2 != null && str2.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("panel_type", param.LJI);
        }
        Boolean bool = param.LJIIIZ;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            eventMapBuilderNewBuilder.appendParam("is_pic_inflow", ProfileManager.VERSION);
            String strLIZ = C1048720dHv.LIZ();
            if (strLIZ != null) {
                eventMapBuilderNewBuilder.appendParam("inflow_icon_position", strLIZ);
            }
        }
        if (Intrinsics.areEqual(param.LJIIJ, bool2)) {
            eventMapBuilderNewBuilder.appendParam("inner_pic_inflow", ProfileManager.VERSION);
        }
        if (comment != null) {
            if (comment.getUser() != null) {
                eventMapBuilderNewBuilder.appendParam("comment_category", C1044620dBJ.LJIIJ(comment));
                User user = comment.getUser();
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilderNewBuilder.appendParam("comment_user_id", uid);
            }
            if (comment.isNoteComment() != null && (numIsNoteComment = comment.isNoteComment()) != null && numIsNoteComment.intValue() == 1) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_for_long_note", i);
            if (!TextUtils.isEmpty(comment.getSortLogId())) {
                eventMapBuilderNewBuilder.appendParam("sort_log_id", comment.getSortLogId());
            }
            if (Intrinsics.areEqual(C1044620dBJ.LJIIIZ(comment), "original")) {
                replyId = comment.getCid();
            } else {
                replyId = comment.getReplyId();
            }
            eventMapBuilderNewBuilder.appendParam("one_level_comment_id", replyId);
        }
        Map<String, String> map = param.LJIILJJIL;
        if (map != null && !map.isEmpty()) {
            eventMapBuilderNewBuilder.appendParam(param.LJIILJJIL);
        }
        if (Intrinsics.areEqual(param.LJIIIZ, bool2)) {
            eventMapBuilderNewBuilder.appendParam("is_pic_inflow", ProfileManager.VERSION);
        }
        if (comment != null) {
            eventMapBuilderNewBuilder.appendParam("is_high_quality_comment", C1044620dBJ.LJIILIIL(comment));
            eventMapBuilderNewBuilder.appendParam("is_first_comment", comment.isVisitorFirstCmt() ? 1 : 0);
        }
        Integer num = param.LJII;
        if (num != null && num.intValue() >= 1) {
            eventMapBuilderNewBuilder.appendParam("multi_comment_cnt", param.LJII);
            eventMapBuilderNewBuilder.appendParam("fans_num", param.LJIIIIZZ);
        }
        String str3 = param.LJIIL;
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParamIfNotNull("filter_choice", str3);
        }
        if (StringUtilsKt.isNonNullOrEmpty(param.LJIIJJI)) {
            eventMapBuilderNewBuilder.appendParamIfNotNull("search_query", param.LJIIJJI);
        }
        if (comment != null) {
            sortTags = comment.getSortTags();
        } else {
            sortTags = null;
        }
        eventMapBuilderNewBuilder.appendParam("sort_tags", sortTags);
        if (comment != null) {
            parentSortTags = comment.getParentSortTags();
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("parent_sort_tags", parentSortTags);
        ArrayList<ITrackContext> arrayListLJFF = C1053220dPB.LJFF(param.LJIILIIL);
        arrayListLJFF.add(new C1056030dTi(param.LIZ));
        arrayListLJFF.add(new C1054750dRe(param.LJFF, param.LIZIZ));
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1053220dPB.LIZJ(eventMapBuilderNewBuilder, param.LJIILIIL, SupportedCmtTrackChainEvents.REPORT_COMMENT);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1053230dPC.LIZ("report_comment", mapBuilder, arrayListLJFF);
    }

    public static void LJFF(CommentRoot commentRoot, String str) {
        String str2;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String uid = null;
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("post_comment_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobPostCommentShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;)V", "0");
    }

    public static void LJI(Comment comment, CommentRoot commentRoot, String str) {
        String uid;
        String cid;
        String str2;
        Integer numValueOf;
        User user;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String uid2 = null;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        if (comment != null) {
            numValueOf = Integer.valueOf(C1044620dBJ.LJJIFFI(comment));
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_cmt_author", numValueOf);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (comment != null && (user = comment.getUser()) != null) {
            uid2 = user.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("comment_user_id", uid2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_timestamp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobTimeCommentSpanClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
    }

    @JvmStatic
    public static final void LIZLLL(CommentRoot<?> commentRoot, String str, String str2, String str3) {
        String str4;
        User userLIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String uid = null;
        if (commentRoot != null) {
            str4 = commentRoot.LIZ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        if (commentRoot != null) {
            commentRoot.LIZIZ();
        }
        eventMapBuilderNewBuilder.appendParam("is_author", C1044620dBJ.LJIILJJIL(commentRoot));
        eventMapBuilderNewBuilder.appendParam("notification_type", str2);
        eventMapBuilderNewBuilder.appendParam("target", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_notification_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobCommentNotificationClick", "(Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJ(Aweme aweme, String str, String str2, String str3, String str4, Long l, InterfaceC1051350dMA interfaceC1051350dMA) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
        eventMapBuilderNewBuilder.appendParam("is_author", C16EO.LJIILL(aweme));
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        eventMapBuilderNewBuilder.appendParam("action_method", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("button_type", str4);
        if (l != null) {
            eventMapBuilderNewBuilder.appendParam("full_page_panel_duration", l.longValue());
        }
        ArrayList<ITrackContext> arrayListLJFF = C1053220dPB.LJFF(interfaceC1051350dMA);
        arrayListLJFF.add(new C1056030dTi(str));
        arrayListLJFF.add(new ITrackContext() { // from class: X.0dRj
        });
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1053220dPB.LIZ(eventMapBuilderNewBuilder, interfaceC1051350dMA, SupportedCmtTrackChainEvents.CHANGE_COMMENT_PANEL);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1053230dPC.LIZ("change_comment_panel", mapBuilder, arrayListLJFF);
    }

    @JvmStatic
    public static final void LIZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", str3);
        eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(str3) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("action_type", str4);
        eventMapBuilderNewBuilder.appendParam("msg_type", str5);
        eventMapBuilderNewBuilder.appendParam("toast_type", str6);
        eventMapBuilderNewBuilder.appendParam("warning_type", str7);
        eventMapBuilderNewBuilder.appendParam("warning_text", str8);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_board_warning_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobCmtBoardWarningToast", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
