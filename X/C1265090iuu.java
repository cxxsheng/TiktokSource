package X;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0iuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265090iuu extends TransmitThread {
    public CallbackRunnable _d_p;
    public final LinkedBlockingQueue<Long> u;
    public final /* synthetic */ C1265100iuv v;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            while (true) {
                try {
                    Long lTake = this.u.take();
                    if (lTake != null) {
                        LIZLLL(lTake.longValue());
                    } else {
                        System.out.println("get_anr_info_start_time_null");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.anr1.anr7", "com_bytedance_crash_anr_AnrInfoMonitor$LightAnrInfoGetThread_fork_by_async_run", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th2) {
            StackCarrier.restore((IContextGetter) this);
            throw th2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1265090iuu(C1265100iuv c1265100iuv) {
        super("FetchingAnrInfo");
        this.v = c1265100iuv;
        this.u = new LinkedBlockingQueue<>();
    }

    public final void LIZLLL(long j) {
        try {
            System.out.println("get_anr_info_start_" + j);
            String strLIZ = C1265110iuw.LIZ(this.v.LIZJ);
            if (TextUtils.isEmpty(strLIZ)) {
                System.out.println("get_anr_info_is_empty");
                strLIZ = "silent anr no anr info";
            }
            File file = new File(this.v.LIZLLL, C1265100iuv.LIZIZ(Process.myPid(), j, true));
            C1265480ivX.LJI(file, strLIZ);
            C1265070ius.LIZIZ(file, j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.anr7", "dumanri", "java/lang/Throwable", ProfileManager.VERSION);
            File file2 = new File(this.v.LIZLLL, C1265100iuv.LIZIZ(Process.myPid(), j, true));
            C1265480ivX.LJI(file2, "silent anr no anr info");
            C1265070ius.LIZIZ(file2, j);
        }
    }
}
