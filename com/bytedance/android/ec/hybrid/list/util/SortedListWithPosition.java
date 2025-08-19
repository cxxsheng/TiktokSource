package com.bytedance.android.ec.hybrid.list.util;

import Y.AComparatorS56S0000000_2;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SortedListWithPosition extends ArrayList<BaseViewHolder> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(BaseViewHolder baseViewHolder) {
        return super.contains((Object) baseViewHolder);
    }

    public /* bridge */ int indexOf(BaseViewHolder baseViewHolder) {
        return super.indexOf((Object) baseViewHolder);
    }

    public /* bridge */ int lastIndexOf(BaseViewHolder baseViewHolder) {
        return super.lastIndexOf((Object) baseViewHolder);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ BaseViewHolder remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ BaseViewHolder removeAt(int i) {
        return remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof BaseViewHolder)) {
            return false;
        }
        return contains((BaseViewHolder) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof BaseViewHolder)) {
            return -1;
        }
        return indexOf((BaseViewHolder) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof BaseViewHolder)) {
            return -1;
        }
        return lastIndexOf((BaseViewHolder) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof BaseViewHolder)) {
            return false;
        }
        return remove((BaseViewHolder) obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends BaseViewHolder> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        boolean zAddAll = super.addAll(c);
        if (size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(this, new AComparatorS56S0000000_2(1));
        }
        return zAddAll;
    }

    public boolean remove(BaseViewHolder element) {
        Intrinsics.checkNotNullParameter(element, "element");
        boolean zRemove = super.remove((Object) element);
        if (size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(this, new AComparatorS56S0000000_2(2));
        }
        return zRemove;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(BaseViewHolder element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (super.contains((Object) element)) {
            return false;
        }
        boolean zAdd = super.add((SortedListWithPosition) element);
        if (size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(this, new AComparatorS56S0000000_2(0));
        }
        return zAdd;
    }
}
