package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.16J4, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16J4 {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("selector_type")
    public final String LIZIZ;

    @SerializedName("selector_type_v2")
    public final String LIZJ;

    @SerializedName("is_selected")
    public Integer LIZLLL;

    @SerializedName("location_perm")
    public final Integer LJ;

    @SerializedName("next_list")
    public final List<C16J4> LJFF;

    @SerializedName("screen_type")
    public final String LJI;

    public final Integer LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<C16J4> LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final Integer LJFF() {
        return this.LIZLLL;
    }

    public C16J4() {
        this(null, null, null, null, null, null, null);
    }

    public final void LJI(Integer num) {
        this.LIZLLL = num;
    }

    public C16J4(String str, String str2, String str3, Integer num, Integer num2, List<C16J4> list, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = list;
        this.LJI = str4;
    }
}
