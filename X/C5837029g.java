package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.029g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5837029g {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("smart_group_name")
    public String LIZIZ = "play_time_bucket";

    @SerializedName("cache_count")
    public int LIZJ = 30;

    @SerializedName("valid_duration")
    public int LIZLLL = 24;

    @SerializedName("enable_report")
    public boolean LJ;

    @SerializedName("label_playtime")
    public Map<String, Long> LJFF;

    @SerializedName("ln_playtime")
    public List<C5845029o> LJI;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final Map<String, Long> LIZJ() {
        return this.LJFF;
    }

    public final List<C5845029o> LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LIZ;
    }
}
