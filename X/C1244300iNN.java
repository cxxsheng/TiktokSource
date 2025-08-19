package X;

import android.os.SystemClock;
import com.bytedance.bpea.basics.CertContext;

/* renamed from: X.0iNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244300iNN {
    public static C1244290iNM LIZ(CertContext certContext, String str) {
        C1244290iNM c1244290iNM;
        synchronized (C1244290iNM.LJIIIZ) {
            c1244290iNM = C1244290iNM.LJIIJ;
            if (c1244290iNM != null) {
                C1244290iNM.LJIIJ = c1244290iNM.LJIIIIZZ;
                c1244290iNM.LJIIIIZZ = null;
                C1244290iNM.LJIIJJI--;
            } else {
                c1244290iNM = new C1244290iNM();
            }
        }
        c1244290iNM.LIZ = certContext;
        c1244290iNM.LIZIZ = str;
        C1244310iNO c1244310iNO = c1244290iNM.LJ;
        c1244310iNO.LIZ.LIZ = System.currentTimeMillis();
        c1244310iNO.LIZIZ.LIZ = System.nanoTime();
        c1244310iNO.LIZJ.LIZ = SystemClock.currentThreadTimeMillis();
        return c1244290iNM;
    }
}
