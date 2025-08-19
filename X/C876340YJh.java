package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0YJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876340YJh extends SearchLiveCommodityDoubleViewHolder {
    public static final /* synthetic */ int T = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> R;
    public final C0YND S;

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder
    public final String F2() {
        return UGCMonitor.TYPE_PHOTO;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder
    public final C0YJL D2() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.SearchLiveCommodityDoubleViewHolder
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> O2() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder
    public final String H2() {
        return C0YNF.LJIIL(getContext(), this.v);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchLiveCommodityViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        param.getClass();
        param.LJIIIZ = UGCMonitor.TYPE_PHOTO;
        super.LJJII(param);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0YND] */
    public C876340YJh(View itemView, InterfaceC872300Y3t provider, C871010XzU playVideoObserver, a0 a0Var, Function2 function2) {
        super(itemView, function2, provider, playVideoObserver, a0Var, null, C876350YJi.LIZ(itemView.getContext()), null, null, 416);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        this.R = function2;
        final Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.S = new C0YJL(context) { // from class: X.0YND
            @Override // X.C0YJP, X.InterfaceC869950Xxm
            public final ItemMobParam LJJJIL() {
                Commodity commodity;
                Map<String, Object> extraInfoMap;
                Object obj;
                ItemMobParam itemMobParamLJJJIL = super.LJJJIL();
                SearchAggregateCommodity searchAggregateCommodity = this.d;
                if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (extraInfoMap = commodity.getExtraInfoMap()) != null && (obj = extraInfoMap.get("search_id")) != null) {
                    String searchId = (String) obj;
                    Intrinsics.checkNotNullParameter(searchId, "searchId");
                    itemMobParamLJJJIL.LJIIL = searchId;
                }
                return itemMobParamLJJJIL;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.C0YJP
            public final void LJI(BaseSearchResultMobEvent<?> event) {
                MutableLiveData<Integer> mutableLiveData;
                Integer value;
                Commodity commodity;
                Map<String, Object> extraInfoMap;
                Object obj;
                int iDoubleValue;
                C1164630gIs c1164630gIsLJJJJZI;
                SearchEnterParam searchEnterParam;
                Intrinsics.checkNotNullParameter(event, "event");
                super.LJI(event);
                String enterFromSecond = null;
                if (this.a instanceof FragmentActivity) {
                    ISearchBusinessService.LIZ.getClass();
                    ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                    if (iSearchBusinessServiceLIZIZ != null && (c1164630gIsLJJJJZI = iSearchBusinessServiceLIZIZ.LJJJJZI((FragmentActivity) this.a)) != null && (searchEnterParam = c1164630gIsLJJJJZI.a) != null) {
                        enterFromSecond = searchEnterParam.getEnterFromSecond();
                    }
                    event.LJJI("enter_from_second", enterFromSecond);
                }
                event.LJJI("raw_pic", LJJJIL().LJJJJL);
                event.LJJI("search_coord", String.valueOf(LJJJIL().LJJJJLI));
                event.LJJI("is_origin_product", C0YNF.LJ(this.a, this.d));
                SearchAggregateCommodity searchAggregateCommodity = this.d;
                if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (extraInfoMap = commodity.getExtraInfoMap()) != null && (obj = extraInfoMap.get("product_rank")) != null) {
                    Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(obj.toString());
                    if (doubleOrNull != null) {
                        iDoubleValue = (int) doubleOrNull.doubleValue();
                    } else {
                        iDoubleValue = 0;
                    }
                    event.LJJLIIJ(Integer.valueOf(iDoubleValue));
                }
                if (C0YNF.LJFF(this.a)) {
                    event.LJJI("shop_id", C0YNF.LJIILJJIL(this.a));
                    event.LJLZ(C0YNF.LJIILIIL(this.a, this.d));
                }
                C0YNK c0ynkLIZ = C0YNJ.LIZ(this.a);
                if (c0ynkLIZ != null && (mutableLiveData = c0ynkLIZ.a) != null && (value = mutableLiveData.getValue()) != null) {
                    event.LJLZ(C1171270gTa.LIZ(value.intValue()));
                }
            }
        };
    }
}
