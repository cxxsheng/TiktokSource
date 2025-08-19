package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0AA1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AA1 {

    @SerializedName("report_interval")
    public final long LIZ;

    @SerializedName("hide_delay")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0AA1) {
            return CheckNpe.checkEqual(((C0AA1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatStatusInterval:%s,%s", LIZ());
    }

    public C0AA1() {
        this(600L, 1500L);
    }

    public C0AA1(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
