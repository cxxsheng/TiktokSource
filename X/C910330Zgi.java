package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Zgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910330Zgi {

    @SerializedName("predict_type")
    public final int LIZ;

    @SerializedName("limit_start_time")
    public int LIZIZ;

    @SerializedName("limit_end_time")
    public int LIZJ;

    @SerializedName("feed_group_features_list")
    public List<String> LIZLLL;

    @SerializedName("feed_feature_map")
    public Map<String, ? extends Object> LJ;

    @SerializedName("ab_params")
    public Map<String, ? extends Object> LJFF;

    @SerializedName("show_toast_enable")
    public boolean LJI;

    public final Map<String, Object> LIZIZ() {
        return this.LJFF;
    }

    public final Map<String, Object> LIZJ() {
        return this.LJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final boolean LIZ() {
        if (this.LIZ > 0) {
            return true;
        }
        return false;
    }
}
