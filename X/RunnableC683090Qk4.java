package X;

import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Qk4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC683090Qk4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ VideoRecordScene a;
    public final /* synthetic */ int b;

    public RunnableC683090Qk4(VideoRecordScene videoRecordScene, int i) {
        this.a = videoRecordScene;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        InterfaceC690560Qw7 interfaceC690560Qw7 = this.a.e;
        if (interfaceC690560Qw7 != null && (i = this.b) > -1 && i != interfaceC690560Qw7.getCameraFacing()) {
            int i2 = this.b;
            if (i2 == 1) {
                interfaceC690560Qw7.RD(false, C1496380ovx.LIZ("bpea-camera_tools_record_request_switch"), null, false);
            } else {
                if (i2 != 0) {
                    return;
                }
                interfaceC690560Qw7.RD(false, C1496380ovx.LIZ("bpea-camera_tools_record_request_switch"), null, false);
            }
        }
    }
}
