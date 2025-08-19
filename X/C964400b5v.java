package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964400b5v {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964400b5v)) {
            return false;
        }
        C964400b5v c964400b5v = (C964400b5v) obj;
        return Intrinsics.areEqual(this.LIZ, c964400b5v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964400b5v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964400b5v.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageAttribute(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964400b5v() {
        this(0, 0, 0L);
    }

    public C964400b5v(Integer num, Integer num2, Long l) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = l;
    }
}
