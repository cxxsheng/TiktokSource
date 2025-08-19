package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0gf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178410gf6 {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("gray_style_allow_page_list")
    public final List<String> LIZIZ;

    @SerializedName("gray_style_block_enter_from_dict")
    public final Map<String, List<String>> LIZJ;

    @SerializedName("start_time_ms")
    public final long LIZLLL;

    @SerializedName("end_time_ms")
    public final long LJ;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<String>> LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }
}
