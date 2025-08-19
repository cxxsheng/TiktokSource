package X;

import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334011GHs<T> {
    public final Object[] LIZ;
    public final AtomicInteger LIZIZ;
    public final Flow LIZJ;
    public final AtomicBoolean LIZLLL;
    public final T LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2334011GHs)) {
            return false;
        }
        C2334011GHs c2334011GHs = (C2334011GHs) obj;
        return Intrinsics.areEqual(this.LIZ, c2334011GHs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2334011GHs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2334011GHs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2334011GHs.LIZLLL) && Intrinsics.areEqual(this.LJ, c2334011GHs.LJ) && this.LJFF == c2334011GHs.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((((((Arrays.hashCode(this.LIZ) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        T t2 = this.LJ;
        return ((iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Info(results=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", parentData=");
        sb.append(this.LIZJ);
        sb.append(", error=");
        sb.append(this.LIZLLL);
        sb.append(", input=");
        sb.append(this.LJ);
        sb.append(", index=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2334011GHs(Object[] results, AtomicInteger count, Flow parentData, AtomicBoolean error, T t2, int i) {
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(parentData, "parentData");
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ = results;
        this.LIZIZ = count;
        this.LIZJ = parentData;
        this.LIZLLL = error;
        this.LJ = t2;
        this.LJFF = i;
    }
}
