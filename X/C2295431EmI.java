package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.cachalot.api.TaskInfo;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295431EmI<T> {
    public int LIZ;
    public final int LIZIZ;
    public final T LIZJ;
    public final Long LIZLLL;
    public final TaskInfo LJ;
    public volatile RecyclerView.ViewHolder LJFF;
    public Future<C2295481EmN<RecyclerView.ViewHolder>> LJI;
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIIZ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIJ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIJJI = new AtomicBoolean(false);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2295431EmI)) {
            return false;
        }
        C2295431EmI c2295431EmI = (C2295431EmI) obj;
        return this.LIZ == c2295431EmI.LIZ && this.LIZIZ == c2295431EmI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2295431EmI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2295431EmI.LIZLLL) && Intrinsics.areEqual(this.LJ, c2295431EmI.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        T t2 = this.LIZJ;
        int iHashCode = (i + (t2 == null ? 0 : t2.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        TaskInfo taskInfo = this.LJ;
        return iHashCode2 + (taskInfo != null ? taskInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheInfo(position=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", timeout=");
        sb.append(this.LIZLLL);
        sb.append(", taskInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2295431EmI(int i, int i2, TaskInfo taskInfo, Long l, Object obj) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = obj;
        this.LIZLLL = l;
        this.LJ = taskInfo;
    }
}
