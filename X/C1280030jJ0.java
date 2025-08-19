package X;

import Y.ARunnableS363S0100000_27;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0jJ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280030jJ0 {
    public static C1280030jJ0 LJI;
    public final TransmitScheduledThreadPoolExecutor LIZ;
    public final Map<WeakReference<ThreadPoolExecutor>, C436260Gwv> LIZIZ;
    public final ReferenceQueue<ThreadPoolExecutor> LIZJ;
    public final List<C436260Gwv> LIZLLL;
    public final TransmitThread LJ;
    public int LJFF;

    public C1280030jJ0() {
        TransmitScheduledThreadPoolExecutor transmitScheduledThreadPoolExecutor = new TransmitScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: X.0H3q
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                transmitThread.setDaemon(true);
                transmitThread.setName("TascoMonitorManager-sched");
                return transmitThread;
            }
        });
        transmitScheduledThreadPoolExecutor.setKeepAliveTime(10L, TimeUnit.MILLISECONDS);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitScheduledThreadPoolExecutor, true);
        this.LIZ = transmitScheduledThreadPoolExecutor;
        this.LIZIZ = new ConcurrentHashMap();
        this.LIZJ = new ReferenceQueue<>();
        this.LIZLLL = new ArrayList(C1280040jJ1.LIZ.LIZJ);
        this.LJFF = 0;
        TransmitThread transmitThread = new TransmitThread(new ARunnableS363S0100000_27(this, 81));
        this.LJ = transmitThread;
        transmitThread.setDaemon(true);
        transmitThread.setName("TascoMonitorManager-collector");
        transmitThread.start();
    }
}
