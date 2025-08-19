package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.12Dm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19761912Dm {

    @SerializedName("is_reward_inexact")
    public boolean LIZ;

    @SerializedName("reward")
    public List<C964130b5U> LIZIZ;

    @SerializedName("display_icon")
    public boolean LIZJ;

    @SerializedName("icon_type")
    public Integer LIZLLL;

    @SerializedName("close_icon_url")
    public String LJ;

    @SerializedName("unfinished_template")
    public String LJFF;

    @SerializedName("not_first_unfinished_template")
    public String LJI;

    @SerializedName("finished_template")
    public String LJII;

    @SerializedName("modal_title_template")
    public String LJIIIIZZ;

    @SerializedName("not_first_modal_title_template")
    public String LJIIIZ;

    @SerializedName("modal_icon_url")
    public String LJIIJ;

    @SerializedName("display_modal_close")
    public Boolean LJIIJJI;

    @SerializedName("modal_tip_template")
    public String LJIIL;

    @SerializedName("modal_confirm_button")
    public String LJIILIIL;

    @SerializedName("modal_confirm_button_bubble")
    public String LJIILJJIL;

    @SerializedName("modal_auxiliary_button")
    public String LJIILL;

    @SerializedName("modal_cancel_button")
    public String LJIILLIIL;

    @SerializedName("modal_extra_config")
    public String LJIIZILJ;

    public final String LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final List<C964130b5U> LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public C19761912Dm() {
        this(false, null, true, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJFF(String str) {
        this.LJ = str;
    }

    public final void LJI(boolean z) {
        this.LIZJ = z;
    }

    public final void LJII(String str) {
        this.LJII = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LJIILLIIL = str;
    }

    public final void LJIIIZ(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIIJ(String str) {
        this.LJIIZILJ = str;
    }

    public final void LJIIJJI(String str) {
        this.LJIIJ = str;
    }

    public final void LJIIL(String str) {
        this.LJIIL = str;
    }

    public final void LJIILIIL(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIILJJIL(List<C964130b5U> list) {
        this.LIZIZ = list;
    }

    public final void LJIILL(String str) {
        this.LJFF = str;
    }

    public C19761912Dm(boolean z, List<C964130b5U> list, boolean z2, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8, String str9, String str10, String str11, String str12, String str13) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
        this.LIZLLL = num;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
        this.LJIIJJI = bool;
        this.LJIIL = str8;
        this.LJIILIIL = str9;
        this.LJIILJJIL = str10;
        this.LJIILL = str11;
        this.LJIILLIIL = str12;
        this.LJIIZILJ = str13;
    }
}
