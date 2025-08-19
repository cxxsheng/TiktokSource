package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0u59, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694280u59 {

    @SerializedName("force_enable")
    public final boolean LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("iap_auto_unlock_delay_second")
    public final long LIZJ;

    @SerializedName("iap_auto_unlock_refresh_delay_mill")
    public final long LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1694280u59) {
            return CheckNpe.checkEqual(((C1694280u59) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IAPAutoUnlockConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public C1694280u59() {
        this(false, true, 3L, 0L);
    }

    public C1694280u59(boolean z, boolean z2, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
