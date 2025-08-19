package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1Dr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272921Dr5 {
    public final ConcurrentHashMap<Integer, InterfaceRunnableC2272951Dr8> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashSet<Integer> LIZIZ = new ConcurrentHashSet<>();
    public final CopyOnWriteArrayList<Integer> LIZJ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<Integer> LIZLLL = new CopyOnWriteArrayList<>();
    public final TransmitHandler LJ;
    public volatile TransmitThreadPoolExecutor LJFF;
    public int LJI;

    public C2272921Dr5() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SummerWorker_<init>_mMainHandler");
        this.LJ = transmitHandler;
        this.LJFF = null;
    }

    public final void LIZIZ() {
        ALogger.i("BDLog", "summer triggerHighPriorityTasks");
        Iterator<Integer> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            LIZ(it.next().intValue());
        }
    }

    public final void LIZ(final int i) {
        final InterfaceRunnableC2272951Dr8 interfaceRunnableC2272951Dr8 = this.LIZ.get(Integer.valueOf(i));
        if (interfaceRunnableC2272951Dr8 == null) {
            return;
        }
        if (interfaceRunnableC2272951Dr8.getTaskType() == 0) {
            this.LJ.post(new Runnable() { // from class: X.1Dr7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (interfaceRunnableC2272951Dr8 == null) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("summer task process: ");
                    sb.append(interfaceRunnableC2272951Dr8.toString());
                    sb.append("; in ");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    ALogger.i("BDLog", StringBuilderCache.release(sb));
                    if (this.c.LIZIZ.contains(Integer.valueOf(i))) {
                        interfaceRunnableC2272951Dr8.cancelTask();
                        this.c.LIZIZ.remove(Integer.valueOf(i));
                    }
                    interfaceRunnableC2272951Dr8.IS();
                    interfaceRunnableC2272951Dr8.Gg();
                    this.c.LIZ.remove(Integer.valueOf(i));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("summer sync task end: ");
                    sb2.append(interfaceRunnableC2272951Dr8.toString());
                    ALogger.i("BDLog", StringBuilderCache.release(sb2));
                }
            });
            return;
        }
        if (this.LJFF == null) {
            this.LJFF = new TransmitThreadPoolExecutor(1, 5, 100L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(50));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this.LJFF, true);
        }
        this.LJFF.submit(new Runnable() { // from class: X.1Dr7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (interfaceRunnableC2272951Dr8 == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("summer task process: ");
                sb.append(interfaceRunnableC2272951Dr8.toString());
                sb.append("; in ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                ALogger.i("BDLog", StringBuilderCache.release(sb));
                if (this.c.LIZIZ.contains(Integer.valueOf(i))) {
                    interfaceRunnableC2272951Dr8.cancelTask();
                    this.c.LIZIZ.remove(Integer.valueOf(i));
                }
                interfaceRunnableC2272951Dr8.IS();
                interfaceRunnableC2272951Dr8.Gg();
                this.c.LIZ.remove(Integer.valueOf(i));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("summer sync task end: ");
                sb2.append(interfaceRunnableC2272951Dr8.toString());
                ALogger.i("BDLog", StringBuilderCache.release(sb2));
            }
        });
    }
}
