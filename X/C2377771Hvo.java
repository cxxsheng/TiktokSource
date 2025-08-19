package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Hvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377771Hvo {
    public static final Map<String, InterfaceC2377831Hvu> LIZ = new HashMap();
    public static volatile boolean LIZIZ = false;

    public static void LIZIZ(String str) {
        InterfaceC2377831Hvu interfaceC2377831Hvu = (InterfaceC2377831Hvu) ((HashMap) LIZ).get(str);
        if (interfaceC2377831Hvu == null) {
            return;
        }
        interfaceC2377831Hvu.end();
    }

    public static boolean LIZJ(String str) {
        if (C667602cJ.LIZ() && ((HashMap) LIZ).containsKey(str)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str, boolean z, int i, long j, int i2, int i3, long j2, int i4, long j3, long j4) {
        HashMap map = (HashMap) LIZ;
        InterfaceC2377831Hvu runnableC2377721Hvj = (InterfaceC2377831Hvu) map.get(str);
        if (runnableC2377721Hvj == null) {
            C2377811Hvs c2377811Hvs = new C2377811Hvs();
            c2377811Hvs.LIZ = str;
            c2377811Hvs.LIZIZ = z;
            c2377811Hvs.LIZJ = i;
            c2377811Hvs.LIZLLL = j;
            c2377811Hvs.LJ = i2;
            c2377811Hvs.LJFF = i3;
            if (j2 < 500) {
                j2 = 500;
            }
            c2377811Hvs.LJI = j2;
            c2377811Hvs.LJII = i4;
            c2377811Hvs.LJIIIIZZ = j3;
            c2377811Hvs.LJIIIZ = j4;
            C2377781Hvp c2377781Hvp = new C2377781Hvp(c2377811Hvs);
            if (c2377781Hvp.LIZJ != 0 && C667602cJ.LIZ()) {
                long j5 = c2377781Hvp.LJI;
                if (j5 > 0 && j5 <= 3600000) {
                    runnableC2377721Hvj = new RunnableC2377721Hvj(c2377781Hvp);
                    map.put(str, runnableC2377721Hvj);
                } else {
                    if (C667602cJ.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DoFrame-check: timeslice ");
                        sb.append(c2377781Hvp.LJI);
                        sb.append(" < ");
                        sb.append(3600000);
                        throw new RuntimeException(StringBuilderCache.release(sb));
                    }
                    runnableC2377721Hvj = InterfaceC2377831Hvu.M2;
                    map.put(str, runnableC2377721Hvj);
                }
            } else {
                runnableC2377721Hvj = InterfaceC2377831Hvu.M2;
                map.put(str, runnableC2377721Hvj);
            }
        }
        return runnableC2377721Hvj.begin();
    }
}
