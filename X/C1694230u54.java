package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u54, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694230u54 {
    public final int LIZ;
    public final String LIZIZ;
    public final C1695530u7A LIZJ;
    public final long LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1694230u54)) {
            return false;
        }
        C1694230u54 c1694230u54 = (C1694230u54) obj;
        return this.LIZ == c1694230u54.LIZ && Intrinsics.areEqual(this.LIZIZ, c1694230u54.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1694230u54.LIZJ) && this.LIZLLL == c1694230u54.LIZLLL && this.LJ == c1694230u54.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        C1695530u7A c1695530u7A = this.LIZJ;
        int iHashCode2 = c1695530u7A == null ? 0 : c1695530u7A.hashCode();
        long j = this.LIZLLL;
        return ((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaymentUnlockProgressParam(unlockProgress=");
        sb.append(this.LIZ);
        sb.append(", contentId=");
        sb.append(this.LIZIZ);
        sb.append(", awardConfig=");
        sb.append(this.LIZJ);
        sb.append(", currentCursor=");
        sb.append(this.LIZLLL);
        sb.append(", hasMore=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1694230u54(int i, String contentId, C1695530u7A c1695530u7A, long j) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        this.LIZ = i;
        this.LIZIZ = contentId;
        this.LIZJ = c1695530u7A;
        this.LIZLLL = j;
        this.LJ = true;
    }
}
