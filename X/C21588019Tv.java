package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.chapter.FeedChapterNextButtonExperiment;
import com.ss.android.ugc.aweme.feed.experiment.ChapterListFilterExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.ChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21588019Tv {
    public static final C21588019Tv LIZ = new C21588019Tv();

    public static String LIZ(Aweme aweme) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strLIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LogPbBean logPbBean = aweme.logPb;
        if (logPbBean != null && (strLIZ = C1972707hK.LIZ.LIZ(logPbBean)) != null) {
            return strLIZ;
        }
        String requestId = aweme.getRequestId();
        if (requestId != null && requestId.length() > 0 && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("impr_id", requestId))) != null) {
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return "";
    }

    public static void LIZIZ(String str, Aweme aweme, int i) {
        String aid;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("tag_type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_chapter_auto_application_tag_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAIAutoApplyLabelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
    }

    public static void LIZJ(String str, String str2, String tabName, String actionType) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("tab_name", tabName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_suggestion_detail_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAiRecommendDialogClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILJJIL(String str, String str2, String chapterType, String toastType) {
        Intrinsics.checkNotNullParameter(chapterType, "chapterType");
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("chapter_type", chapterType);
        eventMapBuilderNewBuilder.appendParam("toast_type", toastType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_ai_add_success_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterUseAiRecommendToastShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIJ(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("words_source", "feed_chapter_video");
        eventMapBuilderNewBuilder.appendParamIfNotNull("words_content", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("enter_group_id", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("query_type", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_search_query", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobSearchChapterECOMQuery", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIL(HashMap map, Aweme aweme, String str, String str2) {
        String str3;
        String str4;
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str5 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str5 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str5);
        C19UD.LIZ.getClass();
        boolean zLJI = C19UD.LJI(aweme);
        String str6 = ProfileManager.VERSION;
        if (!zLJI) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_auto_chapter", str3);
        if (!C19UD.LJII(aweme)) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_knowledge_point", str4);
        eventMapBuilderNewBuilder.appendParamIfNotNull("search_params", str2);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        if (!((Boolean) FeedChapterNextButtonExperiment.LIZ.getValue()).booleanValue()) {
            str6 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_chapter_next", str6);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_tag_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterTagShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIILIIL(Aweme aweme, String str, String actionType, String pathType) {
        String str2;
        String aid;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(pathType, "pathType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str3 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str3 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("path_type", pathType);
        C19UD.LIZ.getClass();
        boolean zLJI = C19UD.LJI(aweme);
        String str4 = ProfileManager.VERSION;
        if (!zLJI) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_auto_chapter", str2);
        if (!C19UD.LJII(aweme)) {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_knowledge_point", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_modify_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterUseAiRecommendClickEdit", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILL(Aweme aweme, String str, boolean z, boolean z2) {
        String str2;
        String str3;
        String str4;
        String str5;
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Object objValueOf = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (z) {
            str3 = "on";
        } else {
            str3 = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str3);
        String str6 = "0";
        if (!z2) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", str4);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        if (TextUtils.equals(str, "homepage_mediumvideo")) {
            str5 = "2";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_medium_video_page", str5);
        if (aweme.isFirstVideo()) {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_first_video", str6);
        List<ChapterInfo> moreChapterList = aweme.getMoreChapterList();
        if (moreChapterList != null) {
            objValueOf = Integer.valueOf(((ArrayList) C400320Fg3.LIZ(moreChapterList)).size());
        }
        eventMapBuilderNewBuilder.appendParam("chapter_num", objValueOf);
        String strLIZ = LIZ(aweme);
        if (strLIZ.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("log_pb", strLIZ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_progress_switch_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobOuterSeekBarSwitchClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZZ)V", "0");
    }

    public static void LJIILLIIL(Aweme aweme, String str, boolean z, boolean z2) {
        String str2;
        String str3;
        String str4;
        String str5;
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Object objValueOf = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (z) {
            str3 = "on";
        } else {
            str3 = "off";
        }
        eventMapBuilderNewBuilder.appendParam("switch_status", str3);
        String str6 = "0";
        if (!z2) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", str4);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        if (TextUtils.equals(str, "homepage_mediumvideo")) {
            str5 = "2";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_medium_video_page", str5);
        if (aweme.isFirstVideo()) {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_first_video", str6);
        List<ChapterInfo> moreChapterList = aweme.getMoreChapterList();
        if (moreChapterList != null) {
            objValueOf = Integer.valueOf(((ArrayList) C400320Fg3.LIZ(moreChapterList)).size());
        }
        eventMapBuilderNewBuilder.appendParam("chapter_num", objValueOf);
        String strLIZ = LIZ(aweme);
        if (strLIZ.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("log_pb", strLIZ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_progress_switch_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobOuterSeekBarSwitchShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZZ)V", "0");
    }

    public static void LJI(long j, String str, String str2, String loadType, boolean z) {
        String str3;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("success", str3);
        eventMapBuilderNewBuilder.appendParam("load_type", loadType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_cover_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterCoverShow", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;)V", "0");
    }

    public static void LJIIJ(Boolean bool, String str, String str2, String chapterType, String actionType) {
        Intrinsics.checkNotNullParameter(chapterType, "chapterType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str3 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("chapter_type", chapterType);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        if (bool != null) {
            if (bool.booleanValue()) {
                str3 = "on";
            } else {
                str3 = "off";
            }
        }
        eventMapBuilderNewBuilder.appendParam("ai_chapter_auto_application_to_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_ai_add_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterShowAiRecommendClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }

    public static void LJIIZILJ(int i, Aweme aweme, String chapterTitle, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(chapterTitle, "chapterTitle");
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", str2);
        eventMapBuilderNewBuilder.appendParam("chapter_index", i);
        eventMapBuilderNewBuilder.appendParam("chapter_title", chapterTitle);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_repeat_play_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobRepeatClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public static void LIZLLL(String str, Aweme aweme, Integer num, boolean z, boolean z2, int i, String chapterPanelType, String enterMethod) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(chapterPanelType, "chapterPanelType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str8 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Object obj = num;
        if (num == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("chapter_num", obj);
        String str9 = "0";
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_with_video_summary", str3);
        if (!z2) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("panel_has_chapter_summary", str4);
        eventMapBuilderNewBuilder.appendParam("cpt_panel_height", i);
        eventMapBuilderNewBuilder.appendParam("cpt_panel_type", chapterPanelType);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        String strLIZ = LIZ(aweme);
        if (strLIZ.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("log_pb", strLIZ);
        }
        if (TextUtils.equals(str, "homepage_mediumvideo")) {
            str5 = "2";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_medium_video_page", str5);
        if (!aweme.isFirstVideo()) {
            str6 = "0";
        } else {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_first_video", str6);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        Disposable disposable = ChapterUtil.LIZ;
        if (!ChapterUtil.LJFF(aweme)) {
            str7 = "0";
        } else {
            str7 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_author", str7);
        C19UD.LIZ.getClass();
        if (C19UD.LJII(aweme)) {
            str9 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_knowledge_point", str9);
        if (C19UD.LJII(aweme)) {
            if (C19UD.LJ(aweme)) {
                str8 = "fold";
            } else {
                str8 = "expand";
            }
        }
        eventMapBuilderNewBuilder.appendParam("chapter_status", str8);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_content_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterContentShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;ZZILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(String str, Aweme aweme, Integer num, boolean z, boolean z2, int i, String chapterPanelType, String enterMethod) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(chapterPanelType, "chapterPanelType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Object obj = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (num != null) {
            obj = num;
        }
        eventMapBuilderNewBuilder.appendParam("chapter_num", obj);
        String str7 = "0";
        if (!Intrinsics.areEqual(chapterPanelType, "rec_page_panel")) {
            if (!z) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_with_video_summary", str5);
            if (!z2) {
                str6 = "0";
            } else {
                str6 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("panel_has_chapter_summary", str6);
        }
        eventMapBuilderNewBuilder.appendParam("cpt_panel_height", i);
        eventMapBuilderNewBuilder.appendParam("cpt_panel_type", chapterPanelType);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        String strLIZ = LIZ(aweme);
        if (strLIZ.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("log_pb", strLIZ);
        }
        if (TextUtils.equals(str, "homepage_mediumvideo")) {
            str3 = "2";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_medium_video_page", str3);
        if (!aweme.isFirstVideo()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_first_video", str4);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        C19UD.LIZ.getClass();
        if (C19UD.LJII(aweme)) {
            str7 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_knowledge_point", str7);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_content_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterContentSlide", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;ZZILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJJI(C21588019Tv c21588019Tv, String str, Aweme aweme, String str2, HashMap map, String str3, String str4, int i) {
        String aid;
        String str5;
        List<ChapterInfo> moreChapterList;
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        c21588019Tv.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Object objValueOf = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        C19UD.LIZ.getClass();
        boolean zLJI = C19UD.LJI(aweme);
        String str6 = ProfileManager.VERSION;
        if (!zLJI) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_auto_chapter", str5);
        if (!C19UD.LJII(aweme)) {
            str6 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_knowledge_point", str6);
        eventMapBuilderNewBuilder.appendParamIfNotNull("search_params", str2);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        eventMapBuilderNewBuilder.appendParam("click_area", str3);
        eventMapBuilderNewBuilder.appendParam("chapter_index_click", str4);
        if (aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null) {
            objValueOf = Integer.valueOf(((ArrayList) C400320Fg3.LIZ(moreChapterList)).size());
        }
        eventMapBuilderNewBuilder.appendParam("chapter_num", objValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_tag_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterTagClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIIZZ(String str, String str2, String pathType, String enterMethod, int i, boolean z, boolean z2, int i2, Aweme aweme) {
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(pathType, "pathType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Disposable disposable = ChapterUtil.LIZ;
        if (!ChapterUtil.LJFF(aweme)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("path_type", pathType);
        eventMapBuilderNewBuilder.appendParam("chapter_num", i);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        String str6 = ProfileManager.VERSION;
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_with_video_summary", str3);
        if (!z2) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("panel_has_chapter_summary", str4);
        eventMapBuilderNewBuilder.appendParam("cpt_panel_height", i2);
        eventMapBuilderNewBuilder.appendParam("cpt_panel_type", LiveAudienceAvatarConfig.DEFAULT);
        C19UD.LIZ.getClass();
        if (!C19UD.LJI(aweme)) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_auto_chapter", str5);
        if (!C19UD.LJII(aweme)) {
            str6 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_knowledge_point", str6);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_modify_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterEditDialogShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZILjava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static void LJII(C21588019Tv c21588019Tv, String str, Aweme aweme, Integer num, long j, boolean z, boolean z2, boolean z3, String str2, String str3, int i, String str4, String str5, int i2) {
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12 = str2;
        String chapterPanelType = str4;
        int i3 = i;
        String str13 = str3;
        if ((i2 & 8) != 0) {
            j = 0;
        }
        String str14 = null;
        if ((i2 & 128) != 0) {
            str12 = null;
        }
        if ((i2 & 256) != 0) {
            str13 = null;
        }
        if ((i2 & 512) != 0) {
            i3 = 1;
        }
        if ((i2 & 1024) != 0) {
            chapterPanelType = LiveAudienceAvatarConfig.DEFAULT;
        }
        if ((i2 & 2048) == 0) {
            str14 = str5;
        }
        c21588019Tv.getClass();
        Intrinsics.checkNotNullParameter(chapterPanelType, "chapterPanelType");
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Object obj = "";
            if (str == null) {
                str6 = "";
            } else {
                str6 = str;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str6);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (num != null) {
                obj = num;
            }
            eventMapBuilderNewBuilder.appendParam("chapter_num", obj);
            String str15 = ProfileManager.VERSION;
            if (!z3) {
                str7 = "0";
            } else {
                str7 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_landscape_status", str7);
            if (!Intrinsics.areEqual(chapterPanelType, "rec_page_panel")) {
                if (!z) {
                    str10 = "0";
                } else {
                    str10 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("is_with_video_summary", str10);
                if (!z2) {
                    str11 = "0";
                } else {
                    str11 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("panel_has_chapter_summary", str11);
                eventMapBuilderNewBuilder.appendParam("duration", j);
            }
            eventMapBuilderNewBuilder.appendParam("cpt_panel_height", i3);
            eventMapBuilderNewBuilder.appendParam("cpt_panel_type", chapterPanelType);
            eventMapBuilderNewBuilder.appendParamIfNotNull("chapter_type", str12);
            eventMapBuilderNewBuilder.appendParamIfNotNull("search_params", str13);
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            String strLIZ = LIZ(aweme);
            if (strLIZ.length() > 0) {
                eventMapBuilderNewBuilder.appendParam("log_pb", strLIZ);
            }
            if (TextUtils.equals(str, "homepage_mediumvideo")) {
                str8 = "2";
            } else {
                str8 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_medium_video_page", str8);
            if (!aweme.isFirstVideo()) {
                str9 = "0";
            } else {
                str9 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_first_video", str9);
            eventMapBuilderNewBuilder.appendParam("enter_method", str14);
            C19UD.LIZ.getClass();
            if (!C19UD.LJII(aweme)) {
                str15 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_knowledge_point", str15);
            if (Intrinsics.areEqual(chapterPanelType, "chapter_panel")) {
                eventMapBuilderNewBuilder.appendParam("is_within_3s", "0");
                eventMapBuilderNewBuilder.appendParam("is_user_action", "0");
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_content_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterDialogClose", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;JZZZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZ)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(C21588019Tv c21588019Tv, String str, Aweme aweme, int i, String str2, boolean z, boolean z2, boolean z3, int i2, String str3, boolean z4, String str4, String str5, String str6, boolean z5, HashMap map, int i3) {
        String str7;
        String str8;
        Integer numValueOf;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String chapterPanelType = str3;
        int i4 = i2;
        HashMap map2 = map;
        String str18 = str6;
        String str19 = str5;
        String str20 = str4;
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        if ((i3 & 128) != 0) {
            i4 = 1;
        }
        if ((i3 & 256) != 0) {
            chapterPanelType = LiveAudienceAvatarConfig.DEFAULT;
        }
        if ((i3 & 512) != 0) {
            z4 = false;
        }
        if ((i3 & 1024) != 0) {
            str20 = null;
        }
        if ((i3 & 2048) != 0) {
            str19 = null;
        }
        if ((i3 & 4096) != 0) {
            str18 = null;
        }
        if ((i3 & 8192) != 0) {
            z5 = false;
        }
        if ((i3 & 16384) != 0) {
            map2 = null;
        }
        c21588019Tv.getClass();
        Intrinsics.checkNotNullParameter(chapterPanelType, "chapterPanelType");
        if (aweme != null) {
            if (aweme.chapterGenType == 1) {
                str7 = "aigc";
            } else {
                str7 = "ugc";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (str == null) {
                str8 = "";
            } else {
                str8 = str;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str8);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            List<ChapterInfo> moreChapterList = aweme.getMoreChapterList();
            if (moreChapterList != null) {
                numValueOf = Integer.valueOf(((ArrayList) C400320Fg3.LIZ(moreChapterList)).size());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("chapter_num", numValueOf);
            if (z) {
                i--;
            }
            if (ChapterListFilterExperiment.LIZ() && aweme.removedIntroduction) {
                i++;
            }
            eventMapBuilderNewBuilder.appendParam("chapter_index_click", i);
            eventMapBuilderNewBuilder.appendParamIfNotNull("search_params", str2);
            String str21 = "0";
            if (!z) {
                str9 = "0";
            } else {
                str9 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_with_video_summary", str9);
            if (!z2) {
                str10 = "0";
            } else {
                str10 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_with_chapter_summary", str10);
            if (!z3) {
                str11 = "0";
            } else {
                str11 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_landscape_status", str11);
            eventMapBuilderNewBuilder.appendParam("cpt_panel_height", i4);
            eventMapBuilderNewBuilder.appendParam("cpt_panel_type", chapterPanelType);
            if (!z4) {
                str12 = "0";
            } else {
                str12 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_frm_rec_pg_full_screen", str12);
            eventMapBuilderNewBuilder.appendParamIfNotNull("chapter_type", str7);
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            String strLIZ = LIZ(aweme);
            if (strLIZ.length() > 0) {
                eventMapBuilderNewBuilder.appendParam("log_pb", strLIZ);
            }
            if (TextUtils.equals(str, "homepage_mediumvideo")) {
                str13 = "2";
            } else {
                str13 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_medium_video_page", str13);
            if (!aweme.isFirstVideo()) {
                str14 = "0";
            } else {
                str14 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_first_video", str14);
            eventMapBuilderNewBuilder.appendParam("enter_method", str20);
            eventMapBuilderNewBuilder.appendParam("click_type", str19);
            if (!z2) {
                str15 = "0";
            } else {
                str15 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("panel_has_chapter_summary", str15);
            eventMapBuilderNewBuilder.appendParam("adjust_direction", str18);
            Disposable disposable = ChapterUtil.LIZ;
            if (!ChapterUtil.LJFF(aweme)) {
                str16 = "0";
            } else {
                str16 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_chapter_author", str16);
            C19UD.LIZ.getClass();
            if (!C19UD.LJII(aweme)) {
                str17 = "0";
            } else {
                str17 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_knowledge_point", str17);
            if (z5) {
                str21 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("chapter_knowledge_point", str21);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_content_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterItemContentClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;ZZZILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/HashMap;)V", "0");
        }
    }
}
