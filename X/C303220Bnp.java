package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Bnp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303220Bnp {

    @SerializedName("gap_day")
    public int LIZ = 1;

    @SerializedName("notice_popup_main_text")
    public String LIZIZ = "风险提示";

    @SerializedName("notice_popup_sub_text")
    public String LIZJ = "该功能仅主播可使用，不会扣费，任何自称抖音客服来电，让您关闭或者注销功能、下载软件、共享屏幕，都是诈骗!";

    @SerializedName("notice_popup_button_text")
    public String LIZLLL = "我知道了";

    @SerializedName("setting_panel_entrance_text")
    public String LJ = "直播间收入功能";

    @SerializedName("gift_sub_title")
    public String LJFF = "关闭或者开启后，仅影响主播本场直播收礼";

    @SerializedName("fans_sub_title")
    public String LJI = "关闭或者开启后，仅影响观众在本场直播加入粉丝团";

    @SerializedName("red_envelope_sub_title")
    public String LJII = "关闭或者开启后，仅影响观众在本场直播发放红包";

    @SerializedName("vip_sub_title")
    public String LJIIIIZZ = "关闭或开启后，会员所有购买页面均受影响";

    @SerializedName("color_ranges")
    public List<? extends List<Integer>> LJIIIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{17, 23}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{28, 52})});

    @SerializedName("bold_ranges")
    public List<? extends List<Integer>> LJIIJ;

    public final List<List<Integer>> LIZ() {
        return this.LJIIJ;
    }

    public final List<List<Integer>> LIZIZ() {
        return this.LJIIIZ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LJII;
    }

    public final String LJIIIZ() {
        return this.LJ;
    }

    public final String LJIIJ() {
        return this.LJIIIIZZ;
    }
}
