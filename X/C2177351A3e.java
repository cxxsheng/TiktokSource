package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177351A3e {

    @SerializedName("f")
    public final String LIZ;

    @SerializedName("v")
    public final String LIZIZ;

    @SerializedName("ct")
    public final String LIZJ;

    @SerializedName("s")
    public final String LIZLLL;

    @SerializedName("t")
    public final Integer LJ;

    @SerializedName("am")
    public final String LJFF;

    @SerializedName("pc")
    public final Integer LJI;

    @SerializedName("r")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2177351A3e)) {
            return false;
        }
        C2177351A3e c2177351A3e = (C2177351A3e) obj;
        return Intrinsics.areEqual(this.LIZ, c2177351A3e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2177351A3e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2177351A3e.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2177351A3e.LIZLLL) && Intrinsics.areEqual(this.LJ, c2177351A3e.LJ) && Intrinsics.areEqual(this.LJFF, c2177351A3e.LJFF) && Intrinsics.areEqual(this.LJI, c2177351A3e.LJI) && Intrinsics.areEqual(this.LJII, c2177351A3e.LJII);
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
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.LJII;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicEventConfig(function=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", createTime=");
        sb.append(this.LIZJ);
        sb.append(", salt=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(", hashEncoder=");
        sb.append(this.LJFF);
        sb.append(", cnt=");
        sb.append(this.LJI);
        sb.append(", rule=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final Integer LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public C2177351A3e() {
        this(null, null, null, null, null, null, null, null);
    }

    public C2177351A3e(String str, String str2, String str3, String str4, Integer num, String str5, Integer num2, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = str5;
        this.LJI = num2;
        this.LJII = str6;
    }
}
