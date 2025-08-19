package X;

import com.ss.bytertc.engine.video.IVideoFrame;

/* renamed from: X.0P5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class RunnableC643500P5t implements Runnable {
    public final /* synthetic */ IVideoFrame a;

    public /* synthetic */ RunnableC643500P5t(IVideoFrame iVideoFrame) {
        this.a = iVideoFrame;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.releaseRef();
    }
}
