package X;

import android.hardware.camera2.CameraCaptureSession;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wG8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final /* synthetic */ class RunnableC1777970wG8 implements Runnable {
    public CallbackRunnable _d_p;
    public final CameraCaptureSession.StateCallback a;
    public final CameraCaptureSession b;
    public final /* synthetic */ int c;

    public RunnableC1777970wG8(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession) {
        this.a = stateCallback;
        this.b = cameraCaptureSession;
    }

    public RunnableC1777970wG8(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession, int i) {
        this.c = 1;
        this.a = stateCallback;
        this.b = cameraCaptureSession;
    }

    public RunnableC1777970wG8(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession, C1778000wGB c1778000wGB) {
        this.c = 4;
        this.a = stateCallback;
        this.b = cameraCaptureSession;
    }

    public RunnableC1777970wG8(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession, C1778010wGC c1778010wGC) {
        this.c = 3;
        this.a = stateCallback;
        this.b = cameraCaptureSession;
    }

    public RunnableC1777970wG8(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession, Object obj) {
        this.c = 2;
        this.a = stateCallback;
        this.b = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        this.a.onActive(this.b);
                        return;
                    } else {
                        this.a.onReady(this.b);
                        return;
                    }
                }
                this.a.onConfigureFailed(this.b);
                return;
            }
            this.a.onClosed(this.b);
            return;
        }
        this.a.onConfigured(this.b);
    }
}
