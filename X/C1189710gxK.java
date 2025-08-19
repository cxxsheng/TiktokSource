package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189710gxK {
    public String LIZ;
    public String LIZIZ;
    public final Integer LIZJ;
    public String LIZLLL;
    public final String LJ;
    public String LJFF;

    public C1189710gxK() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1189710gxK)) {
            return false;
        }
        C1189710gxK c1189710gxK = (C1189710gxK) obj;
        return Intrinsics.areEqual(this.LIZ, c1189710gxK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1189710gxK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1189710gxK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1189710gxK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1189710gxK.LJ) && Intrinsics.areEqual(this.LJFF, c1189710gxK.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeSearchParams(guessWordBusinessId=");
        sb.append(this.LIZ);
        sb.append(", guessWordPD=");
        sb.append(this.LIZIZ);
        sb.append(", guessWordCount=");
        sb.append(this.LIZJ);
        sb.append(", guessWordPenetrateParams=");
        sb.append(this.LIZLLL);
        sb.append(", guessWordRefreshType=");
        sb.append(this.LJ);
        sb.append(", searchGid=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1189710gxK(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 0;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
