package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UWA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UWA {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName("timeOutMills")
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UWA) {
            return CheckNpe.checkEqual(((C0UWA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeStateSeriesConfig:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C0UWA() {
        this(false, 60000L);
    }

    public C0UWA(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
