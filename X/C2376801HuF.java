package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376801HuF {
    public boolean LIZ;
    public InterfaceC2376811HuG LIZIZ;
    public boolean LIZJ;

    public final void LIZ() {
        synchronized (this) {
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            this.LIZJ = true;
            InterfaceC2376811HuG interfaceC2376811HuG = this.LIZIZ;
            if (interfaceC2376811HuG != null) {
                try {
                    interfaceC2376811HuG.onCancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.LIZJ = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                this.LIZJ = false;
                notifyAll();
            }
        }
    }

    public final void LIZIZ(InterfaceC2376811HuG interfaceC2376811HuG) {
        synchronized (this) {
            while (this.LIZJ) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.als.utilis.CancellationSignal", "waitForCancelFinishedLocked", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
            if (this.LIZIZ == interfaceC2376811HuG) {
                return;
            }
            this.LIZIZ = interfaceC2376811HuG;
            if (this.LIZ) {
                interfaceC2376811HuG.onCancel();
            }
        }
    }
}
