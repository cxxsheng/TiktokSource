package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0CmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327710CmE {
    public final long LIZ;
    public boolean LIZIZ;
    public final TransmitHandler LIZJ;
    public final RunnableC322690Ce8 LIZLLL;
    public final ArrayList<C0CSL> LJ;

    public C327710CmE() {
        this(0);
    }

    public final void LIZ(long j) {
        if (!this.LIZIZ || this.LJ.isEmpty()) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LIZJ, this.LIZLLL);
        this.LIZJ.postDelayed(this.LIZLLL, j);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Ce8] */
    public C327710CmE(int i) {
        this.LIZ = 1000L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PdpCountdownTimer_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new Runnable() { // from class: X.0Ce8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Iterator<C0CSL> it = this.a.LJ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                C327710CmE c327710CmE = this.a;
                long j = c327710CmE.LIZ;
                if (jElapsedRealtime2 <= j) {
                    j -= jElapsedRealtime2;
                }
                c327710CmE.LIZ(j);
            }
        };
        this.LJ = new ArrayList<>();
    }
}
