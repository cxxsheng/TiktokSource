package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919740zwn {
    public final Boolean LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final int LIZLLL;

    public C1919740zwn() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919740zwn)) {
            return false;
        }
        C1919740zwn c1919740zwn = (C1919740zwn) obj;
        return Intrinsics.areEqual(this.LIZ, c1919740zwn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919740zwn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919740zwn.LIZJ) && this.LIZLLL == c1919740zwn.LIZLLL;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankResultData(nextRequestAd=");
        sb.append(this.LIZ);
        sb.append(", nextAdType=");
        sb.append(this.LIZIZ);
        sb.append(", forcePlayTime=");
        sb.append(this.LIZJ);
        sb.append(", triggerSource=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1919740zwn(int i) {
        this(Boolean.FALSE, -1, -1, -1);
    }

    public C1919740zwn(Boolean bool, Integer num, Integer num2, int i) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = i;
    }
}
