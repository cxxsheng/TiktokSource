package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0WNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826390WNe {

    @SerializedName("create")
    public Map<String, ? extends Map<String, ? extends Object>> LIZ;

    @SerializedName("push")
    public Map<String, ? extends Map<String, ? extends Map<String, String>>> LIZIZ;

    @SerializedName("pop")
    public Map<String, ? extends Map<String, ? extends Map<String, String>>> LIZJ;

    @SerializedName("white_list")
    public final List<String> LIZLLL;

    @SerializedName("black_list")
    public final List<String> LJ;

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final Map<String, Map<String, Object>> LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Map<String, Map<String, String>>> LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }
}
