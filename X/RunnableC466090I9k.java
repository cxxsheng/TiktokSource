package X;

import com.bytedance.bdinstall.BaseWorker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.0I9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC466090I9k implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseWorker a;
    public final /* synthetic */ C0I9X b;

    @Override // java.lang.Runnable
    public final void run() {
        C466050I9g c466050I9g = this.b.a;
        if (c466050I9g.LJJ) {
            BaseWorker baseWorker = this.a;
            InterfaceC438240H0h interfaceC438240H0h = baseWorker.LJI;
            if (interfaceC438240H0h != null) {
                baseWorker.LJI = null;
                C0I9X.n.LIZIZ(c466050I9g.LIZJ).LIZIZ(interfaceC438240H0h);
            }
            C0IBE c0ibeLJIIIZ = this.a.LJIIIZ();
            C0I9X c0i9x = this.b;
            BaseWorker baseWorker2 = this.a;
            c0i9x.getClass();
            C0I9X.LIZLLL(c0ibeLJIIIZ, baseWorker2);
            BaseWorker baseWorker3 = this.a;
            if (baseWorker3.LJFF) {
                return;
            }
            if (!c0ibeLJIIIZ.LIZ) {
                baseWorker3.LJ();
                if (c0ibeLJIIIZ.LIZIZ == 1) {
                    InterfaceC438240H0h interfaceC438240H0h2 = new InterfaceC438240H0h() { // from class: X.0I9m
                        @Override // X.InterfaceC438240H0h
                        public final void LIZ() {
                            RunnableC466090I9k runnableC466090I9k = this.LIZ;
                            if (QmiHandler.hasMessages2(runnableC466090I9k.b.c, 1235, runnableC466090I9k.a)) {
                                RunnableC466090I9k runnableC466090I9k2 = this.LIZ;
                                QmiHandler.removeMessages2(runnableC466090I9k2.b.c, 1235, runnableC466090I9k2.a);
                                RunnableC466090I9k runnableC466090I9k3 = this.LIZ;
                                runnableC466090I9k3.b.c.obtainMessage(1235, runnableC466090I9k3.a).sendToTarget();
                            }
                            RunnableC466090I9k runnableC466090I9k4 = this.LIZ;
                            runnableC466090I9k4.a.LJI = null;
                            C0I9X.n.LIZIZ(runnableC466090I9k4.b.a.LIZJ).LIZIZ(this);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("remove observer ");
                            sb.append(this.LIZ.a);
                            sb.append(", ");
                            sb.append(this);
                            C0I9Q.LIZLLL(StringBuilderCache.release(sb));
                        }
                    };
                    this.a.LJI = interfaceC438240H0h2;
                    C438210H0e c438210H0eLIZIZ = C0I9X.n.LIZIZ(this.b.a.LIZJ);
                    synchronized (c438210H0eLIZIZ) {
                        c438210H0eLIZIZ.LIZ.add(new WeakReference<>(interfaceC438240H0h2));
                        c438210H0eLIZIZ.LIZ();
                    }
                }
            }
            TransmitHandler transmitHandler = this.b.c;
            transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(1235, this.a), c0ibeLJIIIZ.LIZJ);
            return;
        }
        C0IBE c0ibeLJIIIZ2 = this.a.LJIIIZ();
        C0I9X c0i9x2 = this.b;
        BaseWorker baseWorker4 = this.a;
        c0i9x2.getClass();
        C0I9X.LIZLLL(c0ibeLJIIIZ2, baseWorker4);
        BaseWorker baseWorker5 = this.a;
        if (!baseWorker5.LJFF) {
            TransmitHandler transmitHandler2 = this.b.c;
            transmitHandler2.sendMessageDelayed(transmitHandler2.obtainMessage(1235, baseWorker5), c0ibeLJIIIZ2.LIZJ);
        }
    }

    public RunnableC466090I9k(C0I9X c0i9x, BaseWorker baseWorker) {
        this.b = c0i9x;
        this.a = baseWorker;
    }
}
