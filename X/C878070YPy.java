package X;

import android.content.Context;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878070YPy implements InterfaceC878080YPz {
    public final boolean LIZ;

    public C878070YPy(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC878080YPz
    public final void LIZ(ItemMobParam itemMobParam, Context context, SearchAggregateCommodity searchAggregateCommodity) {
        String strLJIIIZ;
        String strLJFF;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        SearchCommodityCouponViewHolder.Companion.CommodityCouponEvent commodityCouponEvent = new SearchCommodityCouponViewHolder.Companion.CommodityCouponEvent();
        commodityCouponEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
        commodityCouponEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
        commodityCouponEvent.LJJLL(itemMobParam.LJIIL);
        commodityCouponEvent.LJJZ(itemMobParam.LJFF);
        if (this.LIZ) {
            strLJIIIZ = itemMobParam.LJII;
        } else {
            strLJIIIZ = C0YNF.LJIIIZ(context);
        }
        commodityCouponEvent.LJLIIIL(strLJIIIZ);
        if (this.LIZ) {
            strLJFF = itemMobParam.LJII;
        } else {
            strLJFF = C1178790gfi.LJFF(context);
        }
        commodityCouponEvent.LJJIJIIJI(strLJFF);
        commodityCouponEvent.LJJ(searchAggregateCommodity.getLogInfo(), false);
        commodityCouponEvent.post();
    }
}
