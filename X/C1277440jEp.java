package X;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.perflock.TaskScheduler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277440jEp {
    public static final Map<String, Object> LIZ = new LinkedHashMap();
    public static final Map<String, Object> LIZIZ = new LinkedHashMap();
    public static final Map<String, Object> LIZJ = new LinkedHashMap();
    public static ActivityManager LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;

    public static long LIZIZ() {
        return C1262180iqD.LJI();
    }

    public static long LIZLLL() {
        return C1262180iqD.LJII();
    }

    public static int LJFF() {
        if (TaskScheduler.getThreadTid(null, "HeapTaskDaemon", false) > 0) {
            return Process.getThreadPriority(TaskScheduler.getThreadTid(null, "HeapTaskDaemon", false));
        }
        return -999;
    }

    public static Object LIZ(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJ >= 30000) {
            Map<String, Object> map = LIZ;
            try {
                map.put("art.gc.gc-count", Debug.getRuntimeStat("art.gc.gc-count"));
                map.put("art.gc.gc-time", Debug.getRuntimeStat("art.gc.gc-time"));
                map.put("art.gc.bytes-allocated", Debug.getRuntimeStat("art.gc.bytes-allocated"));
                map.put("art.gc.bytes-freed", Debug.getRuntimeStat("art.gc.bytes-freed"));
                map.put("art.gc.blocking-gc-count", Debug.getRuntimeStat("art.gc.blocking-gc-count"));
                map.put("art.gc.blocking-gc-time", Debug.getRuntimeStat("art.gc.blocking-gc-time"));
                map.put("art.gc.gc-count-rate-histogram", Debug.getRuntimeStat("art.gc.gc-count-rate-histogram"));
                map.put("art.gc.blocking-gc-count-rate-histogram", Debug.getRuntimeStat("art.gc.blocking-gc-count-rate-histogram"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mla1", "ugcipar", "java/lang/Exception", ProfileManager.VERSION);
            }
            LJ = jCurrentTimeMillis;
        }
        Object obj = ((LinkedHashMap) LIZ).get(featureName);
        if (obj == null) {
            return -1;
        }
        return obj;
    }

    public static Object LJ(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJI >= 30000) {
            Runtime runtime = Runtime.getRuntime();
            long j = runtime.totalMemory();
            long jFreeMemory = runtime.freeMemory();
            long j2 = j - jFreeMemory;
            long jMaxMemory = runtime.maxMemory();
            float f = j2 / jMaxMemory;
            Map<String, Object> map = LIZJ;
            try {
                map.put("total_memory", Long.valueOf(j));
                map.put("free_memory", Long.valueOf(jFreeMemory));
                map.put("used_memory", Long.valueOf(j2));
                map.put("max_memory", Long.valueOf(jMaxMemory));
                map.put("used_memory_rate", Float.valueOf(f));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mla1", "urutiipar", "java/lang/Exception", ProfileManager.VERSION);
            }
            LJI = jCurrentTimeMillis;
        }
        Object obj = ((LinkedHashMap) LIZJ).get(featureName);
        if (obj == null) {
            return -1;
        }
        return obj;
    }

    public static Object LIZJ(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJFF >= 30000) {
            if (LIZLLL == null) {
                Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                LIZLLL = (ActivityManager) systemService;
            }
            ActivityManager activityManager = LIZLLL;
            if (activityManager != null) {
                Debug.MemoryInfo memoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()})[0];
                Map<String, Object> map = LIZIZ;
                try {
                    map.put("native_pss", Integer.valueOf(memoryInfo.nativePss));
                    map.put("dalvik_pss", Integer.valueOf(memoryInfo.dalvikPss));
                    map.put("native_private_dirty", Integer.valueOf(memoryInfo.nativePrivateDirty));
                    map.put("other_private_dirty", Integer.valueOf(memoryInfo.otherPrivateDirty));
                    map.put("other_pss", Integer.valueOf(memoryInfo.otherPss));
                    map.put("total_pss", Integer.valueOf(memoryInfo.getTotalPss()));
                    map.put("dalvik_private_dirty", Integer.valueOf(memoryInfo.dalvikPrivateDirty));
                    map.put("dalvik_shared_dirty", Integer.valueOf(memoryInfo.dalvikSharedDirty));
                    map.put("native_shared_dirty", Integer.valueOf(memoryInfo.nativeSharedDirty));
                    map.put("total_private_dirty", Integer.valueOf(memoryInfo.getTotalPrivateDirty()));
                    map.put("total_private_clean", Integer.valueOf(memoryInfo.getTotalPrivateClean()));
                    map.put("total_shared_clean", Integer.valueOf(memoryInfo.getTotalSharedClean()));
                    map.put("total_shared_dirty", Integer.valueOf(memoryInfo.getTotalSharedDirty()));
                    map.put("total_swappable_pss", Integer.valueOf(memoryInfo.getTotalSwappablePss()));
                    map.put("other_shared_dirty", Integer.valueOf(memoryInfo.otherSharedDirty));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mla1", "umem2ipar", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            LJFF = jCurrentTimeMillis;
        }
        Object obj = ((LinkedHashMap) LIZIZ).get(featureName);
        if (obj == null) {
            return -1;
        }
        return obj;
    }
}
