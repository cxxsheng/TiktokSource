package X;

import Y.ARunnableS380S0100000_44;
import android.os.SystemClock;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;

/* renamed from: X.18gH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21388218gH {
    public final FpsTracer LIZ;
    public final C1289580jYP LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final ARunnableS380S0100000_44 LJFF = new ARunnableS380S0100000_44(this, 79);

    public final void LIZ() {
        synchronized (this.LIZIZ) {
        }
    }

    public final void LIZIZ() {
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        this.LIZJ = SystemClock.uptimeMillis();
        this.LIZ.start();
    }

    public final void LIZJ() {
        if (!this.LIZLLL) {
            return;
        }
        this.LIZLLL = false;
        if (this.LJ) {
            QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), this.LJFF);
        }
        this.LJ = false;
        this.LIZIZ.LIZJ = SystemClock.uptimeMillis() - this.LIZJ;
        this.LIZ.stop();
        this.LIZJ = 0L;
    }

    public C21388218gH(String str) {
        C1289580jYP c1289580jYP = new C1289580jYP(str);
        this.LIZIZ = c1289580jYP;
        FpsTracer fpsTracer = new FpsTracer(str, true);
        this.LIZ = fpsTracer;
        fpsTracer.setIFPSCallBack(c1289580jYP);
        fpsTracer.setDropFrameCallback(c1289580jYP);
    }
}
