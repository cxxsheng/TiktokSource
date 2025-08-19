package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.abtest.experiment.AutoRecycleSizeExperience;
import com.ss.ugc.android.cachalot.common.abtest.experiment.CachalotReplaceRefreshExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ForecastPreBindExperiment;
import com.ss.ugc.android.cachalot.common.abtest.experiment.Chunk2ResumeStatusWhenPatchUpdateExperiment;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.common.chunk2.PredictionManagerV2;
import com.ss.ugc.android.cachalot.common.chunk2.PredictionVhManagerV2;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.FeedModelPatchOp;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z73, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z73 extends AbstractC1331840keZ<FeedStructModel> implements C0Z7M, InterfaceC2295641Emd<FeedStructModel>, C1EKV, C0Z7I, C0Z63 {
    public final RenderPipelineManager.IContext B;
    public final CachalotContext C;
    public final RecyclerView D;
    public final C0ZA1 E;
    public final C0ZA2 F;
    public int G;
    public final ArrayList<C0Z7E> H;
    public final C0Z75 I;

    /* renamed from: J, reason: collision with root package name */
    public C0Z51 f2648J;
    public final TransmitHandler K;
    public boolean L;
    public final AsyncVhManager<FeedStructModel> M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f2649O;
    public final C0Z78 P;
    public boolean Q;
    public int R;

    @Override // X.C0Z63
    public final void LLLIZZ() {
        PredictionManagerV2 predictionManagerV2 = (PredictionManagerV2) this.f2649O.getValue();
        if (predictionManagerV2 != null) {
            predictionManagerV2.LJ.LJ = false;
        }
    }

    public final void LLLZI() {
        if (!this.D.isComputingLayout()) {
            this.D.getScrollState();
        }
    }

    @Override // X.C0Z7I
    public final void G2() {
        Iterator<C0Z98> it = this.F.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().G2();
        }
    }

    @Override // X.C0Z63
    public final void LLJJIJIIJIL() {
        PredictionManagerV2 predictionManagerV2 = (PredictionManagerV2) this.f2649O.getValue();
        if (predictionManagerV2 != null) {
            PredictionVhManagerV2 predictionVhManagerV2 = predictionManagerV2.LJ;
            predictionVhManagerV2.LJ = false;
            ((ArrayList) predictionVhManagerV2.LIZJ).clear();
        }
    }

    @Override // X.C0Z7M
    public final RecyclerView.ViewHolder LJI(int i) {
        return createViewHolder(this.D, i);
    }

    @Override // X.C1EKV
    public final void LJJJLIIL(boolean z) {
        this.N = z;
        setShowFooter(z);
    }

    @Override // X.C1EKV
    public final void LJLIIL(boolean z) {
        this.C.LJIIIZ = z;
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLL(DmtStatusView dmtStatusView) {
        this.C.LJIIJ.WG(dmtStatusView);
    }

    @Override // X.InterfaceC2295471EmM
    public final Object LJFF(int i) {
        if (!LJJIJLIJ(i)) {
            return null;
        }
        return this.mItems.get(i);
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

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void setShowFooter(boolean z) {
        if (this.N) {
            super.setShowFooter(false);
        } else {
            super.setShowFooter(z);
        }
    }

    @Override // X.C1EKV
    public final String LJIIZILJ(int i) {
        if (i >= this.mItems.size()) {
            return null;
        }
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return LJJ((FeedStructModel) obj);
    }

    @Override // X.C1EKV
    public final String LJJ(FeedStructModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.B.getCombinedType(this.C, data).getCardType();
    }

    @Override // X.InterfaceC2295471EmM
    public final boolean LJJIJLIJ(int i) {
        List<T> list = this.mItems;
        if (list == 0) {
            return false;
        }
        int size = list.size();
        if (!this.C.LJFF.isViewValid() || i < 0 || i >= size) {
            return false;
        }
        return true;
    }

    @Override // X.C1EKV
    public final String LJLILLLLZI(int i) {
        RenderInfoItem renderInfoItem;
        if (i >= this.mItems.size() || (renderInfoItem = ((FeedStructModel) this.mItems.get(i)).getRenderInfoItem()) == null) {
            return null;
        }
        return renderInfoItem.LIZJ();
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int iEu = this.C.LJIIJ.eu(view);
        if (iEu <= 0) {
            return super.LLLLIL(view);
        }
        return iEu;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLLZIL(List<FeedStructModel> list) {
        AsyncVhManager<FeedStructModel> asyncVhManager;
        this.mItems = list;
        ArrayList<String> arrayList = CachalotReplaceRefreshExperiment.LIZ;
        if (!CachalotReplaceRefreshExperiment.LIZ(this.C.LIZIZ) && (asyncVhManager = this.M) != null) {
            asyncVhManager.LIZ();
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        RenderPipelineManager.IContext iContext = this.B;
        CachalotContext cachalotContext = this.C;
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return iContext.getViewType(cachalotContext, (FeedStructModel) obj);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<FeedStructModel> list) {
        FragmentActivity fragmentActivity;
        AsyncVhManager<FeedStructModel> asyncVhManager;
        super.LLLLZI(list);
        if (this.L && isShowFooter()) {
            notifyItemRemoved(this.v - 1);
        }
        Context context = this.C.LIZJ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C894590YwQ c894590YwQLIZ = C894580YwP.LIZ(fragmentActivity);
        if (c894590YwQLIZ != null) {
            c894590YwQLIZ.a = true;
        }
        this.K.post(new Runnable() { // from class: X.0Yxm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity fragmentActivity2;
                Context context2 = this.a.C.LIZJ;
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) context2;
                } else {
                    fragmentActivity2 = null;
                }
                C894590YwQ c894590YwQLIZ2 = C894580YwP.LIZ(fragmentActivity2);
                if (c894590YwQLIZ2 != null) {
                    c894590YwQLIZ2.a = false;
                }
            }
        });
        if (this.a == 0 && (asyncVhManager = this.M) != null) {
            asyncVhManager.LJIIJ();
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(final RecyclerView.ViewHolder holder) {
        CachalotLayoutManager cachalotLayoutManager;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        Runnable runnable = new Runnable() { // from class: X.0Z74
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView.ViewHolder viewHolder = holder;
                if (viewHolder instanceof C896500YzV) {
                    ((C896500YzV) viewHolder).b.onAttachedToWindow();
                }
                if (holder instanceof C1334180kiL) {
                    C0ZEA c0zea = this.E.LIZIZ;
                    c0zea.getClass();
                    if (!Intrinsics.areEqual(c0zea, C0Z7O.LIZ) && c0zea.LIZLLL == 0) {
                        c0zea.LIZLLL = System.currentTimeMillis();
                    }
                    Iterator<C0Z98> it = this.F.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().I2();
                    }
                }
                if (this.M != null) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }
                RecyclerView recyclerView = this.D;
                Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView");
                FeedRecyclerView feedRecyclerView = (FeedRecyclerView) recyclerView;
                RecyclerView.ViewHolder holder2 = holder;
                feedRecyclerView.getClass();
                Intrinsics.checkNotNullParameter(holder2, "holder");
                Iterator<C0Z7F> it2 = feedRecyclerView.g.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZIZ(holder2);
                }
            }
        };
        RecyclerView.LayoutManager layoutManager = this.D.getLayoutManager();
        if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null && cachalotLayoutManager.g.LJFF[1] > 0) {
            RecyclerView recyclerView = this.D;
            Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView");
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ((FeedRecyclerView) recyclerView).LJIIZILJ(itemView, runnable);
            return;
        }
        runnable.run();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0Z78 c0z78 = this.P;
        if (c0z78 != null) {
            c0z78.LIZLLL.put(holder.getItemViewType(), c0z78.LIZLLL.get(r2) - 1);
        }
        super.onViewRecycled(holder);
        if (holder instanceof C896500YzV) {
            ((C896500YzV) holder).b.onViewRecycled();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindFooterViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r6) {
        /*
            r5 = this;
            int r4 = r5.getItemCount()
            if (r4 < 0) goto L3f
            r3 = 0
        L7:
            androidx.recyclerview.widget.RecyclerView r0 = r5.D
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            if (r0 == 0) goto L32
            android.view.View r1 = r0.getChildAt(r3)
            if (r1 == 0) goto L32
            androidx.recyclerview.widget.RecyclerView r0 = r5.D
            androidx.recyclerview.widget.RecyclerView$ViewHolder r2 = r0.getChildViewHolder(r1)
            boolean r0 = r2 instanceof X.C896500YzV
            if (r0 == 0) goto L37
            r1 = r2
            X.0YzV r1 = (X.C896500YzV) r1
            com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard<?> r0 = r1.b
            boolean r0 = r0.isStub()
            if (r0 != 0) goto L32
            com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard<?> r0 = r1.b
            boolean r0 = r0.getHasError()
            if (r0 == 0) goto L37
        L32:
            if (r3 == r4) goto L3f
            int r3 = r3 + 1
            goto L7
        L37:
            boolean r0 = r2 instanceof X.C1334180kiL
            if (r0 != 0) goto L32
            super.onBindFooterViewHolder(r6)
            return
        L3f:
            androidx.recyclerview.widget.RecyclerView r1 = r5.D
            X.0Z7A r0 = new X.0Z7A
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Z73.onBindFooterViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        CachalotLayoutManager cachalotLayoutManager;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        RecyclerView.LayoutManager layoutManager = this.D.getLayoutManager();
        if ((layoutManager instanceof CachalotLayoutManager) && (cachalotLayoutManager = (CachalotLayoutManager) layoutManager) != null) {
            C1218540hhp c1218540hhp = cachalotLayoutManager.h;
            c1218540hhp.getClass();
            c1218540hhp.LIZLLL.remove(holder.itemView);
        }
        if (holder instanceof C896500YzV) {
            ((C896500YzV) holder).b.onDetachedFromWindow();
        }
        AsyncVhManager<FeedStructModel> asyncVhManager = this.M;
        RecyclerView recyclerView = this.D;
        Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView");
        FeedRecyclerView feedRecyclerView = (FeedRecyclerView) recyclerView;
        feedRecyclerView.getClass();
        Iterator<C0Z7F> it = feedRecyclerView.g.iterator();
        while (it.hasNext()) {
            it.next().LIZ(holder);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<FeedStructModel> list) {
        FragmentActivity fragmentActivity;
        AsyncVhManager<FeedStructModel> asyncVhManager;
        ArrayList<String> arrayList = CachalotReplaceRefreshExperiment.LIZ;
        if (!CachalotReplaceRefreshExperiment.LIZ(this.C.LIZIZ) && (asyncVhManager = this.M) != null) {
            asyncVhManager.LIZ();
        }
        this.R = 0;
        C0Z75 c0z75 = this.I;
        c0z75.LJFF = Integer.MIN_VALUE;
        c0z75.LJI = 0;
        LLLZI();
        super.setData(list);
        if (list != null && !list.isEmpty()) {
            RecyclerView recyclerView = this.D;
            Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView");
            Iterator<C0Z7K> it = ((FeedRecyclerView) recyclerView).h.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
        }
        this.Q = true;
        Context context = this.C.LIZJ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C894590YwQ c894590YwQLIZ = C894580YwP.LIZ(fragmentActivity);
        if (c894590YwQLIZ != null) {
            c894590YwQLIZ.a = true;
        }
        this.K.post(new Runnable() { // from class: X.0Yxo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity fragmentActivity2;
                C0Z73 c0z73 = this.a;
                c0z73.Q = false;
                Context context2 = c0z73.C.LIZJ;
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) context2;
                } else {
                    fragmentActivity2 = null;
                }
                C894590YwQ c894590YwQLIZ2 = C894580YwP.LIZ(fragmentActivity2);
                if (c894590YwQLIZ2 != null) {
                    c894590YwQLIZ2.a = false;
                }
            }
        });
    }

    @Override // X.InterfaceC2295641Emd
    public final boolean LJJJJLI(C0Z7D handler, int i) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return this.B.doAsyncPreloadBeforeCreateCard(this.C, i, handler.LIZ);
    }

    @Override // X.InterfaceC2295471EmM
    public final boolean LJLLL(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return false;
        }
        return Intrinsics.areEqual(obj, obj2);
    }

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof C896500YzV) {
            ((C896500YzV) viewHolder).b.isStub();
        }
    }

    @Override // X.InterfaceC2295641Emd
    public final RecyclerView.ViewHolder LJLJLLL(int i, boolean z) {
        CachalotCard cachalotCardCreateCard$default = RenderPipelineManager.IContext.DefaultImpls.createCard$default(this.B, this.C, this.D, i, false, 8, null);
        C896500YzV c896500YzV = new C896500YzV(this.D, cachalotCardCreateCard$default, this.C);
        cachalotCardCreateCard$default.setCardLocationHelper(c896500YzV);
        return c896500YzV;
    }

    @Override // X.C0Z63
    public final void LLLI(List<FeedStructModel> data, List<FeedModelPatchOp> ops) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(ops, "ops");
        PredictionManagerV2 predictionManagerV2 = (PredictionManagerV2) this.f2649O.getValue();
        if (predictionManagerV2 != null) {
            predictionManagerV2.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) data), CollectionsKt___CollectionsKt.toMutableList((Collection) ops));
        }
    }

    @Override // X.C0Z63
    public final void LLJLL(int i, List<FeedStructModel> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.G = i;
        PredictionManagerV2 predictionManagerV2 = (PredictionManagerV2) this.f2649O.getValue();
        if (predictionManagerV2 != null) {
            predictionManagerV2.LJFF = i;
            if (Chunk2ForecastPreBindExperiment.LIZJ && i >= 2) {
                PredictionVhManagerV2 predictionVhManagerV2 = predictionManagerV2.LJ;
                predictionVhManagerV2.getClass();
                ((ArrayList) predictionVhManagerV2.LIZJ).clear();
                ((ArrayList) predictionVhManagerV2.LIZJ).addAll(data);
                predictionVhManagerV2.LJ = true;
                predictionVhManagerV2.LIZ(Chunk2ForecastPreBindExperiment.LIZLLL);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLLZL(List<FeedStructModel> list, Function2<? super FeedStructModel, ? super FeedStructModel, Boolean> function2) {
        FragmentActivity fragmentActivity;
        super.LLLLLZL(list, function2);
        this.R = 0;
        if (((Boolean) Chunk2ResumeStatusWhenPatchUpdateExperiment.LIZ.getValue()).booleanValue()) {
            this.Q = true;
            Context context = this.C.LIZJ;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            C894590YwQ c894590YwQLIZ = C894580YwP.LIZ(fragmentActivity);
            if (c894590YwQLIZ != null) {
                c894590YwQLIZ.a = true;
            }
            this.K.post(new Runnable() { // from class: X.0Yxn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity fragmentActivity2;
                    C0Z73 c0z73 = this.a;
                    c0z73.Q = false;
                    Context context2 = c0z73.C.LIZJ;
                    if (context2 instanceof FragmentActivity) {
                        fragmentActivity2 = (FragmentActivity) context2;
                    } else {
                        fragmentActivity2 = null;
                    }
                    C894590YwQ c894590YwQLIZ2 = C894580YwP.LIZ(fragmentActivity2);
                    if (c894590YwQLIZ2 != null) {
                        c894590YwQLIZ2.a = false;
                    }
                }
            });
        }
        if (list != null && !list.isEmpty()) {
            RecyclerView recyclerView = this.D;
            Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView");
            Iterator<C0Z7K> it = ((FeedRecyclerView) recyclerView).h.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001f  */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateBasicViewHolder(android.view.ViewGroup r23, int r24) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            r22 = this;
            java.lang.String r0 = "parent"
            r1 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            long r7 = java.lang.System.currentTimeMillis()
            long r5 = android.os.SystemClock.uptimeMillis()
            r0 = r22
            com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager<com.ss.ugc.android.cachalot.core.model.FeedStructModel> r1 = r0.M
            r16 = 0
            r12 = r24
            if (r1 == 0) goto L1f
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r1.LIZLLL(r12)
            if (r1 != 0) goto L39
        L1f:
            com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager$IContext r9 = r0.B
            com.ss.ugc.android.cachalot.core.CachalotContext r10 = r0.C
            androidx.recyclerview.widget.RecyclerView r11 = r0.D
            r13 = 0
            r14 = 8
            r15 = 0
            com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard r4 = com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager.IContext.DefaultImpls.createCard$default(r9, r10, r11, r12, r13, r14, r15)
            X.0YzV r1 = new X.0YzV
            androidx.recyclerview.widget.RecyclerView r3 = r0.D
            com.ss.ugc.android.cachalot.core.CachalotContext r2 = r0.C
            r1.<init>(r3, r4, r2)
            r4.setCardLocationHelper(r1)
        L39:
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 - r7
            boolean r2 = r1 instanceof X.C896500YzV
            if (r2 == 0) goto Laa
            r2 = r1
            X.0YzV r2 = (X.C896500YzV) r2
            com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard<?> r2 = r2.b
            com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType r4 = r2.getRenderCombinedType()
        L4b:
            androidx.recyclerview.widget.RecyclerView r2 = r0.D
            androidx.recyclerview.widget.RecyclerView$RecycledViewPool r2 = r2.getRecycledViewPool()
            int r2 = r2.getRecycledViewCount(r12)
            java.lang.String r3 = java.lang.String.valueOf(r2)
            java.lang.String r2 = "count_in_recycler_pool"
            java.util.Map r3 = java.util.Collections.singletonMap(r2, r3)
            java.lang.String r2 = "singletonMap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            boolean r13 = r0.Q
            if (r4 == 0) goto La5
            java.lang.String r14 = r4.getRenderType()
            java.lang.String r15 = r4.getCardType()
            java.lang.String r16 = r4.getCardType()
        L74:
            int r12 = r0.R
            int r2 = r12 + 1
            r0.R = r2
            X.0Z8D r9 = new X.0Z8D
            java.lang.Long r19 = java.lang.Long.valueOf(r5)
            java.lang.Long r20 = java.lang.Long.valueOf(r7)
            r17 = 0
            r18 = 0
            r21 = r3
            r9.<init>(r10, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            java.util.ArrayList<X.0Z7E> r2 = r0.H
            java.util.Iterator r3 = r2.iterator()
        L93:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto Lad
            java.lang.Object r2 = r3.next()
            X.0Z7E r2 = (X.C0Z7E) r2
            if (r2 == 0) goto L93
            r2.LIZJ(r9)
            goto L93
        La5:
            r14 = r16
            r15 = r16
            goto L74
        Laa:
            r4 = r16
            goto L4b
        Lad:
            androidx.recyclerview.widget.RecyclerView r2 = r0.D
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView r2 = (com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView) r2
            r2.getClass()
            java.util.Map<java.lang.Long, X.0gmW> r0 = r2.f
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Collection r0 = r0.values()
            java.util.Iterator r6 = r0.iterator()
        Lc5:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Ld9
            java.lang.Object r0 = r6.next()
            X.0gmW r0 = (X.C1183010gmW) r0
            long r4 = r0.LJIILIIL
            long r2 = r9.LIZ
            long r4 = r4 + r2
            r0.LJIILIIL = r4
            goto Lc5
        Ld9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Z73.onCreateBasicViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0221 A[LOOP:1: B:114:0x021b->B:116:0x0221, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01cd  */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r28, int r29) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Z73.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // X.C0Z7M
    public final int LJJIIJ(CachalotContext cachalotContext, String renderType, String cardType) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        RenderPipelineManager.IContext iContext = this.B;
        RenderInfoItem renderInfoItem = new RenderInfoItem();
        renderInfoItem.LJI(renderType);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", cardType);
        renderInfoItem.LJ(jsonObject);
        return iContext.getCombinedTypeByRenderInfo(cachalotContext, renderInfoItem).getViewTypeInt();
    }

    @Override // X.InterfaceC2295641Emd
    public final void LLIIL(RecyclerView.ViewHolder viewHolder, FeedStructModel feedStructModel, boolean z) {
        FeedStructModel feedStructModel2 = feedStructModel;
        if (feedStructModel2 != null) {
            if (viewHolder instanceof C896500YzV) {
                C896500YzV c896500YzV = (C896500YzV) viewHolder;
                if (c896500YzV.b.isStub()) {
                    CachalotCard.bind$default(c896500YzV.b, feedStructModel2, -1, z, false, 8, null);
                    return;
                }
                C896500YzV c896500YzV2 = (C896500YzV) viewHolder;
                c896500YzV2.d = this.Q;
                CachalotCard.bind$default(c896500YzV2.b, feedStructModel2, -1, z, false, 8, null);
                return;
            }
            super.onBindBasicViewHolder(viewHolder, -1);
        }
    }

    @Override // X.InterfaceC2295641Emd
    public final void LJJLIIIJJIZ(RecyclerView.ViewHolder viewHolder, int i, boolean z) {
        if (viewHolder instanceof C896500YzV) {
            C896500YzV c896500YzV = (C896500YzV) viewHolder;
            if (c896500YzV.b.isStub()) {
                CachalotCard<?> cachalotCard = c896500YzV.b;
                Object obj = this.mItems.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                CachalotCard.bind$default(cachalotCard, (FeedStructModel) obj, i, z, false, 8, null);
                return;
            }
            C896500YzV c896500YzV2 = (C896500YzV) viewHolder;
            c896500YzV2.d = this.Q;
            CachalotCard<?> cachalotCard2 = c896500YzV2.b;
            Object obj2 = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            CachalotCard.bind$default(cachalotCard2, (FeedStructModel) obj2, i, z, false, 8, null);
            return;
        }
        super.onBindBasicViewHolder(viewHolder, i);
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0Z79] */
    public C0Z73(RenderPipelineManager.IContext renderPipelineContext, CachalotContext context, final FeedRecyclerView recyclerView, C0ZF3 loadMoreFunction, C0ZA1 loadMoreMonitor, C0ZA2 loadMoreLifeCycle) {
        AsyncVhManager<FeedStructModel> asyncVhManager;
        Intrinsics.checkNotNullParameter(renderPipelineContext, "renderPipelineContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(loadMoreFunction, "loadMoreFunction");
        Intrinsics.checkNotNullParameter(loadMoreMonitor, "loadMoreMonitor");
        Intrinsics.checkNotNullParameter(loadMoreLifeCycle, "loadMoreLifeCycle");
        this.B = renderPipelineContext;
        this.C = context;
        this.D = recyclerView;
        this.E = loadMoreMonitor;
        this.F = loadMoreLifeCycle;
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0e3d
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.LLLZI();
                super.onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.LLLZI();
                super.onItemRangeInserted(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.LLLZI();
                super.onItemRangeRemoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.LLLZI();
                super.onItemRangeChanged(i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                this.LIZ.LLLZI();
                super.onItemRangeChanged(i, i2, obj);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.LLLZI();
                super.onItemRangeMoved(i, i2, i3);
            }
        });
        this.H = new ArrayList<>();
        this.I = new C0Z75(context.LJIIJ.vL(), context.LJIIJ.tQ(), loadMoreFunction, this, recyclerView, this, context.LJIIJ.VS());
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedAdapter_<init>_handler");
        this.K = transmitHandler;
        this.L = true;
        CachalotAsyncConfig<FeedStructModel> cachalotAsyncConfigXg = context.LJIIJ.Xg();
        if (cachalotAsyncConfigXg != null) {
            asyncVhManager = new AsyncVhManager<>(recyclerView, this, cachalotAsyncConfigXg);
            asyncVhManager.LJFF();
        } else {
            asyncVhManager = null;
        }
        this.M = asyncVhManager;
        this.f2649O = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1128));
        this.P = ((Boolean) AutoRecycleSizeExperience.LIZ.getValue()).booleanValue() ? new C0Z78(new C0Z7J(recyclerView) { // from class: X.0Z79
            public final RecyclerView LIZ;

            {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                this.LIZ = recyclerView;
            }

            @Override // X.C0Z7J
            public final void LIZ(int i, int i2) {
                this.LIZ.getRecycledViewPool().setMaxRecycledViews(i, i2);
            }
        }) : null;
    }
}
