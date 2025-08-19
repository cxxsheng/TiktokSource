package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029A {

    @SerializedName("send_award_config")
    public C980490bVs LIZ;

    @SerializedName("next_send_award_config_list")
    public C980490bVs LIZIZ;

    @SerializedName("has_consequent_award_config")
    public Boolean LIZJ;

    @SerializedName("err_code")
    public Integer LIZLLL;

    @SerializedName("err_msg")
    public String LJ;

    @SerializedName("message")
    public String LJFF;

    @SerializedName("prompts")
    public String LJI;

    @SerializedName("log_id")
    public String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C029A)) {
            return false;
        }
        C029A c029a = (C029A) obj;
        return Intrinsics.areEqual(this.LIZ, c029a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c029a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c029a.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c029a.LIZLLL) && Intrinsics.areEqual(this.LJ, c029a.LJ) && Intrinsics.areEqual(this.LJFF, c029a.LJFF) && Intrinsics.areEqual(this.LJI, c029a.LJI) && Intrinsics.areEqual(this.LJII, c029a.LJII);
    }

    public final int hashCode() {
        C980490bVs c980490bVs = this.LIZ;
        int iHashCode = (c980490bVs == null ? 0 : c980490bVs.hashCode()) * 31;
        C980490bVs c980490bVs2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c980490bVs2 == null ? 0 : c980490bVs2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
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
        sb.append(", message=");
        sb.append(this.LJFF);
        sb.append(", prompts=");
        sb.append(this.LJI);
        sb.append(", logID=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C029A() {
        this(null, null, null, null, null, null, null, null);
    }

    public C029A(C980490bVs c980490bVs, C980490bVs c980490bVs2, Boolean bool, Integer num, String str, String str2, String str3, String str4) {
        this.LIZ = c980490bVs;
        this.LIZIZ = c980490bVs2;
        this.LIZJ = bool;
        this.LIZLLL = num;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
    }
}
