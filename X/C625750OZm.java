package X;

import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.video.ExternalVideoCapturer;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;

/* renamed from: X.0OZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C625750OZm extends ExternalVideoCapturer {
    public final RunnableC625730OZk a;
    public long b;
    public int c;
    public final /* synthetic */ C625770OZo d;

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final float getInCapFps() {
        return this.c;
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer, com.ss.avframework.capture.video.VideoCapturer
    public final void stop() {
        super.stop();
        QmiHandler.removeCallbacks2(this.d.i, this.a);
        AVLog.iod("LiveStreamVideoCapture", "RadioModeVideoCapture stopped");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0OZk] */
    public C625750OZm(final C625770OZo c625770OZo, VideoCapturer.VideoCapturerObserver videoCapturerObserver, Handler handler) {
        super(videoCapturerObserver, handler);
        this.d = c625770OZo;
        this.c = 30;
        c625770OZo.LIZ();
        this.b = 1000 / this.c;
        this.a = new Runnable() { // from class: X.0OZk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                int i2;
                synchronized (this.b.d.o) {
                    C625750OZm c625750OZm = this.b;
                    QmiHandler.removeCallbacks2(c625750OZm.d.i, c625750OZm.a);
                    C625750OZm c625750OZm2 = this.b;
                    if (c625750OZm2.d.u && c625750OZm2.status() == 1) {
                        long jNanoTime = TimeUtils.nanoTime() / 1000;
                        C625750OZm c625750OZm3 = this.b;
                        C625770OZo c625770OZo2 = c625750OZm3.d;
                        long j = (jNanoTime - c625770OZo2.B) / 1000;
                        long j2 = c625750OZm3.b;
                        if (j < j2) {
                            long j3 = j2 - j;
                            c625770OZo2.i.postDelayed(c625750OZm3.a, j3);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("returned! delayMs : ");
                            sb.append(j3);
                            sb.append(" , mConstIntervalMs : ");
                            sb.append(this.b.b);
                            sb.append(" , diffMs : ");
                            sb.append(j);
                            AVLog.iow("LiveStreamVideoCapture", StringBuilderCache.release(sb));
                            return;
                        }
                        if (c625770OZo2.G) {
                            i = c625770OZo2.W;
                            i2 = c625770OZo2.f1921X;
                        } else {
                            i = c625770OZo2.j;
                            i2 = c625770OZo2.k;
                        }
                        c625750OZm3.pushVideoFrame(c625770OZo2.r, false, i, i2, 0, null, jNanoTime, null, TimeUtils.currentTimeMs(), null);
                        C625750OZm c625750OZm4 = this.b;
                        c625750OZm4.d.i.post(c625750OZm4.a);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("returned! mIsResume: ");
                    sb2.append(this.b.d.u);
                    sb2.append(" , status: ");
                    sb2.append(this.b.status());
                    AVLog.iow("LiveStreamVideoCapture", StringBuilderCache.release(sb2));
                }
            }
        };
    }

    @Override // com.ss.avframework.capture.video.ExternalVideoCapturer, com.ss.avframework.capture.video.VideoCapturer
    public final void start(int i, int i2, int i3) {
        super.start(i, i2, i3);
        C625770OZo c625770OZo = this.d;
        c625770OZo.j = i;
        c625770OZo.k = i2;
        this.mFps = i3;
        this.c = i3;
        this.b = 1000 / i3;
        c625770OZo.i.post(this.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RadioModeVideoCapture started: width:");
        sb.append(i);
        sb.append(" height");
        sb.append(i2);
        sb.append(" fps:");
        sb.append(i3);
        AVLog.iod("LiveStreamVideoCapture", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final int onFrame(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
        return this.d.onFrame(buffer, i, i2, i3, j);
    }
}
