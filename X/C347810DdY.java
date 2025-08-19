package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0DdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347810DdY {
    public static final /* synthetic */ int LJIIJJI = 0;

    @SerializedName("combo_num")
    public final String LIZ;

    @SerializedName("sku_item")
    public final C339000DAp LIZIZ;

    @SerializedName("order_url")
    public final String LIZJ;

    @SerializedName("promotion_id")
    public final String LIZLLL;

    @SerializedName("poi_id")
    public final String LJ;

    @SerializedName("installment")
    public final String LJFF;

    @SerializedName("product_id")
    public final String LJI;

    @SerializedName("promise_type")
    public final String LJII;

    @SerializedName("custom_property_list")
    public final String LJIIIIZZ;

    @SerializedName("sale_package_list")
    public final String LJIIIZ;

    @SerializedName("extension_map")
    public final Map<String, Object> LJIIJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJII;
    }

    public final String LJIIIZ() {
        return this.LIZLLL;
    }

    public final C339000DAp LJIIJ() {
        return this.LIZIZ;
    }

    public C347810DdY() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C347810DdY(String str, C339000DAp c339000DAp, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = c339000DAp;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
        this.LJIIJ = map;
    }
}
