package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.list;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UserTabList<T> extends ArrayList<T> {
    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i) {
        return (T) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t2) {
        if (contains(t2)) {
            return false;
        }
        return super.add(t2);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList arrayList = new ArrayList();
        for (T t2 : elements) {
            if (!contains(t2)) {
                arrayList.add(t2);
            }
        }
        if (!arrayList.isEmpty()) {
            return super.addAll(arrayList);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i, T t2) {
        if (contains(t2)) {
            return;
        }
        super.add(i, t2);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends T> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList arrayList = new ArrayList();
        for (T t2 : elements) {
            if (!contains(t2)) {
                arrayList.add(t2);
            }
        }
        if (!arrayList.isEmpty()) {
            return super.addAll(i, arrayList);
        }
        return false;
    }
}
