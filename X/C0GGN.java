package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GGN {

    @SerializedName("next_task_info")
    public C1140280ffb LIZ;

    @SerializedName("current_task_reward")
    public C1137030faM LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GGN)) {
            return false;
        }
        C0GGN c0ggn = (C0GGN) obj;
        return Intrinsics.areEqual(this.LIZ, c0ggn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ggn.LIZIZ);
    }

    public final int hashCode() {
        C1140280ffb c1140280ffb = this.LIZ;
        int iHashCode = (c1140280ffb == null ? 0 : c1140280ffb.hashCode()) * 31;
        C1137030faM c1137030faM = this.LIZIZ;
        return iHashCode + (c1137030faM != null ? c1137030faM.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginalTaskDoneResponseData(nextTaskInfo=");
        sb.append(this.LIZ);
        sb.append(", currentTaskReward=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GGN() {
        this(null, null);
    }

    public C0GGN(C1140280ffb c1140280ffb, C1137030faM c1137030faM) {
        this.LIZ = c1140280ffb;
        this.LIZIZ = c1137030faM;
    }
}
