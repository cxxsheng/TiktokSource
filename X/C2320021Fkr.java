package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1Fkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320021Fkr {
    public static volatile C2320021Fkr LIZLLL;
    public final TransmitHandler LIZ;
    public final List<InterfaceC2320041Fkt> LIZIZ;
    public final Map<String, C2320001Fkp> LIZJ;

    public static C2320021Fkr LIZ() {
        if (LIZLLL == null) {
            synchronized (C2320021Fkr.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C2320021Fkr();
                }
            }
        }
        return LIZLLL;
    }

    public C2320021Fkr() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MorpheusStateManager_<init>_mMainHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new CopyOnWriteArrayList();
        this.LIZJ = new HashMap();
    }

    public final void LIZJ(C2320001Fkp c2320001Fkp) {
        if (c2320001Fkp.LIZ == null) {
            return;
        }
        synchronized (this.LIZJ) {
            if (((C2320001Fkp) ((HashMap) this.LIZJ).get(c2320001Fkp.LIZ)) != null) {
                LIZLLL(c2320001Fkp);
            }
        }
    }

    public final void LIZIZ(C2320001Fkp c2320001Fkp) {
        if (c2320001Fkp.LIZ == null) {
            return;
        }
        synchronized (this.LIZJ) {
            C2320001Fkp c2320001Fkp2 = (C2320001Fkp) ((HashMap) this.LIZJ).get(c2320001Fkp.LIZ);
            if (c2320001Fkp2 != null) {
                c2320001Fkp2.LIZJ = c2320001Fkp.LIZJ;
                c2320001Fkp2.LIZIZ = c2320001Fkp.LIZIZ;
                c2320001Fkp2.LJI = c2320001Fkp.LJI;
                c2320001Fkp2.LJIIIIZZ = c2320001Fkp.LJIIIIZZ;
                c2320001Fkp2.LJII = c2320001Fkp.LJII;
                c2320001Fkp2.LJ = c2320001Fkp.LJ;
                c2320001Fkp2.LIZLLL = c2320001Fkp.LIZLLL;
            }
        }
    }

    public final void LIZLLL(final C2320001Fkp c2320001Fkp) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(this.LIZ.getLooper())) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC2320041Fkt) it.next()).LIZ(c2320001Fkp);
            }
            return;
        }
        this.LIZ.post(new Runnable() { // from class: X.1Fks
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2320021Fkr c2320021Fkr = this.b;
                C2320001Fkp c2320001Fkp2 = c2320001Fkp;
                Iterator it2 = ((CopyOnWriteArrayList) c2320021Fkr.LIZIZ).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC2320041Fkt) it2.next()).LIZ(c2320001Fkp2);
                }
            }
        });
    }
}
