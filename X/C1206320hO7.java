package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206320hO7 {
    public final C1206340hO9 LIZ;
    public final C1206360hOB LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public C1206320hO7() {
        this(null, null, false, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1206320hO7)) {
            return false;
        }
        C1206320hO7 c1206320hO7 = (C1206320hO7) obj;
        return Intrinsics.areEqual(this.LIZ, c1206320hO7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1206320hO7.LIZIZ) && this.LIZJ == c1206320hO7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1206320hO7.LIZLLL) && Intrinsics.areEqual(this.LJ, c1206320hO7.LJ);
    }

    public final int hashCode() {
        C1206340hO9 c1206340hO9 = this.LIZ;
        int iHashCode = (c1206340hO9 == null ? 0 : c1206340hO9.hashCode()) * 31;
        C1206360hOB c1206360hOB = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (c1206360hOB == null ? 0 : c1206360hOB.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryTextConfig(size=");
        sb.append(this.LIZ);
        sb.append(", select=");
        sb.append(this.LIZIZ);
        sb.append(", enableClickToAlter=");
        sb.append(this.LIZJ);
        sb.append(", background=");
        sb.append(this.LIZLLL);
        sb.append(", textColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1206320hO7(C1206340hO9 c1206340hO9, C1206360hOB c1206360hOB, boolean z, Integer num, Integer num2, int i) {
        c1206340hO9 = (i & 1) != 0 ? null : c1206340hO9;
        c1206360hOB = (i & 2) != 0 ? null : c1206360hOB;
        z = (i & 4) != 0 ? false : z;
        num = (i & 8) != 0 ? null : num;
        num2 = (i & 16) != 0 ? null : num2;
        this.LIZ = c1206340hO9;
        this.LIZIZ = c1206360hOB;
        this.LIZJ = z;
        this.LIZLLL = num;
        this.LJ = num2;
    }
}
