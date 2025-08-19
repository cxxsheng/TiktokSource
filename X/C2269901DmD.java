package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.MethodInvoker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1DmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269901DmD extends AbstractC2269961DmJ {
    public final ConcurrentHashMap<String, MethodInvoker> LIZIZ = new ConcurrentHashMap<>();
    public final HashMap<Long, Set<String>> LIZJ = new HashMap<>();

    public final void LIZIZ() {
        synchronized (this.LIZJ) {
            BdpLogger.i("IPC_ClientInvoker", "gcAll called");
            this.LIZJ.clear();
            this.LIZIZ.clear();
        }
    }

    public final void LIZJ() {
        synchronized (this.LIZJ) {
            this.LIZJ.clear();
        }
        BdpLogger.w("IPC_ClientInvoker", "binder died, execute all the callback methodInvoker");
        for (MethodInvoker methodInvoker : this.LIZIZ.values()) {
            if (methodInvoker.LIZJ) {
                try {
                    methodInvoker.LIZ(new Object[]{104, "DeathMonitor receive Binder died!", null}, -1L, true, false, "IPCBaseCallback-onResponse");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.cli18", "noer", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("IPC_ClientInvoker", "notify binder died catch Exception", e);
                }
            }
        }
        this.LIZIZ.clear();
    }
}
