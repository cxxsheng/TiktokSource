package X;

import android.content.Intent;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.video.ScreenVideoCaptureWithInnerRecord;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoFrameStatics;

/* renamed from: X.0OZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C625790OZq extends ScreenVideoCaptureWithInnerRecord {
    public long a;
    public long b;
    public VideoFrameStatics c;
    public float[] d;
    public boolean e;
    public final /* synthetic */ C625770OZo f;

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final float getInCapFps() {
        VideoFrameStatics videoFrameStatics = this.c;
        if (videoFrameStatics != null) {
            return videoFrameStatics.getRealRatePerSecond();
        }
        return 0.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C625790OZq(C625770OZo c625770OZo, Intent intent, VideoCapturer.VideoCapturerObserver videoCapturerObserver) {
        super(intent, videoCapturerObserver);
        this.f = c625770OZo;
        this.c = new VideoFrameStatics(1000);
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final int onFrame(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
        if (this.e) {
            return 0;
        }
        VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
        textureBuffer.getTextureId();
        textureBuffer.getWidth();
        textureBuffer.getHeight();
        if (this.a == 0) {
            this.a = j;
        }
        if (this.b == 0) {
            this.b = TimeUtils.nanoTime() / 1000;
            long jLIZLLL = C625770OZo.LIZLLL(j);
            if (jLIZLLL > 0) {
                this.b -= jLIZLLL;
            }
        }
        VideoFrameStatics videoFrameStatics = this.c;
        if (videoFrameStatics != null) {
            videoFrameStatics.add();
        }
        long j2 = this.b + (j - this.a);
        this.b = j2;
        this.a = j;
        return this.f.onFrame(buffer, i, i2, i3, j2);
    }
}
