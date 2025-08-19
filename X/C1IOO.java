package X;

import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: X.1IOO, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOO implements Iterable<Object>, KMappedMarker {
    public final C1IOS a;
    public final C1GVF b;
    public final Iterable<Object> c = CollectionsKt__CollectionsKt.emptyList();

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return new C1IOP(this.a, this.b);
    }

    public C1IOO(C1IOS c1ios, C1GVF c1gvf) {
        this.a = c1ios;
        this.b = c1gvf;
    }
}
