package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0yw5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880860yw5 {

    @SerializedName("group")
    public Map<String, ? extends List<Integer>> LIZ;

    @SerializedName("enable_search")
    public boolean LIZIZ = true;

    @SerializedName("disable_msg")
    public List<String> LIZJ;

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<Integer>> LIZJ() {
        return this.LIZ;
    }
}
