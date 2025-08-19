package X;

import com.bytedance.bdp.bdpbase.util.BdpThreadUtil;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0Gxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436790Gxm implements BdpThreadService {
    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final ExecutorService getIoExecutorService() {
        return BdpThreadUtil.getIoExecutorService();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final boolean hasIdleCPUThread() {
        return BdpThreadUtil.hasIdleCPUThread();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final boolean hasIdleIOThread() {
        return BdpThreadUtil.hasIdleIOThread();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final int preStartAllCoreThreads() {
        return BdpThreadUtil.preStartAllCoreThreads();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void executeCPU(Runnable runnable) {
        BdpThreadUtil.executeCPU(runnable);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void executeIO(Runnable runnable) {
        BdpThreadUtil.executeIO(runnable);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void removeCPU(Runnable runnable) {
        BdpThreadUtil.removeCPU(runnable);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void removeIO(Runnable runnable) {
        BdpThreadUtil.removeIO(runnable);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void runOnWorker(Runnable runnable) {
        BdpThreadUtil.executeCPU(runnable);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void runOnWorkerBackground(Runnable runnable) {
        BdpThreadUtil.executeCPU(runnable);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void runOnWorkerIO(Runnable runnable) {
        BdpThreadUtil.executeIO(runnable);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void runOnWorkerSingle(Runnable runnable) {
        BdpThreadUtil.postOnSingle(runnable);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void runOnUIThread(Runnable runnable) {
        BdpThreadUtil.runOnUIThread(runnable);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService
    public final void runOnUIThread(Runnable runnable, long j) {
        BdpThreadUtil.runOnUIThread(runnable, j);
    }
}
