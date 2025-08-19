package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.util.AnimaXLog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.1Gy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353731Gy8 extends PhantomReference<Object> {
    public static final ReferenceQueue<Object> LIZJ = new ReferenceQueue<>();
    public static final Object LIZLLL = new Object();
    public static final Set<C2353731Gy8> LJ;
    public static final Set<C2353731Gy8> LJFF;
    public static final ConcurrentLinkedQueue LJI;
    public final boolean LIZ;
    public Runnable LIZIZ;

    static {
        TransmitThread transmitThread = new TransmitThread() { // from class: X.1Gy7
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
                        C2353731Gy8 c2353731Gy8 = (C2353731Gy8) C2353731Gy8.LIZJ.remove();
                        Object obj = C2353731Gy8.LIZLLL;
                        synchronized (obj) {
                            if (!c2353731Gy8.LIZ) {
                                C2353731Gy8.LJI.offer(c2353731Gy8);
                            } else {
                                Message.obtain(C2353711Gy6.LIZ, 2, c2353731Gy8).sendToTarget();
                                obj.wait(500L);
                            }
                            while (true) {
                                C2353731Gy8 c2353731Gy82 = (C2353731Gy8) C2353731Gy8.LJI.poll();
                                if (c2353731Gy82 == null) {
                                    break;
                                } else {
                                    c2353731Gy82.LIZIZ(C2353731Gy8.LJFF);
                                }
                            }
                        }
                    } catch (Exception e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Queue remove exception:");
                        sb.append(e.toString());
                        AnimaXLog.LIZ("CleanupReference", StringBuilderCache.release(sb));
                    }
                }
            }
        };
        transmitThread.setDaemon(true);
        ThreadMethodProxy.start(transmitThread);
        LJ = new HashSet();
        LJFF = ConcurrentHashMap.newKeySet();
        LJI = new ConcurrentLinkedQueue();
    }

    public final void LIZIZ(Set<C2353731Gy8> set) {
        if (!set.remove(this)) {
            return;
        }
        Runnable runnable = this.LIZIZ;
        this.LIZIZ = null;
        if (runnable != null) {
            runnable.run();
        }
        clear();
    }

    public final void LIZ(int i) {
        Message messageObtain = Message.obtain(C2353711Gy6.LIZ, i, this);
        if (Looper.myLooper() == messageObtain.getTarget().getLooper()) {
            messageObtain.getTarget().handleMessage(messageObtain);
            messageObtain.recycle();
        } else {
            messageObtain.sendToTarget();
        }
    }

    public C2353731Gy8(Object obj, Runnable runnable, boolean z) {
        super(obj, LIZJ);
        this.LIZIZ = runnable;
        this.LIZ = z;
        if (!z) {
            LJFF.add(this);
        } else {
            LIZ(1);
        }
    }
}
