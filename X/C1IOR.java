package X;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1IOR, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOR implements Iterable<Object>, KMappedMarker {
    public final C1IOS a;
    public final int b;
    public final int c;

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        ArrayList<C1GOJ> arrayList;
        int iLJI;
        C1GOJ c1goj;
        C1GVF c1gvf;
        C1IOS c1ios = this.a;
        if (c1ios.g == this.c) {
            int i = this.b;
            HashMap<C1GOJ, C1GVF> map = c1ios.i;
            if (map != null) {
                if (!c1ios.f) {
                    if (i >= 0 && i < c1ios.b && (iLJI = C2386821IOv.LJI((arrayList = c1ios.h), i, c1ios.b)) >= 0 && (c1goj = arrayList.get(iLJI)) != null && (c1gvf = map.get(c1goj)) != null) {
                        return new C1IOP(this.a, c1gvf);
                    }
                } else {
                    "use active SlotWriter to crate an anchor for location instead".toString();
                    C2386691IOi.LIZIZ("use active SlotWriter to crate an anchor for location instead");
                    throw null;
                }
            }
            C1IOS c1ios2 = this.a;
            int i2 = this.b;
            return new C1IOQ(i2 + 1, i2 + C2386821IOv.LIZJ(i2, c1ios2.a), c1ios2);
        }
        throw new ConcurrentModificationException();
    }

    public C1IOR(int i, int i2, C1IOS c1ios) {
        this.a = c1ios;
        this.b = i;
        this.c = i2;
    }
}
