package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.SearchNewShowExperiment;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189170gwS implements ISearchCommonMobParamProvider {
    public int LIZLLL;
    public final ConcurrentHashMap<String, Object> LJ = new ConcurrentHashMap<>();
    public final boolean LJFF = SearchNewShowExperiment.LIZIZ;
    public final ConcurrentHashMap<Integer, SearchCommonMobParam> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentSkipListMap<Integer, SearchCommonMobParam> LIZ = new ConcurrentSkipListMap<>();
    public final ConcurrentHashMap<String, SearchCommonMobParam> LIZJ = new ConcurrentHashMap<>();

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final Map<String, Object> LIZIZ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final int LJJIJIIJIL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final SearchCommonMobParam LIZ() {
        return LJII(this.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final void clearParams() {
        this.LIZIZ.clear();
        this.LIZ.clear();
        this.LIZJ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final ConcurrentHashMap<Integer, SearchCommonMobParam> LIZJ() {
        Map map;
        ConcurrentHashMap<Integer, SearchCommonMobParam> concurrentHashMap = new ConcurrentHashMap<>();
        if (this.LJFF) {
            map = this.LIZ;
        } else {
            map = this.LIZIZ;
        }
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            SearchCommonMobParam searchCommonMobParam = (SearchCommonMobParam) entry.getValue();
            SearchCommonMobParam searchCommonMobParam2 = new SearchCommonMobParam();
            String str = searchCommonMobParam.LIZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            searchCommonMobParam2.LIZ = str;
            searchCommonMobParam2.LIZ(searchCommonMobParam.LIZIZ);
            searchCommonMobParam2.LIZJ = searchCommonMobParam.LIZJ;
            String str2 = searchCommonMobParam.LIZLLL;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            searchCommonMobParam2.LIZLLL = str2;
            concurrentHashMap.put(key, searchCommonMobParam2);
        }
        return concurrentHashMap;
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final void LJ(int i) {
        this.LIZLLL = i;
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final boolean LJFF(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        return this.LIZJ.containsKey(tabType);
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final SearchCommonMobParam getMobParamByTabType(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        SearchCommonMobParam searchCommonMobParam = this.LIZJ.get(tabType);
        if (searchCommonMobParam == null) {
            return new SearchCommonMobParam();
        }
        return searchCommonMobParam;
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final SearchCommonMobParam LJII(int i) {
        if (this.LJFF) {
            SearchCommonMobParam searchCommonMobParam = this.LIZ.get(Integer.valueOf(i));
            if (searchCommonMobParam == null) {
                return new SearchCommonMobParam();
            }
            return searchCommonMobParam;
        }
        SearchCommonMobParam searchCommonMobParam2 = this.LIZIZ.get(Integer.valueOf(i));
        if (searchCommonMobParam2 == null) {
            return new SearchCommonMobParam();
        }
        return searchCommonMobParam2;
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final SearchCommonMobParam LJI(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (this.LJFF) {
            if (Intrinsics.areEqual(LJII(this.LIZLLL).LIZLLL, tabName)) {
                return LIZ();
            }
            Set<Integer> setKeySet = this.LIZ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (Integer num : CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.reversed(setKeySet))) {
                Intrinsics.checkNotNull(num);
                SearchCommonMobParam searchCommonMobParamLJII = LJII(num.intValue());
                if (Intrinsics.areEqual(searchCommonMobParamLJII.LIZLLL, tabName)) {
                    return searchCommonMobParamLJII;
                }
            }
            return LIZ();
        }
        return new SearchCommonMobParam();
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final void setMobParamByTabType(String tabType, SearchCommonMobParam searchMobParam) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(searchMobParam, "searchMobParam");
        this.LIZJ.put(tabType, searchMobParam);
    }

    @Override // com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider
    public final void LIZLLL(int i, SearchCommonMobParam searchMobParam) {
        Intrinsics.checkNotNullParameter(searchMobParam, "searchMobParam");
        if (this.LJFF) {
            this.LIZ.put(Integer.valueOf(i), searchMobParam);
        } else {
            this.LIZIZ.put(Integer.valueOf(i), searchMobParam);
        }
    }
}
