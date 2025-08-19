package X;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.HeaderAndFooterWrapperCrashFixSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020100cXl extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> a;
    public final boolean b;
    public final ArrayList<C1020170cXs> c;
    public final ArrayList<C1020170cXs> d;
    public final RenamedSparseArrayCompat<C1020170cXs> e;
    public final RenamedSparseArrayCompat<C1020170cXs> f;
    public final C1020140cXp g;
    public final SparseIntArray h;
    public final C1020120cXn i;
    public final C1020130cXo j;

    public final int LLLLJI() {
        return this.c.size();
    }

    public final void LLFFF() {
        this.h.clear();
        Object obj = this.a;
        if (obj instanceof InterfaceC1017730cTw) {
            ((InterfaceC1017730cTw) obj).LLFFF();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return LLLLJI() + this.d.size() + this.a.getItemCount();
    }

    public final List<View> LLLLIL() {
        ArrayList<C1020170cXs> arrayList = this.c;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<C1020170cXs> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().itemView);
        }
        return arrayList2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1020100cXl(RecyclerView.Adapter<RecyclerView.ViewHolder> innerAdapter) {
        this(innerAdapter, false);
        Intrinsics.checkNotNullParameter(innerAdapter, "innerAdapter");
    }

    public final boolean LLLLLIL(int i) {
        getClass();
        if (100000 <= i && i < 110001) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b) {
            int i2 = this.h.get(i, -1);
            if (-1 == i2) {
                int iLLLLL = LLLLL(i);
                this.h.put(i, iLLLLL);
                return iLLLLL;
            }
            return i2;
        }
        return LLLLL(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a.onDetachedFromRecyclerView(recyclerView);
        if (this.b) {
            LLFFF();
            unregisterAdapterDataObserver(this.j);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (LLLLLIL(holder.getItemViewType())) {
            return super.onFailedToRecycleView(holder);
        }
        return this.a.onFailedToRecycleView(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (LLLLLIL(holder.getItemViewType())) {
            super.onViewDetachedFromWindow(holder);
        } else {
            this.a.onViewDetachedFromWindow(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (LLLLLIL(holder.getItemViewType())) {
            super.onViewRecycled(holder);
        } else {
            this.a.onViewRecycled(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void registerAdapterDataObserver(RecyclerView.AdapterDataObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.registerAdapterDataObserver(observer);
        if (!this.b) {
            this.a.registerAdapterDataObserver(this.i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.unregisterAdapterDataObserver(observer);
        if (!this.b) {
            this.a.unregisterAdapterDataObserver(this.i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            GridLayoutManager.SpanSizeLookup spanSizeLookup2 = new GridLayoutManager.SpanSizeLookup() { // from class: X.0cXm
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    int itemViewType;
                    if (i < 0) {
                        return 1;
                    }
                    if (HeaderAndFooterWrapperCrashFixSettings.INSTANCE.isOpen()) {
                        try {
                            itemViewType = this.LIZ.getItemViewType(i);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ba.HeaderAndFooterWrapper$onAttachedToRecyclerView$1", "getSpanSize", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(4, "HeaderAndFooterWrapper", "getSpanSize error: " + e);
                            return 1;
                        }
                    } else {
                        itemViewType = this.LIZ.getItemViewType(i);
                    }
                    if (this.LIZ.LLLLLIL(itemViewType)) {
                        GridLayoutManager gridLayoutManager2 = gridLayoutManager;
                        if (gridLayoutManager2 == null) {
                            return 1;
                        }
                        return gridLayoutManager2.getSpanCount();
                    }
                    GridLayoutManager.SpanSizeLookup spanSizeLookup3 = spanSizeLookup;
                    if (spanSizeLookup3 == null) {
                        return 1;
                    }
                    return spanSizeLookup3.getSpanSize(i - this.LIZ.LLLLJI());
                }
            };
            spanSizeLookup2.setSpanIndexCacheEnabled(this.b);
            gridLayoutManager.setSpanSizeLookup(spanSizeLookup2);
        }
        if (this.b) {
            LLFFF();
            registerAdapterDataObserver(this.j);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (LLLLLIL(holder.getItemViewType())) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
                return;
            }
            return;
        }
        this.a.onViewAttachedToWindow(holder);
    }

    public final int LLLLL(int i) {
        try {
            if (i < LLLLJI()) {
                this.c.get(i).getClass();
                return 0;
            }
            if (i >= LLLLJI() + this.a.getItemCount()) {
                this.d.get((i - LLLLJI()) - this.a.getItemCount()).getClass();
                return 0;
            }
            int itemViewType = this.a.getItemViewType(i - LLLLJI());
            if (LLLLLIL(itemViewType)) {
                throw new IllegalArgumentException("HeaderAndFooterWrapper use the viewType between 100000 and 110000");
            }
            return itemViewType;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ba.HeaderAndFooterWrapper", "getItemViewTypeInner", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1020170cXs c1020170cXs = this.e.get(i);
        if (c1020170cXs == null) {
            C1020170cXs c1020170cXs2 = this.f.get(i);
            if (c1020170cXs2 == null) {
                RecyclerView.ViewHolder viewHolderOnCreateViewHolder = this.a.onCreateViewHolder(parent, i);
                Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
                return viewHolderOnCreateViewHolder;
            }
            return c1020170cXs2;
        }
        return c1020170cXs;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0cXp] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0cXo] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0cXn, androidx.recyclerview.widget.RecyclerView$AdapterDataObserver] */
    public C1020100cXl(RecyclerView.Adapter<RecyclerView.ViewHolder> innerAdapter, boolean z) {
        Intrinsics.checkNotNullParameter(innerAdapter, "innerAdapter");
        this.a = innerAdapter;
        this.b = z;
        this.c = new ArrayList<>();
        this.d = new ArrayList<>();
        this.e = new RenamedSparseArrayCompat<>(10);
        this.f = new RenamedSparseArrayCompat<>(10);
        this.g = new Object() { // from class: X.0cXp
            {
                new LinkedList();
            }
        };
        this.h = new SparseIntArray();
        ?? r1 = new RecyclerView.AdapterDataObserver() { // from class: X.0cXn
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                C1020100cXl c1020100cXl = this.LIZ;
                c1020100cXl.notifyItemRangeChanged(c1020100cXl.LLLLJI() + i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                C1020100cXl c1020100cXl = this.LIZ;
                c1020100cXl.notifyItemRangeInserted(c1020100cXl.LLLLJI() + i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                C1020100cXl c1020100cXl = this.LIZ;
                c1020100cXl.notifyItemRangeRemoved(c1020100cXl.LLLLJI() + i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                C1020100cXl c1020100cXl = this.LIZ;
                c1020100cXl.notifyItemRangeChanged(c1020100cXl.LLLLJI() + i, i2, obj);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                C1020100cXl c1020100cXl = this.LIZ;
                c1020100cXl.notifyItemMoved(c1020100cXl.LLLLJI() + i, this.LIZ.LLLLJI() + i2);
            }
        };
        this.i = r1;
        setHasStableIds(innerAdapter.hasStableIds());
        if (z) {
            innerAdapter.registerAdapterDataObserver(r1);
        }
        this.j = new RecyclerView.AdapterDataObserver() { // from class: X.0cXo
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.LLFFF();
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < LLLLJI() || i >= LLLLJI() + this.a.getItemCount()) {
            return;
        }
        this.a.onBindViewHolder(holder, i - LLLLJI());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (i < LLLLJI() || i >= LLLLJI() + this.a.getItemCount()) {
            return;
        }
        this.a.onBindViewHolder(holder, i - LLLLJI(), payloads);
    }
}
