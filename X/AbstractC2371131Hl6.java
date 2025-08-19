package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.PriorityQueue;

/* renamed from: X.1Hl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2371131Hl6 {
    public final PriorityQueue<RunnableC2334061GHx> LIZ = new PriorityQueue<>();
    public final TransmitHandler LIZIZ;
    public final InterfaceC2371191HlC LIZJ;
    public volatile boolean LIZLLL;

    public abstract void LIZ(long j);

    public AbstractC2371131Hl6() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DelaySpreadExecutor_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = C818850VxY.LIZ.LIZ().LIZ();
        new LinkedHashMap();
    }
}
