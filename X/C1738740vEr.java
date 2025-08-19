package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738740vEr {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Boolean LIZLLL;
    public final int LJ;
    public final List<Integer> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1738740vEr() {
        this((String) null, (Integer) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), (Boolean) (0 == true ? 1 : 0), (List) (0 == true ? 1 : 0), 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1738740vEr)) {
            return false;
        }
        C1738740vEr c1738740vEr = (C1738740vEr) obj;
        return Intrinsics.areEqual(this.LIZ, c1738740vEr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1738740vEr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1738740vEr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1738740vEr.LIZLLL) && this.LJ == c1738740vEr.LJ && Intrinsics.areEqual(this.LJFF, c1738740vEr.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31) + this.LJ) * 31;
        List<Integer> list = this.LJFF;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZ);
        sb.append(',');
        sb.append(this.LIZIZ);
        sb.append(',');
        sb.append(this.LIZJ);
        sb.append(',');
        sb.append(this.LIZLLL);
        sb.append(',');
        sb.append(this.LJ);
        sb.append(',');
        sb.append(this.LJFF);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[sessionId=");
        sb.append(this.LIZ);
        sb.append(", realCount=");
        sb.append(this.LIZIZ);
        sb.append(", showCount=");
        sb.append(this.LIZJ);
        sb.append(", hasBind=");
        sb.append(this.LIZLLL);
        sb.append(", sessionType=");
        sb.append(this.LJ);
        sb.append(",groups=");
        sb.append(this.LJFF);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1738740vEr(String sessionId, Integer num, Integer num2, Boolean bool, int i, List<Integer> list) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = sessionId;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = bool;
        this.LJ = i;
        this.LJFF = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1738740vEr(String str, Integer num, Integer num2, Boolean bool, List list, int i) {
        int i2;
        List list2 = list;
        Boolean bool2 = bool;
        Integer num3 = num2;
        Integer num4 = num;
        String str2 = (i & 1) != 0 ? "" : str;
        num4 = (i & 2) != 0 ? 0 : num4;
        num3 = (i & 4) != 0 ? 0 : num3;
        bool2 = (i & 8) != 0 ? Boolean.FALSE : bool2;
        if ((i & 16) != 0) {
            i2 = -1000;
        } else {
            i2 = 0;
        }
        this(str2, num4, num3, bool2, i2, (List<Integer>) ((i & 32) != 0 ? null : list2));
    }
}
