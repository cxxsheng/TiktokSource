package Y;

import X.C0Z0A;
import X.C0Z8S;
import X.C1171180gTR;
import X.C1172270gVC;
import X.C1172410gVQ;
import X.C1B0H;
import X.C365601Nj;
import X.C895310Yxa;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer;
import com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.discover.absettings.SearchHistoryCompleteIsolationExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchMiddleSupportMultiTabsExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchParamsComleteDiffSkipSettings;
import com.ss.android.ugc.aweme.discover.model.CommoditySearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.PersonalSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryUtils;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.repo.IMallSearchAPi;
import com.ss.android.ugc.aweme.search.common.repo.SearchRepo;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.helper.SearchWordTypeManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ACallableS27S1200000_26 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$4(ACallableS27S1200000_26 aCallableS27S1200000_26) {
        Context context = (Context) aCallableS27S1200000_26.l1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            Object tag = activity.findViewById(R.id.content).getTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1347);
            if (tag instanceof Map) {
                Map map = (Map) tag;
                if (map.get(aCallableS27S1200000_26.s0) instanceof FEDataContainer) {
                    Object obj = map.get(aCallableS27S1200000_26.s0);
                    DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.buildRoute(activity);
                    detailFeedRouterBuildRoute.dataExtension(FEDataExtension.class, obj);
                    detailFeedRouterBuildRoute.withUrl(((C1B0H) aCallableS27S1200000_26.l2).LIZJ());
                    detailFeedRouterBuildRoute.open();
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object call$5(ACallableS27S1200000_26 aCallableS27S1200000_26) throws Throwable {
        String strLJJJJZ;
        String keyword;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        Observable<C365601Nj> observableSearchFeelGoodEntranceReport = null;
        if (ecommerceServiceLIZIZ != null) {
            strLJJJJZ = ecommerceServiceLIZIZ.LJJJJZ(((C0Z8S) aCallableS27S1200000_26.l1).getFragment().getContext());
        } else {
            strLJJJJZ = null;
        }
        String strLIZIZ = C1171180gTR.LIZIZ(0);
        ECSearchParam eCSearchParam = ((C0Z8S) aCallableS27S1200000_26.l1).d;
        if (eCSearchParam != null) {
            keyword = eCSearchParam.getKeyword();
        } else {
            keyword = null;
        }
        C0Z0A.LJFF(strLJJJJZ, strLIZIZ, keyword, aCallableS27S1200000_26.s0);
        IMallSearchAPi iMallSearchAPi = SearchRepo.LIZLLL;
        if (iMallSearchAPi != null) {
            observableSearchFeelGoodEntranceReport = iMallSearchAPi.searchFeelGoodEntranceReport((Map) aCallableS27S1200000_26.l2);
        }
        Single.fromObservable(observableSearchFeelGoodEntranceReport).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<C365601Nj>() { // from class: X.0gYA
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C365601Nj reportResponse) {
                Intrinsics.checkNotNullParameter(reportResponse, "reportResponse");
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS27S1200000_26 aCallableS27S1200000_26) {
        String extra;
        ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ((SearchEnterParam) aCallableS27S1200000_26.l1);
        SearchHistory searchHistory = new SearchHistory(aCallableS27S1200000_26.s0, 0);
        SearchEnterParam searchEnterParam = (SearchEnterParam) aCallableS27S1200000_26.l1;
        String str = aCallableS27S1200000_26.s0;
        SearchResultParam searchResultParam = (SearchResultParam) aCallableS27S1200000_26.l2;
        String str2 = "";
        if (SearchMiddleSupportMultiTabsExp.LIZ() && !SearchHistoryCompleteIsolationExp.LIZ() && (SearchHistoryManager.LJ(searchEnterParam) instanceof CommoditySearchHistoryManager)) {
            String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            if (enterSearchFrom == null) {
                enterSearchFrom = "";
            }
            if (TextUtils.equals(enterSearchFrom, "search_order_center")) {
                SearchHistoryUtils.INSTANCE.getClass();
                SearchHistoryUtils.LJIIJ().LJI(new SearchHistory(str, 0));
            }
        }
        if (!(SearchHistoryManager.LJ(searchEnterParam) instanceof PersonalSearchHistoryManager)) {
            String searchFrom = searchResultParam.getSearchFrom();
            if (searchFrom == null) {
                searchFrom = "normal_search";
            }
            searchHistory.LJIJJLI(searchFrom);
        }
        String wordType = searchResultParam.getWordType();
        if (wordType != null) {
            str2 = wordType;
        }
        searchHistory.LJJIFFI(str2);
        if (searchEnterParam != null && (extra = searchEnterParam.getExtra()) != null) {
            String strOptString = new JSONObject(extra).optString("recommend_word_type");
            Intrinsics.checkNotNull(strOptString);
            if (StringsKt__StringsKt.isBlank(strOptString)) {
                SearchWordTypeManager.LIZLLL(str);
            }
        } else {
            SearchWordTypeManager.LIZLLL(str);
        }
        iSearchHistoryManagerLJ.LJI(searchHistory);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS27S1200000_26 aCallableS27S1200000_26) {
        String keyword;
        String enterSearchFrom;
        String extra;
        Intrinsics.checkNotNullExpressionValue(((SearchResultParam) aCallableS27S1200000_26.l1).getKeywordList(), "getKeywordList(...)");
        if ((!r1.isEmpty()) && StringUtilsKt.isNonNullOrEmpty(((SearchResultParam) aCallableS27S1200000_26.l1).getBaseKeyword())) {
            keyword = ((SearchResultParam) aCallableS27S1200000_26.l1).getBaseKeyword();
        } else if (!TextUtils.isEmpty(((SearchResultParam) aCallableS27S1200000_26.l1).getKeyword())) {
            keyword = ((SearchResultParam) aCallableS27S1200000_26.l1).getKeyword();
        } else {
            keyword = aCallableS27S1200000_26.s0;
        }
        if (!TextUtils.isEmpty(keyword)) {
            SearchHistory searchHistory = new SearchHistory(keyword, 0);
            SearchResultFragment searchResultFragment = (SearchResultFragment) aCallableS27S1200000_26.l2;
            SearchResultParam searchResultParam = (SearchResultParam) aCallableS27S1200000_26.l1;
            SearchEnterParam searchEnterParamCX = searchResultFragment.cX();
            String authorId = null;
            if (searchEnterParamCX != null) {
                enterSearchFrom = searchEnterParamCX.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            if (TextUtils.equals(enterSearchFrom, "others_homepage")) {
                SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
                if (searchEnterParam != null) {
                    authorId = searchEnterParam.getAuthorId();
                }
                searchHistory.LJIL(authorId);
            }
            if (!(searchResultFragment.PW() instanceof PersonalSearchHistoryManager)) {
                searchHistory.LJIJJLI(searchResultParam.getSearchSource());
            }
            String wordType = searchResultParam.getWordType();
            if (wordType == null) {
                wordType = "";
            }
            searchHistory.LJJIFFI(wordType);
            SearchEnterParam searchEnterParam2 = searchResultParam.getSearchEnterParam();
            if (searchEnterParam2 != null && (extra = searchEnterParam2.getExtra()) != null) {
                String strOptString = new JSONObject(extra).optString("recommend_word_type");
                Intrinsics.checkNotNull(strOptString);
                if (StringsKt__StringsKt.isBlank(strOptString)) {
                    SearchWordTypeManager.LIZLLL(keyword);
                }
            } else {
                SearchWordTypeManager.LIZLLL(keyword);
            }
            searchResultFragment.YX(searchHistory);
            searchHistory.LJIILJJIL(searchResultParam.getDeepThink());
            ((SearchResultFragment) aCallableS27S1200000_26.l2).CX(searchHistory);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS27S1200000_26 aCallableS27S1200000_26) {
        String keyword;
        String enterSearchFrom;
        String extra;
        Intrinsics.checkNotNullExpressionValue(((SearchResultParam) aCallableS27S1200000_26.l1).getKeywordList(), "getKeywordList(...)");
        if ((!r1.isEmpty()) && StringUtilsKt.isNonNullOrEmpty(((SearchResultParam) aCallableS27S1200000_26.l1).getBaseKeyword())) {
            keyword = ((SearchResultParam) aCallableS27S1200000_26.l1).getBaseKeyword();
        } else if (!TextUtils.isEmpty(((SearchResultParam) aCallableS27S1200000_26.l1).getKeyword())) {
            keyword = ((SearchResultParam) aCallableS27S1200000_26.l1).getKeyword();
        } else {
            keyword = aCallableS27S1200000_26.s0;
        }
        if (!TextUtils.isEmpty(keyword)) {
            SearchHistory searchHistory = new SearchHistory(keyword, 0);
            SearchResultFragment searchResultFragment = (SearchResultFragment) aCallableS27S1200000_26.l2;
            SearchResultParam searchResultParam = (SearchResultParam) aCallableS27S1200000_26.l1;
            SearchEnterParam searchEnterParamCX = searchResultFragment.cX();
            String authorId = null;
            if (searchEnterParamCX != null) {
                enterSearchFrom = searchEnterParamCX.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            if (TextUtils.equals(enterSearchFrom, "others_homepage")) {
                SearchEnterParam searchEnterParam = searchResultParam.getSearchEnterParam();
                if (searchEnterParam != null) {
                    authorId = searchEnterParam.getAuthorId();
                }
                searchHistory.LJIL(authorId);
            }
            if (!(searchResultFragment.PW() instanceof PersonalSearchHistoryManager)) {
                searchHistory.LJIJJLI(searchResultParam.getSearchSource());
            }
            String wordType = searchResultParam.getWordType();
            if (wordType == null) {
                wordType = "";
            }
            searchHistory.LJJIFFI(wordType);
            SearchEnterParam searchEnterParam2 = searchResultParam.getSearchEnterParam();
            if (searchEnterParam2 != null && (extra = searchEnterParam2.getExtra()) != null) {
                String strOptString = new JSONObject(extra).optString("recommend_word_type");
                Intrinsics.checkNotNull(strOptString);
                if (StringsKt__StringsKt.isBlank(strOptString)) {
                    SearchWordTypeManager.LIZLLL(keyword);
                }
            } else {
                SearchWordTypeManager.LIZLLL(keyword);
            }
            searchResultFragment.YX(searchHistory);
            searchHistory.LJIILJJIL(searchResultParam.getDeepThink());
            ((SearchResultFragment) aCallableS27S1200000_26.l2).CX(searchHistory);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS27S1200000_26 aCallableS27S1200000_26) throws JSONException {
        Set<String> setMinus = SetsKt___SetsKt.minus(CollectionsKt___CollectionsKt.union(((Map) aCallableS27S1200000_26.l1).keySet(), ((Map) aCallableS27S1200000_26.l2).keySet()), (Iterable) SearchParamsComleteDiffSkipSettings.LIZ.getValue());
        C1172410gVQ c1172410gVQ = new C1172410gVQ();
        Map map = (Map) aCallableS27S1200000_26.l1;
        Map map2 = (Map) aCallableS27S1200000_26.l2;
        for (String str : setMinus) {
            c1172410gVQ.LIZIZ(str, (String) map.get(str), (String) map2.get(str));
        }
        C1172270gVC c1172270gVCLIZ = c1172410gVQ.LIZ();
        int i = 1;
        if (!c1172270gVCLIZ.LIZ.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("prefetch_type", aCallableS27S1200000_26.s0);
            jSONObject.put("search_source", ((Map) aCallableS27S1200000_26.l1).get("search_source"));
            Iterator<Map.Entry<String, Pair<String, String>>> it = c1172270gVCLIZ.LIZ.entrySet().iterator();
            do {
                if (it.hasNext()) {
                    Map.Entry<String, Pair<String, String>> next = it.next();
                    jSONObject.put("diff_key_" + i, next.getKey());
                    jSONObject.put("diff_left_value_" + i, StringsKt___StringsKt.take(next.getValue().getFirst(), 100));
                    jSONObject.put("diff_right_value_" + i, StringsKt___StringsKt.take(next.getValue().getSecond(), 100));
                    CachalotALog.LJ("PrefetchContext", "diff found(" + aCallableS27S1200000_26.s0 + "), key: " + next.getKey() + ", requestValue: " + next.getValue().getFirst() + ", prefetchValue: " + next.getValue().getSecond());
                }
                i++;
            } while (i < 6);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_params_complete_diff", jSONObject, "com.ss.android.ugc.aweme.discover.presenter.prefetch.BasePrefetchContext", "com.ss.android.ugc.aweme.discover.presenter.prefetch.BasePrefetchContext$reportCompleteDiff$1", "call", "()V", "0");
        }
        return Unit.INSTANCE;
    }

    public ACallableS27S1200000_26(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
