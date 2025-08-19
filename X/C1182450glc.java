package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.ViewOffsetBehavior;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.common.result.WrapContentStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.mob.SearchResultsFormatChangeEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0glc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182450glc implements InterfaceC1182630glu {
    public final RecyclerView LIZ;
    public final Fragment LIZIZ;
    public final C1182040gkx LIZJ;
    public final InterfaceC1182790gmA LIZLLL;
    public final AppBarLayout LJ;
    public boolean LJFF = true;
    public int LJI;

    @Override // X.InterfaceC1182630glu
    public final int LIZIZ() {
        return 0;
    }

    @Override // X.InterfaceC1182630glu
    public final void LJFF(boolean z) {
    }

    @Override // X.InterfaceC1182630glu
    public final View LJI() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1182630glu
    public final Fragment getFragment() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1182630glu
    public final RecyclerView getRecyclerView() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1182630glu
    public final View LIZLLL() {
        Fragment fragment = this.LIZIZ;
        if (fragment != null) {
            return fragment.getView();
        }
        return null;
    }

    @Override // X.InterfaceC1182630glu
    public final Integer getFilterOffsetPanY(View feedView) {
        Intrinsics.checkNotNullParameter(feedView, "feedView");
        C1182940gmP c1182940gmPLIZIZ = C1182930gmO.LIZIZ(this.LIZIZ);
        if (c1182940gmPLIZIZ.isCustomPanY(feedView)) {
            return Integer.valueOf(c1182940gmPLIZIZ.getCustomFilterPanelOffset(feedView));
        }
        return null;
    }

    @Override // X.InterfaceC1182630glu
    public final void LJ(C1182750gm6 param) {
        ECSearchParam eCSearchParam;
        String keyword;
        String searchFrom;
        String enterFrom;
        String enterFromSecond;
        SearchResultParam searchResultParam;
        Intrinsics.checkNotNullParameter(param, "param");
        C1182040gkx c1182040gkx = this.LIZJ;
        String enterFrom2 = null;
        if (c1182040gkx != null) {
            eCSearchParam = c1182040gkx.d;
        } else {
            eCSearchParam = null;
        }
        SearchResultsFormatChangeEvent searchResultsFormatChangeEvent = new SearchResultsFormatChangeEvent();
        searchResultsFormatChangeEvent.LJJI("format", param.LIZ);
        searchResultsFormatChangeEvent.LJJI("pre_format", param.LIZIZ);
        searchResultsFormatChangeEvent.LJJLL(C1171180gTR.LIZIZ(0));
        if (eCSearchParam != null) {
            keyword = eCSearchParam.getKeyword();
        } else {
            keyword = null;
        }
        searchResultsFormatChangeEvent.LJJZ(keyword);
        if (eCSearchParam != null && (searchResultParam = eCSearchParam.getSearchResultParam()) != null) {
            searchFrom = searchResultParam.getSearchFrom();
        } else {
            searchFrom = null;
        }
        searchResultsFormatChangeEvent.LJJJLZIJ(searchFrom);
        if (eCSearchParam != null) {
            enterFrom = eCSearchParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchResultsFormatChangeEvent.LJJIJIIJI(enterFrom);
        if (eCSearchParam != null) {
            enterFromSecond = eCSearchParam.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchResultsFormatChangeEvent.LJJJLL(enterFromSecond);
        if (eCSearchParam != null) {
            enterFrom2 = eCSearchParam.getEnterFrom();
        }
        searchResultsFormatChangeEvent.LJLIIIL(enterFrom2);
        searchResultsFormatChangeEvent.post();
        InterfaceC1182790gmA interfaceC1182790gmA = this.LIZLLL;
        if (interfaceC1182790gmA != null) {
            interfaceC1182790gmA.LIZ(param.LIZ);
        }
    }

    @Override // X.InterfaceC1182630glu
    public final void LIZJ(SearchResultParam searchResultParam) {
        Object searchResultShowEventListener$default;
        InterfaceC1182810gmC interfaceC1182810gmC;
        SearchResultParam searchResultParam2;
        boolean z;
        int i;
        List<JSONObject> filterOptionTotalList;
        ECSearchParam eCSearchParam;
        SearchResultParam searchResultParam3;
        CommodityResultParam commodityResultParam;
        String sortParams;
        SearchResultParam searchResultParam4;
        CommodityResultParam commodityResultParam2;
        SearchResultParam searchResultParam5;
        CommodityResultParam commodityResultParam3;
        SearchResultParam searchResultParam6;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        C1182040gkx c1182040gkx = this.LIZJ;
        if (c1182040gkx != null) {
            c1182040gkx.A = searchResultParam.getCommodityResultParam();
            c1182040gkx.f3009m.originalSearchId = c1182040gkx.s;
            ECSearchParam eCSearchParam2 = c1182040gkx.d;
            if (eCSearchParam2 != null && (searchResultParam6 = eCSearchParam2.getSearchResultParam()) != null) {
                searchResultParam6.setOriginSearchId(c1182040gkx.s);
            }
            ECSearchParam eCSearchParam3 = c1182040gkx.d;
            if (eCSearchParam3 != null && (searchResultParam5 = eCSearchParam3.getSearchResultParam()) != null && (commodityResultParam3 = searchResultParam5.getCommodityResultParam()) != null) {
                commodityResultParam3.setOriginSearchId(c1182040gkx.s);
            }
            CommodityResultParam commodityResultParam4 = searchResultParam.getCommodityResultParam();
            if (commodityResultParam4 != null && (sortParams = commodityResultParam4.getSortParams()) != null) {
                c1182040gkx.f3009m.sortParams = sortParams;
                ECSearchParam eCSearchParam4 = c1182040gkx.d;
                if (eCSearchParam4 != null && (searchResultParam4 = eCSearchParam4.getSearchResultParam()) != null && (commodityResultParam2 = searchResultParam4.getCommodityResultParam()) != null) {
                    commodityResultParam2.setSortParams(sortParams);
                }
            }
            CommodityResultParam commodityResultParam5 = searchResultParam.getCommodityResultParam();
            if (commodityResultParam5 != null && (filterOptionTotalList = commodityResultParam5.getFilterOptionTotalList()) != null && (eCSearchParam = c1182040gkx.d) != null && (searchResultParam3 = eCSearchParam.getSearchResultParam()) != null && (commodityResultParam = searchResultParam3.getCommodityResultParam()) != null) {
                commodityResultParam.setFilterOptionTotalList(filterOptionTotalList);
            }
            ECSearchResultFragment eCSearchResultFragment = c1182040gkx.e;
            if (eCSearchResultFragment != null) {
                ECSearchRequestParam eCSearchRequestParam = c1182040gkx.f3009m;
                FilterViewModel filterViewModelLIZIZ = C1187770guC.LIZIZ(eCSearchResultFragment);
                if (filterViewModelLIZIZ != null) {
                    z = filterViewModelLIZIZ.b;
                } else {
                    z = false;
                }
                eCSearchRequestParam.hasSideBar = z;
                ECSearchRequestParam eCSearchRequestParam2 = c1182040gkx.f3009m;
                FilterViewModel filterViewModelLIZIZ2 = C1187770guC.LIZIZ(eCSearchResultFragment);
                if (filterViewModelLIZIZ2 != null) {
                    i = filterViewModelLIZIZ2.c;
                } else {
                    i = 0;
                }
                eCSearchRequestParam2.subBoardWidth = i;
            }
            String searchFrom = searchResultParam.getSearchFrom();
            if (searchFrom != null) {
                c1182040gkx.f3009m.searchSource = searchFrom;
                ECSearchParam eCSearchParam5 = c1182040gkx.d;
                if (eCSearchParam5 != null && (searchResultParam2 = eCSearchParam5.getSearchResultParam()) != null) {
                    searchResultParam2.setSearchFrom(searchFrom);
                }
            }
            c1182040gkx.f3009m.cursor = 0;
            c1182040gkx.il1(null);
            C1182800gmB c1182800gmBLJI = C1182480glf.LJI(C1182480glf.LIZ, 18, null, null, 6);
            if (c1182800gmBLJI != null) {
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null) {
                    searchResultShowEventListener$default = ICommodityBusinessService.DefaultImpls.getSearchResultShowEventListener$default(iCommodityBusinessServiceLIZ, null, 1, null);
                } else {
                    searchResultShowEventListener$default = null;
                }
                if (searchResultShowEventListener$default instanceof InterfaceC1182810gmC) {
                    interfaceC1182810gmC = (InterfaceC1182810gmC) searchResultShowEventListener$default;
                } else {
                    interfaceC1182810gmC = null;
                }
                c1182800gmBLJI.LJJIJIIJI = interfaceC1182810gmC;
            }
            ECSearchRequestViewModel eCSearchRequestViewModel = c1182040gkx.n;
            if (eCSearchRequestViewModel != null) {
                ECSearchRequestParam reqParam = c1182040gkx.f3009m;
                Intrinsics.checkNotNullParameter(reqParam, "reqParam");
                eCSearchRequestViewModel.c = reqParam;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendSearchRequest on sort,keyword:");
            sb.append(c1182040gkx.f3009m.keyword);
            sb.append(",searchSource:");
            sb.append(c1182040gkx.f3009m.searchSource);
            sb.append(",cursor:");
            sb.append(c1182040gkx.f3009m.cursor);
            C1181120gjT.LIZLLL("ECSearchRequest", StringBuilderCache.release(sb));
            ECSearchRequestViewModel eCSearchRequestViewModel2 = c1182040gkx.n;
            if (eCSearchRequestViewModel2 != null) {
                eCSearchRequestViewModel2.fl1(1, null);
            }
        }
        Fragment fragment = this.LIZIZ;
        if (fragment != null && fragment.isAdded()) {
            Fragment fragment2 = this.LIZIZ;
            if (fragment2 instanceof ECSearchResultFragment) {
                Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.ECSearchResultFragment");
                ((ECSearchResultFragment) fragment2).L.hideKiwiSheetWindow();
            }
        }
    }

    @Override // X.InterfaceC1182630glu
    public final void LIZ(int i, boolean z) {
        LJII(i, z);
    }

    public final void LJII(int i, boolean z) {
        List<SearchAggregateCommodity> itemListOfTopSection;
        List<SearchAggregateCommodity> items;
        RecyclerView.Adapter adapter;
        AppBarLayout appBarLayout;
        Integer resultType;
        WrapContentStaggeredGridLayoutManager wrapContentStaggeredGridLayoutManager;
        C1182040gkx c1182040gkx;
        ViewOffsetBehavior viewOffsetBehavior;
        CoordinatorLayout.LayoutParams layoutParams;
        ESCommonList eSCommonList;
        this.LJI = i;
        this.LJFF = z;
        C1182040gkx c1182040gkx2 = this.LIZJ;
        Object layoutManager = null;
        if (c1182040gkx2 != null && (eSCommonList = c1182040gkx2.h) != null) {
            itemListOfTopSection = eSCommonList.getItemListOfTopSection();
        } else {
            itemListOfTopSection = null;
        }
        if (C1170940gT3.LIZ(itemListOfTopSection)) {
            return;
        }
        C1182040gkx c1182040gkx3 = this.LIZJ;
        if (c1182040gkx3 != null) {
            items = c1182040gkx3.getItems();
        } else {
            items = null;
        }
        if (C1170940gT3.LIZ(items)) {
            return;
        }
        RecyclerView recyclerView = this.LIZ;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof InterfaceC881850Ybs) && (c1182040gkx = this.LIZJ) != null && c1182040gkx.bl1()) {
            RecyclerView recyclerView2 = this.LIZ;
            if (recyclerView2 != null) {
                recyclerView2.stopScroll();
            }
            AppBarLayout appBarLayout2 = this.LJ;
            if (appBarLayout2 != null) {
                ViewGroup.LayoutParams layoutParams2 = appBarLayout2.getLayoutParams();
                if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                    layoutManager = layoutParams.getBehavior();
                }
                if ((layoutManager instanceof AppBarLayout.Behavior) && (viewOffsetBehavior = (ViewOffsetBehavior) layoutManager) != null) {
                    viewOffsetBehavior.setTopAndBottomOffset(-i);
                    appBarLayout2.requestLayout();
                }
            }
            RecyclerView recyclerView3 = this.LIZ;
            if (recyclerView3 != null) {
                recyclerView3.scrollToPosition(0);
                return;
            }
            return;
        }
        if (items != null) {
            int size = items.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(items, i2);
                if (searchAggregateCommodity != null && (resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 22) {
                    if (i2 >= 0) {
                        RecyclerView recyclerView4 = this.LIZ;
                        if (recyclerView4 != null) {
                            recyclerView4.stopScroll();
                        }
                        RecyclerView recyclerView5 = this.LIZ;
                        if (recyclerView5 != null) {
                            layoutManager = recyclerView5.getLayoutManager();
                        }
                        if ((layoutManager instanceof WrapContentStaggeredGridLayoutManager) && (wrapContentStaggeredGridLayoutManager = (WrapContentStaggeredGridLayoutManager) layoutManager) != null) {
                            wrapContentStaggeredGridLayoutManager.i = true;
                            wrapContentStaggeredGridLayoutManager.scrollToPositionWithOffset(i2, i);
                        }
                    }
                } else {
                    i2++;
                }
            }
        }
        if (!this.LJFF || (appBarLayout = this.LJ) == null) {
            return;
        }
        appBarLayout.setExpanded(false, false);
    }

    public C1182450glc(RecyclerView recyclerView, Fragment fragment, C1182040gkx c1182040gkx, C1182620glt c1182620glt, AppBarLayout appBarLayout) {
        this.LIZ = recyclerView;
        this.LIZIZ = fragment;
        this.LIZJ = c1182040gkx;
        this.LIZLLL = c1182620glt;
        this.LJ = appBarLayout;
    }
}
