package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cR9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016000cR9 implements InterfaceC1381205Lz {

    @SerializedName("school_id")
    public String LIZ;

    @SerializedName("school_name")
    public String LIZIZ;

    @SerializedName("school_badge_url")
    public String LIZJ;

    @SerializedName("distance")
    public double LIZLLL;

    @SerializedName("school_type")
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1016000cR9)) {
            return false;
        }
        C1016000cR9 c1016000cR9 = (C1016000cR9) obj;
        return Intrinsics.areEqual(this.LIZ, c1016000cR9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1016000cR9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1016000cR9.LIZJ) && Double.compare(this.LIZLLL, c1016000cR9.LIZLLL) == 0 && this.LJ == c1016000cR9.LJ;
    }

    @Override // X.InterfaceC1381205Lz
    public final int getType() {
        return 1;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZLLL);
        return ((iHashCode3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchoolItem(school_id=");
        sb.append(this.LIZ);
        sb.append(", school_name=");
        sb.append(this.LIZIZ);
        sb.append(", school_badge_url=");
        sb.append(this.LIZJ);
        sb.append(", distance=");
        sb.append(this.LIZLLL);
        sb.append(", school_type=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1016000cR9(String str, String str2, String str3, double d, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = d;
        this.LJ = i;
    }
}
