package X;

import android.os.Process;
import com.bytedance.common.jato.JatoXL;
import com.ss.android.ugc.aweme.app.launch.ProcessBindCoreManager;
import com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleConfig;
import com.ss.android.ugc.aweme.lego.experiment.CpuScheduleInfo;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyHelper;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iCC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237370iCC implements IThreadMonitor {
    public static final C1237370iCC LIZ = new C1237370iCC();
    public static volatile boolean LIZIZ = true;
    public static final ConcurrentHashMap<Integer, CpuScheduleInfo> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, String> LIZLLL = new ConcurrentHashMap<>();
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public static final LinkedBlockingQueue<Pair<Integer, String>> LJFF = new LinkedBlockingQueue<>();
    public static volatile boolean LJI;

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor
    public final void onThreadStart(Thread thread, int i) {
        Intrinsics.checkNotNullParameter(thread, "thread");
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor
    public final void afterLooperPrepared(Thread thread) {
        IThreadMonitor.DefaultImpls.afterLooperPrepared(this, thread);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor
    public final void onThreadExit(Thread thread) {
        SessionHelper.SessionPtr sessionPtrSessionEnd;
        Intrinsics.checkNotNullParameter(thread, "thread");
        int i = ProcessBindCoreManager.LIZ;
        if (ProcessBindCoreManager.LIZIZ != 0) {
            int iMyTid = Process.myTid();
            Set<Integer> set = ProcessBindCoreManager.LIZLLL;
            synchronized (set) {
                set.remove(Integer.valueOf(iMyTid));
            }
        }
        if (SessionHelper.enable) {
            if (ThreadScheduleConfig.INSTANCE.isSessionStart(ThreadMethodProxy.currentThread().getName()) && (sessionPtrSessionEnd = SessionHelper.sessionEnd()) != null) {
                SessionHelper.recycle(sessionPtrSessionEnd);
            }
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor
    public final void onThreadRunning(Thread thread) {
        long jId;
        boolean zAdd;
        Intrinsics.checkNotNullParameter(thread, "thread");
        if (ProcessBindCoreManager.LIZIZ != 0) {
            int iMyTid = Process.myTid();
            Set<Integer> set = ProcessBindCoreManager.LIZLLL;
            synchronized (set) {
                zAdd = set.add(Integer.valueOf(iMyTid));
            }
            if (zAdd && ProcessBindCoreManager.LIZJ) {
                if (ProcessBindCoreManager.LIZJ(8)) {
                    JatoXL.bindLittleCore(iMyTid);
                }
                int i = ProcessBindCoreManager.LIZ;
                if (i != Integer.MAX_VALUE) {
                    JatoXL.setPriority(iMyTid, i);
                }
            }
        }
        if (LJI) {
            AtomicInteger atomicInteger = LJ;
            if (!atomicInteger.compareAndSet(1, 2) && atomicInteger.get() < 2) {
                String name = ThreadMethodProxy.currentThread().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                LJFF.add(new Pair<>(Integer.valueOf(Process.myTid()), name));
            } else if (LIZIZ) {
                String name2 = ThreadMethodProxy.currentThread().getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                LIZ(-1, name2);
            }
        }
        if (SessionHelper.enable) {
            String name3 = ThreadMethodProxy.currentThread().getName();
            ThreadScheduleConfig threadScheduleConfig = ThreadScheduleConfig.INSTANCE;
            if (threadScheduleConfig.isSessionStart(name3)) {
                long jAutoSessionKey = SessionHelper.autoSessionKey();
                SessionStrategy sessionStrategy = threadScheduleConfig.getSessionStrategy(name3);
                if (sessionStrategy != null) {
                    SessionStrategyHelper.record(sessionStrategy);
                    jId = sessionStrategy.id();
                } else {
                    jId = -1;
                }
                SessionHelper.sessionStart(jAutoSessionKey, 1L, jId);
            }
        }
    }

    public static void LIZ(int i, String str) {
        ThreadScheduleConfig threadScheduleConfig = ThreadScheduleConfig.INSTANCE;
        if (threadScheduleConfig.hasConfig(str)) {
            CpuScheduleInfo cpuInfo = threadScheduleConfig.getCpuInfo(str);
            if (cpuInfo != null && cpuInfo.getEnable()) {
                if (i < 0) {
                    i = Process.myTid();
                }
                if (cpuInfo.getBindLittleCore()) {
                    JatoXL.bindLittleCore(i);
                }
                if (cpuInfo.getThreadPriorityEnable()) {
                    JatoXL.setPriority(i, cpuInfo.getThreadPriority());
                }
                LIZJ.put(Integer.valueOf(i), cpuInfo);
            }
            CpuScheduleInfo cpuInfoAfter = threadScheduleConfig.getCpuInfoAfter(str);
            if (cpuInfoAfter != null && cpuInfoAfter.getEnable()) {
                if (i < 0) {
                    i = Process.myTid();
                }
                LIZLLL.put(Integer.valueOf(i), str);
            }
        }
    }
}
