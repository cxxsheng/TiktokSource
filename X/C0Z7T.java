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
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z7T, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z7T implements C0Z6C, InterfaceC898660Z7d<FeedStructModel> {
    public final String a;
    public final Fragment b;
    public final FragmentActivity c;
    public final GeneralFeedContainerCore d;
    public final SearchOptimizeCore<FeedStructModel> e;

    public final void LIZ() {
        this.e.LJII();
    }

    public final void LIZIZ(boolean z, C898760Z7n c898760Z7n) {
        this.e.LJIIIZ(true, c898760Z7n);
    }

    @Override // X.InterfaceC898660Z7d
    public final void LJIL(String schema, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.C0Z6C
    public final void LJJJIL(Object model, C898760Z7n c898760Z7n) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.e.LJJJIL(model, c898760Z7n);
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC892290Ysi k(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return null;
    }

    @Override // X.InterfaceC898660Z7d
    public final FragmentActivity getActivity() {
        return this.c;
    }

    @Override // X.InterfaceC898660Z7d
    public final String getPageName() {
        return this.a;
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LLILLIZIL() {
        return C888150Ym2.LIZIZ(this.b);
    }

    @Override // X.InterfaceC898660Z7d
    public final C0Z84 T() {
        C0Z73 c0z73LJJII = this.d.LJJII();
        if (c0z73LJJII != null) {
            return c0z73LJJII.M;
        }
        return null;
    }

    @Override // X.InterfaceC898660Z7d
    public final InterfaceC2295641Emd<?> getAdapter() {
        C0Z73 c0z73LJJII = this.d.LJJII();
        Intrinsics.checkNotNull(c0z73LJJII);
        return c0z73LJJII;
    }

    @Override // X.InterfaceC898660Z7d
    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.d.getRecyclerView();
        Intrinsics.checkNotNull(recyclerView);
        return recyclerView;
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
        return null;
    }

    @Override // X.InterfaceC898660Z7d
    public final int LJJIIJZLJL(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return ((FeedModel) model).getFlatList().size();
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
        RenderPipelineManager.IContext iContext = ((C0Z73) adapter).B;
        CachalotContext cachalotContext = this.d.k;
        Intrinsics.checkNotNull(cachalotContext);
        return iContext.getCombinedTypeByRenderInfo(cachalotContext, renderInfoItem).getViewTypeInt();
    }

    @Override // X.InterfaceC898660Z7d
    public final boolean LJIJI(PreloadCardConfig preloadCardConfig, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(preloadCardConfig, "preloadCardConfig");
        return true;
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

    public C0Z7T(String mPageName, Fragment mFragment, FragmentActivity mActivity, C0ZF3 mFeedContainerEngine) {
        SearchOptimizeCore<FeedStructModel> searchOptimizeCore = new SearchOptimizeCore<>();
        Intrinsics.checkNotNullParameter(mPageName, "mPageName");
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mFeedContainerEngine, "mFeedContainerEngine");
        this.a = mPageName;
        this.b = mFragment;
        this.c = mActivity;
        this.d = mFeedContainerEngine;
        this.e = searchOptimizeCore;
        searchOptimizeCore.a = this;
    }
}
