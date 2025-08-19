package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149990fvG {

    @SerializedName("completed_count")
    public final int LIZ;

    @SerializedName("reward_text")
    public final String LIZIZ;

    @SerializedName("reward_num")
    public final int LIZJ;

    @SerializedName("finish_all")
    public final boolean LIZLLL;

    @SerializedName("do_action_duplicate")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1149990fvG)) {
            return false;
        }
        C1149990fvG c1149990fvG = (C1149990fvG) obj;
        return this.LIZ == c1149990fvG.LIZ && Intrinsics.areEqual(this.LIZIZ, c1149990fvG.LIZIZ) && this.LIZJ == c1149990fvG.LIZJ && this.LIZLLL == c1149990fvG.LIZLLL && this.LJ == c1149990fvG.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskReportData(completedCount=");
        sb.append(this.LIZ);
        sb.append(", rewardText=");
        sb.append(this.LIZIZ);
        sb.append(", rewardNum=");
        sb.append(this.LIZJ);
        sb.append(", finishAll=");
        sb.append(this.LIZLLL);
        sb.append(", duplicate=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1149990fvG() {
        this(0, null, 0, false, false);
    }

    public C1149990fvG(int i, String str, int i2, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
