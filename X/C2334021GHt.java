package X;

import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334021GHt {
    public final Object[] LIZ;
    public final AtomicInteger LIZIZ;
    public final Flow LIZJ;
    public final AtomicBoolean LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2334021GHt)) {
            return false;
        }
        C2334021GHt c2334021GHt = (C2334021GHt) obj;
        return Intrinsics.areEqual(this.LIZ, c2334021GHt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2334021GHt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2334021GHt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2334021GHt.LIZLLL) && this.LJ == c2334021GHt.LJ;
    }

    public final int hashCode() {
        return (((((((Arrays.hashCode(this.LIZ) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ;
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
        sb.append(", index=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2334021GHt(Object[] results, AtomicInteger count, Flow parentData, AtomicBoolean error, int i) {
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(parentData, "parentData");
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ = results;
        this.LIZIZ = count;
        this.LIZJ = parentData;
        this.LIZLLL = error;
        this.LJ = i;
    }
}
