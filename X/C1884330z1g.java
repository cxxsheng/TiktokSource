package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0z1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884330z1g {

    @SerializedName("multi_game_support_enable")
    public boolean LIZ;

    @SerializedName("shouldIntercept")
    public boolean LIZLLL;

    @SerializedName("push_use_new_tag")
    public boolean LJI;

    @SerializedName("push_ab_params")
    public final Map<String, String> LIZIZ = new LinkedHashMap();

    @SerializedName("enable")
    public boolean LIZJ = true;

    @SerializedName("push_predict_interval")
    public float LJ = 2.0f;

    @SerializedName("push_report_threshold")
    public float LJFF = 0.01f;

    @SerializedName("business_key")
    public String LJII = "client_intelligence_push";

    @SerializedName("max_daily_show_passive")
    public int LJIIIIZZ = 1;

    @SerializedName("max_total_show_passive")
    public int LJIIIZ = 3;

    @SerializedName("max_daily_show_active")
    public int LJIIJ = 3;

    @SerializedName("max_total_show_active")
    public int LJIIJJI = 5;

    @SerializedName("check_install_fail_push_enable")
    public final boolean LJIIL = true;

    public final String LIZ() {
        return this.LJII;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJIIL;
    }

    public final int LJ() {
        return this.LJIIJ;
    }

    public final int LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJI() {
        return this.LJIIJJI;
    }

    public final int LJII() {
        return this.LJIIIZ;
    }

    public final Map<String, String> LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final float LJIIIZ() {
        return this.LJ;
    }

    public final float LJIIJ() {
        return this.LJFF;
    }

    public final boolean LJIIJJI() {
        return this.LIZLLL;
    }
}
