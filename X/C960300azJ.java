package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960300azJ {

    @SerializedName("prefetch_delay_mills")
    public long LIZ;

    @SerializedName("prefetch_expire_time_mills")
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960300azJ) {
            return CheckNpe.checkEqual(((C960300azJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoAnchorIntoPlayletInnerOptConfig:%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C960300azJ() {
        this(0L, 1800L);
    }

    public C960300azJ(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
