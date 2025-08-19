package X;

import android.content.Context;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponIndustryViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponIndustry;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YQ3, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQ3 implements C0YQ5 {
    public final boolean LIZ = false;

    @Override // X.C0YQ5
    public final void LIZ(ItemMobParam itemMobParam, Context context, SearchAggregateCommodity searchAggregateCommodity) {
        String strLJIIIZ;
        String strLIZLLL;
        String couponType;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        SearchCommodityCouponIndustryViewHolder.Companion.CommodityCouponEventShow commodityCouponEventShow = new SearchCommodityCouponIndustryViewHolder.Companion.CommodityCouponEventShow();
        commodityCouponEventShow.LJJLIIIJL(itemMobParam.LJIILLIIL);
        commodityCouponEventShow.LJJLIIIJ(itemMobParam.LJIILJJIL);
        commodityCouponEventShow.LJJLL(itemMobParam.LJIIL);
        commodityCouponEventShow.LJJZ(itemMobParam.LJFF);
        if (this.LIZ) {
            strLJIIIZ = itemMobParam.LJII;
        } else {
            strLJIIIZ = C0YNF.LJIIIZ(context);
        }
        commodityCouponEventShow.LJLIIIL(strLJIIIZ);
        if (this.LIZ) {
            strLIZLLL = itemMobParam.LJII;
        } else {
            strLIZLLL = C0YNF.LIZLLL(context);
        }
        commodityCouponEventShow.LJJIJIIJI(strLIZLLL);
        commodityCouponEventShow.LJJ(searchAggregateCommodity.getLogInfo(), false);
        CouponIndustry couponIndustry = searchAggregateCommodity.getCouponIndustry();
        if (couponIndustry != null) {
            couponType = couponIndustry.getCouponType();
        } else {
            couponType = null;
        }
        commodityCouponEventShow.LJJI("banner_type", couponType);
        commodityCouponEventShow.LJJI("ecommerce_subtab_name", itemMobParam.LJJL);
        Intrinsics.checkNotNull(commodityCouponEventShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
        commodityCouponEventShow.post();
    }

    @Override // X.C0YQ5
    public final void LIZIZ(ItemMobParam itemMobParam, Context context, SearchAggregateCommodity searchAggregateCommodity) {
        String couponType;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        SearchCommodityCouponIndustryViewHolder.Companion.CommodityCouponEventClick commodityCouponEventClick = new SearchCommodityCouponIndustryViewHolder.Companion.CommodityCouponEventClick();
        commodityCouponEventClick.LJJLIIIJL(itemMobParam.LJIILLIIL);
        commodityCouponEventClick.LJJLIIIJ(itemMobParam.LJIILJJIL);
        commodityCouponEventClick.LJJLL(itemMobParam.LJIIL);
        commodityCouponEventClick.LJJZ(itemMobParam.LJFF);
        commodityCouponEventClick.LJLIIIL(C0YNF.LJIIIZ(context));
        commodityCouponEventClick.LJJIJIIJI(C0YNF.LIZLLL(context));
        commodityCouponEventClick.LJJ(searchAggregateCommodity.getLogInfo(), false);
        CouponIndustry couponIndustry = searchAggregateCommodity.getCouponIndustry();
        if (couponIndustry != null) {
            couponType = couponIndustry.getCouponType();
        } else {
            couponType = null;
        }
        commodityCouponEventClick.LJJI("banner_type", couponType);
        commodityCouponEventClick.LJJI("ecommerce_subtab_name", itemMobParam.LJJL);
        Intrinsics.checkNotNull(commodityCouponEventClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
        commodityCouponEventClick.post();
    }
}
