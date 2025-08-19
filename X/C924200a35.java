package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0a35, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924200a35 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("distinguish_style")
    public boolean LIZJ;

    @SerializedName("show_pages")
    public List<String> LJII;

    @SerializedName("enable_frequency")
    public boolean LIZIZ = true;

    @SerializedName("start_interval")
    public long LIZLLL = 5;

    @SerializedName("showing_duration")
    public long LJ = 10;

    @SerializedName("not_click_count")
    public long LJFF = 4;

    @SerializedName("dont_show_days")
    public float LJI = 3.0f;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LJI;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LJ;
    }

    public final List<String> LJI() {
        return this.LJII;
    }

    public final long LJII() {
        return this.LIZLLL;
    }
}
