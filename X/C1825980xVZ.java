package X;

import android.util.LongSparseArray;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0xVZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825980xVZ implements Iterator<Object>, KMappedMarker {
    public int a;
    public final /* synthetic */ LongSparseArray<Object> b;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b.size()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        LongSparseArray<Object> longSparseArray = this.b;
        int i = this.a;
        this.a = i + 1;
        return longSparseArray.valueAt(i);
    }

    public C1825980xVZ(LongSparseArray<Object> longSparseArray) {
        this.b = longSparseArray;
    }
}
