package com.bytedance.android.ec.yata.common.executor;

import X.AbstractC20325814Yj;
import X.AbstractC20326314Yo;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

/* loaded from: classes37.dex */
public final class TaskQueue extends AbstractC20325814Yj {
    public final TaskRunner LIZLLL;
    public final boolean LJ = false;

    @Override // X.AbstractC20325814Yj
    public final void LIZIZ() {
        synchronized (this.LIZLLL) {
            this.LIZ = true;
            int size = ((ArrayList) this.LIZJ).size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((ArrayList) this.LIZJ).remove(size);
                } else {
                    this.LIZLLL.LIZLLL(this);
                }
            }
        }
    }

    public final void LIZJ() {
        synchronized (this.LIZLLL) {
            int size = ((ArrayList) this.LIZJ).size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((ArrayList) this.LIZJ).remove(size);
                } else {
                    this.LIZLLL.LIZLLL(this);
                }
            }
        }
    }

    public TaskQueue(TaskRunner taskRunner) {
        this.LIZLLL = taskRunner;
    }

    @Override // X.AbstractC20325814Yj
    public final void LIZ(AbstractC20326314Yo abstractC20326314Yo, long j) {
        synchronized (this.LIZLLL) {
            if (this.LIZ) {
                YaTaLog yaTaLog = YaTaLog.INSTANCE;
                AFLambdaS339S0000000_41 aFLambdaS339S0000000_41 = AFLambdaS339S0000000_41.get$arr$(8);
                yaTaLog.getClass();
                YaTaLog.LIZJ("TaskQueue", aFLambdaS339S0000000_41);
            } else if (LIZLLL(abstractC20326314Yo, j)) {
                this.LIZLLL.LIZLLL(this);
            }
        }
    }

    public final boolean LIZLLL(AbstractC20326314Yo abstractC20326314Yo, long j) {
        TaskQueue taskQueue = abstractC20326314Yo.LIZ;
        if (taskQueue != this) {
            if (taskQueue == null) {
                abstractC20326314Yo.LIZ = this;
            } else {
                "task is in multiple queues".toString();
                throw new IllegalStateException("task is in multiple queues");
            }
        }
        long jLIZIZ = this.LIZLLL.LJFF.LIZIZ();
        long j2 = jLIZIZ + j;
        int iIndexOf = ((ArrayList) this.LIZJ).indexOf(abstractC20326314Yo);
        if (iIndexOf != -1) {
            if (abstractC20326314Yo.LIZIZ <= j2) {
                YaTaLog yaTaLog = YaTaLog.INSTANCE;
                AFLambdaS339S0000000_41 aFLambdaS339S0000000_41 = AFLambdaS339S0000000_41.get$arr$(9);
                yaTaLog.getClass();
                YaTaLog.LIZJ("TaskQueue", aFLambdaS339S0000000_41);
                return false;
            }
            ((ArrayList) this.LIZJ).remove(iIndexOf);
        }
        abstractC20326314Yo.LIZIZ = j2;
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((AbstractC20326314Yo) it.next()).LIZIZ - jLIZIZ > j) {
                if (size == -1) {
                    break;
                }
            } else {
                size++;
            }
        }
        size = ((ArrayList) this.LIZJ).size();
        ((ArrayList) this.LIZJ).add(size, abstractC20326314Yo);
        if (size == 0) {
            return true;
        }
        return false;
    }
}
