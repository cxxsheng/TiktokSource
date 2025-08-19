package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2A, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E2A {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0E2A)) {
            return false;
        }
        C0E2A c0e2a = (C0E2A) obj;
        return Intrinsics.areEqual(this.LIZ, c0e2a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0e2a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0e2a.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0e2a.LIZLLL);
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
        sb.append("TabIndicatorSliceStyle(widthDp=");
        sb.append(this.LIZ);
        sb.append(", heightDp=");
        sb.append(this.LIZIZ);
        sb.append(", bgColor=");
        sb.append(this.LIZJ);
        sb.append(", bottomDp=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0E2A() {
        this(null, null, null, null);
    }

    public C0E2A(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
