package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084T, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084T {

    @SerializedName("last_donation_time")
    public final Long LIZ;

    @SerializedName("has_show_times")
    public final Integer LIZIZ;

    @SerializedName("enter_follow_again")
    public final Boolean LIZJ;

    @SerializedName("has_new_data")
    public final Boolean LIZLLL;

    @SerializedName("data")
    public final List<Object> LJ;

    @SerializedName("donate_version")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C084T)) {
            return false;
        }
        C084T c084t = (C084T) obj;
        return Intrinsics.areEqual(this.LIZ, c084t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c084t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c084t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c084t.LIZLLL) && Intrinsics.areEqual(this.LJ, c084t.LJ) && Intrinsics.areEqual(this.LJFF, c084t.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<Object> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LJFF;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DonationServerRequest(lastDonationTime=");
        sb.append(this.LIZ);
        sb.append(", hasShowTimes=");
        sb.append(this.LIZIZ);
        sb.append(", enterFollowAgain=");
        sb.append(this.LIZJ);
        sb.append(", hasNewData=");
        sb.append(this.LIZLLL);
        sb.append(", data=");
        sb.append(this.LJ);
        sb.append(", donateVersion=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public C084T() {
        this(null, null, null, null, null, "v0");
    }

    public C084T(Long l, Integer num, Boolean bool, Boolean bool2, List<? extends Object> list, String str) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
        this.LJ = list;
        this.LJFF = str;
    }
}
