package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fhQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141410fhQ {

    @SerializedName("is_show_share_amount")
    public final Boolean LIZ;

    @SerializedName("share_amount")
    public final Integer LIZIZ;

    @SerializedName("share_button_text")
    public final String LIZJ;

    @SerializedName("share_token")
    public final String LIZLLL;

    @SerializedName("is_share_task_completed")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1141410fhQ)) {
            return false;
        }
        C1141410fhQ c1141410fhQ = (C1141410fhQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1141410fhQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1141410fhQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1141410fhQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1141410fhQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1141410fhQ.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInfo(isShowShareAmount=");
        sb.append(this.LIZ);
        sb.append(", shareAmount=");
        sb.append(this.LIZIZ);
        sb.append(", shareButtonText=");
        sb.append(this.LIZJ);
        sb.append(", shareToken=");
        sb.append(this.LIZLLL);
        sb.append(", isShareTaskCompleted=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final Boolean LJ() {
        return this.LIZ;
    }

    public C1141410fhQ() {
        this(null, null, null, null, null);
    }

    public C1141410fhQ(Boolean bool, Integer num, String str, String str2, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = bool2;
    }
}
