package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0APE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APE {

    @SerializedName("want_listen_count")
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0APE) {
            return CheckNpe.checkEqual(((C0APE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WantListenInfo:%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C0APE() {
        this(0L);
    }

    public C0APE(long j) {
        this.LIZ = j;
    }
}
