package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17m6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21169517m6 {

    @SerializedName("version")
    public String LIZ;

    @SerializedName("display_type")
    public Integer LIZIZ;

    @SerializedName("order_id")
    public String LIZJ;

    @SerializedName("is_balance_enough")
    public String LIZLLL;

    @SerializedName("is_first_package")
    public String LJ;

    @SerializedName("previous_pay_money")
    public long LJFF;

    @SerializedName("money_diff")
    public long LJI;

    @SerializedName("recommend_packages")
    public long LJII;

    @SerializedName("pay_id")
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21169517m6)) {
            return false;
        }
        C21169517m6 c21169517m6 = (C21169517m6) obj;
        return Intrinsics.areEqual(this.LIZ, c21169517m6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21169517m6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21169517m6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21169517m6.LIZLLL) && Intrinsics.areEqual(this.LJ, c21169517m6.LJ) && this.LJFF == c21169517m6.LJFF && this.LJI == c21169517m6.LJI && this.LJII == c21169517m6.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c21169517m6.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = str4 == null ? 0 : str4.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJII;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str5 = this.LJIIIIZZ;
        return i3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenRechargeDialogArgs(version=");
        sb.append(this.LIZ);
        sb.append(", display_type=");
        sb.append(this.LIZIZ);
        sb.append(", order_id=");
        sb.append(this.LIZJ);
        sb.append(", is_balance_enough=");
        sb.append(this.LIZLLL);
        sb.append(", is_first_package=");
        sb.append(this.LJ);
        sb.append(", previous_pay_money=");
        sb.append(this.LJFF);
        sb.append(", money_diff=");
        sb.append(this.LJI);
        sb.append(", recommend_packages=");
        sb.append(this.LJII);
        sb.append(", pay_id=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public C21169517m6() {
        this(null, null, null, null, null, 0L, 0L, 0L, null);
    }

    public C21169517m6(String str, Integer num, String str2, String str3, String str4, long j, long j2, long j3, String str5) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = j3;
        this.LJIIIIZZ = str5;
    }
}
