package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0D1H, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1H {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("sku_session_id")
    public final String LIZ;

    @SerializedName("combo_num")
    public final String LIZIZ;

    @SerializedName("selected_ids")
    public final List<String> LIZJ;

    @SerializedName("spec_descs")
    public final List<C342870DPm> LIZLLL;

    @SerializedName("selected_cover")
    public final String LJ;

    @SerializedName("sku_item")
    public final C339000DAp LJFF;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final C339000DAp LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final List<C342870DPm> LJFF() {
        return this.LIZLLL;
    }

    public C0D1H() {
        this(null, null, null, null, null, null);
    }

    public C0D1H(String str, String str2, List<String> list, List<C342870DPm> list2, String str3, C339000DAp c339000DAp) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = str3;
        this.LJFF = c339000DAp;
    }
}
