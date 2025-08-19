package X;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1IOT, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOT implements Iterator<Object>, KMappedMarker {
    public int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ C2386701IOj c;

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            C2386701IOj c2386701IOj = this.c;
            Object[] objArr = c2386701IOj.LIZJ;
            int i = this.a;
            this.a = i + 1;
            return objArr[c2386701IOj.LJFF(i)];
        }
        return null;
    }

    public C1IOT(int i, int i2, C2386701IOj c2386701IOj) {
        this.b = i2;
        this.c = c2386701IOj;
        this.a = i;
    }
}
