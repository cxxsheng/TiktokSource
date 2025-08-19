package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412460Fzd {

    @SerializedName("enter_from")
    public final String LIZ;

    @SerializedName("reward_type")
    public final int LIZIZ;

    @SerializedName("has_completed_grand_reward")
    public final boolean LIZJ;

    @SerializedName("context_trace")
    public final String LIZLLL;

    @SerializedName("ad_session")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412460Fzd)) {
            return false;
        }
        C412460Fzd c412460Fzd = (C412460Fzd) obj;
        return Intrinsics.areEqual(this.LIZ, c412460Fzd.LIZ) && this.LIZIZ == c412460Fzd.LIZIZ && this.LIZJ == c412460Fzd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c412460Fzd.LIZLLL) && Intrinsics.areEqual(this.LJ, c412460Fzd.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostBody(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", hasCompletedGrandReward=");
        sb.append(this.LIZJ);
        sb.append(", contextTrace=");
        sb.append(this.LIZLLL);
        sb.append(", adSession=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412460Fzd() {
        this("task_page", 1, false, "", "");
    }

    public C412460Fzd(String str, int i, boolean z, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
