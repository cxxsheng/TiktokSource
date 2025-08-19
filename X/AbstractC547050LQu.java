package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC547050LQu<DATA> implements InterfaceC546890LQe<DATA>, InterfaceC547080LQx<DATA> {
    public final List<DATA> a = new ArrayList();
    public final List<DATA> b = new ArrayList();
    public final List<DATA> c = new ArrayList();
    public final Map<C0GRD, List<DATA>> d = new LinkedHashMap();

    @Override // X.InterfaceC546890LQe
    public final List<DATA> ng() {
        return this.a;
    }

    @Override // X.InterfaceC546890LQe
    public final List<DATA> og() {
        return this.b;
    }

    @Override // X.InterfaceC546890LQe
    public final List<DATA> pg() {
        return this.c;
    }

    @Override // X.InterfaceC546890LQe
    public final DATA LIZJ(int i) {
        DATA data = (DATA) ((ArrayList) this.a).remove(i);
        Map<C0GRD, List<DATA>> map = this.d;
        C0GRD c0grdUs0 = us0(data);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object arrayList = linkedHashMap.get(c0grdUs0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(c0grdUs0, arrayList);
        }
        ((List) arrayList).remove(data);
        if (nz0(data)) {
            ((ArrayList) this.c).remove(data);
            return data;
        }
        ((ArrayList) this.b).remove(data);
        return data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC546890LQe
    public int mg(DATA data) {
        Iterator it = ((ArrayList) this.a).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(n71(it.next()), n71(data))) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC546890LQe
    public final boolean remove(DATA data) {
        boolean zRemove = ((ArrayList) this.a).remove(data);
        Map<C0GRD, List<DATA>> map = this.d;
        C0GRD c0grdUs0 = us0(data);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object arrayList = linkedHashMap.get(c0grdUs0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(c0grdUs0, arrayList);
        }
        ((List) arrayList).remove(data);
        if (nz0(data)) {
            ((ArrayList) this.c).remove(data);
            return zRemove;
        }
        ((ArrayList) this.b).remove(data);
        return zRemove;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC546890LQe
    public void add(int i, Object obj) {
        if (i >= 0) {
            ((ArrayList) this.a).add(i, obj);
        } else {
            ((ArrayList) this.a).add(obj);
        }
        Map<C0GRD, List<DATA>> map = this.d;
        C0GRD c0grdUs0 = us0(obj);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object arrayList = linkedHashMap.get(c0grdUs0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(c0grdUs0, arrayList);
        }
        ((List) arrayList).add(obj);
        if (nz0(obj)) {
            ((ArrayList) this.c).add(obj);
        } else {
            ((ArrayList) this.b).add(obj);
        }
    }
}
