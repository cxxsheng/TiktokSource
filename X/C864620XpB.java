package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864620XpB {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final long LIZJ = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C864620XpB)) {
            return false;
        }
        C864620XpB c864620XpB = (C864620XpB) obj;
        return Intrinsics.areEqual(this.LIZ, c864620XpB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c864620XpB.LIZIZ) && this.LIZJ == c864620XpB.LIZJ;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggFailData(canPlay=");
        sb.append(this.LIZ);
        sb.append(", isDelete=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C864620XpB(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
