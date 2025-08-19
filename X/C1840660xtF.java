package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840660xtF {
    public final String LIZ;
    public final boolean LIZIZ;
    public final C1840600xt9 LIZJ;
    public final C1840570xt6 LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840660xtF)) {
            return false;
        }
        C1840660xtF c1840660xtF = (C1840660xtF) obj;
        return Intrinsics.areEqual(this.LIZ, c1840660xtF.LIZ) && this.LIZIZ == c1840660xtF.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1840660xtF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1840660xtF.LIZLLL) && this.LJ == c1840660xtF.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C1840600xt9 c1840600xt9 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1840600xt9 == null ? 0 : c1840600xt9.hashCode())) * 31;
        C1840570xt6 c1840570xt6 = this.LIZLLL;
        return ((iHashCode2 + (c1840570xt6 != null ? c1840570xt6.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemDecorationRecord(titleText=");
        sb.append(this.LIZ);
        sb.append(", showTitle=");
        sb.append(this.LIZIZ);
        sb.append(", clickTitleInfo=");
        sb.append(this.LIZJ);
        sb.append(", dataSectionInfo=");
        sb.append(this.LIZLLL);
        sb.append(", isFirstOne=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1840660xtF() {
        this(null, false, null, null, false);
    }

    public C1840660xtF(String str, boolean z, C1840600xt9 c1840600xt9, C1840570xt6 c1840570xt6, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = c1840600xt9;
        this.LIZLLL = c1840570xt6;
        this.LJ = z2;
    }
}
