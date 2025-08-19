package X;

import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0ONV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ONV {

    @SerializedName("icons")
    public List<C622520ONb> LIZ;

    @SerializedName("border_url")
    public String LIZIZ;

    @SerializedName("cover")
    public String LIZJ;

    @SerializedName("mask_hint")
    public String LIZLLL;

    @SerializedName("bottom_banner")
    public C0ONX LJ;

    @SerializedName("hot_atmosphere")
    public ECHotAtmosphere LJFF;

    @SerializedName("show_hot_atmosphere")
    public Boolean LJI;

    @SerializedName("auction_atmosphere")
    public ECAuctionAtmosphere LJII;

    public final ECAuctionAtmosphere LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final C0ONX LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final ECHotAtmosphere LJ() {
        return this.LJFF;
    }

    public final List<C622520ONb> LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final Boolean LJII() {
        return this.LJI;
    }

    public final void LJIIIIZZ(ECAuctionAtmosphere eCAuctionAtmosphere) {
        this.LJII = eCAuctionAtmosphere;
    }

    public final void LJIIIZ(String str) {
        this.LIZJ = str;
    }

    public final void LJIIJ(ECHotAtmosphere eCHotAtmosphere) {
        this.LJFF = eCHotAtmosphere;
    }

    public final void LJIIJJI(List<C622520ONb> list) {
        this.LIZ = list;
    }
}
