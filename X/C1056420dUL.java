package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dUL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056420dUL {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1056420dUL)) {
            return false;
        }
        C1056420dUL c1056420dUL = (C1056420dUL) obj;
        return Intrinsics.areEqual(this.LIZ, c1056420dUL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1056420dUL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1056420dUL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1056420dUL.LIZLLL) && Intrinsics.areEqual(this.LJ, c1056420dUL.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CmtSummaryStatisticsData(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(", authorId=");
        sb.append(this.LIZJ);
        sb.append(", opinionId=");
        sb.append(this.LIZLLL);
        sb.append(", opinionText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1056420dUL(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
