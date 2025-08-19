package X;

import android.hardware.camera2.CameraDevice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wG4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final /* synthetic */ class RunnableC1777930wG4 implements Runnable {
    public CallbackRunnable _d_p;
    public final CameraDevice.StateCallback a;
    public final CameraDevice b;
    public final /* synthetic */ int c;

    public RunnableC1777930wG4(CameraDevice.StateCallback stateCallback, CameraDevice cameraDevice) {
        this.a = stateCallback;
        this.b = cameraDevice;
    }

    public RunnableC1777930wG4(CameraDevice.StateCallback stateCallback, CameraDevice cameraDevice, int i) {
        this.c = 1;
        this.a = stateCallback;
        this.b = cameraDevice;
    }

    public RunnableC1777930wG4(CameraDevice.StateCallback stateCallback, CameraDevice cameraDevice, Object obj) {
        this.c = 2;
        this.a = stateCallback;
        this.b = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                this.a.onDisconnected(this.b);
                return;
            } else {
                this.a.onClosed(this.b);
                return;
            }
        }
        this.a.onOpened(this.b);
    }
}
