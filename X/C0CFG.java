package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.opengl.RenderVideoSink;

/* renamed from: X.0CFG, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFG implements Runnable {
    public static final C0CFG a = new C0CFG();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        TransmitHandler transmitHandler;
        if (C0CFH.LJFF) {
            RenderVideoSink renderVideoSink = C0CFH.LIZIZ;
            if (renderVideoSink != null) {
                renderVideoSink.pushVideoFrame(0, false, 0, 0, 0, null, System.currentTimeMillis() * 1000);
            }
            C0CFG c0cfg = C0CFH.LIZJ;
            if (c0cfg != null && (transmitHandler = C0CFH.LIZ) != null) {
                transmitHandler.postDelayed(c0cfg, 1000 / C0CFH.LJ);
            }
        }
    }
}
