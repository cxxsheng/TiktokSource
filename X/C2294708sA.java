package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08sA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2294708sA {

    @SerializedName("more_panel_down")
    public final boolean LIZ;

    @SerializedName("cast_btn")
    public final boolean LIZIZ;

    @SerializedName("interact_on_right")
    public final boolean LIZJ;

    @SerializedName("more_panel_partition")
    public final boolean LIZLLL;

    @SerializedName("feed_share_btn")
    public final boolean LJ;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2294708sA) {
            return CheckNpe.checkEqual(((C2294708sA) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeLayoutStrategyExp$Config:%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C2294708sA() {
        this(false, false, false, false, false);
    }

    public C2294708sA(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
