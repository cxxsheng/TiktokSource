package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0rKF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588320rKF {

    @SerializedName("enable_audience")
    public boolean LIZ;

    @SerializedName("enable_anchor")
    public boolean LIZJ;

    @SerializedName("audience_support_type_list")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("anchor_support_type_list")
    public List<String> LIZLLL = new ArrayList();

    @SerializedName("cache_cnt")
    public int LJ = 50;

    @SerializedName("cache_time")
    public int LJFF = 300;

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }
}
