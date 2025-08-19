package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14QC, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14QC {
    public final String LIZ;
    public final List<C2324321Frn> LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14QC)) {
            return false;
        }
        C14QC c14qc = (C14QC) obj;
        return Intrinsics.areEqual(this.LIZ, c14qc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14qc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14qc.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C2324321Frn> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetMoreCard(moreText=");
        sb.append(this.LIZ);
        sb.append(", cardList=");
        sb.append(this.LIZIZ);
        sb.append(", expandNum=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14QC() {
        this(null, null, null);
    }

    public C14QC(String str, List<C2324321Frn> list, Integer num) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = num;
    }
}
