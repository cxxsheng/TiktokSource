package X;

import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.legoimpl.BootFinishTask;
import com.ss.android.ugc.aweme.experiment.OptPreloadConfigsAB;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Lazy;

/* renamed from: X.01dU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC420101dU implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Lazy lazy = OptPreloadConfigsAB.LIZ;
        int iIntValue = ((Number) OptPreloadConfigsAB.LIZ.getValue()).intValue();
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                Task.call(new Callable() { // from class: X.01bk
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        runnable.run();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cost: ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilderCache.release(sb);
                        return 0;
                    }
                }, Task.BACKGROUND_EXECUTOR);
            }
        } else {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add((LegoTask) new BootFinishTask(runnable));
            transaction.commit();
        }
    }
}
