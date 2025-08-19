package X;

import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0gFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162760gFr {
    public static WeakReference<C1162770gFs> LIZIZ;
    public static final C1162760gFr LIZ = new C1162760gFr();
    public static final C1162790gFu LIZJ = new C1162790gFu();

    public final long LIZJ() {
        C1162790gFu c1162790gFu = LIZJ;
        return c1162790gFu.LIZIZ - c1162790gFu.LIZ;
    }

    public static C1162770gFs LIZIZ() {
        WeakReference<C1162770gFs> weakReference = LIZIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final Integer LJI() {
        C1162770gFs c1162770gFsLIZIZ = LIZIZ();
        if (c1162770gFsLIZIZ != null) {
            return Integer.valueOf(c1162770gFsLIZIZ.LJ);
        }
        return null;
    }

    public final Integer LJII() {
        C1162770gFs c1162770gFsLIZIZ = LIZIZ();
        if (c1162770gFsLIZIZ != null) {
            return Integer.valueOf(c1162770gFsLIZIZ.LJFF);
        }
        return null;
    }

    public static void LJIIIIZZ() {
        C1162790gFu c1162790gFu = LIZJ;
        if (c1162790gFu.LJ == 0) {
            c1162790gFu.LJ = System.currentTimeMillis();
        }
    }

    public static void LJIIIZ() {
        C1162770gFs c1162770gFsLIZIZ = LIZIZ();
        if (c1162770gFsLIZIZ != null && c1162770gFsLIZIZ.LIZLLL == 0) {
            c1162770gFsLIZIZ.LIZLLL = System.currentTimeMillis();
        }
    }

    public final Long LIZ() {
        C1162770gFs c1162770gFsLIZIZ = LIZIZ();
        if (c1162770gFsLIZIZ != null) {
            long j = c1162770gFsLIZIZ.LIZ - c1162770gFsLIZIZ.LIZJ;
            if (j <= 0) {
                j = 0;
            }
            c1162770gFsLIZIZ.LIZJ = c1162770gFsLIZIZ.LIZIZ;
            return Long.valueOf(j);
        }
        return null;
    }

    public final Long LIZLLL() {
        C1162770gFs c1162770gFsLIZIZ = LIZIZ();
        if (c1162770gFsLIZIZ != null) {
            return Long.valueOf(c1162770gFsLIZIZ.LIZIZ - c1162770gFsLIZIZ.LIZ);
        }
        return null;
    }

    public final long LJ() throws NumberFormatException {
        C1162790gFu c1162790gFu = LIZJ;
        long j = Long.parseLong(String.valueOf(c1162790gFu.LJFF));
        c1162790gFu.LJFF = 0L;
        return j;
    }

    public final Long LJFF() {
        C1162770gFs c1162770gFsLIZIZ = LIZIZ();
        if (c1162770gFsLIZIZ != null) {
            long j = Long.parseLong(String.valueOf(c1162770gFsLIZIZ.LJI));
            c1162770gFsLIZIZ.LJI = 0L;
            return Long.valueOf(j);
        }
        return null;
    }

    public static void LJIIJ() {
        C1162770gFs c1162770gFsLIZIZ = LIZIZ();
        if (c1162770gFsLIZIZ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > c1162770gFsLIZIZ.LIZLLL) {
                c1162770gFsLIZIZ.LJI = Long.parseLong(String.valueOf(c1162770gFsLIZIZ.LJI)) + (jCurrentTimeMillis - c1162770gFsLIZIZ.LIZLLL);
                c1162770gFsLIZIZ.LIZLLL = 0L;
            }
        }
    }

    public static void LJIIJJI(InterfaceC1162780gFt interfaceC1162780gFt) {
        Map<String, C1162770gFs> mapRF;
        String strLJ;
        if (interfaceC1162780gFt == null || (mapRF = interfaceC1162780gFt.RF()) == null || (strLJ = C1165780gKj.LJ(interfaceC1162780gFt.cF())) == null) {
            return;
        }
        if (!mapRF.containsKey(strLJ)) {
            mapRF.put(strLJ, new C1162770gFs());
        }
        LIZIZ = new WeakReference<>(mapRF.get(strLJ));
    }
}
