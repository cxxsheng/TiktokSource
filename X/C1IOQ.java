package X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1IOQ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOQ implements Iterator<Object>, KMappedMarker {
    public final C1IOS a;
    public final int b;
    public int c;
    public final int d;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c < this.b) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1IOS c1ios = this.a;
        if (c1ios.g == this.d) {
            int i = this.c;
            this.c = C2386821IOv.LIZJ(i, c1ios.a) + i;
            return new C1IOR(i, this.d, this.a);
        }
        throw new ConcurrentModificationException();
    }

    public C1IOQ(int i, int i2, C1IOS c1ios) {
        this.a = c1ios;
        this.b = i2;
        this.c = i;
        this.d = c1ios.g;
        if (!c1ios.f) {
        } else {
            throw new ConcurrentModificationException();
        }
    }
}
