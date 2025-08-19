package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.optimize.SearchOptimizeCore;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.optimize.SearchOptimizeConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7U, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z7U implements C0Z6C, InterfaceC898660Z7d<FeedStructModel> {
    public final String a;
    public final FragmentActivity b;
    public final RecyclerView c;
    public final Fragment d;
    public final CachalotContext e;
    public final SearchOptimizeCore<FeedStructModel> f;
    public final SearchOptimizeConfig g;

    public final void LIZ() {
        this.f.LJII();
    }

    public final void LIZIZ(boolean z, C898760Z7n c898760Z7n) {
        this.f.LJIIIZ(true, c898760Z7n);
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

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC892290Ysi k(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return null;
    }

    @Override // X.InterfaceC898660Z7d
    public final FragmentActivity getActivity() {
        return this.b;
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
    public final C0Z84 T() {
        InterfaceC2295641Emd<?> adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        return ((C0Z73) adapter).M;
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LLILLIZIL() {
        if (!this.b.isFinishing() && !this.b.isDestroyed() && C888150Ym2.LIZIZ(this.d)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC2295641Emd<?> getAdapter() {
        RecyclerView.Adapter adapter = this.c.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.CachalotAdapterWrapper");
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = ((C1EKU) adapter).e;
        Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        return (C0Z73) adapter2;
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
    public final List<FeedStructModel> LJIJ(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return (List) model;
    }

    @Override // X.InterfaceC898660Z7d
    public final int LJJIIJZLJL(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return ((List) model).size();
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC889970Yoy LJJII(RecyclerView.ViewHolder viewHolder) {
        CachalotCard<?> cachalotCard;
        C896500YzV c896500YzV;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if ((viewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) viewHolder) != null) {
            cachalotCard = c896500YzV.b;
        } else {
            cachalotCard = null;
        }
        if (!(cachalotCard instanceof InterfaceC889970Yoy)) {
            return null;
        }
        return (InterfaceC889970Yoy) cachalotCard;
    }

    @Override // X.InterfaceC898660Z7d
    public final int LJIILIIL(FeedStructModel feedStructModel) {
        FeedStructModel model = feedStructModel;
        Intrinsics.checkNotNullParameter(model, "model");
        RenderInfoItem renderInfoItem = model.getRenderInfoItem();
        Intrinsics.checkNotNull(renderInfoItem);
        InterfaceC2295641Emd<?> adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedAdapter");
        return ((C0Z73) adapter).B.getCombinedTypeByRenderInfo(this.e, renderInfoItem).getViewTypeInt();
    }

    @Override // X.InterfaceC898660Z7d
    public final void m(RecyclerView.ViewHolder viewHolder, Object obj) {
        C896500YzV c896500YzV;
        FeedStructModel model = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(model, "model");
        CachalotCard<?> cachalotCard = null;
        if ((viewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) viewHolder) != null) {
            cachalotCard = c896500YzV.b;
        }
        Intrinsics.checkNotNull(cachalotCard, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard<*>");
        cachalotCard.bind(model, 0, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0128 A[PHI: r10
      0x0128: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:63:0x0125, B:51:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0Z6C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(java.lang.Object r26, X.C898760Z7n r27) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Z7U.LJJJIL(java.lang.Object, X.0Z7n):void");
    }

    @Override // X.InterfaceC898660Z7d
    public final Object LJJIJIIJIL(int i, String schema, String rawData) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        DynamicCardData dynamicCardData = new DynamicCardData();
        dynamicCardData.setSchema(schema);
        dynamicCardData.setRawData(rawData);
        RenderInfoItem renderInfoItem = new RenderInfoItem();
        renderInfoItem.LJI(ProfileManager.VERSION);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "999");
        jsonObject.addProperty("schema", schema);
        renderInfoItem.LJ(jsonObject);
        FeedStructModel feedStructModel = new FeedStructModel();
        feedStructModel.setRenderInfoItem(renderInfoItem);
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        if (businessDataItem != null) {
            businessDataItem.setData(dynamicCardData);
        }
        feedStructModel.store().get("data").setData(dynamicCardData);
        feedStructModel.setFeedModel(new FeedModel());
        return feedStructModel;
    }

    public C0Z7U(FragmentActivity mActivity, RecyclerView mRecyclerView, Fragment mFragment, CachalotContext ctx) {
        SearchOptimizeCore<FeedStructModel> searchOptimizeCore = new SearchOptimizeCore<>();
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = "ecom_shop";
        this.b = mActivity;
        this.c = mRecyclerView;
        this.d = mFragment;
        this.e = ctx;
        this.f = searchOptimizeCore;
        this.g = C894310Yvy.LIZ("ecom_shop");
        searchOptimizeCore.a = this;
    }
}
