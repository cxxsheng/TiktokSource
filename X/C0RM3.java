package X;

import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.aweme.shortvideo.CameraVerificationRealRun;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0RM3, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0RM3 implements Runnable {
    public CallbackRunnable _d_p;
    public final ICameraController a;
    public final Runnable b;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getCameraState() != 0) {
            this.b.run();
        }
    }

    public C0RM3(ICameraController iCameraController, CameraVerificationRealRun cameraVerificationRealRun) {
        this.a = iCameraController;
        this.b = cameraVerificationRealRun;
    }
}
