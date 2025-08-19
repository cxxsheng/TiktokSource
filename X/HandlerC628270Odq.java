package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.avframework.livestreamv2.capture.CameraVideoCapturer;

/* renamed from: X.0Odq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class HandlerC628270Odq extends TransmitHandler {
    public boolean r;
    public final /* synthetic */ CameraVideoCapturer s;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJI(Message message) {
        C1767280vyt c1767280vyt = this.s.c;
        if (this.r && 58924 == message.what && c1767280vyt != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final CameraVideoCapturer cameraVideoCapturer = this.s;
            long j = cameraVideoCapturer.f14121t;
            long j2 = 6000;
            if (jCurrentTimeMillis - j >= 5500) {
                int iLJ = c1767280vyt.LJ(new InterfaceC629670Og6() { // from class: X.0Odz
                    @Override // X.InterfaceC629670Og6
                    public final void getCurrentISO(int i) {
                        cameraVideoCapturer.onGetISOValue(i);
                    }
                });
                if (iLJ > 0) {
                    this.s.onGetISOValue(iLJ);
                }
            } else {
                j2 = (j + 6000) - jCurrentTimeMillis;
            }
            if (this.r) {
                QmiHandler.removeMessages2(this, 58924);
                sendMessageDelayed(obtainMessage(58924), j2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC628270Odq(CameraVideoCapturer cameraVideoCapturer, Looper looper) {
        super(looper);
        this.s = cameraVideoCapturer;
    }
}
