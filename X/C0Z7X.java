package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityAdapter;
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
import kotlin.text.Regex;

/* renamed from: X.0Z7X, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z7X implements C0Z6C, InterfaceC898660Z7d<SearchAggregateCommodity> {
    public final String a;
    public final String b;
    public final FragmentActivity c;
    public final RecyclerView d;
    public final SearchGridCommodityAdapter e;
    public final C0Z84 f;
    public final Fragment g;
    public final SearchOptimizeCore<SearchAggregateCommodity> h;
    public final Gson i;

    public final void LIZ() {
        this.h.LJII();
    }

    public final void LIZIZ(boolean z, C898760Z7n c898760Z7n) {
        this.h.LJIIIZ(true, c898760Z7n);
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
        return this.c;
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC2295641Emd<?> getAdapter() {
        return this.e;
    }

    @Override // X.InterfaceC898660Z7d
    public final String getPageName() {
        return this.a;
    }

    @Override // X.InterfaceC898660Z7d
    public final RecyclerView getRecyclerView() {
        return this.d;
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LLILLIZIL() {
        if (!this.c.isFinishing() && !this.c.isDestroyed() && C888150Ym2.LIZIZ(this.g)) {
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
        return this.e.LLLZLL(model);
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC889970Yoy LJJII(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C893560Yul) {
            return (C893560Yul) viewHolder;
        }
        return null;
    }

    @Override // X.InterfaceC898660Z7d
    public final int LJJIIJZLJL(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return ((List) model).size();
    }

    @Override // X.InterfaceC898660Z7d
    public final void m(RecyclerView.ViewHolder viewHolder, Object obj) {
        SearchAggregateCommodity model = (SearchAggregateCommodity) obj;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(model, "model");
        this.e.LLLZIIL((C893560Yul) viewHolder, model, 0, true);
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LJIJI(PreloadCardConfig preloadCardConfig, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(preloadCardConfig, "preloadCardConfig");
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    Gson gson = this.i;
                    C898870Z7y c898870Z7y = (C898870Z7y) gson.fromJson(gson.toJson(map), C898870Z7y.class);
                    String strLIZ = c898870Z7y.LIZ();
                    List<C0Z80> listLIZIZ = c898870Z7y.LIZIZ();
                    if (listLIZIZ != null) {
                        for (C0Z80 c0z80 : listLIZIZ) {
                            if (Intrinsics.areEqual(c0z80.LIZ(), this.b)) {
                                strLIZ = c0z80.LIZIZ();
                            }
                        }
                    }
                    if (strLIZ == null) {
                        return false;
                    }
                    Regex regex = new Regex(strLIZ);
                    String schema = preloadCardConfig.getSchema();
                    if (schema == null) {
                        schema = "";
                    }
                    return regex.containsMatchIn(schema);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.op.com222", "canpre", "java/lang/Exception", ProfileManager.VERSION);
                return true;
            }
        }
        return true;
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
        SearchGridCommodityAdapter searchGridCommodityAdapter = this.e;
        if (searchGridCommodityAdapter instanceof SearchGridCommodityAdapter) {
            C889920Yot c889920Yot = searchGridCommodityAdapter.R;
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            c889920Yot.LIZIZ(schema, z);
        }
        return searchAggregateCommodity;
    }

    public C0Z7X(String mPageName, String mEnterFrom, FragmentActivity mActivity, RecyclerView mRecyclerView, SearchGridCommodityAdapter mAdapter, AsyncVhManager mVhManager, Fragment mFragment) {
        SearchOptimizeCore<SearchAggregateCommodity> searchOptimizeCore = new SearchOptimizeCore<>();
        Intrinsics.checkNotNullParameter(mPageName, "mPageName");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(mAdapter, "mAdapter");
        Intrinsics.checkNotNullParameter(mVhManager, "mVhManager");
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.a = mPageName;
        this.b = mEnterFrom;
        this.c = mActivity;
        this.d = mRecyclerView;
        this.e = mAdapter;
        this.f = mVhManager;
        this.g = mFragment;
        this.h = searchOptimizeCore;
        this.i = new Gson();
        searchOptimizeCore.a = this;
    }
}
