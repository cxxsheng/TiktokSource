package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;

/* renamed from: X.1BHM, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BHM<T> implements Callable<C1BHL<T>> {
    public T LIZ() {
        throw null;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        T tLIZ;
        int i;
        try {
            System.currentTimeMillis();
            tLIZ = LIZ();
            System.currentTimeMillis();
            i = 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ta.sim41", "cal", "java/lang/Exception", ProfileManager.VERSION);
            tLIZ = null;
            i = 1;
        }
        return new C1BHL(tLIZ, i);
    }
}
