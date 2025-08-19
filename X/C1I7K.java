package X;

import com.google.common.collect.MapMaker;
import java.lang.ref.ReferenceQueue;

/* renamed from: X.1I7K, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I7K<K> extends C1I7G<K, MapMaker.Dummy, C1I7K<K>> {
    @Override // X.C1I7O
    public final Object getValue() {
        return MapMaker.Dummy.VALUE;
    }

    public C1I7K(ReferenceQueue<K> referenceQueue, K k, int i, C1I7K<K> c1i7k) {
        super(referenceQueue, k, i, c1i7k);
    }
}
