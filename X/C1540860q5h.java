package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0q5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540860q5h {

    @SerializedName("enable_auto_bgm")
    public final boolean LIZ;

    @SerializedName("use_s_url_last")
    public final boolean LIZIZ;

    @SerializedName("parse_params_bundle_to_map")
    public final boolean LIZJ;

    @SerializedName("lazy_load_kits")
    public final boolean LIZLLL;

    @SerializedName("lazy_load_params")
    public final boolean LJ;

    @SerializedName("lazy_bridge_init")
    public final boolean LJFF;

    @SerializedName("use_united_init_data")
    public final boolean LJI;

    @SerializedName("open_pre_render_view_opt")
    public final boolean LJII;

    @SerializedName("open_reuse_view_opt")
    public final boolean LJIIIIZZ;

    @SerializedName("use_web_x")
    public final boolean LJIIIZ;

    @SerializedName("enable_lynx_script_cache")
    public final boolean LJIIJ;

    @SerializedName("l_use_webview_title")
    public final boolean LJIIJJI;

    @SerializedName("l_hide_system_video_poster")
    public final boolean LJIIL;

    @SerializedName("l_url")
    public final boolean LJIILIIL;

    @SerializedName("l_container_bgcolor")
    public final boolean LJIILJJIL;

    @SerializedName("l_use_system_ua")
    public final boolean LJIILL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Boolean.valueOf(this.LJIILIIL), Boolean.valueOf(this.LJIILJJIL), Boolean.valueOf(this.LJIILL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1540860q5h) {
            return CheckNpe.checkEqual(((C1540860q5h) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletExperimentSetting:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C1540860q5h() {
        this(false, false, true, false, true, true, false, false, false, true, true, true, true, true, true, true);
    }

    public C1540860q5h(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = z9;
        this.LJIIIZ = z10;
        this.LJIIJ = z11;
        this.LJIIJJI = z12;
        this.LJIIL = z13;
        this.LJIILIIL = z14;
        this.LJIILJJIL = z15;
        this.LJIILL = z16;
    }
}
