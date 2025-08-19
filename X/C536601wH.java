package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C536601wH {

    @SerializedName("reward_amount")
    public final Long LIZ;

    public final Long LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$TaskShowReward:%s", this.LIZ);
    }

    public C536601wH(Long l) {
        this.LIZ = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C536601wH)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C536601wH) obj).LIZ}, new Object[]{this.LIZ});
    }
}
