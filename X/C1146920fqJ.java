package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146920fqJ {

    @SerializedName("avatar")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("apply_time")
    public final String LIZJ;

    @SerializedName("reward")
    public final C1118040f5j LIZLLL;

    @SerializedName("profile_schema")
    public final String LJ;

    @SerializedName("lucky")
    public final Boolean LJFF;

    @SerializedName("additional_reward")
    public final C1118050f5k LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1146920fqJ)) {
            return false;
        }
        C1146920fqJ c1146920fqJ = (C1146920fqJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1146920fqJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1146920fqJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1146920fqJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1146920fqJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1146920fqJ.LJ) && Intrinsics.areEqual(this.LJFF, c1146920fqJ.LJFF) && Intrinsics.areEqual(this.LJI, c1146920fqJ.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1118040f5j c1118040f5j = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1118040f5j == null ? 0 : c1118040f5j.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        C1118050f5k c1118050f5k = this.LJI;
        return iHashCode6 + (c1118050f5k != null ? c1118050f5k.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyRecords(avatar=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", applyTime=");
        sb.append(this.LIZJ);
        sb.append(", reward=");
        sb.append(this.LIZLLL);
        sb.append(", profileSchema=");
        sb.append(this.LJ);
        sb.append(", lucky=");
        sb.append(this.LJFF);
        sb.append(", additionalReward=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1118050f5k LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Boolean LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final C1118040f5j LJI() {
        return this.LIZLLL;
    }

    public C1146920fqJ() {
        this(null, null, null, null, null, Boolean.FALSE, null);
    }

    public C1146920fqJ(String str, String str2, String str3, C1118040f5j c1118040f5j, String str4, Boolean bool, C1118050f5k c1118050f5k) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c1118040f5j;
        this.LJ = str4;
        this.LJFF = bool;
        this.LJI = c1118050f5k;
    }
}
