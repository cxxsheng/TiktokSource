package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029B {

    @SerializedName("send_award_config")
    public C1695530u7A LIZ;

    @SerializedName("next_send_award_config_list")
    public C1695530u7A LIZIZ;

    @SerializedName("has_consequent_award_config")
    public Boolean LIZJ;

    @SerializedName("err_code")
    public Integer LIZLLL;

    @SerializedName("err_msg")
    public String LJ;

    @SerializedName("log_id")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C029B)) {
            return false;
        }
        C029B c029b = (C029B) obj;
        return Intrinsics.areEqual(this.LIZ, c029b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c029b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c029b.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c029b.LIZLLL) && Intrinsics.areEqual(this.LJ, c029b.LJ) && Intrinsics.areEqual(this.LJFF, c029b.LJFF);
    }

    public final int hashCode() {
        C1695530u7A c1695530u7A = this.LIZ;
        int iHashCode = (c1695530u7A == null ? 0 : c1695530u7A.hashCode()) * 31;
        C1695530u7A c1695530u7A2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1695530u7A2 == null ? 0 : c1695530u7A2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetSendAwardConfig(sendAwardConfig=");
        sb.append(this.LIZ);
        sb.append(", nextSendAwardConfig=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append(", errMsg=");
        sb.append(this.LJ);
        sb.append(", logID=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final C1695530u7A LJ() {
        return this.LIZIZ;
    }

    public final C1695530u7A LJFF() {
        return this.LIZ;
    }

    public C029B() {
        this(null, null, null, null, null, null);
    }

    public C029B(C1695530u7A c1695530u7A, C1695530u7A c1695530u7A2, Boolean bool, Integer num, String str, String str2) {
        this.LIZ = c1695530u7A;
        this.LIZIZ = c1695530u7A2;
        this.LIZJ = bool;
        this.LIZLLL = num;
        this.LJ = str;
        this.LJFF = str2;
    }
}
