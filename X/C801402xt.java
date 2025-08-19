package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.02xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C801402xt {

    @SerializedName("task_show_reward")
    public final List<C536601wH> LIZ;

    public final List<C536601wH> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$TaskRewardResult:%s", this.LIZ);
    }

    public C801402xt(List<C536601wH> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C801402xt)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C801402xt) obj).LIZ}, new Object[]{this.LIZ});
    }
}
