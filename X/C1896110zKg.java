package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0zKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896110zKg {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public ArrayList<InterfaceC1895910zKM> LIZLLL;
    public final TransmitHandler LJ;
    public final RunnableC1896120zKh LJFF;
    public final long LJI;

    public C1896110zKg() {
        this(1000L);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0zKh] */
    public C1896110zKg(long j) {
        this.LJI = j;
        this.LIZLLL = new ArrayList<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SlcTimer_<init>_handler");
        this.LJ = transmitHandler;
        this.LJFF = new Runnable() { // from class: X.0zKh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C1896110zKg c1896110zKg = this.a;
                ArrayList<InterfaceC1895910zKM> arrayList = c1896110zKg.LIZLLL;
                c1896110zKg.LIZJ = true;
                Iterator<InterfaceC1895910zKM> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
                c1896110zKg.LIZJ = false;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                C1896110zKg c1896110zKg2 = this.a;
                long j2 = c1896110zKg2.LJI;
                if (jElapsedRealtime2 <= j2) {
                    j2 -= jElapsedRealtime2;
                }
                if (c1896110zKg2.LIZIZ && !c1896110zKg2.LIZLLL.isEmpty()) {
                    QmiHandler.removeCallbacks2(c1896110zKg2.LJ, c1896110zKg2.LJFF);
                    c1896110zKg2.LJ.postDelayed(c1896110zKg2.LJFF, j2);
                }
            }
        };
    }

    public final void LIZ(InterfaceC1895910zKM interfaceC1895910zKM) {
        if (this.LIZ) {
            return;
        }
        if (this.LIZJ) {
            this.LIZLLL = new ArrayList<>(this.LIZLLL);
        }
        if (!this.LIZLLL.contains(interfaceC1895910zKM)) {
            this.LIZLLL.add(interfaceC1895910zKM);
        }
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            long j = this.LJI;
            if (!this.LIZLLL.isEmpty()) {
                QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
                this.LJ.postDelayed(this.LJFF, j);
            }
        }
    }

    public final void LIZIZ(InterfaceC1895910zKM interfaceC1895910zKM) {
        if (this.LIZJ) {
            this.LIZLLL = new ArrayList<>(this.LIZLLL);
        }
        this.LIZLLL.remove(interfaceC1895910zKM);
        if (this.LIZLLL.isEmpty()) {
            this.LIZIZ = false;
            QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
        }
    }
}
