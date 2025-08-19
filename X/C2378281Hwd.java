package X;

import Y.ARunnableS22S0110000_46;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Hwd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378281Hwd {
    public C2378241HwZ LIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJFF;
    public ArrayList<String> LJI;
    public ArrayList<String> LJII;
    public long LJ = -2147483648L;
    public C2378451Hwu LIZIZ = new C2378451Hwu();

    public C2378281Hwd(C2378241HwZ c2378241HwZ) {
        this.LIZ = c2378241HwZ;
    }

    public final void LIZ(String str) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        InterfaceC2378251Hwa interfaceC2378251Hwa;
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2378451Hwu c2378451Hwu = this.LIZIZ;
        long j = c2378451Hwu.LJIIIIZZ;
        if (j > 0) {
            c2378451Hwu.LJIIIZ = jCurrentTimeMillis - j;
        }
        c2378451Hwu.LJIIZILJ = str;
        c2378451Hwu.LJIILLIIL = 0;
        c2378451Hwu.LJIIJJI = jCurrentTimeMillis;
        C2378241HwZ c2378241HwZ = this.LIZ;
        if (c2378241HwZ != null && (interfaceC2378251Hwa = c2378241HwZ.LIZ) != null) {
            c2378451Hwu.LJJIIJZLJL = interfaceC2378251Hwa.LJIIIZ(113);
            C2378451Hwu c2378451Hwu2 = this.LIZIZ;
            if (c2378451Hwu2.LIZ == 0) {
                c2378451Hwu2.LJJIZ = this.LIZ.LIZ.LIZIZ(152);
                this.LIZIZ.LJJJ = this.LIZ.LIZ.LIZIZ(153);
                this.LIZIZ.LJJJI = this.LIZ.LIZ.LJIIIZ(154);
            }
        }
        C2378451Hwu c2378451Hwu3 = this.LIZIZ;
        HashMap map = new HashMap();
        map.put("st", Long.valueOf(c2378451Hwu3.LJIIIIZZ));
        map.put("c", Long.valueOf(c2378451Hwu3.LJIIIZ));
        map.put(MiPushCommandMessage.KEY_REASON, Integer.valueOf(c2378451Hwu3.LIZIZ));
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.log.vid81", "gehis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            int i = this.LIZIZ.LIZ;
            if (i == 0) {
                if (this.LJII == null) {
                    this.LJII = new ArrayList<>();
                }
                this.LJII.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            } else if (i == 1) {
                if (this.LJI == null) {
                    this.LJI = new ArrayList<>();
                }
                this.LJI.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
        if (this.LIZIZ.LJIIIZ < 1000) {
            TTVideoEngineLog.d("VideoEventOneNoRender", "duration less than threshold, abort event");
        } else {
            this.LIZLLL++;
            this.LIZ.LJIILJJIL();
            if (!PlayerSettingCenter.getCloseOneEventReport()) {
                final C2378241HwZ c2378241HwZ2 = this.LIZ;
                final C2378451Hwu c2378451Hwu4 = this.LIZIZ;
                C1C7B.LIZ(new Runnable(this, c2378241HwZ2, c2378451Hwu4) { // from class: X.1Hwk
                    public CallbackRunnable _d_p;
                    public final C2378281Hwd a;
                    public final TransmitHandler b;
                    public final C2378241HwZ c;
                    public final C2378451Hwu d;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        boolean z;
                        Object map2;
                        long j2;
                        JSONObject jSONObject;
                        C2378281Hwd c2378281Hwd = this.a;
                        if (c2378281Hwd == null) {
                            return;
                        }
                        C2378241HwZ c2378241HwZ3 = this.c;
                        if (c2378241HwZ3 != null && c2378241HwZ3.LJJZZIII) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C2378451Hwu c2378451Hwu5 = this.d;
                        if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                            map2 = new JSONObject();
                        } else {
                            map2 = new HashMap();
                        }
                        C0IQL.LJIIIZ(map2, "event_type", "av_norender");
                        if (c2378241HwZ3 != null) {
                            C0IQL.LJIIIZ(map2, "player_sessionid", c2378241HwZ3.LJIILL);
                            C0IQL.LJIIIZ(map2, "sdk_version", c2378241HwZ3.LJIIIIZZ);
                        }
                        C0IQL.LJIIIZ(map2, "r_stage_errcs", c2378451Hwu5.LJIIJ);
                        C0IQL.LJI(c2378451Hwu5.LIZJ, map2, "video_len_before");
                        C0IQL.LJI(c2378451Hwu5.LIZLLL, map2, "audio_len_before");
                        C0IQL.LJI(c2378451Hwu5.LJ, map2, "vlen_dec_before");
                        C0IQL.LJI(c2378451Hwu5.LJFF, map2, "alen_dec_before");
                        C0IQL.LJI(c2378451Hwu5.LJI, map2, "vlen_base_before");
                        C0IQL.LJI(c2378451Hwu5.LJII, map2, "alen_base_before");
                        C0IQL.LJI(c2378451Hwu5.LJIIIZ, map2, "cost_time");
                        C0IQL.LJ(c2378281Hwd.LIZLLL, map2, "index");
                        C0IQL.LJ(c2378451Hwu5.LIZ, map2, "norender_type");
                        C0IQL.LJ(c2378451Hwu5.LIZIZ, map2, MiPushCommandMessage.KEY_REASON);
                        if (c2378241HwZ3 != null) {
                            String str2 = c2378241HwZ3.LJIJ;
                            if (str2 != null && !str2.isEmpty()) {
                                C0IQL.LJIIIZ(map2, "cdn_url", c2378241HwZ3.LJIJ);
                            } else {
                                C0IQL.LJIIIZ(map2, "cdn_url", c2378241HwZ3.LJIILLIIL);
                            }
                            C0IQL.LJIIIZ(map2, "source_type", c2378241HwZ3.LJJII);
                            C0IQL.LJIIIZ(map2, "v", c2378241HwZ3.LJJI);
                            C0IQL.LJIIIZ(map2, "vtype", c2378241HwZ3.LJJIJLIJ);
                            C0IQL.LJIIIZ(map2, "tag", c2378241HwZ3.LJJJIL);
                            C0IQL.LJIIIZ(map2, "subtag", c2378241HwZ3.LJJJJ);
                            C0IQL.LJIIIZ(map2, "codec", c2378241HwZ3.LJJIJ);
                            C0IQL.LJ(c2378241HwZ3.LJJIJIL, map2, "video_codec_nameid");
                            C0IQL.LJ(c2378241HwZ3.LJJIJIIJIL, map2, "audio_codec_nameid");
                            C0IQL.LJ(c2378241HwZ3.LJJIJL, map2, "format_type");
                            C0IQL.LJ(c2378241HwZ3.LJJJJI, map2, "drm_type");
                            C0IQL.LJIIIIZZ(map2, "play_speed", c2378241HwZ3.LJJJJJ);
                            C0IQL.LJ(c2378241HwZ3.LJJZZI, map2, "enable_mdl");
                            C0IQL.LJ(c2378241HwZ3.LJJIII, map2, "video_hw");
                            C0IQL.LJ(c2378241HwZ3.LJJIIJ, map2, "user_hw");
                        }
                        C0IQL.LJI(c2378451Hwu5.LJIIIIZZ, map2, "st");
                        C0IQL.LJI(c2378451Hwu5.LJIIJJI, map2, "et");
                        C0IQL.LJIIIZ(map2, "end_type", c2378451Hwu5.LJIIZILJ);
                        C0IQL.LJIIIZ(map2, "resolution_before", c2378451Hwu5.LJIIL);
                        C0IQL.LJ(c2378451Hwu5.LJIJJ, map2, "radio_mode");
                        C0IQL.LJ(c2378451Hwu5.LJJIIJZLJL, map2, "setvalidsurface_timeout");
                        C0IQL.LJI(c2378451Hwu5.LJIJJLI, map2, "last_av_switch_interval");
                        C0IQL.LJI(c2378451Hwu5.LJIL, map2, "last_res_switch_interval");
                        C0IQL.LJ(c2378451Hwu5.LJJ, map2, "headset");
                        C0IQL.LJ(c2378451Hwu5.LJJI, map2, "bt");
                        C0IQL.LJI(c2378451Hwu5.LJJIFFI, map2, "last_headset_switch_interval");
                        C0IQL.LJ(c2378451Hwu5.LJJII, map2, "is_background");
                        C0IQL.LJI(c2378451Hwu5.LJJIII, map2, "last_foreback_switch_interval");
                        C0IQL.LJI(c2378451Hwu5.LJJIIJ, map2, "last_setsurfacenull_interval");
                        long j3 = c2378281Hwd.LJ;
                        if (j3 > 0) {
                            j2 = c2378451Hwu5.LJIIIIZZ - j3;
                        } else {
                            j2 = -1;
                        }
                        C0IQL.LJI(j2, map2, "first_frame_interval");
                        C0IQL.LJ(c2378451Hwu5.LJIILL, map2, "begin_pos");
                        C0IQL.LJ(c2378451Hwu5.LJIILLIIL, map2, "end_pos");
                        long j4 = c2378451Hwu5.LJIILIIL;
                        if (j4 > 0) {
                            C0IQL.LJI(c2378451Hwu5.LJIIIIZZ - j4, map2, "last_rebuf_interval");
                        }
                        long j5 = c2378451Hwu5.LJIILJJIL;
                        if (j5 > 0) {
                            C0IQL.LJI(c2378451Hwu5.LJIIIIZZ - j5, map2, "last_seek_interval");
                        }
                        C0IQL.LJ(c2378451Hwu5.LJIJ, map2, "is_abr");
                        C0IQL.LJIIIZ(map2, "quality_desc_before", c2378451Hwu5.LJIJI);
                        C0IQL.LJ(c2378281Hwd.LJFF, map2, "bad_interlaced");
                        C0IQL.LJ(c2378451Hwu5.LJJIIZ, map2, "enable_global_mute_feature");
                        C0IQL.LJ(c2378451Hwu5.LJJIIZI, map2, "global_mute");
                        C0IQL.LJIIIIZZ(map2, "cpu_rate", (float) c2378451Hwu5.LJJIJ);
                        C0IQL.LJIIIIZZ(map2, "cpu_speed", (float) c2378451Hwu5.LJJIJIIJI);
                        C0IQL.LJ(c2378451Hwu5.LJJIJIIJIL, map2, "power_save_mode");
                        C0IQL.LJIIIIZZ(map2, "battery_current", c2378451Hwu5.LJJIJIL);
                        C0IQL.LJI(c2378451Hwu5.LJJIJL, map2, "queue_input_buffer_in_start");
                        C0IQL.LJI(c2378451Hwu5.LJJIZ, map2, "queue_input_buffer_in_end");
                        C0IQL.LJI(c2378451Hwu5.LJJIJLIJ, map2, "dequeue_output_buffer_in_start");
                        C0IQL.LJI(c2378451Hwu5.LJJJ, map2, "dequeue_output_buffer_in_end");
                        C0IQL.LJ(c2378451Hwu5.LJJIL, map2, "mc_monitor_queue_in_start");
                        C0IQL.LJ(c2378451Hwu5.LJJJI, map2, "mc_monitor_queue_in_end");
                        if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                            jSONObject = (JSONObject) map2;
                        } else {
                            jSONObject = new JSONObject((Map) map2);
                        }
                        this.b.post(new ARunnableS22S0110000_46(jSONObject, z, 2));
                        if (PlayerSettingCenter.INSTANCE.getEnablePlayerInstanceMonitor()) {
                            C20059413Tx.LIZJ().onEvent("simkitdemo_no_render_event", jSONObject);
                        }
                    }

                    {
                        this.a = this;
                        this.c = c2378241HwZ2;
                        this.d = c2378451Hwu4;
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "VideoEventOneNoRender$AsyncGetLogDataRunnable_<init>_handler");
                        this.b = transmitHandler;
                    }
                }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
            }
        }
        this.LIZIZ = new C2378451Hwu();
    }
}
