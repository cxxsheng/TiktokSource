package X;

import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.crossplatform.SearchMonitorServiceImplDelegate;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.mob.SearchMaskVmParams;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.SearchNilText;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedPresenter;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchTagMobViewModel;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.helper.SearchWordTypeManager;
import com.ss.android.ugc.aweme.search.model.FilterViewShowViewModel;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0ZCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC900130ZCu extends SearchFeedBusinessFragment implements C0YWK, ITabFeed {
    public TabFeedModel C1;
    public int H1;
    public SearchGeneralFeedPresenter<?> y1;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/SearchFeedOriginalFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchFeedOriginalFragment";
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final boolean mD() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void n() {
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final TabFeedModel Ig() {
        return this.C1;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final int getPageIndex() {
        return this.H1;
    }

    public final SearchGeneralFeedPresenter<?> hW() {
        SearchGeneralFeedPresenter<?> searchGeneralFeedPresenter = this.y1;
        if (searchGeneralFeedPresenter != null) {
            return searchGeneralFeedPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    @Override // X.C0Z56
    public final void RD() {
        String str;
        C0ZCB c0zcb;
        TabFeedModel tabFeedModel = this.C1;
        if (tabFeedModel != null && (str = tabFeedModel.tabType) != null && (c0zcb = (C0ZCB) this.G.getValue()) != null) {
            c0zcb.Zk1(str, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void ZV() {
        super.ZV();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ZCC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(this.a.getActivity());
                    When when = When.SEARCH_RESULT_PAGE_REFRESH_FINISH;
                    TabFeedModel tabFeedModel = this.a.C1;
                    if (tabFeedModel == null || (str = tabFeedModel.tabType) == null) {
                        str = "";
                    }
                    c1169800gRDLIZ.LIZJ(when, new C0ZC8(str));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (C3255017y.LIZ && this.y1 != null) {
            hW().unBindView();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (!C3255017y.LIZ && this.y1 != null) {
            hW().unBindView();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0G80] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, X.C0Z51
    public final void showLoadEmpty() {
        SearchApiResult searchApiResult;
        FeedModel feedModel;
        SearchNilInfo searchNilInfo;
        SearchNilText searchNilText;
        if (hW().getModel() != 0) {
            C0ZAU c0zau = (C0ZAU) this.u1.getValue();
            ?? model = hW().getModel();
            if (model != 0 && (feedModel = (FeedModel) model.getData()) != null) {
                Gson gson = C898070Z4w.LIZ;
                searchApiResult = new SearchApiResult();
                GlobalDoodleConfig globalDoodleConfigLJIIIIZZ = C898070Z4w.LJIIIIZZ(feedModel);
                if (globalDoodleConfigLJIIIIZZ != null) {
                    searchNilInfo = globalDoodleConfigLJIIIIZZ.searchNilInfo;
                } else {
                    searchNilInfo = null;
                }
                searchApiResult.LJJLIIJ(searchNilInfo);
                GlobalDoodleConfig globalDoodleConfigLJIIIIZZ2 = C898070Z4w.LJIIIIZZ(feedModel);
                if (globalDoodleConfigLJIIIIZZ2 != null) {
                    searchNilText = globalDoodleConfigLJIIIIZZ2.searchNilText;
                } else {
                    searchNilText = null;
                }
                searchApiResult.LJJLJ(searchNilText);
            } else {
                searchApiResult = null;
            }
            DmtDefaultStatus dmtDefaultStatusLIZIZ = C0ZAU.LIZIZ(c0zau, searchApiResult, null, 2);
            if (dmtDefaultStatusLIZIZ != null) {
                eW(dmtDefaultStatusLIZIZ);
                return;
            }
        }
        SV();
        ZV();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0G80] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void VV() {
        FilterOption filterOption;
        if ((Intrinsics.areEqual(this.g, "hot_search_section_search") || Intrinsics.areEqual(this.g, "default_search_keyword")) && TextUtils.equals(zV(), this.e)) {
            hW().LJJJJZ(1);
        } else {
            hW().LJJJJZ(0);
        }
        if (hW().getModel().isLoading()) {
            return;
        }
        if (!((AbstractC888670Yms) hW().getModel()).isHasMore()) {
            NV().LJJJJL();
            return;
        }
        SearchGeneralFeedPresenter<?> searchGeneralFeedPresenterHW = hW();
        Object[] objArr = new Object[4];
        objArr[0] = 4;
        objArr[1] = 1;
        objArr[2] = Integer.valueOf(this.f9484m);
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            filterOption = searchResultParam.getFilterOption();
        } else {
            filterOption = null;
        }
        objArr[3] = filterOption;
        searchGeneralFeedPresenterHW.sendRequest(objArr);
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final IFeatureCenter getTabFeatureCenter(String str) {
        return ITabFeed.DefaultImpls.getTabFeatureCenter(this, str);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean z = C0Z27.LIZ;
        boolean z2 = C0Z27.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void z5(TabFeedModel tabFeedModel) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
        this.C1 = tabFeedModel;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, X.InterfaceC897950Z4k
    public final void setPageIndex(int i) {
        T t2;
        if (this.y1 != null && (t2 = hW().mModel) != 0) {
            Intrinsics.checkNotNull(t2);
        }
        this.H1 = i;
    }

    public void jW(int i) {
        hW().sendRequest(1, Integer.valueOf(i), Integer.valueOf(this.f9484m));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        String str;
        String str2;
        String str3 = "";
        if (z) {
            C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(getActivity());
            When when = When.SEARCH_RESULT_PAGE_SHOW;
            TabFeedModel tabFeedModel = this.C1;
            if (tabFeedModel != null && (str2 = tabFeedModel.tabType) != null) {
                str3 = str2;
            }
            c1169800gRDLIZ.LIZJ(when, new C0ZC8(str3));
        } else {
            C1169800gRD c1169800gRDLIZ2 = C1169910gRO.LIZ(getActivity());
            When when2 = When.SEARCH_RESULT_PAGE_HIDE;
            TabFeedModel tabFeedModel2 = this.C1;
            if (tabFeedModel2 != null && (str = tabFeedModel2.tabType) != null) {
                str3 = str;
            }
            c1169800gRDLIZ2.LIZJ(when2, new C0ZC8(str3));
        }
        super.setUserVisibleHint(z);
        BtmViewPagerUtils btmViewPagerUtils = BtmViewPagerUtils.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmViewPagerUtils.setUserVisibleHint(this, z, pageShowParams);
        if (z && this.y1 != null) {
            C0ZDG.LIZ = new WeakReference<>(hW());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void WV(boolean z) {
        boolean z2;
        FragmentActivity fragmentActivity;
        String enterSearchFrom;
        String strLJJI;
        String enterMethod;
        SearchEnterParam searchEnterParam;
        SearchMaskVmParams searchMaskVmParams;
        String commentSearchId;
        String enterGroupId;
        String qrecQueryId;
        long feedPlayDuration;
        String sortBy;
        String filterOption;
        String filterOptionId;
        String filterOptionListStr;
        List<JSONObject> filterOptionTotalList;
        String filterOptionType;
        String filterOptionNum;
        String filterOptionRank;
        String wordReason;
        String saleType;
        String saleStyle;
        String saleTextContent;
        String preTabSearchParams;
        String tabSearchType;
        String isHidden;
        String str;
        String str2;
        String resultsFormat;
        String searchFrom;
        Integer value;
        SearchEnterParam searchEnterParam2;
        String strRelease;
        SearchEnterParam searchEnterParam3;
        NextLiveData<Integer> nextLiveDataBl1;
        SearchEnterParam searchEnterParam4;
        String fromGid;
        String groupResultId;
        String wordSource;
        String reason;
        String pictureUrl;
        String pageName;
        SearchEnterParam searchEnterParam5;
        SearchEnterParam searchEnterParam6;
        SearchEnterParam searchEnterParam7;
        SearchEnterParam searchEnterParam8;
        SearchEnterParam searchEnterParam9;
        SearchEnterParam searchEnterParam10;
        CommodityResultParam commodityResultParam;
        CommodityResultParam commodityResultParam2;
        CommodityResultParam commodityResultParam3;
        String extra;
        String extra2;
        CommodityResultParam commodityResultParam4;
        CommodityResultParam commodityResultParam5;
        CommodityResultParam commodityResultParam6;
        CommodityResultParam commodityResultParam7;
        CommodityResultParam commodityResultParam8;
        CommodityResultParam commodityResultParam9;
        CommodityResultParam commodityResultParam10;
        CommodityResultParam commodityResultParam11;
        CommodityResultParam commodityResultParam12;
        SearchEnterParam searchEnterParam11;
        SearchEnterParam searchEnterParam12;
        SearchEnterParam searchEnterParam13;
        GlobalDoodleConfig globalDoodleConfigLJIIIIZZ;
        T model = hW().getModel();
        Intrinsics.checkNotNull(model, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchGeneralFeedModel");
        SearchGeneralFeedModel searchGeneralFeedModel = (SearchGeneralFeedModel) model;
        C898510Z6o data = searchGeneralFeedModel.getData();
        if (data != null && (globalDoodleConfigLJIIIIZZ = C898070Z4w.LJIIIIZZ(data)) != null && globalDoodleConfigLJIIIIZZ.jumpGeneral == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String strLJIL = searchGeneralFeedModel.LJIL();
        String keyword = zV();
        SearchAdInfo searchAdInfoLJIJJ = searchGeneralFeedModel.LJIJJ();
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        int i = this.f;
        if (i != C1165780gKj.LIZIZ) {
            boolean z3 = C1170860gSv.LIZ;
            C1170860gSv.LIZ(i);
        }
        C0ZDV c0zdv = new C0ZDV();
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
        if (searchEnterParamLJIJJLI != null) {
            enterSearchFrom = searchEnterParamLJIJJLI.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        if (TextUtils.equals(enterSearchFrom, "search_order_center_ecom_live_channel")) {
            strLJJI = "live";
        } else {
            strLJJI = C1168060gOP.LIZ(getContext()).LJJI(this.d, searchEnterParamLJIJJLI);
        }
        c0zdv.LJJJJIZL = C1168060gOP.LIZ(getContext()).LIZ("live");
        if (strLJJI == null) {
            if (!Intrinsics.areEqual("live", "general_search")) {
                strLJJI = "live";
            } else {
                strLJJI = "general";
            }
        }
        c0zdv.LIZ = strLJJI;
        c0zdv.LIZJ = keyword;
        c0zdv.LJ = this.e;
        String str3 = C1176270gbe.LJIJI;
        if (str3 == null) {
            str3 = this.g;
        }
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c0zdv.LIZLLL = str3;
        String str4 = C1176270gbe.LJIJI;
        if (str4 == null) {
            str4 = this.h;
        }
        c0zdv.LJIILL = str4;
        SearchResultParam searchResultParam = this.d;
        if (searchResultParam != null) {
            enterMethod = searchResultParam.getEnterMethod();
        } else {
            enterMethod = null;
        }
        c0zdv.LJIILLIIL = enterMethod;
        c0zdv.LJFF = strLJIL;
        c0zdv.LJII = z;
        c0zdv.LJIIIIZZ = searchAdInfoLJIJJ;
        C1164630gIs c1164630gIs = this.Z;
        if (c1164630gIs != null) {
            searchEnterParam = c1164630gIs.a;
        } else {
            searchEnterParam = null;
        }
        c0zdv.LJI = searchEnterParam;
        C0ZDW c0zdw = (C0ZDW) this.H.getValue();
        if (c0zdw != null) {
            searchMaskVmParams = c0zdw.h;
        } else {
            searchMaskVmParams = null;
        }
        c0zdv.LJIILJJIL = searchMaskVmParams;
        c0zdv.LJIIJ = C1176270gbe.LJIIIZ;
        c0zdv.LJIIJJI = C1176270gbe.LJIIJ;
        c0zdv.LJIIIZ = this.H1;
        c0zdv.LJIIL = this.N;
        c0zdv.LJIJJ = C1176270gbe.LIZIZ;
        c0zdv.LJIJJLI = C1176270gbe.LJIJI;
        c0zdv.LJJI = this.d;
        boolean z4 = C1170860gSv.LIZ;
        c0zdv.LJIILIIL = C1170860gSv.LIZ;
        c0zdv.LJIL = C1170860gSv.LIZIZ(this.f);
        SearchResultParam searchResultParam2 = this.d;
        if (searchResultParam2 != null && (searchEnterParam13 = searchResultParam2.getSearchEnterParam()) != null) {
            commentSearchId = searchEnterParam13.getCommentSearchId();
        } else {
            commentSearchId = null;
        }
        c0zdv.LJIIZILJ = commentSearchId;
        SearchResultParam searchResultParam3 = this.d;
        if (searchResultParam3 != null && (searchEnterParam12 = searchResultParam3.getSearchEnterParam()) != null) {
            enterGroupId = searchEnterParam12.getEnterGroupId();
        } else {
            enterGroupId = null;
        }
        c0zdv.LJIJ = enterGroupId;
        SearchResultParam searchResultParam4 = this.d;
        if (searchResultParam4 != null) {
            qrecQueryId = searchResultParam4.getQrecQueryId();
        } else {
            qrecQueryId = null;
        }
        c0zdv.LJIJI = qrecQueryId;
        SearchResultParam searchResultParam5 = c0zdv.LJJI;
        if (searchResultParam5 != null && (searchEnterParam11 = searchResultParam5.getSearchEnterParam()) != null) {
            feedPlayDuration = searchEnterParam11.getFeedPlayDuration();
        } else {
            feedPlayDuration = 0;
        }
        c0zdv.LJJ = feedPlayDuration;
        c0zdv.LJJIFFI = z2;
        SearchResultParam searchResultParam6 = c0zdv.LJJI;
        if (searchResultParam6 != null && (commodityResultParam12 = searchResultParam6.getCommodityResultParam()) != null) {
            sortBy = commodityResultParam12.getSortBy();
        } else {
            sortBy = null;
        }
        c0zdv.LJJII = sortBy;
        SearchResultParam searchResultParam7 = c0zdv.LJJI;
        if (searchResultParam7 != null && (commodityResultParam11 = searchResultParam7.getCommodityResultParam()) != null) {
            filterOption = commodityResultParam11.getFilterOption();
        } else {
            filterOption = null;
        }
        c0zdv.LJJIIZ = filterOption;
        SearchResultParam searchResultParam8 = c0zdv.LJJI;
        if (searchResultParam8 != null && (commodityResultParam10 = searchResultParam8.getCommodityResultParam()) != null) {
            filterOptionId = commodityResultParam10.getFilterOptionId();
        } else {
            filterOptionId = null;
        }
        c0zdv.LJJIIZI = filterOptionId;
        SearchResultParam searchResultParam9 = c0zdv.LJJI;
        if (searchResultParam9 != null && (commodityResultParam9 = searchResultParam9.getCommodityResultParam()) != null) {
            filterOptionListStr = commodityResultParam9.getFilterOptionListStr();
        } else {
            filterOptionListStr = null;
        }
        c0zdv.LJJIJIL = filterOptionListStr;
        SearchResultParam searchResultParam10 = c0zdv.LJJI;
        if (searchResultParam10 != null && (commodityResultParam8 = searchResultParam10.getCommodityResultParam()) != null) {
            filterOptionTotalList = commodityResultParam8.getFilterOptionTotalList();
        } else {
            filterOptionTotalList = null;
        }
        c0zdv.LJJIJL = filterOptionTotalList;
        SearchResultParam searchResultParam11 = c0zdv.LJJI;
        if (searchResultParam11 != null && (commodityResultParam7 = searchResultParam11.getCommodityResultParam()) != null) {
            filterOptionType = commodityResultParam7.getFilterOptionType();
        } else {
            filterOptionType = null;
        }
        c0zdv.LJJIJLIJ = filterOptionType;
        SearchResultParam searchResultParam12 = c0zdv.LJJI;
        if (searchResultParam12 != null && (commodityResultParam6 = searchResultParam12.getCommodityResultParam()) != null) {
            filterOptionNum = commodityResultParam6.getFilterOptionNum();
        } else {
            filterOptionNum = null;
        }
        c0zdv.LJJIL = filterOptionNum;
        SearchResultParam searchResultParam13 = c0zdv.LJJI;
        if (searchResultParam13 != null && (commodityResultParam5 = searchResultParam13.getCommodityResultParam()) != null) {
            filterOptionRank = commodityResultParam5.getFilterOptionRank();
        } else {
            filterOptionRank = null;
        }
        c0zdv.LJJIZ = filterOptionRank;
        SearchResultParam searchResultParam14 = c0zdv.LJJI;
        if (searchResultParam14 != null) {
            wordReason = searchResultParam14.getWordReason();
        } else {
            wordReason = null;
        }
        c0zdv.LJJJLL = wordReason;
        SearchResultParam searchResultParam15 = c0zdv.LJJI;
        if (searchResultParam15 != null) {
            saleType = searchResultParam15.getSaleType();
        } else {
            saleType = null;
        }
        c0zdv.LJJL = saleType;
        SearchResultParam searchResultParam16 = c0zdv.LJJI;
        if (searchResultParam16 != null) {
            saleStyle = searchResultParam16.getSaleStyle();
        } else {
            saleStyle = null;
        }
        c0zdv.LJJLI = saleStyle;
        SearchResultParam searchResultParam17 = c0zdv.LJJI;
        if (searchResultParam17 != null) {
            saleTextContent = searchResultParam17.getSaleTextContent();
        } else {
            saleTextContent = null;
        }
        c0zdv.LJJLIIIIJ = saleTextContent;
        SearchResultParam searchResultParam18 = c0zdv.LJJI;
        if (searchResultParam18 != null && (commodityResultParam4 = searchResultParam18.getCommodityResultParam()) != null) {
            preTabSearchParams = commodityResultParam4.getPreTabSearchParams();
        } else {
            preTabSearchParams = null;
        }
        c0zdv.LJJLIIIJLJLI = preTabSearchParams;
        String strLIZIZ = SearchWordTypeManager.LIZIZ(keyword);
        if (strLIZIZ != null && (true ^ StringsKt__StringsKt.isBlank(strLIZIZ))) {
            c0zdv.LJJJ = strLIZIZ;
            SearchEnterParam searchEnterParam14 = c0zdv.LJI;
            if (searchEnterParam14 != null && (extra2 = searchEnterParam14.getExtra()) != null) {
                c0zdv.LJJJI = new JSONObject(extra2).optString("query_extra");
            }
        }
        SearchEnterParam searchEnterParam15 = c0zdv.LJI;
        if (searchEnterParam15 != null && (extra = searchEnterParam15.getExtra()) != null) {
            c0zdv.LJJLIIIJL = new JSONObject(extra).optString("search_log_extra");
        }
        SearchResultParam searchResultParam19 = c0zdv.LJJI;
        if (searchResultParam19 != null && (commodityResultParam3 = searchResultParam19.getCommodityResultParam()) != null) {
            tabSearchType = commodityResultParam3.getTabSearchType();
        } else {
            tabSearchType = null;
        }
        c0zdv.LJJJJJL = tabSearchType;
        SearchResultParam searchResultParam20 = c0zdv.LJJI;
        if (searchResultParam20 != null && (commodityResultParam2 = searchResultParam20.getCommodityResultParam()) != null) {
            isHidden = commodityResultParam2.getIsHidden();
        } else {
            isHidden = null;
        }
        c0zdv.LJJJJJ = isHidden;
        if (C898990Z8k.LIZ) {
            c0zdv.LJJJLZIJ = ((SearchUpdateDynamicTabViewModel) this.F.getValue()).b.getValue();
        }
        C1178160geh c1178160gehOV = OV();
        if (c1178160gehOV != null) {
            str = c1178160gehOV.a;
        } else {
            str = null;
        }
        c0zdv.LJJIJIIJI = str;
        C1178160geh c1178160gehOV2 = OV();
        if (c1178160gehOV2 != null) {
            c1178160gehOV2.a = null;
        }
        C1178160geh c1178160gehOV3 = OV();
        if (c1178160gehOV3 != null) {
            str2 = c1178160gehOV3.b;
        } else {
            str2 = null;
        }
        c0zdv.LJJIJIIJIL = str2;
        C1178160geh c1178160gehOV4 = OV();
        if (c1178160gehOV4 != null) {
            c1178160gehOV4.b = null;
        }
        SearchResultParam searchResultParam21 = c0zdv.LJJI;
        if (searchResultParam21 != null && (commodityResultParam = searchResultParam21.getCommodityResultParam()) != null) {
            resultsFormat = commodityResultParam.getResultsFormat();
        } else {
            resultsFormat = null;
        }
        c0zdv.LJJJJI = resultsFormat;
        if (C1168140gOX.LJFF(c0zdv.LJJI)) {
            SearchResultParam searchResultParam22 = c0zdv.LJJI;
            if (searchResultParam22 != null && (searchEnterParam10 = searchResultParam22.getSearchEnterParam()) != null) {
                fromGid = searchEnterParam10.getFromGid();
            } else {
                fromGid = null;
            }
            c0zdv.LJJJJL = fromGid;
            SearchResultParam searchResultParam23 = c0zdv.LJJI;
            if (searchResultParam23 != null && (searchEnterParam9 = searchResultParam23.getSearchEnterParam()) != null) {
                groupResultId = searchEnterParam9.getGroupResultId();
            } else {
                groupResultId = null;
            }
            c0zdv.LJJJJLI = groupResultId;
            SearchResultParam searchResultParam24 = c0zdv.LJJI;
            if (searchResultParam24 != null && (searchEnterParam8 = searchResultParam24.getSearchEnterParam()) != null) {
                wordSource = searchEnterParam8.getWordSource();
            } else {
                wordSource = null;
            }
            c0zdv.LJJJJLL = wordSource;
            SearchResultParam searchResultParam25 = c0zdv.LJJI;
            if (searchResultParam25 != null && (searchEnterParam7 = searchResultParam25.getSearchEnterParam()) != null) {
                reason = searchEnterParam7.getReason();
            } else {
                reason = null;
            }
            c0zdv.LJJJJZ = reason;
            SearchResultParam searchResultParam26 = c0zdv.LJJI;
            if (searchResultParam26 != null && (searchEnterParam6 = searchResultParam26.getSearchEnterParam()) != null) {
                pictureUrl = searchEnterParam6.getPictureUrl();
            } else {
                pictureUrl = null;
            }
            c0zdv.LJJJJZI = pictureUrl;
            SearchResultParam searchResultParam27 = c0zdv.LJJI;
            if (searchResultParam27 != null && (searchEnterParam5 = searchResultParam27.getSearchEnterParam()) != null) {
                pageName = searchEnterParam5.getPageName();
            } else {
                pageName = null;
            }
            c0zdv.LJJJLIIL = pageName;
        }
        Lazy lazy = VideoInfoExtraHelper.LIZ;
        SearchResultParam searchResultParam28 = c0zdv.LJJI;
        if (searchResultParam28 != null) {
            searchFrom = searchResultParam28.getSearchFrom();
        } else {
            searchFrom = null;
        }
        if (VideoInfoExtraHelper.LIZJ(searchFrom)) {
            SearchResultParam searchResultParam29 = c0zdv.LJJI;
            if (searchResultParam29 != null) {
                searchEnterParam4 = searchResultParam29.getSearchEnterParam();
            } else {
                searchEnterParam4 = null;
            }
            c0zdv.LJJLIIIJJI = VideoInfoExtraHelper.LIZ(searchEnterParam4);
        }
        SuggestViewModel suggestViewModel = this.P0;
        if (suggestViewModel != null && (nextLiveDataBl1 = suggestViewModel.bl1()) != null) {
            value = nextLiveDataBl1.getValue();
        } else {
            value = null;
        }
        c0zdv.LJJLIIIJJIZ = value;
        Object value2 = this.v1.getValue();
        String str5 = this.g;
        value2.getClass();
        C900140ZCv.LIZ(c0zdv, "live", keyword, str5);
        SearchResultParam searchResultParam30 = this.d;
        if (searchResultParam30 != null) {
            searchEnterParam2 = searchResultParam30.getSearchEnterParam();
        } else {
            searchEnterParam2 = null;
        }
        C1171120gTL.LJ(c0zdv, searchEnterParam2, OV(), null, this);
        SearchTagMobViewModel searchTagMobViewModelLIZ = C0ZD4.LIZ(getActivity());
        if (searchTagMobViewModelLIZ != null) {
            searchTagMobViewModelLIZ.onMobTabTagEvent(C1176270gbe.LJIILLIIL, c0zdv);
        }
        SuggestViewModel suggestViewModel2 = this.P0;
        if (suggestViewModel2 != null) {
            suggestViewModel2.gl1(c0zdv);
        }
        SuggestViewModel suggestViewModel3 = this.P0;
        if (suggestViewModel3 != null) {
            suggestViewModel3.Zk1();
        }
        SearchResultParam searchResultParam31 = this.d;
        if (searchResultParam31 != null && (searchEnterParam3 = searchResultParam31.getSearchEnterParam()) != null) {
            searchEnterParam3.setFeedPlayDuration(0L);
        }
        SearchMonitorServiceImplDelegate.LIZ().onSearchClicked();
        C1170860gSv.LIZ = false;
        C1176270gbe.LIZIZ = false;
        C1176270gbe.LJIJI = null;
        C1176270gbe.LJIIIZ = this.H1;
        if (this.f != C1165780gKj.LIZIZ) {
            if (!Intrinsics.areEqual("live", "general")) {
                strRelease = "live";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("live");
                sb.append('_');
                sb.append(this.g);
                strRelease = StringBuilderCache.release(sb);
            }
            C1170960gT5.LIZLLL("result", strRelease);
        }
        C0Z2L.LIZ.onSendSearchEvent("live", searchGeneralFeedModel.LJIL());
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final void createTabFeatureCenter(String str, FragmentActivity fragmentActivity) {
        ITabFeed.DefaultImpls.createTabFeatureCenter(this, str, fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        T t2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.y1 != null && (t2 = hW().mModel) != 0) {
            Intrinsics.checkNotNull(t2);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            SearchIntermediateViewModel.Companion.LIZIZ(activity).yl1().observe(activity, new AObjectS151S0100000_13(this, 34));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchFeedBusinessFragment
    public final void aW(int i, FilterOption filterOption) {
        String str;
        String str2;
        C0ZCB c0zcb;
        String first;
        Pair<String, String> pair;
        super.aW(i, filterOption);
        ((LiveData) ((FilterViewShowViewModel) this.B.getValue()).b.getValue()).setValue(filterOption);
        hW().getModel();
        if (NetworkUtils.isNetworkAvailable(getActivity())) {
            if (C0Z27.LIZ) {
                SearchResultParam searchResultParam = this.c;
                this.d = searchResultParam;
                String second = this.h;
                if (C1176270gbe.LIZJ) {
                    if (searchResultParam != null && !searchResultParam.isDirectJump()) {
                        Pair<String, String> pair2 = OV().j;
                        if (pair2 != null) {
                            first = pair2.getFirst();
                        } else {
                            first = null;
                        }
                        if (!Intrinsics.areEqual(first, C1176270gbe.LJIILL) || (pair = OV().j) == null || (second = pair.getSecond()) == null) {
                            second = "click_more_general_list";
                        }
                    }
                } else if (C1176270gbe.LJIIJ && C1176270gbe.LJIIL != this.H1 && searchResultParam != null && !searchResultParam.isDirectJump()) {
                    second = "switch_tab";
                }
                hW().LJJJJZ(KV());
                T t2 = hW().mModel;
                if (t2 != 0) {
                    Intrinsics.checkNotNull(t2);
                    Intrinsics.checkNotNull(second);
                    Intrinsics.checkNotNullParameter(second, "<set-?>");
                    ((SearchGeneralFeedModel) t2).i = second;
                }
                jW(i);
            } else {
                hW().LJJJJZ(KV());
                SearchGeneralFeedPresenter<?> searchGeneralFeedPresenterHW = hW();
                String str3 = this.h;
                T t3 = searchGeneralFeedPresenterHW.mModel;
                if (t3 != 0) {
                    Intrinsics.checkNotNull(t3);
                    Intrinsics.checkNotNull(str3);
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    ((SearchGeneralFeedModel) t3).i = str3;
                }
                jW(i);
            }
            TabFeedModel tabFeedModel = this.C1;
            if (tabFeedModel != null && (str2 = tabFeedModel.tabType) != null && (c0zcb = (C0ZCB) this.G.getValue()) != null) {
                c0zcb.Zk1(str2, true);
            }
            C1169800gRD c1169800gRDLIZ = C1169910gRO.LIZ(getActivity());
            When when = When.SEARCH_RESULT_PAGE_REFRESH_LOADING;
            TabFeedModel tabFeedModel2 = this.C1;
            if (tabFeedModel2 == null || (str = tabFeedModel2.tabType) == null) {
                str = "";
            }
            c1169800gRDLIZ.LIZJ(when, new C0ZC8(str));
            return;
        }
        Worker.postMain(new Runnable() { // from class: X.0ZCG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.isViewValid()) {
                    return;
                }
                AbstractC900130ZCu abstractC900130ZCu = this.a;
                abstractC900130ZCu.E(null);
                abstractC900130ZCu.NV().LJJJJJL(false);
                abstractC900130ZCu.NV().clearData();
                DmtStatusView dmtStatusView = abstractC900130ZCu.u;
                if (dmtStatusView != null) {
                    dmtStatusView.showError();
                }
                DmtToast.makeNegativeToast(abstractC900130ZCu.getActivity(), R.string.network_unavailable).show();
                this.a.RD();
            }
        }, 100);
    }
}
