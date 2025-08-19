package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yS9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862300yS9 {

    @SerializedName("create_opt")
    public final boolean LIZ;

    @SerializedName("bind_reduce_opt")
    public final boolean LIZIZ;

    @SerializedName("scroll_dy_reduce")
    public final boolean LIZJ;

    @SerializedName("bind_cost_opt")
    public final boolean LIZLLL;

    @SerializedName("other_opt")
    public final boolean LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1862300yS9) {
            return CheckNpe.checkEqual(((C1862300yS9) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMTabFpsOptV2Exp$Config:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public C1862300yS9() {
        this(false, false, false, false, false);
    }

    public C1862300yS9(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
