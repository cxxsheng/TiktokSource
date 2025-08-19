package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC876250YIy extends AbstractCachalotCard<SearchLiveStruct> implements C0Y8V {
    public final C876260YIz e;
    public SearchCommonMobParam f;
    public final C0YJ3 g;
    public final C0YBP h;
    public final RecyclerView.ViewHolder i;
    public final View j;

    public abstract RecyclerView.ViewHolder LJJLIIIJJIZ(ViewGroup viewGroup, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, SearchIntermediateViewModel searchIntermediateViewModel);

    @Override // X.C0YJ2
    public final void onStop() {
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.j;
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0YJ3 c0yj3 = this.g;
        if (c0yj3 != null) {
            c0yj3.a.add(this);
        }
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onDestroy() {
        Object obj = this.i;
        if (obj instanceof C0YJ2) {
            ((C0YJ2) obj).onDestroy();
        }
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0YJ3 c0yj3 = this.g;
        if (c0yj3 != null) {
            c0yj3.a.remove(this);
        }
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onPause() {
        Object obj = this.i;
        if (obj instanceof C0YJ2) {
            ((C0YJ2) obj).onPause();
        }
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onResume() {
        Object obj = this.i;
        if (obj instanceof C0YJ2) {
            ((C0YJ2) obj).onResume();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC876250YIy(ViewGroup parent, CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        C876260YIz c876260YIz = (C876260YIz) context.LIZLLL(C876260YIz.class);
        if (c876260YIz != null) {
            this.e = c876260YIz;
            this.g = (C0YJ3) context.LIZLLL(C0YJ3.class);
            this.h = (C0YBP) context.LIZLLL(C0YBP.class);
            RecyclerView.ViewHolder viewHolderLJJLIIIJJIZ = LJJLIIIJJIZ(parent, c876260YIz.LIZ, c876260YIz.LIZIZ, c876260YIz.LIZJ, c876260YIz.LIZLLL);
            this.i = viewHolderLJJLIIIJJIZ;
            View itemView = viewHolderLJJLIIIJJIZ.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            this.j = itemView;
            return;
        }
        throw new RuntimeException("Failed to get SearchLiveCardNeedMaterial.");
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) throws JSONException {
        SearchEnterParam searchEnterParam;
        String enterSearchFrom;
        CachalotContext context;
        C0YJ1 c0yj1;
        C899580ZAr keyword;
        NextLiveData<SearchResultParam> nextLiveDataPl1;
        SearchResultParam value;
        SearchLiveStruct searchLiveStruct = (SearchLiveStruct) obj;
        if (searchLiveStruct != null) {
            this.f = (SearchCommonMobParam) getContext().LIZLLL(SearchCommonMobParam.class);
            RecyclerView.ViewHolder viewHolder = this.i;
            if (viewHolder instanceof AbsSearchViewHolder) {
                ((AbsSearchViewHolder) viewHolder).a = getHost();
            }
            SearchIntermediateViewModel searchIntermediateViewModel = this.e.LIZLLL;
            String str = null;
            if (searchIntermediateViewModel != null && (nextLiveDataPl1 = searchIntermediateViewModel.pl1()) != null && (value = nextLiveDataPl1.getValue()) != null) {
                searchEnterParam = value.getSearchEnterParam();
            } else {
                searchEnterParam = null;
            }
            if (this.i instanceof C0YJ0) {
                if (searchEnterParam != null) {
                    enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                } else {
                    enterSearchFrom = null;
                }
                String str2 = "search_order_center_ecom_live_channel";
                if (!TextUtils.equals(enterSearchFrom, "search_order_center_ecom_live_channel")) {
                    str2 = "search_result_live";
                }
                ItemMobParam itemMobParamLIZIZ = C0YBQ.LIZIZ(searchLiveStruct, this.f, str2, searchEnterParam);
                if (jSONObject != null) {
                    jSONObject.put("rank", String.valueOf(searchLiveStruct.rank));
                    jSONObject.put("enter_from", str2);
                    jSONObject.put("search_type", str2);
                    itemMobParamLIZIZ.LJIILIIL(C0YBQ.LIZJ(jSONObject));
                    if (jSONObject.has("rank")) {
                        itemMobParamLIZIZ.LJIIZILJ = Integer.parseInt(jSONObject.get("rank").toString());
                    }
                }
                ((C0YJ0) this.i).LJJII(itemMobParamLIZIZ);
                FeedCardHost host = getHost();
                if (host != null && (context = host.getContext()) != null && (c0yj1 = (C0YJ1) context.LIZLLL(C0YJ1.class)) != null && (keyword = c0yj1.getKeyword()) != null) {
                    str = keyword.LIZ;
                }
                ((C0YJ0) this.i).LLLLIILL(jSONObject);
                ((C0YJ0) this.i).v(this.h);
                ((C0YJ0) this.i).f1(searchLiveStruct, str);
            }
        }
    }
}
