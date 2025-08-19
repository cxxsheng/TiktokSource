package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gPI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168610gPI {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1168610gPI)) {
            return false;
        }
        C1168610gPI c1168610gPI = (C1168610gPI) obj;
        return Intrinsics.areEqual(this.LIZ, c1168610gPI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1168610gPI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1168610gPI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1168610gPI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1168610gPI.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestWordRequestParam(businessId=");
        sb.append(this.LIZ);
        sb.append(", pd=");
        sb.append(this.LIZIZ);
        sb.append(", candidatePool=");
        sb.append(this.LIZJ);
        sb.append(", categoryName=");
        sb.append(this.LIZLLL);
        sb.append(", wordsSource=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1168610gPI(String businessId, String str, String str2, String str3, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = businessId;
        this.LIZIZ = str;
        this.LIZJ = null;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
