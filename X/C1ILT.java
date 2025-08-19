package X;

import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* renamed from: X.1ILT, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ILT implements Map.Entry<Object, Object>, KMutableMap.Entry {
    public final Object a;
    public Object b;
    public final /* synthetic */ C1ILR<Object, Object> c;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    public C1ILT(C1ILR<Object, Object> c1ilr) {
        this.c = c1ilr;
        Map.Entry<? extends Object, ? extends Object> entry = c1ilr.d;
        Intrinsics.checkNotNull(entry);
        this.a = entry.getKey();
        Map.Entry<? extends Object, ? extends Object> entry2 = c1ilr.d;
        Intrinsics.checkNotNull(entry2);
        this.b = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C1ILR<Object, Object> c1ilr = this.c;
        if (c1ilr.a.LIZ().LIZLLL == c1ilr.c) {
            Object obj2 = this.b;
            c1ilr.a.put(this.a, obj);
            this.b = obj;
            return obj2;
        }
        throw new ConcurrentModificationException();
    }
}
