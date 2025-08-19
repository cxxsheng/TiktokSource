package X;

import android.os.SystemClock;

/* renamed from: X.0vDH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737760vDH implements InterfaceC1737570vCy {
    public static final C1737760vDH LIZ = new C1737760vDH();
    public static volatile String LIZIZ = "Default";
    public static volatile long LIZJ = -1;
    public static volatile long LIZLLL = -1;
    public static volatile long LJ = -1;
    public static volatile long LJFF = -1;
    public static volatile long LJI = -1;
    public static volatile long LJII = -1;
    public static volatile long LJIIIIZZ = -1;
    public static volatile long LJIIIZ = -1;
    public static volatile long LJIIJ = -1;
    public static volatile long LJIIJJI = -1;
    public static boolean LJIIL;

    public final void LIZ() {
        if (LIZLLL > 0) {
            LJFF = SystemClock.uptimeMillis();
            LJII = LJFF - LIZLLL;
            if (LJIIJ > 0) {
                LJIIJJI = System.currentTimeMillis() - LJIIJ;
            } else {
                LJIIJJI = 0L;
            }
        }
    }
}
