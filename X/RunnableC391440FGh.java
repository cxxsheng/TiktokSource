package X;

import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0FGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class RunnableC391440FGh implements InterfaceC2386311IMw, C0F0T, Runnable, Choreographer.FrameCallback {
    public static long k;
    public CallbackRunnable _d_p;
    public final C0F0S a;
    public final SubcomposeLayoutState b;
    public final C388080F3j c;
    public final View d;
    public long f;
    public long g;
    public boolean h;
    public boolean j;
    public final C392820FLp<C391450FGi> e = new C392820FLp<>(new C391450FGi[16]);
    public final Choreographer i = Choreographer.getInstance();

    @Override // X.InterfaceC2386311IMw
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZLLL() {
        this.a.LIZ = this;
        this.j = true;
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZIZ() {
        this.j = false;
        this.a.LIZ = null;
        TimonTransmit.android_view_View_removeCallbacks(this.d, this);
        this.i.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2 = false;
        if (!this.e.LJIIIZ() && this.h && this.j && this.d.getWindowVisibility() == 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(this.d.getDrawingTime()) + k;
            if (System.nanoTime() > nanos) {
                z = true;
            } else {
                z = false;
            }
            boolean z3 = false;
            while (true) {
                if (this.e.LJIIJ()) {
                    if (z3) {
                        break;
                    }
                    C391450FGi c391450FGi = this.e.a[z2 ? 1 : 0];
                    C0F2J c0f2jInvoke = this.c.LIZIZ.invoke();
                    if (!c391450FGi.LIZLLL) {
                        int itemCount = c0f2jInvoke.getItemCount();
                        int i = c391450FGi.LIZ;
                        if (i >= 0 && i < itemCount) {
                            if (c391450FGi.LIZJ == null) {
                                Trace.beginSection("compose:lazylist:prefetch:compose");
                                try {
                                    long jNanoTime = System.nanoTime();
                                    if (this.f + jNanoTime >= nanos && !z) {
                                        z3 = true;
                                    } else {
                                        Object key = c0f2jInvoke.getKey(c391450FGi.LIZ);
                                        c391450FGi.LIZJ = this.b.LIZ().LIZLLL(key, this.c.LIZ(c391450FGi.LIZ, key, c0f2jInvoke.LIZJ(c391450FGi.LIZ)));
                                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                                        long j = this.f;
                                        if (j != 0) {
                                            long j2 = 4;
                                            jNanoTime2 = (jNanoTime2 / j2) + ((j / j2) * 3);
                                        }
                                        this.f = jNanoTime2;
                                        z = false;
                                        z3 = false;
                                    }
                                } finally {
                                }
                            } else {
                                Trace.beginSection("compose:lazylist:prefetch:measure");
                                try {
                                    long jNanoTime3 = System.nanoTime();
                                    if (this.g + jNanoTime3 >= nanos && !z) {
                                        z3 = true;
                                    } else {
                                        InterfaceC391460FGj interfaceC391460FGj = c391450FGi.LIZJ;
                                        Intrinsics.checkNotNull(interfaceC391460FGj);
                                        int iLIZ = interfaceC391460FGj.LIZ();
                                        for (int i2 = 0; i2 < iLIZ; i2++) {
                                            interfaceC391460FGj.LIZIZ(i2, c391450FGi.LIZIZ);
                                        }
                                        long jNanoTime4 = System.nanoTime() - jNanoTime3;
                                        long j3 = this.g;
                                        if (j3 != 0) {
                                            long j4 = 4;
                                            jNanoTime4 = (jNanoTime4 / j4) + ((j3 / j4) * 3);
                                        }
                                        this.g = jNanoTime4;
                                        z2 = false;
                                        this.e.LJIIL(0);
                                        z3 = false;
                                        z = false;
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                    this.e.LJIIL(0);
                    z2 = false;
                } else if (!z3) {
                    this.h = z2;
                    return;
                }
            }
            this.i.postFrameCallback(this);
            return;
        }
        this.h = false;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.j) {
            TimonTransmit.android_view_View_post(this.d, this);
        }
    }

    @Override // X.C0F0T
    public final C391450FGi LIZ(int i, long j) {
        C391450FGi c391450FGi = new C391450FGi(j, i);
        this.e.LIZIZ(c391450FGi);
        if (!this.h) {
            this.h = true;
            TimonTransmit.android_view_View_post(this.d, this);
        }
        return c391450FGi;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RunnableC391440FGh(X.C0F0S r6, androidx.compose.ui.layout.SubcomposeLayoutState r7, X.C388080F3j r8, android.view.View r9) {
        /*
            r5 = this;
            r5.<init>()
            r5.a = r6
            r5.b = r7
            r5.c = r8
            r5.d = r9
            X.0FLp r1 = new X.0FLp
            r0 = 16
            X.0FGi[] r0 = new X.C391450FGi[r0]
            r1.<init>(r0)
            r5.e = r1
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r5.i = r0
            long r3 = X.RunnableC391440FGh.k
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L42
            android.view.Display r1 = r9.getDisplay()
            boolean r0 = r9.isInEditMode()
            if (r0 != 0) goto L43
            if (r1 == 0) goto L43
            float r1 = r1.getRefreshRate()
            r0 = 1106247680(0x41f00000, float:30.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L43
        L3a:
            r0 = 1000000000(0x3b9aca00, float:0.0047237873)
            float r0 = (float) r0
            float r0 = r0 / r1
            long r0 = (long) r0
            X.RunnableC391440FGh.k = r0
        L42:
            return
        L43:
            r1 = 1114636288(0x42700000, float:60.0)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC391440FGh.<init>(X.0F0S, androidx.compose.ui.layout.SubcomposeLayoutState, X.0F3j, android.view.View):void");
    }
}
