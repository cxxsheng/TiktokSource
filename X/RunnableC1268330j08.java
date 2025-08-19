package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j08, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1268330j08 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List<AbstractC1268410j0G> a;
    public final /* synthetic */ InterfaceC1268310j06 b;

    public RunnableC1268330j08(InterfaceC1268310j06 interfaceC1268310j06, List list) {
        this.a = list;
        this.b = interfaceC1268310j06;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<AbstractC1268410j0G> list = this.a;
        InterfaceC1268310j06 scenario = this.b;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            try {
                ((AbstractC1268410j0G) it.next()).LIZ(C1268490j0O.LIZIZ);
                C1268490j0O.LIZJ.getClass();
                Intrinsics.checkNotNullParameter(scenario, "scenario");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.DynamicPerformanceManager$commitActions$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
