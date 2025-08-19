package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1Hl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371121Hl5 {
    public final TransmitHandler LIZ;
    public final PriorityQueue<RunnableC2371161Hl9> LIZIZ;
    public final AtomicBoolean LIZJ;
    public volatile boolean LIZLLL;
    public final int[] LJ;
    public final InterfaceC2371191HlC LJFF;

    public C2371121Hl5() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainThreadDelaySpreadExecutor_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new PriorityQueue<>();
        this.LIZJ = new AtomicBoolean(false);
        this.LIZLLL = false;
        this.LJ = new int[0];
        this.LJFF = C818850VxY.LIZ.LIZ().LIZ();
    }
}
