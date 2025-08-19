package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ftm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149070ftm {

    @SerializedName("amount")
    public final int LIZ;

    @SerializedName("amount_type")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZJ;

    @SerializedName("aggr_info")
    public final C412380FzV LIZLLL;

    @SerializedName("hide_toast")
    public final boolean LJ;

    @SerializedName("error_toast")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1149070ftm)) {
            return false;
        }
        C1149070ftm c1149070ftm = (C1149070ftm) obj;
        return this.LIZ == c1149070ftm.LIZ && Intrinsics.areEqual(this.LIZIZ, c1149070ftm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1149070ftm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1149070ftm.LIZLLL) && this.LJ == c1149070ftm.LJ && Intrinsics.areEqual(this.LJFF, c1149070ftm.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C412380FzV c412380FzV = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (c412380FzV == null ? 0 : c412380FzV.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str3 = this.LJFF;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitationAdTreasureBoxData(amount=");
        sb.append(this.LIZ);
        sb.append(", amountType=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", aggrInfo=");
        sb.append(this.LIZLLL);
        sb.append(", hideToast=");
        sb.append(this.LJ);
        sb.append(", errorToast=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C412380FzV LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public C1149070ftm() {
        this(0, null, null, null, false, null);
    }

    public C1149070ftm(int i, String str, String str2, C412380FzV c412380FzV, boolean z, String str3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c412380FzV;
        this.LJ = z;
        this.LJFF = str3;
    }
}
