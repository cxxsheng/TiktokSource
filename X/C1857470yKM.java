package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yKM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857470yKM {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("tap_cell_enter_chat")
    public final boolean LIZIZ;

    @SerializedName("subtitle_show_type")
    public final boolean LIZJ;

    @SerializedName("marked_text_no_space")
    public final boolean LIZLLL;

    @SerializedName("placeholder_optimize")
    public final boolean LJ;

    @SerializedName("navi_search_title")
    public final boolean LJFF;

    @SerializedName("add_search_entrance")
    public final boolean LJI;

    @SerializedName("unify_search_tag_font")
    public final boolean LJII;

    @SerializedName("split_page")
    public final int LJIIIIZZ;

    @SerializedName("enable_search")
    public final boolean LJIIIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1857470yKM) {
            return CheckNpe.checkEqual(((C1857470yKM) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImFTSOptimizeConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public C1857470yKM() {
        this(false, true, true, true, true, true, true, true, 100, true);
    }

    public C1857470yKM(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i, boolean z9) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = i;
        this.LJIIIZ = z9;
    }
}
