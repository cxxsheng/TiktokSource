package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Ddn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347960Ddn {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("combo_num")
    public final String LIZ;

    @SerializedName("spec_descs")
    public final List<C342870DPm> LIZIZ;

    @SerializedName("sku_item")
    public final C339000DAp LIZJ;

    @SerializedName("custom_property_list")
    public final String LIZLLL;

    @SerializedName("sale_package_list")
    public final String LJ;

    @SerializedName("supermarket_pop_extra_params")
    public final Map<String, Object> LJFF;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final C339000DAp LIZLLL() {
        return this.LIZJ;
    }

    public final List<C342870DPm> LJ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LJFF() {
        return this.LJFF;
    }

    public C347960Ddn() {
        this(null, null, null, null, null, null);
    }

    public C347960Ddn(String str, List<C342870DPm> list, C339000DAp c339000DAp, String str2, String str3, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = c339000DAp;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = map;
    }
}
