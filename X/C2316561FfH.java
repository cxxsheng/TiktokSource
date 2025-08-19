package X;

import Y.ARunnableS47S1200000_50;
import bytekn.foundation.concurrent.executor.ThreadPool;
import bytekn.foundation.task.TaskStrategyType;
import com.ss.ugc.effectplatform.task.BaseTask;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316561FfH {
    public static boolean LJIIJ;
    public final int LIZ;
    public final C2316791Ffe LIZIZ;
    public final InterfaceExecutorC20350214dF LIZJ;
    public final C2316701FfV<String, InterfaceC2316841Ffj> LIZLLL;
    public final C2207331BKm<InterfaceC2316841Ffj> LJ;
    public final C2207331BKm<InterfaceC2316841Ffj> LJFF;
    public final C2315741Fdx LJI;
    public final C1793080weV LJII;
    public final C2316701FfV<String, InterfaceC2316841Ffj> LJIIIIZZ;
    public final Map<String, Long> LJIIIZ;

    public final void LIZ(InterfaceC2316841Ffj task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LJIIJ) {
            TaskStrategyType taskType = task.getTaskType();
            TaskStrategyType taskStrategyType = TaskStrategyType.IO;
            if (taskType != taskStrategyType) {
                this.LIZIZ.LIZ(task.getTaskType(), task, null);
                return;
            } else {
                this.LIZIZ.LIZ(taskStrategyType, task, null);
                return;
            }
        }
        this.LJIIIZ.put(task.getId(), Long.valueOf(System.currentTimeMillis()));
        if (task instanceof BaseTask) {
            ((BaseTask) task).LJII();
        }
        this.LIZJ.execute(new ARunnableS47S1200000_50(this, task.getTag(), task, 2));
    }

    public final void LIZIZ(String tag, BaseTask iTask) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(iTask, "iTask");
        if (LJIIJ) {
            C2316791Ffe c2316791Ffe = this.LIZIZ;
            c2316791Ffe.getClass();
            C2316531FfE c2316531FfE = c2316791Ffe.LIZ;
            c2316531FfE.getClass();
            if (C1020003s3.LIZIZ(tag)) {
                tag = "null";
            }
            iTask.LIZJ = tag;
            c2316531FfE.LIZIZ(iTask, null);
            return;
        }
        if (C1020003s3.LIZIZ(tag)) {
            tag = "null";
        }
        iTask.LIZJ = tag;
        LIZ(iTask);
    }

    public C2316561FfH(C708990Rkk c708990Rkk, int i, InterfaceExecutorC20350214dF interfaceExecutorC20350214dF) {
        this.LIZ = i;
        this.LIZIZ = new C2316791Ffe(c708990Rkk, interfaceExecutorC20350214dF);
        this.LIZJ = i > 0 ? ThreadPool.LIZ.createFixedExecutor(i, 30000L) : interfaceExecutorC20350214dF;
        this.LIZLLL = new C2316701FfV<>(true);
        this.LJ = new C2207331BKm<>();
        this.LJFF = new C2207331BKm<>();
        this.LJI = new C2315741Fdx();
        this.LJII = new C1793080weV(0);
        this.LJIIIIZZ = new C2316701FfV<>(true);
        this.LJIIIZ = new LinkedHashMap();
    }
}
