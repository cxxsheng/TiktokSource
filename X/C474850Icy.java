package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Icy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474850Icy {
    public final String LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C474850Icy)) {
            return false;
        }
        C474850Icy c474850Icy = (C474850Icy) obj;
        return Intrinsics.areEqual(this.LIZ, c474850Icy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c474850Icy.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageHashResult(hash=");
        sb.append(this.LIZ);
        sb.append(", scriptDuration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C474850Icy(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
