package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.0YyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895770YyK extends SearchGeneralFeedModel implements C0LMX {
    public boolean j;
    public int k;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel, X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC888670Yms
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((FeedModel) t2).hasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        AwemeRawAd awemeRawAdLIZIZ;
        List<FeedStructModel> items = getItems();
        if (items != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) LJJIIJ(items)).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof SearchLiveStruct) {
                    SearchLiveStruct searchLiveStruct = (SearchLiveStruct) next;
                    if (searchLiveStruct.getLiveAweme() != null) {
                        Aweme liveAweme = searchLiveStruct.getLiveAweme();
                        if (liveAweme.isAd() && C861680XkR.LIZ() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveAweme)) != null && awemeRawAdLIZIZ.getLogExtra() != null && awemeRawAdLIZIZ.getCreativeIdStr() != null) {
                            SearchMergedLogData searchMergedLogData = new SearchMergedLogData();
                            searchMergedLogData.LJ("pipeline_version", ProfileManager.VERSION);
                            searchMergedLogData.LJ("search_result_id", awemeRawAdLIZIZ.getCreativeIdStr());
                            searchMergedLogData.LJ("value", awemeRawAdLIZIZ.getCreativeIdStr());
                            searchMergedLogData.LJ("is_ad", "true");
                            searchMergedLogData.LJ("search_enter_from_merge", "search_result_live");
                            liveAweme.setSearchLogData(searchMergedLogData);
                        }
                        arrayList.add(liveAweme);
                    } else if (searchLiveStruct.getReplayAweme() != null) {
                        arrayList.add(searchLiveStruct.getReplayAweme());
                    }
                }
                if ((next instanceof SearchDynamicPatch) && (awemeList = (dynamicPatch = (DynamicPatch) next).getAwemeList()) != null && !awemeList.isEmpty()) {
                    arrayList.add(dynamicPatch.getAwemeList().get(0));
                }
            }
            return arrayList;
        }
        return null;
    }

    public C895770YyK(CachalotContext cachalotContext) {
        super(cachalotContext);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel, X.C0G80
    public final /* bridge */ /* synthetic */ void handleData(C898510Z6o c898510Z6o) {
        handleData(c898510Z6o);
    }

    public static List LJJIIJ(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BusinessDataItem businessDataItem = ((FeedStructModel) it.next()).getBusinessDataItem();
            if (businessDataItem != null) {
                arrayList.add(businessDataItem.getData());
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC888670Yms
    public final void loadMoreList(Object... objArr) throws JSONException {
        String searchEnterFromPage;
        this.j = false;
        String strLJIILIIL = LJIILIIL(objArr);
        SearchResultParam searchResultParam = this.e;
        if (searchResultParam == null || (searchEnterFromPage = searchResultParam.getSearchEnterFromPage()) == null) {
            searchEnterFromPage = "";
        }
        LJJIIZ(10L, strLJIILIIL, searchEnterFromPage, LJIL());
        C0Z2L.LJ();
        C1184950gpe.LIZJ(9, this.e, LJIILIIL(objArr), isDataEmpty(), false);
    }

    @Override // X.AbstractC888670Yms
    public final void refreshList(Object... objArr) throws JSONException {
        String searchEnterFromPage;
        this.j = true;
        String strLJIILIIL = LJIILIIL(objArr);
        SearchResultParam searchResultParam = this.e;
        if (searchResultParam == null || (searchEnterFromPage = searchResultParam.getSearchEnterFromPage()) == null) {
            searchEnterFromPage = "";
        }
        LJJIIZ(0L, strLJIILIIL, searchEnterFromPage, "");
        C1184950gpe.LIZJ(9, this.e, LJIILIIL(objArr), true, false);
        C0Z2L.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel
    /* renamed from: LJJ */
    public final void handleData(C898510Z6o c898510Z6o) throws JSONException {
        if (this.j) {
            this.k = 0;
        }
        if (this.a == 1) {
            C0Z2L.LIZLLL();
        }
        super.handleData(c898510Z6o);
        List<FeedStructModel> items = getItems();
        if (items != null) {
            Iterator it = ((ArrayList) LJJIIJ(items)).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof SearchLiveStruct) {
                    SearchLiveStruct searchLiveStruct = (SearchLiveStruct) next;
                    if (searchLiveStruct.getLiveAweme() != null) {
                        AwemeService.LJIJI().LLIIIZ(searchLiveStruct.getLiveAweme());
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel
    public final void LJJI(FeedModel feedModel) {
        SearchLiveStruct searchLiveStruct;
        if (feedModel == null) {
            return;
        }
        super.LJJI(feedModel);
        List<FeedStructModel> flatList = feedModel.getFlatList();
        for (FeedStructModel feedStructModel : flatList) {
            BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
            if (businessDataItem != null) {
                Object data = businessDataItem.getData();
                if ((data instanceof SearchLiveStruct) && (searchLiveStruct = (SearchLiveStruct) data) != null) {
                    if (!searchLiveStruct.isSearchLiveCrad()) {
                        feedStructModel.removeSelf(false);
                    } else {
                        if (searchLiveStruct.getLiveAweme() != null) {
                            searchLiveStruct.getLiveAweme().setRequestId(this.h);
                        }
                        if (searchLiveStruct.getReplayAweme() != null) {
                            searchLiveStruct.getReplayAweme().setRequestId(this.h);
                        }
                        searchLiveStruct.setLogPbBean(feedModel.getLogPb());
                        searchLiveStruct.rank = this.k;
                    }
                }
                this.k++;
            }
        }
        List listLJJIIJ = LJJIIJ(flatList);
        int i = this.a;
        if (i != 1) {
            if (i == 4) {
                if (this.mData == 0) {
                    return;
                }
                boolean zIsEmpty = CollectionUtils.isEmpty(listLJJIIJ);
                this.b = zIsEmpty;
                if (zIsEmpty) {
                    C895930Yya.LIZ();
                } else {
                    C895930Yya.LIZIZ();
                    C875860YHl.LJI(listLJJIIJ);
                }
            }
        } else {
            if (CollectionUtils.isEmpty(listLJJIIJ)) {
                C895930Yya.LIZ();
            } else {
                C895930Yya.LIZIZ();
            }
            C875860YHl.LJI(listLJJIIJ);
        }
        SearchAdDataUtils.handleLiveTabReceived(listLJJIIJ);
        C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(this.e);
        c1184960gpfLIZIZ.LIZJ(flatList.size());
        c1184960gpfLIZIZ.LIZ();
    }

    public final void LJJIIZ(final long j, final String str, final String str2, final String str3) {
        AbstractCallableC897150Z1i abstractCallableC897150Z1i = new AbstractCallableC897150Z1i() { // from class: X.0Yyj
            public final /* synthetic */ int f = 20;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00d9  */
            @Override // X.AbstractCallableC897150Z1i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZJ() {
                /*
                    Method dump skipped, instructions count: 236
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C896020Yyj.LIZJ():java.lang.Object");
            }
        };
        this.f = abstractCallableC897150Z1i;
        abstractCallableC897150Z1i.b = this.e;
        C1008460cEz.LIZIZ().LIZ(this.mHandler, abstractCallableC897150Z1i, 0);
    }
}
