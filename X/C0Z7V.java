package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.anniex.ICommodityAnniexService;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeCore;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7V, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z7V implements C0Z6C, InterfaceC898660Z7d<SearchAggregateCommodity> {
    public final String a;
    public final FragmentActivity b;
    public final RecyclerView c;
    public final InterfaceC2295641Emd<?> d;
    public final C889920Yot e;
    public final C0Z84 f;
    public final Fragment g;
    public final SearchOptimizeCore<SearchAggregateCommodity> h;

    public final void LIZ() {
        this.h.LJII();
    }

    public final void LIZIZ(boolean z, C898760Z7n c898760Z7n) {
        this.h.LJIIIZ(true, c898760Z7n);
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LJIJI(PreloadCardConfig preloadCardConfig, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(preloadCardConfig, "preloadCardConfig");
        return true;
    }

    @Override // X.InterfaceC898660Z7d
    public final void LJIL(String schema, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.C0Z6C
    public final void LJJJIL(Object model, C898760Z7n c898760Z7n) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.h.LJJJIL(model, c898760Z7n);
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC892290Ysi k(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return null;
    }

    @Override // X.InterfaceC898660Z7d
    public final C0Z84 T() {
        return this.f;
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
        if (!this.b.isFinishing() && !this.b.isDestroyed() && C888150Ym2.LIZIZ(this.g)) {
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
    public final int LJJIIJZLJL(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return ((List) model).size();
    }

    @Override // X.InterfaceC898660Z7d
    public final int LJIILIIL(SearchAggregateCommodity searchAggregateCommodity) {
        SearchAggregateCommodity model = searchAggregateCommodity;
        Intrinsics.checkNotNullParameter(model, "model");
        C889920Yot c889920Yot = this.e;
        Integer showFormat = model.getShowFormat();
        boolean z = true;
        if (showFormat != null && showFormat.intValue() == 1) {
            z = false;
        }
        return c889920Yot.LIZ(model, z);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC898660Z7d
    public final void m(RecyclerView.ViewHolder viewHolder, Object obj) {
        SearchAggregateCommodity model = (SearchAggregateCommodity) obj;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(model, "model");
        if (viewHolder instanceof ICommonSearchViewHolder) {
            ((ICommonSearchViewHolder) viewHolder).LJLZ("", 0, model);
        }
    }

    @Override // X.InterfaceC898660Z7d
    public final Object LJJIJIIJIL(int i, String schema, String rawData) {
        boolean z;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        SearchAggregateCommodity searchAggregateCommodity = new SearchAggregateCommodity();
        searchAggregateCommodity.setResultType(99);
        searchAggregateCommodity.setShowFormat(Integer.valueOf(i));
        searchAggregateCommodity.setSupporTypes(CollectionsKt__CollectionsKt.mutableListOf("double", "single_column", "single_card"));
        SearchCommodityDynamicPatch searchCommodityDynamicPatch = new SearchCommodityDynamicPatch(0, null, 0, null, null, null, Boolean.FALSE, null);
        searchCommodityDynamicPatch.setSchema(schema);
        searchCommodityDynamicPatch.setWaterfallLayoutSchemaSingle(schema);
        searchCommodityDynamicPatch.setWaterfallLayoutSchema(schema);
        searchCommodityDynamicPatch.setRawData(rawData);
        searchAggregateCommodity.setDynamicPatch(searchCommodityDynamicPatch);
        C889920Yot c889920Yot = this.e;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        c889920Yot.LIZIZ(schema, z);
        return searchAggregateCommodity;
    }

    public C0Z7V(String mPageName, FragmentActivity mActivity, RecyclerView mRecyclerView, InterfaceC2295641Emd mIAsyncLoad, C889920Yot mLynxViewTypeManager, C0Z84 mVhManager, Fragment mFragment) {
        SearchOptimizeCore<SearchAggregateCommodity> searchOptimizeCore = new SearchOptimizeCore<>();
        Intrinsics.checkNotNullParameter(mPageName, "mPageName");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(mIAsyncLoad, "mIAsyncLoad");
        Intrinsics.checkNotNullParameter(mLynxViewTypeManager, "mLynxViewTypeManager");
        Intrinsics.checkNotNullParameter(mVhManager, "mVhManager");
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.a = mPageName;
        this.b = mActivity;
        this.c = mRecyclerView;
        this.d = mIAsyncLoad;
        this.e = mLynxViewTypeManager;
        this.f = mVhManager;
        this.g = mFragment;
        this.h = searchOptimizeCore;
        searchOptimizeCore.a = this;
    }
}
