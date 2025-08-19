package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01wL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C537001wL {

    @SerializedName("reward_type")
    public int LIZ;

    @SerializedName("reward_amount")
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C537001wL) {
            return CheckNpe.checkEqual(((C537001wL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Reward:%s,%s", LIZ());
    }

    public C537001wL() {
        this(0, 0L);
    }

    public C537001wL(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
