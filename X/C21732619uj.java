package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.19uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21732619uj extends WeakReference<Object> {
    public static final ReferenceQueue<Object> LIZIZ = new ReferenceQueue<>();
    public static final Object LIZJ = new Object();
    public static final Set<C21732619uj> LIZLLL;
    public Runnable LIZ;

    static {
        TransmitThread transmitThread = new TransmitThread() { // from class: X.19uk
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                    throw null;
                } catch (Throwable th) {
                    StackCarrier.restore((IContextGetter) this);
                    throw th;
                }
            }

            public static void LIZLLL() {
                while (true) {
                    try {
                        C21732619uj c21732619uj = (C21732619uj) C21732619uj.LIZIZ.remove();
                        Object obj = C21732619uj.LIZJ;
                        synchronized (obj) {
                            Message.obtain(C21732919um.LIZ, 2, c21732619uj).sendToTarget();
                            obj.wait(500L);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.adblock.TTCleanupReference$1", "com_bytedance_lynx_webview_adblock_TTCleanupReference$1_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        };
        transmitThread.setDaemon(true);
        ThreadMethodProxy.start(transmitThread);
        LIZLLL = new HashSet();
    }

    public final void LIZ(int i) {
        Message messageObtain = Message.obtain(C21732919um.LIZ, i, this);
        if (Looper.myLooper() == messageObtain.getTarget().getLooper()) {
            messageObtain.getTarget().handleMessage(messageObtain);
            messageObtain.recycle();
        } else {
            messageObtain.sendToTarget();
        }
    }

    public C21732619uj(Object obj, RunnableC21698319pC runnableC21698319pC) {
        super(obj, LIZIZ);
        this.LIZ = runnableC21698319pC;
        LIZ(1);
    }
}
