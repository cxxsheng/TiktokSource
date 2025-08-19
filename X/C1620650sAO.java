package X;

import android.util.LongSparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sAO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620650sAO implements InterfaceC1620720sAV {
    public final String LIZ;
    public final LongSparseArray<C1620670sAQ> LIZIZ;
    public long LIZJ;
    public Disposable LIZLLL;

    public C1620650sAO(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = roomId;
        this.LIZIZ = new LongSparseArray<>();
    }

    public final void LIZIZ(C1620670sAQ task) {
        Intrinsics.checkNotNullParameter(task, "task");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Room(");
        sb.append(this.LIZ);
        sb.append(") NfaTimerManager Add Task: [");
        sb.append(task.LIZ);
        sb.append(',');
        sb.append(task.LIZIZ);
        sb.append("]}");
        C1620270s9m.LIZLLL(StringBuilderCache.release(sb));
        this.LIZIZ.put(task.LIZIZ, task);
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            if (this.LIZJ > task.LIZIZ) {
                disposable.dispose();
            } else {
                return;
            }
        }
        this.LIZLLL = AndroidSchedulers.mainThread().scheduleDirect(new RunnableC1620660sAP(task.LIZ, task.LIZIZ, task.LIZJ, this), task.LIZIZ - System.nanoTime(), TimeUnit.NANOSECONDS);
        this.LIZJ = task.LIZIZ;
    }

    public final void LIZJ(C1620670sAQ task) {
        Intrinsics.checkNotNullParameter(task, "task");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Room(");
        sb.append(this.LIZ);
        sb.append(") NfaTimerManager Remove Task: [");
        sb.append(task.LIZ);
        sb.append(',');
        sb.append(task.LIZIZ);
        sb.append("}] waitingRunnableTime:");
        sb.append(this.LIZJ);
        C1620270s9m.LIZLLL(StringBuilderCache.release(sb));
        long j = task.LIZIZ;
        if (j == this.LIZJ) {
            Disposable disposable = this.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZ(this.LIZJ, task.LIZ);
            return;
        }
        this.LIZIZ.remove(j);
    }

    @Override // X.InterfaceC1620720sAV
    public final void LIZ(long j, String runnableName) {
        boolean z;
        Disposable disposableScheduleDirect;
        Intrinsics.checkNotNullParameter(runnableName, "runnableName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Room(");
        sb.append(this.LIZ);
        sb.append(") NfaTimerManager onRunnableFinished: [");
        sb.append(runnableName);
        sb.append(',');
        sb.append(j);
        sb.append(',');
        if (this.LIZIZ.indexOfKey(j) >= 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("}]");
        C1620270s9m.LIZLLL(StringBuilderCache.release(sb));
        if (this.LIZIZ.indexOfKey(j) < 0) {
            return;
        }
        this.LIZIZ.remove(j);
        this.LIZLLL = null;
        this.LIZJ = 0L;
        if (this.LIZIZ.size() > 0) {
            long jKeyAt = this.LIZIZ.keyAt(0);
            long jNanoTime = jKeyAt - System.nanoTime();
            C1620670sAQ c1620670sAQ = this.LIZIZ.get(jKeyAt);
            if (c1620670sAQ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Room(");
                sb2.append(this.LIZ);
                sb2.append(") NfaTimerManager Next   Runnable: [");
                sb2.append(c1620670sAQ.LIZ);
                sb2.append(',');
                sb2.append(c1620670sAQ.LIZIZ);
                sb2.append(',');
                sb2.append(jNanoTime);
                sb2.append("}]");
                C1620270s9m.LIZLLL(StringBuilderCache.release(sb2));
                RunnableC1620660sAP runnableC1620660sAP = new RunnableC1620660sAP(c1620670sAQ.LIZ, jKeyAt, c1620670sAQ.LIZJ, this);
                if (jNanoTime > 0) {
                    disposableScheduleDirect = AndroidSchedulers.mainThread().scheduleDirect(runnableC1620660sAP, jNanoTime, TimeUnit.NANOSECONDS);
                } else {
                    disposableScheduleDirect = AndroidSchedulers.mainThread().scheduleDirect(runnableC1620660sAP);
                }
                this.LIZLLL = disposableScheduleDirect;
                this.LIZJ = jKeyAt;
            }
        }
    }
}
