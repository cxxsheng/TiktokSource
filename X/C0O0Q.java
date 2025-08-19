package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0O0Q, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O0Q extends C0O0J {

    @SerializedName("color_list")
    public final List<String> LIZJ;

    @SerializedName("radius")
    public final List<Float> LIZLLL;

    @SerializedName("orientation")
    public final String LJ;

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final List<Float> LJ() {
        return this.LIZLLL;
    }

    public C0O0Q(List<String> list, List<Float> list2, String str) {
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = str;
    }
}
