package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zH2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893850zH2 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("disk_age_limit_seconds")
    public final long LIZIZ;

    @SerializedName("disk_size_limit_bytes")
    public final long LIZJ;

    @SerializedName("clean_by_access")
    public final boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1893850zH2) {
            return CheckNpe.checkEqual(((C1893850zH2) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMDiskCacheOpt$IMRCacheConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1893850zH2() {
        this(false, 604800L, 52428800L, false);
    }

    public C1893850zH2(boolean z, long j, long j2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = z2;
    }
}
