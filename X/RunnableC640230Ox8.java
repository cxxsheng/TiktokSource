package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.video.IVideoFrame;

/* renamed from: X.0Ox8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC640230Ox8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IVideoFrame a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.releaseRef();
    }

    public RunnableC640230Ox8(IVideoFrame iVideoFrame) {
        this.a = iVideoFrame;
    }
}
