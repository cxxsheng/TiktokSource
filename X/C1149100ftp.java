package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ftp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149100ftp {

    @SerializedName("has_one_more")
    public final boolean LIZ;

    @SerializedName("amount")
    public final int LIZIZ;

    @SerializedName("amount_type")
    public final String LIZJ;

    @SerializedName("reward_title")
    public final String LIZLLL;

    @SerializedName("detain_title")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1149100ftp)) {
            return false;
        }
        C1149100ftp c1149100ftp = (C1149100ftp) obj;
        return this.LIZ == c1149100ftp.LIZ && this.LIZIZ == c1149100ftp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1149100ftp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1149100ftp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1149100ftp.LJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OneMoreDetailInfo(hasOneMore=");
        sb.append(this.LIZ);
        sb.append(", amount=");
        sb.append(this.LIZIZ);
        sb.append(", amountType=");
        sb.append(this.LIZJ);
        sb.append(", rewardTitle=");
        sb.append(this.LIZLLL);
        sb.append(", detainTitle=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public C1149100ftp(boolean z, int i, String str, String str2, String str3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
