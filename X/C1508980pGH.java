package X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pGH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508980pGH {
    public static final C1508990pGI LIZ = new C1508990pGI();

    public static boolean LIZ(Object obj, String key, String domain) {
        Object obj2;
        ArrayList<C1508760pFv> arrayList;
        InterfaceC1509010pGK interfaceC1509010pGK;
        ArrayList<C1508760pFv> arrayList2;
        InterfaceC1509010pGK interfaceC1509010pGK2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        C1508990pGI c1508990pGI = LIZ;
        c1508990pGI.getClass();
        if (!C1508970pGG.LIZIZ(key)) {
            return false;
        }
        if (!c1508990pGI.LIZ.containsKey(domain)) {
            c1508990pGI.LIZ.put(domain, new ConcurrentHashMap<>());
        }
        ConcurrentHashMap<String, WeakReference<Object>> concurrentHashMap = c1508990pGI.LIZ.get(domain);
        if (concurrentHashMap != null) {
            WeakReference<Object> weakReference = concurrentHashMap.get(key);
            if (weakReference != null) {
                obj2 = weakReference.get();
            } else {
                obj2 = null;
            }
            concurrentHashMap.put(key, new WeakReference<>(obj));
            C1509000pGJ c1509000pGJ = c1508990pGI.LIZIZ;
            c1509000pGJ.getClass();
            ConcurrentHashMap<String, ArrayList<C1508760pFv>> concurrentHashMap2 = c1509000pGJ.LIZ.get(domain);
            if (concurrentHashMap2 != null && (arrayList2 = concurrentHashMap2.get("")) != null) {
                Iterator<C1508760pFv> it = arrayList2.iterator();
                while (it.hasNext()) {
                    C1508760pFv next = it.next();
                    if ((next.LIZ && !Intrinsics.areEqual(obj, obj2)) || !next.LIZ) {
                        WeakReference<InterfaceC1509010pGK> weakReference2 = next.LIZIZ;
                        if (weakReference2 != null && (interfaceC1509010pGK2 = weakReference2.get()) != null) {
                            interfaceC1509010pGK2.LIZ(domain, obj, key, obj2);
                        }
                    }
                }
            }
            ConcurrentHashMap<String, ArrayList<C1508760pFv>> concurrentHashMap3 = c1509000pGJ.LIZ.get(domain);
            if (concurrentHashMap3 != null && (arrayList = concurrentHashMap3.get(key)) != null) {
                Iterator<C1508760pFv> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C1508760pFv next2 = it2.next();
                    if ((next2.LIZ && !Intrinsics.areEqual(obj, obj2)) || !next2.LIZ) {
                        WeakReference<InterfaceC1509010pGK> weakReference3 = next2.LIZIZ;
                        if (weakReference3 != null && (interfaceC1509010pGK = weakReference3.get()) != null) {
                            interfaceC1509010pGK.LIZ(domain, obj, key, obj2);
                        }
                    }
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
