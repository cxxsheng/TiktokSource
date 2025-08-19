package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UVJ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVJ {

    @SerializedName("fix_route_error")
    public final boolean LIZ;

    @SerializedName("opt_duration_track")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UVJ) {
            return CheckNpe.checkEqual(((C0UVJ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxTrackerOptConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C0UVJ() {
        this(true, true);
    }

    public C0UVJ(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
