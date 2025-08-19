package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840710xtK {
    public final Integer LIZ;
    public final Integer LIZIZ = null;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840710xtK)) {
            return false;
        }
        C1840710xtK c1840710xtK = (C1840710xtK) obj;
        return Intrinsics.areEqual(this.LIZ, c1840710xtK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1840710xtK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1840710xtK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1840710xtK.LIZLLL);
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
        sb.append("MarginModel(leftMargin=");
        sb.append(this.LIZ);
        sb.append(", topMargin=");
        sb.append(this.LIZIZ);
        sb.append(", rightMargin=");
        sb.append(this.LIZJ);
        sb.append(", bottomMargin=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1840710xtK(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
