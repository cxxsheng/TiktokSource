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

/* renamed from: X.0H2A, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2A extends TransmitHandlerThread {
    public static volatile C0H2A f;
    public CallbackRunnable _d_p;
    public volatile TransmitHandler b;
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

    public C0H2A() {
        super("TeaThread");
        this.c = new Object();
        this.d = false;
        this.e = new LinkedList<>();
    }

    public static C0H2A LJFF() {
        if (f == null) {
            synchronized (C0H2A.class) {
                if (f == null) {
                    f = new C0H2A();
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
                    Runnable runnable = (Runnable) it.next();
                    if (runnable != null) {
                        LJI().post(runnable);
                    }
                }
            }
        }
    }

    public final Handler LJI() {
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

    public final void removeCallbacks(Runnable runnable) {
        QmiHandler.removeCallbacks2(LJI(), runnable);
    }

    public final void LJ(Runnable runnable) {
        if (this.d) {
            LJI().postDelayed(runnable, 0L);
            return;
        }
        synchronized (this.c) {
            if (this.d) {
                LJI().postDelayed(runnable, 0L);
            } else {
                if (this.e.size() > 1000) {
                    this.e.poll();
                }
                this.e.add(runnable);
            }
        }
    }
}
