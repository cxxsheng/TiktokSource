package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BHO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BHO<T> {
    public final ConcurrentHashMap<String, Future<C1BHL<T>>> LIZ;
    public final ExecutorService LIZIZ;

    public final boolean LIZIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return this.LIZ.containsKey(taskId);
    }

    public C1BHO(C1BHS config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = new ConcurrentHashMap<>();
        this.LIZIZ = config.LIZ;
    }

    public final void LIZLLL(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        if (LIZIZ(taskId)) {
            Future<C1BHL<T>> future = this.LIZ.get(taskId);
            if (future != null) {
                future.cancel(true);
            }
            this.LIZ.remove(taskId);
        }
    }

    public final void LIZ(C1BHM task, String taskId) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        try {
            if (this.LIZIZ.isShutdown() || LIZIZ(taskId)) {
                return;
            }
            this.LIZ.put(taskId, this.LIZIZ.submit(task));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ta.sim15", "ata", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final C1BHL LIZJ(long j, String taskId) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Future<C1BHL<T>> future = this.LIZ.get(taskId);
        if (future == null) {
            return new C1BHL(null, 3);
        }
        this.LIZ.remove(taskId);
        if (future.isCancelled()) {
            return new C1BHL(null, 2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C1BHL<T> c1bhl = future.get();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 < j) {
                try {
                    Thread.sleep(j - jCurrentTimeMillis2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ta.sim15", "gres", "java/lang/Exception", ProfileManager.VERSION);
                    Intrinsics.checkNotNull(c1bhl);
                    return c1bhl;
                }
            }
            Intrinsics.checkNotNull(c1bhl);
            return c1bhl;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.ta.sim15", "gres", "java/lang/Exception", ProfileManager.VERSION);
            return new C1BHL(null, 1);
        }
    }
}
