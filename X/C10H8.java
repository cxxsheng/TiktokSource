package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10H8, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10H8 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_new_favorite_folder_click", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_from", C19252910Ds.LIZ().LIZJ)), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onCreateFavoritesFolder", "()V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZ() {
        String aid;
        String authorUid;
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", C19252910Ds.LIZ().LJIJI);
        eventMapBuilderNewBuilder.appendParam("enter_from", C19252910Ds.LIZ().LIZIZ);
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onCollect", "()V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJFF(long j) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_folder_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "favorite_page"), TuplesKt.to("folder_cnt", String.valueOf(j))), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onFavoritesFolderPageShow", "(Ljava/lang/String;J)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(boolean z, FavoritesFolderInfo favoritesFolderInfo) {
        String name;
        String str;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("click_from", C19252910Ds.LIZ().LIZJ);
        Long id = null;
        if (favoritesFolderInfo != null) {
            name = favoritesFolderInfo.getName();
        } else {
            name = null;
        }
        pairArr[1] = TuplesKt.to("folder_name", String.valueOf(name));
        if (favoritesFolderInfo != null) {
            id = favoritesFolderInfo.getId();
        }
        pairArr[2] = TuplesKt.to("folder_id", String.valueOf(id));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_public", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_new_favorite_folder_confirm", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onCreateFavoritesFolderSuccess", "(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;Z)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZLLL(FavoritesFolderInfo folder, String action) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(action, "action");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_folder_click_more", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("folder_name", String.valueOf(folder.getName())), TuplesKt.to("folder_id", String.valueOf(folder.getId())), TuplesKt.to("action", action)), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onFavoritesFolderMenuClick", "(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJ(FavoritesFolderInfo folder, long j) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_folder_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "favorite_page"), TuplesKt.to("folder_name", String.valueOf(folder.getName())), TuplesKt.to("folder_id", String.valueOf(folder.getId())), TuplesKt.to("rank", String.valueOf(j))), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onFavoritesFolderPageClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;J)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJIIIIZZ(long j, FavoritesFolderInfo folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("move_to_favorite_folder", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("folder_name", String.valueOf(folder.getName())), TuplesKt.to("folder_id", String.valueOf(folder.getId())), TuplesKt.to("video_cnt", String.valueOf(j))), "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onMoveVideoToFavoritesFolder", "(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;J)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJII(long j, Integer num) {
        String aid;
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
        Pair[] pairArr = new Pair[9];
        String str = "0";
        pairArr[0] = TuplesKt.to("is_auto", "0");
        pairArr[1] = TuplesKt.to("enter_from", C19252910Ds.LIZ().LIZIZ);
        pairArr[2] = TuplesKt.to("enter_method", C19252910Ds.LIZ().LJIJI);
        String authorUid = null;
        if (num == null) {
            if (aweme != null) {
                num = Integer.valueOf(aweme.getCollectStatus());
            } else {
                num = null;
            }
        }
        pairArr[3] = TuplesKt.to("is_favourite_video", String.valueOf(num));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[4] = TuplesKt.to("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        pairArr[5] = TuplesKt.to("author_id", authorUid);
        pairArr[6] = TuplesKt.to("from_tabs", C19252910Ds.LIZ().LJJ);
        pairArr[7] = TuplesKt.to("tab_name", C19252910Ds.LIZ().LJJ);
        pairArr[8] = TuplesKt.to("folder_cnt", String.valueOf(j));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C19252910Ds.LIZ().LJJI != null) {
            if (C098S.LIZIZ(C19252910Ds.LIZ().LJJI)) {
                str = ProfileManager.VERSION;
            }
            mapMutableMapOf.put("is_red", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_favorite_panel_folder_show", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onFavoritesFolderPanelShow", "(JLjava/lang/Integer;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJIIIZ(String noticeType, boolean z) {
        Object objFirstOrNull;
        String string;
        Object obj;
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
        if (aweme == null || (objFirstOrNull = aweme.getAid()) == null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) C19252910Ds.LIZ().LIZLLL);
        }
        if (aweme == null || (string = aweme.getAuthorUid()) == null) {
            string = C19252910Ds.LIZ().LJIIZILJ.getString("author_id");
        }
        CommonFeedServiceImpl.LJJJ().LJJIIZ();
        if (StringUtilKt.isNotNullOrEmpty(C19252910Ds.LIZ().LJIL)) {
            noticeType = C19252910Ds.LIZ().LJIL;
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_from", C19252910Ds.LIZ().LIZIZ);
        pairArr[1] = TuplesKt.to("group_id", objFirstOrNull);
        pairArr[2] = TuplesKt.to("author_id", string);
        pairArr[3] = TuplesKt.to("toast_type", noticeType);
        String str = "0";
        pairArr[4] = TuplesKt.to("is_recommend_collection", "0");
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("have_fav_folder", obj);
        pairArr[6] = TuplesKt.to("from_tabs", C19252910Ds.LIZ().LJJ);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C19252910Ds.LIZ().LJJI != null) {
            if (C098S.LIZIZ(C19252910Ds.LIZ().LJJI)) {
                str = ProfileManager.VERSION;
            }
            mapMutableMapOf.put("is_red", str);
        }
        Map<String, String> mapLJIIL = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIIL(aweme, C19252910Ds.LIZ().LIZIZ);
        Intrinsics.checkNotNullExpressionValue(mapLJIIL, "getEntertainmentVideoCollectMobParams(...)");
        mapMutableMapOf.putAll(mapLJIIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_notice_click", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onNewCollectedNoticeClick", "(Ljava/lang/String;Z)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJIIJ(String noticeType, boolean z) {
        Object objFirstOrNull;
        String string;
        Object obj;
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
        if (aweme == null || (objFirstOrNull = aweme.getAid()) == null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) C19252910Ds.LIZ().LIZLLL);
        }
        if (aweme == null || (string = aweme.getAuthorUid()) == null) {
            string = C19252910Ds.LIZ().LJIIZILJ.getString("author_id");
        }
        CommonFeedServiceImpl.LJJJ().LJJIIZ();
        if (StringUtilKt.isNotNullOrEmpty(C19252910Ds.LIZ().LJIL)) {
            noticeType = C19252910Ds.LIZ().LJIL;
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_from", C19252910Ds.LIZ().LIZIZ);
        pairArr[1] = TuplesKt.to("group_id", objFirstOrNull);
        pairArr[2] = TuplesKt.to("author_id", string);
        pairArr[3] = TuplesKt.to("toast_type", noticeType);
        String str = "0";
        pairArr[4] = TuplesKt.to("is_recommend_collection", "0");
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("have_fav_folder", obj);
        pairArr[6] = TuplesKt.to("from_tabs", C19252910Ds.LIZ().LJJ);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C19252910Ds.LIZ().LJJI != null) {
            if (C098S.LIZIZ(C19252910Ds.LIZ().LJJI)) {
                str = ProfileManager.VERSION;
            }
            mapMutableMapOf.put("is_red", str);
        }
        Map<String, String> mapLJIIL = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIIL(aweme, C19252910Ds.LIZ().LIZIZ);
        Intrinsics.checkNotNullExpressionValue(mapLJIIL, "getEntertainmentVideoCollectMobParams(...)");
        mapMutableMapOf.putAll(mapLJIIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_notice_show", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onNewCollectedNoticeShow", "(Ljava/lang/String;Z)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LJI(FavoritesFolderInfo favoritesFolderInfo, Integer num, String enterMethod, String clickPosition) {
        String aid;
        String authorUid;
        String name;
        Integer numValueOf;
        Integer numValueOf2;
        String string;
        Long id;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) C19252910Ds.LIZ().LJ);
        Pair[] pairArr = new Pair[12];
        String str = "0";
        pairArr[0] = TuplesKt.to("is_auto", "0");
        pairArr[1] = TuplesKt.to("enter_from", C19252910Ds.LIZ().LIZIZ);
        String string2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[2] = TuplesKt.to("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[3] = TuplesKt.to("author_id", authorUid);
        if (favoritesFolderInfo != null) {
            name = favoritesFolderInfo.getName();
        } else {
            name = null;
        }
        pairArr[4] = TuplesKt.to("folder_name", name);
        C10GE c10ge = C19253310Dw.LIZ;
        List<FavoritesFolderInfo> list = C19253310Dw.LIZIZ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        pairArr[5] = TuplesKt.to("folder_cnt", String.valueOf(numValueOf));
        if (aweme != null) {
            numValueOf2 = Integer.valueOf(aweme.getCollectStatus());
        } else {
            numValueOf2 = null;
        }
        pairArr[6] = TuplesKt.to("is_favourite_video", String.valueOf(numValueOf2));
        if (favoritesFolderInfo != null && (id = favoritesFolderInfo.getId()) != null) {
            string = id.toString();
        } else {
            string = null;
        }
        pairArr[7] = TuplesKt.to("folder_id", string);
        if (num != null) {
            string2 = num.toString();
        }
        pairArr[8] = TuplesKt.to("rank", string2);
        pairArr[9] = TuplesKt.to("enter_method", enterMethod);
        pairArr[10] = TuplesKt.to("click_position", clickPosition);
        pairArr[11] = TuplesKt.to("from_tabs", C19252910Ds.LIZ().LJJ);
        Map mutableMap = MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.mapOf(pairArr));
        if (StringUtilKt.isNotNullOrEmpty(C19252910Ds.LIZ().LJJ)) {
            String str2 = C19252910Ds.LIZ().LJJ;
            if (str2 == null) {
                str2 = "";
            }
            mutableMap.put("from_tabs", str2);
        }
        if (C19252910Ds.LIZ().LJJI != null) {
            if (C098S.LIZIZ(C19252910Ds.LIZ().LJJI)) {
                str = ProfileManager.VERSION;
            }
            mutableMap.put("is_red", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_favorite_panel_folder_click", (Map<String, String>) mutableMap, "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "com.ss.android.ugc.aweme.favorites.utils.FavoritesFolderTracker", "onFavoritesFolderPanelClick", "(Lcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
