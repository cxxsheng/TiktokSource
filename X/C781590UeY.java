package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UeY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781590UeY {

    @SerializedName("status_monitor_enable")
    public final boolean LIZ;

    @SerializedName("auto_restart")
    public final boolean LIZIZ;

    @SerializedName("check_delay")
    public final long LIZJ;

    @SerializedName("teen_status_check")
    public final boolean LIZLLL;

    @SerializedName("did_empty_retry_enable")
    public final boolean LJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C781590UeY) {
            return CheckNpe.checkEqual(((C781590UeY) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenStatusMonitorConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public C781590UeY() {
        this(true, true, 6000L, true, true);
    }

    public C781590UeY(boolean z, boolean z2, long j, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = z3;
        this.LJ = z4;
    }
}
