package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0qBV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544460qBV {

    @SerializedName("click_jump_allow_list")
    public final List<String> LIZ;

    @SerializedName("auto_jump_allow_list")
    public final List<String> LIZIZ;

    @SerializedName("enable_dynamic_navbar")
    public final boolean LIZJ;

    @SerializedName("jump_control_enable")
    public final boolean LIZLLL;

    @SerializedName("click_control_enable")
    public final boolean LJ;

    @SerializedName("miniapp_jump_control_enable")
    public final boolean LJFF;

    @SerializedName("jump_miniapp_allow_list")
    public final List<String> LJI;

    @SerializedName("swipe_black_list")
    public final List<String> LJII;

    @SerializedName("intent_scheme_intercept_config")
    public final List<C01I4> LJIIIIZZ;

    @SerializedName("auto_jump_time_interval")
    public final int LJIIIZ;

    @SerializedName("web_info_report_wifi_only")
    public final boolean LJIIJ;

    @SerializedName("web_info_report_max_count")
    public final int LJIIJJI;

    @SerializedName("web_info_report_limit")
    public final int LJIIL;

    @SerializedName("web_info_report_url")
    public final String LJIILIIL;

    @SerializedName("js_actlog_url")
    public final String LJIILJJIL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), this.LJI, this.LJII, this.LJIIIIZZ, Integer.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), this.LJIILIIL, this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1544460qBV) {
            return CheckNpe.checkEqual(((C1544460qBV) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandPageSettings:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LJII;
    }

    public C1544460qBV() {
        this(null, null, true, true, true, true, null, null, null, 0, true, 0, 0, null, null);
    }

    public C1544460qBV(List<String> list, List<String> list2, boolean z, boolean z2, boolean z3, boolean z4, List<String> list3, List<String> list4, List<C01I4> list5, int i, boolean z5, int i2, int i3, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = list3;
        this.LJII = list4;
        this.LJIIIIZZ = list5;
        this.LJIIIZ = i;
        this.LJIIJ = z5;
        this.LJIIJJI = i2;
        this.LJIIL = i3;
        this.LJIILIIL = str;
        this.LJIILJJIL = str2;
    }
}
