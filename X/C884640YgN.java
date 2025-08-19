package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchRequestMonitorEvent;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.list.ESCommonListAdapter;
import com.ss.android.ugc.aweme.search.common.list.inner.ECSearchRecyclerView;
import com.ss.android.ugc.aweme.search.common.result.RefreshTrigger;
import com.ss.android.ugc.aweme.search.components.absettings.SearchFilterCostOptExperiment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchCommonTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884640YgN implements InterfaceC1181840gkd {
    public final /* synthetic */ C1182040gkx LIZ;

    @Override // X.InterfaceC1181840gkd
    public final void onPreloadStart() {
        ECSearchResultFragment eCSearchResultFragment;
        ECSearchResultFragment eCSearchResultFragment2 = this.LIZ.e;
        if ((eCSearchResultFragment2 == null || eCSearchResultFragment2.isAdded()) && SearchFilterCostOptExperiment.LIZ("commodity") && (eCSearchResultFragment = this.LIZ.e) != null) {
            C1187770guC.LIZIZ(eCSearchResultFragment).f12089m.LIZIZ(eCSearchResultFragment.getContext(), "commodity");
        }
    }

    public C884640YgN(C1182040gkx c1182040gkx) {
        this.LIZ = c1182040gkx;
    }

    @Override // X.InterfaceC1181840gkd
    public final void LIZJ(final SearchCommodityAggregateResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0YZR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ(response.getItems());
            }
        });
    }

    @Override // X.InterfaceC1181840gkd
    public final void LIZLLL(final SearchCommodityAggregateResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        final C1182040gkx c1182040gkx = this.LIZ;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YZP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                List<SearchAggregateCommodity> itemListOfTopSection;
                int size;
                ECSearchResultFragment eCSearchResultFragment;
                FragmentActivity activity;
                SearchDynamicPatch dynamicPatch;
                List<Aweme> awemeList;
                SearchCommodityDynamicPatch dynamicPatch2;
                List<Aweme> awemeList2;
                SearchCommodityDynamicPatch dynamicPatch3;
                SearchCommodityDynamicPatch dynamicPatch4;
                List<Aweme> awemeList3;
                Aweme aweme;
                SearchDynamicPatch dynamicPatch5;
                List<Aweme> awemeList4;
                SearchCommodityDynamicPatch dynamicPatch6;
                List<Aweme> awemeList5;
                SearchCommodityDynamicPatch dynamicPatch7;
                SearchCommodityDynamicPatch dynamicPatch8;
                List<Aweme> awemeList6;
                Aweme aweme2;
                int size2;
                int size3;
                int size4;
                Integer numValueOf5;
                List<SearchAggregateCommodity> itemListOfTopSection2;
                ECSearchResultFragment eCSearchResultFragment2 = c1182040gkx.e;
                if (eCSearchResultFragment2 != null && !eCSearchResultFragment2.isAdded()) {
                    return;
                }
                if (c1182040gkx.bl1()) {
                    List<SearchAggregateCommodity> items = c1182040gkx.getItems();
                    if (items != null) {
                        size2 = items.size();
                    } else {
                        size2 = 0;
                    }
                    ESCommonList eSCommonList = c1182040gkx.h;
                    if (eSCommonList != null && (itemListOfTopSection2 = eSCommonList.getItemListOfTopSection()) != null) {
                        size3 = itemListOfTopSection2.size();
                    } else {
                        size3 = 0;
                    }
                    List<SearchAggregateCommodity> items2 = response.getItems();
                    if (items2 != null) {
                        size4 = items2.size();
                    } else {
                        size4 = 0;
                    }
                    int i = size2 + size3;
                    if (i != size4) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onChunkFullReceived cur items + topSection size = ");
                        sb.append(i);
                        sb.append(", response items size = ");
                        List<SearchAggregateCommodity> items3 = response.getItems();
                        if (items3 != null) {
                            numValueOf5 = Integer.valueOf(items3.size());
                        } else {
                            numValueOf5 = null;
                        }
                        sb.append(numValueOf5);
                        C1181120gjT.LIZJ("ECSearchRequest", StringBuilderCache.release(sb), null);
                        return;
                    }
                } else {
                    List<SearchAggregateCommodity> items4 = c1182040gkx.getItems();
                    if (items4 != null) {
                        numValueOf = Integer.valueOf(items4.size());
                    } else {
                        numValueOf = null;
                    }
                    List<SearchAggregateCommodity> items5 = response.getItems();
                    if (items5 != null) {
                        numValueOf2 = Integer.valueOf(items5.size());
                    } else {
                        numValueOf2 = null;
                    }
                    if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onChunkFullReceived cur items size = ");
                        List<SearchAggregateCommodity> items6 = c1182040gkx.getItems();
                        if (items6 != null) {
                            numValueOf3 = Integer.valueOf(items6.size());
                        } else {
                            numValueOf3 = null;
                        }
                        sb2.append(numValueOf3);
                        sb2.append(", response items size = ");
                        List<SearchAggregateCommodity> items7 = response.getItems();
                        if (items7 != null) {
                            numValueOf4 = Integer.valueOf(items7.size());
                        } else {
                            numValueOf4 = null;
                        }
                        sb2.append(numValueOf4);
                        C1181120gjT.LIZJ("ECSearchRequest", StringBuilderCache.release(sb2), null);
                        return;
                    }
                }
                final List<SearchAggregateCommodity> items8 = response.getItems();
                List<SearchAggregateCommodity> items9 = c1182040gkx.getItems();
                ESCommonList eSCommonList2 = c1182040gkx.h;
                if (eSCommonList2 != null) {
                    itemListOfTopSection = eSCommonList2.getItemListOfTopSection();
                } else {
                    itemListOfTopSection = null;
                }
                C1182040gkx c1182040gkx2 = c1182040gkx;
                final C884640YgN c884640YgN = this;
                if (items8 != null && items9 != null) {
                    try {
                        if (!items9.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            if (itemListOfTopSection != null) {
                                int i2 = 0;
                                for (Object obj : itemListOfTopSection) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj;
                                    if (i2 < items8.size()) {
                                        SearchAggregateCommodity searchAggregateCommodity2 = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items8, i2);
                                        if (searchAggregateCommodity2 != null && (aweme2 = searchAggregateCommodity2.getAweme()) != null) {
                                            arrayList2.add(aweme2);
                                            searchAggregateCommodity.setAweme(aweme2);
                                        }
                                        SearchCommodityDynamicPatch dynamicPatch9 = searchAggregateCommodity.getDynamicPatch();
                                        if (dynamicPatch9 != null) {
                                            SearchAggregateCommodity searchAggregateCommodity3 = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items8, i2);
                                            if (searchAggregateCommodity3 != null && (dynamicPatch8 = searchAggregateCommodity3.getDynamicPatch()) != null && (awemeList6 = dynamicPatch8.getAwemeList()) != null) {
                                                for (Aweme aweme3 : awemeList6) {
                                                    Intrinsics.checkNotNull(aweme3);
                                                    arrayList.add(aweme3);
                                                }
                                            }
                                            SearchAggregateCommodity searchAggregateCommodity4 = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items8, i2);
                                            if (searchAggregateCommodity4 != null && (dynamicPatch7 = searchAggregateCommodity4.getDynamicPatch()) != null) {
                                                awemeList5 = dynamicPatch7.getAwemeList();
                                            } else {
                                                awemeList5 = null;
                                            }
                                            dynamicPatch9.setAwemeList(awemeList5);
                                        }
                                        DynamicCardData dynamicCardData = searchAggregateCommodity.getDynamicCardData();
                                        if (dynamicCardData != null && (dynamicPatch5 = dynamicCardData.getDynamicPatch()) != null) {
                                            SearchAggregateCommodity searchAggregateCommodity5 = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items8, i2);
                                            if (searchAggregateCommodity5 != null && (dynamicPatch6 = searchAggregateCommodity5.getDynamicPatch()) != null) {
                                                awemeList4 = dynamicPatch6.getAwemeList();
                                            } else {
                                                awemeList4 = null;
                                            }
                                            dynamicPatch5.setAwemeList(awemeList4);
                                        }
                                    }
                                    i2 = i3;
                                }
                                size = itemListOfTopSection.size();
                            } else {
                                size = 0;
                            }
                            int i4 = 0;
                            for (SearchAggregateCommodity searchAggregateCommodity6 : items9) {
                                int i5 = i4 + 1;
                                int i6 = i4 + size;
                                if (i6 < items8.size()) {
                                    SearchAggregateCommodity searchAggregateCommodity7 = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items8, i6);
                                    if (searchAggregateCommodity7 != null && (aweme = searchAggregateCommodity7.getAweme()) != null) {
                                        arrayList2.add(aweme);
                                        searchAggregateCommodity6.setAweme(aweme);
                                    }
                                    SearchCommodityDynamicPatch dynamicPatch10 = searchAggregateCommodity6.getDynamicPatch();
                                    if (dynamicPatch10 != null) {
                                        SearchAggregateCommodity searchAggregateCommodity8 = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items8, i6);
                                        if (searchAggregateCommodity8 != null && (dynamicPatch4 = searchAggregateCommodity8.getDynamicPatch()) != null && (awemeList3 = dynamicPatch4.getAwemeList()) != null) {
                                            for (Aweme aweme4 : awemeList3) {
                                                Intrinsics.checkNotNull(aweme4);
                                                arrayList.add(aweme4);
                                            }
                                        }
                                        SearchAggregateCommodity searchAggregateCommodity9 = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items8, i6);
                                        if (searchAggregateCommodity9 != null && (dynamicPatch3 = searchAggregateCommodity9.getDynamicPatch()) != null) {
                                            awemeList2 = dynamicPatch3.getAwemeList();
                                        } else {
                                            awemeList2 = null;
                                        }
                                        dynamicPatch10.setAwemeList(awemeList2);
                                    }
                                    DynamicCardData dynamicCardData2 = searchAggregateCommodity6.getDynamicCardData();
                                    if (dynamicCardData2 != null && (dynamicPatch = dynamicCardData2.getDynamicPatch()) != null) {
                                        SearchAggregateCommodity searchAggregateCommodity10 = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items8, i6);
                                        if (searchAggregateCommodity10 != null && (dynamicPatch2 = searchAggregateCommodity10.getDynamicPatch()) != null) {
                                            awemeList = dynamicPatch2.getAwemeList();
                                        } else {
                                            awemeList = null;
                                        }
                                        dynamicPatch.setAwemeList(awemeList);
                                    }
                                }
                                i4 = i5;
                            }
                            if (C014H.LJ() && (eCSearchResultFragment = c1182040gkx2.e) != null && (activity = eCSearchResultFragment.getActivity()) != null) {
                                ISearchBusinessService.LIZ.getClass();
                                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                                if (iSearchBusinessServiceLIZIZ != null) {
                                    iSearchBusinessServiceLIZIZ.LJJIFFI(activity, arrayList2, arrayList);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.ECSearchResultListViewModel$performanceOptListener$1$onChunkFullReceived$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.0YZQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c884640YgN.LJ(items8);
                    }
                });
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        });
    }

    public final void LJ(List<SearchAggregateCommodity> list) {
        boolean z;
        Object next;
        List<SearchAggregateCommodity> items;
        String cardTypeName;
        String cardSlotType;
        String cardTypeName2;
        String cardSlotType2;
        ESCommonListAdapter eSCommonListAdapter;
        String searchSource;
        String searchEnterFromPage;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        String searchSource2;
        SearchResultParam searchResultParam3;
        SearchResultParam searchResultParam4;
        ECSearchResultFragment eCSearchResultFragment = this.LIZ.e;
        if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
            z = true;
        } else {
            z = false;
        }
        String searchEnterFromPage2 = null;
        if (z) {
            ECSearchRequestMonitorEvent eCSearchRequestMonitorEvent = new ECSearchRequestMonitorEvent();
            eCSearchRequestMonitorEvent.LJJI("request_type", String.valueOf((Object) 1));
            ECSearchParam eCSearchParam = this.LIZ.d;
            if (eCSearchParam != null && (searchResultParam4 = eCSearchParam.getSearchResultParam()) != null) {
                searchSource2 = searchResultParam4.getSearchSource();
            } else {
                searchSource2 = null;
            }
            eCSearchRequestMonitorEvent.LJJI("search_source", searchSource2);
            ECSearchParam eCSearchParam2 = this.LIZ.d;
            if (eCSearchParam2 != null && (searchResultParam3 = eCSearchParam2.getSearchResultParam()) != null) {
                searchEnterFromPage2 = searchResultParam3.getSearchEnterFromPage();
            }
            eCSearchRequestMonitorEvent.LJJIJIIJI(searchEnterFromPage2);
            eCSearchRequestMonitorEvent.LJJI("check_error_type", "1005");
            eCSearchRequestMonitorEvent.post();
            return;
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((SearchAggregateCommodity) next).getRefId(), "ecom_search_marketing_banner")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) next;
            if (searchAggregateCommodity != null && (items = this.LIZ.getItems()) != null) {
                final C1182040gkx c1182040gkx = this.LIZ;
                int i = 0;
                for (Object obj : items) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SearchAggregateCommodity searchAggregateCommodity2 = (SearchAggregateCommodity) obj;
                    if (Intrinsics.areEqual(searchAggregateCommodity2.getRefId(), "ecom_search_marketing_banner")) {
                        SearchCommodityDynamicPatch dynamicPatch = searchAggregateCommodity2.getDynamicPatch();
                        if (dynamicPatch != null) {
                            cardTypeName = dynamicPatch.getCardTypeName();
                        } else {
                            cardTypeName = null;
                        }
                        if (Intrinsics.areEqual(cardTypeName, "ecom_search_marketing_banner")) {
                            SearchShopWindowControlInfo controlInfo = searchAggregateCommodity2.getControlInfo();
                            if (controlInfo != null) {
                                cardSlotType = controlInfo.getCardSlotType();
                            } else {
                                cardSlotType = null;
                            }
                            if (Intrinsics.areEqual(cardSlotType, "ecom_search_marketing_banner")) {
                                SearchCommodityDynamicPatch dynamicPatch2 = searchAggregateCommodity.getDynamicPatch();
                                if (dynamicPatch2 != null) {
                                    cardTypeName2 = dynamicPatch2.getCardTypeName();
                                } else {
                                    cardTypeName2 = null;
                                }
                                if (Intrinsics.areEqual(cardTypeName2, "ecom_search_marketing_banner")) {
                                    SearchShopWindowControlInfo controlInfo2 = searchAggregateCommodity.getControlInfo();
                                    if (controlInfo2 != null) {
                                        cardSlotType2 = controlInfo2.getCardSlotType();
                                    } else {
                                        cardSlotType2 = null;
                                    }
                                    if (!Intrinsics.areEqual(cardSlotType2, "ecom_search_marketing_banner")) {
                                        if (!Intrinsics.areEqual(searchAggregateCommodity2.getCurrentSearchId(), searchAggregateCommodity.getCurrentSearchId())) {
                                            ECSearchRequestMonitorEvent eCSearchRequestMonitorEvent2 = new ECSearchRequestMonitorEvent();
                                            eCSearchRequestMonitorEvent2.LJJI("request_type", String.valueOf((Object) 1));
                                            ECSearchParam eCSearchParam3 = c1182040gkx.d;
                                            if (eCSearchParam3 != null && (searchResultParam2 = eCSearchParam3.getSearchResultParam()) != null) {
                                                searchSource = searchResultParam2.getSearchSource();
                                            } else {
                                                searchSource = null;
                                            }
                                            eCSearchRequestMonitorEvent2.LJJI("search_source", searchSource);
                                            ECSearchParam eCSearchParam4 = c1182040gkx.d;
                                            if (eCSearchParam4 != null && (searchResultParam = eCSearchParam4.getSearchResultParam()) != null) {
                                                searchEnterFromPage = searchResultParam.getSearchEnterFromPage();
                                            } else {
                                                searchEnterFromPage = null;
                                            }
                                            eCSearchRequestMonitorEvent2.LJJIJIIJI(searchEnterFromPage);
                                            eCSearchRequestMonitorEvent2.LJJI("check_error_type", "1006");
                                            eCSearchRequestMonitorEvent2.post();
                                        }
                                        searchAggregateCommodity2.setDynamicPatch(searchAggregateCommodity.getDynamicPatch());
                                        SearchShopWindowControlInfo controlInfo3 = searchAggregateCommodity2.getControlInfo();
                                        if (controlInfo3 != null) {
                                            controlInfo3.setCardSlotType("");
                                        }
                                        searchAggregateCommodity2.setBannerNeedAnim(true);
                                        ESCommonList eSCommonList = c1182040gkx.h;
                                        if (eSCommonList != null && (eSCommonListAdapter = eSCommonList.b) != null) {
                                            eSCommonListAdapter.notifyItemChanged(i);
                                        }
                                        if (i == 0) {
                                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YgO
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    ECSearchRecyclerView eCSearchRecyclerView;
                                                    ESCommonList eSCommonList2 = c1182040gkx.h;
                                                    if (eSCommonList2 != null && (eCSearchRecyclerView = eSCommonList2.a) != null) {
                                                        eCSearchRecyclerView.scrollToPosition(0);
                                                    }
                                                }
                                            });
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i = i2;
                }
            }
        }
    }

    @Override // X.InterfaceC1181840gkd
    public final void LIZ(final SearchCommodityAggregateResponse response, final String str) {
        Intrinsics.checkNotNullParameter(response, "response");
        final C1182040gkx c1182040gkx = this.LIZ;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YgQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ESCommonList eSCommonList;
                InterfaceC881890Ybw topSectionManager;
                int size;
                ESCommonList eSCommonList2;
                InterfaceC881890Ybw topSectionManager2;
                ECSearchResultFragment eCSearchResultFragment = c1182040gkx.e;
                boolean z = true;
                if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
                    return;
                }
                String str2 = str;
                SearchCommodityAggregateResponse searchCommodityAggregateResponse = response;
                C1182040gkx c1182040gkx2 = c1182040gkx;
                try {
                    SearchCommonTools.LIZJ = true;
                    if (Intrinsics.areEqual("sort_and_filter", str2)) {
                        List<SearchAggregateCommodity> items = searchCommodityAggregateResponse.getItems();
                        if (items != null) {
                            Iterator<T> it = items.iterator();
                            while (it.hasNext()) {
                                ((SearchAggregateCommodity) it.next()).setPreBindData(Boolean.TRUE);
                            }
                        }
                        if (searchCommodityAggregateResponse.getItems() != null && (!r0.isEmpty())) {
                            ECSearchResultFragment eCSearchResultFragment2 = c1182040gkx2.e;
                            if (eCSearchResultFragment2 != null) {
                                C1187770guC.LIZIZ(eCSearchResultFragment2).Yk1();
                            }
                            List<SearchAggregateCommodity> items2 = c1182040gkx2.getItems();
                            if (items2 != null) {
                                size = items2.size();
                            } else {
                                size = 0;
                            }
                            ESCommonList eSCommonList3 = c1182040gkx2.h;
                            if (eSCommonList3 == null || eSCommonList3.getTopSectionManager() == null) {
                                if (size <= 0 && (eSCommonList2 = c1182040gkx2.h) != null) {
                                    eSCommonList2.LJFF(searchCommodityAggregateResponse.getItems(), false);
                                }
                                ESCommonList eSCommonList4 = c1182040gkx2.h;
                                if (eSCommonList4 != null) {
                                    if (size <= 0) {
                                        z = false;
                                    }
                                    eSCommonList4.LIZLLL(searchCommodityAggregateResponse.getItems(), z);
                                }
                            } else {
                                ESCommonList eSCommonList5 = c1182040gkx2.h;
                                if (eSCommonList5 != null && (topSectionManager2 = eSCommonList5.getTopSectionManager()) != null) {
                                    topSectionManager2.NJ(searchCommodityAggregateResponse.getItems());
                                }
                            }
                        }
                    } else if (Intrinsics.areEqual("guide_search", str2) && ((!C220500mO.LIZ || !c1182040gkx2.bl1() || (eSCommonList = c1182040gkx2.h) == null || (topSectionManager = eSCommonList.getTopSectionManager()) == null || !topSectionManager.rv0() || !c1182040gkx2.cl1()) && c1182040gkx2.c.getValue() != RefreshTrigger.SearchPullRefresh && searchCommodityAggregateResponse.getGuideSearchWordsV2() != null)) {
                        c1182040gkx2.r.postValue(searchCommodityAggregateResponse);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.ECSearchResultListViewModel$performanceOptListener$1$onChunkPatchReceived$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    @Override // X.InterfaceC1181840gkd
    public final void LIZIZ(String str, SearchCommodityAggregateResponse response, String str2) {
        Intrinsics.checkNotNullParameter(response, "response");
        ECSearchResultFragment eCSearchResultFragment = this.LIZ.e;
        if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
            return;
        }
        try {
            ECSearchResultFragment eCSearchResultFragment2 = this.LIZ.e;
            if (eCSearchResultFragment2 != null) {
                if (!Intrinsics.areEqual("patch", str) || Intrinsics.areEqual("sort_and_filter", str2)) {
                    C1187770guC.LIZIZ(eCSearchResultFragment2).f12089m.LIZJ = true;
                } else {
                    Intrinsics.areEqual("guide_search", str2);
                }
            } else {
                eCSearchResultFragment2 = null;
            }
            Result.m1866constructorimpl(eCSearchResultFragment2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.ECSearchResultListViewModel$performanceOptListener$1", "onChunkMonitor", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
