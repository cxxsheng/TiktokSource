package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0kFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316370kFc {

    @SerializedName("system_block_mask_strong_block_enable")
    public final boolean LIZ;

    @SerializedName("system_block_mask_revert_enable")
    public final boolean LIZIZ;

    @SerializedName("time_lock_enable")
    public final boolean LIZJ;

    @SerializedName("system_block_mask_param_changed_report")
    public final boolean LIZLLL;

    @SerializedName("time_lock_param_changed_report")
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1316370kFc) {
            return CheckNpe.checkEqual(((C1316370kFc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AddictionHighRiskExemptConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public C1316370kFc() {
        this(false, true, true, true, true);
    }

    public C1316370kFc(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
