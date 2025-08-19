package X;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D1I, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D1I extends DiffUtil.Callback implements ListUpdateCallback {
    public final List<Object> a;
    public final List<Object> b;
    public final InterfaceC789210Uqq c;
    public final C1D1J d;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        List<Object> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        List<Object> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return areContentsTheSame(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i, int i2) {
        this.d.notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i, int i2) {
        this.d.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i, int i2) {
        if (i2 == 1) {
            this.d.notifyItemRemoved(i);
        } else {
            this.d.notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        Object orNull;
        List<Object> list = this.b;
        Object orNull2 = null;
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            orNull = null;
        }
        List<Object> list2 = this.a;
        if (list2 != null) {
            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list2, i2);
        }
        if (orNull == null || orNull2 == null) {
            return false;
        }
        C1D1U c1d1uLIZIZ = this.c.LIZIZ(orNull);
        if (!Intrinsics.areEqual(c1d1uLIZIZ.type(), this.c.LIZIZ(orNull2).type())) {
            return false;
        }
        return c1d1uLIZIZ.LIZLLL(orNull, orNull2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i, int i2, Object obj) {
        if (i2 == 1) {
            this.d.notifyItemChanged(i);
        } else {
            this.d.notifyDataSetChanged();
        }
    }

    public C1D1I(List<? extends Object> list, List<? extends Object> list2, InterfaceC789210Uqq factory, C1D1J adapter) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = list;
        this.b = list2;
        this.c = factory;
        this.d = adapter;
    }
}
