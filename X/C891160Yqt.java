package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchImageOptHelper;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.common.list.inner.ECSearchRecyclerView;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.monitor.card.RenderType;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchListCardAsyncBindExperiment;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS1007S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Yqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891160Yqt extends AbstractC1331840keZ<SearchAggregateCommodity> implements InterfaceC2295641Emd<SearchAggregateCommodity> {
    public final RecyclerView B;
    public final C0YWK C;
    public final InterfaceC891190Yqw D;
    public final String E = "PhotoSearchAdapter";
    public final String F = "need_decoration_for_single_lynx_card";
    public final String G = "need_decoration";
    public final String H = UGCMonitor.TYPE_PHOTO;
    public String I = "double";

    /* renamed from: J, reason: collision with root package name */
    public DynamicDocument f2642J;
    public boolean K;
    public final TransmitHandler L;
    public int M;
    public final C891290Yr6 N;

    /* renamed from: O, reason: collision with root package name */
    public final C889920Yot f2643O;
    public final AsyncVhManager<SearchAggregateCommodity> P;
    public ItemMobParam Q;

    @Override // X.InterfaceC2295471EmM
    public final boolean LJJIJLIJ(int i) {
        List<T> list = this.mItems;
        if (list == 0) {
            return false;
        }
        int size = list.size();
        if (i < 0 || i >= size) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2295471EmM
    public final int LLJJJ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<T> list = this.mItems;
        if (list != 0) {
            return list.indexOf(data);
        }
        return -1;
    }

    @Override // X.InterfaceC2295471EmM
    public final Object LJFF(int i) {
        List<T> list;
        if (LJJIJLIJ(i) && (list = this.mItems) != 0) {
            return CollectionsKt___CollectionsKt.getOrNull(list, i);
        }
        return null;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        SearchAggregateCommodity searchAggregateCommodity;
        List<T> list = this.mItems;
        if (list != 0 && list.size() > 0) {
            List<T> list2 = this.mItems;
            if (list2 != 0) {
                searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(list2, i);
            } else {
                searchAggregateCommodity = null;
            }
            return LLLZIL(searchAggregateCommodity);
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<SearchAggregateCommodity> list) {
        int size;
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        List<T> list2 = this.mItems;
        if (list2 != 0) {
            Intrinsics.checkNotNull(list);
            list2.addAll(list);
        }
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (isShowFooter()) {
            notifyItemRangeInserted(this.v - 1, size);
            notifyItemChanged(getItemCount() - 1);
        } else {
            notifyItemRangeInserted(this.v, size);
        }
    }

    public final int LLLZIL(SearchAggregateCommodity searchAggregateCommodity) {
        if (searchAggregateCommodity == null) {
            return -1;
        }
        Integer resultType = searchAggregateCommodity.getResultType();
        if (resultType != null && resultType.intValue() == 99) {
            return this.f2643O.LIZ(searchAggregateCommodity, Intrinsics.areEqual(this.I, "double"));
        }
        Integer resultType2 = searchAggregateCommodity.getResultType();
        if (resultType2 == null) {
            return -1;
        }
        return resultType2.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<SearchAggregateCommodity> list) {
        C891290Yr6 c891290Yr6 = this.N;
        if (c891290Yr6 != null) {
            c891290Yr6.LJFF = Integer.MIN_VALUE;
        }
        if (PhotoSearchListCardAsyncBindExperiment.LIZ()) {
            this.mItems = list;
        } else {
            super.setData(list);
        }
        this.K = true;
        this.L.post(new Runnable() { // from class: X.0Yqv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.K = false;
            }
        });
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        StaggeredGridLayoutManager.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!Intrinsics.areEqual(this.I, "single_column")) {
            Object tag = holder.itemView.getTag();
            if (tag == null) {
                tag = "";
            }
            if (!Intrinsics.areEqual(tag, this.F)) {
                ICommodityBusinessService.LIZ.getClass();
                ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                if (iCommodityBusinessServiceLIZ != null && !iCommodityBusinessServiceLIZ.LJJIJIIJIL(holder)) {
                    ViewGroup.LayoutParams layoutParams3 = holder.itemView.getLayoutParams();
                    if ((layoutParams3 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams3) != null) {
                        layoutParams2.setFullSpan(true);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams4 = holder.itemView.getLayoutParams();
        if (!(layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams) || (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams4) == null) {
            return;
        }
        layoutParams.setFullSpan(true);
    }

    @Override // X.InterfaceC2295641Emd
    public final boolean LJJJJLI(C0Z7D handler, int i) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return false;
    }

    @Override // X.InterfaceC2295471EmM
    public final boolean LJLLL(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return false;
        }
        return Intrinsics.areEqual(obj, obj2);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager = this.P;
        if (asyncVhManager != null) {
            return asyncVhManager.LIZLLL(i);
        }
        return LJLJLLL(i, false);
    }

    public final RecyclerView.ViewHolder LLLZIIL(int i, ViewGroup viewGroup) {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        final View view = new View(context);
        return new RecyclerView.ViewHolder(view) { // from class: X.0Yqx
        };
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Unit unit;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.M = Math.max(i + 1, this.M);
        try {
            C891290Yr6 c891290Yr6 = this.N;
            if (c891290Yr6 != null) {
                c891290Yr6.LIZ(i, getBasicItemCount());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vis.res.v1.ecs115", "obibas3vhol", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager = this.P;
        if (asyncVhManager != null) {
            asyncVhManager.LIZJ(i, holder);
        } else {
            LJJLIIIJJIZ(holder, i, false);
        }
    }

    @Override // X.InterfaceC2295641Emd
    public final RecyclerView.ViewHolder LJLJLLL(int i, boolean z) {
        RecyclerView.ViewHolder viewHolderLLLZIIL;
        RecyclerView.ViewHolder viewHolderLLLZIIL2;
        RecyclerView recyclerView = this.B;
        try {
            if (recyclerView == null) {
                return LLLZIIL(i, recyclerView);
            }
            try {
                C0Z8G.LJIIJJI(i, this.H);
                this.f2643O.getClass();
                viewHolderLLLZIIL2 = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.ecs115", "realCreateViewHolder", "java/lang/Exception", ProfileManager.VERSION);
                viewHolderLLLZIIL = LLLZIIL(i, recyclerView);
            }
            if (C889920Yot.LJ(i)) {
                if (this.f2642J != null) {
                    ICommodityBusinessService.LIZ.getClass();
                    ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                    if (iCommodityBusinessServiceLIZ != null) {
                        viewHolderLLLZIIL2 = iCommodityBusinessServiceLIZ.LJJIIZI(this.f2642J, true);
                    }
                    if (viewHolderLLLZIIL2 == null) {
                        viewHolderLLLZIIL2 = LLLZIIL(i, recyclerView);
                    }
                } else {
                    viewHolderLLLZIIL2 = LLLZIIL(i, recyclerView);
                }
            } else {
                this.f2643O.getClass();
                if (C889920Yot.LIZJ(i)) {
                    if (this.f2642J != null) {
                        ICommodityBusinessService.LIZ.getClass();
                        ICommodityBusinessService iCommodityBusinessServiceLIZ2 = C877770YOu.LIZ();
                        if (iCommodityBusinessServiceLIZ2 != null) {
                            viewHolderLLLZIIL2 = iCommodityBusinessServiceLIZ2.LJJIIZI(this.f2642J, false);
                        }
                        if (viewHolderLLLZIIL2 == null) {
                            viewHolderLLLZIIL2 = LLLZIIL(i, recyclerView);
                        }
                    } else {
                        viewHolderLLLZIIL2 = LLLZIIL(i, recyclerView);
                    }
                } else {
                    if (i != 11) {
                        if (i != 20) {
                            viewHolderLLLZIIL = LLLZIIL(i, recyclerView);
                        } else {
                            int i2 = C879800YWp.w;
                            viewHolderLLLZIIL = C977403lB.LIZ(recyclerView);
                        }
                    } else {
                        int i3 = C879810YWq.D;
                        viewHolderLLLZIIL = C977803lF.LIZ(recyclerView);
                    }
                    return viewHolderLLLZIIL;
                }
            }
            return viewHolderLLLZIIL2;
        } finally {
            C0Z8G.LJIIL(i, this.H);
        }
    }

    @Override // X.InterfaceC2295641Emd
    public final /* bridge */ /* synthetic */ void LLIIL(RecyclerView.ViewHolder viewHolder, SearchAggregateCommodity searchAggregateCommodity, boolean z) {
    }

    public C891160Yqt(ECSearchRecyclerView eCSearchRecyclerView, C0YWK c0ywk, InterfaceC891190Yqw interfaceC891190Yqw) {
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager;
        this.B = eCSearchRecyclerView;
        this.C = c0ywk;
        this.D = interfaceC891190Yqw;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECSearchListAdapter_<init>_handler");
        this.L = transmitHandler;
        this.f2643O = new C889920Yot();
        this.N = new C891290Yr6(4, c0ywk, this);
        this.o = new InterfaceC1512505pI() { // from class: X.0Yqu
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                C0YWK c0ywk2 = this.a.C;
                if (c0ywk2 != null) {
                    c0ywk2.loadMore();
                }
            }
        };
        if (PhotoSearchListCardAsyncBindExperiment.LIZ()) {
            asyncVhManager = new AsyncVhManager<>(eCSearchRecyclerView, this, new CachalotAsyncConfig(new C2295561EmV(new ALambdaS1007S0100000_21(this, 3), null, new C2295541EmT(UGCMonitor.TYPE_PHOTO), false, false, 54), false, null, false, 0.0f, 0.0f, false, false, false, false, 2044));
            asyncVhManager.LJFF();
        } else {
            asyncVhManager = null;
        }
        this.P = asyncVhManager;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x006b: INVOKE 
      (r3v2 ?? I:X.0Z8H)
      (r4v2 ?? I:java.lang.String)
      (r5v2 ?? I:int)
      (r6 I:int)
      (r7 I:com.ss.android.ugc.aweme.search.monitor.card.RenderType)
      (r8 I:androidx.recyclerview.widget.RecyclerView$ViewHolder)
      (r9 I:int)
      (r10 I:long)
      (r12 I:java.util.Map)
     DIRECT call: X.0Z8H.<init>(java.lang.String, int, int, com.ss.android.ugc.aweme.search.monitor.card.RenderType, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, long, java.util.Map):void A[MD:(java.lang.String, int, int, com.ss.android.ugc.aweme.search.monitor.card.RenderType, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, long, java.util.Map<java.lang.String, java.lang.String>):void (m)] (LINE:50724971), block:B:25:0x0059 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00d0: INVOKE 
      (r3v0 ?? I:X.0Z8H)
      (r4v0 ?? I:java.lang.String)
      (r5v0 ?? I:int)
      (r6 I:int)
      (r7 I:com.ss.android.ugc.aweme.search.monitor.card.RenderType)
      (r8 I:androidx.recyclerview.widget.RecyclerView$ViewHolder)
      (r9 I:int)
      (r10 I:long)
      (r12 I:java.util.Map)
     DIRECT call: X.0Z8H.<init>(java.lang.String, int, int, com.ss.android.ugc.aweme.search.monitor.card.RenderType, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, long, java.util.Map):void A[MD:(java.lang.String, int, int, com.ss.android.ugc.aweme.search.monitor.card.RenderType, androidx.recyclerview.widget.RecyclerView$ViewHolder, int, long, java.util.Map<java.lang.String, java.lang.String>):void (m)] (LINE:50725072), block:B:42:0x00be */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    @Override // X.InterfaceC2295641Emd
    public final void LJJLIIIJJIZ(RecyclerView.ViewHolder viewHolder, int i, boolean z) {
        ?? c0z8h;
        C0Z8H c0z8h2;
        ?? c0z8h3;
        int i2;
        int i3;
        Object obj;
        boolean z2;
        List<T> list;
        SearchAggregateCommodity searchAggregateCommodity;
        if (viewHolder == null) {
            return;
        }
        Object layoutManager = null;
        try {
            try {
                int i4 = i;
                C0Z8G.LJIIIZ(viewHolder.getItemViewType(), i4, this.H);
                if (LJJIJLIJ(i4) && (list = this.mItems) != 0 && (searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(list, i4)) != null) {
                    ICommodityBusinessService.LIZ.getClass();
                    ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
                    if (iCommodityBusinessServiceLIZ != null && iCommodityBusinessServiceLIZ.LJJIJIIJIL(viewHolder)) {
                        LLLZI(i4, viewHolder, searchAggregateCommodity);
                    } else if (viewHolder instanceof C879810YWq) {
                        ((C879810YWq) viewHolder).s2(searchAggregateCommodity, i4);
                    } else if (viewHolder instanceof C879800YWp) {
                        ((C879800YWp) viewHolder).s2(searchAggregateCommodity, i4);
                    }
                }
                c0z8h2 = new C0Z8H(this.H, viewHolder.getItemViewType(), i4, RenderType.NATIVE, viewHolder, this.K ? 1 : 0, 0L, MapsKt__MapsKt.emptyMap());
                C0Z8G.LJIIJ(c0z8h2);
                RecyclerView recyclerView = this.B;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                }
                z2 = layoutManager instanceof InterfaceC891070Yqk;
                obj = layoutManager;
                i3 = i4;
                i2 = i4;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.ecs115", "realBindViewHolder", "java/lang/Exception", ProfileManager.VERSION);
                c0z8h2 = new C0Z8H(this.H, viewHolder.getItemViewType(), c0z8h3, RenderType.NATIVE, viewHolder, this.K ? 1 : 0, 0L, MapsKt__MapsKt.emptyMap());
                C0Z8G.LJIIJ(c0z8h2);
                RecyclerView recyclerView2 = this.B;
                if (recyclerView2 != null) {
                    layoutManager = recyclerView2.getLayoutManager();
                }
                boolean z3 = layoutManager instanceof InterfaceC891070Yqk;
                obj = layoutManager;
                i3 = c0z8h3;
                i2 = c0z8h3;
                if (z3) {
                }
            }
            if (z2) {
                ((InterfaceC891070Yqk) obj).LJI(c0z8h2);
                i2 = i3;
            }
            ECSearchHybridService.LIZ.getClass();
            ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
            if (eCSearchHybridServiceLIZ != null) {
                eCSearchHybridServiceLIZ.LJJI();
                ECSearchImageOptHelper.LIZ.LJII(i2, "photo_search");
            }
        } catch (Throwable th) {
            C0Z8H c0z8h4 = new C0Z8H(this.H, viewHolder.getItemViewType(), c0z8h, RenderType.NATIVE, viewHolder, this.K ? 1 : 0, 0L, MapsKt__MapsKt.emptyMap());
            C0Z8G.LJIIJ(c0z8h4);
            RecyclerView recyclerView3 = this.B;
            if (recyclerView3 != null) {
                layoutManager = recyclerView3.getLayoutManager();
            }
            if (layoutManager instanceof InterfaceC891070Yqk) {
                ((InterfaceC891070Yqk) layoutManager).LJI(c0z8h4);
            }
            throw th;
        }
    }

    public final void LLLZI(final int i, RecyclerView.ViewHolder holder, SearchAggregateCommodity commodity) throws JSONException {
        String schema;
        String rawData;
        int awemeIndex;
        List<Aweme> awemeList;
        Boolean notInjectAwemeList;
        int filteredInVideoDetail;
        List<JsonElement> awemeListElement;
        int iIntValue;
        Object obj;
        String schema2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        SearchCommodityDynamicPatch dynamicPatch = commodity.getDynamicPatch();
        if (dynamicPatch != null && (schema2 = dynamicPatch.getSchema()) != null && schema2.length() == 0) {
            return;
        }
        if (this.Q == null) {
            ItemMobParam.LJLIL.getClass();
            this.Q = new ItemMobParam();
        }
        C889920Yot c889920Yot = this.f2643O;
        int iLLLZIL = LLLZIL(commodity);
        c889920Yot.getClass();
        boolean zLJ = C889920Yot.LJ(iLLLZIL);
        commodity.setRank(i);
        if (zLJ) {
            holder.itemView.setTag(this.F);
        } else {
            holder.itemView.setTag(this.G);
        }
        DynamicCardData dynamicCardData = new DynamicCardData();
        SearchDynamicPatch searchDynamicPatch = new SearchDynamicPatch();
        SearchCommodityDynamicPatch dynamicPatch2 = commodity.getDynamicPatch();
        Integer numValueOf = null;
        if (dynamicPatch2 != null) {
            schema = dynamicPatch2.getSchema();
        } else {
            schema = null;
        }
        searchDynamicPatch.setSchema(schema);
        SearchCommodityDynamicPatch dynamicPatch3 = commodity.getDynamicPatch();
        if (dynamicPatch3 != null) {
            rawData = dynamicPatch3.getRawData();
        } else {
            rawData = null;
        }
        searchDynamicPatch.setRawData(rawData);
        SearchCommodityDynamicPatch dynamicPatch4 = commodity.getDynamicPatch();
        if (dynamicPatch4 != null) {
            awemeIndex = dynamicPatch4.getAwemeIndex();
        } else {
            awemeIndex = 0;
        }
        searchDynamicPatch.setAwemeIndex(awemeIndex);
        SearchCommodityDynamicPatch dynamicPatch5 = commodity.getDynamicPatch();
        if (dynamicPatch5 != null) {
            awemeList = dynamicPatch5.getAwemeList();
        } else {
            awemeList = null;
        }
        searchDynamicPatch.setAwemeList(awemeList);
        SearchCommodityDynamicPatch dynamicPatch6 = commodity.getDynamicPatch();
        if (dynamicPatch6 != null) {
            notInjectAwemeList = dynamicPatch6.getNotInjectAwemeList();
        } else {
            notInjectAwemeList = null;
        }
        searchDynamicPatch.setNotInjectAwemeList(notInjectAwemeList);
        SearchCommodityDynamicPatch dynamicPatch7 = commodity.getDynamicPatch();
        if (dynamicPatch7 != null) {
            filteredInVideoDetail = dynamicPatch7.getFilteredInVideoDetail();
        } else {
            filteredInVideoDetail = 0;
        }
        searchDynamicPatch.setFilteredInVideoDetail(filteredInVideoDetail);
        SearchCommodityDynamicPatch dynamicPatch8 = commodity.getDynamicPatch();
        if (dynamicPatch8 != null) {
            awemeListElement = dynamicPatch8.getAwemeListElement();
        } else {
            awemeListElement = null;
        }
        searchDynamicPatch.setAwemeListElement(awemeListElement);
        dynamicCardData.setDynamicPatch(searchDynamicPatch);
        commodity.setDynamicCardData(dynamicCardData);
        Map<String, Object> logInfo = commodity.getLogInfo();
        if (logInfo == null) {
            logInfo = new LinkedHashMap<>();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> logInfo2 = commodity.getLogInfo();
        if (logInfo2 != null && logInfo2.containsKey("product_rank")) {
            Map<String, Object> logInfo3 = commodity.getLogInfo();
            if (logInfo3 != null) {
                obj = logInfo3.get("product_rank");
            } else {
                obj = null;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            iIntValue = ((Integer) obj).intValue();
        } else {
            iIntValue = i;
        }
        linkedHashMap.put("position", Integer.valueOf(iIntValue));
        ItemMobParam itemMobParam = this.Q;
        if (itemMobParam != null) {
            linkedHashMap.put("itemMobParam", itemMobParam);
        }
        linkedHashMap.put("logPbBean", commodity.getLogPbBean());
        InterfaceC891190Yqw interfaceC891190Yqw = this.D;
        if (interfaceC891190Yqw != null) {
            linkedHashMap.put("search_list_model", interfaceC891190Yqw.LJIIZILJ());
        }
        JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(logInfo);
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        if (eCSearchHybridServiceLIZ != null) {
            eCSearchHybridServiceLIZ.LJJI();
            numValueOf = Integer.valueOf(ECSearchImageOptHelper.LIZ.LIZ(commodity));
        }
        jSONObject.putOpt("image_first_request", numValueOf);
        linkedHashMap.put("logData", jSONObject);
        linkedHashMap.put("commodity", commodity);
        C893960YvP c893960YvP = new C893960YvP(null, dynamicCardData, null, null, linkedHashMap, null, new InterfaceC893600Yup() { // from class: X.0Yqy
            @Override // X.InterfaceC893600Yup
            public final int getAdapterPosition() {
                return i;
            }
        });
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            iCommodityBusinessServiceLIZ.LJIILJJIL(c893960YvP, holder, i);
        }
    }
}
