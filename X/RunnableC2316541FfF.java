package X;

import bytekn.foundation.task.TaskStrategyType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.effectplatform.task.BaseTask;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2316541FfF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2316531FfE a;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2316841Ffj next;
        long jCurrentTimeMillis;
        String strRelease;
        Map<String, Object> map;
        Object obj;
        Long lValueOf;
        TaskStrategyType taskType;
        C2316531FfE c2316531FfE = this.a;
        c2316531FfE.LJFF.LIZ();
        if (!c2316531FfE.LIZLLL.isEmpty()) {
            Iterator<InterfaceC2316841Ffj> it = c2316531FfE.LIZLLL.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (!(next instanceof BaseTask) || (taskType = c2316531FfE.LJIIJ.get(((BaseTask) next).LJ())) == null) {
                    taskType = next.getTaskType();
                }
                if (next.getTaskType() != taskType) {
                    C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                    String strStringPlus = Intrinsics.stringPlus("[TaskStrategy][任务类型切换 - 读取]", C2316531FfE.LIZJ(next));
                    c2318031Fhe.getClass();
                    C2318031Fhe.LIZJ("JKL", strStringPlus);
                }
                next.LIZ(taskType);
                C1793080weV c1793080weVLIZIZ = c2316531FfE.LIZIZ.LIZIZ(taskType);
                int iLIZ = c2316531FfE.LIZIZ.LIZ(taskType);
                if (c1793080weVLIZIZ.LIZIZ() < iLIZ) {
                    if (next.getTaskType() == TaskStrategyType.PRELOAD) {
                        C2316781Ffd c2316781Ffd = c2316531FfE.LIZIZ;
                        TaskStrategyType taskStrategyType = TaskStrategyType.DOWNLOAD;
                        if (c2316781Ffd.LIZIZ(taskStrategyType).LIZIZ() >= c2316531FfE.LIZIZ.LIZ(taskStrategyType) * c2316531FfE.LIZIZ.LIZJ) {
                            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                            String strStringPlus2 = Intrinsics.stringPlus("[TaskStrategy][预加载任务][不允许-下载任务已满]", C2316531FfE.LIZJ(next));
                            c2318031Fhe2.getClass();
                            C2318031Fhe.LIZJ("JKL", strStringPlus2);
                        }
                    }
                    c2316531FfE.LIZLLL.remove(next);
                    break;
                }
                c2316531FfE.LJIIIZ.LIZJ();
                C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[TaskStrategy][并发已满跳过 - ");
                sb.append(taskType);
                sb.append(" - ");
                sb.append(iLIZ);
                sb.append(']');
                sb.append(C2316531FfE.LIZJ(next));
                String strRelease2 = StringBuilderCache.release(sb);
                c2318031Fhe3.getClass();
                C2318031Fhe.LIZJ("JKL", strRelease2);
            }
            next = null;
        } else {
            next = null;
        }
        c2316531FfE.LJFF.LIZIZ();
        if (next == null) {
            return;
        }
        if (this.a.LJI.LIZIZ() > 0) {
            this.a.LJI.LIZ();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C2316831Ffi c2316831Ffi = this.a.LJIIIIZZ.get(next.getId());
        if (c2316831Ffi != null && (lValueOf = Long.valueOf(c2316831Ffi.LJI)) != null) {
            jCurrentTimeMillis = lValueOf.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
        next.LIZIZ(jCurrentTimeMillis3);
        C2318031Fhe c2318031Fhe4 = C2318031Fhe.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[TaskStrategy][开始]");
        this.a.getClass();
        sb2.append(C2316531FfE.LIZJ(next));
        sb2.append("[等待: ");
        sb2.append(jCurrentTimeMillis3);
        sb2.append("][线程ID: ");
        sb2.append(ThreadMethodProxy.currentThread().getId());
        sb2.append(']');
        this.a.getClass();
        if (c2316831Ffi != null && (map = c2316831Ffi.LIZ) != null && (obj = ((LinkedHashMap) map).get("effect_index")) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[Index: ");
            sb3.append(obj);
            sb3.append(']');
            strRelease = StringBuilderCache.release(sb3);
        } else {
            strRelease = "";
        }
        sb2.append(strRelease);
        String strRelease3 = StringBuilderCache.release(sb2);
        c2318031Fhe4.getClass();
        C2318031Fhe.LIZLLL("JKL", strRelease3);
        this.a.LIZIZ.LIZIZ(next.getTaskType()).LIZJ();
        this.a.LIZJ.put(next.getId(), next);
        next.run();
        this.a.LIZJ.remove(next.getId());
        this.a.LJIIIIZZ.remove(next.getId());
        this.a.LIZIZ.LIZIZ(next.getTaskType()).LIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[TaskStrategy][结束]");
        this.a.getClass();
        sb4.append(C2316531FfE.LIZJ(next));
        sb4.append("[耗时: ");
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb4.append(']');
        C2318031Fhe.LIZLLL("JKL", StringBuilderCache.release(sb4));
        C2316531FfE c2316531FfE2 = this.a;
        c2316531FfE2.getClass();
        if (c2316531FfE2.LJIIIZ.LIZIZ() != 0) {
            c2316531FfE2.LJIIIZ.LIZ();
            c2316531FfE2.LIZ.execute(new RunnableC2316541FfF(c2316531FfE2));
        } else if (c2316531FfE2.LIZJ.isEmpty() && (!c2316531FfE2.LIZLLL.isEmpty())) {
            c2316531FfE2.LIZ.execute(new RunnableC2316541FfF(c2316531FfE2));
        }
        if (c2316531FfE2.LJ.contains(next)) {
            c2316531FfE2.LJ.remove(next);
            c2316531FfE2.LIZLLL.add(next);
            if (next instanceof BaseTask) {
                ((BaseTask) next).LIZLLL = false;
            }
            C2318031Fhe.LIZJ("JKL", Intrinsics.stringPlus("[TaskStrategy][暂停][重新加入到等待队列]", C2316531FfE.LIZJ(next)));
            c2316531FfE2.LIZ.execute(new RunnableC2316541FfF(c2316531FfE2));
        }
    }

    public RunnableC2316541FfF(C2316531FfE c2316531FfE) {
        this.a = c2316531FfE;
    }
}
