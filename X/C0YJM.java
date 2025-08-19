package X;

import android.content.Context;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.MarketRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.mob.SearchStatisticsMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJM, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YJM extends C0YJP {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2579m = 0;
    public final SearchEnterParam l;

    @Override // X.C0YJP
    public final String LJ() {
        Commodity commodity;
        MarketRecommendInfo marketInfo;
        String tokenType;
        SearchAggregateCommodity searchAggregateCommodity = this.d;
        if (searchAggregateCommodity == null || (commodity = searchAggregateCommodity.getCommodity()) == null || (marketInfo = commodity.getMarketInfo()) == null || (tokenType = marketInfo.getTokenType()) == null) {
            return "";
        }
        return tokenType;
    }

    public final void LJIIIZ() {
        Map<String, Object> logInfo;
        String previousPage;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Commodity commodity;
        LIZIZ().post();
        SearchStatisticsMobEvent searchStatisticsMobEvent = new SearchStatisticsMobEvent("show_product");
        SearchAggregateCommodity searchAggregateCommodity = this.d;
        String gid = null;
        if (searchAggregateCommodity != null) {
            logInfo = searchAggregateCommodity.getLogInfo();
        } else {
            logInfo = null;
        }
        searchStatisticsMobEvent.LJJ(logInfo, false);
        SearchEnterParam searchEnterParam = this.l;
        if (searchEnterParam != null) {
            previousPage = searchEnterParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        searchStatisticsMobEvent.LJJJ(previousPage);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchStatisticsMobEvent.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", c8398039t);
        searchStatisticsMobEvent.LJ("page_name", C0YNF.LIZLLL(this.a), c8398039t);
        SearchAggregateCommodity searchAggregateCommodity2 = this.d;
        if (searchAggregateCommodity2 != null && (commodity = searchAggregateCommodity2.getCommodity()) != null) {
            gid = commodity.getGid();
        }
        searchStatisticsMobEvent.LJ("product_id", gid, c8398039t);
        Map<String, ? extends Object> map = LJJJIL().LJJLJ;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                searchStatisticsMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        searchStatisticsMobEvent.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YJM(Context context, SearchEnterParam searchEnterParam) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = searchEnterParam;
    }

    @Override // X.C0YJP, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper
    public final void mobClick(String buttonType, String str, Map<String, ? extends Object> map) {
        Map<String, Object> logInfo;
        String previousPage;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Commodity commodity;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        super.mobClick(buttonType, str, map);
        SearchStatisticsMobEvent searchStatisticsMobEvent = new SearchStatisticsMobEvent("click_product");
        SearchAggregateCommodity searchAggregateCommodity = this.d;
        String gid = null;
        if (searchAggregateCommodity != null) {
            logInfo = searchAggregateCommodity.getLogInfo();
        } else {
            logInfo = null;
        }
        searchStatisticsMobEvent.LJJ(logInfo, false);
        SearchEnterParam searchEnterParam = this.l;
        if (searchEnterParam != null) {
            previousPage = searchEnterParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        searchStatisticsMobEvent.LJJJ(previousPage);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchStatisticsMobEvent.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", c8398039t);
        searchStatisticsMobEvent.LJ("page_name", C0YNF.LIZLLL(this.a), c8398039t);
        SearchAggregateCommodity searchAggregateCommodity2 = this.d;
        if (searchAggregateCommodity2 != null && (commodity = searchAggregateCommodity2.getCommodity()) != null) {
            gid = commodity.getGid();
        }
        searchStatisticsMobEvent.LJ("product_id", gid, c8398039t);
        searchStatisticsMobEvent.LJ("button_type", buttonType, c8398039t);
        if (map != null && !map.isEmpty() && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                searchStatisticsMobEvent.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        searchStatisticsMobEvent.post();
    }
}
