package X;

import com.bytedance.android.livesdk.diagnose.DiagnoseEngine;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0aL0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935310aL0 {
    public static boolean LIZ;
    public static Disposable LIZIZ;
    public static C935770aLk LIZJ;
    public static volatile C935310aL0 LIZLLL;

    public static C935310aL0 LIZ() {
        if (LIZLLL == null) {
            synchronized (C935310aL0.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C935310aL0();
                }
            }
        }
        return LIZLLL;
    }

    public static void LIZIZ() {
        LIZ = true;
        Disposable disposable = LIZIZ;
        if (disposable != null) {
            disposable.dispose();
            LIZIZ = null;
        }
        ((ConcurrentHashMap) DiagnoseEngine.LIZLLL().LJ).clear();
        C935320aL1 c935320aL1LIZIZ = C935320aL1.LIZIZ();
        c935320aL1LIZIZ.a = false;
        synchronized (c935320aL1LIZIZ.d) {
            c935320aL1LIZIZ.d.clear();
        }
        synchronized (c935320aL1LIZIZ.e) {
            c935320aL1LIZIZ.e.clear();
        }
        synchronized (c935320aL1LIZIZ.f) {
            c935320aL1LIZIZ.f.clear();
        }
        synchronized (c935320aL1LIZIZ.g) {
            c935320aL1LIZIZ.g.clear();
        }
        synchronized (c935320aL1LIZIZ.h) {
            c935320aL1LIZIZ.h.clear();
        }
    }
}
