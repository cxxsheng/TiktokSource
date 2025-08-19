package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JR {
    public final C13JI LIZ;
    public final Future<?> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13JR)) {
            return false;
        }
        C13JR c13jr = (C13JR) obj;
        return Intrinsics.areEqual(this.LIZ, c13jr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c13jr.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Future<?> future = this.LIZIZ;
        return iHashCode + (future == null ? 0 : future.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskSubmitTaskQueueData(task=");
        sb.append(this.LIZ);
        sb.append(", future=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C13JR(C13JI task, Future<?> future) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = task;
        this.LIZIZ = future;
    }
}
