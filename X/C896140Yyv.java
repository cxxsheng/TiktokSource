package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896140Yyv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C896140Yyv)) {
            return false;
        }
        C896140Yyv c896140Yyv = (C896140Yyv) obj;
        return Intrinsics.areEqual(this.LIZ, c896140Yyv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c896140Yyv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c896140Yyv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c896140Yyv.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchTabInfo(searchId=");
        sb.append(this.LIZ);
        sb.append(", searchKeyword=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", searchType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C896140Yyv(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
