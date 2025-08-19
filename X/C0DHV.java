package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0DHV, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DHV {

    @SerializedName("type")
    public final int LIZ;
    public int LIZIZ = -1;

    @SerializedName("position")
    public int LIZJ;

    @SerializedName("abvpos")
    public final int LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    @SerializedName("cover")
    public final ECUrlModel LJFF;

    @SerializedName("header_node")
    public final C0DKC LJI;

    @SerializedName("panels_node")
    public final C0DCO LJII;

    @SerializedName("shop_node")
    public final C340890DHw LJIIIIZZ;

    @SerializedName("button_node")
    public final C0DID LJIIIZ;

    @SerializedName("lynx_node")
    public final C325740Cj3 LJIIJ;

    @SerializedName("list_node")
    public final C0DIN LJIIJJI;

    @SerializedName("coupon_node")
    public final C0DK3 LJIIL;

    @SerializedName("search_node")
    public final C0DK2 LJIILIIL;

    @SerializedName("window_node")
    public final C0DI0 LJIILJJIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C0DIB LJIILL;

    @SerializedName("price_img")
    public final ECUrlModel LJIILLIIL;

    @SerializedName("big_img")
    public final ECUrlModel LJIIZILJ;

    @SerializedName("lynx_common_card")
    public final C0DI2 LJIJ;

    @SerializedName("show_frequency_control")
    public final C0DIC LJIJI;

    @SerializedName("click_frequency_control")
    public final C0DIC LJIJJ;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final C0DID LIZIZ() {
        return this.LJIIIZ;
    }

    public final C0DIC LIZJ() {
        return this.LJIJJ;
    }

    public final C0DK3 LIZLLL() {
        return this.LJIIL;
    }

    public final ECUrlModel LJ() {
        return this.LJFF;
    }

    public final C0DIB LJI() {
        return this.LJIILL;
    }

    public final C0DKC LJII() {
        return this.LJI;
    }

    public final C0DIN LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final C0DI2 LJIIIZ() {
        return this.LJIJ;
    }

    public final C325740Cj3 LJIIJ() {
        return this.LJIIJ;
    }

    public final C0DCO LJIIJJI() {
        return this.LJII;
    }

    public final int LJIIL() {
        return this.LIZJ;
    }

    public final String LJIILIIL() {
        return this.LJ;
    }

    public final C0DK2 LJIILJJIL() {
        return this.LJIILIIL;
    }

    public final C340890DHw LJIILL() {
        return this.LJIIIIZZ;
    }

    public final C0DIC LJIILLIIL() {
        return this.LJIJI;
    }

    public final int LJIIZILJ() {
        return this.LIZ;
    }

    public final C0DI0 LJIJ() {
        return this.LJIILJJIL;
    }

    public final String LJFF() {
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 6) {
                            if (i != 7) {
                                if (i != 20) {
                                    return "";
                                }
                                return "legou_guide";
                            }
                            return "big_sale";
                        }
                        return "new_channel";
                    }
                    return "coupon";
                }
                return "channel_card";
            }
            return "rank_card";
        }
        return "store_card";
    }

    public final void LJIJI(C0DIB c0dib) {
        this.LJIILL = c0dib;
    }

    public final void LJIJJ(int i) {
        this.LIZJ = i;
    }
}
