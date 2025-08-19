package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qmi.handler.monitor.IMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0iaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252250iaC {
    public volatile boolean LIZ;
    public volatile List<IMonitor> LIZIZ;
    public volatile List<IMonitor> LIZJ;
    public volatile int LIZLLL;
    public volatile int LJ;
    public volatile InterfaceC660602bB LJFF;

    public final void LJFF(IMonitor iMonitor) {
        if (iMonitor == null) {
            return;
        }
        synchronized (this) {
            if (iMonitor.LJ() != IMonitor.WorkType.MAIN_THREAD) {
                if (this.LIZIZ == null) {
                    this.LIZIZ = new ArrayList();
                }
                this.LIZIZ.add(iMonitor);
                this.LIZLLL++;
            }
            if (this.LIZJ == null) {
                this.LIZJ = new ArrayList();
            }
            this.LIZJ.add(iMonitor);
            this.LJ++;
        }
    }

    public final void LIZJ(Handler handler, Message message) {
        if (this.LJ > 0) {
            if (handler.getLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((IMonitor) it.next()).LIZLLL(handler, message);
                }
            } else if (this.LIZLLL > 0) {
                Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
                while (it2.hasNext()) {
                    ((IMonitor) it2.next()).LIZLLL(handler, message);
                }
            }
        }
    }

    public final boolean LIZ(QmiHandler qmiHandler, Message message, long j) {
        C1252270iaE c1252270iaE;
        if (!this.LIZ || !qmiHandler.mainHandler() || this.LJFF == null) {
            return false;
        }
        C1252260iaD c1252260iaD = ((C1252290iaG) this.LJFF).LIZ;
        c1252260iaD.getClass();
        qmiHandler.preEnqueueMessage(message);
        synchronized (C1252270iaE.LJIIJ) {
            c1252270iaE = C1252270iaE.LJIIJJI;
            if (c1252270iaE != null) {
                C1252270iaE.LJIIJJI = c1252270iaE.LJIIIIZZ;
                c1252270iaE.LJIIIIZZ = null;
                c1252270iaE.LJIIIZ = 0;
                C1252270iaE.LJIIL--;
            } else {
                c1252270iaE = new C1252270iaE();
            }
        }
        c1252270iaE.LIZ = message;
        c1252270iaE.LIZIZ = (QmiHandler) message.getTarget();
        c1252270iaE.LIZJ = message.what;
        c1252270iaE.LIZLLL = message.arg1;
        c1252270iaE.LJ = message.arg2;
        c1252270iaE.LJFF = message.getCallback();
        c1252270iaE.LJI = message.obj;
        c1252270iaE.LJII = j;
        c1252270iaE.LJIIIZ = 0;
        c1252260iaD.LIZ(c1252270iaE, j);
        return true;
    }

    public final void LIZIZ(Handler handler, Message message, long j) {
        if (this.LJ > 0) {
            if (handler.getLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((IMonitor) it.next()).LIZIZ(handler, message, j);
                }
            } else if (this.LIZLLL > 0) {
                Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
                while (it2.hasNext()) {
                    ((IMonitor) it2.next()).LIZIZ(handler, message, j);
                }
            }
        }
    }

    public final void LIZLLL(int i, Handler handler, int i2, Runnable runnable, Object obj) {
        if (this.LJ > 0) {
            if (handler.getLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((IMonitor) it.next()).LIZJ(i, handler, i2, runnable, obj);
                }
            } else if (this.LIZLLL > 0) {
                Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
                while (it2.hasNext()) {
                    ((IMonitor) it2.next()).LIZJ(i, handler, i2, runnable, obj);
                }
            }
        }
    }

    public final boolean LJ(int i, QmiHandler qmiHandler, int i2, Runnable runnable, Object obj) {
        if (!this.LIZ || !qmiHandler.mainHandler() || this.LJFF == null) {
            return false;
        }
        C1252260iaD c1252260iaD = ((C1252290iaG) this.LJFF).LIZ;
        c1252260iaD.getClass();
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                synchronized (c1252260iaD) {
                    for (C1252270iaE c1252270iaE = c1252260iaD.LIZJ; c1252270iaE != null; c1252270iaE = c1252270iaE.LJIIIIZZ) {
                        if (c1252270iaE.LIZIZ == qmiHandler && c1252270iaE.LJFF == runnable) {
                            return true;
                        }
                    }
                    return false;
                }
            }
            return c1252260iaD.LIZIZ(qmiHandler, i2, obj);
        }
        return c1252260iaD.LIZIZ(qmiHandler, i2, null);
    }

    public final boolean LJI(int i, QmiHandler qmiHandler, int i2, Runnable runnable, Object obj) {
        boolean z = false;
        if (this.LIZ && qmiHandler.mainHandler() && this.LJFF != null) {
            C1252260iaD c1252260iaD = ((C1252290iaG) this.LJFF).LIZ;
            c1252260iaD.getClass();
            z = true;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                synchronized (c1252260iaD) {
                                    C1252270iaE c1252270iaE = c1252260iaD.LIZJ;
                                    while (c1252270iaE != null) {
                                        if (c1252270iaE.LIZIZ == qmiHandler && (obj == null || c1252270iaE.LJI == obj)) {
                                            C1252270iaE c1252270iaE2 = c1252270iaE.LJIIIIZZ;
                                            c1252260iaD.LIZJ = c1252270iaE2;
                                            c1252270iaE.LIZ();
                                            c1252260iaD.LJ--;
                                            c1252270iaE = c1252270iaE2;
                                        } else {
                                            while (true) {
                                                C1252270iaE c1252270iaE3 = c1252270iaE.LJIIIIZZ;
                                                if (c1252270iaE3 == null) {
                                                    break;
                                                }
                                                if (c1252270iaE3.LIZIZ == qmiHandler && (obj == null || c1252270iaE3.LJI == obj)) {
                                                    C1252270iaE c1252270iaE4 = c1252270iaE3.LJIIIIZZ;
                                                    c1252270iaE3.LIZ();
                                                    c1252270iaE.LJIIIIZZ = c1252270iaE4;
                                                    c1252260iaD.LJ--;
                                                } else {
                                                    c1252270iaE = c1252270iaE3;
                                                    if (c1252270iaE == null) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        } else {
                            c1252260iaD.LJFF(qmiHandler, runnable, obj);
                            return true;
                        }
                    } else {
                        c1252260iaD.LJFF(qmiHandler, runnable, null);
                        return true;
                    }
                } else {
                    c1252260iaD.LJ(qmiHandler, i2, obj);
                    return true;
                }
            } else {
                c1252260iaD.LJ(qmiHandler, i2, null);
            }
        }
        return z;
    }
}
