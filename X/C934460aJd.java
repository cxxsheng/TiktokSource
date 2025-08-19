package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934460aJd {
    public final Long LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public C934460aJd() {
        this(null, null, 0L, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C934460aJd)) {
            return false;
        }
        C934460aJd c934460aJd = (C934460aJd) obj;
        return Intrinsics.areEqual(this.LIZ, c934460aJd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c934460aJd.LIZIZ) && this.LIZJ == c934460aJd.LIZJ;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveState(roomId=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        Long l = this.LIZ;
        if (l != null && l.longValue() > 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        Long l = this.LIZ;
        if ((l == null || l.longValue() <= 0) && !Intrinsics.areEqual(this.LIZIZ, "not_on_live") && !Intrinsics.areEqual(this.LIZIZ, "live_data_null")) {
            return false;
        }
        return true;
    }

    public C934460aJd(String str, Long l, long j, int i) {
        l = (i & 1) != 0 ? null : l;
        str = (i & 2) != 0 ? null : str;
        j = (i & 4) != 0 ? 0L : j;
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
