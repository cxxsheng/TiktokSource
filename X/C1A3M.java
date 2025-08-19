package X;

import com.dispatchersdk.dispatch.URLDispatcher;
import com.dispatchersdk.httpdns.HttpDns;

/* renamed from: X.1A3M, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A3M {
    public static volatile boolean LIZ;

    public static void LIZIZ() {
        if (!LIZ) {
            synchronized (C1A3M.class) {
                if (!LIZ) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LIZJ();
                    LIZ = true;
                    C997103oM.LIZ.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "feed_init_ok_dispatch");
                }
            }
        }
    }

    public static void LIZJ() {
        InterfaceC445080HQp interfaceC445080HQp = new InterfaceC445080HQp() { // from class: X.1A3P
        };
        C1A3O c1a3oLIZ = C1A3O.LIZ();
        if (!c1a3oLIZ.LIZLLL) {
            c1a3oLIZ.LIZ = interfaceC445080HQp;
            c1a3oLIZ.LIZIZ = new C445050HQm(c1a3oLIZ);
            c1a3oLIZ.LIZJ = new C1A3G(c1a3oLIZ);
            URLDispatcher.inst().setTNCDepend(c1a3oLIZ.LIZIZ);
            HttpDns.getService().setHttpDnsDepend(c1a3oLIZ.LIZJ);
            c1a3oLIZ.LIZLLL = true;
        }
    }

    public static String LIZ(String str) {
        LIZIZ();
        C1A3O.LIZ().getClass();
        C445100HQr dispatchResultForUrl = URLDispatcher.inst().getDispatchResultForUrl(str);
        if (dispatchResultForUrl == null) {
            return null;
        }
        C1095320eV5 c1095320eV5 = new C1095320eV5();
        c1095320eV5.LIZ = dispatchResultForUrl.LIZ;
        c1095320eV5.LIZIZ = dispatchResultForUrl.LIZIZ;
        return c1095320eV5.LIZ;
    }
}
