package X;

import com.ss.ttvideoengine.TTVideoEngine;
import org.json.JSONObject;

/* renamed from: X.1Hwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2378361Hwl {
    public long LIZ = -2147483648L;
    public long LIZIZ = -2147483648L;
    public long LIZJ = -2147483648L;
    public int LIZLLL = Integer.MIN_VALUE;
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public long LJII = -2147483648L;
    public long LJIIIIZZ = -2147483648L;
    public long LJIIIZ = -2147483648L;
    public int LJIIJ = Integer.MIN_VALUE;
    public int LJIIJJI = Integer.MIN_VALUE;
    public int LJIIL = Integer.MIN_VALUE;
    public int LJIILIIL = Integer.MIN_VALUE;
    public String LJIILJJIL = "";
    public int LJIILL = Integer.MIN_VALUE;
    public int LJIILLIIL = Integer.MIN_VALUE;
    public String LJIIZILJ = "";
    public int LJIJ = Integer.MIN_VALUE;
    public String LJIJI = "";
    public int LJIJJ = Integer.MIN_VALUE;
    public long LJIJJLI = -2147483648L;
    public long LJIL = -2147483648L;
    public long LJJ = -2147483648L;
    public long LJJI = -2147483648L;
    public long LJJIFFI = -2147483648L;
    public long LJJII = -2147483648L;
    public long LJJIII = -2147483648L;
    public long LJJIIJ = -2147483648L;
    public long LJJIIJZLJL = -2147483648L;
    public int LJJIIZ = Integer.MIN_VALUE;
    public long LJJIIZI = -2147483648L;
    public long LJJIJ = -2147483648L;
    public int LJJIJIIJI = Integer.MIN_VALUE;
    public int LJJIJIIJIL = Integer.MIN_VALUE;
    public int LJJIJIL = Integer.MIN_VALUE;
    public String LJJIJL = "";
    public String LJJIJLIJ = "";
    public int LJJIL = Integer.MIN_VALUE;
    public int LJJIZ = Integer.MIN_VALUE;
    public String LJJJ = "";
    public String LJJJI = "";
    public int LJJJIL = Integer.MIN_VALUE;
    public String LJJJJ = "";
    public String LJJJJI = "";
    public int LJJJJIZL = Integer.MIN_VALUE;
    public int LJJJJJ = Integer.MIN_VALUE;
    public long LJJJJJL = -2147483648L;
    public long LJJJJL = -2147483648L;
    public long LJJJJLI = -2147483648L;
    public int LJJJJLL = Integer.MIN_VALUE;
    public long LJJJJZ = -2147483648L;
    public String LJJJJZI = "";
    public int LJJJLIIL = Integer.MIN_VALUE;
    public String LJJJLL = "";
    public int LJJJLZIJ = Integer.MIN_VALUE;
    public String LJJJZ = "";

    public final void LIZ(JSONObject jSONObject) {
        if (!TTVideoEngine.sBuryDataOptimize) {
            if (jSONObject != null) {
                if (!jSONObject.isNull("cur_req_pos")) {
                    this.LIZ = ((Number) jSONObject.get("cur_req_pos")).longValue();
                }
                if (!jSONObject.isNull("cur_end_pos")) {
                    this.LIZIZ = ((Number) jSONObject.get("cur_end_pos")).longValue();
                }
                if (!jSONObject.isNull("cur_cache_pos")) {
                    this.LIZJ = ((Number) jSONObject.get("cur_cache_pos")).longValue();
                }
                if (!jSONObject.isNull("cache_type")) {
                    this.LIZLLL = ((Number) jSONObject.get("cache_type")).intValue();
                }
                if (!jSONObject.isNull("down_pos")) {
                    this.LJIIIIZZ = ((Number) jSONObject.get("down_pos")).longValue();
                }
                if (!jSONObject.isNull("err_code")) {
                    this.LJIIL = ((Number) jSONObject.get("err_code")).intValue();
                }
                if (!jSONObject.isNull("player_wait_num")) {
                    this.LJIIJ = ((Number) jSONObject.get("player_wait_num")).intValue();
                }
                if (!jSONObject.isNull("player_wait_time")) {
                    this.LJIIIZ = ((Number) jSONObject.get("player_wait_time")).longValue();
                }
                if (!jSONObject.isNull("reply_size")) {
                    this.LJII = ((Number) jSONObject.get("reply_size")).longValue();
                }
                if (!jSONObject.isNull("stage")) {
                    this.LJIIJJI = ((Number) jSONObject.get("stage")).intValue();
                }
                if (!jSONObject.isNull("cur_host")) {
                    this.LJFF = jSONObject.get("cur_host").toString();
                }
                if (!jSONObject.isNull("cur_ip")) {
                    this.LJ = jSONObject.get("cur_ip").toString();
                }
                if (!jSONObject.isNull("speed")) {
                    this.LJIILIIL = ((Number) jSONObject.get("speed")).intValue();
                }
                if (!jSONObject.isNull("cdn_type")) {
                    this.LJJJJLL = ((Number) jSONObject.get("cdn_type")).intValue();
                }
                if (!jSONObject.isNull("url")) {
                    this.LJI = jSONObject.get("url").toString();
                }
                if (!jSONObject.isNull("file_key")) {
                    this.LJIILJJIL = jSONObject.get("file_key").toString();
                }
                if (!jSONObject.isNull("is_socrf")) {
                    this.LJIILL = ((Number) jSONObject.get("is_socrf")).intValue();
                }
                if (!jSONObject.isNull("url_index")) {
                    this.LJIILLIIL = ((Number) jSONObject.get("url_index")).intValue();
                }
                if (!jSONObject.isNull("re_url")) {
                    this.LJIIZILJ = jSONObject.get("re_url").toString();
                }
                if (!jSONObject.isNull("cur_source")) {
                    this.LJIJ = ((Number) jSONObject.get("cur_source")).intValue();
                }
                if (!jSONObject.isNull("extra_info")) {
                    this.LJIJI = jSONObject.get("extra_info").toString();
                }
                if (!jSONObject.isNull("status_code")) {
                    this.LJIJJ = ((Number) jSONObject.get("status_code")).intValue();
                }
                if (!jSONObject.isNull("req_t")) {
                    this.LJIJJLI = ((Number) jSONObject.get("req_t")).longValue();
                }
                if (!jSONObject.isNull("end_t")) {
                    this.LJIL = ((Number) jSONObject.get("end_t")).longValue();
                }
                if (!jSONObject.isNull("dns_t")) {
                    this.LJJ = ((Number) jSONObject.get("dns_t")).longValue();
                }
                if (!jSONObject.isNull("tcp_con_start_t")) {
                    this.LJJI = ((Number) jSONObject.get("tcp_con_start_t")).longValue();
                }
                if (!jSONObject.isNull("tcp_con_t")) {
                    this.LJJIFFI = ((Number) jSONObject.get("tcp_con_t")).longValue();
                }
                if (!jSONObject.isNull("tcp_first_pack_t")) {
                    this.LJJII = ((Number) jSONObject.get("tcp_first_pack_t")).longValue();
                }
                if (!jSONObject.isNull("http_first_body_t")) {
                    this.LJJIII = ((Number) jSONObject.get("http_first_body_t")).longValue();
                }
                if (!jSONObject.isNull("http_open_end_t")) {
                    this.LJJIIJ = ((Number) jSONObject.get("http_open_end_t")).longValue();
                }
                if (!jSONObject.isNull("fs")) {
                    this.LJJIIJZLJL = ((Number) jSONObject.get("fs")).longValue();
                }
                if (!jSONObject.isNull("full_speed")) {
                    this.LJJIIZ = ((Number) jSONObject.get("full_speed")).intValue();
                }
                if (!jSONObject.isNull("tbs")) {
                    this.LJJIIZI = ((Number) jSONObject.get("tbs")).longValue();
                }
                if (!jSONObject.isNull("lbs")) {
                    this.LJJIJ = ((Number) jSONObject.get("lbs")).longValue();
                }
                if (!jSONObject.isNull("req_err")) {
                    this.LJJIJIIJI = ((Number) jSONObject.get("req_err")).intValue();
                }
                if (!jSONObject.isNull("read_src")) {
                    this.LJJIJIIJIL = ((Number) jSONObject.get("read_src")).intValue();
                }
                if (!jSONObject.isNull("seek_times")) {
                    this.LJJIJIL = ((Number) jSONObject.get("seek_times")).intValue();
                }
                if (!jSONObject.isNull("last_msg")) {
                    this.LJJIJL = jSONObject.get("last_msg").toString();
                }
                if (!jSONObject.isNull("server_timing")) {
                    this.LJJIJLIJ = jSONObject.get("server_timing").toString();
                }
                if (!jSONObject.isNull("v_lt")) {
                    this.LJJIL = ((Number) jSONObject.get("v_lt")).intValue();
                }
                if (!jSONObject.isNull("v_p2p_ier")) {
                    this.LJJIZ = ((Number) jSONObject.get("v_p2p_ier")).intValue();
                }
                if (!jSONObject.isNull("req_num")) {
                    this.LJJJIL = ((Number) jSONObject.get("req_num")).intValue();
                }
                if (!jSONObject.isNull("ip_list")) {
                    this.LJJJ = jSONObject.get("ip_list").toString();
                }
                if (!jSONObject.isNull("blocked_ip")) {
                    this.LJJJI = jSONObject.get("blocked_ip").toString();
                }
                if (!jSONObject.isNull("cdn_cache")) {
                    this.LJJJJ = jSONObject.get("cdn_cache").toString();
                }
                if (!jSONObject.isNull("client_info")) {
                    this.LJJJJI = jSONObject.get("client_info").toString();
                }
                if (!jSONObject.isNull("disable_seek")) {
                    this.LJJJJIZL = ((Number) jSONObject.get("disable_seek")).intValue();
                }
                if (!jSONObject.isNull("mem_buffer_len")) {
                    this.LJJJJJ = ((Number) jSONObject.get("mem_buffer_len")).intValue();
                }
                if (!jSONObject.isNull("disk_buffer_len")) {
                    this.LJJJJJL = ((Number) jSONObject.get("disk_buffer_len")).longValue();
                }
                if (!jSONObject.isNull("send_offset")) {
                    this.LJJJJL = ((Number) jSONObject.get("send_offset")).longValue();
                }
                if (!jSONObject.isNull("last_req_offset")) {
                    this.LJJJJLI = ((Number) jSONObject.get("last_req_offset")).longValue();
                }
                if (TTVideoEngine.sBuryDataOptimizeV2 == 0 && !jSONObject.isNull("last_ip_list")) {
                    this.LJJJJZI = jSONObject.get("last_ip_list").toString();
                }
                if (!jSONObject.isNull("last_read_time")) {
                    this.LJJJJZ = ((Number) jSONObject.get("last_read_time")).longValue();
                }
                if (!jSONObject.isNull("downloading")) {
                    this.LJJJLIIL = ((Number) jSONObject.get("downloading")).intValue();
                }
                if (!jSONObject.isNull("pcdn_quality")) {
                    this.LJJJLL = jSONObject.get("pcdn_quality").toString();
                }
                if (!jSONObject.isNull("used_quic")) {
                    this.LJJJLZIJ = ((Number) jSONObject.get("used_quic")).intValue();
                }
                if (!jSONObject.isNull("n80_host")) {
                    this.LJJJZ = jSONObject.get("n80_host").toString();
                    return;
                }
                return;
            }
            return;
        }
        if (jSONObject == null) {
            return;
        }
        if (!jSONObject.isNull("err_code")) {
            this.LJIIL = ((Number) jSONObject.get("err_code")).intValue();
        }
        if (!jSONObject.isNull("reply_size")) {
            this.LJII = ((Number) jSONObject.get("reply_size")).longValue();
        }
        if (!jSONObject.isNull("cur_host")) {
            this.LJFF = jSONObject.get("cur_host").toString();
        }
        if (!jSONObject.isNull("cur_ip")) {
            this.LJ = jSONObject.get("cur_ip").toString();
        }
        if (!jSONObject.isNull("speed")) {
            this.LJIILIIL = ((Number) jSONObject.get("speed")).intValue();
        }
        if (!jSONObject.isNull("cdn_type")) {
            this.LJJJJLL = ((Number) jSONObject.get("cdn_type")).intValue();
        }
        if (!jSONObject.isNull("url")) {
            this.LJI = jSONObject.get("url").toString();
        }
        if (!jSONObject.isNull("file_key")) {
            this.LJIILJJIL = jSONObject.get("file_key").toString();
        }
        if (!jSONObject.isNull("re_url")) {
            this.LJIIZILJ = jSONObject.get("re_url").toString();
        }
        if (!jSONObject.isNull("end_t")) {
            this.LJIL = ((Number) jSONObject.get("end_t")).longValue();
        }
        if (!jSONObject.isNull("dns_t")) {
            this.LJJ = ((Number) jSONObject.get("dns_t")).longValue();
        }
        if (!jSONObject.isNull("tbs")) {
            this.LJJIIZI = ((Number) jSONObject.get("tbs")).longValue();
        }
        if (!jSONObject.isNull("lbs")) {
            this.LJJIJ = ((Number) jSONObject.get("lbs")).longValue();
        }
        if (!jSONObject.isNull("v_p2p_ier")) {
            this.LJJIZ = ((Number) jSONObject.get("v_p2p_ier")).intValue();
        }
        if (!jSONObject.isNull("ip_list")) {
            this.LJJJ = jSONObject.get("ip_list").toString();
        }
        if (!jSONObject.isNull("blocked_ip")) {
            this.LJJJI = jSONObject.get("blocked_ip").toString();
        }
        if (!jSONObject.isNull("cdn_cache")) {
            this.LJJJJ = jSONObject.get("cdn_cache").toString();
        }
        if (!jSONObject.isNull("client_info")) {
            this.LJJJJI = jSONObject.get("client_info").toString();
        }
        if (!jSONObject.isNull("disable_seek")) {
            this.LJJJJIZL = ((Number) jSONObject.get("disable_seek")).intValue();
        }
        if (!jSONObject.isNull("mem_buffer_len")) {
            this.LJJJJJ = ((Number) jSONObject.get("mem_buffer_len")).intValue();
        }
        if (!jSONObject.isNull("disk_buffer_len")) {
            this.LJJJJJL = ((Number) jSONObject.get("disk_buffer_len")).longValue();
        }
        if (!jSONObject.isNull("send_offset")) {
            this.LJJJJL = ((Number) jSONObject.get("send_offset")).longValue();
        }
        if (!jSONObject.isNull("last_req_offset")) {
            this.LJJJJLI = ((Number) jSONObject.get("last_req_offset")).longValue();
        }
        if (!jSONObject.isNull("last_ip_list")) {
            this.LJJJJZI = jSONObject.get("last_ip_list").toString();
        }
        if (!jSONObject.isNull("last_read_time")) {
            this.LJJJJZ = ((Number) jSONObject.get("last_read_time")).longValue();
        }
        if (!jSONObject.isNull("downloading")) {
            this.LJJJLIIL = ((Number) jSONObject.get("downloading")).intValue();
        }
        if (!jSONObject.isNull("pcdn_quality")) {
            this.LJJJLL = jSONObject.get("pcdn_quality").toString();
        }
        if (!jSONObject.isNull("used_quic")) {
            this.LJJJLZIJ = ((Number) jSONObject.get("used_quic")).intValue();
        }
        if (jSONObject.isNull("n80_host")) {
            return;
        }
        this.LJJJZ = jSONObject.get("n80_host").toString();
    }
}
