package X;

import com.ss.android.ugc.aweme.im.abtest.IMCpuConfig;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorExp;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorSetting;
import com.ss.android.ugc.aweme.im.abtest.MonitorConfig;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.14Tk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20312914Tk implements Runnable {
    public static final RunnableC20312914Tk a = new RunnableC20312914Tk();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ImExceptionMonitor.LJIILLIIL.LIZLLL = 0;
        ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
        C14TG c14tgLJIILL = ImExceptionMonitor.LJIILL();
        if (c14tgLJIILL.LIZ) {
            ImExceptionMonitor.LJIILLIIL.LIZLLL |= 8;
        }
        ImExceptionMonitor.LJIILLIIL.LJ = c14tgLJIILL;
        C14TF c14tfLJIILIIL = ImExceptionMonitor.LJIILIIL();
        if (c14tfLJIILIIL.LIZ) {
            ImExceptionMonitor.LJIILLIIL.LIZLLL |= 16;
        }
        ImExceptionMonitor.LJIILLIIL.LJFF = c14tfLJIILIIL;
        ImExceptionMonitor.LJIILLIIL().removeMessages(1);
        if (ImExceptionMonitor.LJIILLIIL.LIZLLL > 0) {
            ImExceptionMonitor.LJIILLIIL().sendMessageDelayed(ImExceptionMonitor.LJIILLIIL().obtainMessage(1), 1000L);
        }
        imExceptionMonitor.LJII(C14TJ.a);
        MonitorConfig monitorConfig = ImExceptionMonitorSetting.LIZ;
        if (ImExceptionMonitorExp.LIZ() && (ImExceptionMonitorSetting.LIZJ().getEnable() & 32) == 32) {
            imExceptionMonitor.LJII(new Runnable() { // from class: X.14Tl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long collectCpuUsageInternal;
                    if (ImExceptionMonitor.LJIILLIIL.LIZLLL > 0) {
                        ImExceptionMonitor imExceptionMonitor2 = ImExceptionMonitor.LIZ;
                        if (!ImExceptionMonitor.LJIILLIIL().hasMessages(2)) {
                            imExceptionMonitor2.LJIIIZ("updateCollectCpuConfig");
                            IMCpuConfig imCpuConfig = ImExceptionMonitorSetting.LIZJ().getImCpuConfig();
                            if (imCpuConfig != null) {
                                collectCpuUsageInternal = imCpuConfig.getCollectCpuUsageInternal();
                            } else {
                                collectCpuUsageInternal = 5000;
                            }
                            ImExceptionMonitor.LJIILLIIL().sendMessageDelayed(ImExceptionMonitor.LJIILLIIL().obtainMessage(2), collectCpuUsageInternal);
                            return;
                        }
                        return;
                    }
                    ImExceptionMonitor imExceptionMonitor3 = ImExceptionMonitor.LIZ;
                    ImExceptionMonitor.LJIILLIIL().removeMessages(2);
                    ImExceptionMonitor.LJIJJLI = true;
                }
            });
        }
    }
}
