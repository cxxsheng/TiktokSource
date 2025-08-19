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

/* renamed from: X.0HAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440780HAb implements WeakHandler.IHandler {
    public static volatile C440780HAb d;
    public static PthreadHandlerThreadV2 e;
    public volatile WeakHandler a;
    public final Object b = new Object();
    public final Set<Handler.Callback> c = new HashSet();

    public static C440780HAb LIZIZ() {
        if (d == null) {
            synchronized (C440780HAb.class) {
                if (d == null) {
                    d = new C440780HAb();
                }
            }
        }
        return d;
    }

    public C440780HAb() {
        if (e == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("UserEngagementThreadHandler");
            e = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
    }

    public final WeakHandler LIZ() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    WeakHandler weakHandler = new WeakHandler(e.getLooper(), this);
                    QmiHandler.setName2(weakHandler, "EngagementThreadHandler_getHandler_mHandler");
                    this.a = weakHandler;
                }
            }
        }
        return this.a;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        synchronized (this.c) {
            Iterator it = ((HashSet) this.c).iterator();
            while (it.hasNext()) {
                if (((Handler.Callback) it.next()).handleMessage(message)) {
                    return;
                }
            }
        }
    }

    public final void LIZJ(Runnable runnable, long j) {
        if (j <= 0) {
            if (Looper.myLooper() == LIZ().getLooper()) {
                runnable.run();
                return;
            } else {
                LIZ().post(runnable);
                return;
            }
        }
        LIZ().postDelayed(runnable, j);
    }
}
