package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Hwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378301Hwf {
    public C2378241HwZ LIZ;
    public int LJFF;
    public boolean LJII;
    public long LIZLLL = -2147483648L;
    public long LJ = -2147483648L;
    public ArrayList<String> LJI = new ArrayList<>();
    public HashMap LIZIZ = new HashMap();
    public C2378311Hwg LIZJ = new C2378311Hwg();

    public final void LIZJ() {
        synchronized (this.LIZIZ) {
            this.LIZIZ = new HashMap();
        }
        this.LJFF = 0;
        this.LJI = new ArrayList<>();
    }

    public final long LIZIZ() {
        if (this.LIZJ.LJFF > 0) {
            return 0L;
        }
        synchronized (this.LIZIZ) {
            if (this.LIZIZ.containsKey("seek")) {
                return ((Long) this.LIZIZ.get("seek")).longValue();
            }
            return -1L;
        }
    }

    public C2378301Hwf(C2378241HwZ c2378241HwZ) {
        this.LIZ = c2378241HwZ;
    }

    public final void LIZ(int i, String str) {
        InterfaceC2378251Hwa interfaceC2378251Hwa;
        String[] strArrSplit;
        C2378311Hwg c2378311Hwg = this.LIZJ;
        if (c2378311Hwg.LJFF > 0 && !c2378311Hwg.LIZ.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("endSeek, from ");
            sb.append(this.LIZJ.LIZIZ);
            sb.append(" to ");
            sb.append(this.LIZJ.LIZJ);
            TTVideoEngineLog.d("VideoEventOneOpera", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2378311Hwg c2378311Hwg2 = this.LIZJ;
            c2378311Hwg2.LJI = jCurrentTimeMillis;
            long j = jCurrentTimeMillis - c2378311Hwg2.LJFF;
            c2378311Hwg2.LIZLLL = j;
            if (j > 0) {
                this.LJFF = (int) (this.LJFF + j);
            }
            c2378311Hwg2.LJ = str;
            c2378311Hwg2.LJIIIIZZ = i;
            C2378241HwZ c2378241HwZ = this.LIZ;
            if (c2378241HwZ != null && (interfaceC2378251Hwa = c2378241HwZ.LIZ) != null) {
                String strLJ = interfaceC2378251Hwa.LJ(151);
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(strLJ) && (strArrSplit = strLJ.split(";|=")) != null && strArrSplit.length != 0) {
                    for (int i2 = 0; i2 < strArrSplit.length - 1; i2 += 2) {
                        try {
                            map.put(strArrSplit[i2], Long.valueOf(Long.parseLong(strArrSplit[i2 + 1])));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.log.log27", "paplastrtma", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
                if (map.get("s_looper_t") != null) {
                    this.LIZJ.LJJ = ((Long) map.get("s_looper_t")).longValue();
                }
                if (map.get("s_operate_t") != null) {
                    this.LIZJ.LJJI = ((Long) map.get("s_operate_t")).longValue();
                }
                if (map.get("s_exe_begin_t") != null) {
                    this.LIZJ.LJJIFFI = ((Long) map.get("s_exe_begin_t")).longValue();
                }
                if (map.get("s_avformat_seek_t") != null) {
                    this.LIZJ.LJJII = ((Long) map.get("s_avformat_seek_t")).longValue();
                }
                if (map.get("s_c_complete_t") != null) {
                    this.LIZJ.LJJIII = ((Long) map.get("s_c_complete_t")).longValue();
                }
                if (map.get("s_re_f_packet_t") != null) {
                    this.LIZJ.LJJIIJ = ((Long) map.get("s_re_f_packet_t")).longValue();
                }
                if (map.get("s_de_f_audiopacket_t") != null) {
                    this.LIZJ.LJJIIJZLJL = ((Long) map.get("s_de_f_audiopacket_t")).longValue();
                }
                if (map.get("s_de_f_audioframe_t") != null) {
                    this.LIZJ.LJJIIZ = ((Long) map.get("s_de_f_audioframe_t")).longValue();
                }
                if (map.get("s_render_f_t") != null) {
                    this.LIZJ.LJJIIZI = ((Long) map.get("s_render_f_t")).longValue();
                }
                C2378311Hwg c2378311Hwg3 = this.LIZJ;
                C2378241HwZ c2378241HwZ2 = this.LIZ;
                c2378311Hwg3.LJIILL = c2378241HwZ2.LJJJ;
                c2378311Hwg3.LJIIZILJ = c2378241HwZ2.LJJJI;
                Map<String, Long> mapLJFF = c2378241HwZ2.LIZ.LJFF();
                if (mapLJFF != null) {
                    C2378311Hwg c2378311Hwg4 = this.LIZJ;
                    Long l = mapLJFF.get("vlen");
                    Long lValueOf = Long.valueOf(this.LIZJ.LJIIIZ);
                    if (l == null) {
                        l = lValueOf;
                    }
                    c2378311Hwg4.LJIIIZ = l.longValue();
                    C2378311Hwg c2378311Hwg5 = this.LIZJ;
                    Long l2 = mapLJFF.get("alen");
                    Long lValueOf2 = Long.valueOf(this.LIZJ.LJIIJ);
                    if (l2 == null) {
                        l2 = lValueOf2;
                    }
                    c2378311Hwg5.LJIIJ = l2.longValue();
                }
            }
            HashMap map2 = new HashMap();
            map2.put("fr", this.LIZJ.LIZIZ);
            map2.put("to", this.LIZJ.LIZJ);
            map2.put("t", Long.valueOf(this.LIZJ.LJI));
            map2.put("c", Long.valueOf(this.LIZJ.LIZLLL));
            this.LJI.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2)));
            this.LIZ.LJIILJJIL();
            synchronized (this.LIZIZ) {
                if (this.LIZIZ.containsKey(this.LIZJ.LIZ)) {
                    long jLongValue = ((Long) this.LIZIZ.get(this.LIZJ.LIZ)).longValue();
                    if (jLongValue > 0) {
                        C2378311Hwg c2378311Hwg6 = this.LIZJ;
                        c2378311Hwg6.LJIJ = c2378311Hwg6.LJFF - jLongValue;
                    }
                }
                this.LIZIZ.remove(this.LIZJ.LIZ);
                HashMap map3 = this.LIZIZ;
                C2378311Hwg c2378311Hwg7 = this.LIZJ;
                map3.put(c2378311Hwg7.LIZ, Long.valueOf(c2378311Hwg7.LJI));
            }
            this.LIZLLL = -2147483648L;
            this.LJ = -2147483648L;
            if (this.LJII) {
                TTVideoEngineLog.i("VideoEventOneOpera", "report async");
                final C2378241HwZ c2378241HwZ3 = this.LIZ;
                final C2378311Hwg c2378311Hwg8 = this.LIZJ;
                C1C7B.LIZ(new Runnable(this, c2378241HwZ3, c2378311Hwg8) { // from class: X.1Hwh
                    public CallbackRunnable _d_p;
                    public final C2378301Hwf a;
                    public final TransmitHandler b;
                    public final C2378241HwZ c;
                    public final C2378311Hwg d;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        final boolean z;
                        Object map4;
                        final JSONObject jSONObject;
                        if (this.a == null) {
                            return;
                        }
                        C2378241HwZ c2378241HwZ4 = this.c;
                        if (c2378241HwZ4 != null) {
                            c2378241HwZ4.LJIIL();
                            this.c.LJJJJLL = C2378241HwZ.LJIIIZ();
                        }
                        C2378241HwZ c2378241HwZ5 = this.c;
                        if (c2378241HwZ5 != null && c2378241HwZ5.LJJZZIII) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C2378301Hwf c2378301Hwf = this.a;
                        C2378311Hwg c2378311Hwg9 = this.d;
                        c2378301Hwf.getClass();
                        if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                            map4 = new JSONObject();
                        } else {
                            map4 = new HashMap();
                        }
                        if (c2378241HwZ5 != null) {
                            C0IQL.LJIIIZ(map4, "player_sessionid", c2378241HwZ5.LJIILL);
                            String str2 = c2378241HwZ5.LJIJ;
                            if (str2 != null && !str2.isEmpty()) {
                                C0IQL.LJIIIZ(map4, "cdn_url", c2378241HwZ5.LJIJ);
                            } else {
                                C0IQL.LJIIIZ(map4, "cdn_url", c2378241HwZ5.LJIILLIIL);
                            }
                            String str3 = c2378241HwZ5.LJIJI;
                            if (str3 != null && !str3.isEmpty()) {
                                C0IQL.LJIIIZ(map4, "cdn_ip", c2378241HwZ5.LJIJI);
                            } else {
                                C0IQL.LJIIIZ(map4, "cdn_ip", c2378241HwZ5.LJIIZILJ);
                            }
                            C0IQL.LJIIIZ(map4, "source_type", c2378241HwZ5.LJJII);
                            C0IQL.LJIIIZ(map4, "v", c2378241HwZ5.LJJI);
                            C0IQL.LJIIIZ(map4, "pv", c2378241HwZ5.LJ);
                            C0IQL.LJIIIZ(map4, "pc", c2378241HwZ5.LJFF);
                            C0IQL.LJIIIZ(map4, "sv", c2378241HwZ5.LJI);
                            C0IQL.LJIIIZ(map4, "sdk_version", c2378241HwZ5.LJIIIIZZ);
                            C0IQL.LJIIIZ(map4, "vtype", c2378241HwZ5.LJJIJLIJ);
                            C0IQL.LJIIIZ(map4, "tag", c2378241HwZ5.LJJJIL);
                            C0IQL.LJIIIZ(map4, "subtag", c2378241HwZ5.LJJJJ);
                            C0IQL.LJ(Integer.MIN_VALUE, map4, "p2p_cdn_type");
                            C0IQL.LJIIIZ(map4, "codec", c2378241HwZ5.LJJIJ);
                            C0IQL.LJ(c2378241HwZ5.LJJIJIL, map4, "video_codec_nameid");
                            C0IQL.LJ(c2378241HwZ5.LJJIJIIJIL, map4, "audio_codec_nameid");
                            C0IQL.LJ(c2378241HwZ5.LJJIJL, map4, "format_type");
                            C0IQL.LJ(c2378241HwZ5.LJJJJI, map4, "drm_type");
                            C0IQL.LJ(c2378241HwZ5.LJJLIIIJILLIZJL.LJIILIIL, map4, "mdl_speed");
                            C0IQL.LJIIIZ(map4, "net_type", c2378241HwZ5.LJJJJLL);
                            C0IQL.LJ(Integer.MIN_VALUE, map4, "reuse_socket");
                            C0IQL.LJIIIZ(map4, "mdl_version", c2378241HwZ5.LJJJJZI);
                            C0IQL.LJ(c2378241HwZ5.LJJZZI, map4, "enable_mdl");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LJIJJLI, map4, "mdl_req_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LJIL, map4, "mdl_end_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LJJ, map4, "mdl_dns_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LJJI, map4, "mdl_tcp_start_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LJJIFFI, map4, "mdl_tcp_end_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LJJII, map4, "mdl_ttfp");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LJJIII, map4, "mdl_httpfb");
                            C0IQL.LJIIIZ(map4, "mdl_cur_ip", c2378241HwZ5.LJJLIIIJILLIZJL.LJ);
                            C0IQL.LJ(c2378241HwZ5.LJJLIIIJILLIZJL.LIZLLL, map4, "mdl_cache_type");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LJII, map4, "mdl_reply_size");
                            C0IQL.LJ(c2378241HwZ5.LJJLIIIJILLIZJL.LJIIL, map4, "mdl_error_code");
                            C0IQL.LJ(c2378241HwZ5.LJJLIIIJILLIZJL.LJIJJ, map4, "mdl_http_code");
                            C0IQL.LJIIIZ(map4, "mdl_ip_list", c2378241HwZ5.LJJLIIIJILLIZJL.LJJJ);
                            C0IQL.LJIIIZ(map4, "mdl_blocked_ips", c2378241HwZ5.LJJLIIIJILLIZJL.LJJJI);
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LJIJJLI, map4, "a_mdl_req_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LJIL, map4, "a_mdl_end_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LJJ, map4, "a_mdl_dns_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LJJI, map4, "a_mdl_tcp_start_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LJJIFFI, map4, "a_mdl_tcp_end_t");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LJJII, map4, "a_mdl_ttfp");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LJJIII, map4, "a_mdl_httpfb");
                            C0IQL.LJIIIZ(map4, "a_mdl_cur_ip", c2378241HwZ5.LJJLIIIJJI.LJ);
                            C0IQL.LJ(c2378241HwZ5.LJJLIIIJJI.LIZLLL, map4, "a_mdl_cache_type");
                            C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LJII, map4, "a_mdl_reply_size");
                            C0IQL.LJ(c2378241HwZ5.LJJLIIIJJI.LJIIL, map4, "a_mdl_error_code");
                            C0IQL.LJ(c2378241HwZ5.LJJLIIIJJI.LJIJJ, map4, "a_mdl_http_code");
                            C0IQL.LJIIIZ(map4, "a_mdl_ip_list", c2378241HwZ5.LJJLIIIJJI.LJJJ);
                            if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                                C0IQL.LJIIIZ(map4, "a_mdl_blocked_ips", c2378241HwZ5.LJJLIIIJJI.LJJJI);
                                C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LIZ, map4, "mdl_cur_req_pos");
                                C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LIZIZ, map4, "mdl_cur_end_pos");
                                C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LIZ, map4, "a_mdl_cur_req_pos");
                                C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LIZIZ, map4, "a_mdl_cur_end_pos");
                                C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LIZJ, map4, "mdl_cur_cache_pos");
                                C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LIZJ, map4, "a_mdl_cur_cache_pos");
                                C0IQL.LJI(c2378241HwZ5.LJJLIIIJILLIZJL.LJIIIIZZ, map4, "mdl_down_pos");
                                C0IQL.LJI(c2378241HwZ5.LJJLIIIJJI.LJIIIIZZ, map4, "a_mdl_down_pos");
                            }
                        }
                        C0IQL.LJIIIZ(map4, "opera_type", c2378311Hwg9.LIZ);
                        C0IQL.LJIIIZ(map4, "state_before", c2378311Hwg9.LIZIZ);
                        C0IQL.LJIIIZ(map4, "state_after", c2378311Hwg9.LIZJ);
                        C0IQL.LJI(c2378311Hwg9.LIZLLL, map4, "cost_time");
                        C0IQL.LJIIIZ(map4, "end_type", c2378311Hwg9.LJ);
                        C0IQL.LJ(c2378311Hwg9.LJIILIIL, map4, "index");
                        C0IQL.LJI(c2378311Hwg9.LJIJ, map4, "last_interval");
                        C0IQL.LJ(c2378311Hwg9.LJII, map4, "retry_count");
                        C0IQL.LJ(c2378311Hwg9.LJIIIIZZ, map4, "is_seek_in_buffer");
                        C0IQL.LJI(c2378311Hwg9.LJIIIZ, map4, "video_len_after");
                        C0IQL.LJI(c2378311Hwg9.LJIIJ, map4, "audio_len_after");
                        C0IQL.LJI(c2378311Hwg9.LJIIJJI, map4, "video_len_before");
                        C0IQL.LJI(c2378311Hwg9.LJIIL, map4, "audio_len_before");
                        C0IQL.LJ(c2378311Hwg9.LJIJI, map4, "loadtype_when_seek");
                        C0IQL.LJI(c2378311Hwg9.LJFF, map4, "st");
                        C0IQL.LJI(c2378311Hwg9.LJI, map4, "et");
                        C0IQL.LJIIIZ(map4, "resolution_before", c2378311Hwg9.LJIILJJIL);
                        C0IQL.LJIIIZ(map4, "resolution_after", c2378311Hwg9.LJIILL);
                        C0IQL.LJ(c2378311Hwg9.LJIILLIIL, map4, "bitrate_before");
                        C0IQL.LJ(c2378311Hwg9.LJIIZILJ, map4, "bitrate_after");
                        C0IQL.LJI(c2378311Hwg9.LJJ, map4, "s_looper_t");
                        C0IQL.LJI(c2378311Hwg9.LJJI, map4, "s_operate_t");
                        C0IQL.LJI(c2378311Hwg9.LJJIFFI, map4, "s_exe_begin_t");
                        C0IQL.LJI(c2378311Hwg9.LJJII, map4, "s_avformat_seek_t");
                        C0IQL.LJI(c2378311Hwg9.LJJIII, map4, "s_c_complete_t");
                        C0IQL.LJI(c2378311Hwg9.LJIJJ, map4, "s_complete_t");
                        C0IQL.LJI(c2378311Hwg9.LJJIIJ, map4, "s_re_f_packet_t");
                        C0IQL.LJI(c2378311Hwg9.LJJIIJZLJL, map4, "s_de_f_audiopacket_t");
                        C0IQL.LJI(c2378311Hwg9.LJJIIZ, map4, "s_de_f_audioframe_t");
                        C0IQL.LJI(c2378311Hwg9.LJIJJLI, map4, "s_loading_begin_t");
                        C0IQL.LJI(c2378311Hwg9.LJIL, map4, "s_loading_end_t");
                        C0IQL.LJI(c2378311Hwg9.LJJIIZI, map4, "s_render_f_t");
                        C0IQL.LJI(c2378301Hwf.LIZLLL, map4, "last_buf_start_t");
                        C0IQL.LJI(c2378301Hwf.LJ, map4, "last_buf_end_t");
                        if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                            jSONObject = (JSONObject) map4;
                        } else {
                            jSONObject = new JSONObject((Map) map4);
                        }
                        TransmitHandler transmitHandler = this.b;
                        if (transmitHandler == null) {
                            VideoEventManager.instance.addEventV2(z, jSONObject, "videoplayer_oneopera");
                            return;
                        }
                        transmitHandler.post(new Runnable() { // from class: X.1A9M
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoEventManager.instance.addEventV2(z, jSONObject, "videoplayer_oneopera");
                            }
                        });
                        if (PlayerSettingCenter.INSTANCE.getEnablePlayerInstanceMonitor()) {
                            C20059413Tx.LIZJ().onEvent("simkitdemo_seek_event", jSONObject);
                        }
                    }

                    {
                        this.a = this;
                        this.c = c2378241HwZ3;
                        this.d = c2378311Hwg8;
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "VideoEventOneOpera$AsyncGetLogDataRunnable_<init>_rHandler");
                        this.b = transmitHandler;
                    }
                }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
            }
            this.LIZJ = new C2378311Hwg();
            return;
        }
        TTVideoEngineLog.d("VideoEventOneOpera", "endSeek without beginSeek, return.");
    }
}
