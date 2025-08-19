package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ady, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271630Ady implements InterfaceC273890Ahc {
    public String LJII;
    public Integer LJIIIIZZ;
    public int LJIIL;
    public final String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public final String LJIIIZ = "";
    public final String LJIIJ = "";
    public final String LJIIJJI = "";
    public final String LJIILIIL = "";
    public final String LJIILJJIL = "";
    public final String LJIILL = "";
    public final String LJIILLIIL = "";
    public String LJIIZILJ = "";
    public final String LJIJ = "";
    public final String LJIJI = "";
    public final String LJIJJ = "";
    public final String LJIJJLI = "";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZJ() {
        HashMap map = new HashMap();
        if (this.LIZIZ.length() > 0) {
            map.put("enter_from_merge", this.LIZIZ);
        }
        if (this.LIZJ.length() > 0) {
            map.put("enter_method", this.LIZJ);
        }
        if (this.LIZLLL.length() > 0) {
            map.put("vs_rec_type", this.LIZLLL);
        }
        if (this.LJIIZILJ.length() > 0) {
            map.put("vs_boost_task_id", this.LJIIZILJ);
        }
        if (this.LJ.length() > 0) {
            map.put("vs_force_task_id", this.LJ);
        }
        if (this.LJI.length() > 0) {
            map.put("action_type", this.LJI);
        }
        if (!TextUtils.isEmpty(this.LJII)) {
            String str = this.LJII;
            Intrinsics.checkNotNull(str);
            map.put("video_id", str);
        }
        Integer num = this.LJIIIIZZ;
        if (num != null) {
            num.intValue();
            map.put("vs_is_watched_video", String.valueOf(this.LJIIIIZZ));
        }
        if (this.LJIIJ.length() > 0) {
            map.put("vs_draw_id", this.LJIIJ);
        }
        if (this.LJIIJJI.length() > 0) {
            map.put("vs_draw_last_episode_id", this.LJIIJJI);
        }
        if ("".length() > 0) {
            map.put("vs_draw_direction", "");
        }
        String str2 = "0";
        map.put("vs_is_auto_play", "0");
        map.put("is_from_next_episode_icon", "0");
        map.put("is_vs", ProfileManager.VERSION);
        if (this.LJFF.length() > 0) {
            map.put("push_type", this.LJFF);
        }
        if (this.LJIILIIL.length() > 0) {
            map.put("search_params", this.LJIILIIL);
        }
        if (ProfileManager.VERSION.equals(this.LJIILJJIL)) {
            map.put("carry_search_params", this.LJIILJJIL);
        }
        if (this.LJIILL.length() > 0) {
            map.put("is_from_pad", this.LJIILL);
        }
        if (this.LJIILLIIL.length() > 0) {
            map.put("format_center_position", this.LJIILLIIL);
        }
        map.put("live_video_types", String.valueOf(this.LJIIL));
        if (this.LIZ.length() > 0) {
            map.put("vs_app_theme", this.LIZ);
        }
        map.put("is_from_window_pay_page", "0");
        if (this.LJIJ.length() > 0) {
            map.put("sub_tab_type", this.LJIJ);
        }
        if (this.LJIJI.length() > 0) {
            map.put("is_pad_landscape", this.LJIJI);
        }
        String str3 = this.LJIJJ;
        if (str3 != null && str3.length() > 0) {
            String str4 = this.LJIJJ;
            Intrinsics.checkNotNull(str4);
            map.put("is_other_channel", str4);
        }
        String str5 = this.LJIJJLI;
        if (str5 != null && str5.length() > 0) {
            String str6 = this.LJIJJLI;
            Intrinsics.checkNotNull(str6);
            map.put("douplus_channel", str6);
        }
        if (this.LJIIIZ.length() > 0) {
            map.put("is_from_search_card_paysuc_page", this.LJIIIZ);
        }
        if (!Intrinsics.areEqual(this.LJIILL, ProfileManager.VERSION)) {
            if (C1621630sBy.LJI().getResources().getConfiguration().orientation == 2) {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_hor", str2);
        }
        return map;
    }
}
