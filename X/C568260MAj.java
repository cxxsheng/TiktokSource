package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0MAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568260MAj implements InterfaceC568250MAi {
    public static C568260MAj LJFF;
    public final File LIZIZ;
    public C1294310jg2 LJ;
    public final C568270MAk LIZLLL = new C568270MAk();
    public final int LIZJ = 524288000;
    public final C2214211Bea LIZ = new C2214211Bea();

    public final synchronized C1294310jg2 LIZ() {
        if (this.LJ == null) {
            this.LJ = C1294310jg2.LJFF(this.LIZIZ, this.LIZJ);
        }
        return this.LJ;
    }

    public C568260MAj(File file) {
        this.LIZIZ = file;
    }

    /* JADX WARN: Finally extract failed */
    public final void LIZIZ(C568310MAo c568310MAo, InterfaceC568240MAh interfaceC568240MAh) {
        C568290MAm c568290MAmLIZ;
        String strLIZIZ = this.LIZ.LIZIZ(c568310MAo);
        C568270MAk c568270MAk = this.LIZLLL;
        synchronized (c568270MAk) {
            c568290MAmLIZ = (C568290MAm) ((HashMap) c568270MAk.LIZ).get(strLIZIZ);
            if (c568290MAmLIZ == null) {
                c568290MAmLIZ = c568270MAk.LIZIZ.LIZ();
                ((HashMap) c568270MAk.LIZ).put(strLIZIZ, c568290MAmLIZ);
            }
            c568290MAmLIZ.LIZIZ++;
        }
        ((ReentrantLock) c568290MAmLIZ.LIZ).lock();
        try {
            try {
                C1294310jg2 c1294310jg2LIZ = LIZ();
                if (c1294310jg2LIZ.LIZLLL(strLIZIZ) == null) {
                    C568530MBk c568530MBkLIZJ = c1294310jg2LIZ.LIZJ(strLIZIZ);
                    if (c568530MBkLIZJ != null) {
                        try {
                            if (interfaceC568240MAh.LIZ(c568530MBkLIZJ.LIZIZ())) {
                                c568530MBkLIZJ.LIZLLL.LIZ(c568530MBkLIZJ, true);
                                c568530MBkLIZJ.LIZJ = true;
                            }
                            if (!c568530MBkLIZJ.LIZJ) {
                                try {
                                    c568530MBkLIZJ.LIZ();
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.dis11.dis18", "abo1unl5com50", "java/io/IOException", ProfileManager.VERSION);
                                }
                            }
                        } catch (Throwable th) {
                            if (!c568530MBkLIZJ.LIZJ) {
                                try {
                                    c568530MBkLIZJ.LIZ();
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.tr.dis11.dis18", "abo1unl5com50", "java/io/IOException", ProfileManager.VERSION);
                                }
                            }
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strLIZIZ));
                    }
                }
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.u.a.ed.tr.dis11.dis12", "pu", "java/io/IOException", ProfileManager.VERSION);
            }
        } finally {
            this.LIZLLL.LIZ(strLIZIZ);
        }
    }
}
