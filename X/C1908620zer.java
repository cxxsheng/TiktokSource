package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zer, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908620zer {

    @SerializedName("has_more")
    public boolean LIZ;

    @SerializedName("count_per_fetch")
    public Integer LIZIZ;

    @SerializedName("extend_more_text")
    public String LIZJ;

    @SerializedName("extend_text")
    public String LIZLLL;

    @SerializedName("fold_more_text")
    public String LJ;

    @SerializedName("fold_text")
    public String LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1908620zer)) {
            return false;
        }
        C1908620zer c1908620zer = (C1908620zer) obj;
        return this.LIZ == c1908620zer.LIZ && Intrinsics.areEqual(this.LIZIZ, c1908620zer.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1908620zer.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1908620zer.LIZLLL) && Intrinsics.areEqual(this.LJ, c1908620zer.LJ) && Intrinsics.areEqual(this.LJFF, c1908620zer.LJFF) && this.LJI == c1908620zer.LJI && this.LJII == c1908620zer.LJII && this.LJIIIIZZ == c1908620zer.LJIIIIZZ && this.LJIIIZ == c1908620zer.LJIIIZ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return ((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJI) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcSameUserRateFoldedData(hasMore=");
        sb.append(this.LIZ);
        sb.append(", countPerFetch=");
        sb.append(this.LIZIZ);
        sb.append(", extendMoreText=");
        sb.append(this.LIZJ);
        sb.append(", extendText=");
        sb.append(this.LIZLLL);
        sb.append(", foldMoreText=");
        sb.append(this.LJ);
        sb.append(", foldText=");
        sb.append(this.LJFF);
        sb.append(", npsIndex=");
        sb.append(this.LJI);
        sb.append(", position=");
        sb.append(this.LJII);
        sb.append(", selfRate=");
        sb.append(this.LJIIIIZZ);
        sb.append(", noMoreData=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public C1908620zer() {
        this(false, null, null, null, null, null, 0, 0, false, false);
    }

    public C1908620zer(boolean z, Integer num, String str, String str2, String str3, String str4, int i, int i2, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
    }
}
