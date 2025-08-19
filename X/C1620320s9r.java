package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620320s9r {
    public final InterfaceC1620360s9v LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Boolean> LIZJ;
    public final Map<String, C1594080rTX> LIZLLL;
    public final Set<String> LJ;
    public InterfaceC1620430sA2 LJFF;
    public long LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public final C1620330s9s LJIIIZ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0s9s] */
    public C1620320s9r(C1620340s9t repoManager) {
        Intrinsics.checkNotNullParameter(repoManager, "repoManager");
        this.LIZ = repoManager;
        this.LIZIZ = new ConcurrentHashMap();
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = new ConcurrentHashMap();
        this.LJ = new LinkedHashSet();
        this.LJIIIZ = new InterfaceC1620620sAL() { // from class: X.0s9s
            @Override // X.InterfaceC1620620sAL
            public final void LIZ(List<C1620460sA5<Object>> factorList) {
                Intrinsics.checkNotNullParameter(factorList, "factorList");
                C1620320s9r c1620320s9r = this.LIZ;
                if (!c1620320s9r.LJIIIIZZ) {
                    Iterator<T> it = factorList.iterator();
                    while (it.hasNext()) {
                        C1620460sA5 c1620460sA5 = (C1620460sA5) it.next();
                        ((ConcurrentHashMap) c1620320s9r.LIZIZ).put(c1620460sA5.LIZ, c1620460sA5.LIZIZ);
                    }
                    return;
                }
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                C1620320s9r c1620320s9r2 = this.LIZ;
                Iterator<T> it2 = factorList.iterator();
                while (it2.hasNext()) {
                    C1620460sA5<? extends Object> c1620460sA52 = (C1620460sA5) it2.next();
                    if (!(!((ConcurrentHashMap) c1620320s9r2.LIZIZ).containsKey(c1620460sA52.LIZ))) {
                        map.put(c1620460sA52.LIZ, c1620460sA52);
                    } else {
                        ((ConcurrentHashMap) c1620320s9r2.LIZIZ).put(c1620460sA52.LIZ, c1620460sA52.LIZIZ);
                    }
                    List<C1620000s9L> listLIZLLL = c1620320s9r2.LIZ.LIZLLL(c1620460sA52.LIZ);
                    List<InterfaceC1620450sA4> listLIZ = c1620320s9r2.LIZ(c1620460sA52, listLIZLLL);
                    for (C1620000s9L c1620000s9L : listLIZLLL) {
                        map2.put(c1620000s9L.LIZIZ(), c1620000s9L);
                    }
                    Iterator it3 = ((ArrayList) listLIZ).iterator();
                    while (it3.hasNext()) {
                        InterfaceC1620450sA4 interfaceC1620450sA4 = (InterfaceC1620450sA4) it3.next();
                        map3.put(interfaceC1620450sA4.LIZLLL(), interfaceC1620450sA4);
                    }
                }
                C1620320s9r c1620320s9r3 = this.LIZ;
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    C1620420sA1 c1620420sA1LIZIZ = c1620320s9r3.LIZIZ((C1620460sA5) entry.getValue(), ((C1620460sA5) entry.getValue()).LIZIZ);
                    if (c1620420sA1LIZIZ != null) {
                        arrayList.add(c1620420sA1LIZIZ);
                    }
                }
                C1620320s9r c1620320s9r4 = this.LIZ;
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = map2.entrySet().iterator();
                while (it4.hasNext()) {
                    C1620470sA6 c1620470sA6LIZLLL = c1620320s9r4.LIZLLL((C1620000s9L) ((Map.Entry) it4.next()).getValue());
                    if (c1620470sA6LIZLLL != null) {
                        arrayList2.add(c1620470sA6LIZLLL);
                    }
                }
                List<C1620470sA6> list = CollectionsKt___CollectionsKt.toList(arrayList2);
                C1620320s9r c1620320s9r5 = this.LIZ;
                ArrayList arrayList3 = new ArrayList();
                Iterator it5 = map3.entrySet().iterator();
                while (it5.hasNext()) {
                    C1620370s9w c1620370s9wLJ = c1620320s9r5.LJ((InterfaceC1620450sA4) ((Map.Entry) it5.next()).getValue());
                    if (c1620370s9wLJ != null) {
                        arrayList3.add(c1620370s9wLJ);
                    }
                }
                List<C1620370s9w> list2 = CollectionsKt___CollectionsKt.toList(arrayList3);
                InterfaceC1620430sA2 interfaceC1620430sA2 = this.LIZ.LJFF;
                if (interfaceC1620430sA2 != null) {
                    Iterator it6 = arrayList.iterator();
                    while (it6.hasNext()) {
                        C1620420sA1 c1620420sA1 = (C1620420sA1) it6.next();
                        C1620030s9O.LIZJ(c1620420sA1.LIZ, c1620420sA1.LIZIZ, c1620420sA1.LIZJ);
                        interfaceC1620430sA2.LIZIZ(c1620420sA1.LIZ, c1620420sA1.LIZIZ, c1620420sA1.LIZJ);
                    }
                    for (C1620470sA6 c1620470sA6 : list) {
                        C1620030s9O.LIZLLL(c1620470sA6.LIZ, c1620470sA6.LIZIZ, c1620470sA6.LIZJ);
                        interfaceC1620430sA2.LIZJ(c1620470sA6.LIZ);
                    }
                    for (C1620370s9w c1620370s9w : list2) {
                        C1620030s9O.LJ(c1620370s9w.LIZ, c1620370s9w.LIZIZ, c1620370s9w.LIZJ, c1620370s9w.LIZLLL);
                        interfaceC1620430sA2.LIZ(c1620370s9w.LIZ, c1620370s9w.LIZJ, c1620370s9w.LIZLLL);
                    }
                }
            }
        };
    }

    public final C1620470sA6 LIZLLL(C1620000s9L c1620000s9L) {
        Boolean bool = (Boolean) ((ConcurrentHashMap) this.LIZJ).get(c1620000s9L.LIZIZ());
        if (bool == null) {
            return null;
        }
        boolean zBooleanValue = bool.booleanValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object name : c1620000s9L.LIZJ()) {
            Intrinsics.checkNotNullParameter(name, "name");
            Object obj = ((ConcurrentHashMap) this.LIZIZ).get(name);
            if (obj != null) {
                linkedHashMap.put(name, obj);
            }
        }
        boolean zLIZ = C1619960s9H.LIZ(c1620000s9L, linkedHashMap);
        if (zBooleanValue == zLIZ) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(zLIZ);
        ((ConcurrentHashMap) this.LIZJ).put(c1620000s9L.LIZIZ(), boolValueOf);
        return new C1620470sA6(c1620000s9L, zBooleanValue, zLIZ);
    }

    public final C1620370s9w LJ(InterfaceC1620450sA4 interfaceC1620450sA4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1594080rTX c1594080rTX = (C1594080rTX) ((ConcurrentHashMap) this.LIZLLL).get(interfaceC1620450sA4.LIZLLL());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object name : interfaceC1620450sA4.LJFF()) {
            Intrinsics.checkNotNullParameter(name, "name");
            Object obj = ((ConcurrentHashMap) this.LIZIZ).get(name);
            if (obj != null) {
                linkedHashMap.put(name, obj);
            }
        }
        for (Object name2 : interfaceC1620450sA4.LIZ()) {
            Intrinsics.checkNotNullParameter(name2, "name");
            Boolean bool = (Boolean) ((ConcurrentHashMap) this.LIZJ).get(name2);
            if (bool != null) {
                linkedHashMap.put(name2, Boolean.valueOf(bool.booleanValue()));
            }
        }
        C1594080rTX c1594080rTXLIZIZ = C1620020s9N.LIZIZ(interfaceC1620450sA4, linkedHashMap);
        this.LJI++;
        this.LJII += System.currentTimeMillis() - jCurrentTimeMillis;
        if (c1594080rTX != null && Intrinsics.areEqual(c1594080rTX.LIZJ(), c1594080rTXLIZIZ.LIZJ())) {
            return null;
        }
        ((ConcurrentHashMap) this.LIZLLL).put(interfaceC1620450sA4.LIZLLL(), c1594080rTXLIZIZ);
        return new C1620370s9w(interfaceC1620450sA4, c1594080rTX, c1594080rTXLIZIZ, linkedHashMap);
    }

    public final C1620420sA1 LIZIZ(C1620460sA5<Object> c1620460sA5, Object obj) {
        Object obj2 = ((ConcurrentHashMap) this.LIZIZ).get(c1620460sA5.LIZ);
        if (obj2 == null || Intrinsics.areEqual(obj2, obj)) {
            return null;
        }
        ((ConcurrentHashMap) this.LIZIZ).put(c1620460sA5.LIZ, obj);
        return new C1620420sA1(c1620460sA5, obj2, obj);
    }

    public final List<InterfaceC1620450sA4> LIZ(C1620460sA5<? extends Object> c1620460sA5, List<? extends C1620000s9L> list) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1620450sA4 interfaceC1620450sA4 : this.LIZ.LIZIZ(c1620460sA5.LIZ)) {
            if (interfaceC1620450sA4.LIZIZ()) {
                arrayList.add(interfaceC1620450sA4);
            }
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            for (InterfaceC1620450sA4 interfaceC1620450sA42 : this.LIZ.LIZIZ(((C1620000s9L) it.next()).LIZIZ())) {
                if (interfaceC1620450sA42.LIZIZ()) {
                    arrayList.add(interfaceC1620450sA42);
                }
            }
        }
        return arrayList;
    }

    public final void LIZJ(Object newState, String name) {
        C1620460sA5<Object> c1620460sA5LJI;
        C1620420sA1 c1620420sA1LIZIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (!this.LJ.contains(name) && (c1620460sA5LJI = this.LIZ.LJI(name)) != null && (c1620420sA1LIZIZ = LIZIZ(c1620460sA5LJI, newState)) != null) {
            List<C1620000s9L> listLIZLLL = this.LIZ.LIZLLL(c1620420sA1LIZIZ.LIZ.LIZ);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLIZLLL.iterator();
            while (it.hasNext()) {
                C1620470sA6 c1620470sA6LIZLLL = LIZLLL((C1620000s9L) it.next());
                if (c1620470sA6LIZLLL != null) {
                    arrayList.add(c1620470sA6LIZLLL);
                }
            }
            List<C1620470sA6> list = CollectionsKt___CollectionsKt.toList(arrayList);
            List<InterfaceC1620450sA4> listLIZ = LIZ(c1620420sA1LIZIZ.LIZ, listLIZLLL);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((ArrayList) listLIZ).iterator();
            while (it2.hasNext()) {
                C1620370s9w c1620370s9wLJ = LJ((InterfaceC1620450sA4) it2.next());
                if (c1620370s9wLJ != null) {
                    arrayList2.add(c1620370s9wLJ);
                }
            }
            List<C1620370s9w> list2 = CollectionsKt___CollectionsKt.toList(arrayList2);
            InterfaceC1620430sA2 interfaceC1620430sA2 = this.LJFF;
            if (interfaceC1620430sA2 != null) {
                C1620030s9O.LIZJ(c1620420sA1LIZIZ.LIZ, c1620420sA1LIZIZ.LIZIZ, c1620420sA1LIZIZ.LIZJ);
                interfaceC1620430sA2.LIZIZ(c1620420sA1LIZIZ.LIZ, c1620420sA1LIZIZ.LIZIZ, c1620420sA1LIZIZ.LIZJ);
                for (C1620470sA6 c1620470sA6 : list) {
                    C1620030s9O.LIZLLL(c1620470sA6.LIZ, c1620470sA6.LIZIZ, c1620470sA6.LIZJ);
                    interfaceC1620430sA2.LIZJ(c1620470sA6.LIZ);
                }
                for (C1620370s9w c1620370s9w : list2) {
                    C1620030s9O.LJ(c1620370s9w.LIZ, c1620370s9w.LIZIZ, c1620370s9w.LIZJ, c1620370s9w.LIZLLL);
                    interfaceC1620430sA2.LIZ(c1620370s9w.LIZ, c1620370s9w.LIZJ, c1620370s9w.LIZLLL);
                }
            }
        }
    }
}
