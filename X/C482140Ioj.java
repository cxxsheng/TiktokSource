package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ioj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C482140Ioj {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public final HashSet<String> LIZJ;
    public final HashMap<String, List<AbstractRunnableC482130Ioi>> LIZLLL;
    public final ConcurrentSkipListSet<String> LJ;
    public final ReentrantLock LJFF;

    public C482140Ioj(BdpAppContext mAppContext) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.LIZ = mAppContext;
        this.LIZIZ = "LaunchTaskQueue";
        this.LIZJ = new HashSet<>();
        this.LIZLLL = new HashMap<>();
        this.LJ = new ConcurrentSkipListSet<>();
        this.LJFF = new ReentrantLock();
    }

    public final void LIZLLL(AbstractRunnableC482130Ioi abstractRunnableC482130Ioi) {
        BdpAppContextLogger log = this.LIZ.getLog();
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#runTaskImmediately task=");
        sb.append(abstractRunnableC482130Ioi.b);
        log.i(str, StringBuilderCache.release(sb));
        abstractRunnableC482130Ioi.run();
        LIZIZ(abstractRunnableC482130Ioi.b);
    }

    public final int LIZ(AbstractRunnableC482130Ioi abstractRunnableC482130Ioi) {
        this.LJFF.lock();
        try {
            int i = 0;
            for (String str : abstractRunnableC482130Ioi.c) {
                if (!this.LIZJ.contains(str)) {
                    List<AbstractRunnableC482130Ioi> arrayList = this.LIZLLL.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(abstractRunnableC482130Ioi);
                    this.LIZLLL.put(str, arrayList);
                    i++;
                }
            }
            abstractRunnableC482130Ioi.d.compareAndSet(0, i);
            return i;
        } finally {
            this.LJFF.unlock();
        }
    }

    public final void LIZJ(final AbstractRunnableC482130Ioi task) {
        Intrinsics.checkNotNullParameter(task, "task");
        BdpAppContextLogger log = this.LIZ.getLog();
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#postRun task=");
        sb.append(task);
        log.i(str, StringBuilderCache.release(sb));
        this.LJ.add(task.b);
        int iLIZ = LIZ(task);
        if (BdpTrace.ENABLE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LaunchTaskQueue postRun task=");
            sb2.append(task);
            BdpTrace.appendTrace(StringBuilderCache.release(sb2), null);
        }
        if (iLIZ == 0) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.priority(BdpTask.Priority.LOW);
            builder.nonCancel();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("LaunchTaskQueue postRun run task=");
            sb3.append(task);
            builder.trace(StringBuilderCache.release(sb3));
            builder.runnable(new Runnable() { // from class: X.0Iol
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(task);
                }
            });
            builder.start();
        }
    }

    public final void LIZIZ(String doneTag) {
        Intrinsics.checkNotNullParameter(doneTag, "doneTag");
        ArrayList arrayList = new ArrayList();
        this.LJ.remove(doneTag);
        this.LJFF.lock();
        try {
            this.LIZJ.add(doneTag);
            List<AbstractRunnableC482130Ioi> list = this.LIZLLL.get(doneTag);
            BdpAppContextLogger log = this.LIZ.getLog();
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#markTaskDone doneTag=");
            sb.append(doneTag);
            sb.append(" depends=");
            sb.append(list);
            sb.append(" remaining=");
            sb.append(this.LJ);
            log.i(str, StringBuilderCache.release(sb));
            if (list != null && (!list.isEmpty())) {
                Iterator<AbstractRunnableC482130Ioi> it = list.iterator();
                while (it.hasNext()) {
                    AbstractRunnableC482130Ioi next = it.next();
                    if (next.d.decrementAndGet() == 0) {
                        it.remove();
                        Condition condition = next.a;
                        if (condition != null) {
                            condition.signalAll();
                            next.a = null;
                        } else {
                            arrayList.add(next);
                        }
                    }
                }
            }
            this.LJFF.unlock();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                final AbstractRunnableC482130Ioi abstractRunnableC482130Ioi = (AbstractRunnableC482130Ioi) it2.next();
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.onCPU();
                builder.priority(BdpTask.Priority.LOW);
                builder.nonCancel();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LaunchTaskQueue markTaskDone run task=");
                sb2.append(abstractRunnableC482130Ioi);
                builder.trace(StringBuilderCache.release(sb2));
                builder.runnable(new Runnable() { // from class: X.0Iok
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZLLL(abstractRunnableC482130Ioi);
                    }
                });
                builder.start();
            }
        } catch (Throwable th) {
            this.LJFF.unlock();
            throw th;
        }
    }

    public final void LJ(AbstractRunnableC482130Ioi task) {
        Intrinsics.checkNotNullParameter(task, "task");
        BdpAppContextLogger log = this.LIZ.getLog();
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#waitRun task=");
        sb.append(task);
        log.i(str, StringBuilderCache.release(sb));
        this.LJ.add(task.b);
        if (LIZ(task) != 0) {
            this.LJFF.lock();
            try {
                if (task.d.get() != 0) {
                    while (true) {
                        if (task.a == null) {
                            task.a = this.LJFF.newCondition();
                        }
                        Condition condition = task.a;
                        if (condition != null) {
                            condition.await(5000L, TimeUnit.MILLISECONDS);
                        }
                        if (task.d.get() == 0) {
                            break;
                        }
                        BdpAppContextLogger log2 = this.LIZ.getLog();
                        String str2 = this.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("#waitRun (timeout) task=");
                        sb2.append(task);
                        log2.e(str2, StringBuilderCache.release(sb2));
                    }
                }
            } finally {
                this.LJFF.unlock();
            }
        }
        LIZLLL(task);
    }
}
