package X;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0ioc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261190ioc extends AbstractC1261180iob {
    @Override // X.InterfaceC1261260ioj
    public final void init() {
    }

    public static void LIZIZ(long j, C1261580ipF c1261580ipF) {
        C1261340ior c1261340ior = C1261340ior.LJIIJ;
        if (((ConcurrentHashMap) c1261340ior.LIZLLL).containsKey(Long.valueOf(j))) {
            C1261250ioi c1261250ioi = (C1261250ioi) ((ConcurrentHashMap) c1261340ior.LIZLLL).get(Long.valueOf(j));
            if (c1261250ioi != null) {
                Iterator it = ((CopyOnWriteArrayList) c1261250ioi.LIZ).iterator();
                while (it.hasNext()) {
                    InterfaceC1261290iom interfaceC1261290iom = (InterfaceC1261290iom) it.next();
                    if (interfaceC1261290iom != null) {
                        interfaceC1261290iom.onEventTriggered(c1261580ipF);
                    }
                }
            }
        }
    }
}
