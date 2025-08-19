package com.bytedance.android.format.player.task;

import X.AbstractC2278851E1o;
import android.os.Handler;
import com.bytedance.android.format.player.task.PlayerTaskQueue;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PlayerTaskQueue {
    public static final /* synthetic */ int LJI = 0;
    public final List<AbstractC2278851E1o> LIZ;
    public final Set<AbstractC2278851E1o> LIZIZ;
    public final PthreadHandlerThreadV2 LIZJ;
    public final Lazy LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;

    public final Handler LIZIZ() {
        return (Handler) this.LIZLLL.getValue();
    }

    public final void LIZJ() {
        if (!this.LJFF) {
            LIZIZ().post(new Runnable() { // from class: X.1E1h
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PlayerTaskQueue playerTaskQueue = this.a;
                    Iterator it = ((ArrayList) playerTaskQueue.LIZ).iterator();
                    while (it.hasNext()) {
                        AbstractC2278851E1o abstractC2278851E1o = (AbstractC2278851E1o) it.next();
                        if (abstractC2278851E1o.LIZJ() && !playerTaskQueue.LIZIZ.contains(abstractC2278851E1o) && !abstractC2278851E1o.LIZIZ()) {
                            playerTaskQueue.LIZIZ.add(abstractC2278851E1o);
                            abstractC2278851E1o.LJII();
                            abstractC2278851E1o.LIZIZ = true;
                            PlayerTaskQueue playerTaskQueue2 = abstractC2278851E1o.LIZJ;
                            if (playerTaskQueue2 != null) {
                                playerTaskQueue2.LIZJ();
                            }
                        } else if (!abstractC2278851E1o.LIZIZ() && !abstractC2278851E1o.LIZJ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("skip ");
                            sb.append(abstractC2278851E1o.getClass());
                            sb.append(" for dep");
                            C1322350kPG.LIZIZ("PlayerTaskQueue", StringBuilderCache.release(sb));
                        }
                    }
                }
            });
        }
    }

    public final void LIZ(final List<? extends AbstractC2278851E1o> tasks) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        if (this.LJ) {
            return;
        }
        LIZIZ().post(new Runnable() { // from class: X.1E1l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<AbstractC2278851E1o> list = tasks;
                PlayerTaskQueue queue = this;
                for (AbstractC2278851E1o abstractC2278851E1o : list) {
                    abstractC2278851E1o.getClass();
                    Intrinsics.checkNotNullParameter(queue, "queue");
                    abstractC2278851E1o.LIZJ = queue;
                }
                ((ArrayList) this.LIZ).addAll(tasks);
                this.LIZJ();
            }
        });
    }

    public PlayerTaskQueue(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = new ArrayList();
        this.LIZIZ = new LinkedHashSet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_queue_");
        sb.append(id);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
        this.LIZJ = pthreadHandlerThreadV2;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 6));
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.LJFF = true;
    }
}
