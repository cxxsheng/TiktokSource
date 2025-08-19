package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQH {

    @SerializedName("11900")
    public final long LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQH) {
            return CheckNpe.checkEqual(((C0UQH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageButtonExpirationSettings$ExpirationConfig:%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public C0UQH() {
        this(604800L);
    }

    public C0UQH(long j) {
        this.LIZ = j;
    }
}
