package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.alading.SearchSpot;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.android.ugc.aweme.discover.model.SearchMixCommodityData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.SearchData;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchWeakLiveAladdin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0YOB, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YOB extends AbstractC897200Z1n<SearchMixFeed, SearchMixFeedList> implements C0LMX {
    public String a;

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return 3;
    }

    @Override // X.C0LMX
    public List<Aweme> getAwemeList() {
        return LJJZZI(getItems());
    }

    public static Aweme LJJLL(Object obj) {
        DynamicCardData dynamicCardData;
        SearchDynamicPatch searchDynamicPatch;
        Aweme awemeLJJZ;
        if (obj instanceof SearchMixFeed) {
            SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
            awemeLJJZ = LJJZ(searchMixFeed);
            if (awemeLJJZ != null) {
                awemeLJJZ.putOtherParams("search_doc_type", Integer.valueOf(searchMixFeed.getDocType()));
            }
        } else if ((obj instanceof DynamicCardData) && (searchDynamicPatch = (dynamicCardData = (DynamicCardData) obj).getSearchDynamicPatch()) != null && searchDynamicPatch.getAwemeList() != null && searchDynamicPatch.getAwemeList().size() > 0 && searchDynamicPatch.getFilteredInVideoDetail() != 1) {
            awemeLJJZ = searchDynamicPatch.getAwemeList().get(0);
            if (awemeLJJZ != null) {
                awemeLJJZ.putOtherParams("search_doc_type", Integer.valueOf(dynamicCardData.getDocType()));
                return awemeLJJZ;
            }
        } else {
            return null;
        }
        return awemeLJJZ;
    }

    public static List<Aweme> LJJZZI(List<SearchMixFeed> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        int i2 = -1;
        for (SearchMixFeed searchMixFeed : list) {
            i++;
            Aweme awemeLJJZ = LJJZ(searchMixFeed);
            if (awemeLJJZ != null && !awemeLJJZ.isBrief) {
                i2++;
                arrayList.add(awemeLJJZ);
                awemeLJJZ.setSearchPosition(i);
                awemeLJJZ.searchPositionToInternal = i2;
                if (awemeLJJZ.originSearchPosition == -1) {
                    awemeLJJZ.originSearchPosition = i;
                    searchMixFeed.inFeedAwemeId = awemeLJJZ.getAid();
                }
                LJL(awemeLJJZ, searchMixFeed);
            }
        }
        return arrayList;
    }

    public static Aweme LJJZ(SearchMixFeed searchMixFeed) {
        Aweme aweme;
        SearchSpot searchSpot;
        SearchWeakLiveAladdin searchWeakLiveAladdin;
        SearchMixCommodityData searchMixCommodityData;
        List<SearchAggregateCommodity> list;
        SearchDynamicPatch searchDynamicPatch;
        String str;
        String str2;
        if (searchMixFeed.getFeedType() == 65280) {
            aweme = searchMixFeed.getAweme();
        } else {
            aweme = null;
            if (searchMixFeed.getFeedType() != 100 && searchMixFeed.getFeedType() != 70) {
                if (searchMixFeed.getFeedType() == 65466) {
                    if (searchMixFeed.getMovieInfo() != null && searchMixFeed.getMovieInfo().getAweme() != null) {
                        aweme = searchMixFeed.getMovieInfo().getAweme();
                    }
                } else if (searchMixFeed.getFeedType() == 16) {
                    if (searchMixFeed.getSearchAwemeMix() != null && !CollectionUtils.isEmpty(searchMixFeed.getSearchAwemeMix().mixItems)) {
                        aweme = searchMixFeed.getSearchAwemeMix().mixItems.get(0);
                    }
                } else if (C0YXY.LJ(searchMixFeed)) {
                    aweme = C0YXY.LIZ(searchMixFeed);
                } else if (searchMixFeed.getFeedType() == 59) {
                    List<SearchChallenge> challengeList = searchMixFeed.getChallengeList();
                    if (!CollectionUtils.isEmpty(challengeList) && !CollectionUtils.isEmpty(challengeList.get(0).getAwemes())) {
                        aweme = challengeList.get(0).getAwemes().get(0);
                    }
                } else if ((searchMixFeed.getFeedType() == 118 || SearchAdDataUtils.isSearchAdHotSpotBrand(searchMixFeed)) && (searchSpot = searchMixFeed.hotSpot) != null && !CollectionUtils.isEmpty(searchSpot.getAwemeCards())) {
                    aweme = searchMixFeed.hotSpot.getAwemeCards().get(0);
                } else if (searchMixFeed.getFeedType() == 65469) {
                    if (searchMixFeed.getAdModuleInfo() != null && searchMixFeed.getAdModuleInfo().LIZJ() != null && searchMixFeed.getAdModuleInfo().LIZJ().intValue() == 8) {
                        aweme = searchMixFeed.getAdModuleInfo().LIZLLL();
                    }
                } else if ((searchMixFeed.getFeedType() == 67 || searchMixFeed.getFeedType() == 68) && (searchWeakLiveAladdin = searchMixFeed.weakLiveAladdin) != null && !CollectionUtils.isEmpty(searchWeakLiveAladdin.awemeList)) {
                    aweme = searchMixFeed.weakLiveAladdin.awemeList.get(0);
                } else if (searchMixFeed.getFeedType() == 61 && searchMixFeed.getWeakLiveAladdin() != null && !CollectionUtils.isEmpty(searchMixFeed.getWeakLiveAladdin().awemeList)) {
                    aweme = searchMixFeed.getWeakLiveAladdin().awemeList.get(0);
                } else if (searchMixFeed.getFeedType() == 998 && searchMixFeed.getSearchCardInfo() != null) {
                    if (searchMixFeed.getSearchCardInfo().LIZLLL() != null && !CollectionUtils.isEmpty(searchMixFeed.getSearchCardInfo().LIZLLL().getDanmakuVideos())) {
                        aweme = searchMixFeed.getSearchCardInfo().LIZLLL().getDanmakuVideos().get(0);
                    } else if (TextUtils.equals("video_deepqa", searchMixFeed.getSearchCardInfo().LIZ()) && searchMixFeed.getSearchCardInfo().LJIILJJIL() != null) {
                        aweme = searchMixFeed.getSearchCardInfo().LJIILJJIL().LIZ();
                    }
                } else if (searchMixFeed.getFeedType() == 999 && (searchDynamicPatch = searchMixFeed.dynamicPatch) != null && searchDynamicPatch.getAwemeList() != null) {
                    aweme = searchMixFeed.dynamicPatch.getAwemeList().get(0);
                } else if (65463 == searchMixFeed.getFeedType() && (searchMixCommodityData = searchMixFeed.searchMixCommodity) != null && (list = searchMixCommodityData.newCommodityList) != null) {
                    Iterator<SearchAggregateCommodity> it = list.iterator();
                    while (it.hasNext() && (aweme = it.next().getAweme()) == null) {
                    }
                }
            } else if (searchMixFeed.getAweme() != null) {
                aweme = searchMixFeed.getAweme();
            }
        }
        if (aweme != null && aweme.getSearchExtraStruct() != null && aweme.getSearchExtraStruct().getNormalAnchorInfo() != null && aweme.getSearchExtraStruct().getNormalAnchorInfo().getMiniDetailAweme() != null && (str = C21629319e4.LIZ) != null && str.equals(aweme.getSearchExtraStruct().getNormalAnchorInfo().getMiniDetailAweme().getAid()) && (str2 = C21629319e4.LIZIZ) != null && str2.equals(aweme.getAid())) {
            return aweme.getSearchExtraStruct().getNormalAnchorInfo().getMiniDetailAweme();
        }
        return aweme;
    }

    public static List<Aweme> LJJZZIII(List<Object> list, boolean z) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        int i2 = -1;
        for (Object obj : list) {
            i++;
            Aweme awemeLJJLL = LJJLL(obj);
            if (awemeLJJLL != null && !awemeLJJLL.isBrief) {
                i2++;
                arrayList.add(awemeLJJLL);
                if (z) {
                    awemeLJJLL.setSearchPosition(i);
                    awemeLJJLL.searchPositionToInternal = i2;
                    if (awemeLJJLL.originSearchPosition == -1) {
                        awemeLJJLL.originSearchPosition = i;
                        if (obj instanceof SearchMixFeed) {
                            ((SearchMixFeed) obj).inFeedAwemeId = awemeLJJLL.getAid();
                        } else if (obj instanceof DynamicCardData) {
                            ((DynamicCardData) obj).setInFeedAwemeId(awemeLJJLL.getAid());
                        }
                    }
                    LJL(awemeLJJLL, obj);
                }
            }
        }
        return arrayList;
    }

    public static void LJL(Aweme aweme, Object obj) {
        String innerReRankSearchId;
        String innerReRankImplId;
        String innerReRankLogPbStr;
        String innerReRankImplId2;
        String innerReRankSearchId2;
        AwemeRawAd awemeRawAdLIZIZ;
        SearchMergedLogData searchMergedLogData;
        Object obj2;
        Object obj3;
        SearchMergedLogData searchMergedLogData2;
        SearchCommonMobParam searchCommonMobParamLIZ;
        String innerReRankLogPbStr2 = null;
        Object listItemBackup = "";
        if (C21629519e6.LJJJIL(aweme)) {
            C1178580gfN c1178580gfN = C1178580gfN.LIZ;
            if (c1178580gfN.LIZ() == null || (searchCommonMobParamLIZ = c1178580gfN.LIZ().LIZ()) == null) {
                obj2 = "";
                obj3 = "";
            } else {
                obj3 = searchCommonMobParamLIZ.LIZIZ;
                obj2 = searchCommonMobParamLIZ.LIZ;
            }
            if (aweme.getSearchLogData() != null) {
                searchMergedLogData2 = aweme.getSearchLogData();
            } else {
                searchMergedLogData2 = new SearchMergedLogData();
            }
            if ((obj instanceof SearchMixFeed) && ((BaseFlowFeed) obj).getFeedType() == 65280) {
                searchMergedLogData2.LJ("token_type", SearchCardMobHelper.LIZLLL(aweme));
            }
            searchMergedLogData2.LJ("search_result_id", aweme.getAid());
            searchMergedLogData2.LJ("search_keyword", obj3);
            searchMergedLogData2.LJ("search_id", obj2);
            aweme.setSearchLogData(searchMergedLogData2);
        }
        if (aweme.isAd() && C861680XkR.LIZ() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getLogExtra() != null && awemeRawAdLIZIZ.getCreativeIdStr() != null) {
            if (aweme.getSearchLogData() != null) {
                searchMergedLogData = aweme.getSearchLogData();
            } else {
                searchMergedLogData = new SearchMergedLogData();
            }
            searchMergedLogData.LJ("pipeline_version", ProfileManager.VERSION);
            searchMergedLogData.LJ("search_result_id", C877410YNk.LJII(awemeRawAdLIZIZ));
            searchMergedLogData.LJ("value", awemeRawAdLIZIZ.getCreativeIdStr());
            searchMergedLogData.LJ("is_ad", "true");
            searchMergedLogData.LJ("search_enter_from_merge", "general_search");
            if (awemeRawAdLIZIZ.getSearchAdData() == null || !awemeRawAdLIZIZ.getSearchAdData().getSearchParamsPassThrough().booleanValue()) {
                searchMergedLogData.LJ("list_item_id", awemeRawAdLIZIZ.getCreativeIdStr());
            }
            if (C877410YNk.LJIILJJIL(awemeRawAdLIZIZ)) {
                searchMergedLogData.LJ("is_other_channel", "effective_ad");
            }
            AdEventData adEventData = awemeRawAdLIZIZ.getAdEventData();
            if (adEventData != null) {
                String listItemKey = adEventData.getListItemKey();
                if ("group_id".equals(listItemKey) && !TextUtils.isEmpty(SearchCardMobHelper.LIZJ(aweme))) {
                    listItemBackup = SearchCardMobHelper.LIZJ(aweme);
                } else if ((listItemKey == null || listItemKey.isEmpty()) && !TextUtils.isEmpty(adEventData.getListItemBackup())) {
                    listItemBackup = adEventData.getListItemBackup();
                }
                if (awemeRawAdLIZIZ.getSearchAdData() == null || !awemeRawAdLIZIZ.getSearchAdData().getSearchParamsPassThrough().booleanValue()) {
                    searchMergedLogData.LJ("list_item_id", listItemBackup);
                }
                String tokenType = adEventData.getTokenType();
                if (!TextUtils.isEmpty(tokenType)) {
                    searchMergedLogData.LJ("token_type", tokenType);
                }
            }
            aweme.setSearchLogData(searchMergedLogData);
        }
        if (aweme.getSearchData() != null && !TextUtils.isEmpty(aweme.getSearchData().getInnerReRankSearchId()) && aweme.getSearchLogData() != null) {
            HashMap map = new HashMap();
            SearchData searchData = aweme.getSearchData();
            if (searchData != null) {
                innerReRankSearchId = searchData.getInnerReRankSearchId();
            } else {
                innerReRankSearchId = null;
            }
            if (!TextUtils.isEmpty(innerReRankSearchId)) {
                SearchData searchData2 = aweme.getSearchData();
                if (searchData2 != null) {
                    innerReRankSearchId2 = searchData2.getInnerReRankSearchId();
                } else {
                    innerReRankSearchId2 = null;
                }
                map.put("search_id", innerReRankSearchId2);
            }
            SearchData searchData3 = aweme.getSearchData();
            if (searchData3 != null) {
                innerReRankImplId = searchData3.getInnerReRankImplId();
            } else {
                innerReRankImplId = null;
            }
            if (!TextUtils.isEmpty(innerReRankImplId)) {
                SearchData searchData4 = aweme.getSearchData();
                if (searchData4 != null) {
                    innerReRankImplId2 = searchData4.getInnerReRankImplId();
                } else {
                    innerReRankImplId2 = null;
                }
                map.put("impr_id", innerReRankImplId2);
            }
            SearchData searchData5 = aweme.getSearchData();
            if (searchData5 != null) {
                innerReRankLogPbStr = searchData5.getInnerReRankLogPbStr();
            } else {
                innerReRankLogPbStr = null;
            }
            if (!TextUtils.isEmpty(innerReRankLogPbStr)) {
                SearchData searchData6 = aweme.getSearchData();
                if (searchData6 != null) {
                    innerReRankLogPbStr2 = searchData6.getInnerReRankLogPbStr();
                }
                map.put("log_pb", innerReRankLogPbStr2);
            }
            SearchMergedLogData searchLogData = aweme.getSearchLogData();
            if (searchLogData != null) {
                searchLogData.LJFF(map);
            }
        }
    }
}
