package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961870b1q {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("observe_route")
    public final boolean LIZIZ;

    @SerializedName("route_callback_time")
    public final int LIZJ;

    @SerializedName("observe_landing_config_change")
    public final boolean LIZLLL;

    @SerializedName("refresh_cache_expiration")
    public final long LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961870b1q) {
            return CheckNpe.checkEqual(((C961870b1q) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLVideoLandingConfig:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C961870b1q() {
        this(false, false, -1, false, 0L);
    }

    public C961870b1q(boolean z, boolean z2, int i, boolean z3, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = j;
    }
}
