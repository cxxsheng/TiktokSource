package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963800b4x {
    public Integer LIZ;
    public Boolean LIZIZ;

    public C963800b4x() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963800b4x)) {
            return false;
        }
        C963800b4x c963800b4x = (C963800b4x) obj;
        return Intrinsics.areEqual(this.LIZ, c963800b4x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963800b4x.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecoverMsg(position=");
        sb.append(this.LIZ);
        sb.append(", originOrder=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963800b4x(int i) {
        Boolean bool = Boolean.TRUE;
        this.LIZ = 0;
        this.LIZIZ = bool;
    }
}
