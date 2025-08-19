package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1Hwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378411Hwq {
    public Map<String, Object> LIZ = new HashMap();

    public final void LIZ(C2378241HwZ c2378241HwZ, C2378391Hwo c2378391Hwo) {
        if (PlayerSettingCenter.getDisableUnnecessaryEvent()) {
            return;
        }
        HashMap map = new HashMap();
        C0IQL.LJII(c2378391Hwo.LIZIZ, "setds_t", map);
        C0IQL.LJII(c2378391Hwo.LJLJLJ, "surface_set_time", map);
        C0IQL.LJII(c2378391Hwo.LIZJ, "ps_t", map);
        C0IQL.LJII(c2378391Hwo.LJJ, "pt", map);
        C0IQL.LJII(c2378391Hwo.LJJI, "at", map);
        C0IQL.LJII(c2378391Hwo.LJJIFFI, "prepare_start_time", map);
        C0IQL.LJII(c2378391Hwo.LJFF, "formater_create_t", map);
        C0IQL.LJII(c2378391Hwo.LJIIIIZZ, "demuxer_begin_t", map);
        C0IQL.LJII(c2378391Hwo.LJJLIIIJLJLI, "tran_ct", map);
        C0IQL.LJII(c2378391Hwo.LJJLJ, "a_tran_ct", map);
        C0IQL.LJII(c2378391Hwo.LJJLIIJ, "tran_ft", map);
        C0IQL.LJII(c2378391Hwo.LJJLJLI, "a_tran_ft", map);
        C0IQL.LJII(c2378391Hwo.LJI, "avformat_open_t", map);
        C0IQL.LJII(c2378391Hwo.LJII, "demuxer_create_t", map);
        C0IQL.LJII(c2378391Hwo.LJIIIZ, "dec_create_t", map);
        C0IQL.LJII(c2378391Hwo.LJIIJ, "outlet_create_t", map);
        C0IQL.LJII(c2378391Hwo.LJJII, "prepare_end_time", map);
        C0IQL.LJII(c2378391Hwo.LLJJIJI, "dns_start_t", map);
        C0IQL.LJII(c2378391Hwo.LJ, "a_dns_start_t", map);
        C0IQL.LJII(c2378391Hwo.LLJJIJIIJIL, "dns_end_t", map);
        C0IQL.LJII(c2378391Hwo.LJJLIL, "a_dns_t", map);
        C0IQL.LJII(c2378391Hwo.LJIILJJIL, "v_dec_start_t", map);
        C0IQL.LJII(c2378391Hwo.LJIILIIL, "a_dec_start_t", map);
        C0IQL.LJII(c2378391Hwo.LJIILLIIL, "v_dec_opened_t", map);
        C0IQL.LJII(c2378391Hwo.LJIILL, "a_dec_opened_t", map);
        C0IQL.LJII(c2378391Hwo.LJLJJI, "video_device_start_t", map);
        C0IQL.LJII(c2378391Hwo.LJLJJL, "video_device_opened_t", map);
        C0IQL.LJII(c2378391Hwo.LJLJJLL, "audio_device_start_t", map);
        C0IQL.LJII(c2378391Hwo.LJLJL, "audio_device_opened_t", map);
        C0IQL.LJII(c2378391Hwo.LJJLL, "re_f_videoframet", map);
        C0IQL.LJII(c2378391Hwo.LJJZ, "re_f_audioframet", map);
        C0IQL.LJII(c2378391Hwo.LJJZZI, "de_f_videoframet", map);
        C0IQL.LJII(c2378391Hwo.LJJZZIII, "de_f_audioframet", map);
        C0IQL.LJII(c2378391Hwo.LJIIJJI, "v_render_f_t", map);
        C0IQL.LJII(c2378391Hwo.LJIIL, "a_render_f_t", map);
        ((HashMap) this.LIZ).put("req_phase", Integer.valueOf(c2378391Hwo.LLJJJJ));
        ((HashMap) this.LIZ).put("req_phase_cost", map);
        ((HashMap) this.LIZ).put("hw", Integer.valueOf(c2378241HwZ.LJJIII));
        ((HashMap) this.LIZ).put("hw_user", Integer.valueOf(c2378241HwZ.LJJIIJ));
    }
}
