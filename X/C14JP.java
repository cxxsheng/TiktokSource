package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.util.Preconditions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.14JP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14JP {
    public static final Object LIZ = new Object();
    public static final Object LIZIZ = new Object();
    public static final LinkedList<Runnable> LIZJ = new LinkedList<>();
    public static Handler LIZLLL = null;
    public static final LinkedList<Runnable> LJ = new LinkedList<>();
    public static final boolean LJFF = true;

    public static boolean LIZIZ() {
        boolean z;
        synchronized (LIZ) {
            if (!LJ.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    static {
        new Object() { // from class: X.0HJv
            {
                try {
                    Preconditions.LIZIZ(16, 1, 31, "numBuckets");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sp.exp36", "<i", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }

    public static Handler LIZ() {
        Handler handler;
        synchronized (LIZ) {
            if (LIZLLL == null) {
                FakeHandlerThread fakeHandlerThread = new FakeHandlerThread("queued-work-looper", -2);
                ThreadMethodProxy.start(fakeHandlerThread);
                final Looper looper = fakeHandlerThread.getLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.14JO
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LJI(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    public static void LJI(Message message) {
                        LinkedList linkedList;
                        if (message.what == 1) {
                            synchronized (C14JP.LIZIZ) {
                                synchronized (C14JP.LIZ) {
                                    LinkedList<Runnable> linkedList2 = C14JP.LJ;
                                    linkedList = (LinkedList) linkedList2.clone();
                                    linkedList2.clear();
                                    HandlerMethodProxy.removeMessages(C14JP.LIZ(), 1);
                                }
                                if (linkedList.size() > 0) {
                                    Iterator it = linkedList.iterator();
                                    while (it.hasNext()) {
                                        ((Runnable) it.next()).run();
                                    }
                                }
                            }
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "QueuedWork_getHandler");
                LIZLLL = HandlerHub.createHandler((C14JO) transmitHandler);
            }
            handler = LIZLLL;
        }
        return handler;
    }

    public static void LIZJ(C14JX c14jx, boolean z) {
        Handler handlerLIZ = LIZ();
        synchronized (LIZ) {
            LJ.add(c14jx);
            if (!z || !LJFF) {
                handlerLIZ.sendEmptyMessage(1);
            } else {
                handlerLIZ.sendEmptyMessageDelayed(1, 100L);
            }
        }
    }
}
