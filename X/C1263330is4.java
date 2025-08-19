package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0is4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1263330is4 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("start_report_sec")
    public int LIZJ;

    @SerializedName("interval_sec")
    public int LIZLLL;

    @SerializedName("interval_min")
    public int LJ;

    @SerializedName("max_memory_type")
    public int LIZIZ = 14;

    @SerializedName("rate")
    public int LJFF = 1;

    @SerializedName("rate_map")
    public Map<String, Integer> LJI = new HashMap();
    public HashMap<String, Boolean> LJII = null;
    public boolean LJIIIIZZ = false;

    public final int LIZ() {
        int i = this.LIZLLL;
        if (i > 0) {
            return i;
        }
        int i2 = this.LJ;
        if (i2 > 0) {
            return i2 * 60;
        }
        return 0;
    }
}
