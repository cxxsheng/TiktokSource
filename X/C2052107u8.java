package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07u8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2052107u8 {

    @SerializedName("revisit_local_cache_seconds")
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2052107u8) {
            return CheckNpe.checkEqual(((C2052107u8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayletOfflineCacheConfig:%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C2052107u8() {
        this(259200L);
    }

    public C2052107u8(long j) {
        this.LIZ = j;
    }
}
