package X;

import com.bytedance.sweep.tools.collector.BaseRaphaelCollector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262620iqv {
    public static final C1262620iqv LJFF = new C1262620iqv();
    public C1262940irR LIZ;
    public C1262940irR LIZIZ;
    public C1262940irR LIZJ;
    public C1262940irR LIZLLL;
    public final List<InterfaceC1262660iqz> LJ = new ArrayList();

    public final synchronized void LIZ() {
        C1261800ipb c1261800ipb = C1262610iqu.LIZIZ.LIZ;
        if (c1261800ipb != null && c1261800ipb.LIZ != null) {
            Map<String, String> mapLIZIZ = C1262850irI.LIZIZ("crash");
            Iterator it = ((ArrayList) this.LJ).iterator();
            while (it.hasNext()) {
                InterfaceC1262660iqz interfaceC1262660iqz = (InterfaceC1262660iqz) it.next();
                if (interfaceC1262660iqz != null) {
                    C1261800ipb c1261800ipb2 = C1262610iqu.LIZIZ.LIZ;
                    Intrinsics.checkNotNull(c1261800ipb2);
                    interfaceC1262660iqz.LIZJ(c1261800ipb2.LIZ, mapLIZIZ, true);
                }
            }
        }
    }

    public final boolean LIZIZ(int i, C1262940irR c1262940irR) {
        InterfaceC1262660iqz interfaceC1262660iqzLIZ;
        if (!C1262650iqy.LIZ() || (interfaceC1262660iqzLIZ = C1262610iqu.LIZIZ.LIZ(i)) == null) {
            return false;
        }
        if (interfaceC1262660iqzLIZ.isOpen() && (interfaceC1262660iqzLIZ instanceof BaseRaphaelCollector)) {
            if (c1262940irR.LIZJ() <= 0) {
                return false;
            }
            if (((BaseRaphaelCollector) interfaceC1262660iqzLIZ).LJIIZILJ()) {
                ((ArrayList) this.LJ).add(interfaceC1262660iqzLIZ);
                return true;
            }
            return true;
        }
        return true;
    }
}
