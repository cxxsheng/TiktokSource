package X;

import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0FJp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392300FJp implements ListIterator<C0FK7>, KMappedMarker {
    public int a;
    public final int b;
    public final int c;
    public final /* synthetic */ C392280FJn d;

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(C0FK7 c0fk7) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(C0FK7 c0fk7) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.a - this.b;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return (this.a - this.b) - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.c) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.a > this.b) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        Object[] objArr = this.d.a;
        int i = this.a;
        this.a = i + 1;
        Object obj = objArr[i];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ListIterator
    public final C0FK7 previous() {
        Object[] objArr = this.d.a;
        int i = this.a - 1;
        this.a = i;
        C373040Ed9 c373040Ed9 = objArr[i];
        Intrinsics.checkNotNull(c373040Ed9, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return c373040Ed9;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C392300FJp(C392280FJn c392280FJn, int i, int i2) {
        int i3;
        i = (i2 & 1) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            i3 = c392280FJn.d;
        } else {
            i3 = 0;
        }
        this(c392280FJn, i, 0, i3);
    }

    public C392300FJp(C392280FJn c392280FJn, int i, int i2, int i3) {
        this.d = c392280FJn;
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
