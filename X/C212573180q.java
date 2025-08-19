package X;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.180q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212573180q<T> implements Iterator<T>, KMutableIterator {
    public int a;
    public int b = -1;
    public final /* synthetic */ C212575180s<T> c;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.c.c) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        int i;
        C212575180s<T> c212575180s = this.c;
        T[] tArr = c212575180s.b;
        if (tArr != null && (i = this.a) < c212575180s.c) {
            this.b = i;
            this.a = i + 1;
            return tArr[i];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.b;
        if (i >= 0) {
            this.c.LIZ(i);
            this.a = this.b;
            this.b = -1;
            return;
        }
        throw new IllegalStateException();
    }

    public C212573180q(C212575180s<T> c212575180s) {
        this.c = c212575180s;
    }
}
