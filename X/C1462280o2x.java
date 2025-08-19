package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0o2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462280o2x {

    @SerializedName("show_max_count")
    public final int LIZ;

    @SerializedName("initial_time")
    public final long LIZIZ;

    @SerializedName("deadline")
    public final long LIZJ;

    @SerializedName("delay_show")
    public final int LIZLLL;

    @SerializedName("priority")
    public final int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1462280o2x) {
            return CheckNpe.checkEqual(((C1462280o2x) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BreathingLightConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C1462280o2x(int i, long j, long j2, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
