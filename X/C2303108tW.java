package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.08tW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2303108tW {

    @SerializedName("opt_layout_bg_and_margin")
    public final boolean LIZ;

    @SerializedName("opt_icon_and_size")
    public final boolean LIZIZ;

    @SerializedName("opt_show_hide_anim")
    public final boolean LIZJ;

    @SerializedName("opt_icon_touch_area")
    public final boolean LIZLLL;

    @SerializedName("opt_icon_font_size")
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2303108tW) {
            return CheckNpe.checkEqual(((C2303108tW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeLayoutUIOptConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public C2303108tW() {
        this(false, false, false, false, false);
    }

    public C2303108tW(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
    }
}
