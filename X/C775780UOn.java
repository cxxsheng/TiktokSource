package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775780UOn {

    @SerializedName("disable_mark_reward_sent")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775780UOn) {
            return CheckNpe.checkEqual(((C775780UOn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdRewardConfig$LocalTestConfig:%s", LIZ());
    }

    public C775780UOn() {
        this(false);
    }

    public C775780UOn(boolean z) {
        this.LIZ = z;
    }
}
