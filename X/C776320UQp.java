package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776320UQp {

    @SerializedName("retry_count")
    public final int LIZ;

    @SerializedName("retry_interval")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776320UQp) {
            return CheckNpe.checkEqual(((C776320UQp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C776320UQp() {
        this(20, 2000L);
    }

    public C776320UQp(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
