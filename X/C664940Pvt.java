package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664940Pvt {

    @SerializedName("bg")
    public String LIZ;

    @SerializedName("text_color")
    public String LIZIZ;

    @SerializedName("stroke_color")
    public String LIZJ;

    @SerializedName("shadow_color")
    public String LIZLLL = "#8B98ED";

    @SerializedName("shadow_radius")
    public int LJ = 1;

    @SerializedName("font_size")
    public int LJFF = 12;

    @SerializedName("font")
    public String LJI;

    @SerializedName("animation_type")
    public String LJII;

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF(C664940Pvt c664940Pvt) {
        if (this == c664940Pvt) {
            return true;
        }
        if (c664940Pvt != null && Intrinsics.areEqual(C664940Pvt.class, C664940Pvt.class) && Intrinsics.areEqual(this.LIZ, c664940Pvt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c664940Pvt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c664940Pvt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c664940Pvt.LIZLLL) && this.LJ == c664940Pvt.LJ && this.LJFF == c664940Pvt.LJFF && Intrinsics.areEqual(this.LJI, c664940Pvt.LJI) && Intrinsics.areEqual(this.LJII, c664940Pvt.LJII)) {
            return true;
        }
        return false;
    }
}
