package X;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20209813vh<T, V extends RecyclerView.ViewHolder> extends C14CV<V> {
    public List<? extends Object> b;

    public abstract boolean LLLLIL(T t2, T t3);

    public abstract boolean LLLLJI();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends Object> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Object orNull;
        List<? extends Object> list = this.b;
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            orNull = null;
        }
        if (orNull instanceof C20210013vj) {
            return -1;
        }
        return 0;
    }

    public final void LLLLL(List<? extends Object> newCards) {
        Intrinsics.checkNotNullParameter(newCards, "newCards");
        final List<? extends Object> listEmptyList = this.b;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(newCards);
        if (LLLLJI() && (!arrayList.isEmpty())) {
            arrayList.add(new Object() { // from class: X.13vj
            });
        }
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.13vi
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return arrayList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return listEmptyList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                if (orNull != null && orNull2 != null) {
                    if (!(orNull instanceof C20210013vj) && !(orNull2 instanceof C20210013vj)) {
                        return this.LLLLIL(orNull, orNull2);
                    }
                    return Intrinsics.areEqual(orNull, orNull2);
                }
                return Intrinsics.areEqual(orNull, orNull2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.b = CollectionsKt___CollectionsKt.toList(arrayList);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }
}
