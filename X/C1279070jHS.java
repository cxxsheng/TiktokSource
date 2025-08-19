package X;

import android.util.SparseArray;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.0jHS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279070jHS implements Iterator<Object>, KMappedMarker {
    public int a;
    public final /* synthetic */ SparseArray<Object> b;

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
        SparseArray<Object> sparseArray = this.b;
        int i = this.a;
        this.a = i + 1;
        return sparseArray.valueAt(i);
    }

    public C1279070jHS(SparseArray<Object> sparseArray) {
        this.b = sparseArray;
    }
}
