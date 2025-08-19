package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08Gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2132208Gv {

    @SerializedName("strategy")
    public final int LIZ;

    @SerializedName("min_unread_count")
    public final int LIZIZ;

    @SerializedName("delay_time_in_millis")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2132208Gv) {
            return CheckNpe.checkEqual(((C2132208Gv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2RecFeedBackStrategyBean:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2132208Gv() {
        this(0, 1, 100L);
    }

    public C2132208Gv(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
