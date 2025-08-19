package X;

import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0iqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262630iqw {
    public final C1262510iqk LIZ;

    public final void finalize() throws Throwable {
        if (this.LIZ != null) {
            Runtime runtime = Runtime.getRuntime();
            if (runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory()) < this.LIZ.LIZJ() * 1024 * 1024) {
                C1262610iqu c1262610iqu = C1262610iqu.LIZIZ;
                InterfaceC1262660iqz interfaceC1262660iqzLIZ = c1262610iqu.LIZ(2);
                if (interfaceC1262660iqzLIZ != null && c1262610iqu.LIZ != null) {
                    Map<String, String> mapLIZIZ = C1262850irI.LIZIZ("high_mem");
                    C1262850irI.LIZJ(2, mapLIZIZ);
                    interfaceC1262660iqzLIZ.LIZJ(c1262610iqu.LIZ.LIZ, mapLIZIZ, false);
                }
            } else {
                new WeakReference(new C1262630iqw(C1262720ir5.LIZIZ.LIZ));
            }
        }
        super.finalize();
    }

    public C1262630iqw(C1262510iqk c1262510iqk) {
        this.LIZ = c1262510iqk;
    }
}
