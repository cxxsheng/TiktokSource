package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.15fX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20619215fX {

    @SerializedName("sales")
    public final Integer LIZ;

    @SerializedName("sale_desc")
    public final String LIZIZ;

    @SerializedName("total_sales")
    public final Integer LIZJ;

    @SerializedName("campaign_sales")
    public final Integer LIZLLL;

    @SerializedName("sale_desc_list")
    public final List<String> LJ;

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C20619215fX() {
        this(null, null, null, null, null);
    }

    public C20619215fX(Integer num, String str, Integer num2, Integer num3, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = list;
    }
}
