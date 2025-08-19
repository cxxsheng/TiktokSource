package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775770UOm {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("cache_enable_time")
    public final long LIZIZ;

    @SerializedName("delay")
    public final long LIZJ;

    @SerializedName("do_nita")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775770UOm) {
            return CheckNpe.checkEqual(((C775770UOm) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IdlePreCreateConfig:%s,%s,%s,%s", LJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C775770UOm() {
        this(0, -1L, -1L, false);
    }

    public C775770UOm(int i, long j, long j2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = z;
    }
}
