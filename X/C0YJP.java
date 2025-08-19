package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.model.InsertStatus;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCardCouponListShowEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJP, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YJP implements InterfaceC869950Xxm, ISearchCommodityMobHelper {
    public static final /* synthetic */ int k = 0;
    public final Context a;
    public final boolean b;
    public ItemMobParam c;
    public SearchAggregateCommodity d;
    public int e;
    public String f;
    public ProductRecommendInfo g;
    public String h;
    public List<String> i;
    public List<String> j;

    public int LIZJ() {
        return 0;
    }

    public boolean LJFF() {
        return false;
    }

    public boolean LJII() {
        return this.b;
    }

    @Override // X.InterfaceC869950Xxm
    public ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.c;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    public final int LIZLLL() {
        InsertStatus insertStatus = C901830ZJi.LIZ;
        return C901830ZJi.LIZ(this.e, Integer.valueOf(LIZJ()));
    }

    public SearchResultShowMobEvent LIZIZ() {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Commodity commodity;
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(LJJJIL());
        LJI(searchResultShowMobEventLIZJ);
        SearchAggregateCommodity searchAggregateCommodity = this.d;
        Map<String, Object> logInfo = null;
        if (searchAggregateCommodity != null) {
            logInfo = searchAggregateCommodity.getLogInfo();
        }
        searchResultShowMobEventLIZJ.LJJ(logInfo, false);
        SearchAggregateCommodity searchAggregateCommodity2 = this.d;
        if (searchAggregateCommodity2 != null && (commodity = searchAggregateCommodity2.getCommodity()) != null && commodity.getShoppingCart() != null) {
            searchResultShowMobEventLIZJ.LJJI("sub_type", "cart");
        }
        Map<String, ? extends Object> map = LJJJIL().LJJLJ;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                searchResultShowMobEventLIZJ.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return searchResultShowMobEventLIZJ;
    }

    public String LJ() {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        AdEventData adEventData;
        String tokenType;
        SearchAggregateCommodity searchAggregateCommodity = this.d;
        if (searchAggregateCommodity != null && (aweme = searchAggregateCommodity.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adEventData = awemeRawAdLIZIZ.getAdEventData()) != null && (tokenType = adEventData.getTokenType()) != null && tokenType.length() > 0) {
            return tokenType;
        }
        if (C0YNF.LJIIZILJ(this.d)) {
            return "live_ing_ad";
        }
        if (C0YNF.LJIJ(this.d)) {
            return "video_ad_qianchuan";
        }
        if (C0YNF.LJIJI(this.d)) {
            return "video_ad_303";
        }
        return C0YNF.LJIILL(this.d);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper
    public final void Q0(List<String> list) {
        this.i = list;
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.c = param;
    }

    public C0YJP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = false;
        this.f = "ec_recommend";
    }

    public final void LJIIIIZZ(Map<String, ? extends Object> map) {
        SearchAggregateCommodity searchAggregateCommodity;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ2;
        String creativeIdStr;
        Aweme aweme3;
        Map mapLIZ = null;
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(this, "click_cart", null, map, 2, null);
        SearchAggregateCommodity searchAggregateCommodity2 = this.d;
        if ((searchAggregateCommodity2 != null && (aweme3 = searchAggregateCommodity2.getAweme()) != null && AwemeRawAdExtensions.LIZIZ(aweme3) != null) || ((searchAggregateCommodity = this.d) != null && searchAggregateCommodity.getAwemeRawAd() != null)) {
            SearchAggregateCommodity searchAggregateCommodity3 = this.d;
            if (searchAggregateCommodity3 != null && (aweme2 = searchAggregateCommodity3.getAweme()) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) != null) {
                mapLIZ = C21403418ij.LIZ(creativeIdStr);
            }
            IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
            SearchAggregateCommodity searchAggregateCommodity4 = this.d;
            if (searchAggregateCommodity4 != null && (aweme = searchAggregateCommodity4.getAweme()) != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "click", null);
            c19818112ZcLJ.LIZLLL("cart", "refer");
            c19818112ZcLJ.LIZ(mapLIZ);
            c19818112ZcLJ.LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper
    public final void x0(List<String> list) {
        String strJoinToString$default;
        List<String> list2 = this.i;
        boolean z = false;
        if (list2 != null && !list2.isEmpty()) {
            this.j = list;
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            SearchCardCouponListShowEvent searchCardCouponListShowEvent = new SearchCardCouponListShowEvent(itemMobParamLJJJIL);
            if (itemMobParamLJJJIL != null) {
                searchCardCouponListShowEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
                searchCardCouponListShowEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
                searchCardCouponListShowEvent.LJJLIIIJL(itemMobParamLJJJIL.LJIILLIIL);
                searchCardCouponListShowEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
                searchCardCouponListShowEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
                searchCardCouponListShowEvent.LJJZ(itemMobParamLJJJIL.LJFF);
            }
            LJI(searchCardCouponListShowEvent);
            List<String> list3 = this.j;
            if (list3 == null || list3.isEmpty()) {
                z = true;
            }
            if (z) {
                searchCardCouponListShowEvent.LJJI("coupon_service_tag", "");
            }
            searchCardCouponListShowEvent.LJJI("coupon_service_tag", String.valueOf(list3));
            List<String> list4 = this.i;
            if (list4 != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            searchCardCouponListShowEvent.LJJI("service_info", strJoinToString$default);
            searchCardCouponListShowEvent.post();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJI(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent<?> r8) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YJP.LJI(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent):void");
    }

    public void mobClick(String buttonType, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        C1222910hos c1222910hosLIZIZ = C1182090gl2.LIZIZ();
        if (c1222910hosLIZIZ != null) {
            c1222910hosLIZIZ.LIZ(this.d, LJJJIL().LJIIZILJ);
        }
        LIZ(buttonType, str, map).post();
    }

    public SearchResultClickMobEvent LIZ(String buttonType, String str, Map<String, ? extends Object> map) {
        String strJoinToString$default;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        LJI(searchResultClickMobEventLIZIZ);
        searchResultClickMobEventLIZIZ.LJZI(buttonType);
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", str);
        List<String> list = this.i;
        Map logInfo = null;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        searchResultClickMobEventLIZIZ.LJJI("service_info", strJoinToString$default);
        searchResultClickMobEventLIZIZ.LJZL(this.j);
        if (LJFF()) {
            searchResultClickMobEventLIZIZ.LJJI("is_autoplay", String.valueOf(Integer.valueOf(Intrinsics.areEqual(this.d, (Object) null) ? 1 : 0)));
        }
        SearchAggregateCommodity searchAggregateCommodity = this.d;
        if (searchAggregateCommodity != null) {
            logInfo = searchAggregateCommodity.getLogInfo();
        }
        searchResultClickMobEventLIZIZ.LJJ(logInfo, false);
        if (map != null && !map.isEmpty()) {
            Set<Map.Entry<String, ? extends Object>> setEntrySet2 = map.entrySet();
            if (setEntrySet2 != null) {
                Iterator<T> it = setEntrySet2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    searchResultClickMobEventLIZIZ.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        } else {
            Map<String, ? extends Object> map2 = LJJJIL().LJJLJ;
            if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    searchResultClickMobEventLIZIZ.LJJI((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                }
            }
        }
        return searchResultClickMobEventLIZIZ;
    }

    public void LLJJJ(SearchAggregateCommodity searchAggregateCommodity, int i, String type, String str) {
        String str2;
        String str3;
        SearchAggregateCommodity searchAggregateCommodity2;
        Commodity commodity;
        Commodity commodity2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        ProductRecommendInfo recommendInfo = null;
        this.i = null;
        this.j = null;
        this.e = i;
        this.f = type;
        C1972707hK.LIZ.LIZIZ(C1176270gbe.LIZLLL());
        this.h = str;
        this.d = searchAggregateCommodity;
        ItemMobParam itemMobParam = this.c;
        if (itemMobParam != null) {
            str2 = itemMobParam.LJJJJJ;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "single_column")) {
            SearchAggregateCommodity searchAggregateCommodity3 = this.d;
            if (searchAggregateCommodity3 != null && (commodity2 = searchAggregateCommodity3.getCommodity()) != null) {
                recommendInfo = commodity2.getSingleRecommendInfo();
            }
        } else {
            ItemMobParam itemMobParam2 = this.c;
            if (itemMobParam2 != null) {
                str3 = itemMobParam2.LJJJJJ;
            } else {
                str3 = null;
            }
            if (Intrinsics.areEqual(str3, "double") && (searchAggregateCommodity2 = this.d) != null && (commodity = searchAggregateCommodity2.getCommodity()) != null) {
                recommendInfo = commodity.getRecommendInfo();
            }
        }
        this.g = recommendInfo;
    }
}
