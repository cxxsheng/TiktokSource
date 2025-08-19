package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1021160cZT<DATA> extends AbstractC1021180cZV {
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> a;
    public final List<Pair<Integer, DATA>> b;
    public final Map<Integer, DATA> c;

    public abstract void LLLLJI(RecyclerView.ViewHolder viewHolder, DATA data);

    public abstract RecyclerView.ViewHolder LLLLL(ViewGroup viewGroup);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return LLLLLIL(this.a.getItemCount() - 1) + 1;
    }

    public AbstractC1021160cZT(RecyclerView.Adapter<RecyclerView.ViewHolder> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
        this.b = new ArrayList();
        this.c = new LinkedHashMap();
        delegate.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver(this) { // from class: X.0cZU
            public final /* synthetic */ AbstractC1021160cZT<DATA> LIZ;

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.notifyDataSetChanged();
            }

            {
                this.LIZ = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                int iLLLLLIL = this.LIZ.LLLLLIL(i);
                this.LIZ.notifyItemRangeChanged(iLLLLLIL, this.LIZ.LLLLLIL(i + i2) - iLLLLLIL);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                int iLLLLLIL = this.LIZ.LLLLLIL(i);
                this.LIZ.notifyItemRangeChanged(iLLLLLIL, this.LIZ.LLLLLIL(i + i2) - iLLLLLIL, obj);
            }
        });
    }

    public final int LLLLLIL(int i) {
        List<Pair<Integer, DATA>> list = this.b;
        ArrayList arrayList = new ArrayList();
        for (Pair<Integer, DATA> pair : list) {
            if (pair.getFirst().intValue() < i) {
                arrayList.add(pair);
            }
        }
        return i + arrayList.size();
    }

    public final int LLLLLILLIL(int i) {
        Map<Integer, DATA> map = this.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Number) entry.getKey()).intValue() < i) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return i - linkedHashMap.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (((LinkedHashMap) this.c).keySet().contains(Integer.valueOf(i))) {
            return -2147483647;
        }
        return this.a.getItemViewType(LLLLLILLIL(i));
    }

    public final void LLLLLJIL(List<? extends Pair<Integer, ? extends DATA>> dividers) {
        Intrinsics.checkNotNullParameter(dividers, "dividers");
        ((ArrayList) this.b).clear();
        List<Pair<Integer, DATA>> list = this.b;
        ArrayList arrayList = new ArrayList();
        for (Pair<Integer, ? extends DATA> pair : dividers) {
            if (pair.getFirst().intValue() >= 0) {
                arrayList.add(pair);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hashSet.add(Integer.valueOf(((Number) ((Pair) next).getFirst()).intValue()))) {
                arrayList2.add(next);
            }
        }
        ((ArrayList) list).addAll(arrayList2);
        ArrayList arrayList3 = (ArrayList) this.b;
        if (arrayList3.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new Comparator() { // from class: X.02CA
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t2).getFirst(), (Integer) ((Pair) t3).getFirst());
                }
            });
        }
        ((LinkedHashMap) this.c).clear();
        Iterator it2 = ((ArrayList) this.b).iterator();
        while (it2.hasNext()) {
            Pair pair2 = (Pair) it2.next();
            this.c.put(Integer.valueOf(((Number) pair2.getFirst()).intValue() + this.c.size() + 1), pair2.getSecond());
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (-2147483647 == i) {
            return LLLLL(parent);
        }
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = this.a.onCreateViewHolder(parent, i);
        Intrinsics.checkNotNull(viewHolderOnCreateViewHolder);
        return viewHolderOnCreateViewHolder;
    }

    @Override // X.AbstractC1021180cZV
    public final int LLLLIL(int i, GridLayoutManager gridLayoutManager) {
        Intrinsics.checkNotNullParameter(gridLayoutManager, "gridLayoutManager");
        if (getItemViewType(i) == -2147483647) {
            return gridLayoutManager.getSpanCount();
        }
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
        if (adapter instanceof AbstractC1021180cZV) {
            return ((AbstractC1021180cZV) adapter).LLLLIL(LLLLLILLIL(i), gridLayoutManager);
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (getItemViewType(i) == -2147483647) {
            Object obj = ((LinkedHashMap) this.c).get(Integer.valueOf(i));
            Intrinsics.checkNotNull(obj);
            LLLLJI(holder, obj);
            return;
        }
        this.a.onBindViewHolder(holder, LLLLLILLIL(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (getItemViewType(i) == -2147483647) {
            onBindViewHolder(holder, i);
        } else {
            this.a.onBindViewHolder(holder, LLLLLILLIL(i), payloads);
        }
    }
}
