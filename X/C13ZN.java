package X;

import com.google.gson.JsonArray;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import java.util.LinkedList;

/* renamed from: X.13ZN, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZN {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LJIIL;
    public ManualResolution LJIILIIL;
    public long LJIILJJIL;
    public final JsonArray LJII = new JsonArray();
    public final JsonArray LJIIIIZZ = new JsonArray();
    public final JsonArray LJIIIZ = new JsonArray();
    public final JsonArray LJIIJ = new JsonArray();
    public int LJIIJJI = 0;
    public int LJIILL = 0;
    public int LJIILLIIL = -1;
    public final LinkedList<C20078213aT> LJIIZILJ = new LinkedList<>();

    public final String LIZIZ() {
        String string;
        synchronized (this.LJIIIIZZ) {
            string = this.LJIIIIZZ.toString();
        }
        return string;
    }

    public final String LIZJ() {
        String string;
        synchronized (this.LJIIJ) {
            string = this.LJIIJ.toString();
        }
        return string;
    }

    public final String LIZLLL() {
        String string;
        synchronized (this.LJIIIZ) {
            string = this.LJIIIZ.toString();
        }
        return string;
    }

    public final void LJFF(long j) {
        synchronized (this.LJIIIIZZ) {
            this.LJIIIIZZ.add(Long.valueOf(j));
        }
    }

    public final void LJI(long j) {
        synchronized (this.LJIIJ) {
            this.LJIIJ.add(Long.valueOf(j));
        }
    }

    public final synchronized void LJII(long j) {
        synchronized (this.LJIIIZ) {
            this.LJIIIZ.add(Long.valueOf(j));
        }
    }

    public final void LJ(C20078213aT c20078213aT) {
        Boolean bool;
        synchronized (this.LJIIZILJ) {
            if (this.LJIIZILJ.size() > 0) {
                C20078213aT first = this.LJIIZILJ.getFirst();
                if (first.LJ == c20078213aT.LJ && first.LJII == c20078213aT.LJII) {
                    bool = Boolean.TRUE;
                } else {
                    bool = Boolean.FALSE;
                }
                if (bool.booleanValue()) {
                    return;
                }
                this.LJIIZILJ.getFirst().LJIIIIZZ = c20078213aT.LJIILJJIL - this.LJIIZILJ.getFirst().LJIILJJIL;
                c20078213aT.LJI = this.LJIIZILJ.getFirst().LJI;
            }
            c20078213aT.LIZ = this.LJIIZILJ.size();
            this.LJIIZILJ.addFirst(c20078213aT);
            this.LJIILLIIL = c20078213aT.LJ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(long r10) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13ZN.LIZ(long):java.lang.String");
    }
}
