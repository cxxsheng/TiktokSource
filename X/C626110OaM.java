package X;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;

/* renamed from: X.0OaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C626110OaM extends VideoCapturer {
    public VideoMixer a;
    public int b;
    public int c;
    public C626120OaN d;
    public boolean e;

    @Override // com.ss.avframework.engine.MediaSource
    public final int status() {
        return 1;
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final void stop() {
        this.e = false;
        VideoMixer videoMixer = this.a;
        if (videoMixer != null) {
            videoMixer.setEnable(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0OaN, com.ss.avframework.engine.VideoSink] */
    public C626110OaM() {
        VideoMixer videoMixer = new VideoMixer();
        this.a = videoMixer;
        videoMixer.setEnable(false);
        ?? r1 = new VideoSink() { // from class: X.0OaN
            @Override // com.ss.avframework.engine.VideoSink
            public final void OnDiscardedFrame() {
            }

            @Override // com.ss.avframework.engine.VideoSink
            public final void onFrame(VideoFrame videoFrame) {
                C626110OaM c626110OaM = this.a;
                if (c626110OaM.e) {
                    c626110OaM.onFrame(videoFrame.getBuffer(), videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), videoFrame.getRotation(), videoFrame.getTimestampNs() / 1000);
                }
            }
        };
        this.d = r1;
        this.a.addVideoSink(r1);
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public final synchronized void release() {
        VideoMixer videoMixer = this.a;
        if (videoMixer != null) {
            videoMixer.removeVideoSink(this.d);
            this.a.setEnable(false);
            this.a.release();
            this.a = null;
        }
        C626120OaN c626120OaN = this.d;
        if (c626120OaN != null) {
            c626120OaN.release();
            this.d = null;
        }
    }

    @Override // com.ss.avframework.engine.VideoSource
    public final void adaptOutputFormat(int i, int i2, int i3) {
        super.adaptOutputFormat(i, i2, i3);
    }

    @Override // com.ss.avframework.capture.video.VideoCapturer
    public final void start(int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        if (this.a != null) {
            TEBundle tEBundle = new TEBundle();
            this.a.getParameter(tEBundle);
            tEBundle.setInt("vmixer_width", this.b);
            tEBundle.setInt("vmixer_height", this.c);
            this.a.setParameter(tEBundle);
            tEBundle.release();
            this.a.setEnable(true);
        }
        super.adaptOutputFormat(i, i2, i3);
        this.e = true;
    }
}
