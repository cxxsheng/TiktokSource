package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FU {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("delay_period")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FU) {
            return CheckNpe.checkEqual(((C01FU) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileLaunchFirstFrameOptV1Exp$ProfileLaunchFirstFrameV1Config:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C01FU() {
        this(false, -1L);
    }

    public C01FU(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
