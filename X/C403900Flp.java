package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Flp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403900Flp {

    @SerializedName("opt_safe_mode")
    public final boolean LIZ;

    @SerializedName("safe_mode_check_delay_s")
    public final long LIZIZ;

    @SerializedName("opt_setting_combine_model")
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C403900Flp) {
            return CheckNpe.checkEqual(((C403900Flp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BigObjectMemoryOptV1Config:%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C403900Flp() {
        this(false, 1L, false);
    }

    public C403900Flp(boolean z, long j, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
    }
}
