package X;

import Y.AComparatorS80S0000000_27;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.format.DateFormat;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.perf.PerfCollectUtils;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.apm.util.Pair;
import com.bytedance.apm6.cpu.collect.CpuCacheItem;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.power.applog.CpuFactorLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0jNV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282820jNV extends C1282560jN5 {
    public final C1282850jNY LIZ;
    public C1282830jNW LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public C1282920jNf LJII;
    public InterfaceC1276120jCh LJIIIIZZ;
    public boolean LJIIIZ = true;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public final void LIZ() throws InterruptedException {
        C1282020jMD c1282020jMDLJIILIIL;
        CpuCacheItem.CpuDataType cpuDataType;
        C1282530jN2 c1282530jN2;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LJI < this.LJ) {
            return;
        }
        this.LJI = jCurrentTimeMillis;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        C1282540jN3.LIZ(Process.myPid(), map);
        try {
            Thread.sleep(100L);
            C1282540jN3.LIZ(Process.myPid(), map2);
            try {
                c1282020jMDLJIILIIL = this.LJIIIIZZ.LJIILIIL();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.cpu5.col.CpuDataCollector", "doCollectThread", "java/lang/Exception", ProfileManager.VERSION);
                c1282020jMDLJIILIIL = null;
            }
            if (!map.isEmpty() && !map2.isEmpty()) {
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                for (Map.Entry entry : map.entrySet()) {
                    C1282530jN2 c1282530jN22 = (C1282530jN2) entry.getValue();
                    if (c1282530jN22 != null && (c1282530jN2 = (C1282530jN2) map2.get(entry.getKey())) != null && (str = c1282530jN2.LIZIZ) != null && str.equals(c1282530jN22.LIZIZ)) {
                        long j = c1282530jN2.LIZJ - c1282530jN22.LIZJ;
                        if (j != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cpu_thread=");
                            sb.append(c1282530jN2.LIZIZ);
                            sb.append(" thread_time=");
                            sb.append(j);
                            sb.append(" app_time=");
                            sb.append(0L);
                            C1284320jPv.LIZ("APM-CPU", StringBuilderCache.release(sb));
                            double d = j;
                            linkedList.add(new Pair(c1282530jN2.LIZIZ, Double.valueOf(d)));
                            linkedList2.add(new C1270200j39(c1282530jN2.LIZIZ, d));
                        }
                    }
                }
                if (!linkedList.isEmpty()) {
                    Collections.sort(linkedList2, new AComparatorS80S0000000_27(32));
                    C1282580jN7 c1282580jN7 = C1282570jN6.LIZ;
                    synchronized (c1282580jN7) {
                        c1282580jN7.LIZJ = new android.util.Pair<>(Long.valueOf(System.currentTimeMillis()), linkedList2);
                    }
                    if (this.LJII.LIZ) {
                        if (C1282940jNh.LIZ.LIZIZ()) {
                            cpuDataType = CpuCacheItem.CpuDataType.FRONT;
                        } else {
                            cpuDataType = CpuCacheItem.CpuDataType.BACK;
                        }
                        C1282860jNZ c1282860jNZ = new C1282860jNZ(cpuDataType, C0HTA.LIZ().LJ(), linkedList, c1282020jMDLJIILIIL);
                        c1282860jNZ.LJIIIIZZ = C20161313ns.LIZJ(ApmContext.getContext());
                        try {
                            c1282860jNZ.LJIIJ = this.LJIIIIZZ.LIZLLL();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.col.CpuDataCollector", "doCollectThreadAndReport", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        C1283930jPI.LIZ(c1282860jNZ);
                    }
                }
            }
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm6.cpu5.col.CpuDataCollector", "doCollectThread", "java/lang/InterruptedException", ProfileManager.VERSION);
            C1284320jPv.LIZJ("APM-CPU", "InterruptedException", e2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0jNW] */
    public final void LIZIZ(C1282920jNf c1282920jNf) {
        if (!this.LIZIZ.compareAndSet(false, true)) {
            return;
        }
        this.LJII = c1282920jNf;
        if (this.LIZJ == null) {
            this.LIZJ = new AbstractRunnableC1267520iyp() { // from class: X.0jNW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    long j;
                    long j2;
                    double d;
                    C1282020jMD c1282020jMDLJIILIIL;
                    List<List<Integer>> list;
                    boolean z;
                    long j3;
                    boolean z2;
                    int i;
                    CpuCacheItem.CpuDataType cpuDataType;
                    if (ApmContext.isDebugMode()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("run: ");
                        sb.append(this.a.LIZLLL);
                        C1284320jPv.LIZ("APM-CPU", StringBuilderCache.release(sb));
                    }
                    C1282820jNV c1282820jNV = this.a;
                    boolean zLIZIZ = C1282940jNh.LIZ.LIZIZ();
                    C1282920jNf c1282920jNf2 = c1282820jNV.LJII;
                    if (zLIZIZ) {
                        j = c1282920jNf2.LIZJ;
                    } else {
                        j = c1282920jNf2.LIZLLL;
                    }
                    c1282820jNV.LIZLLL = j * 1000;
                    if (zLIZIZ) {
                        j2 = c1282920jNf2.LJFF;
                    } else {
                        j2 = c1282920jNf2.LJI;
                    }
                    c1282820jNV.LJ = j2 * 1000;
                    C1282820jNV c1282820jNV2 = this.a;
                    if (!c1282820jNV2.LJIIIZ) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - c1282820jNV2.LJFF >= c1282820jNV2.LIZLLL) {
                            c1282820jNV2.LJFF = jCurrentTimeMillis;
                            int cpuCoreNum = CommonMonitorUtil.getCpuCoreNum();
                            if (cpuCoreNum > 0) {
                                long jDumpAppCPUTime = PerfMonitorManager.getInstance().dumpAppCPUTime();
                                long jDumpTotalCPUTimeByTimeInStat = PerfMonitorManager.getInstance().dumpTotalCPUTimeByTimeInStat(cpuCoreNum);
                                try {
                                    Thread.sleep(360L);
                                    long jDumpAppCPUTime2 = PerfMonitorManager.getInstance().dumpAppCPUTime();
                                    long jDumpTotalCPUTimeByTimeInStat2 = PerfMonitorManager.getInstance().dumpTotalCPUTimeByTimeInStat(cpuCoreNum) - jDumpTotalCPUTimeByTimeInStat;
                                    if (jDumpTotalCPUTimeByTimeInStat2 > 0) {
                                        d = (jDumpAppCPUTime2 - jDumpAppCPUTime) / jDumpTotalCPUTimeByTimeInStat2;
                                        C1285410jRg.LIZ("MonitorCpu", "appCpuRate -> " + d);
                                    } else {
                                        d = -1.0d;
                                    }
                                    double d2 = (jDumpAppCPUTime2 - jDumpAppCPUTime) * 1000.0d;
                                    double dCurrentTimeMillis = (d2 / (System.currentTimeMillis() - jCurrentTimeMillis)) / CommonMonitorUtil.getScClkTck(100L);
                                    if (ApmContext.isDebugMode()) {
                                        C1284320jPv.LIZ("APM-CPU", String.valueOf(d2) + " " + (System.currentTimeMillis() - jCurrentTimeMillis) + " " + CommonMonitorUtil.getScClkTck(100L));
                                    }
                                    if (ApmContext.isDebugMode()) {
                                        C1285410jRg.LIZ("MonitorCpu", "appCpuSpeed -> " + dCurrentTimeMillis);
                                        C1284320jPv.LIZ("APM-CPU", "collect cpu data, rate: " + d + " speed: " + dCurrentTimeMillis);
                                    }
                                    try {
                                        c1282820jNV2.LJIIIIZZ.LJIIJJI();
                                        c1282020jMDLJIILIIL = c1282820jNV2.LJIIIIZZ.LJIILIIL();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.col.CpuDataCollector", "doCollectProcess", "java/lang/Throwable", ProfileManager.VERSION);
                                        c1282020jMDLJIILIIL = null;
                                    }
                                    if (c1282820jNV2.LIZ.LIZ.get()) {
                                        C1282850jNY c1282850jNY = c1282820jNV2.LIZ;
                                        if (c1282850jNY.LIZ.get()) {
                                            String str = C0HTA.LIZ().LJ();
                                            if (C1284350jPy.LIZ()) {
                                                C1284320jPv.LIZ("APM-CPU", str);
                                            }
                                            synchronized (C1282850jNY.class) {
                                                if (C1282940jNh.LIZ.LIZIZ()) {
                                                    cpuDataType = CpuCacheItem.CpuDataType.FRONT;
                                                } else {
                                                    cpuDataType = CpuCacheItem.CpuDataType.BACK;
                                                }
                                                CpuCacheItem cpuCacheItemLIZLLL = C1282850jNY.LIZLLL(cpuDataType, c1282850jNY.LIZJ(cpuDataType, str), d, dCurrentTimeMillis);
                                                c1282850jNY.LIZ(cpuDataType, str, cpuCacheItemLIZLLL);
                                                if (C1284350jPy.LIZ()) {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("after add cache data: ");
                                                    sb2.append(cpuCacheItemLIZLLL);
                                                    C1284320jPv.LIZ("APM-CPU", StringBuilderCache.release(sb2));
                                                }
                                                CpuCacheItem.CpuDataType cpuDataType2 = CpuCacheItem.CpuDataType.MIX;
                                                c1282850jNY.LIZ(cpuDataType2, str, C1282850jNY.LIZLLL(cpuDataType2, c1282850jNY.LIZJ(cpuDataType2, str), d, dCurrentTimeMillis));
                                            }
                                        }
                                        c1282820jNV2.LIZ.LJFF(c1282020jMDLJIILIIL);
                                    }
                                    C1282580jN7 c1282580jN7 = C1282570jN6.LIZ;
                                    c1282580jN7.LIZ = d;
                                    c1282580jN7.LIZIZ = dCurrentTimeMillis;
                                    InterfaceC1282780jNR interfaceC1282780jNR = C1282940jNh.LIZ.LJFF;
                                    if (interfaceC1282780jNR != null) {
                                        String strLJ = C0HTA.LIZ().LJ();
                                        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(ApmContext.getContext());
                                        CpuFactorLogger.CpuDataListener cpuDataListener = (CpuFactorLogger.CpuDataListener) interfaceC1282780jNR;
                                        final C1282880jNb c1282880jNb = CpuFactorLogger.this.LIZ;
                                        if (c1282880jNb.LIZIZ != -1 && (i = c1282880jNb.LIZJ) != 0 && i != 1) {
                                            try {
                                                Integer numValueOf = Integer.valueOf(Integer.parseInt((String) DateFormat.format("mm", System.currentTimeMillis())));
                                                if (numValueOf.intValue() > 0 && numValueOf.intValue() <= 6) {
                                                    c1282880jNb.LIZLLL.post(new Runnable() { // from class: X.0jNc
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() throws InterruptedException {
                                                            C1282880jNb c1282880jNb2 = c1282880jNb;
                                                            c1282880jNb2.getClass();
                                                            long jElapsedRealtime = SystemClock.elapsedRealtime() + (c1282880jNb2.LIZIZ * 60 * 1000);
                                                            int i2 = c1282880jNb2.LIZ;
                                                            long j4 = (100 - i2) * 10;
                                                            long j5 = i2 * 10;
                                                            c1282880jNb2.LIZJ = 0;
                                                            while (true) {
                                                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                                if (jElapsedRealtime2 > jElapsedRealtime) {
                                                                    c1282880jNb2.LIZJ = 1;
                                                                    return;
                                                                } else if (j4 > 0) {
                                                                    do {
                                                                        try {
                                                                        } catch (InterruptedException e) {
                                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.app1.cpu6", "rudet7", "java/lang/InterruptedException", ProfileManager.VERSION);
                                                                        }
                                                                    } while (SystemClock.elapsedRealtime() - jElapsedRealtime2 <= j5);
                                                                    Thread.sleep(j4);
                                                                }
                                                            }
                                                        }
                                                    });
                                                }
                                            } catch (NumberFormatException e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.app1.cpu6", "stdet7ifnee", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                            }
                                        }
                                        if (c1282020jMDLJIILIIL != null && (list = c1282020jMDLJIILIIL.LJI) != null && networkTypeFast != null) {
                                            int size = list.size();
                                            if (size == 3) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z || size == 2) {
                                                C1289540jYL c1289540jYL = new C1289540jYL();
                                                c1289540jYL.LIZIZ(Scene.SCENE_SERVICE, strLJ);
                                                c1289540jYL.LIZIZ("customize_scene", C2265801Dfb.LIZ);
                                                c1289540jYL.LIZ(Double.valueOf(dCurrentTimeMillis), "cpu_speed");
                                                c1289540jYL.LIZ(Double.valueOf(d), "cpu_usage");
                                                c1289540jYL.LIZIZ("os_version", Build.VERSION.RELEASE);
                                                c1289540jYL.LIZIZ("cpu_hardware", c1282020jMDLJIILIIL.LIZ);
                                                c1289540jYL.LIZ(Integer.valueOf(c1282020jMDLJIILIIL.LIZIZ ? 1 : 0), "is_charging");
                                                c1289540jYL.LIZ(Integer.valueOf(c1282020jMDLJIILIIL.LIZJ), "battery_level");
                                                c1289540jYL.LIZ(Integer.valueOf(c1282020jMDLJIILIIL.LJ), "power_save_mode");
                                                c1289540jYL.LIZ(Float.valueOf(c1282020jMDLJIILIIL.LJFF), "battery_temp");
                                                c1289540jYL.LIZIZ("thermal_level", cpuDataListener.LJI.get(Integer.valueOf(c1282020jMDLJIILIIL.LIZLLL)));
                                                c1289540jYL.LIZIZ("net_type", networkTypeFast.toString());
                                                MemoryInfo memory = PerfCollectUtils.getMemory(cpuDataListener.LJII);
                                                if (memory != null) {
                                                    j3 = memory.pssTotal;
                                                } else {
                                                    j3 = 0;
                                                }
                                                c1289540jYL.LIZ(Long.valueOf(j3), "memory");
                                                c1289540jYL.LIZ(Integer.valueOf(c1282020jMDLJIILIIL.LJI.size()), "cluster_num");
                                                List<List<Integer>> list2 = c1282020jMDLJIILIIL.LJI;
                                                if (list2.size() == 2) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                int i2 = 0;
                                                for (List<Integer> list3 : list2) {
                                                    if (list3 != null && list3.size() >= 5) {
                                                        Iterator<android.util.Pair<String, Integer>> it = cpuDataListener.LJFF.iterator();
                                                        while (it.hasNext()) {
                                                            android.util.Pair<String, Integer> next = it.next();
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append((String) next.first);
                                                            sb3.append(i2);
                                                            c1289540jYL.LIZ(list3.get(((Integer) next.second).intValue()), StringBuilderCache.release(sb3));
                                                        }
                                                        i2++;
                                                        if (z2 && i2 == 1) {
                                                            Iterator<android.util.Pair<String, Integer>> it2 = cpuDataListener.LJFF.iterator();
                                                            while (it2.hasNext()) {
                                                                android.util.Pair<String, Integer> next2 = it2.next();
                                                                StringBuilder sb4 = StringBuilderCache.get();
                                                                sb4.append((String) next2.first);
                                                                sb4.append(i2);
                                                                c1289540jYL.LIZ(0, StringBuilderCache.release(sb4));
                                                            }
                                                            i2 = 2;
                                                        }
                                                    }
                                                }
                                                c1289540jYL.LIZ(Integer.valueOf(CpuFactorLogger.this.LIZ.LIZ), "ab_deterioration_percent");
                                                c1289540jYL.LIZ(Integer.valueOf(CpuFactorLogger.this.LIZ.LIZIZ), "ab_deterioration_duration");
                                                c1289540jYL.LIZ(Integer.valueOf(CpuFactorLogger.this.LIZ.LIZJ), "ab_deterioration_state");
                                                TrackerAttributionWrapper.mobClickHelperOnEventV3("cpu_factor_sample_report", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.power.applog.CpuFactorLogger", "com.ss.android.ugc.aweme.power.applog.CpuFactorLogger$CpuDataListener", "onCpuData", "(DDLjava/lang/String;Lcom/bytedance/watson/assist/api/IAssistStat$CpuFactorTag;Lcom/bytedance/common/utility/NetworkUtils$NetworkType;)V", "0");
                                            }
                                        }
                                    }
                                } catch (InterruptedException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.apm6.cpu5.col.CpuDataCollector", "doCollectProcess", "java/lang/InterruptedException", ProfileManager.VERSION);
                                }
                            }
                        }
                        this.a.LIZ();
                    }
                    this.a.LJIIIZ = false;
                }

                {
                    super(30000L, 30000L);
                }
            };
        }
        if (this.LIZJ != null) {
            C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LJ(this.LIZJ);
        }
        try {
            this.LJIIIIZZ.start();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.col.CpuDataCollector", "st", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C1282820jNV(C1282850jNY c1282850jNY, InterfaceC1276120jCh interfaceC1276120jCh) {
        this.LIZ = c1282850jNY;
        this.LJIIIIZZ = interfaceC1276120jCh;
    }
}
