package X;

import android.os.Handler;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfcollector.ScalpelCpuPerfCollector;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273730j8q implements InterfaceC1273540j8X {
    public static volatile boolean LIZIZ;
    public static final C1273730j8q LIZ = new C1273730j8q();
    public static final RunnableC1273740j8r LIZJ = new Runnable() { // from class: X.0j8r
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1273850j92 c1273850j92 = new C1273850j92(System.currentTimeMillis());
            ScalpelCpuPerfCollector.LIZIZ.getClass();
            c1273850j92.LIZLLL = ((InterfaceC1276120jCh) ScalpelCpuPerfCollector.LIZLLL.getValue()).LIZIZ();
            PerfDataManager.LIZIZ(c1273850j92.LIZ, PerfInfoType.TypePower, c1273850j92.LIZ());
            if (C1273730j8q.LIZIZ) {
                C0ITO.LIZ.LIZ().postDelayed(this, 30000L);
            }
        }
    };

    @Override // X.InterfaceC1273570j8a
    public final void init() {
    }

    @Override // X.InterfaceC1273540j8X
    public final void start() {
        if (LIZIZ) {
            return;
        }
        C0ITO c0ito = C0ITO.LIZ;
        Handler handlerLIZ = c0ito.LIZ();
        RunnableC1273740j8r runnableC1273740j8r = LIZJ;
        QmiHandler.removeCallbacks2(handlerLIZ, runnableC1273740j8r);
        c0ito.LIZ().postDelayed(runnableC1273740j8r, 30000L);
        LIZIZ = true;
    }

    @Override // X.InterfaceC1273540j8X
    public final void LIZLLL(List<Object> perfInfoList, boolean z) {
        Intrinsics.checkNotNullParameter(perfInfoList, "perfInfoList");
        C1273850j92 c1273850j92 = new C1273850j92(System.currentTimeMillis());
        ScalpelCpuPerfCollector.LIZIZ.getClass();
        c1273850j92.LIZLLL = ((InterfaceC1276120jCh) ScalpelCpuPerfCollector.LIZLLL.getValue()).LIZIZ();
        perfInfoList.add(c1273850j92);
    }
}
