package X;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0FB1, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FB1 implements Iterator<C0FB7>, KMappedMarker {
    public final Iterator<C0FB7> a;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final C0FB7 next() {
        return this.a.next();
    }

    public C0FB1(C390040FAx c390040FAx) {
        this.a = c390040FAx.j.iterator();
    }
}
