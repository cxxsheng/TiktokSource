package X;

import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* renamed from: X.0FLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392850FLs<T> implements ListIterator<T>, KMutableListIterator {
    public final List<T> a;
    public int b;

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.b > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        if (this.b < this.a.size()) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        List<T> list = this.a;
        int i = this.b;
        this.b = i + 1;
        return list.get(i);
    }

    @Override // java.util.ListIterator
    public final T previous() {
        int i = this.b - 1;
        this.b = i;
        return this.a.get(i);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.b - 1;
        this.b = i;
        this.a.remove(i);
    }

    @Override // java.util.ListIterator
    public final void set(T t2) {
        this.a.set(this.b, t2);
    }

    @Override // java.util.ListIterator
    public final void add(T t2) {
        this.a.add(this.b, t2);
        this.b++;
    }

    public C392850FLs(List<T> list, int i) {
        this.a = list;
        this.b = i;
    }
}
