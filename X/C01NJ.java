package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NJ {

    @SerializedName("ActionStatusMap")
    public final C01NH LIZ;

    @SerializedName("CreateTime")
    public final Integer LIZIZ;

    @SerializedName("Group")
    public final String LIZJ;

    @SerializedName("InstanceID")
    public final String LIZLLL;

    @SerializedName("PickupExtra")
    public final String LJ;

    @SerializedName("RewardTime")
    public final Integer LJFF;

    @SerializedName("RewardedActionRecordList")
    public final C01NG LJI;

    @SerializedName("Status")
    public final Integer LJII;

    @SerializedName("TaskID")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01NJ)) {
            return false;
        }
        C01NJ c01nj = (C01NJ) obj;
        return Intrinsics.areEqual(this.LIZ, c01nj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01nj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01nj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01nj.LIZLLL) && Intrinsics.areEqual(this.LJ, c01nj.LJ) && Intrinsics.areEqual(this.LJFF, c01nj.LJFF) && Intrinsics.areEqual(this.LJI, c01nj.LJI) && Intrinsics.areEqual(this.LJII, c01nj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c01nj.LJIIIIZZ);
    }

    public final int hashCode() {
        C01NH c01nh = this.LIZ;
        int iHashCode = (c01nh == null ? 0 : c01nh.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C01NG c01ng = this.LJI;
        int iHashCode7 = (iHashCode6 + (c01ng == null ? 0 : c01ng.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskInstance(ActionStatusMap=");
        sb.append(this.LIZ);
        sb.append(", CreateTime=");
        sb.append(this.LIZIZ);
        sb.append(", Group=");
        sb.append(this.LIZJ);
        sb.append(", InstanceID=");
        sb.append(this.LIZLLL);
        sb.append(", PickupExtra=");
        sb.append(this.LJ);
        sb.append(", RewardTime=");
        sb.append(this.LJFF);
        sb.append(", RewardedActionRecordList=");
        sb.append(this.LJI);
        sb.append(", Status=");
        sb.append(this.LJII);
        sb.append(", TaskID=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NJ() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C01NJ(C01NH c01nh, Integer num, String str, String str2, String str3, Integer num2, C01NG c01ng, Integer num3, String str4) {
        this.LIZ = c01nh;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = num2;
        this.LJI = c01ng;
        this.LJII = num3;
        this.LJIIIIZZ = str4;
    }
}
