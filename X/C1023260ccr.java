package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023260ccr {

    @SerializedName("send_reward_success_toast_text")
    public String LIZ;

    @SerializedName("err_code")
    public Integer LIZIZ;

    @SerializedName("err_msg")
    public String LIZJ;

    @SerializedName("log_id")
    public String LIZLLL;

    @SerializedName("growth_send_reward_code")
    public Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1023260ccr)) {
            return false;
        }
        C1023260ccr c1023260ccr = (C1023260ccr) obj;
        return Intrinsics.areEqual(this.LIZ, c1023260ccr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1023260ccr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1023260ccr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1023260ccr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1023260ccr.LJ);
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
        Integer num2 = this.LJ;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendAwardResult(toastText=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", errMsg=");
        sb.append(this.LIZJ);
        sb.append(", logID=");
        sb.append(this.LIZLLL);
        sb.append(", growthSendRewardCode=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C1023260ccr() {
        this(null, null, null, null, null);
    }

    public C1023260ccr(String str, Integer num, String str2, String str3, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num2;
    }
}
