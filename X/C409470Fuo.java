package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fuo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409470Fuo {
    public final String LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409470Fuo)) {
            return false;
        }
        C409470Fuo c409470Fuo = (C409470Fuo) obj;
        return Intrinsics.areEqual(this.LIZ, c409470Fuo.LIZ) && this.LIZIZ == c409470Fuo.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowFeedWatchLiveEvent(enterMethod=");
        sb.append(this.LIZ);
        sb.append(", time=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409470Fuo(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = str;
        this.LIZIZ = jCurrentTimeMillis;
    }
}
