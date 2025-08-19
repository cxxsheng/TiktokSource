package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ffg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140330ffg {

    @SerializedName("first_in")
    public final Boolean LIZ;

    @SerializedName("max_reward_amount")
    public final Integer LIZIZ;

    @SerializedName("reward_popup")
    public final C1140320fff LIZJ;

    @SerializedName("bottom_btn")
    public final C1140370ffk LIZLLL;

    @SerializedName("guidance_schema")
    public final String LJ;

    @SerializedName("normal_schema")
    public final String LJFF;

    @SerializedName("reward_list_schema")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140330ffg)) {
            return false;
        }
        C1140330ffg c1140330ffg = (C1140330ffg) obj;
        return Intrinsics.areEqual(this.LIZ, c1140330ffg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1140330ffg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1140330ffg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1140330ffg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1140330ffg.LJ) && Intrinsics.areEqual(this.LJFF, c1140330ffg.LJFF) && Intrinsics.areEqual(this.LJI, c1140330ffg.LJI);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C1140320fff c1140320fff = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1140320fff == null ? 0 : c1140320fff.hashCode())) * 31;
        C1140370ffk c1140370ffk = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1140370ffk == null ? 0 : c1140370ffk.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendVideoShareVisitDataResponse(firstIn=");
        sb.append(this.LIZ);
        sb.append(", maxRewardAmount=");
        sb.append(this.LIZIZ);
        sb.append(", rewardPopup=");
        sb.append(this.LIZJ);
        sb.append(", bottomBtn=");
        sb.append(this.LIZLLL);
        sb.append(", guidanceSchema=");
        sb.append(this.LJ);
        sb.append(", normalSchema=");
        sb.append(this.LJFF);
        sb.append(", rewardListSchema=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1140370ffk LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final C1140320fff LJFF() {
        return this.LIZJ;
    }

    public C1140330ffg() {
        this(null, null, null, null, null, null, null);
    }

    public C1140330ffg(Boolean bool, Integer num, C1140320fff c1140320fff, C1140370ffk c1140370ffk, String str, String str2, String str3) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = c1140320fff;
        this.LIZLLL = c1140370ffk;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
    }
}
