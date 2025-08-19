package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.MarketRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchStatisticsMobEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJL, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YJL extends C0YJP {
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f2578m;
    public Integer n;

    @Override // X.C0YJP
    public final boolean LJII() {
        return this.l;
    }

    @Override // X.C0YJP
    public final int LIZJ() {
        Integer num = this.n;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.C0YJP
    public final SearchResultShowMobEvent LIZIZ() {
        SearchResultShowMobEvent searchResultShowMobEventLIZIZ = super.LIZIZ();
        searchResultShowMobEventLIZIZ.LJJLIIIJJIZ(this.f2578m);
        Map<String, String> mapLIZ = C1211470hWQ.LIZ(new View(this.a), C0YNF.LIZLLL(this.a));
        if (mapLIZ != null) {
            searchResultShowMobEventLIZIZ.appendExtraParams(mapLIZ);
        }
        return searchResultShowMobEventLIZIZ;
    }

    @Override // X.C0YJP
    public final String LJ() {
        Commodity commodity;
        MarketRecommendInfo marketInfo;
        String tokenType;
        SearchAggregateCommodity searchAggregateCommodity = this.d;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (marketInfo = commodity.getMarketInfo()) != null && (tokenType = marketInfo.getTokenType()) != null) {
            return tokenType;
        }
        return super.LJ();
    }

    public final void LJIIJ() {
        String gid;
        Commodity commodity;
        LIZIZ().post();
        if (Intrinsics.areEqual(LJ(), "good_supermarket_pop_live")) {
            SearchStatisticsMobEvent searchStatisticsMobEvent = new SearchStatisticsMobEvent("show_product_picture");
            searchStatisticsMobEvent.LJJJ(C0YNF.LJII(this.a));
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchStatisticsMobEvent.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", c8398039t);
            searchStatisticsMobEvent.LJ("page_name", C0YNF.LIZLLL(this.a), c8398039t);
            SearchAggregateCommodity searchAggregateCommodity = this.d;
            if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
                gid = commodity.getGid();
            } else {
                gid = null;
            }
            searchStatisticsMobEvent.LJ("product_id", gid, c8398039t);
            searchStatisticsMobEvent.LJ("live_id", this.f2578m, c8398039t);
            searchStatisticsMobEvent.post();
        }
    }

    public final void LJIIIZ(BaseSearchResultMobEvent<?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.LJI(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YJL(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = false;
        this.n = 0;
    }

    @Override // X.C0YJP
    public final SearchResultClickMobEvent LIZ(String buttonType, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchResultClickMobEvent searchResultClickMobEventLIZ = super.LIZ(buttonType, str, map);
        searchResultClickMobEventLIZ.LJJLIIIJJIZ(this.f2578m);
        Map<String, String> mapLIZ = C1211470hWQ.LIZ(new View(this.a), C0YNF.LIZLLL(this.a));
        if (mapLIZ != null) {
            searchResultClickMobEventLIZ.appendExtraParams(mapLIZ);
        }
        return searchResultClickMobEventLIZ;
    }

    @Override // X.C0YJP, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper
    public final void mobClick(String buttonType, String str, Map<String, ? extends Object> map) {
        String gid;
        Commodity commodity;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        super.mobClick(buttonType, str, map);
        if (Intrinsics.areEqual(LJ(), "good_supermarket_pop_live")) {
            SearchStatisticsMobEvent searchStatisticsMobEvent = new SearchStatisticsMobEvent("click_product_picture");
            searchStatisticsMobEvent.LJJJ(C0YNF.LJII(this.a));
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchStatisticsMobEvent.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", c8398039t);
            searchStatisticsMobEvent.LJ("page_name", C0YNF.LIZLLL(this.a), c8398039t);
            SearchAggregateCommodity searchAggregateCommodity = this.d;
            if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null) {
                gid = commodity.getGid();
            } else {
                gid = null;
            }
            searchStatisticsMobEvent.LJ("product_id", gid, c8398039t);
            searchStatisticsMobEvent.LJ("live_id", this.f2578m, c8398039t);
            searchStatisticsMobEvent.LJ("button_type", buttonType, c8398039t);
            searchStatisticsMobEvent.post();
        }
    }

    @Override // X.C0YJP, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper
    public final void LLJJJ(SearchAggregateCommodity searchAggregateCommodity, int i, String type, String str) {
        String string;
        Room roomLIZ;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        super.LLJJJ(searchAggregateCommodity, i, type, str);
        Aweme aweme = searchAggregateCommodity.getAweme();
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            string = Long.valueOf(roomLIZ.getId()).toString();
        } else {
            string = null;
        }
        this.f2578m = string;
    }
}
