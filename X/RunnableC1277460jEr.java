package X;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1277460jEr implements Runnable {
    public static final RunnableC1277460jEr a = new RunnableC1277460jEr();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (AppMonitor.INSTANCE.isAppBackground()) {
            C1277470jEs.b.getClass();
            C1277470jEs.LJIIJ();
            return;
        }
        ConcurrentLinkedDeque<C1277490jEu> concurrentLinkedDeque = C1277490jEu.LIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1277490jEu c1277490jEu = new C1277490jEu();
        c1277490jEu.LJI("timestamp", Long.valueOf(jCurrentTimeMillis), false);
        if (C1277470jEs.g) {
            c1277490jEu.LJFF(Debug.getRuntimeStat("art.gc.gc-count"), "gc_count");
            c1277490jEu.LJFF(Debug.getRuntimeStat("art.gc.gc-time"), "gc_time");
            c1277490jEu.LJFF(Debug.getRuntimeStat("art.gc.bytes-allocated"), "gc_bytes_allocated");
            c1277490jEu.LJFF(Debug.getRuntimeStat("art.gc.bytes-freed"), "gc_bytes_freed");
            c1277490jEu.LJFF(Debug.getRuntimeStat("art.gc.blocking-gc-count"), "gc_block_count");
            c1277490jEu.LJFF(Debug.getRuntimeStat("art.gc.blocking-gc-time"), "gc_block_time");
        }
        if (C1277470jEs.h || C1277470jEs.i || C1277470jEs.j) {
            if (C1277470jEs.l == null && C1277470jEs.f3115m < 3) {
                Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("activity");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                C1277470jEs.l = (ActivityManager) systemService;
                C1277470jEs.f3115m++;
            }
            ActivityManager activityManager = C1277470jEs.l;
            if (activityManager != null) {
                Intrinsics.checkNotNull(activityManager);
                Debug.MemoryInfo memoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()})[0];
                if (C1277470jEs.h) {
                    c1277490jEu.LJI("native_pss", Integer.valueOf(memoryInfo.nativePss), false);
                    c1277490jEu.LJI("dalvik_pss", Integer.valueOf(memoryInfo.dalvikPss), false);
                    c1277490jEu.LJI("other_pss", Integer.valueOf(memoryInfo.otherPss), false);
                    c1277490jEu.LJI("total_pss", Integer.valueOf(memoryInfo.getTotalPss()), false);
                }
                if (C1277470jEs.i) {
                    c1277490jEu.LJI("native_private_dirty", Integer.valueOf(memoryInfo.nativePrivateDirty), false);
                    c1277490jEu.LJI("other_private_dirty", Integer.valueOf(memoryInfo.otherPrivateDirty), false);
                    c1277490jEu.LJI("dalvik_private_dirty", Integer.valueOf(memoryInfo.dalvikPrivateDirty), false);
                    c1277490jEu.LJI("dalvik_shared_dirty", Integer.valueOf(memoryInfo.dalvikSharedDirty), false);
                    c1277490jEu.LJI("native_shared_dirty", Integer.valueOf(memoryInfo.nativeSharedDirty), false);
                    c1277490jEu.LJI("total_private_dirty", Integer.valueOf(memoryInfo.getTotalPrivateDirty()), false);
                    c1277490jEu.LJI("total_shared_dirty", Integer.valueOf(memoryInfo.getTotalSharedDirty()), false);
                    c1277490jEu.LJI("other_shared_dirty", Integer.valueOf(memoryInfo.otherSharedDirty), false);
                }
                if (C1277470jEs.j) {
                    c1277490jEu.LJI("total_private_clean", Integer.valueOf(memoryInfo.getTotalPrivateClean()), false);
                    c1277490jEu.LJI("total_shared_clean", Integer.valueOf(memoryInfo.getTotalSharedClean()), false);
                }
            }
        }
        if (C1277470jEs.k) {
            Runtime runtime = Runtime.getRuntime();
            long j = runtime.totalMemory();
            long jFreeMemory = runtime.freeMemory();
            long jMaxMemory = runtime.maxMemory();
            c1277490jEu.LJI("total_java_memory", Long.valueOf(j), false);
            c1277490jEu.LJI("free_java_memory", Long.valueOf(jFreeMemory), false);
            c1277490jEu.LJI("java_used_memory", Long.valueOf(j - jFreeMemory), false);
            c1277490jEu.LJI("java_max_memory", Long.valueOf(jMaxMemory), false);
        }
        ConcurrentLinkedDeque<C1277490jEu> concurrentLinkedDeque2 = C1277490jEu.LIZIZ;
        concurrentLinkedDeque2.addFirst(c1277490jEu);
        if (concurrentLinkedDeque2.size() > 16) {
            concurrentLinkedDeque2.removeLast();
        }
    }
}
