package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0BUZ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BUZ {
    public static final /* synthetic */ int LJJII = 0;

    @SerializedName("enabled")
    public boolean LIZ;

    @SerializedName("need_toast_after_enter_room")
    public boolean LIZIZ;

    @SerializedName("finish_channel_delay")
    public long LIZJ;

    @SerializedName("guide_panel_schema")
    public String LIZLLL;

    @SerializedName("guide_panel_url")
    public String LJ;

    @SerializedName("start_panel_schema")
    public String LJFF;

    @SerializedName("start_panel_url")
    public String LJI;

    @SerializedName("bystander_list_scheme")
    public String LJII;

    @SerializedName("bystander_list_url")
    public String LJIIIIZZ;

    @SerializedName("settting_title")
    public String LJIIIZ;

    @SerializedName("enter_room_toast")
    public String LJIIJ;

    @SerializedName("linker_page_title")
    public String LJIIJJI;

    @SerializedName("linker_page_left_btn_text")
    public String LJIIL;

    @SerializedName("linker_page_right_btn_text")
    public String LJIILIIL;

    @SerializedName("watcher_page_title")
    public String LJIILJJIL;

    @SerializedName("watcher_page_left_btn_text")
    public String LJIILL;

    @SerializedName("watcher_page_right_btn_text")
    public String LJIILLIIL;

    @SerializedName("reapply_double_check_title")
    public String LJIIZILJ;

    @SerializedName("reapply_double_check_cancel_button_text")
    public String LJIJ;

    @SerializedName("reapply_double_check_confirm_button_text")
    public String LJIJI;

    @SerializedName("anchor_finish_channel_double_check_title")
    public String LJIJJ;

    @SerializedName("anchor_finish_channel_double_check_msg")
    public String LJIJJLI;

    @SerializedName("linker_finish_channel_double_check_title")
    public String LJIL;

    @SerializedName("linker_finish_channel_double_check_msg")
    public String LJJ;

    @SerializedName("seat_ratio_config")
    public Map<String, Integer> LJJI;

    @SerializedName("disable_video")
    public boolean LJJIFFI;

    public C0BUZ() {
        this(true, true, 2000L, "", "", "", "", "", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false);
    }

    public C0BUZ(boolean z, boolean z2, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, Map<String, Integer> map, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = j;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = str9;
        this.LJIIL = str10;
        this.LJIILIIL = str11;
        this.LJIILJJIL = str12;
        this.LJIILL = str13;
        this.LJIILLIIL = str14;
        this.LJIIZILJ = str15;
        this.LJIJ = str16;
        this.LJIJI = str17;
        this.LJIJJ = str18;
        this.LJIJJLI = str19;
        this.LJIL = str20;
        this.LJJ = str21;
        this.LJJI = map;
        this.LJJIFFI = z3;
    }
}
