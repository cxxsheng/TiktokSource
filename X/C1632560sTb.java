package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sTb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632560sTb<T> {
    public final T LIZ;
    public final long LIZIZ;
    public final TimeUnit LIZJ;

    public final int hashCode() {
        int iHashCode;
        T t2 = this.LIZ;
        if (t2 != null) {
            iHashCode = t2.hashCode();
        } else {
            iHashCode = 0;
        }
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 31)))) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timed[time=");
        sb.append(this.LIZIZ);
        sb.append(", unit=");
        sb.append(this.LIZJ);
        sb.append(", value=");
        sb.append(this.LIZ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1632560sTb)) {
            return false;
        }
        C1632560sTb c1632560sTb = (C1632560sTb) obj;
        if (!ObjectHelper.LIZ(this.LIZ, c1632560sTb.LIZ) || this.LIZIZ != c1632560sTb.LIZIZ || !ObjectHelper.LIZ(this.LIZJ, c1632560sTb.LIZJ)) {
            return false;
        }
        return true;
    }

    public C1632560sTb(T t2, long j, TimeUnit timeUnit) {
        this.LIZ = t2;
        this.LIZIZ = j;
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        this.LIZJ = timeUnit;
    }
}
