package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965940b8P {
    public final boolean LIZ;
    public final Integer LIZIZ;
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965940b8P)) {
            return false;
        }
        C965940b8P c965940b8P = (C965940b8P) obj;
        return this.LIZ == c965940b8P.LIZ && Intrinsics.areEqual(this.LIZIZ, c965940b8P.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965940b8P.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JatoOpt(threadOpt=");
        sb.append(this.LIZ);
        sb.append(", threadPriority=");
        sb.append(this.LIZIZ);
        sb.append(", boostDurationWhenLoad=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965940b8P(boolean z, Integer num, Long l) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = l;
    }
}
