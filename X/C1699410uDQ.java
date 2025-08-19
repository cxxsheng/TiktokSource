package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699410uDQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1699410uDQ)) {
            return false;
        }
        C1699410uDQ c1699410uDQ = (C1699410uDQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1699410uDQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1699410uDQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1699410uDQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1699410uDQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1699410uDQ.LJ);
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
        sb.append("SearchCompilationParam(searchResultId=");
        sb.append(this.LIZ);
        sb.append(", listItemId=");
        sb.append(this.LIZIZ);
        sb.append(", searchId=");
        sb.append(this.LIZJ);
        sb.append(", searchKeyword=");
        sb.append(this.LIZLLL);
        sb.append(", searchListId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1699410uDQ() {
        this(null, null, null, null, null);
    }

    public C1699410uDQ(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
