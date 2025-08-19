package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0u36, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693010u36 {

    @SerializedName("enable")
    public boolean LIZIZ;

    @SerializedName("count_of_open_mode")
    public int LIZJ;

    @SerializedName("is_preload_open")
    public boolean LJ;

    @SerializedName("enable_server_control")
    public boolean LJFF;

    @SerializedName("black_mob_list")
    public List<String> LIZ = new ArrayList();

    @SerializedName("preload_time")
    public long LIZLLL = 30;

    @SerializedName("preload_time_server")
    public int LJI = 80;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJ;
    }
}
