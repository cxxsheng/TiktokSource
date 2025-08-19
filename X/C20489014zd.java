package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.14zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20489014zd {

    @SerializedName("scenes")
    public final List<String> LIZ;

    @SerializedName("pendant_rules")
    public final Map<String, List<String>> LIZIZ;

    @SerializedName("pendant_style")
    public final String LIZJ;

    @SerializedName("position")
    public final C20487514zO LIZLLL;

    @SerializedName("icon_size")
    public final String LJ;

    @SerializedName("tab_bg")
    public final List<String> LJFF;

    @SerializedName("has_border")
    public final boolean LJI;

    @SerializedName("border_color")
    public final String LJII;

    @SerializedName("border_width")
    public final double LJIIIIZZ;

    @SerializedName("tab_size")
    public final String LJIIIZ;

    @SerializedName("process_bar_enable")
    public final boolean LJIIJ;

    @SerializedName("process_bar_color")
    public final String LJIIJJI;

    @SerializedName("process_bar_background_color")
    public final String LJIIL;

    @SerializedName("text_color")
    public final String LJIILIIL;

    @SerializedName("state_contents")
    public final Map<Integer, C20484514yu> LJIILJJIL;

    @SerializedName("need_login_guide")
    public final boolean LJIILL;

    @SerializedName("full_display_duration")
    public final int LJIILLIIL;

    @SerializedName("exit_duration")
    public final int LJIIZILJ;

    @SerializedName("tip_config")
    public final C0AQS LJIJ;

    public final Object[] LJIIIIZZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Boolean.valueOf(this.LJI), this.LJII, Double.valueOf(this.LJIIIIZZ), this.LJIIIZ, Boolean.valueOf(this.LJIIJ), this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, Boolean.valueOf(this.LJIILL), Integer.valueOf(this.LJIILLIIL), Integer.valueOf(this.LJIIZILJ), this.LJIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20489014zd) {
            return CheckNpe.checkEqual(((C20489014zd) obj).LJIIIIZZ(), LJIIIIZZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIIZZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PendantConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIIZZ());
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final double LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final Map<String, List<String>> LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJIIZILJ;
    }

    public final int LJFF() {
        return this.LJIILLIIL;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LJIILL;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final C20487514zO LJIIJ() {
        return this.LIZLLL;
    }

    public final Map<Integer, C20484514yu> LJIIJJI() {
        return this.LJIILJJIL;
    }

    public final List<String> LJIIL() {
        return this.LJFF;
    }

    public final String LJIILIIL() {
        return this.LJIILIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20489014zd(List<String> list, Map<String, ? extends List<String>> map, String str, C20487514zO c20487514zO, String str2, List<String> list2, boolean z, String str3, double d, String str4, boolean z2, String str5, String str6, String str7, Map<Integer, C20484514yu> map2, boolean z3, int i, int i2, C0AQS c0aqs) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = str;
        this.LIZLLL = c20487514zO;
        this.LJ = str2;
        this.LJFF = list2;
        this.LJI = z;
        this.LJII = str3;
        this.LJIIIIZZ = d;
        this.LJIIIZ = str4;
        this.LJIIJ = z2;
        this.LJIIJJI = str5;
        this.LJIIL = str6;
        this.LJIILIIL = str7;
        this.LJIILJJIL = map2;
        this.LJIILL = z3;
        this.LJIILLIIL = i;
        this.LJIIZILJ = i2;
        this.LJIJ = c0aqs;
    }
}
