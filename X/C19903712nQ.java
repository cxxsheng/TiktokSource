package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19903712nQ {

    @SerializedName("cycle_success")
    public final boolean LIZ;

    @SerializedName("cycle_fail")
    public final boolean LIZIZ;

    @SerializedName("cycle_success_interval")
    public final int LIZJ;

    @SerializedName("normal_interval")
    public final int LIZLLL;

    @SerializedName("cycle_fail_interval")
    public final int LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19903712nQ) {
            return CheckNpe.checkEqual(((C19903712nQ) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CycleCleanConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C19903712nQ() {
        this(false, false, 0, 0, 0);
    }

    public C19903712nQ(boolean z, boolean z2, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }
}
