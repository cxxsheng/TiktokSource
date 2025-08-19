package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.MemoryLeakLegacyRepairExperiment;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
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

/* renamed from: X.0Z1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC897210Z1o<T, RESPONSE extends ISearchBusinessModel> extends C0Z3G<T, RESPONSE> {
    public SearchResultParam b;
    public InterfaceC897260Z1t c;
    public ISearchKeywordContract$IKeywordPresenter d;
    public GlobalDoodleConfig e;
    public final INearbyService g;
    public String h;
    public String i;
    public int j;
    public final C0YZI<T> a = new C0YZI<>();
    public boolean f = true;

    @Override // X.AbstractC1023460cdB
    public final List<T> getItems() {
        return this.a.getItems();
    }

    public final String LJJ() {
        String searchEnterFromPage;
        SearchResultParam searchResultParam = this.b;
        if (searchResultParam == null || (searchEnterFromPage = searchResultParam.getSearchEnterFromPage()) == null) {
            return "";
        }
        return searchEnterFromPage;
    }

    @Override // X.C0G80
    public final void onUnbind() {
        super.onUnbind();
        if (MemoryLeakLegacyRepairExperiment.LIZ()) {
            LJIILL(null);
        }
    }

    public AbstractC897210Z1o() {
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(iNearbyServiceLIZIZ, "getService(...)");
        this.g = iNearbyServiceLIZIZ;
        this.i = "";
    }

    public final String LJJI() {
        SearchCommonMobParam searchCommonMobParamLJII;
        String str;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLJII = iSearchCommonMobParamProviderLIZ.LJII(this.j)) == null || (str = searchCommonMobParamLJII.LIZ) == null) {
            return "";
        }
        return str;
    }

    public final String LJIL() {
        C899580ZAr keyword;
        String searchFrom;
        ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter = this.d;
        if (iSearchKeywordContract$IKeywordPresenter != null && (keyword = iSearchKeywordContract$IKeywordPresenter.getKeyword()) != null) {
            SearchResultParam searchResultParam = this.b;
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
        return "";
    }

    public final void LJJIIZ() {
        this.mData = null;
        this.mIsNewDataEmpty = true;
        this.a.cl1();
        List<InterfaceC410620Fwf> list = this.mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onFailed(new Exception());
            }
        }
    }

    @Override // X.C0G80
    /* renamed from: LJJII, reason: merged with bridge method [inline-methods] */
    public void handleData(RESPONSE response) {
        try {
            LJJIIJ(response);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.sea39", "hd", "java/lang/Throwable", ProfileManager.VERSION);
            LJIIZILJ(this, th);
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!C1020003s3.LIZIZ(LJIJJ(param)) || param.length < 2) {
            return true;
        }
        return false;
    }

    public final String LJIJJ(Object... params) {
        Object[] objArr;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1020003s3.LIZIZ(LJIL())) {
            return LJIL();
        }
        loop0: while (true) {
            objArr = params;
            while (objArr.length == 1) {
                Object obj = objArr[0];
                if (!(obj instanceof Object[])) {
                    break loop0;
                }
                objArr = (Object[]) obj;
                if (objArr == null) {
                    break;
                }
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
    public boolean sendRequest(Object... params) {
        SearchResultParam searchResultParam;
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.f) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LJIIIIZZ(this.b).LJIIL();
            this.f = false;
        }
        if (generateListQueryType(params) == 1 && (searchResultParam = this.b) != null) {
            searchResultParam.queryCorrectInfo = null;
        }
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    public final void LJJIIJ(RESPONSE response) throws JSONException {
        String str;
        GlobalDoodleConfig globalDoodleConfig;
        JsonObject jsonObjectLIZJ;
        QueryCorrectInfo queryCorrectInfo;
        String strLJ;
        QueryCorrectInfo queryCorrectInfo2;
        boolean z;
        String str2;
        GlobalDoodleConfig globalDoodleConfig2;
        String searchFrom;
        GlobalDoodleConfig globalDoodleConfig3;
        if (response != null) {
            response.getGlobalDoodleConfig();
        }
        if (response != null && (globalDoodleConfig3 = response.getGlobalDoodleConfig()) != null) {
            str = globalDoodleConfig3.requestKeyword;
        } else {
            str = null;
        }
        if (!C1020003s3.LIZ(str, LJIL())) {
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
            SearchResultParam searchResultParam = this.b;
            if (searchResultParam != null && (searchFrom = searchResultParam.getSearchFrom()) != null) {
                str3 = searchFrom;
            }
            jSONObject.put("search_from", str3);
            T t2 = this.mData;
            if (t2 == null) {
                queryCorrectInfo2 = null;
            } else {
                queryCorrectInfo2 = ((ISearchBusinessModel) t2).getQueryCorrectInfo();
            }
            boolean z2 = false;
            if (queryCorrectInfo2 == null) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("is_correct", z);
            if (this.mListQueryType == 1) {
                z2 = true;
            }
            jSONObject.put("is_refresh", z2);
            if (response != null && (globalDoodleConfig2 = response.getGlobalDoodleConfig()) != null) {
                str2 = globalDoodleConfig2.requestKeyword;
            } else {
                str2 = null;
            }
            jSONObject.put("is_server_keyword_null", C1020003s3.LIZIZ(str2));
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_keyword_conflict", jSONObject, "com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityModel", "com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityModel", "checkKeywordConflict", "(Lcom/ss/android/ugc/aweme/discover/model/ISearchBusinessModel;)V", "0");
        }
        SearchResultParam searchResultParam2 = this.b;
        if (searchResultParam2 != null) {
            if (response != null) {
                queryCorrectInfo = response.getQueryCorrectInfo();
            } else {
                queryCorrectInfo = null;
            }
            searchResultParam2.queryCorrectInfo = queryCorrectInfo;
        }
        SearchResultParam searchResultParam3 = this.b;
        if (searchResultParam3 != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(searchResultParam3);
            searchResultShowEventLJIIIIZZ.LJJJI();
            searchResultShowEventLJIIIIZZ.LJIILL(response);
            if (response != null && (jsonObjectLIZJ = response.LIZJ()) != null) {
                searchResultShowEventLJIIIIZZ.LJJLIIIJ = jsonObjectLIZJ;
            }
            C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(this.b);
            c1184960gpfLIZIZ.LIZLLL();
            c1184960gpfLIZIZ.LIZIZ(this.h);
        }
        if (response != null) {
            globalDoodleConfig = response.getGlobalDoodleConfig();
        } else {
            globalDoodleConfig = null;
        }
        this.e = globalDoodleConfig;
        if (globalDoodleConfig != null) {
            NearbyBubbleStruct nearbyBubbleStruct = globalDoodleConfig.nearbyBubbleStruct;
            if (nearbyBubbleStruct != null) {
                this.g.LLLLLLL(nearbyBubbleStruct);
            }
            GuideSceneInfo guideSceneInfo = globalDoodleConfig.nearbyGuidSceneInfo;
            if (guideSceneInfo != null) {
                this.g.LLLLLLJ(guideSceneInfo);
            }
        }
        if (response != null) {
            response.getSearchBackgroundConfig();
            response.LJJJJZI();
            if (getListQueryType() == 1) {
                C897220Z1p.LIZ(response);
                this.h = response.getRequestId();
            }
        }
        this.c = null;
    }

    public static void LJIIZILJ(final AbstractC897210Z1o abstractC897210Z1o, Throwable th) {
        abstractC897210Z1o.getClass();
        C0Z5W c0z5wLIZ = C888730Ymy.LIZ(abstractC897210Z1o.hashCode(), C888370YmO.class);
        c0z5wLIZ.LJFF();
        final Function1 function1 = null;
        c0z5wLIZ.LJI(new C0Z5Z(abstractC897210Z1o) { // from class: X.0Z1s
            public final /* synthetic */ AbstractC897210Z1o<Object, ISearchBusinessModel> LIZIZ;

            @Override // X.C0Z5Y
            public final void LIZIZ(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.LIZIZ.LJJIIZ();
                Function1<Throwable, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(e);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZIZ = abstractC897210Z1o;
            }
        });
        c0z5wLIZ.LIZLLL(th);
    }
}
