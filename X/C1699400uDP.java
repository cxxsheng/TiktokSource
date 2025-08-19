package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699400uDP {
    public final String LIZLLL;
    public final String LIZ = "";
    public final long LIZIZ = 0;
    public final long LIZJ = 0;
    public final C1699410uDQ LJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1699400uDP)) {
            return false;
        }
        C1699400uDP c1699400uDP = (C1699400uDP) obj;
        return Intrinsics.areEqual(this.LIZ, c1699400uDP.LIZ) && this.LIZIZ == c1699400uDP.LIZIZ && this.LIZJ == c1699400uDP.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1699400uDP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1699400uDP.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        C1699410uDQ c1699410uDQ = this.LJ;
        return iHashCode2 + (c1699410uDQ != null ? c1699410uDQ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompilationCommonParam(mixId=");
        sb.append(this.LIZ);
        sb.append(", latestWatchedEpisode=");
        sb.append(this.LIZIZ);
        sb.append(", justWatchedEpisode=");
        sb.append(this.LIZJ);
        sb.append(", previousMixId=");
        sb.append(this.LIZLLL);
        sb.append(", searchParam=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1699400uDP(String str) {
        this.LIZLLL = str;
    }
}
