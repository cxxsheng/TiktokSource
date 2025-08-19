package X;

import com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FSQ, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FSQ<Param, Target> {
    public final String LIZ;
    public final Param LIZIZ;
    public final AtomicInteger LIZJ;
    public int LIZLLL;
    public final AtomicBoolean LJ;
    public Target LJFF;

    public abstract void LIZIZ(PrioritySerialTaskScheduler prioritySerialTaskScheduler);

    public boolean LIZJ() {
        return false;
    }

    public final void LIZ(int i) {
        this.LIZJ.set(i);
    }

    public C1FSQ(String mTaskId, Param param) {
        Intrinsics.checkNotNullParameter(mTaskId, "mTaskId");
        this.LIZ = mTaskId;
        this.LIZIZ = param;
        this.LIZJ = new AtomicInteger(-1);
        this.LJ = new AtomicBoolean(false);
        LIZ(0);
    }
}
