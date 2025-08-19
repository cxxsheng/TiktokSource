package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778540UZd {
    public final String LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778540UZd)) {
            return false;
        }
        C778540UZd c778540UZd = (C778540UZd) obj;
        return Intrinsics.areEqual(this.LIZ, c778540UZd.LIZ) && this.LIZIZ == c778540UZd.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdPlayerDuration(aid=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C778540UZd(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
