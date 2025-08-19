package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.12hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19868612hl {

    @SerializedName("enable_entrance")
    public boolean LIZ = true;

    @SerializedName("enable_autofix")
    public boolean LIZIZ;

    @SerializedName("auto_fix_condition_list")
    public Map<String, ? extends List<C19868812hn>> LIZJ;

    @SerializedName("auto_fix_result_list")
    public Map<Integer, C19868912ho> LIZLLL;

    @SerializedName("disable_entrance_launch_from_list")
    public List<String> LJ;

    public final Map<String, List<C19868812hn>> LIZ() {
        return this.LIZJ;
    }

    public final Map<Integer, C19868912ho> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }
}
