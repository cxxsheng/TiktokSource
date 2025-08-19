package X;

import java.util.Iterator;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fd6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315211Fd6<E> extends AbstractMutableSet<E> {
    public final C2316701FfV<E, Boolean> a;

    public C2315211Fd6() {
        this(false);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // kotlin.collections.AbstractMutableSet
    public final int getSize() {
        return this.a.keySet().size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.a.keySet().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        return this.a.keySet().iterator();
    }

    public C2315211Fd6(boolean z) {
        this.a = new C2316701FfV<>(z);
    }

    @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E e) {
        C2316701FfV<E, Boolean> c2316701FfV = this.a;
        Boolean bool = Boolean.TRUE;
        return Intrinsics.areEqual(c2316701FfV.put(e, bool), bool);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.keySet().contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return Intrinsics.areEqual(this.a.remove(obj), Boolean.TRUE);
    }
}
