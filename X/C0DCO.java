package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0DCO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DCO extends C0DIM {

    @SerializedName("layout")
    public final Integer LIZJ;

    @SerializedName("promotions")
    public List<Promotion> LIZLLL;

    @SerializedName("decoration")
    public final C0DCN LJ;

    @SerializedName("background")
    public final ECUrlModel LJFF;

    @SerializedName("price_img")
    public final ECUrlModel LJI;

    @SerializedName("descImg")
    public final ECUrlModel LJII;

    @SerializedName("credit_img")
    public final ECUrlModel LJIIIIZZ;

    public final ECUrlModel LIZJ() {
        return this.LJFF;
    }

    public final ECUrlModel LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final C0DCN LJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final ECUrlModel LJI() {
        return this.LJI;
    }

    public final List<Promotion> LJII() {
        return this.LIZLLL;
    }

    public final void LJIIIIZZ(List<Promotion> list) {
        this.LIZLLL = list;
    }
}
