package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194711AoE {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public String LJ;
    public boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2194711AoE)) {
            return false;
        }
        C2194711AoE c2194711AoE = (C2194711AoE) obj;
        return Intrinsics.areEqual(this.LIZ, c2194711AoE.LIZ) && this.LIZIZ == c2194711AoE.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2194711AoE.LIZJ) && this.LIZLLL == c2194711AoE.LIZLLL && Intrinsics.areEqual(this.LJ, c2194711AoE.LJ) && this.LJFF == c2194711AoE.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
        long j2 = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LJ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddLunaMusicSearchQuery(keyword=");
        sb.append(this.LIZ);
        sb.append(", delay=");
        sb.append(this.LIZIZ);
        sb.append(", searchMethod=");
        sb.append(this.LIZJ);
        sb.append(", cursor=");
        sb.append(this.LIZLLL);
        sb.append(", searchId=");
        sb.append(this.LJ);
        sb.append(", hasMore=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2194711AoE(String keyword, long j) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = keyword;
        this.LIZIZ = j;
        this.LIZJ = "input";
        this.LIZLLL = 0L;
        this.LJ = null;
        this.LJFF = false;
    }
}
