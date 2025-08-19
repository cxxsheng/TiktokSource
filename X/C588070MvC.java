package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588070MvC {
    public final List<Integer> LIZ;
    public final List<C01F5> LIZIZ;
    public final List<C589350MxG> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C588070MvC)) {
            return false;
        }
        C588070MvC c588070MvC = (C588070MvC) obj;
        return Intrinsics.areEqual(this.LIZ, c588070MvC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c588070MvC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c588070MvC.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C01F5> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<C589350MxG> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridListPreloadCard(interrupt=");
        sb.append(this.LIZ);
        sb.append(", nativeCard=");
        sb.append(this.LIZIZ);
        sb.append(", lynxCard=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C588070MvC(List interrupt, List list) {
        Intrinsics.checkNotNullParameter(interrupt, "interrupt");
        this.LIZ = interrupt;
        this.LIZIZ = null;
        this.LIZJ = list;
    }
}
