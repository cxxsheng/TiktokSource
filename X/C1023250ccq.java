package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023250ccq {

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
        if (!(obj instanceof C1023250ccq)) {
            return false;
        }
        C1023250ccq c1023250ccq = (C1023250ccq) obj;
        return Intrinsics.areEqual(this.LIZ, c1023250ccq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1023250ccq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1023250ccq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1023250ccq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1023250ccq.LJ);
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

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public C1023250ccq() {
        this(null, null, null, null, null);
    }

    public C1023250ccq(String str, Integer num, String str2, String str3, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num2;
    }
}
