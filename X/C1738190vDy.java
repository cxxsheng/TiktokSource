package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.im.fps.DropType;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738190vDy {
    public static final ConcurrentLinkedDeque<C1738190vDy> LJ = new ConcurrentLinkedDeque<>();

    @SerializedName("drop_type")
    public DropType LIZ;

    @SerializedName("event")
    public List<C1738210vE0> LIZIZ;

    @SerializedName("action")
    public List<C1738170vDw> LIZJ;

    @SerializedName("duration")
    public long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1738190vDy)) {
            return false;
        }
        C1738190vDy c1738190vDy = (C1738190vDy) obj;
        return this.LIZ == c1738190vDy.LIZ && Intrinsics.areEqual(this.LIZIZ, c1738190vDy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1738190vDy.LIZJ) && this.LIZLLL == c1738190vDy.LIZLLL;
    }

    public final int hashCode() {
        DropType dropType = this.LIZ;
        int iHashCode = (dropType == null ? 0 : dropType.hashCode()) * 31;
        List<C1738210vE0> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C1738170vDw> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameMetrics(dropType=");
        sb.append(this.LIZ);
        sb.append(", eventList=");
        sb.append(this.LIZIZ);
        sb.append(", actionList=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1738170vDw> LIZ() {
        return this.LIZJ;
    }

    public final DropType LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public C1738190vDy() {
        this(null, null, null, 0L);
    }

    public final void LIZLLL() {
        this.LIZLLL = 0L;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        ConcurrentLinkedDeque<C1738190vDy> concurrentLinkedDeque = LJ;
        synchronized (concurrentLinkedDeque) {
            concurrentLinkedDeque.offer(this);
        }
    }

    public C1738190vDy(DropType dropType, List<C1738210vE0> list, List<C1738170vDw> list2, long j) {
        this.LIZ = dropType;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = j;
    }
}
