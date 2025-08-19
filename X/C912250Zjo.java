package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Zjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912250Zjo {

    @SerializedName("predict_type")
    public int LIZ;

    @SerializedName("ab_params")
    public Map<String, ? extends Object> LIZJ;

    @SerializedName("enter_from_list")
    public List<String> LJ;

    @SerializedName("limit_time_list")
    public List<Integer> LJFF;

    @SerializedName("show_toast_enable")
    public boolean LJII;

    @SerializedName("aweme_feed_feature")
    public ArrayList<String> LIZIZ = new ArrayList<>();

    @SerializedName("max_wait_duration")
    public long LIZLLL = 2000;

    @SerializedName("exit_group_enable")
    public boolean LJI = true;

    public final Map<String, Object> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LJI;
    }

    public final ArrayList<String> LIZLLL() {
        return this.LIZIZ;
    }

    public final List<Integer> LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZ;
    }

    public final boolean LJII() {
        return this.LJII;
    }
}
