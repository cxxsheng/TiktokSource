package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814420xCv {
    public final boolean LIZ;
    public final Object LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1814420xCv)) {
            return false;
        }
        C1814420xCv c1814420xCv = (C1814420xCv) obj;
        return this.LIZ == c1814420xCv.LIZ && Intrinsics.areEqual(this.LIZIZ, c1814420xCv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1814420xCv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1814420xCv.LIZLLL) && Intrinsics.areEqual(this.LJ, c1814420xCv.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Object obj = this.LIZIZ;
        int iHashCode = (i + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num = this.LIZJ;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrEndData(syncState=");
        sb.append(this.LIZ);
        sb.append(", reportData=");
        sb.append(this.LIZIZ);
        sb.append(", endState=");
        sb.append(this.LIZJ);
        sb.append(", endReason=");
        sb.append(this.LIZLLL);
        sb.append(", subEndReason=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1814420xCv(boolean z, Object obj, Integer num, String endReason, String subEndReason) {
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        Intrinsics.checkNotNullParameter(subEndReason, "subEndReason");
        this.LIZ = z;
        this.LIZIZ = obj;
        this.LIZJ = num;
        this.LIZLLL = endReason;
        this.LJ = subEndReason;
    }

    public /* synthetic */ C1814420xCv(boolean z, Object obj, Integer num, String str, String str2, int i) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : obj, (i & 4) == 0 ? num : null, str, (i & 16) != 0 ? "" : str2);
    }
}
