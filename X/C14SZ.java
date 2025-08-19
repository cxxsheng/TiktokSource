package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14SZ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SZ {

    @SerializedName("expire_state")
    public final boolean LIZ;

    @SerializedName("acked_ts")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14SZ) {
            return CheckNpe.checkEqual(((C14SZ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTimerNetworkManager$ReportData:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C14SZ(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
