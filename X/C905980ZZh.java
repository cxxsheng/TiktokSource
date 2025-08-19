package X;

import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0ZZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905980ZZh {
    public static volatile C905980ZZh LIZJ;
    public TransmitHandler LIZ;
    public HandlerThreadC906170Za0 LIZIZ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Za0, java.lang.Thread] */
    public static synchronized C905980ZZh LIZ() {
        if (LIZJ == null) {
            LIZJ = new C905980ZZh();
            C905980ZZh c905980ZZh = LIZJ;
            c905980ZZh.getClass();
            ?? r0 = new TransmitHandlerThread() { // from class: X.0Za0
                public CallbackRunnable _d_p;
            };
            c905980ZZh.LIZIZ = r0;
            ThreadMethodProxy.start(r0);
            Looper looper = c905980ZZh.LIZIZ.getLooper();
            if (looper != null) {
                TransmitHandler transmitHandler = new TransmitHandler(looper);
                QmiHandler.setName2(transmitHandler, "PlayerSingleHandler_init_mHandler");
                c905980ZZh.LIZ = transmitHandler;
            }
            return LIZJ;
        }
        return LIZJ;
    }
}
