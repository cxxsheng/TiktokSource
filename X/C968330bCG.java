package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968330bCG {

    @SerializedName("media_type")
    public final Integer LIZ;

    @SerializedName("id")
    public final Long LIZIZ;

    @SerializedName("name")
    public final String LIZJ;

    @SerializedName("merchants_avatar")
    public final String LIZLLL;

    @SerializedName("merchants_name")
    public final String LJ;

    @SerializedName("expire_time")
    public final Long LJFF;

    @SerializedName("amount")
    public final String LJI;

    @SerializedName("threshold")
    public final String LJII;

    @SerializedName("schema")
    public final String LJIIIIZZ;

    @SerializedName("status")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968330bCG)) {
            return false;
        }
        C968330bCG c968330bCG = (C968330bCG) obj;
        return Intrinsics.areEqual(this.LIZ, c968330bCG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968330bCG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968330bCG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968330bCG.LIZLLL) && Intrinsics.areEqual(this.LJ, c968330bCG.LJ) && Intrinsics.areEqual(this.LJFF, c968330bCG.LJFF) && Intrinsics.areEqual(this.LJI, c968330bCG.LJI) && Intrinsics.areEqual(this.LJII, c968330bCG.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c968330bCG.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c968330bCG.LJIIIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Coupon(mediaType=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", name=");
        sb.append(this.LIZJ);
        sb.append(", merchantsAvatar=");
        sb.append(this.LIZLLL);
        sb.append(", merchantsName=");
        sb.append(this.LJ);
        sb.append(", expireTime=");
        sb.append(this.LJFF);
        sb.append(", amount=");
        sb.append(this.LJI);
        sb.append(", threshold=");
        sb.append(this.LJII);
        sb.append(", schema=");
        sb.append(this.LJIIIIZZ);
        sb.append(", status=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJIIIZ;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public C968330bCG() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C968330bCG(Integer num, Long l, String str, String str2, String str3, Long l2, String str4, String str5, String str6, String str7) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = l2;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
    }
}
