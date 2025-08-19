package X;

import Y.AConsumerS133S0100000_46;
import Y.AConsumerS195S0000000_46;
import Y.AConsumerS290S0200000_46;
import Y.AFunctionS238S0000000_38;
import Y.ASListenerS15S0200000_46;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1AG2, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AG2<Item> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int h = 0;
    public final C2180481AFf<Item, ?, ?> a;
    public final C1AG1<Item> b;
    public Function1<? super List<? extends Item>, Pair<Integer, Integer>> c;
    public final C1AG6 d;
    public RecyclerView e;
    public boolean f;
    public boolean g;

    public abstract List<Item> getItems();

    public final void LLLLL() {
        int childCount;
        int iLIZJ;
        C1AG1<Item> c1ag1 = this.b;
        if (!c1ag1.LJIIJ) {
            return;
        }
        int i = 0;
        c1ag1.LJIIJ = false;
        RecyclerView recyclerView = this.e;
        if (recyclerView == null || (childCount = recyclerView.getChildCount()) <= 0) {
            return;
        }
        while (true) {
            int i2 = i + 1;
            View childAt = recyclerView.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(index)");
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition >= 0 && childAdapterPosition < getItems().size() && (iLIZJ = this.d.LIZJ(childAdapterPosition)) >= 0 && iLIZJ < getItems().size()) {
                this.b.LIZLLL(childAdapterPosition, "unlockRequest", getItems());
            }
            if (i2 < childCount) {
                i = i2;
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b.LIZ(i, getItems());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1AG1<Item> c1ag1 = this.b;
        c1ag1.getClass();
        c1ag1.LIZ.getClass();
        this.e = recyclerView;
        LLLLIL(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.b.getClass();
        this.e = null;
        this.g = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1AG1<Item> c1ag1 = this.b;
        c1ag1.getClass();
        if (c1ag1.LIZJ(holder.getItemViewType()) != null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" for viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1AG1<Item> c1ag1 = this.b;
        c1ag1.getClass();
        C10KU<Item> c10kuLIZJ = c1ag1.LIZJ(holder.getItemViewType());
        if (c10kuLIZJ != null) {
            c10kuLIZJ.LJIIIIZZ(holder);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" for viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1AG1<Item> c1ag1 = this.b;
        c1ag1.getClass();
        C10KU<Item> c10kuLIZJ = c1ag1.LIZJ(holder.getItemViewType());
        if (c10kuLIZJ != null) {
            c10kuLIZJ.LJIIIZ(holder);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(holder.getAdapterPosition());
        sb.append(" for viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    public final void LLLLIL(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!this.g && layoutManager != null) {
            this.g = true;
            if (!(layoutManager instanceof GridLayoutManager)) {
                return;
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            if (!(spanSizeLookup instanceof C10KX)) {
                Intrinsics.checkNotNullExpressionValue(spanSizeLookup, "spanSizeLookup");
                gridLayoutManager.setSpanSizeLookup(new C10KX(gridLayoutManager, spanSizeLookup, this));
                gridLayoutManager.getSpanSizeLookup().setSpanIndexCacheEnabled(true);
            }
            Map<Integer, C10KU<Item>> map = this.b.LJIIIIZZ;
            int size = map.size();
            ArrayList arrayList = new ArrayList();
            if (size > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    C10KU<Item> c10ku = map.get(Integer.valueOf(i));
                    Intrinsics.checkNotNull(c10ku);
                    if (c10ku.LIZLLL()) {
                        arrayList.add(Integer.valueOf(i));
                    }
                    if (i2 >= size) {
                        break;
                    } else {
                        i = i2;
                    }
                }
            }
            if (this.b.LIZLLL != null) {
                arrayList.add(-1);
            }
            if (this.b.LJ != null) {
                arrayList.add(-2);
            }
            if (this.b.LJFF != null) {
                arrayList.add(-3);
            }
            if (this.b.LJI != null) {
                arrayList.add(-4);
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup2 = gridLayoutManager.getSpanSizeLookup();
            if (spanSizeLookup2 != null) {
                C10KX c10kx = (C10KX) spanSizeLookup2;
                c10kx.LIZLLL.clear();
                c10kx.LIZLLL.addAll(arrayList);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ies.fluent.adapter.FluentSpanSizeLookup<Item of com.bytedance.ies.fluent.adapter.FluentBaseAdapter>");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, Y.ASListenerS15S0200000_46, androidx.recyclerview.widget.RecyclerView$OnScrollListener] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, Y.ASListenerS15S0200000_46, androidx.recyclerview.widget.RecyclerView$OnScrollListener] */
    public final void LLLLJI(Function1<? super List<? extends Item>, Pair<Integer, Integer>> strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        RecyclerView recyclerView = this.e;
        int itemCount = getItemCount();
        Pair<Integer, Integer> pairInvoke = strategy.invoke(getItems());
        if (recyclerView != 0 && itemCount > 0 && pairInvoke.getFirst().intValue() < itemCount && pairInvoke.getFirst().intValue() > 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? aSListenerS15S0200000_46 = new ASListenerS15S0200000_46(this, objectRef, 4);
                objectRef.element = aSListenerS15S0200000_46;
                recyclerView.addOnScrollListener(aSListenerS15S0200000_46);
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(pairInvoke.getFirst().intValue(), pairInvoke.getSecond().intValue());
                return;
            }
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                ?? aSListenerS15S0200000_462 = new ASListenerS15S0200000_46(this, objectRef2, 4);
                objectRef2.element = aSListenerS15S0200000_462;
                recyclerView.addOnScrollListener(aSListenerS15S0200000_462);
                ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(pairInvoke.getFirst().intValue(), pairInvoke.getSecond().intValue());
                return;
            }
            LLLLL();
            return;
        }
        LLLLL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1AG1<Item> c1ag1 = this.b;
        List<Item> items = getItems();
        c1ag1.getClass();
        Intrinsics.checkNotNullParameter(items, "items");
        int adapterPosition = holder.getAdapterPosition();
        int itemViewType = holder.getItemViewType();
        C10KU<Item> c10kuLIZJ = c1ag1.LIZJ(itemViewType);
        if (c10kuLIZJ != null) {
            c10kuLIZJ.LJII(holder);
            if (!c1ag1.LJIIJ) {
                if (itemViewType == -3) {
                    c1ag1.LIZLLL(1, "prepend", items);
                    return;
                }
                if (itemViewType == -4) {
                    c1ag1.LIZLLL(adapterPosition - 1, "append", items);
                    return;
                }
                if (itemViewType == -1 || itemViewType == -2 || itemViewType == -4 || !c1ag1.LJIIJJI.contains(Integer.valueOf(adapterPosition))) {
                    return;
                }
                c1ag1.LJIIJJI.remove(Integer.valueOf(adapterPosition));
                c1ag1.LIZLLL(adapterPosition, "attached", items);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for ");
        sb.append(holder);
        sb.append(" for item at position = ");
        sb.append(adapterPosition);
        sb.append(" for viewType = ");
        sb.append(itemViewType);
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.b.LJ(getItems(), i, holder, C1AG1.LJIILL);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView recyclerView = this.e;
        if (recyclerView != null && !this.g) {
            Intrinsics.checkNotNull(recyclerView);
            LLLLIL(recyclerView);
        }
        C1AG1<Item> c1ag1 = this.b;
        c1ag1.getClass();
        C10KU<Item> c10kuLIZJ = c1ag1.LIZJ(i);
        if (c10kuLIZJ != null) {
            RecyclerView.ViewHolder viewHolderLIZJ = c10kuLIZJ.LIZJ(parent, c1ag1.LIZJ, i);
            c1ag1.LIZ.getClass();
            return viewHolderLIZJ;
        }
        throw new NullPointerException(Intrinsics.stringPlus("No FluentHolderProvider added for ViewType ", Integer.valueOf(i)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.b.LJ(getItems(), i, holder, payloads);
    }

    public C1AG2(C10F1<Item> viewHolderRegistry, C2180481AFf<Item, ?, ?> fluentManager, C1AG1<Item> holderManager) {
        Intrinsics.checkNotNullParameter(viewHolderRegistry, "viewHolderRegistry");
        Intrinsics.checkNotNullParameter(fluentManager, "fluentManager");
        Intrinsics.checkNotNullParameter(holderManager, "holderManager");
        this.a = fluentManager;
        this.b = holderManager;
        viewHolderRegistry.getClass();
        this.c = null;
        this.d = holderManager.LIZIZ;
        this.f = true;
        final C1AG5 c1ag5 = (C1AG5) this;
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.1AGA
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                c1ag5.notifyItemRangeChanged(i2, i3);
            }
        });
        Disposable disposableSubscribe = fluentManager.LIZLLL.LIZ.map(new AFunctionS238S0000000_38(2)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(c1ag5, 139), new AConsumerS195S0000000_46(2));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "fluentManager.status\n   …atus\", it)\n            })");
        C2180611AFs.LIZ(disposableSubscribe, fluentManager);
        Disposable disposableSubscribe2 = fluentManager.LJIIJJI.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(c1ag5, 140), new AConsumerS195S0000000_46(2));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "fluentManager.lockReques…quest\", it)\n            }");
        C2180611AFs.LIZ(disposableSubscribe2, fluentManager);
        if (viewHolderRegistry.LIZJ && holderManager.LJFF != null) {
            registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.1AGC
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i, int i2) {
                    Integer numValueOf;
                    int orientation;
                    int left;
                    C1AG2<Object> c1ag2 = c1ag5;
                    RecyclerView recyclerView = c1ag2.e;
                    Integer numValueOf2 = null;
                    if (i == 1 && i2 > 0 && i2 != c1ag2.getItems().size() && recyclerView != null && recyclerView.getChildCount() > 1) {
                        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(0));
                        if (childViewHolder != null && (numValueOf = Integer.valueOf(childViewHolder.getAdapterPosition())) != null && numValueOf.intValue() < 1) {
                            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                            boolean z = layoutManager instanceof LinearLayoutManager;
                            if (z) {
                                orientation = ((LinearLayoutManager) layoutManager).getOrientation();
                            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                                orientation = ((StaggeredGridLayoutManager) layoutManager).getOrientation();
                            } else {
                                return;
                            }
                            if (orientation != 0) {
                                if (orientation != 1) {
                                    return;
                                }
                                if (recyclerView.getChildCount() == 1) {
                                    left = recyclerView.getChildAt(0).getBottom();
                                } else {
                                    left = recyclerView.getChildAt(1).getTop();
                                }
                            } else if (recyclerView.getChildCount() == 1) {
                                left = recyclerView.getChildAt(0).getRight();
                            } else {
                                left = recyclerView.getChildAt(1).getLeft();
                            }
                            int i3 = i + i2;
                            if (z) {
                                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i3, left);
                                return;
                            } else {
                                if (layoutManager instanceof StaggeredGridLayoutManager) {
                                    ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(i3, left);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fixPrepend -- return, start: ");
                    sb.append(i);
                    sb.append(", count: ");
                    sb.append(i2);
                    sb.append(", recyclerView: ");
                    sb.append(recyclerView);
                    sb.append(", count: ");
                    if (recyclerView != null) {
                        numValueOf2 = Integer.valueOf(recyclerView.getChildCount());
                    }
                    sb.append(numValueOf2);
                    StringBuilderCache.release(sb);
                }
            });
        }
        if (viewHolderRegistry.LIZIZ && holderManager.LJI != null) {
            Disposable disposableSubscribe3 = fluentManager.LIZ().filter(new Predicate() { // from class: X.1AGF
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it instanceof C10FN;
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(c1ag5, 138), new AConsumerS195S0000000_46(2));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "fluentManager.refresh2\n …ppend\", it)\n            }");
            C2180611AFs.LIZ(disposableSubscribe3, fluentManager);
        }
        Function1<? super List<? extends Item>, Pair<Integer, Integer>> function1 = this.c;
        if (function1 != null) {
            Intrinsics.checkNotNull(function1);
            holderManager.LJIIJ = true;
            Disposable disposableSubscribe4 = fluentManager.LIZ().filter(new Predicate() { // from class: X.1AG9
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object it) {
                    C1AG2 this$0 = c1ag5;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it instanceof C10FM) {
                        this$0.b.LJIIJ = true;
                    }
                    return it instanceof C10FN;
                }
            }).observeOn(C1234830i86.LIZ).subscribe(new AConsumerS290S0200000_46(c1ag5, function1, 4), new AConsumerS290S0200000_46(c1ag5, function1, 5));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "fluentManager.refresh2\n … throwable)\n            }");
            C2180611AFs.LIZ(disposableSubscribe4, fluentManager);
        }
    }
}
