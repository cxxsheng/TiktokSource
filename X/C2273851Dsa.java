package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1Dsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273851Dsa {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName("debug")
    public boolean LIZLLL;

    @SerializedName("dump_id_list")
    public List<String> LJFF;

    @SerializedName("dump_class_simple_name_list")
    public List<String> LJI;

    @SerializedName("time_interval")
    public int LIZIZ = 30;

    @SerializedName("sample_count")
    public int LIZJ = 2;

    @SerializedName("report")
    public boolean LJ = true;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LJI;
    }

    public final List<String> LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final boolean LJI() {
        if (this.LIZ && this.LIZIZ > 0 && this.LIZJ > 0) {
            return true;
        }
        return false;
    }
}
