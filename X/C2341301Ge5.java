package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ge5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341301Ge5 {

    @SerializedName("agg_card_id")
    public final Long LIZ;

    @SerializedName("is_agg_card")
    public final Boolean LIZIZ;

    @SerializedName("showing_card_id")
    public final Long LIZJ;

    @SerializedName("mp_id")
    public final String LIZLLL;

    @SerializedName("mp_name")
    public final String LJ;

    @SerializedName("server_start_time")
    public final long LJFF;

    @SerializedName("server_end_time")
    public final long LJI;

    @SerializedName("life_share_id")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341301Ge5)) {
            return false;
        }
        C2341301Ge5 c2341301Ge5 = (C2341301Ge5) obj;
        return Intrinsics.areEqual(this.LIZ, c2341301Ge5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2341301Ge5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2341301Ge5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2341301Ge5.LIZLLL) && Intrinsics.areEqual(this.LJ, c2341301Ge5.LJ) && this.LJFF == c2341301Ge5.LJFF && this.LJI == c2341301Ge5.LJI && Intrinsics.areEqual(this.LJII, c2341301Ge5.LJII);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.LJII;
        return i2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPurchaseExtra(aggCardId=");
        sb.append(this.LIZ);
        sb.append(", isAggCard=");
        sb.append(this.LIZIZ);
        sb.append(", showingCardId=");
        sb.append(this.LIZJ);
        sb.append(", mpId=");
        sb.append(this.LIZLLL);
        sb.append(", mpName=");
        sb.append(this.LJ);
        sb.append(", serverStartTime=");
        sb.append(this.LJFF);
        sb.append(", serverEndTime=");
        sb.append(this.LJI);
        sb.append(", lifeShareId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LJI;
    }

    public final long LJFF() {
        return this.LJFF;
    }

    public C2341301Ge5() {
        this(null, null, null, null, null, 0L, 0L, null);
    }

    public C2341301Ge5(Long l, Boolean bool, Long l2, String str, String str2, long j, long j2, String str3) {
        this.LIZ = l;
        this.LIZIZ = bool;
        this.LIZJ = l2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = str3;
    }
}
