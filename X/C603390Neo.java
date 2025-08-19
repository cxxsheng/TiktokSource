package X;

import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Neo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603390Neo {

    @SerializedName("tab_id")
    public Integer LIZ;

    @SerializedName("style_config")
    public C601560Nbr LIZIZ;

    @SerializedName("split_state_style_config")
    public C601560Nbr LIZJ;

    @SerializedName("dynamic_config")
    public C603310Neg LIZLLL;

    @SerializedName("biz_config")
    public C604030Nfq LJ;

    @SerializedName("sub_tabs")
    public List<C603390Neo> LJFF;

    @SerializedName("navbar_config")
    public C603740NfN LJI;

    @SerializedName("top_tabbar_style")
    public C603590Nf8 LJII;

    @SerializedName("bottom_tabbar_style")
    public C603590Nf8 LJIIIIZZ;

    @SerializedName("log_extra")
    public Map<String, String> LJIIIZ;

    @SerializedName("unactivated")
    public Boolean LJIIJ;

    @SerializedName("biz_extra_info")
    public String LJIIJJI;

    @SerializedName("tab_raw_data")
    public String LJIIL;

    @SerializedName("split_style_config")
    public C604010Nfo LJIILIIL;

    @SerializedName("status_bar_color")
    public String LJIILJJIL;

    @SerializedName("custom_bg_color")
    public String LJIILL;
    public transient C603390Neo LJIILLIIL;
    public transient Pair<Integer, Integer> LJIIZILJ = new Pair<>(0, null);
    public transient Integer LJIJ;
    public transient String LJIJI;
    public transient boolean LJIJJ;
    public transient String LJIJJLI;
    public transient C598220NRp LJIL;

    public final C604030Nfq LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJIIJJI;
    }

    public final C603590Nf8 LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJIILL;
    }

    public final C603310Neg LJFF() {
        return this.LIZLLL;
    }

    public final Map<String, String> LJII() {
        return this.LJIIIZ;
    }

    public final C603740NfN LJIIIIZZ() {
        return this.LJI;
    }

    public final C601560Nbr LJIIIZ() {
        return this.LIZJ;
    }

    public final C604010Nfo LJIIJ() {
        return this.LJIILIIL;
    }

    public final String LJIIJJI() {
        return this.LJIILJJIL;
    }

    public final List<C603390Neo> LJIIL() {
        return this.LJFF;
    }

    public final Integer LJIILIIL() {
        return this.LIZ;
    }

    public final C601560Nbr LJIILJJIL() {
        return this.LIZIZ;
    }

    public final C603590Nf8 LJIILL() {
        return this.LJII;
    }

    public final Boolean LJIIZILJ() {
        return this.LJIIJ;
    }

    public final boolean LJI() {
        boolean z;
        List<C603390Neo> list = this.LJFF;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final C603390Neo LIZLLL() {
        int iIntValue;
        List<C603390Neo> list = this.LJFF;
        if (list != null) {
            Integer num = this.LJIJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            return (C603390Neo) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue);
        }
        return null;
    }

    public final boolean LJIILLIIL() {
        Integer num = this.LIZ;
        int type = TabEnum.LIVE_TAB.getType();
        if (num != null && num.intValue() == type) {
            return true;
        }
        return false;
    }

    public final void LJIJ(C603590Nf8 c603590Nf8) {
        this.LJIIIIZZ = c603590Nf8;
    }

    public final void LJIJI(C603310Neg c603310Neg) {
        this.LIZLLL = c603310Neg;
    }

    public final void LJIJJ(C603740NfN c603740NfN) {
        this.LJI = c603740NfN;
    }

    public final void LJIJJLI(C604010Nfo c604010Nfo) {
        this.LJIILIIL = c604010Nfo;
    }

    public final void LJIL(Integer num) {
        this.LIZ = num;
    }

    public final void LJJ(C603590Nf8 c603590Nf8) {
        this.LJII = c603590Nf8;
    }
}
