package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.ss.avframework.capture.video.ScreenVideoCaptureWithInnerRecord;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.utils.AVLog;

/* renamed from: X.0OZB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AudioRecordThread.IAudioRecordThreadObserver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ C625770OZo c;

    @Override // java.lang.Runnable
    public final void run() {
        C625770OZo c625770OZo = this.c;
        VideoCapturer videoCapturer = c625770OZo.w;
        if (videoCapturer instanceof ScreenVideoCaptureWithInnerRecord) {
            ((ScreenVideoCaptureWithInnerRecord) videoCapturer).enableScreenAudioStereoCapture(c625770OZo.T);
            ((ScreenVideoCaptureWithInnerRecord) this.c.w).setAudioPlayBackObserver(this.a);
            C625770OZo c625770OZo2 = this.c;
            ((ScreenVideoCaptureWithInnerRecord) c625770OZo2.w).setContext(c625770OZo2.z);
            return;
        }
        if (this.b <= 0) {
            return;
        }
        AVLog.ioe("LiveStreamVideoCapture", "Can not registerScreenAudioPlayBack when not screen capture");
    }

    public C0OZB(C625770OZo c625770OZo, AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver, int i) {
        this.c = c625770OZo;
        this.a = iAudioRecordThreadObserver;
        this.b = i;
    }
}
