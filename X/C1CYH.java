package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CYH, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CYH {

    @SerializedName("support_320_break_point")
    public final boolean LIZ;

    @SerializedName("update_window_layout")
    public final boolean LIZIZ;

    @SerializedName("bubble_config_fix")
    public final boolean LIZJ;

    @SerializedName("break_point_update_vertical")
    public final boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CYH) {
            return CheckNpe.checkEqual(((C1CYH) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadBottomSheetDialogOptDefaultConfig:%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public C1CYH() {
        this(true, true, true, true);
    }

    public C1CYH(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
