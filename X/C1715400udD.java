package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0udD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715400udD {

    @SerializedName("is_preload_msg_model")
    public final boolean LIZ;

    @SerializedName("is_preload_acb")
    public final boolean LIZIZ;

    @SerializedName("is_preload_menu")
    public final boolean LIZJ;

    @SerializedName("is_preload_user")
    public final boolean LIZLLL;

    @SerializedName("is_preload_other")
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1715400udD) {
            return CheckNpe.checkEqual(((C1715400udD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConvCellSmartPredictConfig$PreloadConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final boolean LJFF() {
        return this.LIZLLL;
    }

    public C1715400udD() {
        this(false, false, false, false, false);
    }

    public C1715400udD(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
