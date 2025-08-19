package X;

import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchDurationMobEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC897610Z3c implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchFragment<Object> a;

    public RunnableC897610Z3c(SearchFragment<Object> searchFragment) {
        this.a = searchFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strO2;
        String str;
        SearchCommonMobParam searchCommonMobParamLIZ;
        SearchFragment<Object> searchFragment = this.a;
        searchFragment.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - searchFragment.Z;
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis <= 15000) {
            String str2 = "general_search";
            if (Intrinsics.areEqual(searchFragment.o2(), "general_search")) {
                strO2 = "general";
            } else {
                strO2 = searchFragment.o2();
                str2 = "search_result";
            }
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ.LIZ) == null) {
                str = "";
            }
            SearchDurationMobEvent searchDurationMobEvent = new SearchDurationMobEvent();
            searchDurationMobEvent.LJJIJIIJI(str2);
            searchDurationMobEvent.LJJJLZIJ(searchFragment.h);
            searchDurationMobEvent.LJJZ(searchFragment.zV());
            searchDurationMobEvent.LJJI("duration", String.valueOf(jCurrentTimeMillis));
            searchDurationMobEvent.LJLIIIL(strO2);
            searchDurationMobEvent.LJJLL(str);
            searchDurationMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(str));
            searchDurationMobEvent.post();
        }
    }
}
