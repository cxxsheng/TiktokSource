package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412370FzU {

    @SerializedName("task_key")
    public final String LIZ;

    @SerializedName("rit")
    public final String LIZIZ;

    @SerializedName("creator_id")
    public final String LIZJ;

    @SerializedName("one_more_round")
    public final Integer LIZLLL;

    @SerializedName("aggr_income_id")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412370FzU)) {
            return false;
        }
        C412370FzU c412370FzU = (C412370FzU) obj;
        return Intrinsics.areEqual(this.LIZ, c412370FzU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412370FzU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412370FzU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c412370FzU.LIZLLL) && Intrinsics.areEqual(this.LJ, c412370FzU.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitationAdOneMoreRequest(taskKey=");
        sb.append(this.LIZ);
        sb.append(", rit=");
        sb.append(this.LIZIZ);
        sb.append(", creatorId=");
        sb.append(this.LIZJ);
        sb.append(", oneMoreRound=");
        sb.append(this.LIZLLL);
        sb.append(", aggrIncomeId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412370FzU() {
        this(null, null, null, null, null);
    }

    public C412370FzU(String str, String str2, String str3, Integer num, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
    }
}
