package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchLiveList;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.model.SearchMixCommodityData;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchWeakLiveAladdin;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875860YHl {
    public static final C875860YHl LIZ = new C875860YHl();
    public static final Gson LIZIZ = new Gson();

    public static boolean LJ(SearchMixFeed searchMixFeed) {
        SearchMixCommodityData searchMixCommodityData;
        if (searchMixFeed.getFeedType() == 65463 && (searchMixCommodityData = searchMixFeed.searchMixCommodity) != null && !CollectionUtils.isEmpty(searchMixCommodityData.newCommodityList)) {
            return true;
        }
        return false;
    }

    public static List LIZJ(List commodityList) {
        Intrinsics.checkNotNullParameter(commodityList, "commodityList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : commodityList) {
            if (obj instanceof SearchCommodityAwemeExtra) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean LIZLLL(SearchMixFeed searchMixFeed) {
        SearchWeakLiveAladdin searchWeakLiveAladdin;
        if ((searchMixFeed.getFeedType() == 67 || searchMixFeed.getFeedType() == 68 || searchMixFeed.getFeedType() == 61) && (searchWeakLiveAladdin = searchMixFeed.weakLiveAladdin) != null) {
            Intrinsics.checkNotNull(searchWeakLiveAladdin);
            if (!CollectionUtils.isEmpty(searchWeakLiveAladdin.awemeList)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final void LJFF(SearchLiveList data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Gson gson = new Gson();
        List<SearchLiveStruct> listLJJLL = data.LJJLL();
        if (listLJJLL != null) {
            for (SearchLiveStruct searchLiveStruct : listLJJLL) {
                if (searchLiveStruct != null) {
                    LJIIIIZZ(searchLiveStruct, gson);
                }
            }
        }
    }

    @JvmStatic
    public static final void LJI(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Gson gson = new Gson();
        for (Object obj : list) {
            if (obj instanceof SearchLiveStruct) {
                LJIIIIZZ((SearchLiveStruct) obj, gson);
            }
        }
    }

    public final void LJIIJJI(SearchUser searchUser) {
        if (searchUser == null || searchUser.isSearchExtraInAwemeParsed) {
            return;
        }
        Gson gson = GsonUtil.getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        List listLIZ = LIZ(gson, searchUser.getLiveInfo());
        if (!CollectionUtils.isEmpty(listLIZ)) {
            searchUser.commodityList.addAll(listLIZ);
        }
        Gson gson2 = GsonUtil.getGson();
        Intrinsics.checkNotNullExpressionValue(gson2, "getGson(...)");
        searchUser.searchExtraInAweme = LIZIZ(gson2, searchUser.getLiveInfo());
        searchUser.isSearchExtraInAwemeParsed = true;
    }

    public static void LJII(SearchMixFeed searchMixFeed, Gson gson) {
        List listLIZ = LIZ(gson, searchMixFeed.getAweme());
        if (!CollectionUtils.isEmpty(listLIZ)) {
            searchMixFeed.commodityList.addAll(listLIZ);
        }
        searchMixFeed.searchExtraInAweme = LIZIZ(gson, searchMixFeed.getAweme());
    }

    public static C874810YDk LIZIZ(Gson gson, Aweme aweme) {
        if (aweme != null && aweme.getAnchorInfo() != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            Intrinsics.checkNotNull(anchorInfo);
            if (anchorInfo.getSearchExtraInfo() != null) {
                try {
                    Type type = new TypeToken<C874810YDk>() { // from class: X.0YFO
                    }.getType();
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    Intrinsics.checkNotNull(anchorInfo2);
                    return (C874810YDk) gson.fromJson(anchorInfo2.getSearchExtraInfo(), type);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.sea169", "par36", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }

    public static void LJIIIIZZ(SearchLiveStruct searchLiveStruct, Gson gson) {
        Aweme liveAweme;
        if (searchLiveStruct.getType() == 7) {
            liveAweme = searchLiveStruct.getReplayAweme();
        } else {
            liveAweme = searchLiveStruct.getLiveAweme();
        }
        List listLIZ = LIZ(gson, liveAweme);
        if (!CollectionUtils.isEmpty(listLIZ)) {
            searchLiveStruct.commodityList.addAll(listLIZ);
        }
        searchLiveStruct.searchExtraInAweme = LIZIZ(gson, liveAweme);
    }

    public static void LJIIIZ(SearchMixFeed searchMixFeed, Gson gson) {
        SearchWeakLiveAladdin searchWeakLiveAladdin = searchMixFeed.weakLiveAladdin;
        if (searchWeakLiveAladdin == null) {
            return;
        }
        for (Aweme aweme : C0G0D.LIZ(searchWeakLiveAladdin.awemeList)) {
            List<SearchCommodityAwemeExtra> listLIZ = LIZ(gson, aweme);
            if (!CollectionUtils.isEmpty(listLIZ)) {
                HashMap<String, List<SearchCommodityAwemeExtra>> commodityMap = searchWeakLiveAladdin.commodityMap;
                Intrinsics.checkNotNullExpressionValue(commodityMap, "commodityMap");
                commodityMap.put(aweme.getAid(), listLIZ);
            }
        }
    }

    public static void LJIIJ(SearchMixFeed searchMixFeed, Gson gson) {
        List<SearchAggregateCommodity> list;
        Aweme aweme;
        LinkedHashMap<String, List<SearchCommodityAwemeExtra>> linkedHashMap;
        SearchMixCommodityData searchMixCommodityData = searchMixFeed.searchMixCommodity;
        if (searchMixCommodityData != null) {
            list = searchMixCommodityData.newCommodityList;
        } else {
            list = null;
        }
        for (SearchAggregateCommodity searchAggregateCommodity : C0G0D.LIZ(list)) {
            if (searchAggregateCommodity != null && (aweme = searchAggregateCommodity.getAweme()) != null) {
                List<SearchCommodityAwemeExtra> listLIZ = LIZ(gson, aweme);
                SearchMixCommodityData searchMixCommodityData2 = searchMixFeed.searchMixCommodity;
                if (!CollectionUtils.isEmpty(listLIZ) && searchMixCommodityData2 != null && (linkedHashMap = searchMixCommodityData2.extraList) != null) {
                    linkedHashMap.put(aweme.getAid(), listLIZ);
                }
            }
        }
    }

    public static List LIZ(Gson gson, Aweme aweme) {
        ArrayList arrayList = new ArrayList();
        if (aweme != null && aweme.getAnchorInfo() != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            Intrinsics.checkNotNull(anchorInfo);
            if (anchorInfo.getExtra() != null) {
                try {
                    Type type = new TypeToken<List<? extends SearchCommodityAwemeExtra>>() { // from class: X.0YHm
                    }.getType();
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    Intrinsics.checkNotNull(anchorInfo2);
                    Object objFromJson = gson.fromJson(anchorInfo2.getExtra(), type);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    arrayList.addAll((Collection) objFromJson);
                    return arrayList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.sea169", "par35", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return arrayList;
    }
}
