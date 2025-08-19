package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141870fiA {

    @SerializedName("is_pop")
    public final boolean LIZ;

    @SerializedName("amount")
    public final int LIZIZ;

    @SerializedName("amount_type")
    public final String LIZJ;

    @SerializedName("is_hide_highest_tag")
    public final Boolean LIZLLL;

    @SerializedName("task_status")
    public final int LJ;

    @SerializedName("confirm_url")
    public final String LJFF;

    @SerializedName("style")
    public final int LJI;

    @SerializedName("flash_sale_type")
    public final int LJII;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LJIIIIZZ;

    @SerializedName("new_style_inner")
    public final int LJIIIZ;

    @SerializedName("jup_login")
    public final boolean LJIIJ;

    @SerializedName("is_from_jsb")
    public boolean LJIIJJI;

    @SerializedName("redpack_top_text")
    public final String LJIIL;

    @SerializedName("redpack_main_text")
    public final String LJIILIIL;

    @SerializedName("mention_user_name")
    public final String LJIILJJIL;

    @SerializedName("earn_more_text")
    public final String LJIILL;

    @SerializedName("ecommerce_info")
    public final C1142210fii LJIILLIIL;

    @SerializedName("flash_sale_image_url")
    public final String LJIIZILJ;

    @SerializedName("flash_sale_goods_name")
    public final String LJIJ;

    @SerializedName("amount_tips")
    public final String LJIJI;

    @SerializedName("amount_type_text")
    public final String LJIJJ;

    @SerializedName("earn_more_url")
    public final String LJIJJLI;

    @SerializedName("tips")
    public final String LJIL;

    @SerializedName("bubble_info")
    public final C1132340fSn LJJ;

    @SerializedName("pendant")
    public C1132990fTq LJJI;

    @SerializedName("is_inactive_red_pack")
    public final boolean LJJIFFI;

    @SerializedName("need_close_animation")
    public final boolean LJJII;

    @SerializedName("login_page_info")
    public final C965110b74 LJJIII;

    @SerializedName("open_page_style")
    public final int LJJIIJ;

    @SerializedName("task_page_vibrator")
    public final C964490b64 LJJIIJZLJL;

    @SerializedName("unlogin_newbie_opt")
    public final C363801Mr LJJIIZ;

    @SerializedName("countdown_second")
    public final Integer LJJIIZI;

    @SerializedName("open_popup_info")
    public final C1120900fAL LJJIJ;

    @SerializedName("red_packet_for_login")
    public final C1137910fbm LJJIJIIJI;

    @SerializedName("pop_refuse_reason")
    public final String LJJIJIIJIL;

    @SerializedName("jump_by_done_redpack")
    public final Boolean LJJIJIL;
    public String LJJIJL;

    public final void LJJIIZI() {
        this.LJIIJJI = true;
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJIJJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LJJIIZI;
    }

    public final String LJFF() {
        return this.LJIILL;
    }

    public final String LJI() {
        return this.LJIJ;
    }

    public final String LJII() {
        return this.LJIIZILJ;
    }

    public final C1142210fii LJIIIIZZ() {
        return this.LJIILLIIL;
    }

    public final Boolean LJIIIZ() {
        return this.LJJIJIL;
    }

    public final Map<String, String> LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final C965110b74 LJIIJJI() {
        return this.LJJIII;
    }

    public final String LJIIL() {
        return this.LJIILIIL;
    }

    public final String LJIILIIL() {
        return this.LJIILJJIL;
    }

    public final boolean LJIILJJIL() {
        return this.LJJII;
    }

    public final int LJIILL() {
        return this.LJIIIZ;
    }

    public final C1120900fAL LJIILLIIL() {
        return this.LJJIJ;
    }

    public final C1132990fTq LJIIZILJ() {
        return this.LJJI;
    }

    public final C1132340fSn LJIJ() {
        return this.LJJ;
    }

    public final String LJIJI() {
        return this.LJJIJIIJIL;
    }

    public final C1137910fbm LJIJJ() {
        return this.LJJIJIIJI;
    }

    public final int LJIJJLI() {
        return this.LJI;
    }

    public final C964490b64 LJIL() {
        return this.LJJIIJZLJL;
    }

    public final int LJJ() {
        return this.LJ;
    }

    public final String LJJI() {
        return this.LJIL;
    }

    public final String LJJIFFI() {
        return this.LJIIL;
    }

    public final int LJJII() {
        return this.LJII;
    }

    public final C363801Mr LJJIII() {
        return this.LJJIIZ;
    }

    public final boolean LJJIIJ() {
        return this.LJIIJJI;
    }

    public final Boolean LJJIIJZLJL() {
        return this.LIZLLL;
    }

    public final boolean LJJIIZ() {
        return this.LIZ;
    }

    public C1141870fiA() {
        this(true, 3200, "", Boolean.FALSE, 0, "", 0, 0, null, 0, false, false, "", "", "", "", null, null, null, null, null, "", null, null, null, false, false, null, 0, null, null, 0, null, null, null, Boolean.FALSE);
    }

    public final void LJJIJ(Map<String, String> map) {
        this.LJIIIIZZ = map;
    }

    public C1141870fiA(boolean z, int i, String str, Boolean bool, int i2, String confirmUrl, int i3, int i4, Map<String, String> map, int i5, boolean z2, boolean z3, String str2, String str3, String str4, String str5, C1142210fii c1142210fii, String str6, String str7, String str8, String str9, String str10, String str11, C1132340fSn c1132340fSn, C1132990fTq c1132990fTq, boolean z4, boolean z5, C965110b74 c965110b74, int i6, C964490b64 c964490b64, C363801Mr c363801Mr, Integer num, C1120900fAL c1120900fAL, C1137910fbm c1137910fbm, String str12, Boolean bool2) {
        Intrinsics.checkNotNullParameter(confirmUrl, "confirmUrl");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = bool;
        this.LJ = i2;
        this.LJFF = confirmUrl;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = map;
        this.LJIIIZ = i5;
        this.LJIIJ = z2;
        this.LJIIJJI = z3;
        this.LJIIL = str2;
        this.LJIILIIL = str3;
        this.LJIILJJIL = str4;
        this.LJIILL = str5;
        this.LJIILLIIL = c1142210fii;
        this.LJIIZILJ = str6;
        this.LJIJ = str7;
        this.LJIJI = str8;
        this.LJIJJ = str9;
        this.LJIJJLI = str10;
        this.LJIL = str11;
        this.LJJ = c1132340fSn;
        this.LJJI = c1132990fTq;
        this.LJJIFFI = z4;
        this.LJJII = z5;
        this.LJJIII = c965110b74;
        this.LJJIIJ = i6;
        this.LJJIIJZLJL = c964490b64;
        this.LJJIIZ = c363801Mr;
        this.LJJIIZI = num;
        this.LJJIJ = c1120900fAL;
        this.LJJIJIIJI = c1137910fbm;
        this.LJJIJIIJIL = str12;
        this.LJJIJIL = bool2;
    }
}
