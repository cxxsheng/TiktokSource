package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721580unB extends AbstractC1721600unD {
    public final long LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1721580unB)) {
            return false;
        }
        C1721580unB c1721580unB = (C1721580unB) obj;
        return this.LIZ == c1721580unB.LIZ && Intrinsics.areEqual(this.LIZIZ, c1721580unB.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoleType(type=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1721580unB(long j, Integer num) {
        this.LIZ = j;
        this.LIZIZ = num;
    }
}
