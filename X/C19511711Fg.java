package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.11Fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19511711Fg extends C19511911Fi<C11FC> {

    @SerializedName("version")
    public Integer LIZIZ = -1;

    @SerializedName("tip")
    public String LIZJ = "";

    @SerializedName("experiment_map")
    public Map<String, ? extends List<C11FC>> LIZLLL;

    public final Map<String, List<C11FC>> LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }
}
