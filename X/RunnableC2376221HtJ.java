package X;

import android.os.Message;
import android.os.SystemClock;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.1HtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class RunnableC2376221HtJ implements Runnable {
    public CallbackRunnable _d_p;
    public final ArrayList<C2376211HtI> a = new ArrayList<>();
    public final ArrayList<C2376211HtI> b = new ArrayList<>();
    public final ArrayList<C2376211HtI> c = new ArrayList<>();
    public final ArrayList<C2376211HtI> d = new ArrayList<>();
    public final ArrayList<C2376211HtI> e = new ArrayList<>();
    public final ArrayList<C2376211HtI> f = new ArrayList<>();
    public final C657580Pk1 g = C657580Pk1.LIZJ();
    public final C2376241HtL h = C2376241HtL.LIZLLL.get();
    public boolean i;
    public final boolean j;

    public final void LIZ() {
        if (!this.i) {
            if (this.j) {
                C2376241HtL c2376241HtL = this.h;
                c2376241HtL.getClass();
                long j = c2376241HtL.LIZJ / 1000000;
                C2376311HtS c2376311HtS = c2376241HtL.LIZIZ[2];
                C2376241HtL c2376241HtL2 = c2376311HtS.LIZIZ;
                C2376291HtQ c2376291HtQ = c2376241HtL2.LIZ;
                if (c2376291HtQ == null) {
                    c2376291HtQ = new C2376291HtQ();
                } else {
                    c2376241HtL2.LIZ = c2376291HtQ.LIZ;
                    c2376291HtQ.LIZ = null;
                }
                c2376291HtQ.LIZIZ = j;
                c2376291HtQ.LIZJ = this;
                c2376291HtQ.LIZLLL = null;
                C2376291HtQ c2376291HtQ2 = c2376311HtS.LIZ;
                if (c2376291HtQ2 == null) {
                    c2376311HtS.LIZ = c2376291HtQ;
                } else if (j < c2376291HtQ2.LIZIZ) {
                    c2376291HtQ.LIZ = c2376291HtQ2;
                    c2376311HtS.LIZ = c2376291HtQ;
                } else {
                    while (true) {
                        C2376291HtQ c2376291HtQ3 = c2376291HtQ2.LIZ;
                        if (c2376291HtQ3 == null) {
                            break;
                        }
                        if (j < c2376291HtQ3.LIZIZ) {
                            c2376291HtQ.LIZ = c2376291HtQ3;
                            break;
                        }
                        c2376291HtQ2 = c2376291HtQ3;
                    }
                    c2376291HtQ2.LIZ = c2376291HtQ;
                }
            } else {
                C657580Pk1 c657580Pk1 = this.g;
                c657580Pk1.getClass();
                synchronized (c657580Pk1.LIZLLL) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    long j2 = 0 + jUptimeMillis;
                    c657580Pk1.LJII[2].LIZ(j2, this);
                    if (j2 > jUptimeMillis) {
                        Message messageObtainMessage = c657580Pk1.LJ.obtainMessage(2, this);
                        messageObtainMessage.arg1 = 2;
                        c657580Pk1.LJ.sendMessageAtTime(messageObtainMessage, j2);
                    } else {
                        c657580Pk1.LIZLLL(jUptimeMillis);
                    }
                }
            }
            this.i = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2376221HtJ.run():void");
    }

    public RunnableC2376221HtJ(boolean z) {
        this.j = false;
        this.j = z;
    }
}
