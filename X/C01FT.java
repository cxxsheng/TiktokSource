package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01FT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01FT {

    @SerializedName("live_task_opt")
    public final boolean LIZ;

    @SerializedName("load_more_opt")
    public final boolean LIZIZ;

    @SerializedName("view_holder_cache_opt")
    public final boolean LIZJ;

    @SerializedName("other_opt")
    public final boolean LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01FT) {
            return CheckNpe.checkEqual(((C01FT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMTabFpsOptV1Exp$Config:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C01FT() {
        this(false, false, false, false);
    }

    public C01FT(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
