package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.14ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20489114ze {

    @SerializedName("scenes")
    public final List<String> LIZ;

    @SerializedName("pendant_rules")
    public final Map<String, List<String>> LIZIZ;

    @SerializedName("pendant_style")
    public final String LIZJ;

    @SerializedName("position")
    public final C20487514zO LIZLLL;

    @SerializedName("pendant_size")
    public final String LJ;

    @SerializedName("icon_size")
    public final String LJFF;

    @SerializedName("tab_bg")
    public final List<String> LJI;

    @SerializedName("has_border")
    public final boolean LJII;

    @SerializedName("border_color")
    public final String LJIIIIZZ;

    @SerializedName("border_width")
    public final double LJIIIZ;

    @SerializedName("process_bar_enable")
    public final boolean LJIIJ;

    @SerializedName("process_bar_color")
    public final String LJIIJJI;

    @SerializedName("process_bar_background_color")
    public final String LJIIL;

    @SerializedName("text_color")
    public final String LJIILIIL;

    @SerializedName("state_contents")
    public final Map<String, C20484614yv> LJIILJJIL;

    @SerializedName("need_login_guide")
    public final boolean LJIILL;

    @SerializedName("full_display_duration")
    public final int LJIILLIIL;

    @SerializedName("exit_duration")
    public final int LJIIZILJ;

    @SerializedName("tip_conf")
    public final C0AQT LJIJ;

    public final Object[] LJI() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, Boolean.valueOf(this.LJII), this.LJIIIIZZ, Double.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, Boolean.valueOf(this.LJIILL), Integer.valueOf(this.LJIILLIIL), Integer.valueOf(this.LJIIZILJ), this.LJIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20489114ze) {
            return CheckNpe.checkEqual(((C20489114ze) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PendantConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final double LIZIZ() {
        return this.LJIIIZ;
    }

    public final int LIZJ() {
        return this.LJIIZILJ;
    }

    public final int LIZLLL() {
        return this.LJIILLIIL;
    }

    public final boolean LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LJIILL;
    }

    public final Map<String, List<String>> LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public final C20487514zO LJIIIZ() {
        return this.LIZLLL;
    }

    public final List<String> LJIIJ() {
        return this.LIZ;
    }

    public final Map<String, C20484614yv> LJIIJJI() {
        return this.LJIILJJIL;
    }

    public final List<String> LJIIL() {
        return this.LJI;
    }

    public final String LJIILIIL() {
        return this.LJIILIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20489114ze(List<String> list, Map<String, ? extends List<String>> map, String str, C20487514zO c20487514zO, String str2, String str3, List<String> list2, boolean z, String str4, double d, boolean z2, String str5, String str6, String str7, Map<String, C20484614yv> map2, boolean z3, int i, int i2, C0AQT c0aqt) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = str;
        this.LIZLLL = c20487514zO;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = list2;
        this.LJII = z;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = d;
        this.LJIIJ = z2;
        this.LJIIJJI = str5;
        this.LJIIL = str6;
        this.LJIILIIL = str7;
        this.LJIILJJIL = map2;
        this.LJIILL = z3;
        this.LJIILLIIL = i;
        this.LJIIZILJ = i2;
        this.LJIJ = c0aqt;
    }
}
