package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800990VNm {

    @SerializedName("check_result")
    public final Integer LIZ;

    @SerializedName("ticket")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZJ;

    @SerializedName("error_code")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C800990VNm)) {
            return false;
        }
        C800990VNm c800990VNm = (C800990VNm) obj;
        return Intrinsics.areEqual(this.LIZ, c800990VNm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c800990VNm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c800990VNm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c800990VNm.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerifyFaceLiveData(checkResult=");
        sb.append(this.LIZ);
        sb.append(", ticket=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(", errorInt=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C800990VNm(Integer num, String str, String str2, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num2;
    }
}
