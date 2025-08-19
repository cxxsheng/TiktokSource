package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0qBW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544470qBW {

    @SerializedName("click_jump_allow_list")
    public final List<String> LIZ;

    @SerializedName("auto_jump_allow_list")
    public final List<String> LIZIZ;

    @SerializedName("jump_control_enable")
    public final boolean LIZJ;

    @SerializedName("click_control_enable")
    public final boolean LIZLLL;

    @SerializedName("miniapp_jump_control_enable")
    public final boolean LJ;

    @SerializedName("jump_miniapp_allow_list")
    public final List<String> LJFF;

    @SerializedName("intent_scheme_intercept_config")
    public final List<C01I5> LJI;

    @SerializedName("web_info_report_wifi_only")
    public final boolean LJII;

    @SerializedName("web_info_report_max_count")
    public final int LJIIIIZZ;

    @SerializedName("web_info_report_limit")
    public final int LJIIIZ;

    @SerializedName("web_info_report_url")
    public final String LJIIJ;

    @SerializedName("js_actlog_url")
    public final String LJIIJJI;

    @SerializedName("passback_secret_key")
    public final String LJIIL;

    @SerializedName("analytics_script")
    public final String LJIILIIL;

    public final Object[] LJI() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), this.LJFF, this.LJI, Boolean.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1544470qBW) {
            return CheckNpe.checkEqual(((C1544470qBW) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdLandPageSettings:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final String LIZ() {
        return this.LJIILIIL;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final List<C01I5> LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJIIJJI;
    }

    public final List<String> LJFF() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJIIL;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final int LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIJ() {
        return this.LJIIJ;
    }

    public final boolean LJIIJJI() {
        return this.LIZLLL;
    }

    public final boolean LJIIL() {
        return this.LIZJ;
    }

    public final boolean LJIILIIL() {
        return this.LJ;
    }

    public final boolean LJIILJJIL() {
        return this.LJII;
    }

    public C1544470qBW() {
        this(null, null, true, true, true, null, null, true, 0, 0, null, null, null, null);
    }

    public C1544470qBW(List<String> list, List<String> list2, boolean z, boolean z2, boolean z3, List<String> list3, List<C01I5> list4, boolean z4, int i, int i2, String str, String str2, String str3, String str4) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = list3;
        this.LJI = list4;
        this.LJII = z4;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
        this.LJIIJ = str;
        this.LJIIJJI = str2;
        this.LJIIL = str3;
        this.LJIILIIL = str4;
    }
}
