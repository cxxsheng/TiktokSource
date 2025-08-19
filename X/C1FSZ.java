package X;

import com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FSZ, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FSZ<Param, Target> {
    public final String LIZ;
    public final Param LIZIZ;
    public final AtomicInteger LIZJ;
    public int LIZLLL;
    public final AtomicBoolean LJ;

    public abstract void LIZIZ(PrioritySerialTaskScheduler prioritySerialTaskScheduler);

    public void LIZJ(PrioritySerialTaskScheduler callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public boolean LIZLLL() {
        return false;
    }

    public final void LIZ(int i) {
        this.LIZJ.set(i);
    }

    public C1FSZ(String mTaskId, Param param) {
        Intrinsics.checkNotNullParameter(mTaskId, "mTaskId");
        this.LIZ = mTaskId;
        this.LIZIZ = param;
        this.LIZJ = new AtomicInteger(-1);
        this.LJ = new AtomicBoolean(false);
        LIZ(0);
    }
}
