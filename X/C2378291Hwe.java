package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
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

/* renamed from: X.1Hwe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378291Hwe {
    public C2378241HwZ LIZ;
    public ArrayList<String> LIZJ = new ArrayList<>();
    public int LIZLLL = 0;
    public int LJ = 0;
    public long LJFF = -2147483648L;
    public long LJI = -2147483648L;
    public long LJII = -2147483648L;
    public long LJIIIIZZ = -2147483648L;
    public int LJIIIZ = 0;
    public C2378371Hwm LIZIZ = new C2378371Hwm();

    public final void LIZIZ() {
        long j;
        C2378241HwZ c2378241HwZ = this.LIZ;
        if (c2378241HwZ != null && c2378241HwZ.LIZ != null) {
            HashMap map = new HashMap();
            map.put("begin_pos", Integer.valueOf(this.LIZIZ.LJIIZILJ));
            map.put("end_pos", Integer.valueOf(this.LIZIZ.LJIJ));
            map.put("render_drop_cnt", Integer.valueOf(this.LIZIZ.LIZLLL));
            map.put("container_fps", Float.valueOf(this.LIZ.LIZ.LJIIIIZZ(82)));
            map.put("video_out_fps", Float.valueOf(this.LIZ.LIZ.LJIIIIZZ(83)));
            map.put("clock_diff", Long.valueOf(this.LIZ.LIZ.LIZIZ(45)));
            int iLJIIIZ = this.LIZ.LIZ.LJIIIZ(84);
            if (iLJIIIZ > 0) {
                j = 1000 / iLJIIIZ;
            } else {
                j = 0;
            }
            map.put("decode_time", Long.valueOf(j));
            this.LIZ.LIZ.LIZ(4, map);
        }
    }

    public C2378291Hwe(C2378241HwZ c2378241HwZ) {
        this.LIZ = c2378241HwZ;
    }

    public final void LIZ(int i, String str) {
        if (this.LIZIZ.LIZ <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid start time, return.");
            sb.append(this.LIZIZ.LIZ);
            TTVideoEngineLog.w("VideoEventOneOutSync", StringBuilderCache.release(sb));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2378371Hwm c2378371Hwm = this.LIZIZ;
        long j = jCurrentTimeMillis - c2378371Hwm.LIZ;
        if (j <= 200) {
            LIZIZ();
            this.LIZIZ = new C2378371Hwm();
            return;
        }
        c2378371Hwm.LJIJJ = str;
        c2378371Hwm.LJIJ = i;
        c2378371Hwm.LIZIZ = jCurrentTimeMillis;
        c2378371Hwm.LJIJI = j;
        this.LJ++;
        this.LIZLLL++;
        C2378241HwZ c2378241HwZ = this.LIZ;
        if (c2378241HwZ != null) {
            c2378371Hwm.LJIIJJI = c2378241HwZ.LJJJ;
            c2378371Hwm.LJIILIIL = c2378241HwZ.LJJJI;
            c2378371Hwm.LJJ = c2378241HwZ.LJJJLL;
            InterfaceC2378251Hwa interfaceC2378251Hwa = c2378241HwZ.LIZ;
            if (interfaceC2378251Hwa != null) {
                c2378371Hwm.LIZLLL = interfaceC2378251Hwa.LJIIIZ(79);
                if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                    this.LIZIZ.LIZJ = this.LIZ.LIZ.LJ(78);
                    this.LIZIZ.LJIILJJIL = this.LIZ.LIZ.LJ(80);
                }
                this.LIZIZ.LJJIJ = this.LIZ.LIZ.LIZIZ(96);
            }
        }
        HashMap map = new HashMap();
        map.put("ps", Integer.valueOf(this.LIZIZ.LJIIZILJ));
        map.put("pe", Integer.valueOf(this.LIZIZ.LJIJ));
        map.put("st", Long.valueOf(this.LIZIZ.LIZ));
        map.put("c", Long.valueOf(this.LIZIZ.LJIJI));
        this.LIZJ.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
        TTVideoEngineLog.i("VideoEventOneOutSync", "report oussync event");
        this.LIZ.LJIILJJIL();
        if (!PlayerSettingCenter.getCloseOneEventReport()) {
            final C2378241HwZ c2378241HwZ2 = this.LIZ;
            final C2378371Hwm c2378371Hwm2 = this.LIZIZ;
            C1C7B.LIZ(new Runnable(this, c2378241HwZ2, c2378371Hwm2) { // from class: X.1Hwj
                public CallbackRunnable _d_p;
                public final C2378291Hwe a;
                public final TransmitHandler b;
                public final C2378241HwZ c;
                public final C2378371Hwm d;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    final boolean z;
                    Object map2;
                    long j2;
                    final JSONObject jSONObject;
                    C2378291Hwe c2378291Hwe = this.a;
                    if (c2378291Hwe == null) {
                        return;
                    }
                    C2378241HwZ c2378241HwZ3 = this.c;
                    if (c2378241HwZ3 != null && c2378241HwZ3.LJJZZIII) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C2378371Hwm c2378371Hwm3 = this.d;
                    if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                        map2 = new JSONObject();
                    } else {
                        map2 = new HashMap();
                    }
                    if (c2378241HwZ3 != null) {
                        C0IQL.LJIIIZ(map2, "player_sessionid", c2378291Hwe.LIZ.LJIILL);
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
                    }
                    C0IQL.LJIIIZ(map2, "event_type", "av_outsync");
                    C0IQL.LJI(c2378371Hwm3.LIZ, map2, "st");
                    C0IQL.LJI(c2378371Hwm3.LIZIZ, map2, "et");
                    C0IQL.LJI(c2378371Hwm3.LJIJI, map2, "cost_time");
                    C0IQL.LJIIIZ(map2, "end_type", c2378371Hwm3.LJIJJ);
                    C0IQL.LJI(c2378371Hwm3.LJ, map2, "audio_len_before");
                    C0IQL.LJI(c2378371Hwm3.LJFF, map2, "video_len_before");
                    C0IQL.LJI(c2378371Hwm3.LJI, map2, "alen_dec_before");
                    C0IQL.LJI(c2378371Hwm3.LJII, map2, "vlen_dec_before");
                    C0IQL.LJI(c2378371Hwm3.LJIIIIZZ, map2, "alen_base_before");
                    C0IQL.LJI(c2378371Hwm3.LJIIIZ, map2, "vlen_base_before");
                    C0IQL.LJIIIZ(map2, "resolution_before", c2378371Hwm3.LJIIJ);
                    C0IQL.LJIIIZ(map2, "resolution_after", c2378371Hwm3.LJIIJJI);
                    C0IQL.LJ(c2378371Hwm3.LJIIL, map2, "bitrate_before");
                    C0IQL.LJ(c2378371Hwm3.LJIILIIL, map2, "bitrate_after");
                    C0IQL.LJ(c2378291Hwe.LJ, map2, "index");
                    C0IQL.LJ(c2378371Hwm3.LJJI, map2, "radio_mode");
                    C0IQL.LJI(c2378371Hwm3.LJJIFFI, map2, "last_av_switch_interval");
                    C0IQL.LJI(c2378371Hwm3.LJJII, map2, "last_res_switch_interval");
                    C0IQL.LJ(c2378371Hwm3.LJJIII, map2, "headset");
                    C0IQL.LJ(c2378371Hwm3.LJJIIJ, map2, "bt");
                    C0IQL.LJI(c2378371Hwm3.LJJIIJZLJL, map2, "last_headset_switch_interval");
                    C0IQL.LJ(c2378371Hwm3.LJJIIZ, map2, "power");
                    C0IQL.LJ(c2378371Hwm3.LJJIIZI, map2, "is_charging");
                    C0IQL.LJI(c2378371Hwm3.LJJIJ, map2, "max_av_diff");
                    C0IQL.LJ(c2378371Hwm3.LJJIJIIJI, map2, "is_background");
                    C0IQL.LJI(c2378371Hwm3.LJJIJIIJIL, map2, "last_foreback_switch_interval");
                    long j3 = c2378291Hwe.LJFF;
                    long j4 = -1;
                    if (j3 > 0) {
                        j2 = c2378371Hwm3.LIZ - j3;
                    } else {
                        j2 = -1;
                    }
                    C0IQL.LJI(j2, map2, "first_frame_interval");
                    long j5 = c2378291Hwe.LJI;
                    if (j5 > 0) {
                        j4 = c2378371Hwm3.LIZ - j5;
                    }
                    C0IQL.LJI(j4, map2, "last_event_interval");
                    C0IQL.LJ(c2378371Hwm3.LJIIZILJ, map2, "begin_pos");
                    C0IQL.LJ(c2378371Hwm3.LJIJ, map2, "end_pos");
                    C0IQL.LJ(c2378371Hwm3.LIZLLL, map2, "drop_cnt");
                    long j6 = c2378371Hwm3.LJIILL;
                    if (j6 > 0) {
                        C0IQL.LJI(c2378371Hwm3.LIZ - j6, map2, "last_rebuf_interval");
                    }
                    long j7 = c2378371Hwm3.LJIILLIIL;
                    if (j7 > 0) {
                        C0IQL.LJI(c2378371Hwm3.LIZ - j7, map2, "last_seek_interval");
                    }
                    C0IQL.LJ(c2378371Hwm3.LJIJJLI, map2, "is_abr");
                    C0IQL.LJIIIZ(map2, "quality_desc_before", c2378371Hwm3.LJIL);
                    C0IQL.LJIIIZ(map2, "quality_desc_after", c2378371Hwm3.LJJ);
                    C0IQL.LJ(c2378291Hwe.LJIIIZ, map2, "bad_interlaced");
                    C0IQL.LJI(c2378291Hwe.LJII, map2, "v_duration");
                    C0IQL.LJI(c2378291Hwe.LJIIIIZZ, map2, "a_duration");
                    C0IQL.LJIIIIZZ(map2, "cpu_rate", (float) c2378371Hwm3.LJJIJL);
                    C0IQL.LJIIIIZZ(map2, "cpu_speed", (float) c2378371Hwm3.LJJIJLIJ);
                    C0IQL.LJ(c2378371Hwm3.LJJIL, map2, "power_save_mode");
                    C0IQL.LJIIIIZZ(map2, "battery_current", c2378371Hwm3.LJJIZ);
                    if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                        C0IQL.LJIIIZ(map2, "v_dec_fps_list", c2378371Hwm3.LJIILJJIL);
                        C0IQL.LJIIIZ(map2, "pts_list", c2378371Hwm3.LIZJ);
                        C0IQL.LJIIL(c2378371Hwm3.LJJIJIL, "pause_time_list", map2);
                    }
                    if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                        jSONObject = (JSONObject) map2;
                    } else {
                        jSONObject = new JSONObject((Map) map2);
                    }
                    TransmitHandler transmitHandler = this.b;
                    if (transmitHandler != null && transmitHandler.getLooper() != null) {
                        this.b.post(new Runnable() { // from class: X.1A9Q
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoEventManager.instance.addEventV2(z, jSONObject, "videoplayer_oneevent");
                            }
                        });
                        this.a.LJI = this.d.LIZIZ;
                        if (PlayerSettingCenter.INSTANCE.getEnablePlayerInstanceMonitor()) {
                            C20059413Tx.LIZJ().onEvent("simkitdemo_out_av_sync_event", jSONObject);
                            return;
                        }
                        return;
                    }
                    VideoEventManager.instance.addEventV2(z, jSONObject, "videoplayer_oneevent");
                }

                {
                    this.a = this;
                    this.c = c2378241HwZ2;
                    this.d = c2378371Hwm2;
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "VideoEventOneOutSync$AsyncGetLogDataRunnable_<init>_rHandler");
                    this.b = transmitHandler;
                }
            }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
        }
        LIZIZ();
        this.LIZIZ = new C2378371Hwm();
    }
}
