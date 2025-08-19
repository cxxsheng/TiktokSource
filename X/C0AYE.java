package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AYE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AYE {
    public final String LIZ;
    public final Integer LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AYE)) {
            return false;
        }
        C0AYE c0aye = (C0AYE) obj;
        return Intrinsics.areEqual(this.LIZ, c0aye.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aye.LIZIZ) && this.LIZJ == c0aye.LIZJ && this.LIZLLL == c0aye.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InflowFeedCommentVO(urlSchema=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(", isShowCommentCounts=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AYE(long j, String str, Integer num, boolean z) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = j;
        this.LIZLLL = z;
    }
}
