package X;

import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.0H2B, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2B extends TransmitHandlerThread {
    public static volatile C0H2B f;
    public CallbackRunnable _d_p;
    public TransmitHandler b;
    public final Object c;
    public volatile boolean d;
    public final LinkedList<Runnable> e;

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public C0H2B() {
        super("TeaThread");
        this.c = new Object();
        this.d = false;
        this.e = new LinkedList<>();
    }

    public static C0H2B LJI() {
        if (f == null) {
            synchronized (C0H2B.class) {
                if (f == null) {
                    f = new C0H2B();
                    C21657219iZ.LIZ(f);
                    ThreadMethodProxy.start(f);
                }
            }
        }
        return f;
    }

    public final void LIZLLL() {
        super.onLooperPrepared();
        synchronized (this.c) {
            this.d = true;
            ArrayList arrayList = new ArrayList(this.e);
            this.e.clear();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    post((Runnable) it.next());
                }
            }
        }
    }

    public final Handler LJII() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(getLooper());
                    QmiHandler.setName2(transmitHandler, "TeaThread_getTeaHandler_mHandler");
                    this.b = transmitHandler;
                }
            }
        }
        return this.b;
    }

    public final void LJ(Runnable runnable) {
        LJFF(0L, runnable);
    }

    public final void removeCallbacks(Runnable runnable) {
        QmiHandler.removeCallbacks2(LJII(), runnable);
    }

    public final void post(Runnable runnable) {
        if (runnable != null) {
            LJII().post(runnable);
        }
    }

    public C0H2B(int i) {
        super("user_profile_thread");
        this.c = new Object();
        this.d = false;
        this.e = new LinkedList<>();
    }

    public final void LJFF(long j, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (this.d) {
            LJII().postDelayed(runnable, j);
            return;
        }
        synchronized (this.c) {
            if (this.d) {
                LJII().postDelayed(runnable, j);
            } else {
                if (this.e.size() > 1000) {
                    this.e.poll();
                }
                this.e.add(runnable);
            }
        }
    }
}
