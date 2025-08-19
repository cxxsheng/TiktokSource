package X;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* renamed from: X.0FLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392860FLt<T> implements ListIterator<T>, KMutableListIterator {
    public final SnapshotStateList<T> a;
    public int b;
    public int c = -1;
    public int d;

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.b >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.b + 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        if (this.b < this.a.size() - 1) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        if (this.a.LIZLLL() == this.d) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        LIZ();
        int i = this.b + 1;
        this.c = i;
        C392870FLu.LIZ(i, this.a.size());
        T t2 = this.a.get(i);
        this.b = i;
        return t2;
    }

    @Override // java.util.ListIterator
    public final T previous() {
        LIZ();
        C392870FLu.LIZ(this.b, this.a.size());
        int i = this.b;
        this.c = i;
        this.b--;
        return this.a.get(i);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        LIZ();
        this.a.remove(this.b);
        this.b--;
        this.c = -1;
        this.d = this.a.LIZLLL();
    }

    @Override // java.util.ListIterator
    public final void add(T t2) {
        LIZ();
        this.a.add(this.b + 1, t2);
        this.c = -1;
        this.b++;
        this.d = this.a.LIZLLL();
    }

    @Override // java.util.ListIterator
    public final void set(T t2) {
        LIZ();
        int i = this.c;
        if (i >= 0) {
            this.a.set(i, t2);
            this.d = this.a.LIZLLL();
        } else {
            "Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()".toString();
            throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
        }
    }

    public C392860FLt(SnapshotStateList<T> snapshotStateList, int i) {
        this.a = snapshotStateList;
        this.b = i - 1;
        this.d = snapshotStateList.LIZLLL();
    }
}
