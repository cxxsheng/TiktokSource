package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0DhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350120DhH implements InterfaceC349950Dh0 {

    @SerializedName("ex_params")
    public final C350100DhF LIZ;

    @SerializedName("sku_ex_params")
    public final Map<String, Object> LIZIZ;

    @SerializedName("query_params")
    public String LIZJ;

    @SerializedName("ultimate_buy_ab")
    public final Integer LIZLLL;

    @SerializedName("ultimate_buy_version")
    public final Integer LJ;

    @SerializedName("is_single_sku")
    public final Integer LJFF;

    @SerializedName("yata_version")
    public final String LJI;

    @SerializedName("yata_protocol_info")
    public final Map<String, Object> LJII;

    public final C350100DhF LIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public C350120DhH() {
        this(null, null, null, 0, 0, 0, "", null);
    }

    public C350120DhH(C350100DhF c350100DhF, Map<String, ? extends Object> map, String str, Integer num, Integer num2, Integer num3, String str2, Map<String, ? extends Object> map2) {
        this.LIZ = c350100DhF;
        this.LIZIZ = map;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = str2;
        this.LJII = map2;
    }
}
