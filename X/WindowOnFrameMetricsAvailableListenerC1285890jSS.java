package X;

import android.view.FrameMetrics;
import android.view.Window;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0jSS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class WindowOnFrameMetricsAvailableListenerC1285890jSS implements Window.OnFrameMetricsAvailableListener {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ MainThreadMonitor LIZIZ;

    public WindowOnFrameMetricsAvailableListenerC1285890jSS(MainThreadMonitor mainThreadMonitor, String str) {
        this.LIZIZ = mainThreadMonitor;
        this.LIZ = str;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, final int i) {
        InterfaceC1286550jTW interfaceC1286550jTW;
        InterfaceC1286550jTW interfaceC1286550jTW2;
        MainThreadMonitor mainThreadMonitor = this.LIZIZ;
        if (mainThreadMonitor.LJIIZILJ) {
            final long jLJ = mainThreadMonitor.LJ(frameMetrics);
            final long metric = frameMetrics.getMetric(9);
            if (metric == 0 && (interfaceC1286550jTW2 = this.LIZIZ.LJJI) != null) {
                ((C1I1V) interfaceC1286550jTW2).LIZ(frameMetrics);
            }
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            MainThreadMonitor mainThreadMonitor2 = this.LIZIZ;
            C1268610j0a c1268610j0a = mainThreadMonitor2.LJIILIIL;
            if (threadCurrentThread != c1268610j0a.LIZ) {
                c1268610j0a.LIZ(new Runnable() { // from class: X.0jSX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (metric == 0) {
                            AbstractC1275190jBC abstractC1275190jBC = MainThreadMonitor.LJJIIJ;
                            if (abstractC1275190jBC != null) {
                                WindowOnFrameMetricsAvailableListenerC1285890jSS windowOnFrameMetricsAvailableListenerC1285890jSS = this.d;
                                if (windowOnFrameMetricsAvailableListenerC1285890jSS.LIZIZ.LJIJ) {
                                    abstractC1275190jBC.onFrameMetricsAvailable(windowOnFrameMetricsAvailableListenerC1285890jSS.LIZ, jLJ, i);
                                    return;
                                }
                            }
                            Iterator it = ((CopyOnWriteArrayList) this.d.LIZIZ.LIZLLL).iterator();
                            while (it.hasNext()) {
                                ((AbstractC1275190jBC) it.next()).onFrameMetricsAvailable(this.d.LIZ, jLJ, i);
                            }
                        }
                    }
                });
                return;
            }
            if (metric != 0) {
                return;
            }
            AbstractC1275190jBC abstractC1275190jBC = MainThreadMonitor.LJJIIJ;
            if (abstractC1275190jBC != null && mainThreadMonitor2.LJIJ) {
                abstractC1275190jBC.onFrameMetricsAvailable(this.LIZ, jLJ, i);
                return;
            }
            Iterator it = ((CopyOnWriteArrayList) mainThreadMonitor2.LIZLLL).iterator();
            while (it.hasNext()) {
                ((AbstractC1275190jBC) it.next()).onFrameMetricsAvailable(this.LIZ, jLJ, i);
            }
            return;
        }
        final FrameMetrics frameMetrics2 = new FrameMetrics(frameMetrics);
        this.LIZIZ.LJ(frameMetrics2);
        if (frameMetrics2.getMetric(9) == 0 && (interfaceC1286550jTW = this.LIZIZ.LJJI) != null) {
            ((C1I1V) interfaceC1286550jTW).LIZ(frameMetrics2);
        }
        Thread threadCurrentThread2 = ThreadMethodProxy.currentThread();
        C1268610j0a c1268610j0a2 = this.LIZIZ.LJIILIIL;
        if (threadCurrentThread2 != c1268610j0a2.LIZ) {
            c1268610j0a2.LIZ(new Runnable() { // from class: X.0jSU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (frameMetrics2.getMetric(9) == 0) {
                        AbstractC1275190jBC abstractC1275190jBC2 = MainThreadMonitor.LJJIIJ;
                        if (abstractC1275190jBC2 != null) {
                            WindowOnFrameMetricsAvailableListenerC1285890jSS windowOnFrameMetricsAvailableListenerC1285890jSS = this.c;
                            if (windowOnFrameMetricsAvailableListenerC1285890jSS.LIZIZ.LJIJ) {
                                abstractC1275190jBC2.onFrameMetricsAvailable(windowOnFrameMetricsAvailableListenerC1285890jSS.LIZ, frameMetrics2, i);
                                return;
                            }
                        }
                        Iterator it2 = ((CopyOnWriteArrayList) this.c.LIZIZ.LIZLLL).iterator();
                        while (it2.hasNext()) {
                            ((AbstractC1275190jBC) it2.next()).onFrameMetricsAvailable(this.c.LIZ, frameMetrics2, i);
                        }
                    }
                }
            });
            return;
        }
        if (frameMetrics2.getMetric(9) != 0) {
            return;
        }
        AbstractC1275190jBC abstractC1275190jBC2 = MainThreadMonitor.LJJIIJ;
        if (abstractC1275190jBC2 != null && this.LIZIZ.LJIJ) {
            abstractC1275190jBC2.onFrameMetricsAvailable(this.LIZ, frameMetrics2, i);
            return;
        }
        Iterator it2 = ((CopyOnWriteArrayList) this.LIZIZ.LIZLLL).iterator();
        while (it2.hasNext()) {
            ((AbstractC1275190jBC) it2.next()).onFrameMetricsAvailable(this.LIZ, frameMetrics2, i);
        }
    }
}
