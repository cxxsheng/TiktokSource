package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.anniex.ICommodityAnniexService;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeCore;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Z7Y, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z7Y implements C0Z6C, InterfaceC898660Z7d<SearchAggregateCommodity> {
    public final String a;
    public final FragmentActivity b;
    public final RecyclerView c;
    public final C891160Yqt d;
    public final C0Z84 e;
    public final Fragment f;
    public final SearchOptimizeCore<SearchAggregateCommodity> g;

    public final void LIZ() {
        this.g.LJII();
    }

    public final void LIZIZ(boolean z, C898760Z7n c898760Z7n) {
        this.g.LJIIIZ(true, c898760Z7n);
    }

    @Override // X.InterfaceC898660Z7d
    public final void LJIL(String schema, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.C0Z6C
    public final void LJJJIL(Object model, C898760Z7n c898760Z7n) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.g.LJJJIL(model, c898760Z7n);
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC892290Ysi k(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return null;
    }

    @Override // X.InterfaceC898660Z7d
    public final C0Z84 T() {
        return this.e;
    }

    @Override // X.InterfaceC898660Z7d
    public final FragmentActivity getActivity() {
        return this.b;
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC2295641Emd<?> getAdapter() {
        return this.d;
    }

    @Override // X.InterfaceC898660Z7d
    public final String getPageName() {
        return this.a;
    }

    @Override // X.InterfaceC898660Z7d
    public final RecyclerView getRecyclerView() {
        return this.c;
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LLILLIZIL() {
        if (!this.b.isFinishing() && !this.b.isDestroyed() && C888150Ym2.LIZIZ(this.f)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC898660Z7d
    public final int l() {
        Map<String, Object> map = C894310Yvy.LIZ;
        SearchOptimizeConfig searchOptimizeConfigLIZ = C894310Yvy.LIZ(this.a);
        if (searchOptimizeConfigLIZ != null) {
            return searchOptimizeConfigLIZ.getRefreshThreadSize();
        }
        return 0;
    }

    @Override // X.InterfaceC898660Z7d
    public final List<SearchAggregateCommodity> LJIJ(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return null;
    }

    @Override // X.InterfaceC898660Z7d
    public final int LJIILIIL(SearchAggregateCommodity searchAggregateCommodity) {
        SearchAggregateCommodity model = searchAggregateCommodity;
        Intrinsics.checkNotNullParameter(model, "model");
        C891160Yqt c891160Yqt = this.d;
        return c891160Yqt.f2643O.LIZ(model, Intrinsics.areEqual(c891160Yqt.I, "double"));
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC889970Yoy LJJII(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ICommodityAnniexService.LIZ.getClass();
        ICommodityAnniexService iCommodityAnniexServiceLIZ = C878750YSo.LIZ();
        if (iCommodityAnniexServiceLIZ != null) {
            return iCommodityAnniexServiceLIZ.LJJII(viewHolder);
        }
        return null;
    }

    @Override // X.InterfaceC898660Z7d
    public final int LJJIIJZLJL(Object model) {
        ECSearchCommodityResponse eCSearchCommodityResponse;
        List<SearchAggregateCommodity> listLIZIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        if ((model instanceof ECSearchCommodityResponse) && (eCSearchCommodityResponse = (ECSearchCommodityResponse) model) != null && (listLIZIZ = C1185620gqj.LIZIZ(eCSearchCommodityResponse)) != null) {
            return listLIZIZ.size();
        }
        return 0;
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LJIJI(PreloadCardConfig preloadCardConfig, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(preloadCardConfig, "preloadCardConfig");
        return true;
    }

    @Override // X.InterfaceC898660Z7d
    public final void m(RecyclerView.ViewHolder viewHolder, Object obj) throws JSONException {
        SearchAggregateCommodity model = (SearchAggregateCommodity) obj;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(model, "model");
        this.d.LLLZI(0, viewHolder, model);
    }

    @Override // X.InterfaceC898660Z7d
    public final Object LJJIJIIJIL(int i, String schema, String rawData) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        SearchAggregateCommodity searchAggregateCommodity = new SearchAggregateCommodity();
        searchAggregateCommodity.setResultType(99);
        searchAggregateCommodity.setSupporTypes(CollectionsKt__CollectionsKt.mutableListOf("double", "single_column", "single_card"));
        SearchCommodityDynamicPatch searchCommodityDynamicPatch = new SearchCommodityDynamicPatch(0, null, 0, null, null, null, Boolean.FALSE, null);
        searchCommodityDynamicPatch.setSchema(schema);
        searchCommodityDynamicPatch.setRawData(rawData);
        searchAggregateCommodity.setDynamicPatch(searchCommodityDynamicPatch);
        C891160Yqt c891160Yqt = this.d;
        c891160Yqt.f2643O.LIZIZ(schema, Intrinsics.areEqual(c891160Yqt.I, "double"));
        return searchAggregateCommodity;
    }

    public C0Z7Y(String mPageName, FragmentActivity mActivity, RecyclerView mRecyclerView, C891160Yqt mAdapter, AsyncVhManager asyncVhManager, Fragment mFragment) {
        SearchOptimizeCore<SearchAggregateCommodity> searchOptimizeCore = new SearchOptimizeCore<>();
        Intrinsics.checkNotNullParameter(mPageName, "mPageName");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(mAdapter, "mAdapter");
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.a = mPageName;
        this.b = mActivity;
        this.c = mRecyclerView;
        this.d = mAdapter;
        this.e = asyncVhManager;
        this.f = mFragment;
        this.g = searchOptimizeCore;
        searchOptimizeCore.a = this;
    }
}
