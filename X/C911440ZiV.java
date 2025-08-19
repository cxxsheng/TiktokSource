package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ZiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911440ZiV {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_live_security_feature")
    public boolean LIZIZ;

    @SerializedName("update_features_enable")
    public boolean LJI;

    @SerializedName("show_toast_enable")
    public boolean LJIIIIZZ;

    @SerializedName("predict_interval")
    public long LIZJ = 15000;

    @SerializedName("min_predict_interval")
    public long LIZLLL = 2000;

    @SerializedName("enable_timer_predict")
    public boolean LJ = true;

    @SerializedName("insert_feature_map_enable")
    public boolean LJFF = true;

    @SerializedName("business_name")
    public String LJII = "aweme_live_feature_manager";

    public final String LIZ() {
        return this.LJII;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJI;
    }
}
