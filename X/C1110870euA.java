package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0euA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110870euA extends C1110520etb {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LIZLLL = "";

    @SerializedName("guide_pic")
    public String LJ = "";

    @SerializedName("right_button_text")
    public String LJFF = "";

    @SerializedName("right_button_icon")
    public String LJI = "";

    @SerializedName("center_reward_number")
    public String LJII = "";

    @SerializedName("reward_type")
    public Integer LJIIIIZZ = 0;

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final Integer LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final void LJIIJ(String str) {
        this.LJII = str;
    }

    public final void LJIIJJI(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIL(String str) {
        this.LJ = str;
    }

    public final void LJIILIIL(Integer num) {
        this.LJIIIIZZ = num;
    }

    public final void LJIILJJIL(String str) {
        this.LJI = str;
    }

    public final void LJIILL(String str) {
        this.LJFF = str;
    }

    public final void LJIILLIIL(String str) {
        this.LIZJ = str;
    }
}
