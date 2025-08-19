package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0zL9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896400zL9 implements InterfaceC1896360zL5 {
    public boolean LIZ;
    public boolean LIZIZ;
    public final TransmitHandler LIZJ;
    public final ArrayList<InterfaceC1896480zLH> LIZLLL;
    public final RunnableC1896410zLA LJ;
    public final long LJFF;

    public C1896400zL9() {
        this(100L);
    }

    @Override // X.InterfaceC1896360zL5
    public final void close() {
        this.LIZ = true;
        this.LIZIZ = false;
        QmiHandler.removeCallbacks2(this.LIZJ, this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0zLA] */
    public C1896400zL9(long j) {
        this.LJFF = j;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECTagCloseableTimer_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new ArrayList<>();
        this.LJ = new Runnable() { // from class: X.0zLA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Iterator it = new ArrayList(this.a.LIZLLL).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1896480zLH) it.next()).LIZ();
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                C1896400zL9 c1896400zL9 = this.a;
                long j2 = c1896400zL9.LJFF;
                if (jElapsedRealtime2 <= j2) {
                    j2 -= jElapsedRealtime2;
                }
                if (c1896400zL9.LIZIZ && !c1896400zL9.LIZLLL.isEmpty()) {
                    QmiHandler.removeCallbacks2(c1896400zL9.LIZJ, c1896400zL9.LJ);
                    c1896400zL9.LIZJ.postDelayed(c1896400zL9.LJ, j2);
                }
            }
        };
    }

    public final void LIZ(InterfaceC1896480zLH interfaceC1896480zLH) {
        if (this.LIZ) {
            return;
        }
        SlcDebug.assertMainThread();
        if (!this.LIZLLL.contains(interfaceC1896480zLH)) {
            this.LIZLLL.add(interfaceC1896480zLH);
        }
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            long j = this.LJFF;
            if (!this.LIZLLL.isEmpty()) {
                QmiHandler.removeCallbacks2(this.LIZJ, this.LJ);
                this.LIZJ.postDelayed(this.LJ, j);
            }
        }
    }
}
