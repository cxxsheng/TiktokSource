package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624220OTp {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C624220OTp)) {
            return false;
        }
        C624220OTp c624220OTp = (C624220OTp) obj;
        return Intrinsics.areEqual(this.LIZ, c624220OTp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c624220OTp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c624220OTp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c624220OTp.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLiveLayoutPadding(top=");
        sb.append(this.LIZ);
        sb.append(", bottom=");
        sb.append(this.LIZIZ);
        sb.append(", left=");
        sb.append(this.LIZJ);
        sb.append(", right=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C624220OTp(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
