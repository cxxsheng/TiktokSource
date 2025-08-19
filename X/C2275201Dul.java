package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Dul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2275201Dul {
    public boolean LIZ;
    public InterfaceC2275211Dum LIZIZ;
    public boolean LIZJ;

    public void LIZ() {
        synchronized (this) {
            if (this.LIZ) {
                return;
            }
            this.LIZ = true;
            this.LIZJ = true;
            InterfaceC2275211Dum interfaceC2275211Dum = this.LIZIZ;
            if (interfaceC2275211Dum != null) {
                try {
                    interfaceC2275211Dum.onCancel();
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

    public final void LIZIZ(InterfaceC2275211Dum interfaceC2275211Dum) {
        synchronized (this) {
            while (this.LIZJ) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sce.utlity.CancellationSignal", "waitForCancelFinishedLocked", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
            if (this.LIZIZ == interfaceC2275211Dum) {
                return;
            }
            this.LIZIZ = interfaceC2275211Dum;
            if (this.LIZ) {
                interfaceC2275211Dum.onCancel();
            }
        }
    }
}
