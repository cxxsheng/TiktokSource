package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.log.VideoEventManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Hwp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378401Hwp {
    public float LIZIZ;
    public boolean LIZJ;
    public C2378241HwZ LJFF;
    public int LIZ = CameraPositionSearchWaitTime.DEFAULT;
    public int LIZLLL = Integer.MIN_VALUE;
    public final ReentrantLock LJI = new ReentrantLock();
    public C2378441Hwt LJ = new C2378441Hwt();

    public final void LJFF() {
        this.LJI.lock();
        try {
            if (this.LIZJ) {
                this.LIZJ = false;
                LIZJ(1);
            }
        } finally {
            this.LJI.unlock();
        }
    }

    public final void LIZLLL() {
        C2378241HwZ c2378241HwZ = this.LJFF;
        if (c2378241HwZ != null) {
            InterfaceC2378251Hwa interfaceC2378251Hwa = c2378241HwZ.LIZ;
            if (interfaceC2378251Hwa != null) {
                this.LJ.LJJIIZI.add(Integer.valueOf(interfaceC2378251Hwa.LJIIIZ(67)));
                this.LJ.LJJIIJZLJL.add(Long.valueOf(this.LJFF.LIZ.LIZIZ(68)));
                Map map = this.LJFF.LJJJJL;
                if (map != null) {
                    HashMap map2 = (HashMap) map;
                    Map map3 = (Map) map2.get("bitrate");
                    if (map3 != null) {
                        Integer num = (Integer) map3.get(this.LJFF.LJJJ);
                        if (num == null || num.intValue() == 0) {
                            this.LJ.LJIIIZ.add(-1);
                        } else {
                            this.LJ.LJIIIZ.add(LIZ(num));
                        }
                    }
                    ArrayList arrayList = (ArrayList) map2.get("audio_bitrate");
                    if (arrayList != null && !arrayList.isEmpty()) {
                        if (arrayList.get(0) == null || ((Integer) arrayList.get(0)).intValue() == 0) {
                            this.LJ.LJIL.add(-1);
                        } else {
                            this.LJ.LJIL.add(LIZ((Integer) arrayList.get(0)));
                        }
                    }
                }
            }
            this.LJ.LJJIIZ.add(Float.valueOf(this.LJFF.LJJJJJ));
        }
    }

    public final void LIZIZ() {
        C2378441Hwt c2378441Hwt = this.LJ;
        int i = c2378441Hwt.LIZLLL;
        int i2 = this.LIZ;
        if (i > i2 || c2378441Hwt.LJIILLIIL > i2) {
            if (!c2378441Hwt.LJJIIZI.isEmpty()) {
                this.LJ.LJJIIZI.remove(0);
            }
            if (!this.LJ.LJJIIJZLJL.isEmpty()) {
                this.LJ.LJJIIJZLJL.remove(0);
            }
            if (!this.LJ.LJJIIZ.isEmpty()) {
                this.LJ.LJJIIZ.remove(0);
            }
            if (!this.LJ.LJ.isEmpty()) {
                this.LJ.LJ.remove(0);
            }
            if (!this.LJ.LJFF.isEmpty()) {
                this.LJ.LJFF.remove(0);
            }
            if (!this.LJ.LJI.isEmpty()) {
                this.LJ.LJI.remove(0);
            }
            if (!this.LJ.LJII.isEmpty()) {
                this.LJ.LJII.remove(0);
            }
            if (!this.LJ.LJIIIIZZ.isEmpty()) {
                this.LJ.LJIIIIZZ.remove(0);
            }
            if (!this.LJ.LJIIJ.isEmpty()) {
                this.LJ.LJIIJ.remove(0);
            }
            if (!this.LJ.LJIIIZ.isEmpty()) {
                this.LJ.LJIIIZ.remove(0);
            }
            if (!this.LJ.LJIIJJI.isEmpty()) {
                this.LJ.LJIIJJI.remove(0);
            }
            if (!this.LJ.LJIIL.isEmpty()) {
                this.LJ.LJIIL.remove(0);
            }
            if (!this.LJ.LJIILIIL.isEmpty()) {
                this.LJ.LJIILIIL.remove(0);
            }
            if (!this.LJ.LJIILJJIL.isEmpty()) {
                this.LJ.LJIILJJIL.remove(0);
            }
            if (!this.LJ.LJIILL.isEmpty()) {
                this.LJ.LJIILL.remove(0);
            }
            r2.LIZLLL--;
            if (!this.LJ.LJIIZILJ.isEmpty()) {
                this.LJ.LJIIZILJ.remove(0);
            }
            if (!this.LJ.LJIJ.isEmpty()) {
                this.LJ.LJIJ.remove(0);
            }
            if (!this.LJ.LJIJI.isEmpty()) {
                this.LJ.LJIJI.remove(0);
            }
            if (!this.LJ.LJIJJ.isEmpty()) {
                this.LJ.LJIJJ.remove(0);
            }
            if (!this.LJ.LJIJJLI.isEmpty()) {
                this.LJ.LJIJJLI.remove(0);
            }
            if (!this.LJ.LJIL.isEmpty()) {
                this.LJ.LJIL.remove(0);
            }
            if (!this.LJ.LJJ.isEmpty()) {
                this.LJ.LJJ.remove(0);
            }
            if (!this.LJ.LJJI.isEmpty()) {
                this.LJ.LJJI.remove(0);
            }
            if (!this.LJ.LJJIFFI.isEmpty()) {
                this.LJ.LJJIFFI.remove(0);
            }
            if (!this.LJ.LJJII.isEmpty()) {
                this.LJ.LJJII.remove(0);
            }
            if (!this.LJ.LJJIII.isEmpty()) {
                this.LJ.LJJIII.remove(0);
            }
            if (!this.LJ.LJJIIJ.isEmpty()) {
                this.LJ.LJJIIJ.remove(0);
            }
            C2378441Hwt c2378441Hwt2 = this.LJ;
            c2378441Hwt2.LJIILLIIL--;
        }
    }

    public C2378401Hwp(C2378241HwZ c2378241HwZ) {
        this.LJFF = c2378241HwZ;
    }

    public final Integer LIZ(Integer num) {
        Map map;
        Map map2;
        C2378241HwZ c2378241HwZ = this.LJFF;
        if (c2378241HwZ != null && (map = c2378241HwZ.LJJJJL) != null && (map2 = (Map) map.get("bitrateMapTable")) != null) {
            if (map2.get(num) == null) {
                return -1;
            }
            return (Integer) map2.get(num);
        }
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(int i) {
        C2378441Hwt c2378441Hwt = this.LJ;
        if (c2378441Hwt.LIZLLL == 0 && c2378441Hwt.LJIILLIIL == 0) {
            Map map = this.LJFF.LJJJJL;
            if (map != null) {
                Map map2 = (Map) ((HashMap) map).get("fileKey");
                ArrayList arrayList = new ArrayList();
                if (map2 != null) {
                    for (String str : map2.values()) {
                        if (!str.equals("") && !str.equals("0")) {
                            arrayList.add(str);
                        } else {
                            return;
                        }
                    }
                }
                int i2 = 0;
                while (i2 < arrayList.size()) {
                    String str2 = (String) arrayList.get(i2);
                    i2++;
                    for (int i3 = i2; i3 < arrayList.size(); i3++) {
                        if (str2.equals(arrayList.get(i3))) {
                            return;
                        }
                    }
                }
            } else {
                return;
            }
        }
        this.LJ.LIZ = System.currentTimeMillis();
        C2378441Hwt c2378441Hwt2 = this.LJ;
        c2378441Hwt2.LIZJ = this.LIZLLL;
        C2378241HwZ c2378241HwZ = this.LJFF;
        if (c2378241HwZ != null) {
            c2378441Hwt2.LIZIZ = c2378241HwZ.LJJLIL;
            c2378441Hwt2.LJJIZ = c2378241HwZ.LJJLJLI;
            c2378441Hwt2.LJJJ = c2378241HwZ.LJJLL;
            c2378441Hwt2.LJJIJIIJI = c2378241HwZ.LJIILL;
            c2378441Hwt2.LJJIJIIJIL = c2378241HwZ.LJJI;
            c2378441Hwt2.LJJIL = c2378241HwZ.LJJIJLIJ;
            Map map3 = c2378241HwZ.LJJJJL;
            if (map3 != null) {
                HashMap map4 = (HashMap) map3;
                if (map4.get("bitrateMapTable") != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : ((Map) map4.get("bitrateMapTable")).entrySet()) {
                            jSONObject.put(((Integer) entry.getKey()).toString(), entry.getValue());
                        }
                        this.LJ.LJJIJLIJ = jSONObject;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.log.vid95", "sen11", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                HashMap map5 = (HashMap) map3;
                if (map5.get("video_bitrate") != null) {
                    Iterator it = ((ArrayList) map5.get("video_bitrate")).iterator();
                    while (it.hasNext()) {
                        this.LJ.LJJIJIL.add(it.next());
                    }
                }
                HashMap map6 = (HashMap) map3;
                if (map6.get("audio_bitrate") != null) {
                    Iterator it2 = ((ArrayList) map6.get("audio_bitrate")).iterator();
                    while (it2.hasNext()) {
                        this.LJ.LJJIJL.add(it2.next());
                    }
                }
            }
        }
        final C2378441Hwt c2378441Hwt3 = this.LJ;
        C1C7B.LIZ(new Runnable(this, c2378441Hwt3) { // from class: X.1Hwr
            public CallbackRunnable _d_p;
            public final C2378401Hwp a;
            public final TransmitHandler b;
            public final C2378441Hwt c;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Object map7;
                final JSONObject jSONObject2;
                if (this.a == null) {
                    return;
                }
                C2378441Hwt c2378441Hwt4 = this.c;
                if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                    map7 = new JSONObject();
                } else {
                    map7 = new HashMap();
                }
                C0IQL.LJI(c2378441Hwt4.LIZ, map7, "local_time_ms");
                C0IQL.LJ(c2378441Hwt4.LIZIZ, map7, "is_abr");
                C0IQL.LJIIIZ(map7, "vtype", c2378441Hwt4.LJJIL);
                C0IQL.LJ(c2378441Hwt4.LIZJ, map7, "sample_interval");
                C0IQL.LJ(c2378441Hwt4.LIZLLL, map7, "video_sample_count");
                C0IQL.LJIIL(c2378441Hwt4.LJ, "video_sample_interval", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJFF, "video_network_speed_sampling_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJI, "video_network_speed_sampling_load_types", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJII, "video_network_speed_predict_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIIIIZZ, "video_network_speed_predict_load_types", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIIIZ, "video_play_bitrate_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIIJ, "video_download_bitrate_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIIJJI, "video_download_size_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIIL, "video_download_costtime_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIILIIL, "video_tcpInfo_rtt_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIILJJIL, "video_tcpInfo_lastRecvDate", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIILL, "video_mdl_loader_type", map7);
                C0IQL.LJ(c2378441Hwt4.LJIILLIIL, map7, "audio_sample_count");
                C0IQL.LJIIL(c2378441Hwt4.LJIIZILJ, "audio_sample_interval", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIJ, "audio_network_speed_sampling_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIJI, "audio_network_speed_sampling_load_types", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIJJ, "audio_network_speed_predict_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIJJLI, "audio_network_speed_predict_load_types", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJIL, "audio_play_bitrate_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJ, "audio_download_bitrate_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJI, "audio_download_size_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJIFFI, "audio_download_costtime_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJII, "audio_tcpInfo_rtt_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJIII, "audio_tcpInfo_lastRecvDate", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJIIJ, "audio_mdl_loader_type", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJIIJZLJL, "buffer_len_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJIIZ, "play_speed_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJIIZI, "play_pos_set", map7);
                C0IQL.LJ(c2378441Hwt4.LJJIJ, map7, "index");
                C0IQL.LJIIIZ(map7, "player_sessionid", c2378441Hwt4.LJJIJIIJI);
                C0IQL.LJIIIZ(map7, "video_id", c2378441Hwt4.LJJIJIIJIL);
                C0IQL.LJIIL(c2378441Hwt4.LJJIJIL, "video_bitrate_set", map7);
                C0IQL.LJIIL(c2378441Hwt4.LJJIJL, "audio_bitrate_set", map7);
                C0IQL.LJ(c2378441Hwt4.LJJIZ, map7, "is_multi_dimensions");
                C0IQL.LJ(c2378441Hwt4.LJJJ, map7, "is_multi_dimensions_input");
                if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                    jSONObject2 = (JSONObject) map7;
                } else {
                    jSONObject2 = new JSONObject((Map) map7);
                }
                try {
                    jSONObject2.put("bitrate_map_table", c2378441Hwt4.LJJIJLIJ);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.tt.log.vid95", "tjob", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                TransmitHandler transmitHandler = this.b;
                if (transmitHandler != null && transmitHandler.getLooper() != null) {
                    this.b.post(new Runnable() { // from class: X.1A9O
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            VideoEventManager.instance.addEventV2(true, jSONObject2, "videoplayer_sample");
                        }
                    });
                } else {
                    VideoEventManager.instance.addEventV2(true, jSONObject2, "videoplayer_sample");
                }
            }

            {
                this.a = this;
                this.c = c2378441Hwt3;
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "VideoEventSampleRecord$AsyncGetLogDataRunnable_<init>_rHandler");
                this.b = transmitHandler;
            }
        }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
        C2378441Hwt c2378441Hwt4 = new C2378441Hwt();
        this.LJ = c2378441Hwt4;
        if (i == 0) {
            c2378441Hwt4.LJJIJ = 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(int i, Map map) {
        HashMap map2 = (HashMap) map;
        if (map2.size() > 0 && i <= 1) {
            if (i == 0) {
                String str = (String) map2.get("download_size");
                String str2 = (String) map2.get("download_time");
                String str3 = (String) map2.get("rtt");
                String str4 = (String) map2.get("last_data_recv");
                Object obj = map2.get("mdl_loader_type");
                if (str != null) {
                    this.LJ.LJIIJJI.add(Float.valueOf(Float.parseFloat(str)));
                }
                if (str2 != null) {
                    this.LJ.LJIIL.add(Long.valueOf(Long.parseLong(str2)));
                }
                if (str3 != null) {
                    this.LJ.LJIILIIL.add(Long.valueOf(Long.parseLong(str3)));
                }
                if (str4 != null) {
                    this.LJ.LJIILJJIL.add(Long.valueOf(Long.parseLong(str4)));
                }
                if (obj != null) {
                    this.LJ.LJIILL.add(obj);
                    return;
                }
                return;
            }
            if (i != 1) {
                return;
            }
            String str5 = (String) map2.get("download_size");
            String str6 = (String) map2.get("download_time");
            String str7 = (String) map2.get("rtt");
            String str8 = (String) map2.get("last_data_recv");
            Object obj2 = map2.get("mdl_loader_type");
            if (str5 != null) {
                this.LJ.LJJI.add(Float.valueOf(Float.parseFloat(str5)));
            }
            if (str6 != null) {
                this.LJ.LJJIFFI.add(Long.valueOf(Long.parseLong(str6)));
            }
            if (str7 != null) {
                this.LJ.LJJII.add(Long.valueOf(Long.parseLong(str7)));
            }
            if (str8 != null) {
                this.LJ.LJJIII.add(Long.valueOf(Long.parseLong(str8)));
            }
            if (obj2 == null) {
                return;
            }
            this.LJ.LJJIIJ.add(obj2);
        }
    }
}
