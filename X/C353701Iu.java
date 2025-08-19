package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C353701Iu {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay_time")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C353701Iu) {
            return CheckNpe.checkEqual(((C353701Iu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppLeaveScan:%s,%s", LIZ());
    }

    public C353701Iu() {
        this(false, 1000L);
    }

    public C353701Iu(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
