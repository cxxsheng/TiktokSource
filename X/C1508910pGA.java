package X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0pGA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508910pGA {
    public static final C1508920pGB LIZ = new C1508920pGB();

    public static ConcurrentHashMap LIZLLL() {
        return LIZ.LIZIZ.LIZIZ;
    }

    public static void LIZ(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508920pGB c1508920pGB = LIZ;
        c1508920pGB.getClass();
        if (C1508940pGD.LIZ(domain)) {
            c1508920pGB.LIZ.remove(domain);
        }
    }

    public static void LIZIZ(String key, String domain) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508920pGB c1508920pGB = LIZ;
        c1508920pGB.getClass();
        ConcurrentHashMap<String, WeakReference<Object>> concurrentHashMap = c1508920pGB.LIZ.get(domain);
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(key);
        }
    }

    public static boolean LIZJ(String key, String domain) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508920pGB c1508920pGB = LIZ;
        c1508920pGB.getClass();
        ConcurrentHashMap<String, WeakReference<Object>> concurrentHashMap = c1508920pGB.LIZ.get(domain);
        if (concurrentHashMap != null) {
            return concurrentHashMap.containsKey(key);
        }
        return false;
    }

    public static void LJII(String domain, InterfaceC1508950pGE callback) {
        ConcurrentHashMap<String, ArrayList<C1508750pFu>> concurrentHashMap;
        ArrayList<C1508750pFu> arrayList;
        InterfaceC1508950pGE interfaceC1508950pGE;
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1508920pGB c1508920pGB = LIZ;
        c1508920pGB.getClass();
        C1508930pGC c1508930pGC = c1508920pGB.LIZIZ;
        c1508930pGC.getClass();
        if (C1508940pGD.LIZ(domain) && (concurrentHashMap = c1508930pGC.LIZ.get(domain)) != null && (arrayList = concurrentHashMap.get("")) != null) {
            Iterator<C1508750pFu> it = arrayList.iterator();
            C1508750pFu c1508750pFu = null;
            while (it.hasNext()) {
                C1508750pFu next = it.next();
                WeakReference<InterfaceC1508950pGE> weakReferenceLIZ = next.LIZ();
                if (weakReferenceLIZ != null) {
                    interfaceC1508950pGE = weakReferenceLIZ.get();
                } else {
                    interfaceC1508950pGE = null;
                }
                if (Intrinsics.areEqual(interfaceC1508950pGE, callback)) {
                    c1508750pFu = next;
                }
            }
            if (c1508750pFu != null) {
                TypeIntrinsics.asMutableCollection(arrayList).remove(c1508750pFu);
            }
        }
    }

    public static void LJIIIIZZ(InterfaceC1508950pGE callback, String key, String domain) {
        ConcurrentHashMap<String, ArrayList<C1508750pFu>> concurrentHashMap;
        ArrayList<C1508750pFu> arrayList;
        InterfaceC1508950pGE interfaceC1508950pGE;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508920pGB c1508920pGB = LIZ;
        c1508920pGB.getClass();
        C1508930pGC c1508930pGC = c1508920pGB.LIZIZ;
        c1508930pGC.getClass();
        if (C1508940pGD.LIZIZ(key) && (concurrentHashMap = c1508930pGC.LIZ.get(domain)) != null && (arrayList = concurrentHashMap.get(key)) != null) {
            Iterator<C1508750pFu> it = arrayList.iterator();
            C1508750pFu c1508750pFu = null;
            while (it.hasNext()) {
                C1508750pFu next = it.next();
                WeakReference<InterfaceC1508950pGE> weakReferenceLIZ = next.LIZ();
                if (weakReferenceLIZ != null) {
                    interfaceC1508950pGE = weakReferenceLIZ.get();
                } else {
                    interfaceC1508950pGE = null;
                }
                if (Intrinsics.areEqual(interfaceC1508950pGE, callback)) {
                    c1508750pFu = next;
                }
            }
            if (c1508750pFu != null) {
                TypeIntrinsics.asMutableCollection(arrayList).remove(c1508750pFu);
            }
        }
    }

    public static boolean LJ(Object obj, String key, String domain) {
        Object obj2;
        ArrayList<C1508750pFu> arrayList;
        InterfaceC1508950pGE interfaceC1508950pGE;
        ArrayList<C1508750pFu> arrayList2;
        InterfaceC1508950pGE interfaceC1508950pGE2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508920pGB c1508920pGB = LIZ;
        c1508920pGB.getClass();
        if (!C1508940pGD.LIZIZ(key)) {
            return false;
        }
        if (!c1508920pGB.LIZ.containsKey(domain)) {
            c1508920pGB.LIZ.put(domain, new ConcurrentHashMap<>());
        }
        ConcurrentHashMap<String, WeakReference<Object>> concurrentHashMap = c1508920pGB.LIZ.get(domain);
        if (concurrentHashMap != null) {
            WeakReference<Object> weakReference = concurrentHashMap.get(key);
            if (weakReference != null) {
                obj2 = weakReference.get();
            } else {
                obj2 = null;
            }
            concurrentHashMap.put(key, new WeakReference<>(obj));
            C1508930pGC c1508930pGC = c1508920pGB.LIZIZ;
            c1508930pGC.getClass();
            ConcurrentHashMap<String, ArrayList<C1508750pFu>> concurrentHashMap2 = c1508930pGC.LIZ.get(domain);
            if (concurrentHashMap2 != null && (arrayList2 = concurrentHashMap2.get("")) != null) {
                Iterator<C1508750pFu> it = arrayList2.iterator();
                while (it.hasNext()) {
                    C1508750pFu next = it.next();
                    if ((next.LIZIZ() && !Intrinsics.areEqual(obj, obj2)) || !next.LIZIZ()) {
                        WeakReference<InterfaceC1508950pGE> weakReferenceLIZ = next.LIZ();
                        if (weakReferenceLIZ != null && (interfaceC1508950pGE2 = weakReferenceLIZ.get()) != null) {
                            interfaceC1508950pGE2.LIZ(domain, obj, key, obj2);
                        }
                    }
                }
            }
            ConcurrentHashMap<String, ArrayList<C1508750pFu>> concurrentHashMap3 = c1508930pGC.LIZ.get(domain);
            if (concurrentHashMap3 != null && (arrayList = concurrentHashMap3.get(key)) != null) {
                Iterator<C1508750pFu> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C1508750pFu next2 = it2.next();
                    if ((next2.LIZIZ() && !Intrinsics.areEqual(obj, obj2)) || !next2.LIZIZ()) {
                        WeakReference<InterfaceC1508950pGE> weakReferenceLIZ2 = next2.LIZ();
                        if (weakReferenceLIZ2 != null && (interfaceC1508950pGE = weakReferenceLIZ2.get()) != null) {
                            interfaceC1508950pGE.LIZ(domain, obj, key, obj2);
                        }
                    }
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(java.lang.String r5, X.InterfaceC1508950pGE r6, boolean r7) {
        /*
            java.lang.String r0 = "domain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0pGB r0 = X.C1508910pGA.LIZ
            r0.getClass()
            X.0pGC r3 = r0.LIZIZ
            r3.getClass()
            boolean r0 = X.C1508940pGD.LIZ(r5)
            r4 = 0
            if (r0 == 0) goto L55
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFu>>> r0 = r3.LIZ
            java.lang.Object r0 = r0.get(r5)
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.String r2 = ""
            if (r0 == 0) goto L58
            java.lang.Object r1 = r0.get(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 == 0) goto L58
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L58
            java.util.Iterator r1 = r1.iterator()
        L39:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r0 = r1.next()
            X.0pFu r0 = (X.C1508750pFu) r0
            java.lang.ref.WeakReference r0 = r0.LIZ()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r0.get()
        L4f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L39
        L55:
            return r4
        L56:
            r0 = 0
            goto L4f
        L58:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFu>>> r0 = r3.LIZ
            boolean r0 = r0.containsKey(r5)
            if (r0 != 0) goto L6a
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFu>>> r1 = r3.LIZ
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.put(r5, r0)
        L6a:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFu>>> r0 = r3.LIZ
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            if (r1 == 0) goto L55
            boolean r0 = r1.containsKey(r2)
            if (r0 != 0) goto L82
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.put(r2, r0)
        L82:
            java.lang.Object r2 = r1.get(r2)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto L9a
            X.0pFu r1 = new X.0pFu
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r6)
            r1.<init>(r0)
            r1.LIZJ(r7)
            r2.add(r1)
        L9a:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1508910pGA.LJFF(java.lang.String, X.0pGE, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(java.lang.String r6, X.InterfaceC1508950pGE r7, java.lang.String r8, boolean r9, boolean r10) {
        /*
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "domain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0pGB r4 = X.C1508910pGA.LIZ
            r4.getClass()
            X.0pGC r2 = r4.LIZIZ
            r2.getClass()
            boolean r0 = X.C1508940pGD.LIZIZ(r6)
            r3 = 0
            r5 = 0
            if (r0 == 0) goto L59
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFu>>> r0 = r2.LIZ
            java.lang.Object r0 = r0.get(r8)
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            if (r0 == 0) goto L65
            java.lang.Object r1 = r0.get(r6)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 == 0) goto L65
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L65
            java.util.Iterator r1 = r1.iterator()
        L3d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r1.next()
            X.0pFu r0 = (X.C1508750pFu) r0
            java.lang.ref.WeakReference r0 = r0.LIZ()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r0.get()
        L53:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L3d
        L59:
            if (r9 == 0) goto L62
            java.lang.Object r0 = r4.LIZ(r6, r8)
            r7.LIZ(r8, r0, r6, r3)
        L62:
            return r5
        L63:
            r0 = r3
            goto L53
        L65:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFu>>> r0 = r2.LIZ
            boolean r0 = r0.containsKey(r8)
            if (r0 != 0) goto L77
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFu>>> r1 = r2.LIZ
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.put(r8, r0)
        L77:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.ArrayList<X.0pFu>>> r0 = r2.LIZ
            java.lang.Object r1 = r0.get(r8)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            if (r1 == 0) goto L59
            boolean r0 = r1.containsKey(r6)
            if (r0 != 0) goto L8f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.put(r6, r0)
        L8f:
            java.lang.Object r2 = r1.get(r6)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto La7
            X.0pFu r1 = new X.0pFu
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r7)
            r1.<init>(r0)
            r1.LIZJ(r10)
            r2.add(r1)
        La7:
            r5 = 1
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1508910pGA.LJI(java.lang.String, X.0pGE, java.lang.String, boolean, boolean):boolean");
    }
}
