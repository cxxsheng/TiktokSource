package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1G5S, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5S implements C1G5V {
    public final C1G5T<C2330721G5b> LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final InterfaceC20309814Sf LIZ() {
        Object objLIZ;
        C1G5T<C2330721G5b> c1g5t = this.LIZ;
        String str = this.LIZIZ;
        String str2 = this.LIZJ;
        String str3 = this.LIZLLL;
        C1G5J c1g5j = C1G5J.d;
        c1g5t.getClass();
        if (str2 != null) {
            if (str3 != null) {
                Map concurrentHashMap = new ConcurrentHashMap();
                if (((ConcurrentHashMap) c1g5t.LIZLLL).containsKey(str)) {
                    concurrentHashMap = (Map) ((ConcurrentHashMap) c1g5t.LIZLLL).get(str);
                } else {
                    ((ConcurrentHashMap) c1g5t.LIZLLL).put(str, concurrentHashMap);
                }
                Map concurrentHashMap2 = new ConcurrentHashMap();
                if (concurrentHashMap.containsKey(str2)) {
                    concurrentHashMap2 = (Map) concurrentHashMap.get(str2);
                } else {
                    concurrentHashMap.put(str2, concurrentHashMap2);
                }
                if (concurrentHashMap2.containsKey(str3)) {
                    objLIZ = concurrentHashMap2.get(str3);
                } else {
                    int i = C1G5P.LIZ;
                    C1G5R c1g5r = new C1G5R(str);
                    c1g5r.LIZIZ = c1g5j;
                    objLIZ = c1g5t.LIZ(c1g5r.LIZ());
                    concurrentHashMap2.put(str3, objLIZ);
                }
            } else {
                Map concurrentHashMap3 = new ConcurrentHashMap();
                if (!((ConcurrentHashMap) c1g5t.LIZIZ).containsKey(str)) {
                    ((ConcurrentHashMap) c1g5t.LIZIZ).put(str, concurrentHashMap3);
                } else {
                    concurrentHashMap3 = (Map) ((ConcurrentHashMap) c1g5t.LIZIZ).get(str);
                }
                int i2 = C1G5P.LIZ;
                C1G5R c1g5r2 = new C1G5R(str);
                c1g5r2.LIZIZ = c1g5j;
                objLIZ = c1g5t.LIZ(c1g5r2.LIZ());
                if (concurrentHashMap3.containsKey(str2)) {
                    objLIZ = concurrentHashMap3.get(str2);
                } else {
                    concurrentHashMap3.put(str2, objLIZ);
                }
            }
        } else if (str3 != null) {
            Map concurrentHashMap4 = new ConcurrentHashMap();
            if (!((ConcurrentHashMap) c1g5t.LIZJ).containsKey(str)) {
                ((ConcurrentHashMap) c1g5t.LIZJ).put(str, concurrentHashMap4);
            } else {
                concurrentHashMap4 = (Map) ((ConcurrentHashMap) c1g5t.LIZJ).get(str);
            }
            if (concurrentHashMap4.containsKey(str3)) {
                objLIZ = concurrentHashMap4.get(str3);
            } else {
                int i3 = C1G5P.LIZ;
                C1G5R c1g5r3 = new C1G5R(str);
                c1g5r3.LIZIZ = c1g5j;
                objLIZ = c1g5t.LIZ(c1g5r3.LIZ());
                concurrentHashMap4.put(str3, objLIZ);
            }
        } else if (((ConcurrentHashMap) c1g5t.LIZ).containsKey(str)) {
            objLIZ = ((ConcurrentHashMap) c1g5t.LIZ).get(str);
        } else {
            int i4 = C1G5P.LIZ;
            C1G5R c1g5r4 = new C1G5R(str);
            c1g5r4.LIZIZ = c1g5j;
            objLIZ = c1g5t.LIZ(c1g5r4.LIZ());
            ((ConcurrentHashMap) c1g5t.LIZ).put(str, objLIZ);
        }
        return (InterfaceC20309814Sf) objLIZ;
    }

    public C1G5S(C1G5T<C2330721G5b> c1g5t, String str) {
        this.LIZ = c1g5t;
        this.LIZIZ = str;
    }
}
