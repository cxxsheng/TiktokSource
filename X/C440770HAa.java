package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0HAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440770HAa implements WeakHandler.IHandler {
    public static volatile C440770HAa c;
    public static PthreadHandlerThreadV2 d;
    public final WeakHandler a;
    public final Set<Handler.Callback> b = new HashSet();

    public final Looper LIZIZ() {
        return d.getLooper();
    }

    public static C440770HAa LIZJ() {
        if (c == null) {
            synchronized (C440770HAa.class) {
                if (c == null) {
                    c = new C440770HAa();
                }
            }
        }
        return c;
    }

    public C440770HAa() {
        if (d == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PushThreadHandler");
            d = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        WeakHandler weakHandler = new WeakHandler(d.getLooper(), this);
        QmiHandler.setName2(weakHandler, "PushThreadHandlerManager_<init>_mHandler");
        this.a = weakHandler;
    }

    public final void LIZLLL(Runnable runnable) {
        LJ(runnable, 0L);
    }

    public final void LIZ(Handler.Callback callback) {
        synchronized (this.b) {
            ((HashSet) this.b).add(callback);
        }
    }

    public final void LJFF(Handler.Callback callback) {
        synchronized (this.b) {
            ((HashSet) this.b).remove(callback);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        synchronized (this.b) {
            Iterator it = ((HashSet) this.b).iterator();
            while (it.hasNext()) {
                if (((Handler.Callback) it.next()).handleMessage(message)) {
                    return;
                }
            }
        }
    }

    public final void LJ(Runnable runnable, long j) {
        if (j <= 0) {
            if (Looper.myLooper() == this.a.getLooper()) {
                runnable.run();
                return;
            } else {
                this.a.post(runnable);
                return;
            }
        }
        this.a.postDelayed(runnable, j);
    }
}
