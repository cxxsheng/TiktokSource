package X;

import O.O;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Hwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378261Hwb {
    public C2378241HwZ LIZ;
    public final C2378301Hwf LIZIZ;
    public long LJ;
    public ArrayList<String> LJFF = new ArrayList<>();
    public long LJI = -2147483648L;
    public int LJII = 0;
    public HashMap LIZJ = new HashMap();
    public C2378271Hwc LIZLLL = new C2378271Hwc();

    public final long LIZ() {
        if (this.LIZLLL.LJFF > 0) {
            return 0L;
        }
        synchronized (this.LIZJ) {
            if (this.LIZJ.containsKey("block_net")) {
                return ((Long) this.LIZJ.get("block_net")).longValue();
            }
            return -1L;
        }
    }

    public final void LIZIZ(String str) {
        InterfaceC2378251Hwa interfaceC2378251Hwa;
        C2378271Hwc c2378271Hwc = this.LIZLLL;
        if (c2378271Hwc.LJFF > 0 && !c2378271Hwc.LIZ.isEmpty()) {
            this.LIZLLL.LJI = System.currentTimeMillis();
            TTVideoEngineLog.d("VideoEventOneEvent", "movieStallEnd");
            C2378271Hwc c2378271Hwc2 = this.LIZLLL;
            long j = c2378271Hwc2.LJI - c2378271Hwc2.LJFF;
            c2378271Hwc2.LIZIZ = j;
            if (j > 0) {
                this.LJ += j;
            }
            c2378271Hwc2.LIZJ = str;
            C2378301Hwf c2378301Hwf = this.LIZIZ;
            if (c2378301Hwf != null) {
                c2378271Hwc2.LJII = c2378301Hwf.LIZIZ();
            }
            C2378271Hwc c2378271Hwc3 = this.LIZLLL;
            if (c2378271Hwc3.LJII == 0) {
                c2378271Hwc3.LJII = c2378271Hwc3.LJFF;
            }
            C2378241HwZ c2378241HwZ = this.LIZ;
            if (c2378241HwZ != null && (interfaceC2378251Hwa = c2378241HwZ.LIZ) != null) {
                c2378271Hwc3.LJJIIZI = c2378241HwZ.LJJJ;
                c2378271Hwc3.LJJIJIIJI = c2378241HwZ.LJJJI;
                c2378271Hwc3.LJJIJL = c2378241HwZ.LJJJLL;
                Map<String, Long> mapLJFF = interfaceC2378251Hwa.LJFF();
                if (mapLJFF != null) {
                    this.LIZLLL.LJIIL = TTHelper.LJJI(mapLJFF.get("vlen"));
                    this.LIZLLL.LJIILIIL = TTHelper.LJJI(mapLJFF.get("alen"));
                    this.LIZLLL.LJIIZILJ = TTHelper.LJJI(mapLJFF.get("vDecLen"));
                    this.LIZLLL.LJIJJLI = TTHelper.LJJI(mapLJFF.get("vBaseLen"));
                    this.LIZLLL.LJIJI = TTHelper.LJJI(mapLJFF.get("aDecLen"));
                    this.LIZLLL.LJJ = TTHelper.LJJI(mapLJFF.get("aBaseLen"));
                    this.LIZLLL.LJJIIJZLJL = TTHelper.LJJI(mapLJFF.get("avGap"));
                }
            }
            HashMap map = new HashMap();
            map.put("p", Integer.valueOf(this.LIZLLL.LJIIIIZZ));
            map.put("t", Long.valueOf(this.LIZLLL.LJI));
            map.put("c", Long.valueOf(this.LIZLLL.LIZIZ));
            this.LJFF.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
            this.LIZ.LJIILJJIL();
            TTVideoEngineLog.i("VideoEventOneEvent", "report async");
            if (!PlayerSettingCenter.getCloseOneEventReport()) {
                final C2378241HwZ c2378241HwZ2 = this.LIZ;
                final C2378271Hwc c2378271Hwc4 = this.LIZLLL;
                C1C7B.LIZ(new Runnable(this, c2378241HwZ2, c2378271Hwc4) { // from class: X.1Hwi
                    public CallbackRunnable _d_p;
                    public final C2378261Hwb a;
                    public final TransmitHandler b;
                    public final C2378241HwZ c;
                    public final C2378271Hwc d;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        final boolean z;
                        Object map2;
                        long j2;
                        long j3;
                        final JSONObject jSONObject;
                        Object obj;
                        C2378261Hwb c2378261Hwb = this.a;
                        if (c2378261Hwb == null) {
                            return;
                        }
                        C2378241HwZ c2378241HwZ3 = this.c;
                        if (c2378241HwZ3 != null && c2378241HwZ3.LJJZZIII) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C2378271Hwc c2378271Hwc5 = this.d;
                        if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                            map2 = new JSONObject();
                        } else {
                            map2 = new HashMap();
                        }
                        if (c2378241HwZ3 != null) {
                            C0IQL.LJIIIZ(map2, "player_sessionid", c2378241HwZ3.LJIILL);
                            String str2 = c2378241HwZ3.LJIJ;
                            if (str2 != null && !str2.isEmpty()) {
                                C0IQL.LJIIIZ(map2, "cdn_url", c2378241HwZ3.LJIJ);
                            } else {
                                C0IQL.LJIIIZ(map2, "cdn_url", c2378241HwZ3.LJIILLIIL);
                            }
                            String str3 = c2378241HwZ3.LJIJI;
                            if (str3 != null && !str3.isEmpty()) {
                                C0IQL.LJIIIZ(map2, "cdn_ip", c2378241HwZ3.LJIJI);
                            } else {
                                C0IQL.LJIIIZ(map2, "cdn_ip", c2378241HwZ3.LJIIZILJ);
                            }
                            C0IQL.LJIIIZ(map2, "resolution", c2378241HwZ3.LJJJ);
                            C0IQL.LJIIIZ(map2, "source_type", c2378241HwZ3.LJJII);
                            C0IQL.LJIIIZ(map2, "v", c2378241HwZ3.LJJI);
                            C0IQL.LJIIIZ(map2, "pv", c2378241HwZ3.LJ);
                            C0IQL.LJIIIZ(map2, "pc", c2378241HwZ3.LJFF);
                            C0IQL.LJIIIZ(map2, "sv", c2378241HwZ3.LJI);
                            C0IQL.LJIIIZ(map2, "sdk_version", c2378241HwZ3.LJIIIIZZ);
                            C0IQL.LJIIIZ(map2, "vtype", c2378241HwZ3.LJJIJLIJ);
                            C0IQL.LJIIIZ(map2, "tag", c2378241HwZ3.LJJJIL);
                            C0IQL.LJIIIZ(map2, "subtag", c2378241HwZ3.LJJJJ);
                            C0IQL.LJ(Integer.MIN_VALUE, map2, "p2p_cdn_type");
                            C0IQL.LJIIIZ(map2, "codec", c2378241HwZ3.LJJIJ);
                            C0IQL.LJ(c2378241HwZ3.LJJIJIL, map2, "video_codec_nameid");
                            C0IQL.LJ(c2378241HwZ3.LJJIJIIJIL, map2, "audio_codec_nameid");
                            C0IQL.LJ(c2378241HwZ3.LJJIJL, map2, "format_type");
                            C0IQL.LJ(c2378241HwZ3.LJJJJI, map2, "drm_type");
                            C0IQL.LJIIIIZZ(map2, "play_speed", c2378241HwZ3.LJJJJJ);
                            C0IQL.LJIIIZ(map2, "net_type", c2378241HwZ3.LJJJJLL);
                            C0IQL.LJIIIZ(map2, "mdl_version", c2378241HwZ3.LJJJJZI);
                            C0IQL.LJ(c2378241HwZ3.LJJZZI, map2, "enable_mdl");
                            C0IQL.LJ(c2378241HwZ3.LJJIII, map2, "video_hw");
                            C0IQL.LJ(c2378241HwZ3.LJJIIJ, map2, "user_hw");
                            C0IQL.LJ(Integer.MIN_VALUE, map2, "reuse_socket");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJJIZ, map2, "cur_task_num");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJL, map2, "mdl_conc_count");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJJ, map2, "mdl_dns_t");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJJJLIIL, map2, "mdl_downloading");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJJJJZ, map2, "mdl_last_read_time");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJJJJLL, map2, "mdl_cdn_type");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJJJJJ, map2, "mdl_mem_buffer_len");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJJJJJL, map2, "mdl_disk_buffer_len");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJJJJL, map2, "mdl_send_offset");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJJJJLI, map2, "mdl_last_req_offset");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LIZLLL, map2, "cache_type");
                            C0IQL.LJIIIZ(map2, "cur_ip", c2378241HwZ3.LJJLIIIJILLIZJL.LJ);
                            C0IQL.LJIIIZ(map2, "cur_host", c2378241HwZ3.LJJLIIIJILLIZJL.LJFF);
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJII, map2, "reply_size");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJIIL, map2, "mdl_ec");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJIILIIL, map2, "mdl_speed");
                            C0IQL.LJIIIZ(map2, "mdl_file_key", c2378241HwZ3.LJJLIIIJILLIZJL.LJIILJJIL);
                            C0IQL.LJIIIZ(map2, "mdl_re_url", c2378241HwZ3.LJJLIIIJILLIZJL.LJIIZILJ);
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJJIIZI, map2, "mdl_tbs");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJJIJ, map2, "mdl_lbs");
                            C0IQL.LJIIIZ(map2, "mdl_response_cache", c2378241HwZ3.LJJLIIIJILLIZJL.LJJJJ);
                            C0IQL.LJIIIZ(map2, "mdl_response_cinfo", c2378241HwZ3.LJJLIIIJILLIZJL.LJJJJI);
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LIZLLL, map2, "a_cache_type");
                            C0IQL.LJIIIZ(map2, "a_cur_ip", c2378241HwZ3.LJJLIIIJJI.LJ);
                            C0IQL.LJIIIZ(map2, "a_cur_host", c2378241HwZ3.LJJLIIIJJI.LJFF);
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJIILIIL, map2, "a_mdl_speed");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJJIIZI, map2, "a_mdl_tbs");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJJIJ, map2, "a_mdl_lbs");
                            C0IQL.LJIIIZ(map2, "a_mdl_response_cache", c2378241HwZ3.LJJLIIIJJI.LJJJJ);
                            C0IQL.LJIIIZ(map2, "a_mdl_response_cinfo", c2378241HwZ3.LJJLIIIJJI.LJJJJI);
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJJJJJ, map2, "a_mdl_mem_buffer_len");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJJJJJL, map2, "a_mdl_disk_buffer_len");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJJJJL, map2, "a_mdl_send_offset");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJJJJLI, map2, "a_mdl_last_req_offset");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJJJJLL, map2, "a_mdl_cdn_type");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJJJJZ, map2, "a_mdl_last_read_time");
                            C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJJJLIIL, map2, "a_mdl_downloading");
                            C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJJ, map2, "a_mdl_dns_t");
                            if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                                C0IQL.LJIIIZ(map2, "mdl_last_ip_list", c2378241HwZ3.LJJLIIIJILLIZJL.LJJJJZI);
                                C0IQL.LJIIIZ(map2, "a_mdl_last_ip_list", c2378241HwZ3.LJJLIIIJJI.LJJJJZI);
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LIZ, map2, "a_cur_req_pos");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LIZIZ, map2, "a_cur_end_pos");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LIZJ, map2, "a_cur_cache_pos");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJII, map2, "a_reply_size");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJIIIIZZ, map2, "a_down_pos");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJIIIZ, map2, "a_player_wait_time");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJIIJ, map2, "a_player_wait_num");
                                C0IQL.LJIIIZ(map2, "a_mdl_file_key", c2378241HwZ3.LJJLIIIJJI.LJIILJJIL);
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJIILL, map2, "a_mdl_is_socrf");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJJJIL, map2, "a_mdl_req_num");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJIILLIIL, map2, "a_mdl_url_index");
                                C0IQL.LJIIIZ(map2, "a_mdl_re_url", c2378241HwZ3.LJJLIIIJJI.LJIIZILJ);
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJIJ, map2, "a_mdl_cur_source");
                                C0IQL.LJIIIZ(map2, "a_mdl_extra_info", c2378241HwZ3.LJJLIIIJJI.LJIJI);
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJJI.LJJIIJZLJL, map2, "a_mdl_fs");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJIIL, map2, "a_mdl_ec");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJIIJJI, map2, "a_mdl_stage");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJJI.LJJIIZ, map2, "a_mdl_p2p_sp");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LIZ, map2, "cur_req_pos");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LIZIZ, map2, "cur_end_pos");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LIZJ, map2, "cur_cache_pos");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJIIIIZZ, map2, "down_pos");
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJIIIZ, map2, "player_wait_time");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJIIJ, map2, "player_wait_num");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJIILL, map2, "mdl_is_socrf");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJIIJJI, map2, "mdl_stage");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJJJIL, map2, "mdl_req_num");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJIILLIIL, map2, "mdl_url_index");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJIJ, map2, "mdl_cur_source");
                                C0IQL.LJIIIZ(map2, "mdl_extra_info", c2378241HwZ3.LJJLIIIJILLIZJL.LJIJI);
                                C0IQL.LJI(c2378241HwZ3.LJJLIIIJILLIZJL.LJJIIJZLJL, map2, "mdl_fs");
                                C0IQL.LJ(c2378241HwZ3.LJJLIIIJILLIZJL.LJJIIZ, map2, "mdl_p2p_sp");
                            }
                        }
                        C0IQL.LJIIIZ(map2, "event_type", c2378271Hwc5.LIZ);
                        C0IQL.LJI(c2378271Hwc5.LIZIZ, map2, "cost_time");
                        C0IQL.LJIIIZ(map2, "end_type", c2378271Hwc5.LIZJ);
                        C0IQL.LJ(c2378271Hwc5.LJIILL, map2, "index");
                        long j4 = c2378261Hwb.LJI;
                        long j5 = -1;
                        if (j4 > 0) {
                            j2 = c2378271Hwc5.LJFF - j4;
                        } else {
                            j2 = -1;
                        }
                        C0IQL.LJI(j2, map2, "first_frame_interval");
                        long j6 = c2378271Hwc5.LJII;
                        if (j6 > 0) {
                            j3 = c2378271Hwc5.LJFF - j6;
                        } else {
                            j3 = -1;
                        }
                        C0IQL.LJI(j3, map2, "last_seek_interval");
                        if (c2378261Hwb.LIZJ.containsKey(c2378271Hwc5.LIZ) && (obj = c2378261Hwb.LIZJ.get(c2378271Hwc5.LIZ)) != null) {
                            long jLongValue = ((Long) obj).longValue();
                            if (jLongValue > 0) {
                                j5 = c2378271Hwc5.LJFF - jLongValue;
                            }
                        }
                        C0IQL.LJI(j5, map2, "last_event_interval");
                        C0IQL.LJ(-1, map2, "last_switch_interval");
                        C0IQL.LJ(c2378271Hwc5.LJIIIIZZ, map2, "video_pos");
                        C0IQL.LJ(c2378271Hwc5.LJIIIZ, map2, "retry_count");
                        C0IQL.LJI(c2378271Hwc5.LJIILJJIL, map2, "read_count_mdl");
                        C0IQL.LJI(c2378271Hwc5.LJIIJJI, map2, "audio_len_before");
                        C0IQL.LJI(c2378271Hwc5.LJIIJ, map2, "video_len_before");
                        C0IQL.LJI(c2378271Hwc5.LJIILIIL, map2, "audio_len_after");
                        C0IQL.LJI(c2378271Hwc5.LJIIL, map2, "video_len_after");
                        C0IQL.LJI(c2378271Hwc5.LJIILLIIL, map2, "vlen_dec_before");
                        C0IQL.LJI(c2378271Hwc5.LJIJJ, map2, "vlen_base_before");
                        C0IQL.LJI(c2378271Hwc5.LJIJ, map2, "alen_dec_before");
                        C0IQL.LJI(c2378271Hwc5.LJIL, map2, "alen_base_before");
                        C0IQL.LJI(c2378271Hwc5.LJIIZILJ, map2, "vlen_dec_after");
                        C0IQL.LJI(c2378271Hwc5.LJIJJLI, map2, "vlen_base_after");
                        C0IQL.LJI(c2378271Hwc5.LJIJI, map2, "alen_dec_after");
                        C0IQL.LJI(c2378271Hwc5.LJJ, map2, "alen_base_after");
                        C0IQL.LJI(c2378271Hwc5.LJJI, map2, "vlen_only_before");
                        C0IQL.LJI(c2378271Hwc5.LJJIFFI, map2, "alen_only_before");
                        C0IQL.LJI(c2378271Hwc5.LJJII, map2, "player_req_offset");
                        C0IQL.LJI(c2378271Hwc5.LJJIII, map2, "a_player_req_offset");
                        C0IQL.LJI(c2378271Hwc5.LJJIIJ, map2, "player_read_state");
                        C0IQL.LJI(c2378271Hwc5.LJJIIJZLJL, map2, "av_gap");
                        C0IQL.LJ(c2378271Hwc5.LJ, map2, "buffer_reason");
                        C0IQL.LJI(c2378271Hwc5.LIZLLL, map2, "pst");
                        C0IQL.LJI(c2378271Hwc5.LJFF, map2, "st");
                        C0IQL.LJI(c2378271Hwc5.LJI, map2, "et");
                        C0IQL.LJIIIZ(map2, "resolution_before", c2378271Hwc5.LJJIIZ);
                        C0IQL.LJIIIZ(map2, "resolution_after", c2378271Hwc5.LJJIIZI);
                        C0IQL.LJ(c2378271Hwc5.LJJIJ, map2, "bitrate_before");
                        C0IQL.LJ(c2378271Hwc5.LJJIJIIJI, map2, "bitrate_after");
                        C0IQL.LJ(c2378271Hwc5.LJJIJIIJIL, map2, "is_abr");
                        C0IQL.LJIIIZ(map2, "quality_desc_before", c2378271Hwc5.LJJIJIL);
                        C0IQL.LJIIIZ(map2, "quality_desc_after", c2378271Hwc5.LJJIJL);
                        C0IQL.LJ(c2378261Hwb.LJII, map2, "bad_interlaced");
                        C0IQL.LJIIIIZZ(map2, "cpu_rate", (float) c2378271Hwc5.LJJIJLIJ);
                        C0IQL.LJIIIIZZ(map2, "cpu_speed", (float) c2378271Hwc5.LJJIL);
                        C0IQL.LJ(c2378271Hwc5.LJJIZ, map2, "power_save_mode");
                        C0IQL.LJIIIIZZ(map2, "battery_current", c2378271Hwc5.LJJJ);
                        C0IT3.LIZ().getClass();
                        C0IQL.LJ(-1, map2, "network_score");
                        C0IT3.LIZ().getClass();
                        C0IQL.LJIIIIZZ(map2, "target_bitrate", (float) C0IT3.LIZJ);
                        C0IOS c0ios = C0IOV.LIZ;
                        String str4 = c2378241HwZ3.LJJJJJL;
                        c0ios.LJIIZILJ.getClass();
                        Map mapLIZJ = C469910IOc.LIZJ(1, str4);
                        if (mapLIZJ != null && !((HashMap) mapLIZJ).isEmpty()) {
                            if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                                C0IQL.LJIIJ(map2, mapLIZJ);
                            } else {
                                ((Map) map2).putAll(mapLIZJ);
                            }
                        }
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("OneEvent:");
                            sb.append(map2);
                            TTVideoEngineLog.d("VideoEventOneEvent", StringBuilderCache.release(sb));
                        }
                        if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                            jSONObject = (JSONObject) map2;
                        } else {
                            jSONObject = new JSONObject((Map) map2);
                        }
                        TransmitHandler transmitHandler = this.b;
                        if (transmitHandler != null && transmitHandler.getLooper() != null) {
                            this.b.post(new Runnable() { // from class: X.1A9P
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    VideoEventManager.instance.addEventV2(z, jSONObject, "videoplayer_oneevent");
                                }
                            });
                            synchronized (this.a.LIZJ) {
                                this.a.LIZJ.remove(this.d.LIZ);
                                HashMap map3 = this.a.LIZJ;
                                C2378271Hwc c2378271Hwc6 = this.d;
                                map3.put(c2378271Hwc6.LIZ, Long.valueOf(c2378271Hwc6.LJI));
                            }
                            return;
                        }
                        VideoEventManager.instance.addEventV2(z, jSONObject, "videoplayer_oneevent");
                    }

                    {
                        this.a = this;
                        this.c = c2378241HwZ2;
                        this.d = c2378271Hwc4;
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "VideoEventOneEvent$AsyncGetLogDataRunnable_<init>_rHandler");
                        this.b = transmitHandler;
                    }
                }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
            }
            C2378241HwZ c2378241HwZ3 = this.LIZ;
            if (c2378241HwZ3 != null && c2378241HwZ3.LIZ != null) {
                HashMap map2 = new HashMap();
                map2.put("cost_time", Long.valueOf(this.LIZLLL.LIZIZ));
                map2.put("exit_type", this.LIZLLL.LIZJ);
                JSONObject jSONObjectLJIIIIZZ = this.LIZ.LJIIIIZZ();
                if (jSONObjectLJIIIIZZ != null) {
                    if (!jSONObjectLJIIIIZZ.isNull(UGCMonitor.TYPE_VIDEO)) {
                        try {
                            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectLJIIIIZZ, UGCMonitor.TYPE_VIDEO);
                            C2378361Hwl c2378361Hwl = new C2378361Hwl();
                            c2378361Hwl.LIZ(jSONObject);
                            map2.put("cur_url", c2378361Hwl.LJI);
                            map2.put("cur_ip", c2378361Hwl.LJ);
                            map2.put("cur_host", Uri.parse(c2378361Hwl.LJI).getHost());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.log.vid63", "tri4", "java/lang/Exception", ProfileManager.VERSION);
                            TTVideoEngineLog.d(e);
                        }
                    }
                } else {
                    map2.put("cur_url", this.LIZ.LJIJ);
                    map2.put("cur_ip", this.LIZ.LJIJI);
                    try {
                        map2.put("cur_host", Uri.parse(this.LIZ.LJIJ).getHost());
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.tt.log.vid63", "tri4", "java/lang/Exception", ProfileManager.VERSION);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.i("VideoEventOneEvent", O.C("_triggerBufferEndCb:", e2.toString()));
                        }
                    }
                }
                this.LIZ.LIZ.LIZ(1, map2);
            }
            this.LIZLLL = new C2378271Hwc();
            return;
        }
        TTVideoEngineLog.d("VideoEventOneEvent", "movieStallEnd without movieStalled, return.");
        C2378271Hwc c2378271Hwc5 = this.LIZLLL;
        c2378271Hwc5.LIZLLL = -2147483648L;
        c2378271Hwc5.LJ = -1;
    }

    public C2378261Hwb(C2378241HwZ c2378241HwZ, C2378301Hwf c2378301Hwf) {
        this.LIZ = c2378241HwZ;
        this.LIZIZ = c2378301Hwf;
    }
}
