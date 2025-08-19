package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0iaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252260iaD {
    public final int LIZ;
    public final byte[] LIZIZ = new byte[0];
    public C1252270iaE LIZJ;
    public boolean LIZLLL;
    public volatile int LJ;

    public final void LIZLLL() {
        int i = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nativeWake: ");
        sb.append(this.LJ);
        sb.append(" msg wait wake..");
        C666702cA.LIZ(i, StringBuilderCache.release(sb));
        synchronized (this.LIZIZ) {
            this.LIZIZ.notifyAll();
        }
    }

    public C1252260iaD(int i) {
        this.LIZ = i;
    }

    public final void LIZJ(long j) {
        if (j == 0) {
            int i = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nativePollOnce: (");
            sb.append(j);
            sb.append("ms), go loop...");
            C666702cA.LIZ(i, StringBuilderCache.release(sb));
            return;
        }
        try {
            synchronized (this.LIZIZ) {
                if (j >= 0) {
                    int i2 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("nativePollOnce: wait (");
                    sb2.append(j);
                    sb2.append("ms) for wake...");
                    C666702cA.LIZ(i2, StringBuilderCache.release(sb2));
                    this.LIZIZ.wait(j);
                } else {
                    int i3 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("nativePollOnce: (");
                    sb3.append(j);
                    sb3.append("ms), wait for wake...");
                    C666702cA.LIZ(i3, StringBuilderCache.release(sb3));
                    this.LIZIZ.wait();
                }
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.qmi.ha.sch4.QmiQueue", "nativePollOnce", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZ(C1252270iaE c1252270iaE, long j) {
        boolean z;
        boolean z2;
        String str;
        C1252270iaE c1252270iaE2;
        synchronized (this) {
            int i = c1252270iaE.LJIIIZ | 1;
            c1252270iaE.LJIIIZ = i;
            c1252270iaE.LJII = j;
            C1252270iaE c1252270iaE3 = this.LIZJ;
            if (c1252270iaE3 != null && j != 0 && j >= c1252270iaE3.LJII) {
                z2 = false;
                if (this.LIZLLL && c1252270iaE3.LIZIZ == null && (i & 2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                while (true) {
                    c1252270iaE2 = c1252270iaE3.LJIIIIZZ;
                    if (c1252270iaE2 == null || j < c1252270iaE2.LJII) {
                        break;
                    }
                    if (z && (c1252270iaE2.LJIIIZ & 2) != 0) {
                        z = false;
                    }
                    c1252270iaE3 = c1252270iaE2;
                }
                c1252270iaE.LJIIIIZZ = c1252270iaE2;
                c1252270iaE3.LJIIIIZZ = c1252270iaE;
            } else {
                c1252270iaE.LJIIIIZZ = c1252270iaE3;
                this.LIZJ = c1252270iaE;
                z = this.LIZLLL;
                z2 = true;
            }
            int i2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enqueue[");
            int i3 = this.LJ + 1;
            this.LJ = i3;
            sb.append(i3);
            sb.append("][");
            if (!z2) {
                str = "M";
            } else {
                str = "H";
            }
            sb.append(str);
            sb.append("]: ");
            sb.append(c1252270iaE);
            C666702cA.LIZ(i2, StringBuilderCache.release(sb));
            if (z) {
                LIZLLL();
            }
        }
    }

    public final boolean LIZIZ(Handler handler, int i, Object obj) {
        if (handler == null) {
            return false;
        }
        synchronized (this) {
            for (C1252270iaE c1252270iaE = this.LIZJ; c1252270iaE != null; c1252270iaE = c1252270iaE.LJIIIIZZ) {
                if (c1252270iaE.LIZIZ == handler && c1252270iaE.LIZJ == i && (obj == null || c1252270iaE.LJI == obj)) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void LJ(Handler handler, int i, Object obj) {
        if (handler == null) {
            return;
        }
        synchronized (this) {
            C1252270iaE c1252270iaE = this.LIZJ;
            while (c1252270iaE != null) {
                if (c1252270iaE.LIZIZ == handler && c1252270iaE.LIZJ == i && (obj == null || c1252270iaE.LJI == obj)) {
                    C1252270iaE c1252270iaE2 = c1252270iaE.LJIIIIZZ;
                    this.LIZJ = c1252270iaE2;
                    c1252270iaE.LIZ();
                    this.LJ--;
                    c1252270iaE = c1252270iaE2;
                } else {
                    while (true) {
                        C1252270iaE c1252270iaE3 = c1252270iaE.LJIIIIZZ;
                        if (c1252270iaE3 == null) {
                            break;
                        }
                        if (c1252270iaE3.LIZIZ == handler && c1252270iaE3.LIZJ == i && (obj == null || c1252270iaE3.LJI == obj)) {
                            C1252270iaE c1252270iaE4 = c1252270iaE3.LJIIIIZZ;
                            c1252270iaE3.LIZ();
                            c1252270iaE.LJIIIIZZ = c1252270iaE4;
                            this.LJ--;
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
    }

    public final void LJFF(Handler handler, Runnable runnable, Object obj) {
        if (handler != null && runnable != null) {
            synchronized (this) {
                C1252270iaE c1252270iaE = this.LIZJ;
                while (c1252270iaE != null) {
                    if (c1252270iaE.LIZIZ == handler && c1252270iaE.LJFF == runnable && (obj == null || c1252270iaE.LJI == obj)) {
                        C1252270iaE c1252270iaE2 = c1252270iaE.LJIIIIZZ;
                        this.LIZJ = c1252270iaE2;
                        c1252270iaE.LIZ();
                        this.LJ--;
                        c1252270iaE = c1252270iaE2;
                    } else {
                        while (true) {
                            C1252270iaE c1252270iaE3 = c1252270iaE.LJIIIIZZ;
                            if (c1252270iaE3 == null) {
                                break;
                            }
                            if (c1252270iaE3.LIZIZ == handler && c1252270iaE3.LJFF == runnable && (obj == null || c1252270iaE3.LJI == obj)) {
                                C1252270iaE c1252270iaE4 = c1252270iaE3.LJIIIIZZ;
                                c1252270iaE3.LIZ();
                                c1252270iaE.LJIIIIZZ = c1252270iaE4;
                                this.LJ--;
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
        }
    }
}
