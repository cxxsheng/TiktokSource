package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01sA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C511101sA {

    @SerializedName("appointment_id")
    public final long LIZ;

    @SerializedName("start_time")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C511101sA) {
            return CheckNpe.checkEqual(((C511101sA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Appointment:%s,%s", LIZ());
    }

    public C511101sA() {
        this(0L, 0L);
    }

    public C511101sA(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
