package X;

import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0ruV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1610800ruV {
    public ChoreographerFrameCallbackC1610810ruW LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public final TransmitHandler LJFF;
    public final String LJI = "BarrageAnimator";
    public final int LJII = 60;
    public final int LJIIIIZZ = 1000;
    public final boolean LJIIIZ = true;
    public final boolean LJIIJ = true;

    public abstract void LIZ(int i, int i2);

    public final void LIZIZ() {
        int i;
        if (this.LJIIJ) {
            i = this.LIZIZ;
        } else {
            i = (this.LJII - this.LIZIZ) - 1;
        }
        LIZ(i, this.LJII);
    }

    public AbstractC1610800ruV() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FrameAnimator_<init>_mainHandler");
        this.LJFF = transmitHandler;
        this.LIZIZ = 0;
        this.LIZLLL = 0L;
        this.LJ = true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ruW] */
    public final void LIZJ() {
        if (this.LJIIIIZZ == 0) {
            this.LIZIZ = this.LJII - 1;
            LIZIZ();
            ChoreographerFrameCallbackC1610810ruW choreographerFrameCallbackC1610810ruW = this.LIZ;
            if (choreographerFrameCallbackC1610810ruW != null) {
                Choreographer.getInstance().removeFrameCallback(choreographerFrameCallbackC1610810ruW);
                this.LIZ = null;
            }
            this.LJFF.post(new RunnableC1610820ruX(this));
            return;
        }
        if (this.LIZ != null) {
            return;
        }
        this.LIZ = new Choreographer.FrameCallback() { // from class: X.0ruW
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Scheduled ");
                sb.append(this.a);
                return StringBuilderCache.release(sb);
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                AbstractC1610800ruV abstractC1610800ruV = this.a;
                if (abstractC1610800ruV.LJ) {
                    abstractC1610800ruV.LJ = false;
                    abstractC1610800ruV.LIZJ = System.currentTimeMillis() - abstractC1610800ruV.LIZLLL;
                    abstractC1610800ruV.LIZIZ();
                } else {
                    double dCurrentTimeMillis = System.currentTimeMillis() - abstractC1610800ruV.LIZJ;
                    if (dCurrentTimeMillis >= 0) {
                        int i = abstractC1610800ruV.LJII;
                        long j2 = (long) ((dCurrentTimeMillis * i) / abstractC1610800ruV.LJIIIIZZ);
                        boolean z = abstractC1610800ruV.LJIIIZ;
                        if (z) {
                            j2 %= i;
                        }
                        if (j2 != abstractC1610800ruV.LIZIZ) {
                            if (!z && j2 >= i) {
                                ChoreographerFrameCallbackC1610810ruW choreographerFrameCallbackC1610810ruW2 = abstractC1610800ruV.LIZ;
                                if (choreographerFrameCallbackC1610810ruW2 != null) {
                                    Choreographer.getInstance().removeFrameCallback(choreographerFrameCallbackC1610810ruW2);
                                    abstractC1610800ruV.LIZ = null;
                                }
                                abstractC1610800ruV.LJFF.post(new RunnableC1610820ruX(abstractC1610800ruV));
                            } else {
                                abstractC1610800ruV.LIZIZ = (int) j2;
                                abstractC1610800ruV.LIZIZ();
                            }
                        }
                    }
                }
                ChoreographerFrameCallbackC1610810ruW choreographerFrameCallbackC1610810ruW3 = this.a.LIZ;
                if (choreographerFrameCallbackC1610810ruW3 != null) {
                    Choreographer.getInstance().postFrameCallback(choreographerFrameCallbackC1610810ruW3);
                }
            }
        };
        Choreographer.getInstance().postFrameCallback(this.LIZ);
    }

    public final String toString() {
        String strRelease;
        ChoreographerFrameCallbackC1610810ruW choreographerFrameCallbackC1610810ruW = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameAnimator '");
        sb.append(this.LJI);
        sb.append("' @");
        sb.append(System.identityHashCode(this));
        if (choreographerFrameCallbackC1610810ruW == null) {
            strRelease = " (stopped)";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" (running ");
            sb2.append(this.LIZIZ);
            sb2.append('/');
            sb2.append(this.LJII);
            sb2.append(" frame)");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }
}
