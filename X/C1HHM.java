package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1HHM, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHM {
    public static final Map<String, Integer> LJIILL = new LinkedHashMap();

    @SerializedName("button_pattern")
    public String LIZ;

    @SerializedName("button_type")
    public String LIZIZ;

    @SerializedName("frequency_key")
    public String LIZJ;

    @SerializedName("priority")
    public final float LIZLLL;

    @SerializedName("ui_config")
    public final C1HHN LJ;

    @SerializedName("status_config")
    public final List<C1HHN> LJFF;

    @SerializedName("config_left")
    public final C1HHN LJI;

    @SerializedName("config_right")
    public final C1HHN LJII;

    @SerializedName("button_interval")
    public final float LJIIIIZZ;

    @SerializedName("frequency_config")
    public final C1080730e7Y LJIIIZ;

    @SerializedName("scheme")
    public final String LJIIJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIJJI;

    @SerializedName("present_trigger")
    public final List<String> LJIIL;

    @SerializedName("lynx_for_click")
    public final Boolean LJIILIIL;

    @SerializedName("stay_visible_after_display")
    public final Boolean LJIILJJIL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final C1HHN LIZJ() {
        return this.LJI;
    }

    public final C1HHN LIZLLL() {
        return this.LJII;
    }

    public final C1080730e7Y LJ() {
        return this.LJIIIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final float LJI() {
        return this.LIZLLL;
    }

    public final C1HHN LJII(String str) {
        List<C1HHN> list;
        int iLJI;
        C1HHN c1hhn;
        C1HHN c1hhn2 = this.LJ;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (list = this.LJFF) != null && !list.isEmpty() && (iLJI = C0G0D.LJI((Integer) ((LinkedHashMap) LJIILL).get(str))) >= 0 && iLJI < list.size() && (c1hhn = list.get(iLJI)) != null) {
            if (c1hhn2 == null) {
                return c1hhn;
            }
            C1HHN c1hhnLIZ = C1HHN.LIZ(c1hhn2);
            if (c1hhn.LJIJ() != 0) {
                c1hhnLIZ.LJJIJL(c1hhn.LJIJ());
            }
            if (c1hhn.LJIIIIZZ() != 0) {
                c1hhnLIZ.LJJII(c1hhn.LJIIIIZZ());
            }
            String strLJIILLIIL = c1hhn.LJIILLIIL();
            if (strLJIILLIIL != null && !StringsKt__StringsKt.isBlank(strLJIILLIIL)) {
                c1hhnLIZ.LJJIJIIJIL(c1hhn.LJIILLIIL());
            }
            String strLJIIJ = c1hhn.LJIIJ();
            if (strLJIIJ != null && !StringsKt__StringsKt.isBlank(strLJIIJ)) {
                c1hhnLIZ.LJJIIJ(c1hhn.LJIIJ());
            }
            if (c1hhn.LJIILIIL() != null) {
                c1hhnLIZ.LJJIIZI(c1hhn.LJIILIIL());
            }
            if (c1hhn.LJIIJJI() != null) {
                c1hhnLIZ.LJJIIJZLJL(c1hhn.LJIIJJI());
            }
            if (c1hhn.LJIIL() != null) {
                c1hhnLIZ.LJJIIZ(c1hhn.LJIIL());
            }
            if (c1hhn.LJIIIZ()) {
                c1hhnLIZ.LJJIII(c1hhn.LJIIIZ());
            }
            String strLIZIZ = c1hhn.LIZIZ();
            if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
                c1hhnLIZ.LJIJI(c1hhn.LIZIZ());
            }
            if (c1hhn.LIZJ() != null) {
                c1hhnLIZ.LJIJJ(c1hhn.LIZJ());
            }
            if (c1hhn.LJIILJJIL() != 0) {
                c1hhnLIZ.LJJIJ(c1hhn.LJIILJJIL());
            }
            if (c1hhn.LJIILL() != 0) {
                c1hhnLIZ.LJJIJIIJI(c1hhn.LJIILL());
            }
            if (c1hhn.LJ() != 0) {
                c1hhnLIZ.LJIL(c1hhn.LJ());
            }
            String strLIZLLL = c1hhn.LIZLLL();
            if (strLIZLLL != null && !StringsKt__StringsKt.isBlank(strLIZLLL)) {
                c1hhnLIZ.LJIJJLI(c1hhn.LIZLLL());
            }
            String strLJIIZILJ = c1hhn.LJIIZILJ();
            if (strLJIIZILJ != null && !StringsKt__StringsKt.isBlank(strLJIIZILJ)) {
                c1hhnLIZ.LJJIJIL(c1hhn.LJIIZILJ());
            }
            String strLJII = c1hhn.LJII();
            if (strLJII != null && !StringsKt__StringsKt.isBlank(strLJII)) {
                c1hhnLIZ.LJJIFFI(c1hhn.LJII());
            }
            String strLJI = c1hhn.LJI();
            if (strLJI != null && !StringsKt__StringsKt.isBlank(strLJI)) {
                c1hhnLIZ.LJJI(c1hhn.LJI());
            }
            if (c1hhn.LJFF()) {
                c1hhnLIZ.LJJ(c1hhn.LJFF());
            }
            return c1hhnLIZ;
        }
        return c1hhn2;
    }
}
