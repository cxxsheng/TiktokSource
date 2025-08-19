package X;

import com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveStreamVideoDump;

/* renamed from: X.0Ob8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class RunnableC626590Ob8 implements Runnable {
    public final /* synthetic */ LiveStreamVideoDump a;

    public /* synthetic */ RunnableC626590Ob8(LiveStreamVideoDump liveStreamVideoDump) {
        this.a = liveStreamVideoDump;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.restartVideoCaptureAndPushStream();
    }
}
