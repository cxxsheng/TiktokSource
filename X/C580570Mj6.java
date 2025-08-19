package X;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Mj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580570Mj6 {

    @SerializedName("white_msg")
    public final Map<String, List<Integer>> LIZ = new LinkedHashMap();

    @SerializedName("black_msg")
    public final Map<String, List<Integer>> LIZIZ = new LinkedHashMap();

    @SerializedName("reference_support")
    public final Map<String, List<Integer>> LIZJ = new LinkedHashMap();

    public final Map<String, List<Integer>> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, List<Integer>> LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, List<Integer>> LIZJ() {
        return this.LIZJ;
    }
}
