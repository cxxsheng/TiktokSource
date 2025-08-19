package X;

import java.util.ListIterator;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0FR0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FR0<T> implements ListIterator<T>, KMutableListIterator {
    public final /* synthetic */ Ref.IntRef a;
    public final /* synthetic */ C394210FQy<T> b;

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.a.element + 1;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.a.element;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        if (this.a.element < this.b.d - 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.a.element >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        "Cannot modify a state list through an iterator".toString();
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        int i = this.a.element + 1;
        C392870FLu.LIZ(i, this.b.d);
        this.a.element = i;
        return this.b.get(i);
    }

    @Override // java.util.ListIterator
    public final T previous() {
        int i = this.a.element;
        C392870FLu.LIZ(i, this.b.d);
        this.a.element = i - 1;
        return this.b.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        "Cannot modify a state list through an iterator".toString();
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        "Cannot modify a state list through an iterator".toString();
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    public C0FR0(Ref.IntRef intRef, C394210FQy<T> c394210FQy) {
        this.a = intRef;
        this.b = c394210FQy;
    }
}
