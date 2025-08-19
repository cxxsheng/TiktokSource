package X;

import android.view.View;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNE extends C0YK7 {
    public static final /* synthetic */ int b1 = 0;

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder
    public final String T2() {
        return UGCMonitor.TYPE_PHOTO;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder
    public final String V2() {
        return C0YNF.LJIIL(getContext(), this.p);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        Commodity commodity;
        Map<String, Object> extraInfoMap;
        Object obj;
        ItemMobParam itemMobParamLJJJIL = super.LJJJIL();
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (extraInfoMap = commodity.getExtraInfoMap()) != null && (obj = extraInfoMap.get("search_id")) != null) {
            String searchId = (String) obj;
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            itemMobParamLJJJIL.LJIIL = searchId;
        }
        return itemMobParamLJJJIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YNE(View itemView) {
        super(itemView, null, null, null, null, null, null, null, false, false, C876350YJi.LIZ(itemView.getContext()), null, 3070);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0119  */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x2(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent<?> r4) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YNE.x2(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent):void");
    }
}
