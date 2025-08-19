package X;

import android.os.SystemClock;
import java.util.ArrayList;

/* renamed from: X.1EPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284951EPa implements InterfaceC2285051EPk {
    public final /* synthetic */ C2284991EPe LIZ;

    public C2284951EPa(C2284991EPe c2284991EPe) {
        this.LIZ = c2284991EPe;
    }

    public final void LIZ(boolean z) {
        long jElapsedRealtime;
        C1EPV c1epv = this.LIZ.LJIIIIZZ;
        if (c1epv != null && c1epv.LJIIIIZZ) {
            if (z) {
                if (c1epv.LIZIZ) {
                    C2284961EPb c2284961EPb = c1epv.LIZ;
                    if (!c2284961EPb.LIZIZ) {
                        c2284961EPb.LIZIZ = true;
                        c2284961EPb.LIZ = SystemClock.elapsedRealtime();
                        return;
                    }
                    return;
                }
                C1EPZ c1epz = c1epv.LIZJ;
                ((ArrayList) c1epz.LIZ).clear();
                c1epz.LIZIZ = 0L;
                C2284961EPb c2284961EPb2 = c1epv.LIZ;
                c2284961EPb2.getClass();
                c2284961EPb2.LIZ = 0L;
                c2284961EPb2.LIZIZ = true;
                c2284961EPb2.LIZ = SystemClock.elapsedRealtime();
                c1epv.LIZIZ = true;
                return;
            }
            C2284961EPb c2284961EPb3 = c1epv.LIZ;
            if (c2284961EPb3.LIZIZ) {
                c2284961EPb3.LIZIZ = false;
                jElapsedRealtime = SystemClock.elapsedRealtime() - c2284961EPb3.LIZ;
            } else {
                jElapsedRealtime = 0;
            }
            if (jElapsedRealtime <= Math.max(0L, c1epv.LIZLLL)) {
                return;
            }
            C1EPZ c1epz2 = c1epv.LIZJ;
            SystemClock.elapsedRealtime();
            c1epz2.getClass();
            ((ArrayList) c1epv.LIZJ.LIZ).add(Long.valueOf(jElapsedRealtime));
            C1EPZ c1epz3 = c1epv.LIZJ;
            c1epz3.LIZIZ = Math.max(jElapsedRealtime, c1epz3.LIZIZ);
            c1epv.LIZJ.getClass();
        }
    }
}
