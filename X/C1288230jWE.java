package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0jWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288230jWE {
    public static final TransmitHandler LJ;
    public boolean LIZ;
    public MemoryInfo LIZJ;
    public String LIZIZ = "";
    public final RunnableC1288220jWD LIZLLL = new Runnable() { // from class: X.0jWD
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
            final C1288230jWE c1288230jWE = this.a;
            defaultExecutor.execute(new Runnable() { // from class: X.0jWB
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 520
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1288200jWB.run():void");
                }
            });
        }
    };

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HomepageMemoryMonitor_<clinit>_mHandler");
        LJ = transmitHandler;
    }
}
