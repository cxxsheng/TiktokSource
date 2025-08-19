package X;

import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1GNO, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNO {
    public final TransmitHandler LIZ;
    public long LIZIZ;
    public long LIZJ;
    public final List<Function1<C390470FCo, Unit>> LIZLLL;
    public final List<Function1<C390470FCo, Unit>> LJ;
    public boolean LJFF;
    public final C1GNP LJI;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1GNP] */
    public C1GNO() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AndroidFrameObserverDelegate_<init>_mainHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = -1L;
        this.LIZJ = -1L;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJI = new Choreographer.FrameCallback() { // from class: X.1GNP
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(final long j) {
                final C1GNO c1gno = this.a;
                if (c1gno.LIZIZ == -1) {
                    c1gno.LIZIZ = j;
                }
                c1gno.LIZ.post(new Runnable() { // from class: X.1GNR
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1GNO c1gno2 = c1gno;
                        long j2 = j;
                        long jNanoTime = System.nanoTime();
                        c1gno2.LIZJ = jNanoTime;
                        C390470FCo c390470FCo = new C390470FCo(j2, jNanoTime, jNanoTime);
                        Iterator it = ((ArrayList) c1gno2.LJ).iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(c390470FCo);
                        }
                    }
                });
                long j2 = c1gno.LIZJ;
                long j3 = c1gno.LIZIZ;
                if (j2 < j3) {
                    c1gno.LIZJ = j;
                }
                C390470FCo c390470FCo = new C390470FCo(j3, c1gno.LIZJ, j);
                Iterator it = ((ArrayList) c1gno.LIZLLL).iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(c390470FCo);
                }
                c1gno.LIZIZ = j;
                if (c1gno.LJFF) {
                    Choreographer.getInstance().postFrameCallback(c1gno.LJI);
                }
            }
        };
    }
}
