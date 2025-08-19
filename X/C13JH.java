package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JH {
    public final ConcurrentLinkedQueue<C13JI> LIZ = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<C13JR> LIZIZ = new ConcurrentLinkedQueue<>();
    public final /* synthetic */ SmartClientLLMServiceImpl LIZJ;

    public C13JH(SmartClientLLMServiceImpl smartClientLLMServiceImpl) {
        this.LIZJ = smartClientLLMServiceImpl;
    }

    public final void LIZ(C13JI task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.d > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - task.i;
            if (jCurrentTimeMillis >= task.d) {
                task.LIZLLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("runOnTask timeout gap: ");
                sb.append(jCurrentTimeMillis);
                sb.append(" timeoutMs:");
                sb.append(task.d);
                StringBuilderCache.release(sb);
                return;
            }
            Future<?> futureSubmit = ((ExecutorService) this.LIZJ.p.getValue()).submit(task);
            this.LIZIZ.add(new C13JR(task, futureSubmit));
            if (futureSubmit == null) {
                return;
            }
            try {
                futureSubmit.get(task.d - jCurrentTimeMillis, TimeUnit.MILLISECONDS);
                return;
            } catch (TimeoutException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.llm.se.SmartClientLLMServiceImpl$LLMTaskRunnerManager", "runOnTask", "java/util/concurrent/TimeoutException", ProfileManager.VERSION);
                task.LIZLLL();
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.llm.se.SmartClientLLMServiceImpl$LLMTaskRunnerManager", "runOnTask", "java/lang/Throwable", ProfileManager.VERSION);
                task.LIZLLL();
                return;
            }
        }
        if (task.c) {
            Future<?> futureSubmit2 = ((ExecutorService) this.LIZJ.p.getValue()).submit(task);
            this.LIZIZ.add(new C13JR(task, futureSubmit2));
            if (futureSubmit2 == null) {
                return;
            }
            try {
                futureSubmit2.get();
                return;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.llm.se.SmartClientLLMServiceImpl$LLMTaskRunnerManager", "runOnTask", "java/lang/Throwable", ProfileManager.VERSION);
                task.LIZLLL();
                return;
            }
        }
        this.LIZIZ.add(new C13JR(task, ((ExecutorService) this.LIZJ.p.getValue()).submit(task)));
    }
}
