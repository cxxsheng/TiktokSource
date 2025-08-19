package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0iE2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238510iE2 {
    public static volatile boolean LIZIZ;
    public static final Object LIZ = new Object();
    public static final CopyOnWriteArrayList<Runnable> LIZJ = new CopyOnWriteArrayList<>();

    public static void LIZ() {
        if (!LIZIZ) {
            Object obj = LIZ;
            synchronized (obj) {
                if (!LIZIZ) {
                    try {
                        obj.wait();
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ens3", "ensmaiac", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public static void LIZIZ() {
        boolean z;
        if (!LIZIZ) {
            Object obj = LIZ;
            synchronized (obj) {
                z = !LIZIZ;
                LIZIZ = true;
                obj.notifyAll();
            }
            if (z) {
                Iterator<Runnable> it = LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                LIZJ.clear();
            }
        }
    }
}
