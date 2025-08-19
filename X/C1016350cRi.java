package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016350cRi {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1016350cRi)) {
            return false;
        }
        C1016350cRi c1016350cRi = (C1016350cRi) obj;
        return Intrinsics.areEqual(this.LIZ, c1016350cRi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1016350cRi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1016350cRi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1016350cRi.LIZLLL) && Intrinsics.areEqual(this.LJ, c1016350cRi.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseBtnConfig(nativeCloseBtn=");
        sb.append(this.LIZ);
        sb.append(", closeBtnStyle=");
        sb.append(this.LIZIZ);
        sb.append(", originHeight=");
        sb.append(this.LIZJ);
        sb.append(", maxHeight=");
        sb.append(this.LIZLLL);
        sb.append(", style=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1016350cRi(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
    }
}
