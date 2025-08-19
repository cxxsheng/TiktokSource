package X;

import Y.AObjectS743S0100000_24;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.search.DownGradeSearchService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074260dx7 {
    public static int LJFF(Aweme aweme) {
        if (aweme == null) {
            return -1;
        }
        if (aweme.getAwemeType() == 13 && (aweme = aweme.getForwardItem()) == null) {
            return -1;
        }
        if (aweme.getAwemeType() == 2) {
            return 1;
        }
        return 0;
    }

    public static void LIZIZ(Aweme aweme, String str) {
        if (aweme == null) {
            return;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("enter_type", "normal_way");
        eventJsonBuilderNewBuilder.addValuePair("enter_from", str);
        eventJsonBuilderNewBuilder.addValuePair("group_id", aweme.getAid());
        eventJsonBuilderNewBuilder.addValuePair("compilation_id", C16EO.LJIJI(aweme));
        eventJsonBuilderNewBuilder.addValuePair("is_photo", Integer.valueOf(LJFF(aweme)));
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
        InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
        c1093580eSH.LJFF().LIZJ();
        interfaceC1067380dm1LJFF.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("enter_detail");
        mobClickObtain.setLabelName("personal_homepage");
        mobClickObtain.setValue(aweme.getAuthorUid());
        mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_type", "normal_way");
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("to_user_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("compilation_id", C16EO.LJIJI(aweme));
        eventMapBuilderNewBuilder.appendParam(c1093580eSH.LJFF().LJIIJ(aweme, str));
        InterfaceC1067380dm1 interfaceC1067380dm1LJFF2 = c1093580eSH.LJFF();
        c1093580eSH.LJFF().LIZJ();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) interfaceC1067380dm1LJFF2.LJ(aweme, "list"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail_backup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendFeedCellEnterDetailEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LJ(Aweme aweme, String str, HashMap map) {
        if (aweme == null) {
            return;
        }
        User author = aweme.getAuthor();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        String str2 = "";
        if (author != null) {
            str2 = author.getFollowStatus() + "";
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", str2);
        eventMapBuilderNewBuilder.appendParam("is_friend_watching", C2253641D2p.LIZIZ.LJJZ(aweme));
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        InterfaceC1067480dmB.h1.getClass();
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1067490dmC.LIZJ(null), CollectionsKt__CollectionsKt.emptyList());
        SchoolService schoolService = SchoolService.INSTANCE;
        C2025607pr c2025607pr = new C2025607pr();
        c2025607pr.LIZ = str;
        schoolService.LJ(aweme, new C2025707ps(c2025607pr), new AObjectS743S0100000_24(eventMapBuilderNewBuilder, 1));
        String eventKey = DiggNotCheckLoginExperiment.LIZIZ();
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        C1028470clG.LIZ(eventMapBuilderNewBuilder, aweme, eventKey, str, true);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(DiggNotCheckLoginExperiment.LIZIZ(), C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendUnLikeEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ILcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Ljava/util/HashMap;)V", ProfileManager.VERSION);
    }

    public static void LIZJ(int i, Aweme aweme, String str, String str2, String str3) {
        String str4;
        String str5;
        if (aweme == null) {
            return;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("group_id", aweme.getAid());
        eventJsonBuilderNewBuilder.addValuePair("compilation_id", C16EO.LJIJI(aweme));
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str3);
        c1093580eSH.LJFF().LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
        if (TextUtils.equals(str3, "rec_follow")) {
            eventJsonBuilderNewBuilder.addValuePair("content_source", "content_card");
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName(str2);
        mobClickObtain.setLabelName(str3);
        mobClickObtain.setValue(str);
        mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        eventMapBuilderNewBuilder.appendParam("relation_tag", i);
        eventMapBuilderNewBuilder.appendParam("compilation_id", C16EO.LJIJI(aweme));
        if (TextUtils.equals(str2, "head")) {
            str4 = "click_head";
        } else {
            str4 = "click_name";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str4);
        eventMapBuilderNewBuilder.appendParam(c1093580eSH.LJFF().LJIIJ(aweme, str3));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJ(aweme, "list"));
        eventMapBuilderNewBuilder.appendStagingFlag();
        if (TextUtils.equals(str3, "rec_follow")) {
            eventMapBuilderNewBuilder.appendParam("content_source", "content_card");
        }
        if (C16EO.LJJIL(str3)) {
            if (C10W6.LJIIL(aweme)) {
                str5 = "follow";
            } else {
                str5 = "unfollow";
            }
            eventMapBuilderNewBuilder.appendParam("relation_type", str5);
            eventMapBuilderNewBuilder.appendParam("video_type", C16EO.LJIIL(aweme));
            eventMapBuilderNewBuilder.appendParam("rec_uid", C16EO.LJIIJJI(aweme));
        }
        if (C16EO.LJJJJIZL(str3)) {
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendFeedCellEnterDetailEventForRec", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendFeedCellEnterDetailEventForRec", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
        }
    }

    public static void LIZ(Aweme aweme, Comment comment, String str, int i, HashMap map) {
        String cid;
        User user;
        int labelType;
        String uid;
        String str2;
        String enterFrom;
        String str3;
        String str4;
        String json = "";
        if (comment == null) {
            cid = "";
            user = null;
            labelType = -1;
        } else {
            cid = comment.getCid();
            user = comment.getUser();
            labelType = comment.getLabelType();
        }
        if (user == null) {
            uid = "";
        } else {
            uid = user.getUid();
        }
        Integer numValueOf = Integer.valueOf(C1044620dBJ.LJ(comment));
        if (TextUtils.equals("poi_page", str)) {
            HashMap map2 = new HashMap();
            map2.put("enter_from", str);
            map2.put("group_id", aweme.getAid());
            map2.put("comment_id", cid);
            if (i < 0) {
                str4 = "";
            } else {
                str4 = i + "";
            }
            map2.put("position", str4);
            map2.put("parent_comment_id", C1044620dBJ.LJIJ(comment));
            if (user != null) {
                json = user.getFollowStatus() + "";
            }
            map2.put("relation_tag", json);
            map2.put("is_author", C16EO.LJIILL(aweme));
            map2.put("contain_audio", numValueOf.toString());
            if (map != null) {
                for (Object obj : map.keySet()) {
                    map2.put(obj, String.valueOf(map.get(obj)));
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(DiggNotCheckLoginExperiment.LIZ(), map2, "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendCommentLikeEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;ILcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Ljava/util/HashMap;)V", ProfileManager.VERSION);
            return;
        }
        if (1 == labelType) {
            str2 = "author";
        } else if (2 == labelType) {
            str2 = "following";
        } else {
            str2 = "common";
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("attribute", str2);
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName(DiggNotCheckLoginExperiment.LIZ());
        mobClickObtain.setLabelName(str);
        mobClickObtain.setValue(cid);
        mobClickObtain.setExtValueString(uid);
        mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("comment_id", cid);
        if (comment != null) {
            enterFrom = comment.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("parent_enter_from", enterFrom);
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJIIJ(aweme, str));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJ(aweme, "list"));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1093580eSH.LJFF().LJ(aweme, "list"));
        if (user == null) {
            str3 = "";
        } else {
            str3 = user.getFollowStatus() + "";
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", str3);
        eventMapBuilderNewBuilder.appendParam("is_high_quality_comment", C1044620dBJ.LJIILIIL(comment));
        eventMapBuilderNewBuilder.appendParam("parent_comment_id", C1044620dBJ.LJIJ(comment));
        eventMapBuilderNewBuilder.appendParam("is_author", C16EO.LJIILL(aweme));
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("contain_audio", numValueOf);
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, null, CollectionsKt__CollectionsKt.emptyList());
        if (map != null) {
            for (String str5 : map.keySet()) {
                eventMapBuilderNewBuilder.appendParam(str5, map.get(str5));
            }
        }
        if (TextUtils.equals("general_search", str) || TextUtils.equals("search_result", str)) {
            eventMapBuilderNewBuilder.appendParam("video_tag", ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).LLLLLLZZ(aweme));
            eventMapBuilderNewBuilder.appendParam("rank", C16EO.LJIL(9, aweme));
            eventMapBuilderNewBuilder.appendParam("is_fullscreen", "0");
            if (map != null) {
                HashMap map3 = new HashMap();
                CommonUtilsKt.LJ(Arrays.asList("search_id", "search_keyword", "search_result_id", "enter_method", "hashtag_id", "hashtag_name", "from_ugc_hashtag_page", "from_ugc_hashtag_bank"), map, map3, null);
                json = GsonUtil.toJson(map3);
            }
            eventMapBuilderNewBuilder.appendParam("search_params", json);
        }
        if (C16EO.LJJJJIZL(str)) {
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
            eventMapBuilderNewBuilder.builder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3(DiggNotCheckLoginExperiment.LIZ(), C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendCommentLikeEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;ILcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Ljava/util/HashMap;)V", ProfileManager.VERSION);
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(DiggNotCheckLoginExperiment.LIZ(), eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "com.ss.android.ugc.aweme.newfollow.statistics.FollowStatistics", "sendCommentLikeEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;Ljava/lang/String;ILcom/bytedance/ies/ugc/aweme/track/chain/ITrackNode;Ljava/util/HashMap;)V", ProfileManager.VERSION);
    }

    public static void LIZLLL(Aweme aweme, String str, String str2, int i, String str3, long j, HashMap map) {
        String strLLLLLLZZ;
        String strLJIL;
        int type;
        if (aweme == null) {
            return;
        }
        if (!TextUtils.equals("general_search", str) && !TextUtils.equals("search_result", str)) {
            strLLLLLLZZ = "";
            strLJIL = "";
        } else {
            strLLLLLLZZ = ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).LLLLLLZZ(aweme);
            strLJIL = C16EO.LJIL(9, aweme);
        }
        LikeVideoEvent likeVideoEvent = new LikeVideoEvent(DiggNotCheckLoginExperiment.LIZJ());
        likeVideoEvent.LJJJJIZL = SearchAdDataService.LJI().getAdExtraData(aweme.getAid());
        likeVideoEvent.LIZJ = str;
        likeVideoEvent.LJJL = str2;
        likeVideoEvent.LJJJJIZL(aweme);
        likeVideoEvent.LJJJLZIJ = i;
        likeVideoEvent.LJJLIIIJ = str3;
        likeVideoEvent.LJJLIIIJJI = 0;
        likeVideoEvent.LJJZ = j;
        likeVideoEvent.LJIIJ = strLLLLLLZZ;
        likeVideoEvent.LJIL = strLJIL;
        if (aweme.getRelationLabel() == null) {
            type = -1;
        } else {
            type = aweme.getRelationLabel().getType();
        }
        likeVideoEvent.LJLIL = type;
        if (map != null) {
            if (likeVideoEvent.LJLJLJ == null) {
                likeVideoEvent.LJLJLJ = new HashMap<>();
            }
            likeVideoEvent.LJLJLJ.putAll(map);
        }
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        InterfaceC1067380dm1 interfaceC1067380dm1LJFF = c1093580eSH.LJFF();
        c1093580eSH.LJFF().LIZJ();
        likeVideoEvent.appendExtraParams(interfaceC1067380dm1LJFF.LJ(aweme, "list"));
        likeVideoEvent.appendExtraParams(C0YR2.LIZLLL(aweme, DiggNotCheckLoginExperiment.LIZJ(), str));
        likeVideoEvent.LJIJJ(null, new String[0]);
        likeVideoEvent.post();
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("enter_from", str);
        eventJsonBuilderNewBuilder.addValuePair("enter_method", "click");
        eventJsonBuilderNewBuilder.addValuePair("is_photo", Integer.valueOf(LJFF(aweme)));
        c1093580eSH.LJFF().LIZ(eventJsonBuilderNewBuilder, aweme, str);
        InterfaceC1067380dm1 interfaceC1067380dm1LJFF2 = c1093580eSH.LJFF();
        c1093580eSH.LJFF().LIZJ();
        interfaceC1067380dm1LJFF2.LIZLLL(eventJsonBuilderNewBuilder, aweme, "list");
        if ("poi_page".equalsIgnoreCase(str)) {
            eventJsonBuilderNewBuilder.addValuePair("poi_id", C16EO.LJJIFFI(aweme));
            eventJsonBuilderNewBuilder.addValuePair("poi_type", C16EO.LJJII(aweme));
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName(DiggNotCheckLoginExperiment.LIZJ());
        mobClickObtain.setLabelName(str);
        mobClickObtain.setValue(aweme.getAid());
        mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
    }
}
