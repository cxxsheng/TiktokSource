package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918890zvQ {
    public final boolean LIZ = true;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918890zvQ)) {
            return false;
        }
        C1918890zvQ c1918890zvQ = (C1918890zvQ) obj;
        return this.LIZ == c1918890zvQ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1918890zvQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918890zvQ.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConflictDetectConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", valueDiffWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(", valueDiffBlackList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1918890zvQ(List list, List list2) {
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
