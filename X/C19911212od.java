package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19911212od {

    @SerializedName("counter_opt_enable")
    public final boolean LIZ;

    @SerializedName("counter_opt_style")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19911212od) {
            return CheckNpe.checkEqual(((C19911212od) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RechargeCounterOptConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C19911212od() {
        this(false, 0);
    }

    public C19911212od(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
