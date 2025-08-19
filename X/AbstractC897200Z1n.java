package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.MemoryLeakLegacyRepairExperiment;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.WaterfallSearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Z1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC897200Z1n<T, RESPONSE extends ISearchBusinessModel> extends C0Z3G<T, RESPONSE> {
    public InterfaceC897260Z1t flyingRequest;
    public GlobalDoodleConfig globalDoodleConfig;
    public int hotSearchSource;
    public String keyWordFromParam;
    public ISearchKeywordContract$IKeywordPresenter keywordPresenter;
    public GlobalDoodleConfig lastGlobalDoodleConfig;
    public boolean mIsRefresh;
    public final INearbyService nearbyService;
    public FilterOption option;
    public String requestId;
    public SearchBackgroundConfig searchBackgroundConfig;
    public SearchImmersiveConfig searchImmersiveConfig;
    public SearchResultParam searchResultParam;
    public String searchSource;
    public int tabIndex;
    public WaterfallSearchBackgroundConfig waterfallSearchBackgroundConfig;
    public C0YZI<T> itemDataModel = new C0YZI<>();
    public boolean isFirstRefresh = true;

    public abstract int LJJJJJ();

    public void LJJJJZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final GlobalDoodleConfig LJJIIJ() {
        return this.globalDoodleConfig;
    }

    public final int LJJIIZI() {
        return this.hotSearchSource;
    }

    public C0YZI<T> LJJIJIIJIL() {
        return this.itemDataModel;
    }

    public final ISearchKeywordContract$IKeywordPresenter LJJIJL() {
        return this.keywordPresenter;
    }

    public final String LJJJ() {
        return this.requestId;
    }

    public final SearchResultParam LJJJJI() {
        return this.searchResultParam;
    }

    public final String LJJJJIZL() {
        return this.searchSource;
    }

    public final QueryCorrectInfo LJJIZ() {
        T t2 = this.mData;
        if (t2 == null) {
            return null;
        }
        return ((ISearchBusinessModel) t2).getQueryCorrectInfo();
    }

    public final String LJJJIL() {
        String searchEnterFromPage;
        SearchResultParam searchResultParam = this.searchResultParam;
        if (searchResultParam == null || (searchEnterFromPage = searchResultParam.getSearchEnterFromPage()) == null) {
            return "";
        }
        return searchEnterFromPage;
    }

    public final boolean LJJLJLI() {
        return !C1020003s3.LIZIZ(LJJIJIL());
    }

    @Override // X.AbstractC1023460cdB
    public List<T> getItems() {
        return LJJIJIIJIL().getItems();
    }

    @Override // X.C0G80
    public final void onUnbind() {
        super.onUnbind();
        if (MemoryLeakLegacyRepairExperiment.LIZ()) {
            LJIILL(null);
        }
    }

    public AbstractC897200Z1n() {
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(iNearbyServiceLIZIZ, "getService(...)");
        this.nearbyService = iNearbyServiceLIZIZ;
        this.searchSource = "";
    }

    public final void LJIJJ() {
        InterfaceC897260Z1t interfaceC897260Z1t = this.flyingRequest;
        if (interfaceC897260Z1t != null) {
            Intrinsics.checkNotNull(interfaceC897260Z1t);
            interfaceC897260Z1t.cancel();
            if (isLoading()) {
                this.mIsLoading = false;
            }
        }
    }

    public final String LJJJJ() {
        SearchCommonMobParam searchCommonMobParamLJII;
        String str;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(this.tabIndex)) == null || (str = searchCommonMobParamLJII.LIZ) == null) {
            return "";
        }
        return str;
    }

    public final List<GuideSearchWord> LJJIIZ() {
        String type;
        int i;
        T t2 = this.mData;
        if (t2 != null) {
            List<GuideSearchWord> guideSearchWordList = ((ISearchBusinessModel) t2).getGuideSearchWordList();
            if (guideSearchWordList != null) {
                int size = guideSearchWordList.size();
                GuideSearchWordsExtra guideSearchWordsExtraLJJLIIIIJ = ((ISearchBusinessModel) this.mData).LJJLIIIIJ();
                if (guideSearchWordsExtraLJJLIIIIJ != null) {
                    type = guideSearchWordsExtraLJJLIIIIJ.getType();
                } else {
                    type = null;
                }
                if (Intrinsics.areEqual(type, ProfileManager.VERSION)) {
                    i = 1;
                } else {
                    i = 3;
                }
                if (size < i) {
                }
            }
            return guideSearchWordList;
        }
        return null;
    }

    public final void LJJLJ() {
        this.mData = null;
        this.mIsNewDataEmpty = true;
        LJIL(null);
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onFailed(new Exception());
            }
        }
    }

    public final String LJJIJIL() {
        C899580ZAr keyword;
        String searchFrom;
        ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter = this.keywordPresenter;
        if (iSearchKeywordContract$IKeywordPresenter != null && (keyword = iSearchKeywordContract$IKeywordPresenter.getKeyword()) != null) {
            SearchResultParam searchResultParam = this.searchResultParam;
            if (searchResultParam == null || (searchFrom = searchResultParam.getSearchFrom()) == null) {
                searchFrom = "null";
            }
            if (Intrinsics.areEqual(searchFrom, "guide_search") && !C1020003s3.LIZIZ(keyword.LIZJ)) {
                return keyword.LIZJ;
            }
            if (this.mListQueryType != 1 && !C1020003s3.LIZIZ(keyword.LIZIZ)) {
                return keyword.LIZIZ;
            }
            return keyword.LIZ;
        }
        String str = this.keyWordFromParam;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void LJJJJZI(InterfaceC897260Z1t interfaceC897260Z1t) {
        this.flyingRequest = interfaceC897260Z1t;
    }

    public final void LJJJLL(int i) {
        this.hotSearchSource = i;
    }

    public final void LJJLI(ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter) {
        this.keywordPresenter = iSearchKeywordContract$IKeywordPresenter;
    }

    public final void LJJLIIIJLJLI(String str) {
        this.requestId = str;
    }

    public final void LJJLIIIJLLLLLLLZ(SearchResultParam searchResultParam) {
        this.searchResultParam = searchResultParam;
    }

    public final void LJJLIL(int i) {
        this.tabIndex = i;
    }

    public void LJIL(String str) {
        LJJIJIIJIL().dl1(str);
    }

    public final void LJJLIIIIJ(List<? extends T> list) {
        LJJLIIIJ(null, list);
    }

    public final void LJJLIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchSource = str;
    }

    public final <T> T LJJJJL(AbstractSearchRequest<T> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return (T) SearchNiceRequestTools.LIZJ(SearchToken.LIZJ, request);
    }

    public void LJJJJLI(C897230Z1q<RESPONSE> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, request, 0);
    }

    public final void LJJJLZIJ(FeedParam feedParam) {
        String searchKeyword;
        if (this.keywordPresenter != null) {
            return;
        }
        if (feedParam != null) {
            searchKeyword = feedParam.getSearchKeyword();
        } else {
            searchKeyword = null;
        }
        this.keyWordFromParam = searchKeyword;
    }

    @Override // X.C0G80
    /* renamed from: LJJJJJL */
    public void handleData(RESPONSE response) {
        try {
            LJJJJLL(response);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea21", "hd", "java/lang/Throwable", ProfileManager.VERSION);
            LJJI(this, th);
        }
    }

    @Override // X.C0G80
    public boolean checkParams(Object... param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!C1020003s3.LIZIZ(LJJII(param)) || param.length < 2) {
            return true;
        }
        return false;
    }

    public final String LJJII(Object... params) {
        Object[] objArr;
        Object[] objArr2;
        Intrinsics.checkNotNullParameter(params, "params");
        if (LJJLJLI()) {
            return LJJIJIL();
        }
        loop0: while (true) {
            objArr = params;
            while (objArr.length == 1) {
                Object obj = objArr[0];
                if (!(obj instanceof Object[])) {
                    break loop0;
                }
                if (!(obj instanceof Object[]) || (objArr2 = (Object[]) obj) == null) {
                    break;
                }
                objArr = objArr2;
            }
        }
        if (objArr.length > 1) {
            Object obj2 = objArr[1];
            if (obj2 instanceof String) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                return (String) obj2;
            }
            return "";
        }
        return "";
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        SearchResultParam searchResultParam;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.isFirstRefresh) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LJIIIIZZ(this.searchResultParam).LJIIL();
            this.isFirstRefresh = false;
        }
        if (generateListQueryType(params) == 1 && (searchResultParam = this.searchResultParam) != null) {
            searchResultParam.queryCorrectInfo = null;
        }
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    private final void LJJJJLL(RESPONSE response) throws JSONException {
        GlobalDoodleConfig globalDoodleConfig;
        String str;
        GlobalDoodleConfig globalDoodleConfig2;
        SearchBackgroundConfig searchBackgroundConfig;
        SearchImmersiveConfig searchImmersiveConfigLJJJJZI;
        JsonObject jsonObjectLIZJ;
        QueryCorrectInfo queryCorrectInfo;
        String strLJ;
        boolean z;
        String str2;
        GlobalDoodleConfig globalDoodleConfig3;
        String searchFrom;
        GlobalDoodleConfig globalDoodleConfig4;
        if (response != null) {
            globalDoodleConfig = response.getGlobalDoodleConfig();
        } else {
            globalDoodleConfig = null;
        }
        this.lastGlobalDoodleConfig = globalDoodleConfig;
        if (response != null && (globalDoodleConfig4 = response.getGlobalDoodleConfig()) != null) {
            str = globalDoodleConfig4.requestKeyword;
        } else {
            str = null;
        }
        if (!C1020003s3.LIZ(str, LJJIJIL())) {
            JSONObject jSONObject = new JSONObject();
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            String str3 = "null";
            if (iSearchCommonMobParamProviderLIZ == null) {
                strLJ = "null";
            } else {
                strLJ = C1165780gKj.LJ(iSearchCommonMobParamProviderLIZ.LJJIJIIJIL());
                Intrinsics.checkNotNullExpressionValue(strLJ, "getTabName(...)");
            }
            jSONObject.put("search_type", strLJ);
            SearchResultParam searchResultParam = this.searchResultParam;
            if (searchResultParam != null && (searchFrom = searchResultParam.getSearchFrom()) != null) {
                str3 = searchFrom;
            }
            jSONObject.put("search_from", str3);
            boolean z2 = false;
            if (LJJIZ() == null) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("is_correct", z);
            if (this.mListQueryType == 1) {
                z2 = true;
            }
            jSONObject.put("is_refresh", z2);
            if (response != null && (globalDoodleConfig3 = response.getGlobalDoodleConfig()) != null) {
                str2 = globalDoodleConfig3.requestKeyword;
            } else {
                str2 = null;
            }
            jSONObject.put("is_server_keyword_null", C1020003s3.LIZIZ(str2));
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_keyword_conflict", jSONObject, "com.ss.android.ugc.aweme.discover.presenter.SearchBaseModel", "com.ss.android.ugc.aweme.discover.presenter.SearchBaseModel", "checkKeywordConflict", "(Lcom/ss/android/ugc/aweme/discover/model/ISearchBusinessModel;)V", "0");
        }
        SearchResultParam searchResultParam2 = this.searchResultParam;
        if (searchResultParam2 != null) {
            if (response != null) {
                queryCorrectInfo = response.getQueryCorrectInfo();
            } else {
                queryCorrectInfo = null;
            }
            searchResultParam2.queryCorrectInfo = queryCorrectInfo;
        }
        SearchResultParam searchResultParam3 = this.searchResultParam;
        if (searchResultParam3 != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(searchResultParam3);
            searchResultShowEventLJIIIIZZ.LJJJI();
            searchResultShowEventLJIIIIZZ.LJIILL(response);
            if (response != null && (jsonObjectLIZJ = response.LIZJ()) != null) {
                searchResultShowEventLJIIIIZZ.LJJLIIIJ = jsonObjectLIZJ;
            }
            C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(this.searchResultParam);
            c1184960gpfLIZIZ.LIZLLL();
            c1184960gpfLIZIZ.LIZIZ(this.requestId);
        }
        if (response != null) {
            globalDoodleConfig2 = response.getGlobalDoodleConfig();
        } else {
            globalDoodleConfig2 = null;
        }
        this.globalDoodleConfig = globalDoodleConfig2;
        if (globalDoodleConfig2 != null) {
            NearbyBubbleStruct nearbyBubbleStruct = globalDoodleConfig2.nearbyBubbleStruct;
            if (nearbyBubbleStruct != null) {
                this.nearbyService.LLLLLLL(nearbyBubbleStruct);
            }
            GuideSceneInfo guideSceneInfo = globalDoodleConfig2.nearbyGuidSceneInfo;
            if (guideSceneInfo != null) {
                this.nearbyService.LLLLLLJ(guideSceneInfo);
            }
        }
        if (response != null) {
            searchBackgroundConfig = response.getSearchBackgroundConfig();
        } else {
            searchBackgroundConfig = null;
        }
        this.searchBackgroundConfig = searchBackgroundConfig;
        if (response != null) {
            searchImmersiveConfigLJJJJZI = response.LJJJJZI();
        } else {
            searchImmersiveConfigLJJJJZI = null;
        }
        this.searchImmersiveConfig = searchImmersiveConfigLJJJJZI;
        if (response != null && getListQueryType() == 1) {
            C897220Z1p.LIZ(response);
            this.requestId = response.getRequestId();
        }
        this.flyingRequest = null;
    }

    public static void LJJI(final AbstractC897200Z1n abstractC897200Z1n, Throwable th) {
        abstractC897200Z1n.getClass();
        C0Z5W c0z5wLIZ = C888730Ymy.LIZ(abstractC897200Z1n.hashCode(), C888370YmO.class);
        c0z5wLIZ.LJFF();
        c0z5wLIZ.LJ(abstractC897200Z1n);
        final Function1 function1 = null;
        c0z5wLIZ.LJI(new C0Z5Z(abstractC897200Z1n) { // from class: X.0Z1r
            public final /* synthetic */ AbstractC897200Z1n<Object, ISearchBusinessModel> LIZIZ;

            @Override // X.C0Z5Y
            public final void LIZIZ(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.LIZIZ.LJJLJ();
                Function1<Throwable, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(e);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZIZ = abstractC897200Z1n;
            }
        });
        c0z5wLIZ.LIZLLL(th);
    }

    public void LJIIZILJ(String str, List list) {
        try {
            LJJIJIIJIL().Zk1(str, list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea21", "ali", "java/lang/Throwable", ProfileManager.VERSION);
            LJJI(this, th);
        }
    }

    public void LJJLIIIJ(String str, List list) {
        try {
            LJJIJIIJIL().fl1(str, list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea21", "seli", "java/lang/Throwable", ProfileManager.VERSION);
            LJJI(this, th);
        }
    }

    public static void LJJLIIIJJI(C0Z5S c0z5s, List list) {
        try {
            C0YZI<T> c0yzi = c0z5s.itemDataModel;
            c0yzi.c = false;
            c0yzi.fl1(null, list);
        } finally {
            try {
            } finally {
            }
        }
    }

    public void LJJ(C897230Z1q<RESPONSE> request, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        request.b = this.searchResultParam;
        this.flyingRequest = request;
        LJJJJLI(request);
        AbstractSearchRequest<RESPONSE> abstractSearchRequest = request.c;
        if (abstractSearchRequest.LIZJ) {
            SearchResultParam searchResultParam = this.searchResultParam;
            String strLJI = abstractSearchRequest.LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            C1184950gpe.LIZJ(LJJJJJ(), searchResultParam, strLJI, z, false);
        }
    }
}
