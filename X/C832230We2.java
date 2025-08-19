package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0We2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832230We2 {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public C832230We2() {
        this(null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C832230We2)) {
            return false;
        }
        C832230We2 c832230We2 = (C832230We2) obj;
        return Intrinsics.areEqual(this.LIZ, c832230We2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c832230We2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c832230We2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c832230We2.LIZLLL);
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
        sb.append("PaddingData(customLeftPadding=");
        sb.append(this.LIZ);
        sb.append(", customTopPadding=");
        sb.append(this.LIZIZ);
        sb.append(", customRightPadding=");
        sb.append(this.LIZJ);
        sb.append(", customBottomPadding=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C832230We2(Integer num, Integer num2, int i) {
        num = (i & 2) != 0 ? null : num;
        num2 = (i & 8) != 0 ? null : num2;
        this.LIZ = null;
        this.LIZIZ = num;
        this.LIZJ = null;
        this.LIZLLL = num2;
    }
}
