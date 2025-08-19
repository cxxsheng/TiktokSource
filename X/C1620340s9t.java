package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620340s9t implements InterfaceC1620360s9v {
    public final ConcurrentHashMap<String, C1620390s9y> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C1J8I> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C1620480sA7> LIZJ = new ConcurrentHashMap<>();
    public InterfaceC1620620sAL LIZLLL;

    @Override // X.InterfaceC1620360s9v
    public final Iterator<C1620390s9y> LIZ() {
        return this.LIZ.values().iterator();
    }

    @Override // X.InterfaceC1620360s9v
    public final Iterator<C1620480sA7> LJ() {
        return this.LIZJ.values().iterator();
    }

    @Override // X.InterfaceC1620360s9v
    public final Iterator<C1J8I> LJFF() {
        return this.LIZIZ.values().iterator();
    }

    @Override // X.InterfaceC1620360s9v
    public final void LIZJ(C1620330s9s listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    @Override // X.InterfaceC1620360s9v
    public final C1620460sA5<Object> LJI(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1620390s9y c1620390s9y = this.LIZ.get(name);
        if (c1620390s9y != null) {
            return c1620390s9y.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1620360s9v
    public final List<C1620000s9L> LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ConcurrentHashMap<String, C1J8I> concurrentHashMap = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, C1J8I>> it = concurrentHashMap.entrySet().iterator();
        if (!it.hasNext()) {
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
        it.next().getValue().getClass();
        throw null;
    }

    @Override // X.InterfaceC1620360s9v
    public final List<InterfaceC1620450sA4> LIZIZ(String name) {
        InterfaceC1620450sA4 interfaceC1620450sA4;
        Intrinsics.checkNotNullParameter(name, "name");
        ConcurrentHashMap<String, C1620480sA7> concurrentHashMap = this.LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, C1620480sA7> entry : concurrentHashMap.entrySet()) {
            if (entry.getValue().LIZ.LJFF().contains(name)) {
                interfaceC1620450sA4 = entry.getValue().LIZ;
            } else if (entry.getValue().LIZ.LIZ().contains(name)) {
                interfaceC1620450sA4 = entry.getValue().LIZ;
            }
            if (interfaceC1620450sA4 != null) {
                arrayList.add(interfaceC1620450sA4);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }
}
