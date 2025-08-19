package X;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1886, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class AnonymousClass1886<K, V, T> implements Iterator<T>, KMappedMarker {
    public Object[] a = C212583181a.LJ.LIZLLL;
    public int b;
    public int c;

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

    public final void LIZ(int i, int i2, Object[] objArr) {
        this.a = objArr;
        this.b = i;
        this.c = i2;
    }
}
