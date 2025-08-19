package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293650BWe {
    public String LIZ;
    public final long LIZIZ;

    public C293650BWe() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C293650BWe)) {
            return false;
        }
        C293650BWe c293650BWe = (C293650BWe) obj;
        return Intrinsics.areEqual(this.LIZ, c293650BWe.LIZ) && this.LIZIZ == c293650BWe.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogParams(requestId=");
        sb.append(this.LIZ);
        sb.append(", inviteeId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C293650BWe(int i) {
        this.LIZ = null;
        this.LIZIZ = 0L;
    }
}
