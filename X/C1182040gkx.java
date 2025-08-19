package X;

import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.discover.commodity.api.ChunkInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.MarketingComponent;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchDataDiffViewModel;
import com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchRequestMonitorEvent;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchInsertCellJsbParams;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.list.ESCommonList;
import com.ss.android.ugc.aweme.search.common.list.ESCommonListAdapter;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.common.result.LoadStatus;
import com.ss.android.ugc.aweme.search.common.result.RefreshTrigger;
import com.ss.android.ugc.aweme.search.common.result.optimize.ECSearchPostOptStrategy;
import com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchContext;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTool;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchJatoTrigger;
import com.ss.android.ugc.aweme.search.common.viewmodel.Status;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.settings.SearchTabIndexRollbackSwitchSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0gkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1182040gkx extends C1183440gnD implements InterfaceC1182290glM {
    public static final /* synthetic */ int B = 0;
    public CommodityResultParam A;
    public final QLiveData<LoadStatus> b;
    public final QLiveData<RefreshTrigger> c;
    public ECSearchParam d;
    public ECSearchResultFragment e;
    public final QLiveData<Integer> f;
    public final QLiveData<List<RenderLine>> g;
    public ESCommonList h;
    public C0YWJ i;
    public LogPbBean j;
    public C1175530gaS k;
    public C901840ZJj l;

    /* renamed from: m, reason: collision with root package name */
    public final ECSearchRequestParam f3009m;
    public ECSearchRequestViewModel n;
    public final QLiveData<Pair<Integer, SearchCommodityAggregateResponse>> o;
    public SearchCommodityAggregateResponse p;
    public SearchCommodityAggregateResponse q;
    public final QLiveData<SearchCommodityAggregateResponse> r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f3010t;
    public final QLiveData<String> u;
    public int v;
    public final C884640YgN w;
    public final C1181810gka x;
    public final C1182060gkz y;
    public String z;

    public void Yk1(ECSearchRequestParam requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
    }

    public final String Zk1() {
        ECSearchParam eCSearchParam = this.d;
        if (eCSearchParam != null) {
            return eCSearchParam.getEnterFrom();
        }
        return null;
    }

    public final String al1() {
        String value = this.u.getValue();
        if (value != null) {
            return value;
        }
        return "double";
    }

    public final boolean bl1() {
        ESCommonListAdapter eSCommonListAdapter;
        ESCommonList eSCommonList = this.h;
        if (eSCommonList == null || (eSCommonListAdapter = eSCommonList.b) == null || eSCommonListAdapter.E == null) {
            return false;
        }
        return true;
    }

    public final List<SearchAggregateCommodity> getItems() {
        ESCommonList eSCommonList = this.h;
        if (eSCommonList != null) {
            return eSCommonList.getItemList();
        }
        return null;
    }

    public final String kl1() {
        int iHashCode;
        ECSearchResultFragment eCSearchResultFragment = this.e;
        if (eCSearchResultFragment != null) {
            iHashCode = eCSearchResultFragment.hashCode();
        } else {
            iHashCode = 0;
        }
        return C1171180gTR.LIZIZ(iHashCode);
    }

    public final String ll1() {
        ECSearchParam eCSearchParam = this.d;
        if (eCSearchParam != null) {
            return eCSearchParam.getKeyword();
        }
        return null;
    }

    public final boolean cl1() {
        SearchResultParam searchResultParam;
        ECSearchParam eCSearchParam = this.d;
        if (eCSearchParam != null) {
            searchResultParam = eCSearchParam.getSearchResultParam();
        } else {
            searchResultParam = null;
        }
        ECSearchHelper.LIZ.getClass();
        if (ECSearchHelper.LIZLLL(searchResultParam)) {
            return true;
        }
        return false;
    }

    public final void fl1() {
        SearchResultParam searchResultParam;
        ECSearchParam eCSearchParam = this.d;
        if (eCSearchParam != null && (searchResultParam = eCSearchParam.getSearchResultParam()) != null) {
            searchResultParam.setSearchFrom("by_change_address");
        }
        el1(RefreshTrigger.RefreshOthers);
        this.A = null;
    }

    @Override // X.C1183440gnD, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        if (eCSearchHybridServiceLIZ != null) {
            eCSearchHybridServiceLIZ.LJJI();
            ECSearchImageOptHelper.LIZ.LIZIZ();
        }
    }

    public final boolean ml1() {
        C1175500gaP c1175500gaPWV;
        Context context;
        ECSearchResultFragment eCSearchResultFragment = this.e;
        if (eCSearchResultFragment == null || (c1175500gaPWV = eCSearchResultFragment.wV()) == null || !c1175500gaPWV.LIZIZ || AccountProxyService.userService().isLogin()) {
            return false;
        }
        ECSearchResultFragment eCSearchResultFragment2 = this.e;
        if (eCSearchResultFragment2 != null) {
            context = eCSearchResultFragment2.getContext();
        } else {
            context = null;
        }
        AccountProxyService.showLogin(context, "search_ecommerce", "enter_search_ecommerce_tab", null, new AccountProxyService.OnLoginCallback() { // from class: X.0gl4
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                if (AccountProxyService.userService().isLogin()) {
                    ECSearchRequestViewModel eCSearchRequestViewModel = this.a.n;
                    if (eCSearchRequestViewModel != null) {
                        eCSearchRequestViewModel.fl1(1, null);
                        return;
                    }
                    return;
                }
                this.a.b.setValue(LoadStatus.UserLogin);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                this.a.b.setValue(LoadStatus.UserLogin);
            }
        });
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0gka] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0gkz] */
    public C1182040gkx() {
        QLiveData<Pair<Integer, SearchCommodityAggregateResponse>> qLiveData;
        super(0);
        this.b = new QLiveData<>();
        this.c = new QLiveData<>();
        this.f = new QLiveData<>();
        this.g = new QLiveData<>();
        this.f3009m = new ECSearchRequestParam();
        ECSearchPostOptStrategy.LIZ.getClass();
        Integer numLIZIZ = ((C319910CZe) ECSearchPostOptStrategy.LIZIZ.getValue()).LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
            qLiveData = new C1182150gl8<>();
        } else {
            qLiveData = new QLiveData<>();
        }
        this.o = qLiveData;
        this.r = new QLiveData<>();
        this.u = new QLiveData<>();
        this.w = new C884640YgN(this);
        this.x = new InterfaceC1181760gkV() { // from class: X.0gka
            @Override // X.InterfaceC1181760gkV
            public final String getLevel() {
                List<SearchAggregateCommodity> items;
                SearchAggregateCommodity searchAggregateCommodity;
                ECSearchResultFragment eCSearchResultFragment = this.LIZ.e;
                boolean z = false;
                if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
                    z = true;
                }
                if (z || (items = this.LIZ.getItems()) == null || (searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.last((List) items)) == null) {
                    return null;
                }
                return searchAggregateCommodity.getLevel();
            }

            @Override // X.InterfaceC1181760gkV
            public final int LIZ() {
                C1182040gkx c1182040gkx;
                ECSearchParam eCSearchParam;
                Status statusYk1;
                ECSearchResultFragment eCSearchResultFragment = this.LIZ.e;
                boolean z = false;
                if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
                    z = true;
                }
                if (!z && (eCSearchParam = (c1182040gkx = this.LIZ).d) != null && eCSearchParam.getPageType() == 0) {
                    C1175530gaS c1175530gaS = c1182040gkx.k;
                    if (c1175530gaS != null) {
                        statusYk1 = c1175530gaS.Yk1();
                    } else {
                        statusYk1 = null;
                    }
                    if (statusYk1 == Status.COLLAPSED) {
                        try {
                            return (int) (eCSearchParam.getFloatScreen() * 100);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.ECSearchResultListViewModel$dataSourceParams$1", "getFloatPendant", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
                return 100;
            }
        };
        this.y = new InterfaceC1181730gkS() { // from class: X.0gkz
            public long LIZ;

            @Override // X.InterfaceC1181730gkS
            public final void LIZ() {
                ECSearchResultFragment eCSearchResultFragment = this.LIZIZ.e;
                if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
                    return;
                }
                this.LIZIZ.b.postValue(LoadStatus.LoadMoreEnd);
            }

            @Override // X.InterfaceC1181730gkS
            public final void LIZIZ() {
                C2052007u7 c2052007u7;
                ECSearchResultFragment eCSearchResultFragment = this.LIZIZ.e;
                if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
                    return;
                }
                C1182480glf c1182480glf = C1182480glf.LIZ;
                ECSearchResultFragment eCSearchResultFragment2 = this.LIZIZ.e;
                if (eCSearchResultFragment2 != null) {
                    c2052007u7 = eCSearchResultFragment2.s;
                } else {
                    c2052007u7 = null;
                }
                C1182800gmB c1182800gmBLJFF = C1182480glf.LJFF(c2052007u7);
                c1182800gmBLJFF.getClass();
                c1182800gmBLJFF.LIZJ = System.currentTimeMillis() - c1182800gmBLJFF.LJJIL;
            }

            @Override // X.InterfaceC1181730gkS
            public final void LIZJ() {
                C2052007u7 c2052007u7;
                ECSearchResultFragment eCSearchResultFragment = this.LIZIZ.e;
                int pageIndex = 0;
                if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
                    return;
                }
                SearchDataDiffViewModel searchDataDiffViewModelLIZ = C1171190gTS.LIZ(this.LIZIZ.e);
                if (searchDataDiffViewModelLIZ != null) {
                    ECSearchResultFragment eCSearchResultFragment2 = this.LIZIZ.e;
                    if (eCSearchResultFragment2 != null) {
                        pageIndex = eCSearchResultFragment2.getPageIndex();
                    }
                    InterfaceC1181750gkU interfaceC1181750gkU = searchDataDiffViewModelLIZ.a;
                    if (interfaceC1181750gkU != null) {
                        interfaceC1181750gkU.LIZJ(pageIndex);
                    }
                }
                C1182480glf c1182480glf = C1182480glf.LIZ;
                ECSearchResultFragment eCSearchResultFragment3 = this.LIZIZ.e;
                if (eCSearchResultFragment3 != null) {
                    c2052007u7 = eCSearchResultFragment3.s;
                } else {
                    c2052007u7 = null;
                }
                C1182800gmB c1182800gmBLJFF = C1182480glf.LJFF(c2052007u7);
                c1182800gmBLJFF.getClass();
                c1182800gmBLJFF.LJJIL = System.currentTimeMillis();
            }

            @Override // X.InterfaceC1181730gkS
            public final void LIZLLL(int i) {
                ECSearchResultFragment eCSearchResultFragment = this.LIZIZ.e;
                if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
                    return;
                }
                if (i != 1) {
                    if (i == 2) {
                        this.LIZIZ.b.postValue(LoadStatus.LoadMoreError);
                        return;
                    }
                    return;
                }
                this.LIZIZ.b.postValue(LoadStatus.InitializeError);
            }

            @Override // X.InterfaceC1181730gkS
            public final void LJ(int i) {
                Integer numValueOf;
                C2052007u7 c2052007u7;
                ECSearchResultFragment eCSearchResultFragment = this.LIZIZ.e;
                if (eCSearchResultFragment != null && !eCSearchResultFragment.isAdded()) {
                    return;
                }
                this.LIZ = System.currentTimeMillis();
                SearchResultParam searchResultParam = null;
                if (i != 1) {
                    if (i == 2) {
                        C1182520glj c1182520glj = C1182520glj.LIZ;
                        ECSearchParam eCSearchParam = this.LIZIZ.d;
                        if (eCSearchParam != null) {
                            searchResultParam = eCSearchParam.getSearchResultParam();
                        }
                        C1182510gli c1182510gliLIZJ = C1182520glj.LIZJ(searchResultParam);
                        c1182510gliLIZJ.getClass();
                        if (!Intrinsics.areEqual(c1182510gliLIZJ, C1182600glr.LIZ)) {
                            c1182510gliLIZJ.LIZJ = System.currentTimeMillis();
                        }
                        this.LIZIZ.b.postValue(LoadStatus.LoadMoreIn);
                        return;
                    }
                    return;
                }
                LinkedList<C0Z5B> linkedList = C0Z5C.LIZ;
                if (!linkedList.isEmpty()) {
                    C0Z5C.LIZIZ(true);
                }
                C0Z5B c0z5b = new C0Z5B();
                C1182040gkx c1182040gkx = this.LIZIZ;
                c0z5b.LIZ = System.currentTimeMillis();
                ECSearchRequestParam eCSearchRequestParam = c1182040gkx.f3009m;
                c0z5b.LIZIZ = eCSearchRequestParam.searchSource;
                c0z5b.LIZJ = eCSearchRequestParam.enterFrom;
                c0z5b.LJFF = eCSearchRequestParam.keyword;
                c0z5b.LJI = true;
                ECSearchParam eCSearchParam2 = c1182040gkx.d;
                if (eCSearchParam2 != null) {
                    numValueOf = Integer.valueOf(eCSearchParam2.getPageType());
                } else {
                    numValueOf = null;
                }
                c0z5b.LJII = numValueOf;
                linkedList.addLast(c0z5b);
                C1182480glf c1182480glf = C1182480glf.LIZ;
                ECSearchResultFragment eCSearchResultFragment2 = this.LIZIZ.e;
                if (eCSearchResultFragment2 != null) {
                    c2052007u7 = eCSearchResultFragment2.s;
                } else {
                    c2052007u7 = null;
                }
                C1182800gmB c1182800gmBLJFF = C1182480glf.LJFF(c2052007u7);
                c1182800gmBLJFF.getClass();
                if (!Intrinsics.areEqual(c1182800gmBLJFF, C1171290gTc.LIZIZ)) {
                    c1182800gmBLJFF.LJFF = System.currentTimeMillis();
                }
                ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
                ECSearchParam eCSearchParam3 = this.LIZIZ.d;
                eCSearchHelper.getClass();
                if (ECSearchHelper.LJ(eCSearchParam3)) {
                    C898610Z6y.LJFF = false;
                    C898610Z6y.LJ = true;
                    C898610Z6y.LIZ = false;
                    C898610Z6y.LIZIZ = null;
                    C898610Z6y.LIZLLL = null;
                    C898610Z6y.LIZJ = null;
                }
                this.LIZIZ.b.postValue(LoadStatus.Initialize);
            }

            @Override // X.InterfaceC1181730gkS
            public final void LJFF(int i, SearchCommodityAggregateResponse response, SearchResultParam searchResultParam, boolean z) {
                Boolean boolValueOf;
                String keyword;
                Integer numValueOf;
                String searchSource;
                String imprId;
                boolean z2;
                ChunkReadingReport chunkReadingReport;
                C2052007u7 c2052007u7;
                String imprId2;
                Object extra;
                Map linkedHashMap;
                C0Z5B c0z5bLIZ;
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRequestEndSuccess fragment status: ");
                ECSearchResultFragment eCSearchResultFragment = this.LIZIZ.e;
                if (eCSearchResultFragment != null) {
                    boolValueOf = Boolean.valueOf(eCSearchResultFragment.isAdded());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", requestType: ");
                sb.append(i);
                sb.append(", keyword: ");
                if (searchResultParam != null) {
                    keyword = searchResultParam.getKeyword();
                } else {
                    keyword = null;
                }
                sb.append(keyword);
                sb.append(", response items: ");
                List<SearchAggregateCommodity> items = response.getItems();
                if (items != null) {
                    numValueOf = Integer.valueOf(items.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" searchSource: ");
                if (searchResultParam != null) {
                    searchSource = searchResultParam.getSearchSource();
                } else {
                    searchSource = null;
                }
                sb.append(searchSource);
                sb.append(",searchId:");
                sb.append(this.LIZIZ.kl1());
                sb.append(",logPb:");
                LogPbBean logPb = response.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                sb.append(imprId);
                sb.append(", isFromRecreate = ");
                sb.append(z);
                C1181120gjT.LIZLLL("ECSearchRequest", StringBuilderCache.release(sb));
                ECSearchResultFragment eCSearchResultFragment2 = this.LIZIZ.e;
                if (eCSearchResultFragment2 != null && !eCSearchResultFragment2.isAdded()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (i == 1 && (c0z5bLIZ = C0Z5C.LIZ()) != null) {
                        C1182040gkx c1182040gkx = this.LIZIZ;
                        c0z5bLIZ.LIZLLL = 2;
                        c0z5bLIZ.LJ = c1182040gkx.kl1();
                        return;
                    }
                    return;
                }
                if (!C014H.LIZJ()) {
                    this.LIZIZ.hl1(i, response, searchResultParam, z, this.LIZ);
                }
                C1182040gkx c1182040gkx2 = this.LIZIZ;
                c1182040gkx2.getClass();
                if (i != 1) {
                    if (i == 2) {
                        ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
                        ECSearchParam eCSearchParam = c1182040gkx2.d;
                        eCSearchHelper.getClass();
                        if (ECSearchHelper.LJ(eCSearchParam)) {
                            C898610Z6y.LIZIZ(response, true);
                        }
                        C1182520glj c1182520glj = C1182520glj.LIZ;
                        C1182510gli c1182510gliLIZJ = C1182520glj.LIZJ(searchResultParam);
                        c1182510gliLIZJ.LJ();
                        if (!Intrinsics.areEqual(c1182510gliLIZJ, C1182600glr.LIZ)) {
                            c1182510gliLIZJ.LJIILIIL = 0;
                        }
                        c1182040gkx2.b.postValue(LoadStatus.LoadMoreSuccess);
                    }
                } else {
                    ECSearchHelper eCSearchHelper2 = ECSearchHelper.LIZ;
                    ECSearchParam eCSearchParam2 = c1182040gkx2.d;
                    eCSearchHelper2.getClass();
                    if (ECSearchHelper.LJ(eCSearchParam2)) {
                        C898610Z6y.LIZIZ(response, false);
                    }
                    ChunkReadingReport chunkReadingReport2 = response.s;
                    if (chunkReadingReport2 != null) {
                        chunkReadingReport = new ChunkReadingReport(new ArrayList(chunkReadingReport2.LIZ()), chunkReadingReport2.LIZIZ);
                    } else {
                        chunkReadingReport = null;
                    }
                    C1182480glf c1182480glf = C1182480glf.LIZ;
                    ECSearchResultFragment eCSearchResultFragment3 = c1182040gkx2.e;
                    if (eCSearchResultFragment3 != null) {
                        c2052007u7 = eCSearchResultFragment3.s;
                    } else {
                        c2052007u7 = null;
                    }
                    C1182800gmB c1182800gmBLJFF = C1182480glf.LJFF(c2052007u7);
                    LogPbBean logPb2 = response.getLogPb();
                    if (logPb2 != null) {
                        imprId2 = logPb2.getImprId();
                    } else {
                        imprId2 = null;
                    }
                    c1182800gmBLJFF.getClass();
                    C1182800gmB c1182800gmB = C1171290gTc.LIZIZ;
                    if (!Intrinsics.areEqual(c1182800gmBLJFF, c1182800gmB)) {
                        c1182800gmBLJFF.LJJIFFI = imprId2;
                    }
                    c1182800gmBLJFF.LIZJ();
                    c1182800gmBLJFF.LJJII = 0;
                    if (!Intrinsics.areEqual(c1182800gmBLJFF, c1182800gmB)) {
                        c1182800gmBLJFF.LJIIZILJ = response;
                    }
                    c1182800gmBLJFF.LJJI = response.serverTimeCost;
                    int listCount = response.getListCount();
                    if (!Intrinsics.areEqual(c1182800gmBLJFF, c1182800gmB)) {
                        c1182800gmBLJFF.LJIJI = listCount;
                    }
                    if (!Intrinsics.areEqual(c1182800gmBLJFF, c1182800gmB)) {
                        c1182800gmBLJFF.LJJII = 0;
                        c1182800gmBLJFF.LJJIII = null;
                        c1182800gmBLJFF.LJJIIJ = 0;
                    }
                    if (chunkReadingReport != null && !Intrinsics.areEqual(c1182800gmBLJFF, c1182800gmB)) {
                        c1182800gmBLJFF.LJJIIZ = chunkReadingReport.copy();
                    }
                    ChunkInfo chunkInfoLJJZ = response.LJJZ();
                    if (chunkInfoLJJZ != null && (extra = chunkInfoLJJZ.getExtra()) != null) {
                        if (!(extra instanceof Map) || (linkedHashMap = (Map) extra) == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        c1182800gmBLJFF.LIZLLL(linkedHashMap);
                    }
                    List<SearchAggregateCommodity> items2 = response.getItems();
                    if (items2 != null && items2.size() > 0) {
                        c1182040gkx2.b.postValue(LoadStatus.InitializeSuccess);
                    } else {
                        c1182040gkx2.b.postValue(LoadStatus.InitializeEmpty);
                    }
                }
                c1182040gkx2.jl1(i, response);
                if (i != 1) {
                    if (i == 2) {
                        ECSearchHybridService.LIZ.getClass();
                        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
                        if (eCSearchHybridServiceLIZ != null) {
                            eCSearchHybridServiceLIZ.LJJI();
                            ECSearchImageOptHelper.LIZ.LIZJ(null, response.getItems());
                        }
                    }
                } else {
                    ECSearchHybridService.LIZ.getClass();
                    ECSearchHybridService eCSearchHybridServiceLIZ2 = C0YDX.LIZ();
                    if (eCSearchHybridServiceLIZ2 != null) {
                        eCSearchHybridServiceLIZ2.LJJI();
                        ECSearchImageOptHelper.LIZ.LJI(null, response.getItems());
                    }
                }
                if (C014H.LIZJ()) {
                    this.LIZIZ.hl1(i, response, searchResultParam, z, this.LIZ);
                }
                this.LIZ = 0L;
            }

            @Override // X.InterfaceC1181730gkS
            public final void LJI(int i, int i2, String str, SearchCommodityAggregateResponse searchCommodityAggregateResponse, SearchResultParam searchResultParam, Throwable th) {
                Boolean boolValueOf;
                String keyword;
                Integer numValueOf;
                String searchSource;
                boolean z;
                C2052007u7 c2052007u7;
                Class<?> cls;
                String message;
                C0Z5B c0z5bLIZ;
                List<SearchAggregateCommodity> items;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRequestEndError fragment status: ");
                ECSearchResultFragment eCSearchResultFragment = this.LIZIZ.e;
                if (eCSearchResultFragment != null) {
                    boolValueOf = Boolean.valueOf(eCSearchResultFragment.isAdded());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", errorCode: ");
                sb.append(i2);
                sb.append(", errorMsg: ");
                sb.append(str);
                sb.append(", requestType: ");
                sb.append(i);
                sb.append(", keyword: ");
                if (searchResultParam != null) {
                    keyword = searchResultParam.getKeyword();
                } else {
                    keyword = null;
                }
                sb.append(keyword);
                sb.append(", response items: ");
                if (searchCommodityAggregateResponse != null && (items = searchCommodityAggregateResponse.getItems()) != null) {
                    numValueOf = Integer.valueOf(items.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" searchSource: ");
                if (searchResultParam != null) {
                    searchSource = searchResultParam.getSearchSource();
                } else {
                    searchSource = null;
                }
                sb.append(searchSource);
                sb.append(",searchId:");
                sb.append(this.LIZIZ.kl1());
                C1181120gjT.LIZJ("ECSearchRequest", StringBuilderCache.release(sb), null);
                ECSearchResultFragment eCSearchResultFragment2 = this.LIZIZ.e;
                if (eCSearchResultFragment2 != null && !eCSearchResultFragment2.isAdded()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (i == 1 && (c0z5bLIZ = C0Z5C.LIZ()) != null) {
                        c0z5bLIZ.LIZLLL = 2;
                        return;
                    }
                    return;
                }
                if (!C014H.LIZJ()) {
                    this.LIZIZ.gl1(i, searchCommodityAggregateResponse, searchResultParam, this.LIZ);
                }
                C1182040gkx c1182040gkx = this.LIZIZ;
                c1182040gkx.getClass();
                if (i != 1) {
                    if (i != 2) {
                        if (i == 2) {
                        }
                    } else {
                        C1182520glj c1182520glj = C1182520glj.LIZ;
                        C1182510gli c1182510gliLIZJ = C1182520glj.LIZJ(searchResultParam);
                        c1182510gliLIZJ.LJ();
                        if (!Intrinsics.areEqual(c1182510gliLIZJ, C1182600glr.LIZ)) {
                            c1182510gliLIZJ.LJIILIIL = 1;
                        }
                        c1182040gkx.b.postValue(LoadStatus.LoadMoreError);
                    }
                    C0YWJ c0ywj = c1182040gkx.i;
                    if (c0ywj == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commodityModel");
                        c0ywj = null;
                    }
                    c0ywj.LJIIJJI(null);
                } else {
                    C1182480glf c1182480glf = C1182480glf.LIZ;
                    ECSearchResultFragment eCSearchResultFragment3 = c1182040gkx.e;
                    if (eCSearchResultFragment3 != null) {
                        c2052007u7 = eCSearchResultFragment3.s;
                    } else {
                        c2052007u7 = null;
                    }
                    C1182800gmB c1182800gmBLJFF = C1182480glf.LJFF(c2052007u7);
                    c1182800gmBLJFF.LIZJ();
                    if (th instanceof NetworkNotAvailabeException) {
                        c1182800gmBLJFF.LJJII = 2;
                        c1182800gmBLJFF.LJJIIJ = 1;
                        c1182800gmBLJFF.LJJIII = th.getMessage();
                    } else if (th instanceof CronetIOException) {
                        CronetIOException cronetIOException = (CronetIOException) th;
                        int statusCode = cronetIOException.getStatusCode();
                        if (statusCode > 0) {
                            c1182800gmBLJFF.LJJII = 3;
                            c1182800gmBLJFF.LJJIIJ = statusCode;
                        } else {
                            c1182800gmBLJFF.LJJII = 2;
                            c1182800gmBLJFF.LJJIIJ = 100;
                        }
                        String message2 = cronetIOException.getMessage();
                        if (message2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append('(');
                            sb2.append(statusCode);
                            sb2.append(')');
                            String strSubstring = message2.substring(0, RangesKt___RangesKt.coerceAtMost(message2.length(), 100));
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb2.append(strSubstring);
                            c1182800gmBLJFF.LJJIII = StringBuilderCache.release(sb2);
                            if (StringsKt__StringsKt.contains$default((CharSequence) message2, (CharSequence) "PROXY_CONNECTION_FAILED", false, 2, (Object) null)) {
                                c1182800gmBLJFF.LJJIIJ = 2;
                            } else if (StringsKt__StringsKt.contains$default((CharSequence) message2, (CharSequence) "HTTP2_PROTOCOL_ERROR", false, 2, (Object) null)) {
                                c1182800gmBLJFF.LJJIIJ = 3;
                            } else if (StringsKt__StringsKt.contains$default((CharSequence) message2, (CharSequence) "TTNET_APP_TIMED_OUT", false, 2, (Object) null)) {
                                c1182800gmBLJFF.LJJIIJ = 4;
                            }
                        }
                    } else {
                        if (th != null) {
                            cls = th.getClass();
                        } else {
                            cls = null;
                        }
                        if (Intrinsics.areEqual(cls, IOException.class)) {
                            String message3 = th.getMessage();
                            if (message3 != null) {
                                if (StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "missing CR", false, 2, (Object) null)) {
                                    c1182800gmBLJFF.LJJII = 4;
                                    c1182800gmBLJFF.LJJIIJ = 3;
                                } else if (StringsKt__StringsKt.contains$default((CharSequence) message3, (CharSequence) "Premature EOF", false, 2, (Object) null)) {
                                    c1182800gmBLJFF.LJJII = 4;
                                    c1182800gmBLJFF.LJJIIJ = 2;
                                } else {
                                    c1182800gmBLJFF.LJJII = 2;
                                    c1182800gmBLJFF.LJJIIJ = 101;
                                }
                            }
                            c1182800gmBLJFF.LJJIII = th.getMessage();
                        } else if (th instanceof MalformedJsonException) {
                            c1182800gmBLJFF.LJJII = 4;
                            c1182800gmBLJFF.LJJIIJ = 1;
                            c1182800gmBLJFF.LJJIII = th.getMessage();
                        } else if (th instanceof ApiServerException) {
                            c1182800gmBLJFF.LJJII = 5;
                            ApiException apiException = (ApiException) th;
                            c1182800gmBLJFF.LJJIIJ = apiException.getErrorCode();
                            c1182800gmBLJFF.LJJIII = apiException.getMessage();
                        } else {
                            c1182800gmBLJFF.LJJII = 2;
                            c1182800gmBLJFF.LJJIIJ = 0;
                            if (th != null && (message = th.getMessage()) != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(th.getClass().getName());
                                sb3.append('(');
                                String strSubstring2 = message.substring(0, RangesKt___RangesKt.coerceAtMost(message.length(), 100));
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                sb3.append(strSubstring2);
                                sb3.append(')');
                                String strRelease = StringBuilderCache.release(sb3);
                                c1182800gmBLJFF.LJJIII = strRelease;
                                if (StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) "TTNET_APP_TIMED_OUT", false, 2, (Object) null)) {
                                    c1182800gmBLJFF.LJJII = 4;
                                }
                            }
                        }
                    }
                    c1182800gmBLJFF.LIZ();
                    c1182040gkx.b.postValue(LoadStatus.InitializeError);
                }
                if (C014H.LIZJ()) {
                    this.LIZIZ.gl1(i, searchCommodityAggregateResponse, searchResultParam, this.LIZ);
                }
                this.LIZ = 0L;
            }
        };
        this.z = "";
    }

    public final void ol1(ECSearchParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.d = param;
        this.f3009m.keyword = param.getKeyword();
        this.f3009m.extra = param.getExtra();
    }

    public final void il1(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
        SearchResultParam searchResultParam;
        String strLJJZZIII;
        ECSearchParam eCSearchParam = this.d;
        String strLJJZZIII2 = null;
        if (eCSearchParam != null && (searchResultParam = eCSearchParam.getSearchResultParam()) != null) {
            if (searchCommodityAggregateResponse != null) {
                strLJJZZIII = searchCommodityAggregateResponse.LJJZZIII();
            } else {
                strLJJZZIII = null;
            }
            searchResultParam.setEcomSearchPassThrough(strLJJZZIII);
        }
        ECSearchRequestParam eCSearchRequestParam = this.f3009m;
        if (searchCommodityAggregateResponse != null) {
            strLJJZZIII2 = searchCommodityAggregateResponse.LJJZZIII();
        }
        eCSearchRequestParam.ecomSearchPassThrough = strLJJZZIII2;
    }

    @Override // X.InterfaceC1182290glM
    public final void tb(JSONObject params) {
        ESCommonList eSCommonList;
        Integer resultType;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            SearchInsertCellJsbParams searchInsertCellJsbParams = (SearchInsertCellJsbParams) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), SearchInsertCellJsbParams.class);
            int rank = searchInsertCellJsbParams.getRank();
            if (rank < 0) {
                int i = 0;
                if (bl1()) {
                    rank = 0;
                } else {
                    List<SearchAggregateCommodity> items = getItems();
                    rank = 1;
                    if (items != null) {
                        for (Object obj : items) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj;
                            Integer resultType2 = searchAggregateCommodity.getResultType();
                            if ((resultType2 != null && resultType2.intValue() == 22) || ((resultType = searchAggregateCommodity.getResultType()) != null && resultType.intValue() == 9999)) {
                                rank = i2;
                            }
                            i = i2;
                        }
                    }
                }
            }
            SearchAggregateCommodity cellInfo = searchInsertCellJsbParams.getCellInfo();
            if (cellInfo != null && (eSCommonList = this.h) != null) {
                eSCommonList.LIZ(cellInfo, rank);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.ecs32", "inscarbly", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("ECSearchResultListViewModel", "insertCardByLynx error", e);
        }
    }

    public void el1(RefreshTrigger refresh) {
        String clientEngineExtra;
        boolean z;
        int needCorrect;
        ECSearchResultFragment eCSearchResultFragment;
        InterfaceC1181990gks interfaceC1181990gksIV;
        ECSearchResultFragment eCSearchResultFragment2;
        InterfaceC1181990gks interfaceC1181990gksIV2;
        ECSearchResultFragment eCSearchResultFragment3;
        InterfaceC1181990gks interfaceC1181990gksIV3;
        ECSearchRequestViewModel eCSearchRequestViewModel;
        FilterViewModel filterViewModelLIZIZ;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        this.A = null;
        ECSearchRequestParam eCSearchRequestParam = this.f3009m;
        eCSearchRequestParam.cursor = 0;
        eCSearchRequestParam.level = "";
        eCSearchRequestParam.shownCount = 0;
        eCSearchRequestParam.sortParams = null;
        eCSearchRequestParam.originalSearchId = null;
        ECSearchParam eCSearchParam = this.d;
        if (eCSearchParam != null && (searchResultParam2 = eCSearchParam.getSearchResultParam()) != null) {
            clientEngineExtra = searchResultParam2.getClientEngineExtra();
        } else {
            clientEngineExtra = null;
        }
        eCSearchRequestParam.clientEngineExtra = clientEngineExtra;
        ECSearchRequestParam eCSearchRequestParam2 = this.f3009m;
        ECSearchParam eCSearchParam2 = this.d;
        ECSearchResultFragment eCSearchResultFragment4 = this.e;
        if (eCSearchResultFragment4 != null && eCSearchResultFragment4.KV()) {
            z = true;
        } else {
            z = false;
        }
        eCSearchRequestParam2.searchSource = C1168190gOc.LIZIZ(eCSearchParam2, z);
        ECSearchRequestParam eCSearchRequestParam3 = this.f3009m;
        ECSearchParam eCSearchParam3 = this.d;
        if (eCSearchParam3 != null && (searchResultParam = eCSearchParam3.getSearchResultParam()) != null) {
            needCorrect = searchResultParam.getNeedCorrect();
        } else {
            needCorrect = 1;
        }
        eCSearchRequestParam3.correctType = needCorrect;
        this.f3009m.hasSideBar = false;
        ECSearchResultFragment eCSearchResultFragment5 = this.e;
        if (eCSearchResultFragment5 != null && (filterViewModelLIZIZ = C1187770guC.LIZIZ(eCSearchResultFragment5)) != null) {
            filterViewModelLIZIZ.b = false;
        }
        Yk1(this.f3009m);
        il1(null);
        this.c.postValue(refresh);
        ECSearchRequestViewModel eCSearchRequestViewModel2 = this.n;
        if (eCSearchRequestViewModel2 != null) {
            ECSearchRequestParam reqParam = this.f3009m;
            Intrinsics.checkNotNullParameter(reqParam, "reqParam");
            eCSearchRequestViewModel2.c = reqParam;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendSearchRequest on refresh, trigger:");
        sb.append(refresh);
        sb.append(", keyword:");
        sb.append(this.f3009m.keyword);
        sb.append(", searchSource:");
        sb.append(this.f3009m.searchSource);
        sb.append(", cursor:");
        sb.append(this.f3009m.cursor);
        C1181120gjT.LIZLLL("ECSearchRequest", StringBuilderCache.release(sb));
        if (!ml1() && (eCSearchRequestViewModel = this.n) != null) {
            eCSearchRequestViewModel.fl1(1, null);
        }
        if (SearchTabIndexRollbackSwitchSettings.LIZIZ(this.d) && (eCSearchResultFragment3 = this.e) != null && (interfaceC1181990gksIV3 = eCSearchResultFragment3.IV()) != null) {
            interfaceC1181990gksIV3.LJIIJJI();
        }
        if (C1174280gYR.LIZ()) {
            if (SearchTabIndexRollbackSwitchSettings.LIZIZ(this.d) && (eCSearchResultFragment2 = this.e) != null && (interfaceC1181990gksIV2 = eCSearchResultFragment2.IV()) != null) {
                interfaceC1181990gksIV2.LJIIZILJ();
            }
            if (SearchTabIndexRollbackSwitchSettings.LIZIZ(this.d) && (eCSearchResultFragment = this.e) != null && (interfaceC1181990gksIV = eCSearchResultFragment.IV()) != null) {
                interfaceC1181990gksIV.LIZ();
            }
        }
    }

    public static void dl1(SearchCommodityAggregateResponse searchCommodityAggregateResponse, boolean z) {
        List<SearchAggregateCommodity> items;
        if (searchCommodityAggregateResponse != null && (items = searchCommodityAggregateResponse.getItems()) != null && !items.isEmpty()) {
            if (z) {
                TransmitHandler transmitHandler = ECSearchJatoTool.LIZ;
                ECSearchJatoTool.LIZ(new int[]{2, 8, 16, 1}, 1000L, ECSearchJatoTrigger.ON_REFRESH);
            } else {
                TransmitHandler transmitHandler2 = ECSearchJatoTool.LIZ;
                ECSearchJatoTool.LIZ(new int[]{2, 8}, 1000L, ECSearchJatoTrigger.ON_SHOW_LOAD_MORE_RESULT);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void jl1(int r11, com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r12) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1182040gkx.jl1(int, com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse):void");
    }

    public final void nl1(Integer num, String str, boolean z) {
        String strBuildAddress;
        if (str != null && num != null) {
            strBuildAddress = ECSearchAddressService.INSTANCE.buildAddress(str, num.intValue());
        } else {
            strBuildAddress = null;
        }
        IECSearchAddressService.DefaultImpls.setAddress$default(ECSearchAddressService.INSTANCE, strBuildAddress, z ? 1 : 0, false, 4, null);
        if (strBuildAddress == null) {
            strBuildAddress = this.z;
        }
        this.z = strBuildAddress;
    }

    public final void gl1(int i, SearchCommodityAggregateResponse searchCommodityAggregateResponse, SearchResultParam searchResultParam, long j) {
        String enterFrom;
        ECSearchBizScene eCSearchBizSceneHV;
        ECSearchBizScene eCSearchBizSceneHV2;
        if (i != 1) {
            if (i == 2) {
                ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
                ECSearchParam eCSearchParam = this.d;
                eCSearchHelper.getClass();
                if (ECSearchHelper.LJ(eCSearchParam) && C898610Z6y.LIZ() && C898610Z6y.LIZ && C898610Z6y.LJ) {
                    Lazy lazy = ECSearchContext.LIZ;
                    ECSearchParam eCSearchParam2 = this.d;
                    ECSearchResultFragment eCSearchResultFragment = this.e;
                    CommodityResultParam commodityResultParam = this.A;
                    String str = C898610Z6y.LIZJ;
                    if (eCSearchResultFragment == null || (eCSearchBizSceneHV2 = eCSearchResultFragment.HV()) == null) {
                        eCSearchBizSceneHV2 = ECSearchBizScene.EC_SEARCH;
                    }
                    ECSearchContext.LIZLLL(0, eCSearchParam2, searchResultParam, eCSearchResultFragment, searchCommodityAggregateResponse, commodityResultParam, j, str, eCSearchBizSceneHV2);
                    return;
                }
                return;
            }
            return;
        }
        C0Z5B c0z5bLIZ = C0Z5C.LIZ();
        if (c0z5bLIZ != null) {
            c0z5bLIZ.LIZLLL = 1;
        }
        Lazy lazy2 = ECSearchContext.LIZ;
        ECSearchParam eCSearchParam3 = this.d;
        ECSearchResultFragment eCSearchResultFragment2 = this.e;
        CommodityResultParam commodityResultParam2 = this.A;
        if (eCSearchParam3 != null) {
            enterFrom = eCSearchParam3.getEnterFrom();
        } else {
            enterFrom = null;
        }
        ECSearchResultFragment eCSearchResultFragment3 = this.e;
        if (eCSearchResultFragment3 == null || (eCSearchBizSceneHV = eCSearchResultFragment3.HV()) == null) {
            eCSearchBizSceneHV = ECSearchBizScene.EC_SEARCH;
        }
        ECSearchContext.LIZLLL(0, eCSearchParam3, searchResultParam, eCSearchResultFragment2, searchCommodityAggregateResponse, commodityResultParam2, j, enterFrom, eCSearchBizSceneHV);
    }

    public final void hl1(int i, SearchCommodityAggregateResponse searchCommodityAggregateResponse, SearchResultParam searchResultParam, boolean z, long j) {
        String enterFrom;
        ECSearchBizScene eCSearchBizSceneHV;
        C614260NwL c614260NwL;
        MarketingComponent marketingComponentLJLILLLLZI;
        String searchSource;
        String enterFrom2;
        String enterFromSecond;
        Integer numValueOf;
        GlobalDoodleConfig globalDoodleConfig;
        SearchAggregateCommodity searchAggregateCommodity;
        List<SearchAggregateCommodity> items;
        ECSearchBizScene eCSearchBizSceneHV2;
        boolean zOptBoolean = true;
        if (i != 1) {
            if (i == 2) {
                ECSearchHelper eCSearchHelper = ECSearchHelper.LIZ;
                ECSearchParam eCSearchParam = this.d;
                eCSearchHelper.getClass();
                if (ECSearchHelper.LJ(eCSearchParam) && C898610Z6y.LIZ() && C898610Z6y.LIZ && C898610Z6y.LJ) {
                    C898610Z6y.LJ = false;
                    Lazy lazy = ECSearchContext.LIZ;
                    ECSearchParam eCSearchParam2 = this.d;
                    ECSearchResultFragment eCSearchResultFragment = this.e;
                    CommodityResultParam commodityResultParam = this.A;
                    String str = C898610Z6y.LIZJ;
                    if (eCSearchResultFragment == null || (eCSearchBizSceneHV2 = eCSearchResultFragment.HV()) == null) {
                        eCSearchBizSceneHV2 = ECSearchBizScene.EC_SEARCH;
                    }
                    ECSearchContext.LIZLLL(1, eCSearchParam2, searchResultParam, eCSearchResultFragment, searchCommodityAggregateResponse, commodityResultParam, j, str, eCSearchBizSceneHV2);
                    return;
                }
                return;
            }
            return;
        }
        if (!C014H.LIZJ()) {
            List<SearchAggregateCommodity> items2 = getItems();
            if (C1170940gT3.LIZ(items2) && (globalDoodleConfig = searchCommodityAggregateResponse.getGlobalDoodleConfig()) != null && globalDoodleConfig.resultFrom == 1 && items2 != null && (searchAggregateCommodity = items2.get(0)) != null && (items = searchCommodityAggregateResponse.getItems()) != null) {
                items.add(0, searchAggregateCommodity);
            }
        }
        System.currentTimeMillis();
        C0Z5B c0z5bLIZ = C0Z5C.LIZ();
        if (c0z5bLIZ != null) {
            c0z5bLIZ.LIZLLL = 0;
            c0z5bLIZ.LJ = kl1();
        }
        String bizParams = null;
        if (z) {
            ECSearchRequestMonitorEvent eCSearchRequestMonitorEvent = new ECSearchRequestMonitorEvent();
            eCSearchRequestMonitorEvent.LJJI("is_from_recreate", ProfileManager.VERSION);
            if (searchResultParam != null) {
                searchSource = searchResultParam.getSearchSource();
            } else {
                searchSource = null;
            }
            eCSearchRequestMonitorEvent.LJJI("search_source", searchSource);
            ECSearchParam eCSearchParam3 = this.d;
            if (eCSearchParam3 != null) {
                enterFrom2 = eCSearchParam3.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            eCSearchRequestMonitorEvent.LJJIJIIJI(enterFrom2);
            ECSearchParam eCSearchParam4 = this.d;
            if (eCSearchParam4 != null) {
                enterFromSecond = eCSearchParam4.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            eCSearchRequestMonitorEvent.LJJJLL(enterFromSecond);
            ECSearchParam eCSearchParam5 = this.d;
            if (eCSearchParam5 != null) {
                numValueOf = Integer.valueOf(eCSearchParam5.getPageType());
            } else {
                numValueOf = null;
            }
            eCSearchRequestMonitorEvent.LJJI("page_type", String.valueOf(numValueOf));
            eCSearchRequestMonitorEvent.post();
        } else {
            Lazy lazy2 = ECSearchContext.LIZ;
            ECSearchParam eCSearchParam6 = this.d;
            ECSearchResultFragment eCSearchResultFragment2 = this.e;
            CommodityResultParam commodityResultParam2 = this.A;
            if (eCSearchParam6 != null) {
                enterFrom = eCSearchParam6.getEnterFrom();
            } else {
                enterFrom = null;
            }
            ECSearchResultFragment eCSearchResultFragment3 = this.e;
            if (eCSearchResultFragment3 == null || (eCSearchBizSceneHV = eCSearchResultFragment3.HV()) == null) {
                eCSearchBizSceneHV = ECSearchBizScene.EC_SEARCH;
            }
            ECSearchContext.LIZLLL(1, eCSearchParam6, searchResultParam, eCSearchResultFragment2, searchCommodityAggregateResponse, commodityResultParam2, j, enterFrom, eCSearchBizSceneHV);
        }
        if (C014H.LIZJ()) {
            return;
        }
        try {
            if (searchCommodityAggregateResponse != null && (marketingComponentLJLILLLLZI = searchCommodityAggregateResponse.LJLILLLLZI()) != null) {
                bizParams = marketingComponentLJLILLLLZI.getBizParams();
            }
            JSONObject jSONObject = new JSONObject(new JSONObject(bizParams).optString("data_v2", ""));
            if (jSONObject.optInt("type", -1) != 6) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("search_task_data");
            ECSearchResultFragment eCSearchResultFragment4 = this.e;
            if (eCSearchResultFragment4 == null || (c614260NwL = eCSearchResultFragment4.u) == null) {
                return;
            }
            if (jSONObjectOptJSONObject != null) {
                zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_reset_countdown", true);
            }
            c614260NwL.LJIILL(zOptBoolean);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.ecs32", "showMallCoinTask", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
