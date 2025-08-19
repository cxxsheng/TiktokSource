package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640610Oxk {
    public final C641780Ozd LIZ;
    public final C641020OyP LIZIZ;
    public final InterfaceC640650Oxo LIZJ;
    public long LJI;
    public long LJII;
    public boolean LJIILIIL;
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public boolean LJIIJ = true;
    public boolean LJIIJJI = true;
    public boolean LJIIL = true;
    public final AtomicLong LJIILJJIL = new AtomicLong(0);
    public long LJIILL = 0;
    public long LJIILLIIL = 0;
    public long LJIIZILJ = 0;
    public long LJIJ = 0;
    public long LJIJI = 0;
    public int LJIJJ = 0;
    public int LJIJJLI = 0;
    public int LJIL = 0;
    public int LJJ = 0;
    public final ConcurrentHashMap<String, Boolean> LJIIIIZZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Boolean> LJIIIZ = new ConcurrentHashMap<>();

    public final void LJIILIIL() {
        if (this.LJIILIIL) {
            return;
        }
        this.LJIILIIL = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oxj
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b = 0;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str;
                JSONObject jSONObjectLIZ = this.c.LIZ(jCurrentTimeMillis, "rtc_publish_stream");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("error_code", this.b);
                    if (this.c.LIZIZ.LIZ() != null) {
                        C640660Oxp c640660OxpLIZ = this.c.LIZIZ.LIZ();
                        String strLIZJ = c640660OxpLIZ.LIZJ();
                        JSONObject jSONObjectPut = jSONObjectLIZ.put("url", c640660OxpLIZ.LIZLLL());
                        C640610Oxk c640610Oxk = this.c;
                        Config.AudioProfile audioProfile = c640660OxpLIZ.LJIIL;
                        c640610Oxk.getClass();
                        int i = C640630Oxm.LIZJ[audioProfile.ordinal()];
                        String str2 = "";
                        if (i != 1) {
                            if (i != 2) {
                                str = "";
                            } else {
                                str = "HE";
                            }
                        } else {
                            str = "LC";
                        }
                        JSONObject jSONObjectPut2 = jSONObjectPut.put("audio_profile", str).put("meta_video_bitrate", c640660OxpLIZ.LIZJ).put("meta_video_framerate", c640660OxpLIZ.LIZLLL).put("width", c640660OxpLIZ.LIZ).put("height", c640660OxpLIZ.LIZIZ);
                        C640610Oxk c640610Oxk2 = this.c;
                        Config.VideoCodec videoCodec = c640660OxpLIZ.LJFF;
                        c640610Oxk2.getClass();
                        int i2 = C640630Oxm.LIZLLL[videoCodec.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                str2 = "bytevc1";
                            }
                        } else {
                            str2 = "h264";
                        }
                        jSONObjectPut2.put("video_codec", str2).put("live_stream_session_id", strLIZJ);
                    }
                    this.c.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$20", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }

    public final void LJIIIZ() {
        if (this.LJI > 0 && this.LJIIJJI) {
            this.LJIIJJI = false;
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LJI;
            C640690Oxs.LJ(new Runnable() { // from class: X.0Oik
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectLIZ = this.c.LIZ(jCurrentTimeMillis, "rtc_first_local_video");
                    if (jSONObjectLIZ == null) {
                        return;
                    }
                    try {
                        jSONObjectLIZ.put("elapsed", jCurrentTimeMillis2);
                        this.c.LJIIZILJ(jSONObjectLIZ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$5", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                    }
                }
            });
        }
    }

    public final JSONObject LJ() throws JSONException {
        int i = this.LJIL;
        int i2 = this.LJIJJ;
        int i3 = this.LJJ;
        int i4 = this.LJIJJLI;
        this.LJIL = 0;
        this.LJIJJ = 0;
        this.LJJ = 0;
        this.LJIJJLI = 0;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statics", "" + i4 + Constants.ACCEPT_TIME_SEPARATOR_SP + i3 + Constants.ACCEPT_TIME_SEPARATOR_SP + i2 + Constants.ACCEPT_TIME_SEPARATOR_SP + i);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService", "getStaticsMessage", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static String LIZIZ(C640660Oxp c640660Oxp) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("audio_sample_rate", c640660Oxp.LIZ());
            jSONObject.put("audio_channel", c640660Oxp.LJIIJ);
            jSONObject.put("audio_profile", c640660Oxp.LJIIL.toString());
            jSONObject.put("audio_bitrate", c640660Oxp.LJIIJJI);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService", "genMixAudioReportJson", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LJFF(C640880OyB c640880OyB) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c640880OyB.LIZJ);
        sb.append("x");
        sb.append(c640880OyB.LIZLLL);
        sb.append("x");
        sb.append(c640880OyB.LJ);
        sb.append("x");
        sb.append(c640880OyB.LJFF);
        return StringBuilderCache.release(sb);
    }

    public final void LJIIZILJ(JSONObject jSONObject) {
        AVLog.debugTrace(jSONObject);
        InterfaceC640650Oxo interfaceC640650Oxo = this.LIZJ;
        if (interfaceC640650Oxo != null) {
            try {
                if (!"rtc_push_stream".equals(JSONObjectProtectorUtils.getString(jSONObject, "event_key"))) {
                    AVLog.ioi("live_client_monitor_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService", "reportLog", "org/json/JSONException", ProfileManager.VERSION);
                AVLog.ioe("live_client_monitor_log", String.valueOf(e));
            }
            ((C640670Oxq) interfaceC640650Oxo).LJ("live_client_monitor_log", jSONObject);
        }
    }

    public static String LIZJ(C640660Oxp c640660Oxp) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", c640660Oxp.LIZ);
            jSONObject.put("height", c640660Oxp.LIZIZ);
            jSONObject.put("fps", c640660Oxp.LIZLLL);
            jSONObject.put("codec", c640660Oxp.LJFF);
            if (c640660Oxp.LJFF == Config.VideoCodec.BYTEVC1) {
                c640660Oxp.LJI = Config.VideoProfile.MAIN;
            }
            jSONObject.put("video_profile", c640660Oxp.LJI.toString().toLowerCase());
            jSONObject.put("video_bitrate", c640660Oxp.LIZJ);
            jSONObject.put("gop", c640660Oxp.LJ);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService", "genMixVideoReportJson", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZLLL(Map map) throws JSONException {
        String string = "";
        if (map == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Object obj : map.keySet()) {
                C640640Oxn c640640Oxn = (C640640Oxn) map.get(obj);
                if (c640640Oxn != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("user_id", obj).put("recv_video_bitrate", c640640Oxn.LIZ).put("recv_vdecode_fps", c640640Oxn.LIZIZ).put("recv_vrender_fps", c640640Oxn.LIZJ).put("recv_video_loss", c640640Oxn.LIZLLL).put("recv_audio_bitrate", c640640Oxn.LJ).put("recv_audio_delay", c640640Oxn.LJFF).put("recv_audio_loss", c640640Oxn.LJI).put("recv_audio_volume", c640640Oxn.LJII);
                    jSONArray.put(jSONObject);
                }
            }
            string = jSONArray.toString();
            return string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService", "getRemoteStaticsInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return string;
        }
    }

    public final void LJI(final String str, final String str2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Ois
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ = this.d.LIZ(jCurrentTimeMillis, "rtc_engine_api_call");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("engine_api_name", str).put("api_parameter_info", str2);
                    this.d.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$28", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }

    public final void LJIIIIZZ(final int i, final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Orn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ = this.LIZ(jCurrentTimeMillis, "rtc_occur_error");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("error_code", i);
                    jSONObjectLIZ.put("message", str);
                    jSONObjectLIZ.put("rtc_token", this.LIZ.LIZ);
                    this.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$13", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }

    public final void LJIILLIIL(final long j, final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oid
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str2;
                JSONObject jSONObjectLIZ = this.d.LIZ(jCurrentTimeMillis, str);
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    if (j > 0) {
                        str2 = "success";
                    } else {
                        str2 = "failed";
                    }
                    jSONObjectLIZ.put("result", str2);
                    jSONObjectLIZ.put("stat_elapsed", j);
                    this.d.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$9", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.iow("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }

    public final void LJIIJ(final String str, final boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LJI;
        final long j2 = 0;
        if (j != 0) {
            j2 = jCurrentTimeMillis - j;
        }
        if (z) {
            this.LJIIZILJ = jCurrentTimeMillis - this.LJII;
            this.LJIJI = jCurrentTimeMillis - j;
        } else {
            this.LJIILLIIL = jCurrentTimeMillis - this.LJII;
            this.LJIJ = jCurrentTimeMillis - j;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Ork
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str2;
                ConcurrentHashMap<String, Boolean> concurrentHashMap;
                C640610Oxk c640610Oxk = this.e;
                if (z) {
                    str2 = "rtc_first_remote_audio";
                } else {
                    str2 = "rtc_first_remote_video";
                }
                JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis2, str2);
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    if (z) {
                        concurrentHashMap = this.e.LJIIIIZZ;
                    } else {
                        concurrentHashMap = this.e.LJIIIZ;
                    }
                    Boolean bool = Boolean.TRUE;
                    if (concurrentHashMap.containsKey(str)) {
                        bool = concurrentHashMap.get(str);
                    }
                    jSONObjectLIZ.put("remote_rtc_user_id", str).put("elapsed", j2).put("first_joined", bool);
                    concurrentHashMap.put(str, Boolean.FALSE);
                    this.e.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$7", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }

    public final void LJIILL(final String str, final boolean z) {
        final long jCurrentTimeMillis;
        if (this.LJI != 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LJI;
        } else {
            jCurrentTimeMillis = 0;
        }
        if (z) {
            this.LJII = System.currentTimeMillis();
            this.LJIILLIIL = 0L;
            this.LJIIZILJ = 0L;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oio
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str2;
                C640610Oxk c640610Oxk = this.e;
                if (z) {
                    str2 = "rtc_remote_user_joined";
                } else {
                    str2 = "rtc_remote_user_offline";
                }
                JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis2, str2);
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("remote_rtc_user_id", str).put("elapsed", jCurrentTimeMillis);
                    this.e.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$8", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
        if (z) {
            if (!this.LJIIIZ.containsKey(str)) {
                this.LJIIIZ.put(str, Boolean.TRUE);
            }
            if (!this.LJIIIIZZ.containsKey(str)) {
                this.LJIIIIZZ.put(str, Boolean.TRUE);
            }
        }
    }

    public final JSONObject LIZ(long j, String str) throws JSONException {
        String str2;
        String str3;
        try {
            JSONObject jSONObjectPut = new JSONObject().put("version", "1.0.0").put("event_key", str).put("mode", "rtc").put("timestamp", j).put("project_key", this.LIZIZ.LJ).put("report_version", 5).put("product_line", "live").put("sdkParams", this.LIZIZ.LIZLLL).put("rtc_channel_id", this.LIZ.LIZLLL).put("rtc_user_id", this.LIZ.LJFF).put("rtc_type", this.LIZIZ.LJIILJJIL.toString());
            int i = C640630Oxm.LIZIZ[this.LIZIZ.LJIIJ.ordinal()];
            String str4 = "unknown";
            if (i != 1) {
                if (i != 2) {
                    str2 = "unknown";
                } else {
                    str2 = "audio";
                }
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("rtc_interact_type", str2).put("rtc_vendor", this.LIZ.LJI);
            int i2 = C640630Oxm.LIZ[this.LIZIZ.LJIIJJI.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    str4 = "guest";
                }
            } else {
                str4 = "host";
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("rtc_role", str4).put("rtc_version", this.LJFF).put("rtc_sdk_version", this.LIZLLL).put("live_sdk_version", this.LJ).put("rtc_app_channel", this.LIZIZ.LJI).put("rtc_report_id", this.LJIILJJIL.incrementAndGet()).put("mix_type", this.LIZIZ.LJJIJIIJI.toString());
            if (this.LIZIZ.LIZ() != null) {
                str3 = this.LIZIZ.LIZ().LJIILJJIL;
            } else {
                str3 = "";
            }
            return jSONObjectPut3.put("stream_name", str3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService", "ccoml", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.ioe("live_client_monitor_log", String.valueOf(e));
            return null;
        }
    }

    public final void LJIIL(final int i, final String str, final String str2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oih
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ = this.LIZ(jCurrentTimeMillis, "rtc_media_state_changed");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("message", str).put("state", i).put("remote_rtc_user_id", str2);
                    this.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$32", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }

    public final void LJIILJJIL(final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oir
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ = this.e.LIZ(jCurrentTimeMillis, "rtc_engine_api_call");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("engine_api_name", str).put("api_parameter_info", str2).put("message", str3);
                    this.e.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$30", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }

    public void onProviderEvent(final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oje
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ = this.e.LIZ(jCurrentTimeMillis, "rtc_provider_event");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("event_name", str).put("direction", str2).put("message", str3);
                    this.e.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$24", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }

    public C640610Oxk(C641780Ozd c641780Ozd, C641020OyP c641020OyP, InterfaceC640650Oxo interfaceC640650Oxo) {
        this.LIZ = c641780Ozd;
        this.LIZIZ = c641020OyP;
        this.LIZJ = interfaceC640650Oxo;
    }

    public final void LJII(final String str, final String str2, final String str3, final String str4) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oiq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ = this.f.LIZ(jCurrentTimeMillis, "rtc_engine_api_call");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("engine_api_name", str).put("api_parameter_info", str2).put(MiPushCommandMessage.KEY_REASON, str3);
                    String str5 = str4;
                    if (str5 != null) {
                        jSONObjectLIZ.put("stack_trace", str5);
                    }
                    this.f.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$29", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }

    public final void LJIIJJI(final int i, final String str, final String str2, final String str3) {
        this.LJI = System.currentTimeMillis();
        this.LJIILL = 0L;
        this.LJIIZILJ = 0L;
        this.LJIILLIIL = 0L;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oxl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str4 = "";
                JSONObject jSONObjectLIZ = this.f.LIZ(jCurrentTimeMillis, "rtc_join_channel");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    C641020OyP c641020OyP = this.f.LIZIZ;
                    C640880OyB c640880OyB = c641020OyP.LJIILIIL;
                    C640660Oxp c640660OxpLIZ = c641020OyP.LIZ();
                    JSONObject jSONObjectPut = jSONObjectLIZ.put("error_code", i).put("rtc_video_profile", C640610Oxk.LJFF(c640880OyB)).put("account", O.C("", this.f.LIZ.LJ)).put("business_id", O.C("", this.f.LIZIZ.LJJJI));
                    String str5 = str;
                    if (str5 == null) {
                        str5 = "";
                    }
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("rtc_token", str5).put("width", c640880OyB.LIZ).put("height", c640880OyB.LIZIZ).put("fps", c640880OyB.LJ).put("video_bitrate", c640880OyB.LJFF).put("rtc_mix_audio_profile", C640610Oxk.LIZIZ(c640660OxpLIZ)).put("mix_video_profile", C640610Oxk.LIZJ(c640660OxpLIZ));
                    String str6 = str2;
                    if (str6 != null) {
                        str4 = str6;
                    }
                    jSONObjectPut2.put("rtc_app_id", str4).put("message", str3);
                    this.f.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.iow("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
    }
}
