package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1IOP, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOP implements Iterator<Object>, KMappedMarker {
    public final C1IOS a;
    public final C1GVF b;
    public final int c;
    public int d;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        ArrayList<Object> arrayList = this.b.LIZIZ;
        if (arrayList == null || this.d >= arrayList.size()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj;
        ArrayList<Object> arrayList = this.b.LIZIZ;
        if (arrayList != null) {
            int i = this.d;
            this.d = i + 1;
            obj = arrayList.get(i);
        } else {
            obj = null;
        }
        if (obj instanceof C1GOJ) {
            return new C1IOR(((C1GOJ) obj).LIZ, this.c, this.a);
        }
        if (obj instanceof C1GVF) {
            return new C1IOO(this.a, (C1GVF) obj);
        }
        C2386691IOi.LIZIZ("Unexpected group information structure");
        throw null;
    }

    public C1IOP(C1IOS c1ios, C1GVF c1gvf) {
        this.a = c1ios;
        this.b = c1gvf;
        this.c = c1ios.g;
    }
}
