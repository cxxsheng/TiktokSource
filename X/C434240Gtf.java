package X;

import O.O;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.texturerender.effect.PureColorDetector;
import com.ss.videoarch.live.LiveIOWrapper;
import com.ss.videoarch.liveplayer.ILiveListener;
import com.ss.videoarch.liveplayer.ILiveSettingBundle;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.log.LiveError;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.x;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.net.InetAddress;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.net.ntp.NTPUDPClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Gtf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434240Gtf extends C434770GuW implements Handler.Callback {
    public static final AtomicLong Ke = new AtomicLong(0);
    public static final AtomicLong Le = new AtomicLong(0);
    public static final AtomicLong Me = new AtomicLong(0);
    public static final AtomicLong Ne = new AtomicLong(0);
    public static final AtomicLong Oe = new AtomicLong(0);
    public static final AtomicLong Pe = new AtomicLong(0);
    public static final AtomicLong Qe = new AtomicLong(0);
    public static final AtomicLong Re = new AtomicLong(0);
    public static final HashMap<String, Integer> Se = new HashMap<>();
    public String A;
    public long A4;
    public int A5;
    public String A6;
    public String A7;
    public int A8;
    public long A9;
    public long Aa;
    public long Ab;
    public List<Long> Ac;
    public long Ad;
    public int Ae;
    public int B;
    public long B4;
    public boolean B5;
    public String B6;
    public String B7;
    public int B8;
    public int B9;
    public long Ba;
    public int Bb;
    public List<Double> Bc;
    public long Bd;
    public int Be;
    public int C;
    public int C1;
    public int C2;
    public int C3;
    public long C4;
    public int C5;
    public String C6;
    public ArrayList<String> C7;
    public int C8;
    public C434250Gtg C9;
    public long Ca;
    public int Cb;
    public List<Integer> Cc;
    public long Cd;
    public int Ce;
    public String D;
    public int D4;
    public boolean D5;
    public boolean D6;
    public boolean D7;
    public int D8;
    public boolean D9;
    public long Da;
    public int Db;
    public int Dc;
    public long Dd;
    public int De;
    public String E;
    public int E4;
    public boolean E5;
    public ILiveSettingBundle E6;
    public boolean E7;
    public int E8;
    public long E9;
    public long Ea;
    public long Eb;
    public int Ec;
    public long Ed;
    public int Ee;
    public String F;
    public int F4;
    public boolean F5;
    public boolean F6;
    public String F7;
    public int F8;
    public long F9;
    public long Fa;
    public ArrayList<Integer> Fb;
    public HashMap<String, Integer> Fc;
    public final AtomicBoolean Fd;
    public List<String> Fe;
    public String G;
    public int G2;
    public int G3;
    public boolean G4;
    public long G5;
    public int G6;
    public String G7;
    public int G8;
    public long G9;
    public long Ga;
    public volatile long Gb;
    public boolean Gc;
    public final ArrayList<JSONObject> Gd;
    public long Ge;
    public String H;
    public boolean H0;
    public int H1;
    public String H2;
    public int H3;
    public boolean H4;
    public boolean H5;
    public int H6;
    public String H7;
    public LinkedBlockingQueue<Integer> H8;
    public int H9;
    public long Ha;
    public volatile long Hb;
    public long Hc;
    public int Hd;
    public JSONObject He;
    public int I;
    public long I4;
    public long I5;
    public int I6;
    public long I7;
    public String I8;
    public long I9;
    public long Ia;
    public String Ib;
    public int Ic;
    public int Id;
    public long Ie;

    /* renamed from: J, reason: collision with root package name */
    public int f1578J;
    public long J4;
    public long J5;
    public int J6;
    public int J7;
    public List<String> J8;
    public long J9;
    public long Ja;
    public float Jb;
    public String Jc;
    public boolean Jd;
    public long Je;
    public int K;
    public String K4;
    public long K5;
    public int K6;
    public int K7;
    public List<String> K8;
    public long K9;
    public int Ka;
    public int Kb;
    public String Kc;
    public int Kd;
    public int L;
    public String L0;
    public int L1;
    public long L4;
    public C434780GuX L5;
    public String L6;
    public String L7;
    public int L8;
    public long L9;
    public int La;
    public int Lb;
    public long Lc;
    public int Ld;
    public int M;
    public long M4;
    public int M5;
    public boolean M6;
    public boolean M7;
    public List<String> M8;
    public long M9;
    public int Ma;
    public int Mb;
    public int Mc;
    public int Md;
    public String N;
    public int N4;
    public final NTPUDPClient N5;
    public int N6;
    public int N7;
    public List<String> N8;
    public long N9;
    public long Na;
    public int Nb;
    public long Nc;
    public String Nd;

    /* renamed from: O, reason: collision with root package name */
    public String f1579O;
    public int O4;
    public InetAddress O5;
    public int O6;
    public int O7;
    public List<String> O8;
    public long O9;
    public long Oa;
    public int Ob;
    public long Oc;
    public float Od;
    public String P;
    public int P0;
    public int P1;
    public String P2;
    public int P3;
    public long P4;
    public C434330Gto P5;
    public boolean P6;
    public String P7;
    public List<String> P8;
    public long P9;
    public long Pa;
    public int Pb;
    public long Pc;
    public float Pd;
    public int Q;
    public long Q4;
    public boolean Q5;
    public int Q6;
    public long Q7;
    public final C434250Gtg Q8;
    public int Q9;
    public long Qa;
    public long Qb;
    public int Qc;
    public int Qd;
    public boolean R;
    public long R4;
    public int R5;
    public int R6;
    public long R7;
    public int R8;
    public int R9;
    public long Ra;
    public int Rb;
    public int Rc;
    public String Rd;
    public String S;
    public long S4;
    public int S5;
    public long S6;
    public long S7;
    public int S8;
    public String S9;
    public long Sa;
    public String Sb;
    public int Sc;
    public String Sd;
    public int T;
    public int T1;
    public long T2;
    public long T4;
    public boolean T5;
    public long T6;
    public long T7;
    public int T8;
    public long T9;
    public long Ta;
    public int Tb;
    public int Tc;
    public int Td;
    public int U;
    public long U4;
    public String U5;
    public String U6;
    public long U7;
    public int U8;
    public long U9;
    public long Ua;
    public String Ub;
    public long Uc;
    public int Ud;
    public int V;
    public int V0;
    public int V1;
    public long V2;
    public int V3;
    public long V4;
    public int V5;
    public int V6;
    public long V7;
    public int V8;
    public long V9;
    public long Va;
    public int Vb;
    public long Vc;
    public String Vd;
    public boolean W;
    public long W4;
    public int W5;
    public boolean W6;
    public long W7;
    public int W8;
    public long W9;
    public long Wa;
    public int Wb;
    public long Wc;
    public String Wd;

    /* renamed from: X, reason: collision with root package name */
    public boolean f1580X;
    public long X4;
    public long X5;
    public boolean X6;
    public long X7;
    public int X8;
    public long X9;
    public long Xa;
    public int Xb;
    public long Xc;
    public int Xd;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f1581Y;
    public long Y4;
    public int Y5;
    public boolean Y6;
    public String Y7;
    public String Y8;
    public long Y9;
    public C434270Gti Ya;
    public int Yb;
    public long Yc;
    public String Yd;
    public String Z;
    public long Z4;
    public int Z5;
    public float Z6;
    public int Z7;
    public boolean Z8;
    public long Z9;
    public int Za;
    public int Zb;
    public long Zc;
    public String Zd;
    public int a;
    public int a5;
    public int a6;
    public long a7;
    public boolean a8;
    public int a9;
    public long aa;
    public int ab;
    public int ac;
    public long ad;
    public String ae;
    public final Context b;
    public boolean b1;
    public float b2;
    public int b4;
    public int b5;
    public int b6;
    public String b7;
    public long b8;
    public long b9;
    public long ba;
    public int bb;
    public String bc;
    public long bd;
    public int be;
    public final TransmitHandler c;
    public int c5;
    public int c6;
    public String c7;
    public long c8;
    public long c9;
    public long ca;
    public int cb;
    public int cc;
    public long cd;
    public final ArrayList<JSONObject> ce;
    public final ILiveListener d;
    public int d5;
    public int d6;
    public String d7;
    public long d8;
    public long d9;
    public long da;
    public String db;
    public String dc;
    public int dd;
    public String de;
    public final C434250Gtg e;
    public int e5;
    public long e6;
    public int e7;
    public long e8;
    public long e9;
    public long ea;
    public long eb;
    public List<String> ec;
    public int ed;
    public long ee;
    public final VideoLiveManager f;
    public int f5;
    public String f6;
    public int f7;
    public long f8;
    public int f9;
    public long fa;
    public long fb;
    public String fc;
    public String fd;
    public long fe;
    public long g;
    public int g1;
    public int g2;
    public long g5;
    public int g6;
    public String g7;
    public long g8;
    public long g9;
    public long ga;
    public String gb;
    public String gc;
    public String gd;
    public long ge;
    public boolean h;
    public long h5;
    public int h6;
    public String h7;
    public long h8;
    public long h9;
    public long ha;
    public int hb;
    public boolean hc;
    public boolean hd;
    public long he;
    public long i;
    public long i5;
    public int i6;
    public String i7;
    public int i8;
    public String i9;
    public long ia;
    public long ib;
    public int ic;
    public final List<Long> id;
    public long ie;
    public String j;
    public long j5;
    public int j6;
    public boolean j7;
    public long j8;
    public String j9;
    public long ja;
    public int jb;
    public int jc;
    public int jd;
    public long je;
    public String k;
    public int k4;
    public boolean k5;
    public int k6;
    public boolean k7;
    public long k8;
    public String k9;
    public long ka;
    public int kb;
    public long kc;
    public int kd;
    public long ke;
    public String l;
    public int l4;
    public int l5;
    public String l6;
    public JSONObject l7;
    public long l8;
    public int l9;
    public long la;
    public int lb;
    public long lc;
    public int ld;
    public long le;

    /* renamed from: m, reason: collision with root package name */
    public String f1582m;
    public int m4;
    public int m5;
    public int m6;
    public JSONObject m7;
    public int m8;
    public int m9;
    public long ma;
    public String mb;
    public int mc;
    public int md;

    /* renamed from: me, reason: collision with root package name */
    public long f1583me;
    public String n;
    public float n4;
    public int n5;
    public ArrayList<Long> n6;
    public JSONObject n7;
    public int n8;
    public final int n9;
    public long na;
    public String nb;
    public long nc;
    public float nd;
    public long ne;
    public JSONObject o;
    public int o3;
    public int o4;
    public int o5;
    public ArrayList<Long> o6;
    public int o7;
    public int o8;
    public boolean o9;
    public long oa;
    public long ob;
    public int oc;
    public int od;
    public long oe;
    public String p;
    public int p1;
    public float p2;
    public String p4;
    public int p5;
    public ArrayList<Long> p6;
    public JSONObject p7;
    public int p8;
    public int p9;
    public long pa;
    public int pb;
    public int pc;
    public long pd;
    public long pe;
    public String q;
    public String q4;
    public int q5;
    public ArrayList<Long> q6;
    public int q7;
    public int q8;
    public int q9;
    public long qa;
    public long qb;
    public int qc;
    public long qd;
    public int qe;
    public String r;
    public String r4;
    public long r5;
    public ArrayList<Integer> r6;
    public final String r7;
    public int r8;
    public String r9;
    public long ra;
    public long rb;
    public String rc;
    public boolean rd;
    public long re;
    public String s;
    public String s4;
    public long s5;
    public long s6;
    public final String s7;
    public int s8;
    public Map<String, String> s9;
    public long sa;
    public int sb;
    public int sc;
    public long sd;
    public long se;

    /* renamed from: t, reason: collision with root package name */
    public String f1584t;
    public String t4;
    public long t5;
    public String t6;
    public String t7;
    public int t8;
    public String t9;
    public long ta;
    public int tb;
    public int tc;
    public long td;
    public long te;
    public boolean u;
    public int u1;
    public float u2;
    public String u4;
    public long u5;
    public String u6;
    public String u7;
    public int u8;
    public int u9;
    public long ua;
    public long ub;
    public long uc;
    public int ud;
    public final Queue<PureColorDetector.DetectResult> ue;
    public String v;
    public int v1;
    public int v2;
    public String v4;
    public long v5;
    public JSONObject v6;
    public String v7;
    public int v8;
    public int v9;
    public long va;
    public long vb;
    public JSONObject vc;
    public long vd;
    public boolean ve;
    public boolean w;
    public String w4;
    public long w5;
    public ArrayList<Integer> w6;
    public boolean w7;
    public List<String> w8;
    public float w9;
    public long wa;
    public final int wb;
    public List<Long> wc;
    public long wd;
    public String we;
    public long x;
    public int x1;
    public int x2;
    public int x4;
    public long x5;
    public ArrayList<Integer> x6;
    public String x7;
    public LinkedBlockingQueue<Long> x8;
    public int x9;
    public long xa;
    public final int xb;
    public List<Long> xc;
    public boolean xd;
    public int xe;
    public String y;
    public int y1;
    public int y2;
    public int y4;
    public int y5;
    public ArrayList<Long> y6;
    public boolean y7;
    public int y8;
    public int y9;
    public long ya;
    public String yb;
    public List<Long> yc;
    public int yd;
    public int ye;
    public int z;
    public long z4;
    public int z5;
    public String z6;
    public String z7;
    public long z8;
    public int z9;
    public long za;
    public String zb;
    public List<Long> zc;
    public long zd;
    public int ze;

    public final void LJIL() {
        this.E5 = true;
    }

    public final void LJJ() {
        this.F5 = true;
    }

    public final void LJJIFFI() {
        this.D5 = true;
    }

    public final boolean LJJIJLIJ() {
        return this.H5;
    }

    public final boolean LJJIL() {
        return this.w;
    }

    public final boolean LJJJI() {
        return this.k5;
    }

    public final JSONObject LJIILL() {
        if (this.Be == 1) {
            return LJIJ();
        }
        this.f.getVideoCodecType();
        this.f.getIpFromPlayer();
        float volume = this.f.getVolume();
        float maxVolume = this.f.getMaxVolume();
        float f = maxVolume != 0.0f ? volume / maxVolume : -1.0f;
        boolean z = this.H0;
        if ("bytevc2".equals(this.Z)) {
            z = false;
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("trans_tpl", this.f.getCurrentTransmittedTemplateName()).put("report_version", "5").put("live_sdk_version", "1.10.236.10-aweme").put("product_line", "live").put("client_timestamp", System.currentTimeMillis());
            String str = this.v;
            String str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            if (str == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("player_sdk_version", str);
            String str3 = this.q;
            if (str3 == null) {
                str3 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("project_key", str3);
            String str4 = this.j;
            if (str4 == null) {
                str4 = "none";
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("live_stream_enter_method", str4);
            String str5 = this.k;
            if (str5 == null) {
                str5 = "none";
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("live_stream_enter_action", str5);
            String str6 = this.l;
            if (str6 == null) {
                str6 = "none";
            }
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("live_stream_enter_method_subtag", str6);
            String str7 = this.r;
            if (str7 != null) {
                str2 = str7;
            }
            JSONObject jSONObjectPut7 = jSONObjectPut6.put("cdn_play_url", str2);
            String str8 = this.f1584t;
            if (str8 == null) {
                str8 = "none";
            }
            JSONObject jSONObjectPut8 = jSONObjectPut7.put("cdn_ip", str8).put("request_url", this.r9).put("ip_from_player_core", this.u ? 1 : 0).put("is_preview", this.w ? 1 : 0).put("open_dns_optimizer", this.R ? 1 : 0).put("hit_node_optimize", this.W ? 1 : 0).put("evaluator_symbol", this.S).put("lss_response_cost", this.T).put("lss_first_response_cost", this.U).put("lss_response_status_code", this.V).put("remote_sorted", this.f1580X ? 1 : 0).put("common_tag", this.f1582m).put("codec_type", this.Z).put("codec_name", this.L0).put("hardware_decode", z ? 1 : 0).put("sharp", this.D5 ? 1 : 0).put("enable_skip_on_buffering_end", this.g1).put("enable_latency_network_adapt", this.V0).put("enable_hurry", this.b1 ? 1 : 0).put("hurry_time", this.p1).put("hurry_type", this.u1).put("hurry_interval", this.v1).put("hurry_once_max", this.x1).put("hurry_cache_type", this.C1).put("hurry_skip_start", this.y1).put("hurry_stop_type", this.u2).put("min_buffer_stop_drop", this.v2).put("max_drop_frame_time_cost", this.x2).put("enable_fix_pts_shift", this.y2).put("hurry_delay_inc_threshold", this.C2).put("catch_speed", new DecimalFormat("0.00").format(this.b2)).put("slow_play_time", this.g2).put("slow_speed", new DecimalFormat("0.00").format(this.p2)).put("first_screen", this.G4 ? 1 : 0).put("enable_httpDns", this.F6 ? 1 : 0).put("enable_ntp", this.V5).put("enable_media_codec_async", this.G6).put("default_codec_id", this.H6).put("url_ability", this.L6).put("max_cache_seconds", this.N6).put("enable_fast_open", this.Q6).put("enable_mdl", this.Y5).put("enable_p2p", this.Z5).put("p2p_loader_type", this.c6).put("used_p2p", this.a6);
            String str9 = this.f6;
            if (str9 == null) {
                str9 = "none";
            }
            JSONObject jSONObjectPut9 = jSONObjectPut8.put("mdl_version", str9).put("enable_mdl_proto", this.g6).put("enable_low_latency_flv", this.v8).put("open_strategy_sdk", this.Kb).put("enable_strategy_node_opt", this.Lb).put("enable_strategy_httpDNS", this.Mb).put("enable_strategy_httpDNS_by_localDNS_timeout", this.Nb).put("enable_strategy_ipv6", this.Ob).put("hit_strategy_opt", this.Rb);
            String str10 = this.e.LLILLL;
            if (str10 == null) {
                str10 = "none";
            }
            JSONObject jSONObjectPut10 = jSONObjectPut9.put("dns_ip", str10).put("in_main_looper", this.R6).put("start_play_buffer_threshold", this.T2).put("buffering_start_idl_time", this.o4).put("enable_change_start_play_buffer_advance", this.k4).put("fast_open_gop_cache", this.C3).put("used_predict_gop_cache", this.G3).put("buffering_end_ignore_video", this.H3).put("start_direct_after_prepared", this.P3).put("check_buffering_end_advance", this.V3).put("channel_id", this.e.LLIIJLIL).put("sei_delay", this.e.LLIIII).put("sei_source", this.e.LLIIIZ).put("sub_scene", this.e.LLIILZL).put("chip_board", this.r7).put("chip_hardware", this.s7).put("width", this.h6).put("height", this.i6).put("settings_info", this.t7).put("ttnet_nqe_info", this.u7).put("play_format", this.M7 ? "llash" : this.u4).put("play_protocol", this.c7).put("protocol_downgraded", this.f7).put("protocol_degrade_reason", this.g7).put("url_set_method", this.f.getUrlSettingMethod()).put("enable_resolution_auto_degrade", this.w7 ? 1 : 0).put("has_abr_info", this.y7).put("quic_load_succ", this.e7).put("link_info", this.P).put("used_texturerender", this.Y6 ? 1 : 0).put("settings_res", this.z7).put("start_up_res", this.B7).put("is_too_large_av_diff", this.e.LLLLIL).put("stall_retry_time_interval", this.G5).put("is_too_large_av_diff", this.e.LLLLIL);
            VideoLiveManager videoLiveManager = this.f;
            JSONObject jSONObjectPut11 = jSONObjectPut10.put("enable_rtc_play", videoLiveManager != null ? videoLiveManager.getEnableRtsPlay() : 0).put("enable_rts_quic", this.T8).put("enable_mini_sdp", this.S8).put("rtc_play_fallback", this.U8).put("fallback_type", this.f9).put("mute_audio", this.v9).put("player_volume_setting", this.w9).put("enable_liveio_play", this.b6).put("liveio_play", this.Za).put("liveio_p2p", this.ab).put("liveio_p2p_upload", this.d6).put("liveio_demuxer", this.bb).put("liveio_rtm_vmtp", this.cb).put("liveio_prepare_spent", this.e6).put("enable_pcdn_rts", this.hb).put("pcdn_rts_sdk_available", this.ib).put("pcdn_rts_play", 0).put("timer_version", this.q8).put("is_background", this.Cb).put("duration_of_start_auto_speed", this.o3).put("redirect_ip", this.Ib).put("request_id", this.t9).put("backup_to_origin", this.Zb).put("enable_strategy_performance_optimization", this.Pb).put("strategy_start_up_delay", this.Qb).put("udp_probe_result", this.cc).put("udp_probe_info", this.dc).put("quic_fallback_tcp", this.ac).put("enable_global_volume_balance", this.l4).put("volume_balance_type", this.m4).put("volume_balance_targetlufs", this.n4).put("enable_strategy_trans_params", this.Tb).put("enable_use_pty", this.Xb).put("enable_start_init_pty", this.Yb).put("external_res", this.A7).put("enable_lower_res", this.D7 ? 1 : 0).put("enable_low_res_startplay", this.E7 ? 1 : 0).put("volume_setting", f).put("cert_verify_failed", this.e.LLJJJIL).put("cert_verify_detail", this.e.LLJJJJ).put("redirect_url", this.e.LLJJJJJIL).put("enable_preplay_smooth_switch", this.Gc).put("live_stream_strategy_startup_bitrate_predict", this.Jc).put("live_stream_strategy_smooth_switch_probe_bitrate", this.Kc).put("liveplayer_hash_code", this.f.getHashCode()).put("sei_ver", this.e.LLIIJI).put("fallback_from_hdr_to_sdr", this.dd).put("cae_category", this.ud).put("is_preplay", this.f.getPreplayType() != 0 ? 1 : 0).put("preplay_type", this.f.getPreplayType()).put("transport_type", this.v4).put("biz_session_id", TextUtils.isEmpty(this.t4) ? "none" : this.t4).put("scene_tags", this.o).put("business_type", this.p).put("pcdn_isolation_name", this.mb).put("multipath_network_type", this.ob).put("unstable_network_status", VideoLiveManager.sNetworkStatus).put("device_policy_ids", this.we);
            if (this.Ic == 1) {
                jSONObjectPut11.put("dynamic_open_texturerender", 1);
            }
            if (!this.F7.equals("none")) {
                jSONObjectPut11.put("abr_default_res", this.F7);
            }
            ArrayList<Integer> arrayList = this.Fb;
            if (arrayList != null && !arrayList.isEmpty()) {
                jSONObjectPut11.put("ab_group_id", new JSONArray((Collection) this.Fb));
            }
            if (this.b6 == 1) {
                jSONObjectPut11.put("liveio_error_msg", this.db);
                jSONObjectPut11.put("liveio_version", this.gb);
            }
            if (LJJIZ()) {
                jSONObjectPut11.put("rtc_get_width", this.f.getVideoWidth());
                jSONObjectPut11.put("rtc_get_height", this.f.getVideoHeight());
            }
            jSONObjectPut11.put("live_stream_session_id", this.q4);
            jSONObjectPut11.put("live_vv_session_id", this.s4);
            if (this.z7.equals("auto")) {
                jSONObjectPut11.put("auto_res", this.G7);
            }
            if (this.f.getEnableTexturerender() == 1) {
                jSONObjectPut11.put("texturerender_error", this.V6);
            }
            if (this.f.getEnableSR() == 1 && this.f.getEnableTexturerender() == 1 && this.f.getSRUsed()) {
                float sRScaleFloatType = this.f.getSRScaleFloatType();
                jSONObjectPut11.put("sr_width", (int) (this.h6 * sRScaleFloatType));
                jSONObjectPut11.put("sr_height", (int) (this.i6 * sRScaleFloatType));
                this.W6 = true;
            } else {
                jSONObjectPut11.put("sr_width", this.h6).put("sr_height", this.i6);
            }
            VideoLiveManager videoLiveManager2 = this.f;
            if (videoLiveManager2.mEnableGaussicanBlur == 1 && videoLiveManager2.isUsedEffect(10)) {
                jSONObjectPut11.put("used_gaussican_blur", 1);
                jSONObjectPut11.put("gaussican_blur_strength", this.Jb);
            }
            VideoLiveManager videoLiveManager3 = this.f;
            if (videoLiveManager3.mEnableLutFilter == 1 && videoLiveManager3.isUsedEffect(2)) {
                jSONObjectPut11.put("used_lut_filter", 1);
            }
            if (this.f.getEnableSharpen() == 1 && this.f.getEnableTexturerender() == 1 && this.f.isUsedSharpen()) {
                this.X6 = true;
            }
            if (this.w7 || this.y7) {
                jSONObjectPut11.put("abr_strategy", this.x7).put("default_res_bitrate", this.J7).put("stall_count_rad", this.Z7);
            }
            String str11 = this.u4;
            if (str11 != null && TextUtils.equals(str11, "cmaf")) {
                jSONObjectPut11.put("cmaf_audio_min_seq_no", this.e.LJJIZ).put("cmaf_video_min_seq_no", this.e.LJJIL).put("cmaf_audio_max_seq_no", this.e.LJJJI).put("cmaf_video_max_seq_no", this.e.LJJJ).put("cmaf_audio_req_seq_no", this.e.LJJJJ).put("cmaf_video_req_seq_no", this.e.LJJJIL).put("cmaf_audio_hit_push", this.e.LJJJJI).put("cmaf_video_hit_push", this.e.LJJJJIZL).put("cmaf_mpd_cached", this.e.LJJJJJ);
            }
            if (TextUtils.equals(this.c7, "quic") || TextUtils.equals(this.c7, "h2q")) {
                jSONObjectPut11.put("quic_report_cctk_frame_data", this.e.LLLFFI);
            }
            if (TextUtils.equals(this.c7, "quic") || TextUtils.equals(this.c7, "quicu") || TextUtils.equals(this.c7, "h2q") || TextUtils.equals(this.c7, "h2qu")) {
                jSONObjectPut11.put("quic_config_cached", this.e.LLJJI).put("quic_CHLO_count", this.e.LLJJIII).put("quic_connection_id", this.e.LLJJJ);
            }
            if (TextUtils.equals(this.c7, "h2") || TextUtils.equals(this.c7, "h2q") || TextUtils.equals(this.c7, "h2qu")) {
                jSONObjectPut11.put("h2_context_start_cost", this.e.LLJJL);
                jSONObjectPut11.put("h2_reused", this.e.LLJJLIIIJLLLLLLLZ);
                jSONObjectPut11.put("h2_race_result", this.e.LLJILJIL);
                jSONObjectPut11.put("h2_negotiate_protocol", this.e.LLJI);
                jSONObjectPut11.put("h2_push_url_list", this.e.LLJIJIL);
                jSONObjectPut11.put("h2_pushed_stream_count", this.e.LLJILJILJ);
            }
            if (this.f.mEnableRadioLiveDisableRender == 1) {
                jSONObjectPut11.put("disable_video_render", this.u9);
            }
            int i = this.O6;
            if (i > 0) {
                jSONObjectPut11.put("tsl_timeshift", i);
            }
            Map<String, String> map = this.s9;
            if (map != null) {
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, String> next = it.next();
                    if (next.getKey().equals("Host")) {
                        jSONObjectPut11.put("headers_host", next.getValue().replace(" ", ""));
                        break;
                    }
                }
            }
            int i2 = this.y9;
            if (i2 != -1) {
                jSONObjectPut11.put("fcdn_res_type", i2);
            }
            int i3 = this.z9;
            if (i3 != -1) {
                jSONObjectPut11.put("fcdn_trans_strategy", i3);
            }
            if (!TextUtils.isEmpty(this.c7) && (this.c7.equals("quic") || this.c7.equals("quicu") || this.c7.equals("h2q") || this.c7.equals("h2qu"))) {
                jSONObjectPut11.put("ttquic_sdk_version", this.e.LLIZ);
                jSONObjectPut11.put("quic_rej_count", this.e.LLJ);
                jSONObjectPut11.put("quic_rej_reasons", this.e.LLIZLLLIL);
            }
            if (TextUtils.equals(this.u4, "cmaf")) {
                LJLL(jSONObjectPut11);
            }
            if (this.I4 != 0) {
                jSONObjectPut11.put("play_time_axis", System.currentTimeMillis() - this.I4);
            } else {
                jSONObjectPut11.put("play_time_axis", -1);
            }
            int i4 = this.Ud;
            if (i4 != -1) {
                jSONObjectPut11.put("reporting_priority", i4);
            }
            if (this.ye != 1) {
                jSONObjectPut11.put("protocol_downgraded", this.f7).put("push_client_sdk_version", this.D).put("push_client_platform", this.E).put("push_client_os_version", this.F).put("push_client_model", this.G).put("push_client_start_time", this.H).put("push_client_is_hardware_encode", this.I).put("push_client_min_bitrate", this.f1578J).put("push_client_max_bitrate", this.K).put("push_client_default_bitrate", this.L).put("push_client_push_protocol", this.N).put("push_client_qid", this.f1579O).put("push_client_hit_node_optimize", this.M);
            }
            return jSONObjectPut11;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "ccoml", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x080e A[Catch: JSONException -> 0x0acc, TRY_ENTER, TryCatch #11 {JSONException -> 0x0acc, blocks: (B:62:0x0121, B:64:0x0138, B:67:0x014f, B:69:0x0157, B:73:0x0176, B:75:0x017a, B:77:0x019d, B:83:0x01b4, B:85:0x01da, B:87:0x01e6, B:88:0x01f7, B:89:0x01fa, B:91:0x0204, B:96:0x0219, B:98:0x0226, B:99:0x0239, B:127:0x080e, B:131:0x081e, B:135:0x082e, B:139:0x083e, B:156:0x0aa0), top: B:450:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x081e A[Catch: JSONException -> 0x0acc, TRY_ENTER, TryCatch #11 {JSONException -> 0x0acc, blocks: (B:62:0x0121, B:64:0x0138, B:67:0x014f, B:69:0x0157, B:73:0x0176, B:75:0x017a, B:77:0x019d, B:83:0x01b4, B:85:0x01da, B:87:0x01e6, B:88:0x01f7, B:89:0x01fa, B:91:0x0204, B:96:0x0219, B:98:0x0226, B:99:0x0239, B:127:0x080e, B:131:0x081e, B:135:0x082e, B:139:0x083e, B:156:0x0aa0), top: B:450:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x082e A[Catch: JSONException -> 0x0acc, TRY_ENTER, TryCatch #11 {JSONException -> 0x0acc, blocks: (B:62:0x0121, B:64:0x0138, B:67:0x014f, B:69:0x0157, B:73:0x0176, B:75:0x017a, B:77:0x019d, B:83:0x01b4, B:85:0x01da, B:87:0x01e6, B:88:0x01f7, B:89:0x01fa, B:91:0x0204, B:96:0x0219, B:98:0x0226, B:99:0x0239, B:127:0x080e, B:131:0x081e, B:135:0x082e, B:139:0x083e, B:156:0x0aa0), top: B:450:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x083e A[Catch: JSONException -> 0x0acc, TRY_ENTER, TryCatch #11 {JSONException -> 0x0acc, blocks: (B:62:0x0121, B:64:0x0138, B:67:0x014f, B:69:0x0157, B:73:0x0176, B:75:0x017a, B:77:0x019d, B:83:0x01b4, B:85:0x01da, B:87:0x01e6, B:88:0x01f7, B:89:0x01fa, B:91:0x0204, B:96:0x0219, B:98:0x0226, B:99:0x0239, B:127:0x080e, B:131:0x081e, B:135:0x082e, B:139:0x083e, B:156:0x0aa0), top: B:450:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0a36  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0a38 A[Catch: JSONException -> 0x174c, TRY_ENTER, TryCatch #10 {JSONException -> 0x174c, blocks: (B:65:0x0149, B:70:0x0168, B:79:0x01a6, B:94:0x020f, B:101:0x0241, B:105:0x0280, B:109:0x048b, B:113:0x049d, B:117:0x0627, B:121:0x0637, B:125:0x0804, B:129:0x0813, B:133:0x0823, B:137:0x0833, B:141:0x0843, B:145:0x092d, B:150:0x0a3e, B:154:0x0a7c, B:159:0x0acf, B:149:0x0a38), top: B:448:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0a79  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0a7b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0aa0 A[Catch: JSONException -> 0x0acc, TRY_ENTER, TRY_LEAVE, TryCatch #11 {JSONException -> 0x0acc, blocks: (B:62:0x0121, B:64:0x0138, B:67:0x014f, B:69:0x0157, B:73:0x0176, B:75:0x017a, B:77:0x019d, B:83:0x01b4, B:85:0x01da, B:87:0x01e6, B:88:0x01f7, B:89:0x01fa, B:91:0x0204, B:96:0x0219, B:98:0x0226, B:99:0x0239, B:127:0x080e, B:131:0x081e, B:135:0x082e, B:139:0x083e, B:156:0x0aa0), top: B:450:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0b12 A[Catch: JSONException -> 0x174a, TryCatch #9 {JSONException -> 0x174a, blocks: (B:170:0x0b04, B:171:0x0b12, B:179:0x0b5e, B:187:0x0b8d, B:189:0x0b91, B:190:0x0b98, B:192:0x0b9c, B:197:0x0bb7, B:199:0x0bd1, B:208:0x0be7, B:210:0x0c16, B:211:0x0c56, B:213:0x0c70, B:214:0x0c75, B:266:0x0ee5, B:268:0x0ee9, B:269:0x0f00, B:273:0x0f20, B:275:0x0f24, B:276:0x0f36, B:278:0x0f4c, B:285:0x0ff7, B:290:0x1005, B:279:0x0f57, B:281:0x0f61, B:282:0x0f65, B:283:0x0f6c, B:284:0x0f71, B:265:0x0ed9, B:194:0x0ba4, B:196:0x0bb0, B:186:0x0b7f, B:178:0x0b50, B:181:0x0b62, B:182:0x0b66, B:184:0x0b6c, B:162:0x0ae0, B:163:0x0ae9, B:165:0x0aef, B:257:0x0e98, B:259:0x0e9c, B:261:0x0ea4, B:262:0x0ecb, B:173:0x0b35, B:174:0x0b39, B:176:0x0b3f), top: B:441:0x0ae0, inners: #5, #6, #7, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b91 A[Catch: JSONException -> 0x174a, TryCatch #9 {JSONException -> 0x174a, blocks: (B:170:0x0b04, B:171:0x0b12, B:179:0x0b5e, B:187:0x0b8d, B:189:0x0b91, B:190:0x0b98, B:192:0x0b9c, B:197:0x0bb7, B:199:0x0bd1, B:208:0x0be7, B:210:0x0c16, B:211:0x0c56, B:213:0x0c70, B:214:0x0c75, B:266:0x0ee5, B:268:0x0ee9, B:269:0x0f00, B:273:0x0f20, B:275:0x0f24, B:276:0x0f36, B:278:0x0f4c, B:285:0x0ff7, B:290:0x1005, B:279:0x0f57, B:281:0x0f61, B:282:0x0f65, B:283:0x0f6c, B:284:0x0f71, B:265:0x0ed9, B:194:0x0ba4, B:196:0x0bb0, B:186:0x0b7f, B:178:0x0b50, B:181:0x0b62, B:182:0x0b66, B:184:0x0b6c, B:162:0x0ae0, B:163:0x0ae9, B:165:0x0aef, B:257:0x0e98, B:259:0x0e9c, B:261:0x0ea4, B:262:0x0ecb, B:173:0x0b35, B:174:0x0b39, B:176:0x0b3f), top: B:441:0x0ae0, inners: #5, #6, #7, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0ba4 A[Catch: JSONException -> 0x174a, TryCatch #9 {JSONException -> 0x174a, blocks: (B:170:0x0b04, B:171:0x0b12, B:179:0x0b5e, B:187:0x0b8d, B:189:0x0b91, B:190:0x0b98, B:192:0x0b9c, B:197:0x0bb7, B:199:0x0bd1, B:208:0x0be7, B:210:0x0c16, B:211:0x0c56, B:213:0x0c70, B:214:0x0c75, B:266:0x0ee5, B:268:0x0ee9, B:269:0x0f00, B:273:0x0f20, B:275:0x0f24, B:276:0x0f36, B:278:0x0f4c, B:285:0x0ff7, B:290:0x1005, B:279:0x0f57, B:281:0x0f61, B:282:0x0f65, B:283:0x0f6c, B:284:0x0f71, B:265:0x0ed9, B:194:0x0ba4, B:196:0x0bb0, B:186:0x0b7f, B:178:0x0b50, B:181:0x0b62, B:182:0x0b66, B:184:0x0b6c, B:162:0x0ae0, B:163:0x0ae9, B:165:0x0aef, B:257:0x0e98, B:259:0x0e9c, B:261:0x0ea4, B:262:0x0ecb, B:173:0x0b35, B:174:0x0b39, B:176:0x0b3f), top: B:441:0x0ae0, inners: #5, #6, #7, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0bb0 A[Catch: JSONException -> 0x174a, TryCatch #9 {JSONException -> 0x174a, blocks: (B:170:0x0b04, B:171:0x0b12, B:179:0x0b5e, B:187:0x0b8d, B:189:0x0b91, B:190:0x0b98, B:192:0x0b9c, B:197:0x0bb7, B:199:0x0bd1, B:208:0x0be7, B:210:0x0c16, B:211:0x0c56, B:213:0x0c70, B:214:0x0c75, B:266:0x0ee5, B:268:0x0ee9, B:269:0x0f00, B:273:0x0f20, B:275:0x0f24, B:276:0x0f36, B:278:0x0f4c, B:285:0x0ff7, B:290:0x1005, B:279:0x0f57, B:281:0x0f61, B:282:0x0f65, B:283:0x0f6c, B:284:0x0f71, B:265:0x0ed9, B:194:0x0ba4, B:196:0x0bb0, B:186:0x0b7f, B:178:0x0b50, B:181:0x0b62, B:182:0x0b66, B:184:0x0b6c, B:162:0x0ae0, B:163:0x0ae9, B:165:0x0aef, B:257:0x0e98, B:259:0x0e9c, B:261:0x0ea4, B:262:0x0ecb, B:173:0x0b35, B:174:0x0b39, B:176:0x0b3f), top: B:441:0x0ae0, inners: #5, #6, #7, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0bd1 A[Catch: JSONException -> 0x174a, TryCatch #9 {JSONException -> 0x174a, blocks: (B:170:0x0b04, B:171:0x0b12, B:179:0x0b5e, B:187:0x0b8d, B:189:0x0b91, B:190:0x0b98, B:192:0x0b9c, B:197:0x0bb7, B:199:0x0bd1, B:208:0x0be7, B:210:0x0c16, B:211:0x0c56, B:213:0x0c70, B:214:0x0c75, B:266:0x0ee5, B:268:0x0ee9, B:269:0x0f00, B:273:0x0f20, B:275:0x0f24, B:276:0x0f36, B:278:0x0f4c, B:285:0x0ff7, B:290:0x1005, B:279:0x0f57, B:281:0x0f61, B:282:0x0f65, B:283:0x0f6c, B:284:0x0f71, B:265:0x0ed9, B:194:0x0ba4, B:196:0x0bb0, B:186:0x0b7f, B:178:0x0b50, B:181:0x0b62, B:182:0x0b66, B:184:0x0b6c, B:162:0x0ae0, B:163:0x0ae9, B:165:0x0aef, B:257:0x0e98, B:259:0x0e9c, B:261:0x0ea4, B:262:0x0ecb, B:173:0x0b35, B:174:0x0b39, B:176:0x0b3f), top: B:441:0x0ae0, inners: #5, #6, #7, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0c70 A[Catch: JSONException -> 0x174a, TryCatch #9 {JSONException -> 0x174a, blocks: (B:170:0x0b04, B:171:0x0b12, B:179:0x0b5e, B:187:0x0b8d, B:189:0x0b91, B:190:0x0b98, B:192:0x0b9c, B:197:0x0bb7, B:199:0x0bd1, B:208:0x0be7, B:210:0x0c16, B:211:0x0c56, B:213:0x0c70, B:214:0x0c75, B:266:0x0ee5, B:268:0x0ee9, B:269:0x0f00, B:273:0x0f20, B:275:0x0f24, B:276:0x0f36, B:278:0x0f4c, B:285:0x0ff7, B:290:0x1005, B:279:0x0f57, B:281:0x0f61, B:282:0x0f65, B:283:0x0f6c, B:284:0x0f71, B:265:0x0ed9, B:194:0x0ba4, B:196:0x0bb0, B:186:0x0b7f, B:178:0x0b50, B:181:0x0b62, B:182:0x0b66, B:184:0x0b6c, B:162:0x0ae0, B:163:0x0ae9, B:165:0x0aef, B:257:0x0e98, B:259:0x0e9c, B:261:0x0ea4, B:262:0x0ecb, B:173:0x0b35, B:174:0x0b39, B:176:0x0b3f), top: B:441:0x0ae0, inners: #5, #6, #7, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0c82 A[Catch: JSONException -> 0x1748, TRY_ENTER, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0c89 A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0ca1 A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0d4b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0d4d A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0d78  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0d7a A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0dc8 A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0ddf A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0dea A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0e2b A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0e39 A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0e45 A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0e52 A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0e5d A[Catch: JSONException -> 0x1748, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0e73 A[Catch: JSONException -> 0x1748, TRY_LEAVE, TryCatch #4 {JSONException -> 0x1748, blocks: (B:218:0x0c82, B:220:0x0c91, B:222:0x0ca1, B:223:0x0d32, B:227:0x0d53, B:231:0x0d80, B:233:0x0dc8, B:235:0x0ddf, B:236:0x0de6, B:238:0x0dea, B:239:0x0e27, B:241:0x0e2b, B:242:0x0e33, B:244:0x0e39, B:245:0x0e40, B:247:0x0e45, B:248:0x0e4c, B:250:0x0e52, B:251:0x0e59, B:253:0x0e5d, B:254:0x0e6a, B:256:0x0e73, B:230:0x0d7a, B:226:0x0d4d, B:219:0x0c89), top: B:437:0x0c7f }] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0ee9 A[Catch: JSONException -> 0x174a, TryCatch #9 {JSONException -> 0x174a, blocks: (B:170:0x0b04, B:171:0x0b12, B:179:0x0b5e, B:187:0x0b8d, B:189:0x0b91, B:190:0x0b98, B:192:0x0b9c, B:197:0x0bb7, B:199:0x0bd1, B:208:0x0be7, B:210:0x0c16, B:211:0x0c56, B:213:0x0c70, B:214:0x0c75, B:266:0x0ee5, B:268:0x0ee9, B:269:0x0f00, B:273:0x0f20, B:275:0x0f24, B:276:0x0f36, B:278:0x0f4c, B:285:0x0ff7, B:290:0x1005, B:279:0x0f57, B:281:0x0f61, B:282:0x0f65, B:283:0x0f6c, B:284:0x0f71, B:265:0x0ed9, B:194:0x0ba4, B:196:0x0bb0, B:186:0x0b7f, B:178:0x0b50, B:181:0x0b62, B:182:0x0b66, B:184:0x0b6c, B:162:0x0ae0, B:163:0x0ae9, B:165:0x0aef, B:257:0x0e98, B:259:0x0e9c, B:261:0x0ea4, B:262:0x0ecb, B:173:0x0b35, B:174:0x0b39, B:176:0x0b3f), top: B:441:0x0ae0, inners: #5, #6, #7, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0f20 A[Catch: JSONException -> 0x174a, TRY_ENTER, TryCatch #9 {JSONException -> 0x174a, blocks: (B:170:0x0b04, B:171:0x0b12, B:179:0x0b5e, B:187:0x0b8d, B:189:0x0b91, B:190:0x0b98, B:192:0x0b9c, B:197:0x0bb7, B:199:0x0bd1, B:208:0x0be7, B:210:0x0c16, B:211:0x0c56, B:213:0x0c70, B:214:0x0c75, B:266:0x0ee5, B:268:0x0ee9, B:269:0x0f00, B:273:0x0f20, B:275:0x0f24, B:276:0x0f36, B:278:0x0f4c, B:285:0x0ff7, B:290:0x1005, B:279:0x0f57, B:281:0x0f61, B:282:0x0f65, B:283:0x0f6c, B:284:0x0f71, B:265:0x0ed9, B:194:0x0ba4, B:196:0x0bb0, B:186:0x0b7f, B:178:0x0b50, B:181:0x0b62, B:182:0x0b66, B:184:0x0b6c, B:162:0x0ae0, B:163:0x0ae9, B:165:0x0aef, B:257:0x0e98, B:259:0x0e9c, B:261:0x0ea4, B:262:0x0ecb, B:173:0x0b35, B:174:0x0b39, B:176:0x0b3f), top: B:441:0x0ae0, inners: #5, #6, #7, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0f71 A[Catch: JSONException -> 0x174a, TryCatch #9 {JSONException -> 0x174a, blocks: (B:170:0x0b04, B:171:0x0b12, B:179:0x0b5e, B:187:0x0b8d, B:189:0x0b91, B:190:0x0b98, B:192:0x0b9c, B:197:0x0bb7, B:199:0x0bd1, B:208:0x0be7, B:210:0x0c16, B:211:0x0c56, B:213:0x0c70, B:214:0x0c75, B:266:0x0ee5, B:268:0x0ee9, B:269:0x0f00, B:273:0x0f20, B:275:0x0f24, B:276:0x0f36, B:278:0x0f4c, B:285:0x0ff7, B:290:0x1005, B:279:0x0f57, B:281:0x0f61, B:282:0x0f65, B:283:0x0f6c, B:284:0x0f71, B:265:0x0ed9, B:194:0x0ba4, B:196:0x0bb0, B:186:0x0b7f, B:178:0x0b50, B:181:0x0b62, B:182:0x0b66, B:184:0x0b6c, B:162:0x0ae0, B:163:0x0ae9, B:165:0x0aef, B:257:0x0e98, B:259:0x0e9c, B:261:0x0ea4, B:262:0x0ecb, B:173:0x0b35, B:174:0x0b39, B:176:0x0b3f), top: B:441:0x0ae0, inners: #5, #6, #7, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x100d A[Catch: JSONException -> 0x10ea, TRY_ENTER, TRY_LEAVE, TryCatch #8 {JSONException -> 0x10ea, blocks: (B:288:0x0fff, B:292:0x100d), top: B:445:0x0fff }] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x10f7 A[Catch: JSONException -> 0x1746, TRY_LEAVE, TryCatch #2 {JSONException -> 0x1746, blocks: (B:302:0x10ed, B:304:0x10f7), top: B:433:0x10ed }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x1112  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x11d5 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x11fb A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x122e A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x1239 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x1244 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x1250 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x1277 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x12d9 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x132b A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x1343 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x1352 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x13a7 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x13bc A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x13f6  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x1425 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x1437 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x1446 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x1463 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x15b6 A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x170f A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x172e A[Catch: JSONException -> 0x1744, TryCatch #1 {JSONException -> 0x1744, blocks: (B:314:0x1124, B:313:0x1113, B:315:0x11d1, B:317:0x11d5, B:319:0x11ea, B:320:0x11f7, B:322:0x11fb, B:323:0x122a, B:325:0x122e, B:326:0x1235, B:328:0x1239, B:329:0x1240, B:331:0x1244, B:332:0x124c, B:334:0x1250, B:335:0x1263, B:338:0x126f, B:341:0x12c5, B:343:0x12cf, B:346:0x130f, B:348:0x1319, B:350:0x1321, B:353:0x133b, B:355:0x1343, B:356:0x134a, B:358:0x1352, B:359:0x13a3, B:361:0x13a7, B:362:0x13b7, B:364:0x13bc, B:365:0x13e1, B:373:0x141d, B:375:0x1425, B:376:0x142f, B:378:0x1437, B:379:0x1441, B:381:0x1446, B:382:0x145e, B:384:0x1463, B:387:0x157e, B:391:0x158f, B:392:0x15b1, B:394:0x15b6, B:398:0x15c0, B:401:0x15dd, B:404:0x16ce, B:405:0x170a, B:407:0x170f, B:410:0x1717, B:412:0x1738, B:411:0x172e, B:370:0x13f8, B:372:0x13fc, B:352:0x132b, B:345:0x12d9, B:340:0x1277), top: B:431:0x1113 }] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0ad9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:433:0x10ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0b62 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0fff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0b35 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0219 A[Catch: JSONException -> 0x0acc, TRY_ENTER, TryCatch #11 {JSONException -> 0x0acc, blocks: (B:62:0x0121, B:64:0x0138, B:67:0x014f, B:69:0x0157, B:73:0x0176, B:75:0x017a, B:77:0x019d, B:83:0x01b4, B:85:0x01da, B:87:0x01e6, B:88:0x01f7, B:89:0x01fa, B:91:0x0204, B:96:0x0219, B:98:0x0226, B:99:0x0239, B:127:0x080e, B:131:0x081e, B:135:0x082e, B:139:0x083e, B:156:0x0aa0), top: B:450:0x0121 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIL(java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 5984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434240Gtf.LJLIIL(java.lang.String):void");
    }

    public final void LJLLLLLL() {
        this.Z = "bytevc2";
    }

    public final int LJJIIJ() {
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager != null) {
            return videoLiveManager.getCallPreloadFuncState();
        }
        return -1;
    }

    public final String LJJIIJZLJL() {
        if (this.M7) {
            return "llash";
        }
        return this.u4;
    }

    public final int LJJIJIIJIL() {
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager != null) {
            return videoLiveManager.getPreloadState();
        }
        return -1;
    }

    public final boolean LJJIZ() {
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager != null) {
            return videoLiveManager.isRtcPlayAvailable();
        }
        return false;
    }

    public final boolean LJJJ() {
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager != null) {
            return videoLiveManager.isRtmv3();
        }
        return false;
    }

    public final void LJJJJ() {
        if (this.Fd.compareAndSet(true, false)) {
            this.Dd = 0L;
            this.Ed = 0L;
        }
    }

    public final void LJJJJJ() {
        if (this.G4) {
            return;
        }
        this.e.LIZJ = System.currentTimeMillis();
        C434250Gtg c434250Gtg = this.C9;
        if (c434250Gtg != null) {
            c434250Gtg.LIZJ = System.currentTimeMillis();
        }
    }

    public final void LJIIIZ() {
        C434250Gtg c434250Gtg = this.e;
        long j = c434250Gtg.LJIILLIIL;
        if (j > 0 && c434250Gtg.LJIILL > 0) {
            this.O4 = 0;
            return;
        }
        if (j > 0 && c434250Gtg.LJIILL <= 0) {
            this.O4 = 1;
        } else if (j <= 0 && c434250Gtg.LJIILL > 0) {
            this.O4 = 2;
        } else {
            this.O4 = 3;
        }
    }

    public final void LJIIJ() {
        long j = this.G9;
        if (j > 0 && this.F9 > 0) {
            this.Q9 = 0;
            return;
        }
        if (j > 0 && this.F9 <= 0) {
            this.Q9 = 1;
        } else if (j <= 0 && this.F9 > 0) {
            this.Q9 = 2;
        } else {
            this.Q9 = 3;
        }
    }

    public final JSONObject LJIILLIIL() throws JSONException {
        JSONObject jSONObjectLJIJ = LJIJ();
        try {
            JSONObject jSONObjectLJIJJLI = LJIJJLI();
            Iterator<String> itKeys = jSONObjectLJIJJLI.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectLJIJ.put(next, jSONObjectLJIJJLI.opt(next));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "createCommonLog_v2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObjectLJIJ;
    }

    public final String LJJIII() {
        VideoLiveManager videoLiveManager = this.f;
        String strLIZIZ = "none";
        if (videoLiveManager == null) {
            return "none";
        }
        InterfaceC434530Gu8 interfaceC434530Gu8 = videoLiveManager.mAlgoSeiFunction;
        if (interfaceC434530Gu8 != null && (interfaceC434530Gu8 instanceof C434350Gtq)) {
            try {
                strLIZIZ = ((C434350Gtq) interfaceC434530Gu8).LIZIZ();
                return strLIZIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "getAlgoSeParams", "java/lang/Exception", ProfileManager.VERSION);
                MyLog.e("getSeiReportStr", "parseSEI err");
            }
        }
        return strLIZIZ;
    }

    public final void LJJIJIL() {
        if (LJJIZ() && !LJJJ()) {
            if (!this.Z8) {
                MyLog.w("[RTM_PLAY]", "no need to getRtmPlayerStopInfo");
                return;
            }
            if (TextUtils.equals("none", this.j9) || TextUtils.isEmpty(this.j9)) {
                String rtcStopInfo = this.f.getRtcStopInfo();
                if (!TextUtils.isEmpty(rtcStopInfo)) {
                    LJJLIIIJJIZ(rtcStopInfo);
                }
            }
        }
    }

    public final void LJJJJLL() {
        this.H5 = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.I5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recover from error time ");
        sb.append(jCurrentTimeMillis);
        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
        if (this.I5 != 0) {
            this.J5++;
            this.K5 += System.currentTimeMillis() - this.I5;
        }
    }

    public final void LJLLLL() {
        int i;
        LinkedBlockingQueue<Long> linkedBlockingQueue = this.x8;
        if (linkedBlockingQueue != null) {
            linkedBlockingQueue.clear();
            this.x8 = null;
        }
        int i2 = this.F8;
        if (i2 != -1 && (i = this.G8) != -1) {
            this.B8 += (i - i2) + 1;
            this.F8 = -1;
            this.G8 = -1;
        }
        this.y8 = -1;
        this.z8 = -1L;
        this.A8 = -1;
    }

    public final void LLFFF() {
        C434330Gto c434330Gto;
        if (this.h) {
            return;
        }
        long j = this.g;
        if (this.Be != 1 && LJJIZ()) {
            j = this.Ab;
        }
        this.c.sendEmptyMessageDelayed(101, j);
        if (this.M6) {
            this.c.sendEmptyMessageDelayed(102, 5000L);
        }
        if (this.W5 == 1 && !this.T5 && (c434330Gto = this.P5) != null) {
            c434330Gto.LIZ(103);
            this.T5 = true;
        }
        this.h = true;
    }

    public final long LJIIIIZZ() {
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager == null || videoLiveManager.getPreplayType() == 0) {
            return 0L;
        }
        long jCurrentTimeMillis = this.i;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (videoLiveManager.getPreplayType() == 3) {
            C434250Gtg c434250Gtg = this.e;
            if (c434250Gtg != null) {
                long j = c434250Gtg.LJIILIIL;
                if (j > 0 && jCurrentTimeMillis > j) {
                    return jCurrentTimeMillis - j;
                }
            }
            return 0L;
        }
        if (this.G4) {
            long j2 = this.I4;
            if (jCurrentTimeMillis <= j2) {
                return 0L;
            }
            return jCurrentTimeMillis - j2;
        }
        C434250Gtg c434250Gtg2 = this.e;
        if (c434250Gtg2 != null) {
            long j3 = c434250Gtg2.LJIILIIL;
            if (j3 == 0 || j3 > jCurrentTimeMillis) {
                return 0L;
            }
            return jCurrentTimeMillis - j3;
        }
        return 0L;
    }

    public final void LJIIJJI() {
        if (this.qe == 1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.E9;
        long j = this.ee + this.fe;
        long j2 = jCurrentTimeMillis - j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sessionPlayTime:");
        sb.append(jCurrentTimeMillis);
        sb.append("totaliotime:");
        sb.append(j);
        sb.append("diff:");
        sb.append(j2);
        MyLog.d("LiveLoggerService", StringBuilderCache.release(sb));
        if (jCurrentTimeMillis > 0 && j > 0 && Math.abs(j2) <= 1000) {
            long j3 = this.ee;
            long j4 = (j2 * j3) / j;
            this.ee = j3 + j4;
            this.fe += j2 - j4;
            return;
        }
        this.qe = 2;
    }

    public final JSONObject LJJIJ() {
        Long lValueOf = 0L;
        ArrayList<Long> arrayList = this.o6;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<Long> it = this.o6.iterator();
            while (it.hasNext()) {
                lValueOf = Long.valueOf(lValueOf.longValue() + it.next().longValue());
            }
            lValueOf = Long.valueOf(lValueOf.longValue() / this.o6.size());
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.r;
            if (str == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            JSONObject jSONObjectPut = jSONObject.put("cdn_play_url", str);
            String str2 = this.f1584t;
            if (str2 == null) {
                str2 = "none";
            }
            return jSONObjectPut.put("cdn_ip", str2).put("pull_stream_bitrate", lValueOf);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "getLiveInfoItems", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final JSONObject LJJIJIIJI() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("PLAY-SessionID", this.s4);
        jSONObject.put("stallTotalCount", (int) this.S4);
        jSONObject.put("retryTotalCount", this.A5);
        jSONObject.put("firstFrameDownloadSpeed", this.e.LLFII);
        jSONObject.put("nqeInfo", this.v7);
        jSONObject.put("domain", this.fc);
        jSONObject.put("playTime", System.currentTimeMillis() - this.I4);
        jSONObject.put("cdnIp", this.f1584t);
        jSONObject.put("errorCode", this.N4);
        jSONObject.put("hasFirstFrame", this.G4);
        jSONObject.put("ipFromPlayerCore", this.u);
        jSONObject.put("downloadSpeed", this.e.LJLLLLLL);
        return jSONObject;
    }

    public final void LJLLL() {
        C434250Gtg c434250Gtg;
        if (this.B9 != 0 && (c434250Gtg = this.C9) != null) {
            this.D9 = false;
            this.qd = 0L;
            this.td = 0L;
            this.O9 = 0L;
            this.P9 = 0L;
            this.I9 = 0L;
            this.J9 = 0L;
            this.E9 = 0L;
            this.F9 = 0L;
            this.G9 = 0L;
            this.K9 = 0L;
            this.L9 = 0L;
            this.M9 = 0L;
            this.N9 = 0L;
            this.Q9 = -1;
            this.R9 = 0;
            this.S9 = "none";
            this.Jd = false;
            c434250Gtg.LIZ();
            this.od = 0;
            this.fb = 0L;
            this.ee = 0L;
            this.fe = 0L;
            this.ge = -1L;
            this.he = -1L;
            this.ie = -1L;
            this.je = -1L;
            this.ke = 0L;
            this.le = 0L;
            this.f1583me = 0L;
            this.ne = 0L;
            this.oe = 0L;
            this.pe = 0L;
            this.qe = -1;
            this.de = "none";
        }
    }

    public final void LLII() {
        C434250Gtg c434250Gtg;
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager != null && (c434250Gtg = this.e) != null) {
            videoLiveManager.getLogInfo(c434250Gtg, 3);
            if (this.n6 == null) {
                this.n6 = new ArrayList<>();
                this.p6 = new ArrayList<>();
                this.o6 = new ArrayList<>();
            }
            this.n6.add(Long.valueOf((long) this.e.LJLLLL));
            this.p6.add(Long.valueOf(this.e.LLFFF));
            this.o6.add(Long.valueOf(this.e.LJLLLLLL));
            if (this.D6) {
                if (this.x6 == null) {
                    this.x6 = new ArrayList<>();
                    this.w6 = new ArrayList<>();
                }
                this.x6.add(Integer.valueOf(this.e.LLIILII));
                this.w6.add(Integer.valueOf(this.e.LLIIL));
            }
        }
    }

    public final JSONObject LIZ() throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        JSONArray jSONArray5;
        LLII();
        try {
            JSONObject jSONObjectPut = new JSONObject().put("start_time", this.e.LIZ).put("duration", System.currentTimeMillis() - this.e.LIZ).put("render_fps_series", new JSONArray((Collection) this.n6)).put("download_bitrate_series", new JSONArray((Collection) this.o6)).put("play_buffer_series", new JSONArray((Collection) this.p6)).put("speed_switch_series", this.P2).put("video_stall_series", this.u6).put("audio_stall_series", this.t6);
            if (this.w6 == null) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray((Collection) this.w6);
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("push_bitrate_series", jSONArray);
            if (this.x6 == null) {
                jSONArray2 = new JSONArray();
            } else {
                jSONArray2 = new JSONArray((Collection) this.x6);
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("push_fps_series", jSONArray2);
            if (this.q6 == null) {
                jSONArray3 = new JSONArray();
            } else {
                jSONArray3 = new JSONArray((Collection) this.q6);
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("stall_series", jSONArray3);
            if (this.r6 == null) {
                jSONArray4 = new JSONArray();
            } else {
                jSONArray4 = new JSONArray((Collection) this.r6);
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("stall_buffer_series", jSONArray4);
            JSONObject jSONObject = this.v6;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("error_series", jSONObject);
            if (this.y6 == null) {
                jSONArray5 = new JSONArray();
            } else {
                jSONArray5 = new JSONArray((Collection) this.y6);
            }
            return jSONObjectPut6.put("push_stall_series", jSONArray5).put("push_video_stall_series", this.A6).put("push_audio_stall_series", this.z6).put("quicu_audio_drop_series", this.B6).put("quicu_video_drop_series", this.C6);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "_createSessionTimeSeries", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final JSONObject LJIJJLI() throws JSONException {
        String str;
        int i;
        try {
            JSONObject jSONObjectPut = new JSONObject().put("sei_ver", this.e.LLIIJI).put("fallback_from_hdr_to_sdr", this.dd);
            String str2 = "none";
            if (TextUtils.isEmpty(this.t4)) {
                str = "none";
            } else {
                str = this.t4;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("biz_session_id", str).put("live_stream_strategy_startup_bitrate_predict", this.Jc).put("live_stream_strategy_smooth_switch_probe_bitrate", this.Kc).put("external_res", this.A7).put("enable_rts_quic", this.T8).put("cert_verify_failed", this.e.LLJJJIL).put("cert_verify_detail", this.e.LLJJJJ);
            int i2 = 0;
            if (this.E7) {
                i = 1;
            } else {
                i = 0;
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("enable_low_res_startplay", i);
            String str3 = this.q;
            if (str3 == null) {
                str3 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("project_key", str3);
            String str4 = this.j;
            if (str4 == null) {
                str4 = "none";
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("live_stream_enter_method", str4);
            String str5 = this.k;
            if (str5 == null) {
                str5 = "none";
            }
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("live_stream_enter_action", str5);
            String str6 = this.l;
            if (str6 != null) {
                str2 = str6;
            }
            JSONObject jSONObjectPut7 = jSONObjectPut6.put("live_stream_enter_method_subtag", str2).put("start_play_buffer_threshold", this.T2).put("buffering_start_idl_time", this.o4).put("enable_change_start_play_buffer_advance", this.k4).put("used_predict_gop_cache", this.G3).put("buffering_end_ignore_video", this.H3).put("start_direct_after_prepared", this.P3).put("check_buffering_end_advance", this.V3).put("channel_id", this.e.LLIIJLIL).put("sei_source", this.e.LLIIIZ).put("sub_scene", this.e.LLIILZL).put("chip_board", this.r7).put("chip_hardware", this.s7).put("url_set_method", this.f.getUrlSettingMethod());
            if (this.w7) {
                i2 = 1;
            }
            JSONObject jSONObjectPut8 = jSONObjectPut7.put("enable_resolution_auto_degrade", i2).put("quic_load_succ", this.e7).put("link_info", this.P).put("common_tag", this.f1582m);
            int i3 = this.Ud;
            if (i3 != -1) {
                jSONObjectPut8.put("reporting_priority", i3);
            }
            String str7 = this.u4;
            if (str7 != null && TextUtils.equals(str7, "cmaf")) {
                jSONObjectPut8.put("cmaf_audio_min_seq_no", this.e.LJJIZ).put("cmaf_video_min_seq_no", this.e.LJJIL).put("cmaf_audio_max_seq_no", this.e.LJJJI).put("cmaf_video_max_seq_no", this.e.LJJJ).put("cmaf_audio_req_seq_no", this.e.LJJJJ).put("cmaf_video_req_seq_no", this.e.LJJJIL).put("cmaf_audio_hit_push", this.e.LJJJJI).put("cmaf_video_hit_push", this.e.LJJJJIZL).put("cmaf_mpd_cached", this.e.LJJJJJ);
            }
            if (TextUtils.equals(this.c7, "quic") || TextUtils.equals(this.c7, "h2q")) {
                jSONObjectPut8.put("quic_report_cctk_frame_data", this.e.LLLFFI);
            }
            if (TextUtils.equals(this.c7, "quic") || TextUtils.equals(this.c7, "quicu") || TextUtils.equals(this.c7, "h2q") || TextUtils.equals(this.c7, "h2qu")) {
                jSONObjectPut8.put("quic_config_cached", this.e.LLJJI).put("quic_CHLO_count", this.e.LLJJIII).put("quic_connection_id", this.e.LLJJJ);
            }
            if (TextUtils.equals(this.c7, "h2") || TextUtils.equals(this.c7, "h2q") || TextUtils.equals(this.c7, "h2qu")) {
                jSONObjectPut8.put("h2_context_start_cost", this.e.LLJJL);
                jSONObjectPut8.put("h2_reused", this.e.LLJJLIIIJLLLLLLLZ);
                jSONObjectPut8.put("h2_race_result", this.e.LLJILJIL);
                jSONObjectPut8.put("h2_negotiate_protocol", this.e.LLJI);
                jSONObjectPut8.put("h2_push_url_list", this.e.LLJIJIL);
                jSONObjectPut8.put("h2_pushed_stream_count", this.e.LLJILJILJ);
            }
            if (this.f.mEnableRadioLiveDisableRender == 1) {
                jSONObjectPut8.put("disable_video_render", this.u9);
            }
            int i4 = this.O6;
            if (i4 > 0) {
                jSONObjectPut8.put("tsl_timeshift", i4);
            }
            Map<String, String> map = this.s9;
            if (map != null) {
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, String> next = it.next();
                    if (next.getKey().equals("Host")) {
                        jSONObjectPut8.put("headers_host", next.getValue().replace(" ", ""));
                        break;
                    }
                }
            }
            int i5 = this.y9;
            if (i5 != -1) {
                jSONObjectPut8.put("fcdn_res_type", i5);
            }
            int i6 = this.z9;
            if (i6 != -1) {
                jSONObjectPut8.put("fcdn_trans_strategy", i6);
            }
            if (!TextUtils.isEmpty(this.c7) && (this.c7.equals("quic") || this.c7.equals("quicu") || this.c7.equals("h2q") || this.c7.equals("h2qu"))) {
                jSONObjectPut8.put("ttquic_sdk_version", this.e.LLIZ);
                jSONObjectPut8.put("quic_rej_count", this.e.LLJ);
                jSONObjectPut8.put("quic_rej_reasons", this.e.LLIZLLLIL);
            }
            if (TextUtils.equals(this.u4, "cmaf")) {
                LJLL(jSONObjectPut8);
            }
            if (this.I4 != 0) {
                jSONObjectPut8.put("play_time_axis", System.currentTimeMillis() - this.I4);
            } else {
                jSONObjectPut8.put("play_time_axis", -1);
            }
            VideoLiveManager videoLiveManager = this.f;
            if (videoLiveManager.mEnableGaussicanBlur == 1 && videoLiveManager.isUsedEffect(10)) {
                jSONObjectPut8.put("used_gaussican_blur", 1);
                jSONObjectPut8.put("gaussican_blur_strength", this.Jb);
            }
            VideoLiveManager videoLiveManager2 = this.f;
            if (videoLiveManager2.mEnableLutFilter == 1 && videoLiveManager2.isUsedEffect(2)) {
                jSONObjectPut8.put("used_lut_filter", 1);
            }
            return jSONObjectPut8;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "createUnimportantCommonLog", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LJJJLIIL() {
        C434250Gtg c434250Gtg;
        int i;
        int i2;
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager != null && (c434250Gtg = this.e) != null) {
            int i3 = 1;
            this.oc = 1;
            videoLiveManager.getLogInfo(c434250Gtg, 10);
            JSONObject jSONObjectLJIILL = LJIILL();
            if (jSONObjectLJIILL != null) {
                try {
                    JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "first_frame_live");
                    if (this.G4) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("is_stream_received", i).put("is_stream_received_live", this.oc).put("audio_live_open", this.e.LLLLJI).put("video_live_open", this.e.LLLLL).put("audio_live_connect_end", this.e.LLLLLIL).put("video_live_connect_end", this.e.LLLLLILLIL).put("first_live_audio_packet_end", this.e.LLLLLJIL).put("first_live_video_packet_end", this.e.LLLLLJLJLL);
                    this.e.getClass();
                    JSONObject jSONObjectPut3 = jSONObjectPut2.put("first_live_audio_frame_render_end", 0L).put("first_live_video_frame_render_end", this.e.LLLLLL).put("enable_preload", this.ic);
                    if (this.kc == 1) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    JSONObject jSONObjectPut4 = jSONObjectPut3.put("audioHttpxRequestCached", i2);
                    if (this.lc != 1) {
                        i3 = 0;
                    }
                    JSONObject jSONObjectPut5 = jSONObjectPut4.put("videoHttpxRequestCached", i3).put("audioCachedNum", this.e.LLLLLLIL).put("videoCachedNum", this.e.LLLLLLJ).put("preload_init_error", this.jc).put("preload_result", this.mc).put("preload_resolution", this.rc).put("play_use_preload_resolution", this.sc).put("preload_visit_timedelta", this.nc).put("start", this.e.LIZ).put("sdk_dns_analysis_end", this.e.LIZIZ).put("http_req_finish_time", this.e.LJJLIIIJJIZ).put("http_res_finish_time", this.e.LJJLIIIJL).put("first_video_package_end", this.e.LJIIJJI).put("first_audio_package_end", this.e.LJIIL).put("first_video_frame_decode_end", this.e.LJIILIIL).put("first_audio_frame_decode_end", this.e.LJIILJJIL).put("first_frame_from_player_core", this.e.LJIIZILJ).put("first_frame_render_end", this.e.LJIILL).put("video_param_send_outlet_time", this.e.LLIIZ).put("first_video_frame_send_outlet_time", this.e.LLIL).put("video_first_pkt_pts", this.e.LJJLI).put("audio_first_pkt_pts", this.e.LJJLIIIJ).put("video_buffer_time", this.e.LLFF).put("audio_buffer_time", this.e.LLFFF).put("download_speed", this.e.LJLLLLLL).put("suggest_format", this.b7).put("suggest_protocol", this.d7);
                    C434250Gtg c434250Gtg2 = this.e;
                    JSONObject jSONObjectPut6 = jSONObjectPut5.put("first_live_frame_time", c434250Gtg2.LLLLLL - c434250Gtg2.LIZ).put("cache_hit", this.pc).put("preload_task_state", this.qc).put("cache_open_start_time", this.e.LLLLLZ).put("cache_open_end_time", this.e.LLLLLZIL).put("cache_read_eof_time", this.e.LLLLLZL).put("live_open_start_time", this.e.LLLLZ).put("live_open_end_time", this.e.LLLLZI).put("live_read_first_pkt_time", this.e.LLLLZIL);
                    C434250Gtg c434250Gtg3 = this.e;
                    JSONObject jSONObjectPut7 = jSONObjectPut6.put("cache_open_cost", c434250Gtg3.LLLLLZIL - c434250Gtg3.LLLLLZ);
                    C434250Gtg c434250Gtg4 = this.e;
                    JSONObject jSONObjectPut8 = jSONObjectPut7.put("cache_consume_cost", c434250Gtg4.LLLLLZL - c434250Gtg4.LLLLLZ);
                    C434250Gtg c434250Gtg5 = this.e;
                    JSONObject jSONObjectPut9 = jSONObjectPut8.put("live_open_cost", c434250Gtg5.LLLLZI - c434250Gtg5.LLLLZ);
                    C434250Gtg c434250Gtg6 = this.e;
                    JSONObject jSONObjectPut10 = jSONObjectPut9.put("cache_live_hole", c434250Gtg6.LLLLZI - c434250Gtg6.LLLLLZL);
                    C434250Gtg c434250Gtg7 = this.e;
                    JSONObject jSONObjectPut11 = jSONObjectPut10.put("cache_live_read_diff", c434250Gtg7.LLLLZIL - c434250Gtg7.LLLLLZL);
                    C434250Gtg c434250Gtg8 = this.e;
                    jSONObjectPut11.put("cache_live_render_diff", c434250Gtg8.LLLLLL - c434250Gtg8.LJIILL).put("buffer_stall_time", this.T4).put("buffer_stall_count", this.S4).put("video_decode_stall_time", this.U9).put("video_decode_stall_count", this.T9).put("audio_decode_stall_time", this.W9).put("audio_decode_stall_count", this.V9).put("video_render_stall_time", this.h5).put("video_render_stall_count", this.g5).put("audio_render_stall_time", this.j5).put("audio_render_stall_count", this.i5);
                    LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                    long j = this.M4;
                    if (j > 0) {
                        this.M4 = j + 1;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onFirstLiveFrame", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0286  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ() {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434240Gtf.LJJZ():void");
    }

    public final JSONObject LJIJ() throws JSONException {
        float f;
        int i;
        int i2;
        String str;
        int i3;
        int enableRtsPlay;
        int i4;
        this.f.getVideoCodecType();
        this.f.getIpFromPlayer();
        boolean z = this.H0;
        if ("bytevc2".equals(this.Z)) {
            z = false;
        }
        float volume = this.f.getVolume();
        float maxVolume = this.f.getMaxVolume();
        if (maxVolume != 0.0f) {
            f = volume / maxVolume;
        } else {
            f = -1.0f;
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("trans_tpl", this.f.getCurrentTransmittedTemplateName()).put("report_version", "5").put("live_sdk_version", "1.10.236.10-aweme").put("product_line", "live").put("client_timestamp", System.currentTimeMillis());
            String str2 = this.v;
            String str3 = GeckoXAdapter.INVALID_BUCKET_ID;
            if (str2 == null) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("player_sdk_version", str2);
            String str4 = this.q;
            if (str4 == null) {
                str4 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("project_key", str4);
            String str5 = this.r;
            if (str5 == null) {
                str5 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("cdn_play_url", str5);
            String str6 = this.f1584t;
            if (str6 == null) {
                str6 = "none";
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("cdn_ip", str6).put("request_url", this.r9);
            if (this.w) {
                i = 1;
            } else {
                i = 0;
            }
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("is_preview", i).put("codec_type", this.Z).put("codec_name", this.L0);
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            JSONObject jSONObjectPut7 = jSONObjectPut6.put("hardware_decode", i2).put("in_main_looper", this.R6);
            if (this.M7) {
                str = "llash";
            } else {
                str = this.u4;
            }
            JSONObject jSONObjectPut8 = jSONObjectPut7.put("play_format", str).put("play_protocol", this.c7).put("width", this.h6).put("height", this.i6).put("ttnet_nqe_info", this.u7).put("has_abr_info", this.y7);
            if (this.Y6) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            JSONObject jSONObjectPut9 = jSONObjectPut8.put("used_texturerender", i3).put("settings_res", this.z7).put("start_up_res", this.B7).put("is_too_large_av_diff", this.e.LLLLIL).put("stall_retry_time_interval", this.G5);
            VideoLiveManager videoLiveManager = this.f;
            if (videoLiveManager != null) {
                enableRtsPlay = videoLiveManager.getEnableRtsPlay();
            } else {
                enableRtsPlay = 0;
            }
            JSONObject jSONObjectPut10 = jSONObjectPut9.put("enable_rtc_play", enableRtsPlay).put("rtc_play_fallback", this.U8).put("fallback_type", this.f9).put("mute_audio", this.v9).put("player_volume_setting", this.w9).put("enable_liveio_play", this.b6).put("liveio_play", this.Za).put("liveio_p2p", this.ab).put("liveio_p2p_upload", this.d6).put("liveio_demuxer", this.bb).put("liveio_rtm_vmtp", this.cb).put("liveio_prepare_spent", this.e6).put("enable_pcdn_rts", this.hb).put("pcdn_rts_sdk_available", this.ib).put("pcdn_rts_play", 0).put("is_background", this.Cb).put("duration_of_start_auto_speed", this.o3).put("redirect_ip", this.Ib).put("request_id", this.t9).put("backup_to_origin", this.Zb).put("enable_strategy_performance_optimization", this.Pb).put("strategy_start_up_delay", this.Qb).put("udp_probe_result", this.cc).put("udp_probe_info", this.dc).put("enable_global_volume_balance", this.l4).put("volume_balance_type", this.m4).put("volume_balance_targetlufs", this.n4).put("volume_setting", f).put("redirect_url", this.e.LLJJJJJIL).put("enable_preplay_smooth_switch", this.Gc).put("liveplayer_hash_code", this.f.getHashCode()).put("cae_category", this.ud);
            if (this.f.getPreplayType() == 0) {
                i4 = 0;
            } else {
                i4 = 1;
            }
            JSONObject jSONObjectPut11 = jSONObjectPut10.put("is_preplay", i4).put("preplay_type", this.f.getPreplayType()).put("transport_type", this.v4).put("scene_tags", this.o).put("business_type", this.p).put("pcdn_isolation_name", this.mb).put("multipath_network_type", this.ob).put("unstable_network_status", VideoLiveManager.sNetworkStatus).put("device_policy_ids", this.we);
            String str7 = this.e.LLILLL;
            if (str7 == null) {
                str7 = "none";
            }
            JSONObject jSONObjectPut12 = jSONObjectPut11.put("dns_ip", str7).put("report_version", "5").put("live_sdk_version", "1.10.236.10-aweme").put("product_line", "live");
            String str8 = this.v;
            if (str8 != null) {
                str3 = str8;
            }
            JSONObject jSONObjectPut13 = jSONObjectPut12.put("player_sdk_version", str3).put("sei_delay", this.e.LLIIII).put("fast_open_gop_cache", this.C3);
            if (this.Ic == 1) {
                jSONObjectPut13.put("dynamic_open_texturerender", 1);
            }
            if (!this.F7.equals("none")) {
                jSONObjectPut13.put("abr_default_res", this.F7);
            }
            ArrayList<Integer> arrayList = this.Fb;
            if (arrayList != null && !arrayList.isEmpty()) {
                jSONObjectPut13.put("ab_group_id", new JSONArray((Collection) this.Fb));
            }
            if (this.b6 == 1) {
                jSONObjectPut13.put("liveio_error_msg", this.db);
                jSONObjectPut13.put("liveio_version", this.gb);
            }
            if (LJJIZ()) {
                jSONObjectPut13.put("rtc_get_width", this.f.getVideoWidth());
                jSONObjectPut13.put("rtc_get_height", this.f.getVideoHeight());
            }
            jSONObjectPut13.put("live_stream_session_id", this.q4);
            jSONObjectPut13.put("live_vv_session_id", this.s4);
            if (this.z7.equals("auto")) {
                jSONObjectPut13.put("auto_res", this.G7);
            }
            if (this.f.getEnableTexturerender() == 1) {
                jSONObjectPut13.put("texturerender_error", this.V6);
            }
            if (this.f.getEnableSR() == 1 && this.f.getEnableTexturerender() == 1 && this.f.getSRUsed()) {
                float sRScaleFloatType = this.f.getSRScaleFloatType();
                jSONObjectPut13.put("sr_width", (int) (this.h6 * sRScaleFloatType));
                jSONObjectPut13.put("sr_height", (int) (this.i6 * sRScaleFloatType));
                this.W6 = true;
            } else {
                jSONObjectPut13.put("sr_width", this.h6).put("sr_height", this.i6);
            }
            if (this.f.getEnableSharpen() == 1 && this.f.getEnableTexturerender() == 1 && this.f.isUsedSharpen()) {
                this.X6 = true;
            }
            if (this.w7 || this.y7) {
                jSONObjectPut13.put("abr_strategy", this.x7).put("default_res_bitrate", this.J7).put("stall_count_rad", this.Z7);
            }
            return jSONObjectPut13;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "createNecessaryCommonLog", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LJJZZIII() {
        JSONObject jSONObjectLJIILLIIL;
        boolean z;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        long jCurrentTimeMillis3;
        long j;
        long j2;
        int i;
        long j3;
        int i2;
        int i3;
        int i4;
        long j4;
        long j5;
        long j6;
        int i5;
        long j7;
        long j8;
        JSONObject jSONObjectLJJIJL;
        int i6;
        int i7;
        int i8;
        int i9;
        long j9;
        if (this.B9 != 0 && this.C9 != null) {
            if (this.Be == 1) {
                QmiHandler.removeMessages2(this.c, 101);
            }
            this.f.getSessionlogInfo(this.C9);
            if (this.Be != 1) {
                jSONObjectLJIILLIIL = LJIILL();
            } else {
                jSONObjectLJIILLIIL = LJIILLIIL();
            }
            if (this.G4 && !this.H4) {
                String str = this.q4;
                this.r4 = str;
                this.K4 = str;
                this.H4 = true;
                z = true;
            } else {
                z = false;
            }
            if (!this.D9) {
                LJLLILLLL(0, 0, jSONObjectLJIILLIIL);
            }
            if (this.D9) {
                jCurrentTimeMillis2 = System.currentTimeMillis() - this.F9;
                jCurrentTimeMillis = 0;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - this.E9;
                jCurrentTimeMillis2 = 0;
            }
            if (this.D9) {
                if (this.rd) {
                    jCurrentTimeMillis3 = this.td + (System.currentTimeMillis() - this.qd);
                } else {
                    jCurrentTimeMillis3 = this.td;
                }
            } else {
                jCurrentTimeMillis3 = 0;
            }
            this.H9++;
            long j10 = this.O9;
            if (j10 > 0) {
                j2 = j10 - this.F9;
                j = this.P9 - j10;
            } else {
                j = 0;
                j2 = 0;
            }
            if (this.k5) {
                this.I9++;
                if (this.P4 >= this.E9) {
                    this.J9 += System.currentTimeMillis() - this.P4;
                } else {
                    this.J9 += System.currentTimeMillis() - this.E9;
                }
            }
            LJIIJ();
            if ((this.v4.equals("cellular") && this.e.LLLZI == -1) || this.e.LLLZ != -1) {
                this.z4 += this.C9.LJJLL;
                this.A4 += jCurrentTimeMillis2;
            }
            C434250Gtg c434250Gtg = this.C9;
            long j11 = c434250Gtg.LJJLL;
            long j12 = c434250Gtg.LJJZ;
            if (!this.K4.equals(this.q4)) {
                this.K4 = this.q4;
                this.Ie = j11;
                this.Je = j12;
            } else {
                long j13 = this.Ie;
                j11 -= j13;
                long j14 = this.Je;
                j12 -= j14;
                this.Ie = j13 + j11;
                this.Je = j14 + j12;
            }
            if (jSONObjectLJIILLIIL != null) {
                try {
                    JSONObject jSONObjectPut = jSONObjectLJIILLIIL.put("event_key", "session_stop").put("index", this.H9).put("socket_err_code", this.e.LLJJ).put("socket_err_type", this.e.LLJILLL).put("stop_time", System.currentTimeMillis()).put("play_time", jCurrentTimeMillis2);
                    if (this.D9) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("is_stream_received", i).put("render_fail_type", this.Q9).put("code", this.R9).put("stall_count", this.I9).put("stall_time", this.J9).put("audio_render_stall_count", this.M9).put("audio_render_stall_time", this.N9).put("video_render_stall_count", this.K9).put("video_render_stall_time", this.L9).put("start", this.E9).put("sdk_dns_analysis_end", this.C9.LIZIZ).put("player_dns_analysis_end", this.e.LIZLLL).put("http_req_finish_time", this.C9.LJJLIIIJJIZ).put("http_res_finish_time", this.C9.LJJLIIIJL).put("tcp_first_package_end", this.e.LJIIJ).put("first_video_package_end", this.C9.LJIIJJI).put("first_audio_package_end", this.C9.LJIIL).put("first_video_frame_decode_end", this.C9.LJIILIIL).put("first_audio_frame_decode_end", this.C9.LJIILJJIL).put("video_device_open_start", this.C9.LJIJI).put("video_device_open_end", this.C9.LJIJJ).put("audio_device_open_start", this.C9.LJIJJLI).put("audio_device_open_end", this.C9.LJIL).put("video_device_wait_start", this.C9.LLILLIZIL).put("video_device_wait_end", this.C9.LLILLJJLI).put("find_stream_info_start", this.C9.LLILIL).put("find_stream_info_end", this.C9.LLILL).put("video_param_send_outlet_time", this.C9.LLIIZ).put("first_video_frame_send_outlet_time", this.C9.LLIL).put("first_frame_render_end", this.F9).put("first_audio_frame_end", this.G9).put("prepare_end", this.C9.LJIJ).put("prepare_block_end", this.C9.LIZJ).put("video_first_pkt_pos", this.C9.LJJL).put("video_first_pkt_pts", this.C9.LJJLI).put("audio_first_pkt_pos", this.C9.LJJLIIIIJ).put("audio_first_pkt_pts", this.C9.LJJLIIIJ).put("video_render_type", this.C9.LLILII).put("download_speed", this.C9.LLFII).put("video_buffer_time", this.C9.LLFZ).put("audio_buffer_time", this.C9.LLI);
                    if (this.C9.LLIFFJFJJ > 0) {
                        j3 = this.e.LLIFFJFJJ;
                    } else {
                        j3 = -this.e.LLIFFJFJJ;
                    }
                    JSONObject jSONObjectPut3 = jSONObjectPut2.put("wait_time", j3);
                    if (this.C9.LLIFFJFJJ >= 0) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    JSONObject jSONObjectPut4 = jSONObjectPut3.put("is_waiting", i2).put("first_stall_time", j2).put("first_stall_duration", j).put("play_time_on_no_frame", jCurrentTimeMillis).put("total_download_size", j11).put("drop_audio_pts_diff", this.C9.LJJLIIIJILLIZJL).put("drop_audio_cost", this.C9.LJJLIIIJJI);
                    if (this.f.isSrDirectDrawUsed()) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    JSONObject jSONObjectPut5 = jSONObjectPut4.put("sr_direct_draw_used", i3);
                    if (this.f.isSharpenDirectDrawUsed()) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    JSONObject jSONObjectPut6 = jSONObjectPut5.put("sharpen_direct_draw_used", i4).put("network_timeout", this.m8).put("suggest_format", this.b7).put("suggest_protocol", this.d7).put("suggest_access_code", this.i7).put("first_sei_delay", this.C9.LLIIIJ).put("room_play_time_ms", jCurrentTimeMillis3).put("error_msg", this.S9).put("play_size", j12);
                    if (this.Za > 0) {
                        j4 = this.C9.LJJZZI;
                    } else {
                        j4 = 0;
                    }
                    JSONObject jSONObjectPut7 = jSONObjectPut6.put("http_flow_size", j4);
                    if (this.Za > 0) {
                        j5 = this.C9.LJJZZIII;
                    } else {
                        j5 = 0;
                    }
                    JSONObject jSONObjectPut8 = jSONObjectPut7.put("p2p_flow_size", j5);
                    if (this.Za > 0) {
                        j6 = this.C9.LJLI;
                    } else {
                        j6 = 0;
                    }
                    JSONObject jSONObjectPut9 = jSONObjectPut8.put("p2p_mobile_flow_size", j6).put("httpio_play_time", this.C9.LJLIIIL).put("p2pio_play_time", this.C9.LJLIIL).put("multipath_cellular_flow_size", this.C9.LJLJJI).put("multipath_running_status", this.C9.LJLJI).put("switch_cellular_reason", this.C9.LLLZ).put("switch_cellular_detail", this.C9.LLLZIIL).put("switch_cellular_result", this.C9.LLLZL).put("switch_default_reason", this.C9.LLLZI).put("switch_default_detail", this.C9.LLLZIL).put("switch_default_result", this.C9.LLLZLL).put("cellular_total_download_size", this.z4).put("cellular_play_time", this.A4).put("event_key_index", Pe.incrementAndGet());
                    if (z) {
                        i5 = 1;
                    } else {
                        i5 = 0;
                    }
                    JSONObject jSONObjectPut10 = jSONObjectPut9.put("is_first_play", i5).put("p2p_flv_detail", this.de).put("svc_play", this.Xd);
                    if (this.Za > 0) {
                        j7 = this.C9.LJLJJL;
                    } else {
                        j7 = 0;
                    }
                    JSONObject jSONObjectPut11 = jSONObjectPut10.put("http_patch_dts_size", j7);
                    if (this.Za > 0) {
                        j8 = this.C9.LJLJJLL;
                    } else {
                        j8 = 0;
                    }
                    jSONObjectPut11.put("http_substream_size", j8);
                    LJI(jSONObjectLJIILLIIL);
                    LIZJ(jSONObjectLJIILLIIL);
                    LIZIZ(jSONObjectLJIILLIIL);
                    if (this.r != null) {
                        if ("kcp".equals(this.c7)) {
                            j9 = this.C9.LIZLLL;
                        } else {
                            j9 = this.C9.LJFF;
                        }
                        jSONObjectLJIILLIIL.put("tcp_connect_end", j9);
                    } else {
                        jSONObjectLJIILLIIL.put("tcp_connect_end", this.C9.LJFF);
                    }
                    LJFF(jSONObjectLJIILLIIL);
                    if (LJJIZ()) {
                        LJJII(jSONObjectLJIILLIIL);
                    }
                    if (this.ye == 1) {
                        if (this.u) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        JSONObject jSONObjectPut12 = jSONObjectLJIILLIIL.put("ip_from_player_core", i6);
                        if (this.R) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        JSONObject jSONObjectPut13 = jSONObjectPut12.put("open_dns_optimizer", i7);
                        if (this.W) {
                            i8 = 1;
                        } else {
                            i8 = 0;
                        }
                        JSONObject jSONObjectPut14 = jSONObjectPut13.put("hit_node_optimize", i8).put("evaluator_symbol", this.S).put("lss_response_cost", this.T).put("lss_first_response_cost", this.U).put("lss_response_status_code", this.V);
                        if (this.f1580X) {
                            i9 = 1;
                        } else {
                            i9 = 0;
                        }
                        jSONObjectPut14.put("remote_sorted", i9);
                    }
                    if (this.De != 1) {
                        String str2 = this.A;
                        if (str2 == null) {
                            str2 = "none";
                        }
                        jSONObjectLJIILLIIL.put("sdk_params", str2);
                    }
                    String str3 = this.e.LLJJJJLIIL;
                    if (!TextUtils.isEmpty(str3)) {
                        jSONObjectLJIILLIIL.put("liveio_metrics", str3);
                        try {
                            try {
                                JSONObject jSONObject = new JSONObject(str3);
                                Iterator<String> itKeys = jSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    jSONObjectLJIILLIIL.put(next, jSONObject.get(next));
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onSessionStop", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onSessionStop", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            LJLLL();
                        }
                    }
                    this.M4++;
                    LJJJJZ("live_client_monitor_log", jSONObjectLJIILLIIL);
                    this.Kd++;
                    if (this.Id > 0 && ((this.Gd.size() < this.Hd || this.Jd) && (jSONObjectLJJIJL = LJJIJL(jSONObjectLJIILLIIL)) != null)) {
                        this.Gd.add(jSONObjectLJJIJL);
                    }
                } catch (JSONException e3) {
                    e = e3;
                }
            }
            LJLLL();
        }
    }

    public final void LJJI(boolean z) {
        this.H0 = z;
    }

    public final void LJLJLJ(boolean z) {
        this.R = z;
    }

    public final void LJZI(int i) {
        this.Q = i;
    }

    public final void LLFF(long j) {
        C434250Gtg c434250Gtg = this.e;
        if (c434250Gtg != null) {
            c434250Gtg.LLIFFJFJJ = j;
        }
        C434250Gtg c434250Gtg2 = this.C9;
        if (c434250Gtg2 != null) {
            c434250Gtg2.LLIFFJFJJ = j;
        }
    }

    public static long LJII(JSONArray jSONArray) {
        long j = 0;
        for (int i = 0; i < jSONArray.length(); i++) {
            j += JSONArrayProtectorUtils.getInt(jSONArray, i);
        }
        return j;
    }

    public final void LJFF(JSONObject jSONObject) throws JSONException {
        long streamVersion = this.f.getStreamVersion();
        if (streamVersion >= 0) {
            jSONObject.put("stream_version", streamVersion);
        }
    }

    public final void LJI(JSONObject jSONObject) throws JSONException {
        jSONObject.put("view_width", this.f.getVideoRenderViewWidth());
        jSONObject.put("view_height", this.f.getVideoRenderViewHeight());
    }

    public final void LL(int i) {
        if (i == 1 && this.i == 0) {
            this.i = System.currentTimeMillis();
        }
    }

    public final long LJJIIZI(String str) {
        switch (str.hashCode()) {
            case -159477514:
                if (!str.equals("PLAY-FirstFrame")) {
                    return -1L;
                }
                return this.eb;
            case 61193033:
                if (!str.equals("PLAY-FirstFrameDownloadSpeed")) {
                    return -1L;
                }
                return this.e.LJLLLLLL;
            case 1653721288:
                if (!str.equals("PLAY-StartTs")) {
                    return -1L;
                }
                return this.e.LIZ;
            default:
                return -1L;
        }
    }

    public final void LJJLIIIJL(String str) {
        if (this.f == null) {
            return;
        }
        try {
            JSONObject jSONObjectLJIILL = LJIILL();
            jSONObjectLJIILL.put("event_key", "recved_spspps").put("spspps", str);
            LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
            long j = this.M4;
            if (j > 0) {
                this.M4 = j + 1;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onRecvedSPSPPS", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJLLI(JSONObject jSONObject) throws JSONException {
        if (TextUtils.equals(this.c7, "quic") || TextUtils.equals(this.c7, "quicu")) {
            jSONObject.put("quic_open_result", this.e.LLJJIJI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("quic_open_result = ");
            sb.append(this.e.LLJJIJI);
            MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
        }
    }

    public final void LJZL(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.l7 = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "setHttpxParams", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LLF(ILiveSettingBundle iLiveSettingBundle) {
        this.E6 = iLiveSettingBundle;
        if (iLiveSettingBundle != null) {
            this.B9 = ((Integer) iLiveSettingBundle.getSettingsValueForKey("live_sdk_should_report_session_stop", 0)).intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable report sessionstop: ");
            sb.append(this.B9);
            MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
            if (this.B9 == 1) {
                this.C9 = new C434250Gtg();
            }
        }
    }

    public final void LLFZ(int i) {
        C434250Gtg c434250Gtg;
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager != null && this.d != null && (c434250Gtg = this.e) != null) {
            if (i == 1) {
                this.zd = c434250Gtg.LJJZ;
                this.Ad = c434250Gtg.LJLLILLLL;
                this.Bd = c434250Gtg.LJJLL;
                this.Cd = c434250Gtg.LJLLL;
                this.k8 = c434250Gtg.LJLLJ;
            }
            videoLiveManager.getLogInfo(c434250Gtg, i);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            int i = message.what;
            if (101 == i) {
                LJLJLLL(false, 0L, 0L, 0L, 0L);
            } else if (102 == i) {
                LLII();
                MyLog.i("zdh", "update session series");
                if (this.h) {
                    this.c.sendEmptyMessageDelayed(102, 5000L);
                }
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LIZIZ(JSONObject jSONObject) throws JSONException {
        int sharpenNotUseReason;
        jSONObject.put("sharpen_used", this.X6 ? 1 : 0);
        if (this.X6) {
            jSONObject.put("sharpen_level", this.f.getSharpenLevel());
        }
        if (this.X6) {
            jSONObject.put("sharpen_alg_type", this.f.getSharpenAlgType());
        }
        jSONObject.put("sharpen_enabled", this.f.getSharpenState() ? 1 : 0);
        if (this.X6) {
            sharpenNotUseReason = 0;
        } else {
            sharpenNotUseReason = this.f.getSharpenNotUseReason();
        }
        jSONObject.put("sharpen_not_use_reason", sharpenNotUseReason);
        if (this.X6) {
            jSONObject.put("sharpen_process_cost", this.f.getEffectProcessCost(1));
            jSONObject.put("sharpen_process_success_rate", this.f.getEffectProcessSuccessRate(1));
        }
    }

    public final void LIZJ(JSONObject jSONObject) throws JSONException {
        int sRNotUseReason;
        boolean z = this.W6;
        LIZLLL(jSONObject, z);
        if (z) {
            jSONObject.put("sr_alg_type", this.f.getSRAlgType());
        }
        jSONObject.put("nnsr_enabled", this.f.getSRState() ? 1 : 0);
        if (this.W6) {
            sRNotUseReason = 0;
        } else {
            sRNotUseReason = this.f.getSRNotUseReason();
        }
        jSONObject.put("sr_not_use_reason", sRNotUseReason);
        if (this.W6) {
            jSONObject.put("sr_process_cost", this.f.getEffectProcessCost(5));
            jSONObject.put("sr_process_success_rate", this.f.getEffectProcessSuccessRate(5));
        }
    }

    public final void LJJJLL(String str) {
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager == null) {
            return;
        }
        videoLiveManager.getLogInfo(this.e, 2);
        JSONObject jSONObjectLJIILL = LJIILL();
        if (jSONObjectLJIILL != null) {
            try {
                jSONObjectLJIILL.put("event_key", "illegal_call").put("api_name", str);
                LJLLI(jSONObjectLJIILL);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onIllegalAPICall", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJJJZ(boolean z) {
        String str;
        int i;
        int i2;
        if (this.Y5 == 1) {
            C434280Gtj c434280Gtj = C434490Gu4.LIZ;
            if (z) {
                i2 = 8013;
            } else {
                i2 = 8014;
            }
            String str2 = this.q4;
            c434280Gtj.getClass();
            C434280Gtj.LIZLLL(i2, -1, str2);
        }
        if (this.b6 == 1) {
            LiveIOWrapper liveIOWrapperLIZIZ = LiveIOWrapper.LIZIZ();
            if (z) {
                i = 1008;
            } else {
                i = 1009;
            }
            liveIOWrapperLIZIZ.LJI(i, this.f.getLiveIOSessionId(), -1L);
        }
        JSONObject jSONObjectLJIILL = LJIILL();
        if (jSONObjectLJIILL != null) {
            try {
                JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "link");
                if (z) {
                    str = "start";
                } else {
                    str = "end";
                }
                jSONObjectPut.put("info", str);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onLink", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJJLIIIJJIZ(String str) {
        if (this.f == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (str != null) {
                jSONObject.put("product_line", "rts");
                jSONObject.put("rtc_trace_info", str);
                if (!str.isEmpty() && str.contains("rts_play_stop")) {
                    this.j9 = new JSONObject(str).optString("event_message");
                }
            }
            LJJJJZ("live_webrtc_monitor_log", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onRecvedRtcTraceInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJLIIJ(int i) {
        this.z5++;
        this.A5++;
        this.f.getLogInfo(this.e, 2);
        JSONObject jSONObjectLJIILL = LJIILL();
        LJIIIZ();
        if (jSONObjectLJIILL != null) {
            try {
                jSONObjectLJIILL.put("event_key", "retry").put(MiPushCommandMessage.KEY_REASON, this.N4).put("code", i).put("socket_err_code", this.e.LLJJ).put("socket_err_type", this.e.LLJILLL).put("render_fail_type", this.O4);
                LJLLI(jSONObjectLJIILL);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                LJJJJ();
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onRetry", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJJLIL(int i) {
        if (i == 1) {
            if (this.G4 && !this.rd) {
                this.pd = System.currentTimeMillis();
                this.qd = System.currentTimeMillis();
            }
            this.rd = true;
            return;
        }
        if (i != 2) {
            return;
        }
        if (this.G4 && this.pd > 0 && this.qd > 0 && this.rd) {
            this.sd += System.currentTimeMillis() - this.pd;
            this.td += System.currentTimeMillis() - this.qd;
        }
        this.rd = false;
    }

    public final void LJL(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("start_time", this.uc);
            jSONObject.put("duration", System.currentTimeMillis() - this.uc);
            jSONObject.put("average_db", i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("silence end: ");
            sb.append(jSONObject);
            MyLog.d("LiveLoggerService", StringBuilderCache.release(sb));
            JSONObject jSONObject2 = this.vc;
            if (jSONObject2 != null) {
                jSONObject2.put(String.valueOf(this.tc), jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onSilenceEnd", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LLI(String str) {
        if (str == null) {
            MyLog.d("LiveLoggerService", O.C("no p2pinfo, sessionid:", this.q4));
            return;
        }
        try {
            JSONObject jSONObjectLJIILJJIL = LJIILJJIL(new JSONArray(str));
            if (this.qe == 1) {
                return;
            }
            this.de = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILJJIL);
            this.ce.add(new JSONObject(this.de));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "updateP2PInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static JSONObject LJJIJL(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject.has("total_download_size")) {
                jSONObject2.put("total_download_size", jSONObject.get("total_download_size"));
            }
            if (jSONObject.has("play_size")) {
                jSONObject2.put("play_size", jSONObject.get("play_size"));
            }
            if (jSONObject.has("play_time")) {
                jSONObject2.put("play_time", jSONObject.get("play_time"));
            }
            if (jSONObject.has("http_flow_size")) {
                jSONObject2.put("http_flow_size", jSONObject.get("http_flow_size"));
            }
            if (jSONObject.has("p2p_flow_size")) {
                jSONObject2.put("p2p_flow_size", jSONObject.get("p2p_flow_size"));
            }
            if (jSONObject.has("p2p_mobile_flow_size")) {
                jSONObject2.put("p2p_mobile_flow_size", jSONObject.get("p2p_mobile_flow_size"));
            }
            if (jSONObject.has("ab_group_id")) {
                jSONObject2.put("ab_group_id", jSONObject.get("ab_group_id"));
            }
            if (jSONObject.has("live_stream_session_id")) {
                jSONObject2.put("session_id", jSONObject.get("live_stream_session_id"));
            }
            jSONObject2.put("client_timestamp", jSONObject.get("client_timestamp"));
            return jSONObject2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "getSessionStopStr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LJJJIL(boolean z) {
        long jCurrentTimeMillis;
        long j;
        int i;
        int i2;
        if (this.f != null && this.d != null) {
            if (this.e.LJIILL > this.T7) {
                jCurrentTimeMillis = System.currentTimeMillis();
                j = this.e.LJIILL;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                j = this.T7;
            }
            long j2 = jCurrentTimeMillis - j;
            if (this.X7 > 0) {
                if (this.N7 > this.Q7) {
                    i2 = 3;
                } else {
                    i2 = 4;
                }
                this.O7 = i2;
            }
            try {
                JSONObject jSONObjectLJIILL = LJIILL();
                JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "abr_session").put("current_resolution", this.G7).put("current_bitrate", this.N7).put("previous_resolution", this.P7).put("previous_bitrate", this.Q7).put("stall_count", this.R7).put("stall_time", this.S7).put("startup_type", this.O7).put("play_time", j2).put("switch_cost", this.X7).put("abr_switch_info", this.Y7).put("is_last", z);
                if (z) {
                    i = this.K7 + 1;
                } else {
                    i = this.K7;
                }
                jSONObjectPut.put("abr_switch_count", i);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j3 = this.M4;
                if (j3 > 0) {
                    this.M4 = j3 + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onAbrSessionStop", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LJJJJ();
            this.R7 = 0L;
            this.S7 = 0L;
            this.T7 = System.currentTimeMillis();
        }
    }

    public final void LJJLIIIJILLIZJL(int i) {
        long jCurrentTimeMillis;
        long j;
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager == null) {
            return;
        }
        try {
            videoLiveManager.getLogInfo(this.e, 0);
            JSONObject jSONObjectLJIIZILJ = LJIIZILJ(this.e, this.f1581Y, i);
            if (jSONObjectLJIIZILJ == null) {
                return;
            }
            if (i == -1) {
                if (!this.G4) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j = this.e.LIZ;
                } else if (this.E9 > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j = this.E9;
                }
                i = (int) (jCurrentTimeMillis - j);
            }
            jSONObjectLJIIZILJ.put("event_key", "pull_restart_success").put("stall_time", i).put("start", this.E9).put("cmd", this.Vd).put("mode", this.Wd);
            LJJJJZ("live_client_monitor_log", jSONObjectLJIIZILJ);
            long j2 = this.M4;
            if (j2 > 0) {
                this.M4 = j2 + 1;
            }
            this.Wd = "";
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onPullStartSuccess", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJLL(LiveError liveError) {
        int i;
        this.f.getLogInfo(this.e, 2);
        JSONObject jSONObjectLJIILL = LJIILL();
        if (jSONObjectLJIILL != null) {
            try {
                JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "prepare_result").put("error_msg", liveError.getInfoJSON()).put("result", liveError.code).put("stream_type", this.e.LLLLIIL).put("suggest_format", this.b7).put("suggest_protocol", this.d7).put("suggest_access_code", this.i7);
                if (this.f.getSRState()) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObjectPut.put("nnsr_enabled", i).put("sharpen_enabled", this.f.getSharpenState() ? 1 : 0);
                if (this.De != 1) {
                    String str = this.A;
                    if (str == null) {
                        str = "none";
                    }
                    jSONObjectLJIILL.put("sdk_params", str);
                }
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onSDKDNSError", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJLJI(String str) {
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("sdk_version")) {
                this.D = JSONObjectProtectorUtils.getString(jSONObject, "sdk_version");
            }
            if (jSONObject.has("platform")) {
                this.E = JSONObjectProtectorUtils.getString(jSONObject, "platform");
            }
            if (jSONObject.has("os_version")) {
                this.F = JSONObjectProtectorUtils.getString(jSONObject, "os_version");
            }
            if (jSONObject.has("model")) {
                this.G = JSONObjectProtectorUtils.getString(jSONObject, "model");
            }
            if (jSONObject.has("start_time")) {
                this.H = JSONObjectProtectorUtils.getString(jSONObject, "start_time");
            }
            if (jSONObject.has("is_hardware_encode")) {
                this.I = JSONObjectProtectorUtils.getInt(jSONObject, "is_hardware_encode");
            }
            if (jSONObject.has("min_bitrate")) {
                this.f1578J = JSONObjectProtectorUtils.getInt(jSONObject, "min_bitrate");
            }
            if (jSONObject.has("max_bitrate")) {
                this.K = JSONObjectProtectorUtils.getInt(jSONObject, "max_bitrate");
            }
            if (jSONObject.has("default_bitrate")) {
                this.L = JSONObjectProtectorUtils.getInt(jSONObject, "default_bitrate");
            }
            if (jSONObject.has("hit_node_optimize")) {
                this.M = JSONObjectProtectorUtils.getInt(jSONObject, "hit_node_optimize");
            }
            if (jSONObject.has("push_protocol")) {
                this.N = JSONObjectProtectorUtils.getString(jSONObject, "push_protocol");
            }
            if (jSONObject.has("qId")) {
                this.f1579O = JSONObjectProtectorUtils.getString(jSONObject, "qId");
            }
            if (jSONObject.has("link_info")) {
                this.P = JSONObjectProtectorUtils.getString(jSONObject, "link_info");
            }
            if (jSONObject.has("h_id")) {
                this.y9 = JSONObjectProtectorUtils.getInt(jSONObject, "h_id");
            }
            if (jSONObject.has("s_id")) {
                this.z9 = JSONObjectProtectorUtils.getInt(jSONObject, "s_id");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onUpdateMetaData", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJLL(JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        String str3;
        if (TextUtils.equals(this.u4, "cmaf")) {
            String str4 = "";
            if (TextUtils.isEmpty(this.e.LJJIJIIJI)) {
                str = "";
            } else {
                str = this.e.LJJIJIIJI;
            }
            jSONObject.put("cmaf_video_request_log", str);
            if (TextUtils.isEmpty(this.e.LJJIJIIJIL)) {
                str2 = "";
            } else {
                str2 = this.e.LJJIJIIJIL;
            }
            jSONObject.put("cmaf_audio_request_log", str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cmaf_video_request_log = ");
            sb.append(this.e.LJJIJIIJI);
            sb.append("\tcmaf_audio_request_log = ");
            sb.append(this.e.LJJIJIIJIL);
            MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(this.e.LJJIJIL)) {
                str3 = "";
            } else {
                str3 = this.e.LJJIJIL;
            }
            jSONObject.put("cmaf_video_req_no_series", str3);
            if (!TextUtils.isEmpty(this.e.LJJIJL)) {
                str4 = this.e.LJJIJL;
            }
            jSONObject.put("cmaf_audio_req_no_series", str4);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cmaf_video_req_no_series = ");
            sb2.append(this.e.LJJIJIL);
            sb2.append("\tcmaf_audio_req_no_series = ");
            sb2.append(this.e.LJJIJL);
            MyLog.i("LiveLoggerService", StringBuilderCache.release(sb2));
        }
    }

    public final void LLIIII(long j) {
        long jCurrentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        if (this.D9) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.F9;
        } else {
            jCurrentTimeMillis = 0;
        }
        try {
            if (this.qe != 1) {
                jSONObject.put("exception_code", 3);
            } else {
                jSONObject.put("exception_code", 1);
            }
            jSONObject.put("httpio_play_time", jCurrentTimeMillis);
            jSONObject.put("p2pio_play_time", 0);
            jSONObject.put("group_id", 0);
            jSONObject.put("group_reason", 0);
            jSONObject.put("group_enter_reason", 0);
            jSONObject.put("p2p_onlines", 0);
            jSONObject.put("http_flow_size", j);
            jSONObject.put("p2p_flow_size", 0);
            jSONObject.put("p2p_mobile_flow_size", 0);
            jSONObject.put("buffer_not_satify_p2p_times", 0);
            jSONObject.put("buffer_not_satify_p2p_value", 0);
            jSONObject.put("first_time_h2p_buffer", 0);
            jSONObject.put("http_patch_dts_size", 0);
            jSONObject.put("http_substream_size", 0);
            jSONObject.put("session_id", this.q4);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "configTrafficInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.de = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        this.ce.add(jSONObject);
    }

    public final void LJIIL(int i) {
        if (this.F5) {
            if (this.H8 == null) {
                this.H8 = new LinkedBlockingQueue<>(32);
            }
            if (this.H8.contains(Integer.valueOf(i))) {
                return;
            }
            this.C8++;
            int i2 = this.A8;
            if (i2 >= i && Math.abs(i2 - i) > 32 && i < 200) {
                this.B8 += (this.G8 - this.F8) + 1;
                this.F8 = 1;
                this.G8 = -1;
                while (this.H8.poll() != null) {
                }
            }
            if (this.H8.remainingCapacity() == 0) {
                this.H8.poll();
            }
            this.H8.offer(Integer.valueOf(i));
            int i3 = this.F8;
            if (i3 == -1 || i3 > i) {
                this.F8 = i;
            }
            int i4 = this.G8;
            if (i4 == -1 || i > i4) {
                this.G8 = i;
            }
            if (Math.abs(this.A8 - i) > 32 && this.A8 != -1) {
                if (this.I8.equals("none")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.A8);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(i);
                    this.I8 = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.I8);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(this.A8);
                    sb2.append(Constants.COLON_SEPARATOR);
                    sb2.append(i);
                    this.I8 = StringBuilderCache.release(sb2);
                }
            }
        } else {
            this.C8++;
            this.B8++;
            int i5 = this.A8;
            if (i5 >= 0) {
                if (i <= i5) {
                    LJLIL(4, i, i5);
                    if (i == 1) {
                        this.D8++;
                        this.E8++;
                    }
                } else {
                    this.D8++;
                    this.E8++;
                    if (i - i5 > 1 && !this.f.getIsRetrying()) {
                        LJLIL(3, i, this.A8);
                        int i6 = this.B8;
                        int i7 = this.A8;
                        this.B8 = i6 + ((i - i7) - 1);
                        this.D8 += (i - i7) - 1;
                    }
                }
            }
        }
        this.A8 = i;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(3:26|6|(3:8|(2:10|30)(1:31)|11)(1:29))|3|4|24) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x01a3, code lost:
    
        r4 = e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIILJJIL(org.json.JSONArray r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434240Gtf.LJIILJJIL(org.json.JSONArray):org.json.JSONObject");
    }

    public final void LJJII(JSONObject jSONObject) throws JSONException {
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager != null && videoLiveManager.isRtmSessionStopEnable() && jSONObject != null) {
            try {
                this.f.getRTMSessionLogInfo(this.Q8);
                jSONObject.put("start_time", this.e.LIZ).put("sdk_session_start", this.Q8.LLLFZ).put("sdk_dns_end", this.Q8.LIZIZ).put("rtm_init_end", this.Q8.LLLI).put("rtm_signal_offer_created", this.Q8.LLLII).put("rtm_signal_dns_analysis_end", this.Q8.LLLIIII).put("rtm_signal_transport_connected", this.Q8.LLLIIIIL).put("rtm_signal_offer_sent", this.Q8.LLLIIIL).put("rtm_signal_answer_received", this.Q8.LLLIIL).put("rtm_signal_answer_updated", this.Q8.LLLIILIL).put("rtc_start_end", this.Q8.LLLILZJ).put("rtm_data_ice_connect_start", this.Q8.LLLIL).put("rtm_data_ice_connected", this.Q8.LLLILZ).put("rtm_data_first_video_packet", this.Q8.LJIIJJI).put("rtm_data_first_audio_packet", this.Q8.LJIIL).put("rtm_data_first_video_frame_end", this.Q8.LLLILZLLLI).put("rtm_data_first_audio_frame_end", this.Q8.LLLIZZ).put("rtm_data_first_video_frame_decode_start", this.Q8.LLLJ).put("rtm_data_first_audio_frame_decode_start", this.Q8.LLLJIL).put("rtm_data_first_video_frame_decoded", this.Q8.LJIILIIL).put("rtm_data_first_video_frame_rendered", this.Q8.LJIILL).put("rtm_first_frame_time_info", this.Q8.LLLLII).put("rtm_start_play_stats", this.Q8.LLLLIIIILLL).put("sdk_session_stop", System.currentTimeMillis()).put("retry", this.A5).put("error_code", this.R8);
                if (!TextUtils.isEmpty(this.Yd)) {
                    jSONObject.put("server_expr_tag", this.Yd);
                }
                if (!TextUtils.isEmpty(this.Zd)) {
                    jSONObject.put("server_expr_id", this.Zd);
                }
                VideoLiveManager videoLiveManager2 = this.f;
                if (videoLiveManager2 != null) {
                    videoLiveManager2.onRTMLog(5, O.C("report rtm_session_stop rtm_first_frame_time_info: ", this.Q8.LLLLII));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "fixRtmSessionStopInfo", "org/json/JSONException", ProfileManager.VERSION);
                this.f.onRTMLog(6, O.C("fixRtmSessionStopInfo error msg: ", e.toString()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ(int r13) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434240Gtf.LJJLIIIIJ(int):void");
    }

    public final void LJLJJI(JSONObject jSONObject) {
        long j;
        C434330Gto c434330Gto;
        long j2;
        try {
            if (this.Dc == 1) {
                if (!this.Fc.isEmpty()) {
                    if (!jSONObject.has("source") && this.Ec != 1) {
                        MyLog.i("LiveLoggerService", "sei_delay parse roll back, json has not source obj");
                    } else if (!this.Fc.containsKey(jSONObject.optString("source", ""))) {
                        if (this.Ec != 1) {
                            MyLog.i("LiveLoggerService", "sei_delay parse roll back, we never get source in array");
                        } else {
                            return;
                        }
                    } else {
                        MyLog.i("LiveLoggerService", "sei_delay parse successfully ");
                        this.Ec = 1;
                    }
                } else {
                    MyLog.i("LiveLoggerService", "sei_delay parse roll back, we never config source Map");
                }
            }
            if (jSONObject.has("ts")) {
                long j3 = JSONObjectProtectorUtils.getLong(jSONObject, "ts");
                if (this.W5 != 1 || !jSONObject.has("tt_ntp") || JSONObjectProtectorUtils.getInt(jSONObject, "tt_ntp") != 1) {
                    if (this.T5 && !jSONObject.has("tt_ntp")) {
                        C434330Gto c434330Gto2 = this.P5;
                        if (c434330Gto2 != null) {
                            QmiHandler.removeCallbacksAndMessages2(c434330Gto2.LIZIZ, null);
                        }
                        this.T5 = false;
                    }
                    this.Q5 = false;
                    j = 0;
                } else {
                    if (!this.T5 && (c434330Gto = this.P5) != null) {
                        c434330Gto.LIZ(103);
                        this.T5 = true;
                    }
                    j = this.X5;
                    this.Q5 = true;
                }
                if (jSONObject.has("ntp_diff")) {
                    this.R5 = jSONObject.optInt("ntp_diff", 0);
                }
                if (jSONObject.has("stream_delay")) {
                    j2 = JSONObjectProtectorUtils.getLong(jSONObject, "stream_delay");
                } else {
                    j2 = -1;
                }
                if (this.V5 == 1 && jSONObject.has("tt_ntp") && JSONObjectProtectorUtils.getInt(jSONObject, "tt_ntp") == 1) {
                    VideoLiveManager videoLiveManager = this.f;
                    if (videoLiveManager != null) {
                        this.X5 = videoLiveManager.getNtpTimeDiff();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ntp_time_diff:");
                        sb.append(this.X5);
                        MyLog.d("ntp", StringBuilderCache.release(sb));
                    }
                    j = this.X5;
                    this.Q5 = true;
                }
                this.e.LLIIII = (System.currentTimeMillis() - j3) + j;
                this.e.LLIIIILZ = j2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sei_delay: ");
                sb2.append(this.e.LLIIII);
                sb2.append(", push delay: ");
                sb2.append(this.e.LLIIIILZ);
                MyLog.i("LiveLoggerService", StringBuilderCache.release(sb2));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onUpdateSeiDelay", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LLIFFJFJJ(JSONObject jSONObject) {
        if (jSONObject.has("event_message")) {
            String strOptString = jSONObject.optString("event_message");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("eventMessage:");
            sb.append(strOptString);
            MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(strOptString) && jSONObject.has("phase_timestamp")) {
                if (TextUtils.equals("dns resolved", strOptString)) {
                    if (jSONObject.has("request_ip")) {
                        String strOptString2 = jSONObject.optString("request_ip");
                        if (!strOptString2.equals(this.Y8)) {
                            this.f1584t = strOptString2;
                            this.a9 = 0;
                        } else {
                            this.a9 = 1;
                        }
                    }
                    this.b9 = Long.parseLong(jSONObject.optString("phase_timestamp"));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mRtcDnsTimeStamp:");
                    sb2.append(this.b9);
                    MyLog.i("LiveLoggerService", StringBuilderCache.release(sb2));
                    return;
                }
                if (!TextUtils.equals("tcp connected", strOptString) && !TextUtils.equals("quic connected", strOptString) && !TextUtils.equals("send request", strOptString)) {
                    if (TextUtils.equals("tls handshaked", strOptString)) {
                        this.d9 = Long.parseLong(jSONObject.optString("phase_timestamp"));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("mRtcTlsHandshakedTimeStamp:");
                        sb3.append(this.d9);
                        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb3));
                        return;
                    }
                    if (!TextUtils.equals("response received", strOptString) && !TextUtils.equals("remote answer got", strOptString)) {
                        return;
                    }
                    this.e9 = Long.parseLong(jSONObject.optString("phase_timestamp"));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("mRtcTcpFirstPackageTimeStamp:");
                    sb4.append(this.e9);
                    MyLog.i("LiveLoggerService", StringBuilderCache.release(sb4));
                    return;
                }
                this.c9 = Long.parseLong(jSONObject.optString("phase_timestamp"));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("mRtcTcpConnectTimeStamp:");
                sb5.append(this.c9);
                MyLog.i("LiveLoggerService", StringBuilderCache.release(sb5));
            }
        }
    }

    public final JSONObject LJIJJ(C434250Gtg c434250Gtg) throws JSONException {
        JSONArray jSONArray;
        long j;
        JSONObject jSONObjectLJIILL = LJIILL();
        if (jSONObjectLJIILL != null) {
            JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "session_first_frame").put("total_cost", c434250Gtg.LJIILL - c434250Gtg.LIZ).put("start", this.C9.LIZ).put("sdk_dns_analysis_end", c434250Gtg.LIZIZ).put("prepare_block_end", c434250Gtg.LIZJ);
            long j2 = c434250Gtg.LJJ;
            if (j2 <= 0) {
                j2 = c434250Gtg.LIZLLL;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("tfo_fall_back_time", j2).put("pre_connect", this.j6).put("request_cdn_cached", c434250Gtg.LJJLIIIJLLLLLLLZ).put("request_time_to_source", c434250Gtg.LJJLIL).put("request_time_for_cdn", c434250Gtg.LJJLJLI).put("http_req_finish_time", c434250Gtg.LJJLIIIJJIZ).put("http_res_finish_time", c434250Gtg.LJJLIIIJL).put("first_video_package_end", c434250Gtg.LJIIJJI).put("first_audio_package_end", c434250Gtg.LJIIL).put("first_video_frame_decode_end", c434250Gtg.LJIILIIL).put("first_audio_frame_decode_end", c434250Gtg.LJIILJJIL).put("first_frame_from_player_core", c434250Gtg.LJIIZILJ).put("first_frame_render_end", c434250Gtg.LJIILL).put("video_param_send_outlet_time", c434250Gtg.LLIIZ).put("first_video_frame_send_outlet_time", c434250Gtg.LLIL).put("set_surface_time", this.T6).put("set_surface_cost", this.S6).put("video_render_type", c434250Gtg.LLILII).put("video_device_open_start", c434250Gtg.LJIJI).put("video_device_open_end", c434250Gtg.LJIJJ).put("audio_device_open_start", c434250Gtg.LJIJJLI).put("audio_device_open_end", c434250Gtg.LJIL).put("video_device_wait_start", c434250Gtg.LLILLIZIL).put("video_device_wait_end", c434250Gtg.LLILLJJLI).put("find_stream_info_start", c434250Gtg.LLILIL).put("find_stream_info_end", c434250Gtg.LLILL).put("video_first_pkt_pos", c434250Gtg.LJJL).put("video_first_pkt_pts", c434250Gtg.LJJLI).put("audio_first_pkt_pos", c434250Gtg.LJJLIIIIJ).put("audio_first_pkt_pts", c434250Gtg.LJJLIIIJ).put("video_buffer_time", c434250Gtg.LLFF).put("audio_buffer_time", c434250Gtg.LLFFF).put("download_speed", c434250Gtg.LJLLLLLL).put("first_sei_delay", c434250Gtg.LLIIII).put("response_header_X-Server-IP", c434250Gtg.LLILZIL).put("response_header_Via", c434250Gtg.LLILZLL).put("prepare_end", c434250Gtg.LJIJ).put("drop_audio_pts_diff", c434250Gtg.LJJLIIIJILLIZJL).put("drop_audio_cost", c434250Gtg.LJJLIIIJJI).put("enable_tcp_fast_open", this.u8).put("tfo_success", c434250Gtg.LLLLIILLL).put("abr_check_enhance", this.L8);
            if (this.w8 == null) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray((Collection) this.w8);
            }
            jSONObjectPut2.put("optimize_backup_ips", jSONArray).put("suggest_format", this.b7).put("suggest_protocol", this.d7).put("suggest_access_code", this.i7).put("container_fps", this.Z6).put("used_drm", this.Db).put("ipv6_probe_result", c434250Gtg.LLLLJ).put("http_open_start", c434250Gtg.LJI).put("trans_open_start", c434250Gtg.LJII).put("socket_create_end", c434250Gtg.LJIIIIZZ).put("3xx_happen_time", c434250Gtg.LJIIIZ).put("trans_strategy_params", this.Ub).put("trans_params_bandwidth", this.Vb).put("trans_params_bandwidth_decision", this.Wb).put("is_free_flow", this.Q).put("enable_fast_first_frame", this.q7).put("preplay_enter_room_timestamp", this.vd).put("event_key_index", Ne.incrementAndGet()).put("UseRedirectedIp", this.k6).put("UsePreconnectIp", this.m6);
            long j3 = this.vd;
            if (j3 != -1) {
                long j4 = c434250Gtg.LJIILIIL;
                if (j3 > j4) {
                    this.wd = j3 - j4;
                }
            }
            if (j3 != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preplay enter room at: ");
                sb.append(this.vd);
                sb.append(", wait cost: ");
                sb.append(this.wd);
                MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
            }
            if (this.Db == 1) {
                jSONObjectLJIILL.put("drm_get_secret_key_end", this.Eb);
            }
            if (!LJJIZ() && !LJJJ()) {
                jSONObjectLJIILL.put("player_dns_analysis_end", c434250Gtg.LIZLLL);
                jSONObjectLJIILL.put("player_open_input_start", c434250Gtg.LJ);
                if ("kcp".equals(this.c7)) {
                    j = c434250Gtg.LIZLLL;
                } else {
                    j = c434250Gtg.LJFF;
                }
                jSONObjectLJIILL.put("tcp_connect_end", j);
                jSONObjectLJIILL.put("tcp_first_package_end", c434250Gtg.LJIIJ);
            } else {
                jSONObjectLJIILL.put("player_dns_analysis_end", this.b9);
                jSONObjectLJIILL.put("rtc_use_sdk_dns", this.a9);
                jSONObjectLJIILL.put("tcp_connect_end", this.c9);
                jSONObjectLJIILL.put("rtc_tls_handshake_end", this.d9);
                jSONObjectLJIILL.put("tcp_first_package_end", this.e9);
                jSONObjectLJIILL.put("rtc_inited_end", c434250Gtg.LLLI);
                jSONObjectLJIILL.put("rtc_offer_send_end", c434250Gtg.LLLIIIL);
                jSONObjectLJIILL.put("rtc_answer_recv_end", c434250Gtg.LLLIIL);
                jSONObjectLJIILL.put("rtc_ice_connected_time", c434250Gtg.LLLILZ);
                jSONObjectLJIILL.put("rtc_start_end", c434250Gtg.LLLILZJ);
                jSONObjectLJIILL.put("rtc_preload_result", LJJIJIIJIL());
                jSONObjectLJIILL.put("first_audio_frame_decode_start", c434250Gtg.LLLJIL);
                jSONObjectLJIILL.put("first_video_frame_decode_start", c434250Gtg.LLLJ);
                jSONObjectLJIILL.put("first_audio_frame_end", c434250Gtg.LLLIZZ);
                jSONObjectLJIILL.put("first_video_frame_end", c434250Gtg.LLLILZLLLI);
                if (LJJJ()) {
                    jSONObjectLJIILL.put("player_open_input_start", c434250Gtg.LJ);
                }
            }
            int i = this.b4;
            if (i != -1) {
                jSONObjectLJIILL.put("audio_timescale_enable", i);
            }
            if (this.M7) {
                jSONObjectLJIILL.put("abr_startup_bitrate", c434250Gtg.LLF);
                jSONObjectLJIILL.put("abr_request_url", c434250Gtg.LLLLZLLIL);
            }
            LJFF(jSONObjectLJIILL);
            return jSONObjectLJIILL;
        }
        return null;
    }

    public final void LJLI(int i) {
        if (this.N4 == -100015) {
            this.N4 = 0;
        }
        if (!this.k5 || LJJIZ()) {
            return;
        }
        this.k5 = false;
        this.f.getLogInfo(this.e, 6);
        JSONObject jSONObjectLJIILL = LJIILL();
        if (this.q6 == null) {
            this.q6 = new ArrayList<>();
        }
        if (this.r6 == null) {
            this.r6 = new ArrayList<>();
        }
        this.q6.add(Long.valueOf(this.s6));
        this.q6.add(Long.valueOf(-(System.currentTimeMillis() - this.e.LIZ)));
        this.r6.add(Integer.valueOf(this.Td));
        if (this.s5 == 0) {
            this.s5 = System.currentTimeMillis();
        }
        if (this.B9 == 1 && this.P9 == 0) {
            this.P9 = System.currentTimeMillis();
        }
        if (jSONObjectLJIILL != null && this.P4 != 0) {
            try {
                if (this.Q4 != 0) {
                    this.l5++;
                    this.m5 = (int) (this.m5 + (System.currentTimeMillis() - this.Q4));
                    if (this.w) {
                        this.a5++;
                        this.b5 = (int) (this.b5 + (System.currentTimeMillis() - this.Q4));
                    }
                }
                this.S4++;
                this.T4 += System.currentTimeMillis() - this.P4;
                this.Gb += System.currentTimeMillis() - this.P4;
                if (this.S4 >= this.B4) {
                    if (this.I4 != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.w4);
                        sb.append(",[play_time:");
                        sb.append(System.currentTimeMillis() - this.I4);
                        sb.append(", behavior:");
                        sb.append(-3);
                        sb.append("]");
                        this.w4 = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.w4);
                        sb2.append(",[no_first_frame, behavior:");
                        sb2.append(-3);
                        sb2.append("]");
                        this.w4 = StringBuilderCache.release(sb2);
                    }
                    VideoLiveManager videoLiveManager = this.f;
                    x xVar = videoLiveManager.mObserver;
                    if (xVar != null) {
                        xVar.onNetworkQualityChanged(-2, "to_much_stall");
                    } else {
                        ILiveListener iLiveListener = videoLiveManager.mListener;
                        if (iLiveListener != null) {
                            iLiveListener.onNetworkQualityChanged(-2, "to_much_stall");
                        }
                    }
                    this.B4 += VideoLiveManager.mNetworkBehaviorStallCountThreshlod;
                }
                if (this.T4 >= this.C4) {
                    if (this.I4 != 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(this.w4);
                        sb3.append(",[play_time:");
                        sb3.append(System.currentTimeMillis() - this.I4);
                        sb3.append(", behavior:");
                        sb3.append(-3);
                        sb3.append("]");
                        this.w4 = StringBuilderCache.release(sb3);
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(this.w4);
                        sb4.append(",[no_first_frame, behavior:");
                        sb4.append(-3);
                        sb4.append("]");
                        this.w4 = StringBuilderCache.release(sb4);
                    }
                    VideoLiveManager videoLiveManager2 = this.f;
                    x xVar2 = videoLiveManager2.mObserver;
                    if (xVar2 != null) {
                        xVar2.onNetworkQualityChanged(-2, "to_much_stall");
                    } else {
                        ILiveListener iLiveListener2 = videoLiveManager2.mListener;
                        if (iLiveListener2 != null) {
                            iLiveListener2.onNetworkQualityChanged(-2, "to_much_stall");
                        }
                    }
                    this.C4 += VideoLiveManager.mNetworkBehaviorStallTimeThreshlod;
                }
                if (this.w) {
                    this.V4++;
                    this.U4 += System.currentTimeMillis() - this.P4;
                }
                if (this.B9 == 1) {
                    this.I9++;
                    this.J9 += System.currentTimeMillis() - this.P4;
                }
                this.R7++;
                this.S7 += System.currentTimeMillis() - this.P4;
                if (this.Fd.get()) {
                    this.Dd += System.currentTimeMillis() - Math.max(this.P4, this.Ed);
                }
                jSONObjectLJIILL.put("event_key", "stall").put("stall_start", this.P4).put("stall_end", System.currentTimeMillis()).put("video_buffer_time_stall_start", this.e.LLJL).put("audio_buffer_time_stall_start", this.e.LLJLIL).put("video_buffer_time_stall_end", this.e.LLJLILLLLZIIL).put("audio_buffer_time_stall_end", this.e.LLJLL).put("last_res", this.H7).put("stall_start_sub_scene", this.Ld).put("stall_start_ver", this.Md).put(MiPushCommandMessage.KEY_REASON, this.R4).put("recover_reason", i);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("PLAY-StallTime", jSONObjectLJIILL.optLong("stall_end") - this.P4).put("event_key", "stall");
                jSONObject.put("PLAY-SessionID", this.s4);
                VideoLiveManager videoLiveManager3 = this.f;
                if (videoLiveManager3 != null && videoLiveManager3.mEnableOpenStrategyEngine == 1) {
                    LiveStrategyManager.inst().setEventInfo(62, jSONObject);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onStallEnd", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJLLJ(boolean z) {
        this.r = "none";
        this.s = "none";
        this.f1584t = "none";
        this.u = false;
        this.x = 0L;
        this.D = "none";
        this.E = "none";
        this.F = "none";
        this.G = "none";
        this.H = "none";
        this.I = -1;
        this.f1578J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = "none";
        this.f1579O = "none";
        this.S = "none";
        this.W = false;
        this.T = -1;
        this.V = -1;
        this.f1580X = false;
        this.f1581Y = false;
        this.a8 = false;
        this.j6 = -1;
        this.V0 = 1;
        this.b1 = false;
        this.g1 = 0;
        this.u1 = -1;
        this.p1 = -1;
        this.v1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.C1 = 0;
        this.H1 = 0;
        this.L1 = 0;
        this.P1 = 0;
        this.T1 = 0;
        this.V1 = 0;
        this.b2 = -1.0f;
        this.g2 = -1;
        this.p2 = -1.0f;
        this.G2 = 0;
        this.H2 = "none";
        this.T2 = 0L;
        this.o4 = -1;
        this.o3 = 0;
        this.V2 = 2000L;
        this.C3 = -1;
        this.G3 = 0;
        this.H3 = 0;
        this.P3 = 0;
        this.V3 = 0;
        this.k4 = 0;
        this.H6 = -1;
        this.G6 = 0;
        this.I6 = 0;
        this.J6 = 1;
        this.K6 = 0;
        this.G4 = false;
        this.I4 = 0L;
        this.pd = 0L;
        this.sd = 0L;
        this.N4 = 0;
        this.P4 = 0L;
        this.R4 = -1L;
        this.S4 = 0L;
        this.T4 = 0L;
        this.h5 = 0L;
        this.g5 = 0L;
        this.j5 = 0L;
        this.i5 = 0L;
        this.J5 = 0L;
        this.K5 = 0L;
        this.H5 = false;
        this.k5 = false;
        this.l5 = 0;
        this.m5 = 0;
        this.p5 = 0;
        this.q5 = 0;
        this.n5 = 0;
        this.o5 = 0;
        this.Q4 = 0L;
        this.r5 = 0L;
        this.s5 = 0L;
        this.t5 = 0L;
        this.u5 = 0L;
        this.v5 = 0L;
        this.w5 = 0L;
        this.x5 = 0L;
        this.y5 = 0;
        this.i = 0L;
        this.z5 = 0;
        this.A5 = 0;
        this.f7 = 0;
        this.g7 = "none";
        this.C5 = -1;
        this.Q5 = false;
        this.R5 = 0;
        this.X5 = 0L;
        this.V5 = 0;
        this.W5 = 0;
        this.h6 = 0;
        this.i6 = 0;
        this.N6 = -1;
        this.W6 = false;
        this.V6 = 0;
        this.Y6 = false;
        this.Z6 = -1.0f;
        this.a7 = 0L;
        this.A9 = 0L;
        this.n6 = null;
        this.o6 = null;
        this.p6 = null;
        this.w6 = null;
        this.x6 = null;
        this.v6 = null;
        this.q6 = null;
        this.r6 = null;
        this.s6 = -1L;
        this.P2 = "none";
        this.t6 = "none";
        this.u6 = "none";
        this.A6 = "none";
        this.z6 = "none";
        this.y6 = null;
        C434250Gtg c434250Gtg = this.e;
        if (c434250Gtg != null) {
            c434250Gtg.LIZ();
        }
        this.L0 = "none";
        this.Z = "none";
        this.R6 = 1;
        this.P0 = 0;
        this.p4 = "none";
        this.q4 = "none";
        this.s4 = "none";
        this.t7 = "none";
        this.u7 = "none";
        this.v7 = "none";
        this.bc = "none";
        this.v4 = "none";
        this.w4 = "";
        this.x4 = 0;
        this.y4 = 0;
        this.z4 = 0L;
        this.A4 = 0L;
        this.B4 = 2L;
        this.C4 = PageSessionHandleDelay.DEFAULT;
        this.q7 = 0;
        this.Z5 = 0;
        this.Y5 = 0;
        this.a6 = 0;
        this.c6 = -1;
        this.c8 = 0L;
        this.b8 = 0L;
        this.f8 = 0L;
        this.Vc = 0L;
        this.Uc = 0L;
        this.Xc = 0L;
        this.Yc = 0L;
        this.Zc = 0L;
        this.ad = 0L;
        this.bd = 0L;
        this.cd = 0L;
        this.w7 = false;
        this.y7 = false;
        this.x7 = "rad";
        this.z7 = "origin";
        this.G7 = "origin";
        this.H7 = "none";
        this.J7 = -1;
        this.I7 = -1L;
        this.K7 = 0;
        this.L7 = "none";
        this.Y7 = "none";
        this.U7 = -1L;
        this.V7 = -1L;
        this.W7 = -1L;
        this.X7 = -1L;
        this.Z7 = 4;
        this.M7 = false;
        this.N7 = -1;
        this.m8 = -1;
        this.o8 = -1;
        this.n8 = -1;
        this.p8 = -1;
        this.q8 = -1;
        this.r8 = -1;
        this.s8 = -1;
        this.t8 = -1;
        this.i8 = 0;
        this.j8 = 0L;
        this.k8 = 0L;
        this.l8 = -1L;
        this.u8 = 0;
        this.v8 = 0;
        this.Kb = 0;
        this.Lb = 0;
        this.Mb = 0;
        this.Ob = 0;
        this.Nb = 0;
        this.Pb = 0;
        this.Qb = 0L;
        this.Tb = 0;
        this.Ub = "none";
        this.Vb = 0;
        this.Wb = 0;
        this.Xb = 0;
        this.Yb = 0;
        this.l4 = 0;
        this.m4 = -1;
        this.n4 = -1.0f;
        this.Rb = 0;
        this.w8 = null;
        this.L8 = 0;
        this.c9 = 0L;
        this.e9 = 0L;
        this.d9 = 0L;
        this.i9 = "none";
        this.j9 = "none";
        this.u9 = 0;
        this.r9 = "none";
        this.s9 = null;
        this.t9 = "none";
        this.x9 = 0;
        this.y9 = -1;
        this.z9 = -1;
        this.B9 = 1;
        this.H9 = 0;
        this.T9 = 0L;
        this.U9 = 0L;
        this.V9 = 0L;
        this.W9 = 0L;
        this.X9 = 0L;
        this.ga = 0L;
        this.ha = 0L;
        this.ia = 0L;
        this.sb = 0;
        this.tb = 0;
        this.ub = 0L;
        this.vb = 0L;
        this.zb = "";
        this.yb = "";
        this.b6 = 0;
        this.Za = 0;
        this.ab = 0;
        this.bb = 0;
        this.cb = 0;
        this.db = "none";
        this.eb = 0L;
        this.gb = "none";
        this.hb = 0;
        this.ib = 0L;
        this.d6 = 0;
        this.kb = 0;
        this.lb = 0;
        this.jb = 0;
        this.mb = "none";
        this.nb = "none";
        this.ob = 0L;
        this.pb = 0;
        this.e6 = 0L;
        this.Bb = 0;
        this.Cb = 0;
        this.Db = -1;
        this.Eb = 0L;
        this.U4 = 0L;
        this.V4 = 0L;
        this.W4 = 0L;
        this.X4 = 0L;
        this.Y4 = 0L;
        this.Z4 = 0L;
        this.b5 = 0;
        this.a5 = 0;
        this.d5 = 0;
        this.c5 = 0;
        this.e5 = 0;
        this.f5 = 0;
        this.ua = 0L;
        this.va = 0L;
        this.wa = 0L;
        this.xa = 0L;
        this.ya = 0L;
        this.za = 0L;
        this.Aa = 0L;
        this.Ba = 0L;
        this.Va = 0L;
        this.Wa = 0L;
        this.Xa = 0L;
        this.ka = 0L;
        this.ma = 0L;
        this.ja = 0L;
        this.la = 0L;
        this.Ha = 0L;
        this.Ja = 0L;
        this.Ga = 0L;
        this.Ia = 0L;
        this.Ka = -1;
        this.La = -1;
        this.Ma = -1;
        this.Na = 0L;
        this.Oa = 0L;
        this.Pa = 0L;
        this.Qa = 0L;
        this.Ra = 0L;
        this.Sa = 0L;
        this.Ta = 0L;
        this.Ua = 0L;
        this.Ca = 0L;
        this.Ea = 0L;
        this.Da = 0L;
        this.Fa = 0L;
        this.ra = 0L;
        this.sa = 0L;
        this.ta = 0L;
        this.Ib = "none";
        this.Zb = 0;
        this.ac = 0;
        this.ec = null;
        this.fc = "none";
        this.gc = "none";
        this.hc = false;
        this.o7 = -1;
        this.ic = 0;
        this.kc = 0L;
        this.lc = 0L;
        this.oc = 0;
        this.pc = 0;
        this.qc = 0;
        this.vc = null;
        this.wc = null;
        this.xc = null;
        this.yc = null;
        this.zc = null;
        this.Ac = null;
        this.Bc = null;
        this.Cc = null;
        this.Dc = 0;
        this.Fc = null;
        this.Ec = -1;
        this.Hc = -1L;
        this.B8 = 0;
        this.C8 = 0;
        this.D8 = 0;
        this.E8 = 0;
        this.Ic = 0;
        this.Jc = "none";
        this.Kc = "none";
        this.Tc = 0;
        this.Sc = 0;
        this.dd = 0;
        this.jd = 0;
        this.kd = 0;
        this.ld = 0;
        this.md = 0;
        if (z) {
            this.f9 = 0;
            this.U8 = 0;
        }
        this.ud = -1;
        this.vd = -1L;
        this.wd = -1L;
        this.X6 = false;
        this.nd = -1.0f;
        this.Nd = "";
        this.Qd = -1;
        this.Rd = "";
        this.Sd = "";
        this.od = 0;
        this.a = -1;
        this.F8 = -1;
        this.G8 = -1;
        LinkedBlockingQueue<Integer> linkedBlockingQueue = this.H8;
        if (linkedBlockingQueue != null) {
            linkedBlockingQueue.clear();
            this.H8 = null;
        }
        this.J8 = new ArrayList();
        this.K8 = new ArrayList();
        this.I8 = "none";
        this.Xd = -99;
        this.Y9 = 0L;
        this.Z9 = 0L;
        this.aa = 0L;
        this.ba = 0L;
        this.M8 = new ArrayList();
        this.N8 = new ArrayList();
        this.ca = 0L;
        this.da = 0L;
        this.ea = 0L;
        this.fa = 0L;
        this.O8 = new ArrayList();
        this.P8 = new ArrayList();
        this.Ee = 0;
        this.Fe = new ArrayList();
    }

    public final void LJ(JSONObject jSONObject) throws JSONException {
        C434250Gtg c434250Gtg;
        boolean z;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        long jCurrentTimeMillis3;
        long j;
        int i;
        long j2;
        int i2;
        long j3;
        long j4;
        long j5;
        int i3;
        long j6;
        long j7;
        JSONObject jSONObjectLJJIJL;
        int i4;
        int i5;
        int i6;
        int i7;
        long j8;
        if (this.B9 != 0 && (c434250Gtg = this.C9) != null) {
            this.f.getSessionlogInfo(c434250Gtg);
            if (this.G4 && !this.H4) {
                String str = this.q4;
                this.r4 = str;
                this.H4 = true;
                this.K4 = str;
                z = true;
            } else {
                z = false;
            }
            if (!this.D9) {
                LJLLILLLL(0, 0, jSONObject);
            }
            if (this.D9) {
                jCurrentTimeMillis2 = System.currentTimeMillis() - this.F9;
                jCurrentTimeMillis = 0;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - this.E9;
                jCurrentTimeMillis2 = 0;
            }
            if (this.D9) {
                if (this.rd) {
                    jCurrentTimeMillis3 = this.td + (System.currentTimeMillis() - this.qd);
                } else {
                    jCurrentTimeMillis3 = this.td;
                }
            } else {
                jCurrentTimeMillis3 = 0;
            }
            this.H9++;
            long j9 = this.O9;
            long j10 = 0;
            if (j9 > 0) {
                j10 = j9 - this.F9;
                j = this.P9 - j9;
            } else {
                j = 0;
            }
            if (this.k5) {
                this.I9++;
                if (this.P4 >= this.E9) {
                    this.J9 += System.currentTimeMillis() - this.P4;
                } else {
                    this.J9 += System.currentTimeMillis() - this.E9;
                }
            }
            LJIIJ();
            if ((this.v4.equals("cellular") && this.e.LLLZI == -1) || this.e.LLLZ != -1) {
                this.z4 += this.C9.LJJLL;
                this.A4 += jCurrentTimeMillis2;
            }
            C434250Gtg c434250Gtg2 = this.C9;
            long j11 = c434250Gtg2.LJJLL;
            long j12 = c434250Gtg2.LJJZ;
            if (!this.K4.equals(this.q4)) {
                this.K4 = this.q4;
                this.Ie = j11;
                this.Je = j12;
            } else {
                long j13 = this.Ie;
                j11 -= j13;
                long j14 = this.Je;
                j12 -= j14;
                this.Ie = j13 + j11;
                this.Je = j14 + j12;
            }
            if (jSONObject != null) {
                try {
                    JSONObject jSONObjectPut = jSONObject.put("index", this.H9);
                    if (this.D9) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("session_stop_is_stream_received", i).put("session_stop_render_fail_type", this.Q9).put("session_stop_code", this.R9).put("session_stop_stall_count", this.I9).put("session_stop_stall_time", this.J9).put("session_stop_audio_render_stall_count", this.M9).put("session_stop_audio_render_stall_time", this.N9).put("session_stop_video_render_stall_count", this.K9).put("session_stop_video_render_stall_time", this.L9).put("session_stop_start", this.E9).put("sdk_dns_analysis_end", this.C9.LIZIZ).put("player_dns_analysis_end", this.C9.LIZLLL).put("http_req_finish_time", this.C9.LJJLIIIJJIZ).put("http_res_finish_time", this.C9.LJJLIIIJL).put("tcp_first_package_end", this.e.LJIIJ).put("first_video_package_end", this.C9.LJIIJJI).put("first_audio_package_end", this.C9.LJIIL).put("first_video_frame_decode_end", this.C9.LJIILIIL).put("first_audio_frame_decode_end", this.C9.LJIILJJIL).put("video_device_open_start", this.C9.LJIJI).put("video_device_open_end", this.C9.LJIJJ).put("audio_device_open_start", this.C9.LJIJJLI).put("audio_device_open_end", this.C9.LJIL).put("video_device_wait_start", this.C9.LLILLIZIL).put("video_device_wait_end", this.C9.LLILLJJLI).put("find_stream_info_start", this.C9.LLILIL).put("find_stream_info_end", this.C9.LLILL).put("video_param_send_outlet_time", this.C9.LLIIZ).put("first_video_frame_send_outlet_time", this.C9.LLIL).put("first_frame_render_end", this.F9).put("first_audio_frame_end", this.G9).put("prepare_end", this.C9.LJIJ).put("prepare_block_end", this.C9.LIZJ).put("video_first_pkt_pos", this.C9.LJJL).put("video_first_pkt_pts", this.C9.LJJLI).put("audio_first_pkt_pos", this.C9.LJJLIIIIJ).put("audio_first_pkt_pts", this.C9.LJJLIIIJ).put("video_render_type", this.C9.LLILII).put("download_speed", this.C9.LLFII).put("video_buffer_time", this.C9.LLFZ).put("audio_buffer_time", this.C9.LLI);
                    if (this.C9.LLIFFJFJJ > 0) {
                        j2 = this.e.LLIFFJFJJ;
                    } else {
                        j2 = -this.e.LLIFFJFJJ;
                    }
                    JSONObject jSONObjectPut3 = jSONObjectPut2.put("wait_time", j2);
                    if (this.C9.LLIFFJFJJ >= 0) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    JSONObject jSONObjectPut4 = jSONObjectPut3.put("is_waiting", i2).put("session_stop_first_stall_time", j10).put("session_stop_first_stall_duration", j).put("session_stop_play_time_on_no_frame", jCurrentTimeMillis).put("session_stop_total_download_size", j11).put("drop_audio_pts_diff", this.C9.LJJLIIIJILLIZJL).put("drop_audio_cost", this.C9.LJJLIIIJJI).put("session_stop_first_sei_delay", this.C9.LLIIIJ).put("session_stop_room_play_time_ms", jCurrentTimeMillis3).put("session_stop_error_msg", this.S9).put("session_stop_play_size", j12);
                    if (this.Za > 0) {
                        j3 = this.C9.LJJZZI;
                    } else {
                        j3 = 0;
                    }
                    JSONObject jSONObjectPut5 = jSONObjectPut4.put("session_stop_http_flow_size", j3);
                    if (this.Za > 0) {
                        j4 = this.C9.LJJZZIII;
                    } else {
                        j4 = 0;
                    }
                    JSONObject jSONObjectPut6 = jSONObjectPut5.put("session_stop_p2p_flow_size", j4);
                    if (this.Za > 0) {
                        j5 = this.C9.LJLI;
                    } else {
                        j5 = 0;
                    }
                    JSONObject jSONObjectPut7 = jSONObjectPut6.put("session_stop_p2p_mobile_flow_size", j5).put("session_stop_httpio_play_time", this.C9.LJLIIIL).put("session_stop_p2pio_play_time", this.C9.LJLIIL).put("multipath_cellular_flow_size", this.C9.LJLJJI).put("multipath_running_status", this.C9.LJLJI).put("switch_cellular_reason", this.C9.LLLZ).put("switch_cellular_detail", this.C9.LLLZIIL).put("switch_cellular_result", this.C9.LLLZL).put("switch_default_reason", this.C9.LLLZI).put("switch_default_detail", this.C9.LLLZIL).put("switch_default_result", this.C9.LLLZLL).put("session_stop_cellular_total_download_size", this.z4).put("session_stop_cellular_play_time", this.A4);
                    if (z) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    JSONObject jSONObjectPut8 = jSONObjectPut7.put("session_stop_is_first_play", i3).put("session_stop_p2p_flv_detail", this.de);
                    if (this.Za > 0) {
                        j6 = this.C9.LJLJJL;
                    } else {
                        j6 = 0;
                    }
                    JSONObject jSONObjectPut9 = jSONObjectPut8.put("session_stop_http_patch_dts_size", j6);
                    if (this.Za > 0) {
                        j7 = this.C9.LJLJJLL;
                    } else {
                        j7 = 0;
                    }
                    jSONObjectPut9.put("session_stop_http_substream_size", j7).put("session_stop_live_stream_session_id", this.q4);
                    if (this.r != null) {
                        if ("kcp".equals(this.c7)) {
                            j8 = this.C9.LIZLLL;
                        } else {
                            j8 = this.C9.LJFF;
                        }
                        jSONObject.put("tcp_connect_end", j8);
                    } else {
                        jSONObject.put("tcp_connect_end", this.C9.LJFF);
                    }
                    LJFF(jSONObject);
                    if (LJJIZ()) {
                        LJJII(jSONObject);
                    }
                    if (this.ye == 1) {
                        if (this.u) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        JSONObject jSONObjectPut10 = jSONObject.put("ip_from_player_core", i4);
                        if (this.R) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        JSONObject jSONObjectPut11 = jSONObjectPut10.put("open_dns_optimizer", i5);
                        if (this.W) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        JSONObject jSONObjectPut12 = jSONObjectPut11.put("hit_node_optimize", i6).put("evaluator_symbol", this.S).put("lss_response_cost", this.T).put("lss_first_response_cost", this.U).put("lss_response_status_code", this.V);
                        if (this.f1580X) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        jSONObjectPut12.put("remote_sorted", i7);
                    }
                    if (this.De != 1) {
                        String str2 = this.A;
                        if (str2 == null) {
                            str2 = "none";
                        }
                        jSONObject.put("sdk_params", str2);
                    }
                    this.f.updateLiveIOMessage(jSONObject);
                    this.Kd++;
                    if (this.Id > 0 && ((this.Gd.size() < this.Hd || this.Jd) && (jSONObjectLJJIJL = LJJIJL(jSONObject)) != null)) {
                        this.Gd.add(jSONObjectLJJIJL);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "addSessionStopInfo", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            LJLLL();
        }
    }

    public final void LJJJJZI(long j) {
        C434250Gtg c434250Gtg;
        int i;
        int i2;
        VideoLiveManager videoLiveManager;
        int i3 = 1;
        this.G4 = true;
        this.i8 = this.A5;
        this.j8 = this.k8;
        this.I4 = System.currentTimeMillis();
        this.pd = System.currentTimeMillis();
        this.qd = System.currentTimeMillis();
        this.D9 = true;
        this.F9 = System.currentTimeMillis();
        if (this.w) {
            this.Wa = this.I4;
        }
        if (this.f != null && (c434250Gtg = this.e) != null) {
            try {
                c434250Gtg.LJLLILLLL = System.currentTimeMillis();
                if (this.w) {
                    C434250Gtg c434250Gtg2 = this.e;
                    c434250Gtg2.LJLLJ = c434250Gtg2.LJLLILLLL;
                }
                this.f.getLogInfo(this.e, 0);
                JSONObject jSONObjectLJIIZILJ = LJIIZILJ(this.e, this.f1581Y, j);
                this.eb = this.I4 - this.e.LIZ;
                if (LJJIZ() && (videoLiveManager = this.f) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rtc_play_url:");
                    sb.append(this.r);
                    videoLiveManager.onRTMLog(5, StringBuilderCache.release(sb));
                    VideoLiveManager videoLiveManager2 = this.f;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mFirstFrameView:");
                    sb2.append(this.eb);
                    videoLiveManager2.onRTMLog(5, StringBuilderCache.release(sb2));
                    VideoLiveManager videoLiveManager3 = this.f;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("startPlayTime:");
                    sb3.append(this.e.LIZ);
                    sb3.append(",mFirstFrameTimestamp:");
                    sb3.append(this.I4);
                    videoLiveManager3.onRTMLog(5, StringBuilderCache.release(sb3));
                    VideoLiveManager videoLiveManager4 = this.f;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("rtc_inited_end:");
                    sb4.append(this.e.LLLI);
                    videoLiveManager4.onRTMLog(5, StringBuilderCache.release(sb4));
                    VideoLiveManager videoLiveManager5 = this.f;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("start_2_init_diff: ");
                    C434250Gtg c434250Gtg3 = this.e;
                    sb5.append(c434250Gtg3.LLLI - c434250Gtg3.LIZ);
                    videoLiveManager5.onRTMLog(5, StringBuilderCache.release(sb5));
                    VideoLiveManager videoLiveManager6 = this.f;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("rtc_offer_send_end:");
                    sb6.append(this.e.LLLIIIL);
                    videoLiveManager6.onRTMLog(5, StringBuilderCache.release(sb6));
                    VideoLiveManager videoLiveManager7 = this.f;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("rtc_answer_recv_end:");
                    sb7.append(this.e.LLLIIL);
                    videoLiveManager7.onRTMLog(5, StringBuilderCache.release(sb7));
                    VideoLiveManager videoLiveManager8 = this.f;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("rtc_ice_connected_time:");
                    sb8.append(this.e.LLLILZ);
                    videoLiveManager8.onRTMLog(5, StringBuilderCache.release(sb8));
                    VideoLiveManager videoLiveManager9 = this.f;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("first_video_package_end:");
                    sb9.append(this.e.LJIIJJI);
                    videoLiveManager9.onRTMLog(5, StringBuilderCache.release(sb9));
                    VideoLiveManager videoLiveManager10 = this.f;
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("first_video_frame_end:");
                    sb10.append(this.e.LLLILZLLLI);
                    videoLiveManager10.onRTMLog(5, StringBuilderCache.release(sb10));
                    VideoLiveManager videoLiveManager11 = this.f;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("first_video_frame_decode_start:");
                    sb11.append(this.e.LLLJ);
                    videoLiveManager11.onRTMLog(5, StringBuilderCache.release(sb11));
                    VideoLiveManager videoLiveManager12 = this.f;
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("first_video_frame_decode_end:");
                    sb12.append(this.e.LJIILIIL);
                    videoLiveManager12.onRTMLog(5, StringBuilderCache.release(sb12));
                    VideoLiveManager videoLiveManager13 = this.f;
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("first_frame_render_end:");
                    sb13.append(this.e.LJIILL);
                    videoLiveManager13.onRTMLog(5, StringBuilderCache.release(sb13));
                    VideoLiveManager videoLiveManager14 = this.f;
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append("preload_result: ");
                    sb14.append(LJJIJIIJIL());
                    videoLiveManager14.onRTMLog(5, StringBuilderCache.release(sb14));
                }
                String str = this.u4;
                if (str != null && ("cmaf".equals(str) || "avph".equals(this.u4))) {
                    jSONObjectLJIIZILJ.put("video_dns_analysis_end", this.e.LJJJJLI).put("audio_dns_analysis_end", this.e.LJJJJLL).put("video_tcp_connect_time", this.e.LJJJJJL).put("audio_tcp_connect_time", this.e.LJJJJL).put("video_tcp_first_packet_time", this.e.LJJJJZ).put("audio_tcp_first_packet_time", this.e.LJJJJZI).put("video_http_req_finish_time", this.e.LJJJLIIL).put("audio_http_req_finish_time", this.e.LJJJLL).put("video_http_res_finish_time", this.e.LJJJLZIJ).put("audio_http_res_finish_time", this.e.LJJJZ);
                    if ("cmaf".equals(this.u4)) {
                        jSONObjectLJIIZILJ.put("cmaf_mpd_dns_analysis_end", this.e.LJJI).put("cmaf_sdk_version", this.e.LJJIJ).put("cmaf_mpd_tcp_connect_time", this.e.LJJIFFI).put("cmaf_mpd_tcp_first_package_end", this.e.LJJIII).put("cmaf_mpd_http_req_finish_time", this.e.LJJII).put("cmaf_mpd_http_res_finish_time", this.e.LJJIIJ).put("cmaf_audio_firstseg_connect_time", this.e.LJJIIZ).put("cmaf_video_firstseg_connect_time", this.e.LJJIIZI).put("cmaf_mpd_connect_time", this.e.LJJIIJZLJL);
                    }
                    LJLLI(jSONObjectLJIIZILJ);
                }
                if (TextUtils.equals("cmaf", this.u4) || TextUtils.equals("flv", this.u4)) {
                    JSONObject jSONObjectPut = jSONObjectLJIIZILJ.put("enable_preload", this.ic).put("preload_init_error", this.jc).put("preload_result", this.mc).put("preload_resolution", this.rc).put("play_use_preload_resolution", this.sc).put("preload_visit_timedelta", this.nc);
                    if (this.kc == 1) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("audioHttpxRequestCached", i);
                    if (this.lc == 1) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    JSONObject jSONObjectPut3 = jSONObjectPut2.put("videoHttpxRequestCached", i2).put("cache_hit", this.pc).put("cache_open_start_time", this.e.LLLLLZ).put("cache_open_end_time", this.e.LLLLLZIL);
                    C434250Gtg c434250Gtg4 = this.e;
                    jSONObjectPut3.put("cache_open_cost", c434250Gtg4.LLLLLZIL - c434250Gtg4.LLLLLZ).put("preload_task_state", this.qc);
                    if (this.ic == 1) {
                        if (this.pc == 1) {
                            long j2 = this.e.LIZIZ;
                            jSONObjectLJIIZILJ.put("player_dns_analysis_end", j2);
                            jSONObjectLJIIZILJ.put("tcp_connect_end", j2);
                            jSONObjectLJIIZILJ.put("tcp_first_package_end", j2);
                        }
                        StringBuilder sb15 = StringBuilderCache.get();
                        sb15.append("[first_frame] first_frame_view :");
                        sb15.append(this.eb);
                        sb15.append("\ncache_hit :");
                        sb15.append(this.pc);
                        sb15.append("\npreload_result :");
                        sb15.append(this.mc);
                        sb15.append("\npreload_visit_timedelta :");
                        sb15.append(this.nc);
                        sb15.append("\npreload_task_state : ");
                        sb15.append(this.qc);
                        sb15.append("\nfirst_video_pkg_cost : ");
                        C434250Gtg c434250Gtg5 = this.e;
                        sb15.append(c434250Gtg5.LJIIJJI - c434250Gtg5.LIZ);
                        sb15.append("\nfirst_video_frame_decode_cost : ");
                        C434250Gtg c434250Gtg6 = this.e;
                        sb15.append(c434250Gtg6.LJIILIIL - c434250Gtg6.LIZ);
                        sb15.append("\nfirst_video_frame_render_cost : ");
                        C434250Gtg c434250Gtg7 = this.e;
                        sb15.append(c434250Gtg7.LJIILL - c434250Gtg7.LIZ);
                        MyLog.i("tt_preload", StringBuilderCache.release(sb15));
                    }
                }
                long j3 = this.M4;
                if (j3 > 0) {
                    this.M4 = j3 + 1;
                }
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append("1.0:");
                sb16.append(this.I4);
                this.H2 = StringBuilderCache.release(sb16);
                C434250Gtg c434250Gtg8 = this.e;
                long j4 = c434250Gtg8.LLIIII;
                c434250Gtg8.LLIIIJ = j4;
                c434250Gtg8.LLIIIL = j4;
                C434250Gtg c434250Gtg9 = this.C9;
                if (c434250Gtg9 != null) {
                    c434250Gtg9.LLIIIJ = j4;
                }
                if (!this.D9) {
                    i3 = 0;
                }
                LJLLILLLL(i3, 0, jSONObjectLJIIZILJ);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIIZILJ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "ofirfra", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJLZ(String str, JSONObject jSONObject) {
        if (str != null) {
            try {
                LJZ(jSONObject, new JSONObject(str));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "setExtParam", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJJLJLI(boolean z, boolean z2) {
        this.e.LIZIZ = System.currentTimeMillis();
        C434250Gtg c434250Gtg = this.C9;
        if (c434250Gtg != null) {
            c434250Gtg.LIZIZ = System.currentTimeMillis();
        }
        this.Q8.LIZIZ = System.currentTimeMillis();
        this.W = z2;
        this.f1581Y = z;
    }

    public static void LJZ(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "setExtParam", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZLLL(JSONObject jSONObject, boolean z) throws JSONException {
        jSONObject.put("sr_used", z ? 1 : 0);
        if (z) {
            jSONObject.put("sr_scale_type", this.f.getSRScaleReportType());
            jSONObject.put("sr_sharp_level", this.f.getSRSharpLevel());
        }
    }

    public final long LJJIIZ(int i, long j) {
        VideoLiveManager videoLiveManager;
        if (i != 0) {
            if (i != 100) {
                if (i != 101) {
                    return j;
                }
                return this.e.LJIILL;
            }
            return this.e.LLIIII;
        }
        int i2 = this.K;
        if (i2 == -1 && (videoLiveManager = this.f) != null) {
            return videoLiveManager.getIntOption(i, j);
        }
        return i2;
    }

    public final void LJJL(String str, boolean z) {
        if (this.f == null) {
            return;
        }
        if (!z) {
            long j = this.Ge;
            long j2 = this.e.LIZ;
            if (j == j2) {
                return;
            } else {
                this.Ge = j2;
            }
        }
        try {
            JSONObject jSONObjectLJIILL = LJIILL();
            jSONObjectLJIILL.put("event_key", "on_mute_state_changed").put("mute_monitoring_msg", str);
            LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onMuteStateChanged", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJJJLI(int i, String str) {
        if (this.v6 == null) {
            this.v6 = new JSONObject();
        }
        try {
            this.v6.put(Long.toString(System.currentTimeMillis() - this.e.LIZ), i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "oer", "org/json/JSONException", ProfileManager.VERSION);
            this.v6 = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.f.getLogInfo(this.e, 2);
        JSONObject jSONObjectLJIILL = LJIILL();
        this.f.getCurrentAccessCode();
        if (jSONObjectLJIILL != null) {
            try {
                jSONObjectLJIILL.put("event_key", "play_error").put("code", i).put("info", str);
                LJLLI(jSONObjectLJIILL);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
                this.N4 = i;
                if (LJJIZ()) {
                    this.R8 = i;
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.log.LiveLoggerService", "oer", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    public final void LJJLIIIJ(String str, String str2) {
        if (this.f == null) {
            return;
        }
        try {
            JSONObject jSONObjectLJIILL = LJIILL();
            if (jSONObjectLJIILL == null) {
                return;
            }
            jSONObjectLJIILL.put("event_key", "pull_restart_recmd").put("cmd", str).put("mode", str2);
            this.Vd = str;
            this.Wd = str2;
            LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
            long j = this.M4;
            if (j > 0) {
                this.M4 = j + 1;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onPullRestartRecmd", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJLIIIL(int i, boolean z) {
        this.N4 = -100015;
        if (!z || LJJIZ()) {
            return;
        }
        this.f.getLogInfo(this.e, 5);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.P4 = jCurrentTimeMillis;
        if (this.r5 == 0) {
            this.r5 = jCurrentTimeMillis;
        }
        if (this.B9 == 1) {
            if (this.O9 == 0) {
                this.O9 = jCurrentTimeMillis;
            }
            this.R9 = this.N4;
        }
        this.Q4 = jCurrentTimeMillis;
        this.R4 = i;
        this.k5 = true;
        if (this.q6 == null) {
            this.q6 = new ArrayList<>();
        }
        if (this.r6 == null) {
            this.r6 = new ArrayList<>();
        }
        long j = this.P4;
        C434250Gtg c434250Gtg = this.e;
        this.s6 = j - c434250Gtg.LIZ;
        this.Ld = c434250Gtg.LLIILZL;
        this.Md = c434250Gtg.LLIIJI;
    }

    public final void LJJJJI(int i, long j) {
        if (j <= System.currentTimeMillis() - this.e.LIZ && j > i) {
            this.ea++;
            this.fa += j;
            this.V9++;
            this.W9 += j;
            if (this.w) {
                this.wa++;
                this.xa += j;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(j);
            this.P8.add(StringBuilderCache.release(sb));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("PLAY-StallType", 0).put("PLAY-StallTime", j).put("event_key", "decode_stall");
                jSONObject.put("PLAY-SessionID", this.s4);
                VideoLiveManager videoLiveManager = this.f;
                if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                    LiveStrategyManager.inst().setEventInfo(62, jSONObject);
                    return;
                }
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onAudioDecodeStall", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("abnormal demux stall time");
        sb2.append(j);
        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb2));
    }

    public final void LJJJJIZL(int i, long j) {
        if (j <= System.currentTimeMillis() - this.e.LIZ && j > i) {
            this.aa++;
            this.ba += j;
            this.ha++;
            this.ia += j;
            if (this.w) {
                this.Aa++;
                this.Ba += j;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(j);
            this.N8.add(StringBuilderCache.release(sb));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("PLAY-StallType", 1).put("PLAY-StallTime", j).put("event_key", "demux_stall");
                jSONObject.put("PLAY-SessionID", this.s4);
                VideoLiveManager videoLiveManager = this.f;
                if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                    LiveStrategyManager.inst().setEventInfo(62, jSONObject);
                    return;
                }
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onAudioDemuxerStall", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("abnormal demux stall time");
        sb2.append(j);
        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb2));
    }

    public final void LJJJJJL(int i, long j) {
        if (j <= System.currentTimeMillis() - this.e.LIZ && j > i) {
            this.T9++;
            this.U9 += j;
            if (this.w) {
                this.ua++;
                this.va += j;
            }
            JSONObject jSONObjectLJIILL = LJIILL();
            if (jSONObjectLJIILL != null) {
                try {
                    jSONObjectLJIILL.put("event_key", "decode_stall").put("type", UGCMonitor.TYPE_VIDEO).put("stall_time", j);
                    LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                    long j2 = this.M4;
                    if (j2 > 0) {
                        this.M4 = j2 + 1;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("PLAY-StallType", 0).put("PLAY-StallTime", j).put("event_key", "decode_stall");
                    jSONObject.put("PLAY-SessionID", this.s4);
                    VideoLiveManager videoLiveManager = this.f;
                    if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                        LiveStrategyManager.inst().setEventInfo(62, jSONObject);
                        return;
                    }
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onDecoderStall", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("abnormal decode stall time");
        sb.append(j);
        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
    }

    public final void LJJLJ(long j, boolean z) {
        String str;
        int i;
        if (j > System.currentTimeMillis() - this.e.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("abnormal rtc decode stall time");
            sb.append(j);
            MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
            return;
        }
        JSONObject jSONObjectLJIILL = LJIILL();
        if (jSONObjectLJIILL != null) {
            try {
                JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "rtc_decode_stall");
                if (z) {
                    str = UGCMonitor.TYPE_VIDEO;
                } else {
                    str = "audio";
                }
                jSONObjectPut.put("type", str).put("decode_stall_time", j);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j2 = this.M4;
                if (j2 > 0) {
                    this.M4 = j2 + 1;
                }
                JSONObject jSONObject = new JSONObject();
                if (z) {
                    i = 0;
                } else {
                    i = 1;
                }
                jSONObject.put("PLAY-StallType", i).put("PLAY-StallTime", j).put("event_key", "rtc_decode_stall");
                jSONObject.put("PLAY-SessionID", this.s4);
                VideoLiveManager videoLiveManager = this.f;
                if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                    LiveStrategyManager.inst().setEventInfo(62, jSONObject);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onRtcDecoderStall", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJJZZI(int i, String str) {
        if (this.C9 == null) {
            return;
        }
        this.E9 = System.currentTimeMillis();
        this.C9.LIZ = System.currentTimeMillis();
        this.T7 = System.currentTimeMillis();
        this.r = str;
        JSONObject jSONObjectLJIILL = LJIILL();
        this.M4 = 0L;
        if (jSONObjectLJIILL != null) {
            try {
                jSONObjectLJIILL.put("event_key", "session_start").put(MiPushCommandMessage.KEY_REASON, i).put("rule_ids", this.p4).put("set_surface_cost", this.S6).put("start_play_time", this.C9.LIZ).put("stream_data", this.U6).put("suggest_format", this.b7).put("play_format", this.u4).put("suggest_protocol", this.d7).put("suggest_access_code", this.i7).put("origin_url", this.h7).put("log_total_count_when_playing", this.M4).put("event_key_index", Me.incrementAndGet());
                if (TextUtils.equals(this.c7, "h2") || TextUtils.equals(this.c7, "h2q") || TextUtils.equals(this.c7, "h2qu")) {
                    jSONObjectLJIILL.remove("h2_context_start_cost");
                }
                LJFF(jSONObjectLJIILL);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                this.M4++;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onSessionStart", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJLJJL(int i, long j) {
        if (j <= System.currentTimeMillis() - this.e.LIZ && j > i) {
            this.ca++;
            this.da += j;
            this.T9++;
            this.U9 += j;
            if (this.w) {
                this.ua++;
                this.va += j;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(j);
            this.O8.add(StringBuilderCache.release(sb));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("PLAY-StallType", 0).put("PLAY-StallTime", j).put("event_key", "decode_stall");
                jSONObject.put("PLAY-SessionID", this.s4);
                VideoLiveManager videoLiveManager = this.f;
                if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                    LiveStrategyManager.inst().setEventInfo(62, jSONObject);
                    return;
                }
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onVideoDecodeStall", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("abnormal demux stall time");
        sb2.append(j);
        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb2));
    }

    public final void LJLJJLL(int i, long j) {
        if (j <= System.currentTimeMillis() - this.e.LIZ && j > i) {
            this.Y9++;
            this.Z9 += j;
            this.X9++;
            this.ga += j;
            if (this.w) {
                this.ya++;
                this.za += j;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(j);
            this.M8.add(StringBuilderCache.release(sb));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("PLAY-StallType", 0).put("PLAY-StallTime", j).put("event_key", "demux_stall");
                jSONObject.put("PLAY-SessionID", this.s4);
                VideoLiveManager videoLiveManager = this.f;
                if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                    LiveStrategyManager.inst().setEventInfo(62, jSONObject);
                    return;
                }
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onVideoDemuxerStall", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("abnormal demux stall time");
        sb2.append(j);
        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ae, code lost:
    
        if ((r8.yd & r0.intValue()) > 0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073 A[Catch: all -> 0x00b5, TRY_ENTER, TryCatch #1 {all -> 0x00b5, blocks: (B:13:0x0049, B:15:0x004d, B:27:0x0073, B:29:0x0077, B:31:0x007b, B:32:0x008d, B:34:0x0091, B:36:0x0099, B:38:0x009d, B:40:0x00a7), top: B:60:0x0049 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(final java.lang.String r9, final org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434240Gtf.LJJJJZ(java.lang.String, org.json.JSONObject):void");
    }

    public final void LJJJLZIJ(String str, boolean z) {
        long jCurrentTimeMillis;
        int i;
        if (this.f == null) {
            return;
        }
        try {
            JSONObject jSONObjectLJIILL = LJIILL();
            JSONObject jSONObject = new JSONObject(str);
            C434250Gtg c434250Gtg = new C434250Gtg();
            this.f.getLogInfo(c434250Gtg, 11);
            if (this.e.LJIILL > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.e.LJIILL;
            } else {
                jCurrentTimeMillis = 0;
            }
            int i2 = this.N4;
            if (i2 == 0) {
                i = 2;
            } else if (i2 == -100015) {
                i = 1;
            } else {
                i = 3;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectLJIILL.put(next, jSONObject.get(next));
            }
            JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "abr_switch").put("load_state", i).put("is_auto_switch", 1).put("play_time", jCurrentTimeMillis);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("abr_");
            sb.append(JSONObjectProtectorUtils.getString(jSONObject, "source_resolution"));
            sb.append("_to_");
            sb.append(JSONObjectProtectorUtils.getString(jSONObject, "target_resolution"));
            jSONObjectPut.put("abr_switch_info", StringBuilderCache.release(sb)).put("predict_bitrate", jSONObject.optInt("target_bitrate", -1)).put("tcp_connect_cost", jSONObject.optInt("tran_connect_cost", -1)).put("tcp_first_package_cost", jSONObject.optInt("tran_first_packet_cost", -1)).put("abr_switch_count", jSONObject.optInt("switch_count", -1)).put("stall_count", this.S4).put("abr_switch_stall_time", this.Dd).put("request_url", c434250Gtg.LLLLZLLIL).put("external_smooth_switch", this.jd).put("use_expect_bitrate", this.x9);
            LJJJJ();
            this.x9 = 0;
            this.jd = 0;
            if (this.M5 == 1) {
                int iOptInt = jSONObject.optInt("result", 0);
                C434250Gtg c434250Gtg2 = this.C9;
                if (c434250Gtg2 != null) {
                    c434250Gtg2.LIZ = System.currentTimeMillis();
                }
                LJLLILLLL(iOptInt, -200100, jSONObjectLJIILL);
            }
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("llash switch log: ");
                sb2.append(jSONObjectLJIILL);
                MyLog.t("LiveLoggerService", StringBuilderCache.release(sb2));
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onLLASHSwitch", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJLI(String str, String str2) {
        if (this.C9 != null) {
            this.E9 = System.currentTimeMillis();
        }
        this.T7 = System.currentTimeMillis();
        this.e.LIZ = System.currentTimeMillis();
        if (this.w) {
            this.Va = this.e.LIZ;
        }
        this.e.LLILLL = str2;
        this.r = str;
        this.s = str;
        JSONObject jSONObjectLJIILL = LJIILL();
        this.M4 = 0L;
        if (jSONObjectLJIILL != null) {
            try {
                jSONObjectLJIILL.put("event_key", "start_play").put("rule_ids", this.p4).put("set_surface_cost", this.S6).put("start_play_time", this.e.LIZ).put("suggest_format", this.b7).put("play_format", this.u4).put("suggest_protocol", this.d7).put("suggest_access_code", this.i7).put("log_total_count_when_playing", this.M4).put("event_key_index", Ke.incrementAndGet()).put("trigger_type", this.z).put("stream_data", this.U6);
                if (TextUtils.equals(this.c7, "h2") || TextUtils.equals(this.c7, "h2q") || TextUtils.equals(this.c7, "h2qu")) {
                    jSONObjectLJIILL.remove("h2_context_start_cost");
                }
                if (this.De != 1) {
                    jSONObjectLJIILL.put("origin_url", this.h7);
                }
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                this.M4++;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("PLAY-SessionID", this.s4);
                VideoLiveManager videoLiveManager = this.f;
                if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                    LiveStrategyManager.inst().setEventInfo(60, jSONObject);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onPlay", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LLFII(int i, String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            jSONObject = new JSONObject();
            if (jSONObject2.has("anomaly_info") && (jSONObjectOptJSONObject5 = jSONObject2.optJSONObject("anomaly_info")) != null && jSONObjectOptJSONObject5.has("score")) {
                jSONObject.put("score", jSONObjectOptJSONObject5.optString("score"));
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject2.has("loudness") && (jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("loudness")) != null) {
                if (jSONObjectOptJSONObject4.has("integrated_loudness")) {
                    jSONObject3.put("integrated_loudness", jSONObjectOptJSONObject4.optDouble("integrated_loudness"));
                }
                if (jSONObjectOptJSONObject4.has("max_mom_loud")) {
                    jSONObject3.put("max_mom_loud", jSONObjectOptJSONObject4.optDouble("max_mom_loud"));
                }
                if (jSONObjectOptJSONObject4.has("max_short_term_loud")) {
                    jSONObject3.put("max_short_term_loud", jSONObjectOptJSONObject4.optDouble("max_short_term_loud"));
                }
            }
            if (jSONObject2.has("clipping")) {
                jSONObject.put("clipping", jSONObject2.optString("clipping"));
            }
            if (jSONObject2.has("rms_stats") && (jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("rms_stats")) != null) {
                JSONObject jSONObject4 = new JSONObject();
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = new JSONObject();
                if (jSONObjectOptJSONObject3.has("left_right_diff")) {
                    jSONObject3.put("left_right_rms_diff", jSONObjectOptJSONObject3.optDouble("left_right_diff"));
                }
                if (jSONObjectOptJSONObject3.has("dynamic_range_left")) {
                    jSONObject4.put("dynamic_range_left", jSONObjectOptJSONObject3.optDouble("dynamic_range_left"));
                }
                if (jSONObjectOptJSONObject3.has("dynamic_range_right")) {
                    jSONObject4.put("dynamic_range_right", jSONObjectOptJSONObject3.optDouble("dynamic_range_right"));
                }
                if (jSONObjectOptJSONObject3.has("estimated_snr_left")) {
                    jSONObject5.put("estimated_snr_left", jSONObjectOptJSONObject3.optDouble("estimated_snr_left"));
                }
                if (jSONObjectOptJSONObject3.has("estimated_snr_right")) {
                    jSONObject5.put("estimated_snr_right", jSONObjectOptJSONObject3.optDouble("estimated_snr_right"));
                }
                if (jSONObjectOptJSONObject3.has("background_noise_left")) {
                    jSONObject6.put("background_noise_left", jSONObjectOptJSONObject3.optDouble("background_noise_left"));
                }
                if (jSONObjectOptJSONObject3.has("background_noise_right")) {
                    jSONObject6.put("background_noise_right", jSONObjectOptJSONObject3.optDouble("background_noise_right"));
                }
                if (jSONObjectOptJSONObject3.has("left_total")) {
                    jSONObject3.put("left_total", jSONObjectOptJSONObject3.optDouble("left_total"));
                }
                if (jSONObjectOptJSONObject3.has("right_total")) {
                    jSONObject3.put("right_total", jSONObjectOptJSONObject3.optDouble("right_total"));
                }
                if (jSONObjectOptJSONObject3.has("peak")) {
                    jSONObject3.put("peak", jSONObjectOptJSONObject3.optDouble("peak"));
                }
                if (jSONObjectOptJSONObject3.has("minimum")) {
                    jSONObject3.put("minimum", jSONObjectOptJSONObject3.optDouble("minimum"));
                }
                if (jSONObjectOptJSONObject3.has("std_left")) {
                    jSONObject3.put("std_left", jSONObjectOptJSONObject3.optDouble("std_left"));
                }
                if (jSONObjectOptJSONObject3.has("std_right")) {
                    jSONObject3.put("std_right", jSONObjectOptJSONObject3.optDouble("std_right"));
                }
                if (jSONObject4.length() > 0) {
                    jSONObject.put("dynamicrange", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                }
                if (jSONObject5.length() > 0) {
                    jSONObject.put("snr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5));
                }
                if (jSONObject6.length() > 0) {
                    jSONObject.put("backgroundnoise", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6));
                }
            }
            if (jSONObject3.length() > 0) {
                jSONObject.put("loudness", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            }
            JSONObject jSONObject7 = new JSONObject();
            if (jSONObject2.has("cutoff_frequency") && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("cutoff_frequency")) != null) {
                if (jSONObjectOptJSONObject2.has("rel_left")) {
                    jSONObject7.put("rel_left", jSONObjectOptJSONObject2.optDouble("rel_left"));
                }
                if (jSONObjectOptJSONObject2.has("rel_left_conf")) {
                    jSONObject7.put("rel_left_conf", jSONObjectOptJSONObject2.optDouble("rel_left_conf"));
                }
                if (jSONObjectOptJSONObject2.has("band_std_left")) {
                    jSONObject7.put("band_std_left", jSONObjectOptJSONObject2.optDouble("band_std_left"));
                }
                if (jSONObjectOptJSONObject2.has("rel_right")) {
                    jSONObject7.put("rel_right", jSONObjectOptJSONObject2.optDouble("rel_right"));
                }
                if (jSONObjectOptJSONObject2.has("rel_right_conf")) {
                    jSONObject7.put("rel_right_conf", jSONObjectOptJSONObject2.optDouble("rel_right_conf"));
                }
                if (jSONObjectOptJSONObject2.has("band_std_right")) {
                    jSONObject7.put("band_std_right", jSONObjectOptJSONObject2.optDouble("band_std_right"));
                }
            }
            if (jSONObject7.length() > 0) {
                jSONObject.put("cutoff_frequency", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject7));
            }
            JSONObject jSONObject8 = new JSONObject();
            if (jSONObject2.has("phase_check") && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("phase_check")) != null) {
                if (jSONObjectOptJSONObject.has("rms_before_downmix")) {
                    jSONObject8.put("rms_before_downmix", jSONObjectOptJSONObject.optDouble("rms_before_downmix"));
                }
                if (jSONObjectOptJSONObject.has("rms_after_downmix")) {
                    jSONObject8.put("rms_after_downmix", jSONObjectOptJSONObject.optDouble("rms_after_downmix"));
                }
                if (jSONObjectOptJSONObject.has("rms_downmix_diff")) {
                    jSONObject8.put("rms_downmix_diff", jSONObjectOptJSONObject.optDouble("rms_downmix_diff"));
                }
            }
            if (jSONObject8.length() > 0) {
                jSONObject.put("phase_check", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject8));
            }
            if (jSONObject2.has("timestamp")) {
                jSONObject.put("detecting_timestamp", jSONObject2.optLong("timestamp"));
            }
        } catch (JSONException e) {
            e = e;
        }
        try {
            if (i == 1) {
                this.Sd = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                this.Rd = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
        } catch (JSONException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "updateAudioMetricInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LLD(String str, String str2, String str3) {
        this.d7 = str;
        this.c7 = str2;
        this.i7 = str3;
    }

    public final void LJJLIIIJJI(JSONObject jSONObject, String str, JSONArray jSONArray) {
        JSONObject jSONObjectLJIILL = LJIILL();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObjectLJIILL.put(next, JSONObjectProtectorUtils.getLong(jSONObject, next));
        }
        if (jSONObjectLJIILL != null) {
            try {
                jSONObjectLJIILL.put("event_key", str).put("push_retry_stall", jSONArray).put("sei_source", this.e.LLIIIZ);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onPushStall", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJLIL(int i, int i2, int i3) throws JSONException {
        JSONObject jSONObjectLJIILL;
        if (this.f != null && (jSONObjectLJIILL = LJIILL()) != null) {
            try {
                jSONObjectLJIILL.put("event_key", "stream_abnormal").put("stream_type", UGCMonitor.TYPE_VIDEO).put("type", i).put("cur_index", i2).put("last_index", i3);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onStreamAbnormalSEI", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJJJJL(int i, long j, boolean z) {
        String str;
        int i2;
        if (j <= System.currentTimeMillis() - this.e.LIZ && j > i) {
            if (z) {
                this.X9++;
                this.ga += j;
                if (this.w) {
                    this.ya++;
                    this.za += j;
                }
            } else {
                this.ha++;
                this.ia += j;
                if (this.w) {
                    this.Aa++;
                    this.Ba += j;
                }
            }
            JSONObject jSONObjectLJIILL = LJIILL();
            if (jSONObjectLJIILL != null) {
                try {
                    JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "demux_stall");
                    if (z) {
                        str = UGCMonitor.TYPE_VIDEO;
                    } else {
                        str = "audio";
                    }
                    jSONObjectPut.put("type", str).put("stall_time", j);
                    LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                    long j2 = this.M4;
                    if (j2 > 0) {
                        this.M4 = j2 + 1;
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (z) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    jSONObject.put("PLAY-StallType", i2).put("PLAY-StallTime", j).put("event_key", "demux_stall");
                    jSONObject.put("PLAY-SessionID", this.s4);
                    VideoLiveManager videoLiveManager = this.f;
                    if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                        LiveStrategyManager.inst().setEventInfo(62, jSONObject);
                        return;
                    }
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onDemuxerStall", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("abnormal demux stall time");
        sb.append(j);
        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
    }

    public final void LJJLIIIJLLLLLLLZ(float f, float f2, int i) {
        int i2;
        if (this.f == null) {
            return;
        }
        JSONObject jSONObjectLJIILL = LJIILL();
        this.f.getLogInfo(this.e, 12);
        if (jSONObjectLJIILL != null) {
            try {
                JSONObject jSONObjectPut = jSONObjectLJIILL.put("index", i).put("event_key", "vqscore_report").put("sr_scale_type_float", this.e.LLLZZIL).put("sr_alg_type", this.e.LLLZLZ);
                if (this.e.LLLZZ >= 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObjectPut.put("sharpen_used", i2).put("sharpen_alg_type", this.e.LLLZZ).put("is_hdr", this.e.LLZIL).put("width", this.h6).put("height", this.i6).put("sr_sharp_level", this.e.LLZ).put("download_speed", this.e.LJLLLLLL).put("vqscore_result", f).put("vqscore_result_after_effect", f2);
                LJI(jSONObjectLJIILL);
                if (this.f.getEnableSR() == 1) {
                    LIZLLL(jSONObjectLJIILL, this.f.getSRUsed());
                }
                if (this.f.getEnableSharpen() == 1 && this.X6) {
                    jSONObjectLJIILL.put("sharpen_level", this.f.getSharpenLevel());
                }
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onReportVQScore", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJLLILLLL(int i, int i2, JSONObject jSONObject) {
        if (this.C9 != null && this.M5 == 1) {
            try {
                String str = this.K4;
                String str2 = this.q4;
                if (str != str2) {
                    this.K4 = str2;
                }
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
                int i3 = 0;
                JSONObject jSONObjectPut = jSONObject2.put("event_key", "session_first_frame").put("is_stream_received", i).put("wait_surface_elapse", 0);
                if (this.S6 > 0) {
                    i3 = 1;
                }
                jSONObjectPut.put("set_surface", i3).put("event_key_index", Ne.incrementAndGet());
                long jCurrentTimeMillis = System.currentTimeMillis() - this.C9.LIZ;
                if (i == 1) {
                    jSONObject2.put("session_succ_elapse", jCurrentTimeMillis);
                } else {
                    jSONObject2.put("session_play_time_on_no_frame", jCurrentTimeMillis);
                    jSONObject2.put(MiPushCommandMessage.KEY_REASON, i2);
                }
                LJJJJZ("live_client_monitor_log", jSONObject2);
                long j = this.M4;
                if (j > 0) {
                    this.M4 = j + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "reportSessionFirstFrame", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LJIILIIL(int i, int i2, long j) {
        LinkedBlockingQueue<Long> linkedBlockingQueue;
        long jLongValue;
        int i3;
        JSONObject jSONObjectLJIILL;
        if (i < 0 || i2 <= 0 || j < 0 || (linkedBlockingQueue = this.x8) == null) {
            return;
        }
        int i4 = this.y8;
        if (i4 == -1) {
            this.y8 = i;
            this.z8 = j;
            return;
        }
        if (this.ye != 1 && i == i4) {
            return;
        }
        if (linkedBlockingQueue.size() > 0) {
            jLongValue = this.x8.peek().longValue();
        } else {
            jLongValue = -1;
        }
        int i5 = 0;
        if (jLongValue > 0 && jLongValue <= this.z8) {
            boolean z = false;
            int i6 = 0;
            while (this.x8.size() > 0) {
                long jLongValue2 = this.x8.peek().longValue();
                long j2 = this.z8;
                if (jLongValue2 == j2) {
                    z = true;
                } else {
                    if (!z) {
                        continue;
                    }
                    this.x8.poll().longValue();
                }
                if (jLongValue2 > j2 && jLongValue2 <= j) {
                    i6++;
                    if (jLongValue2 == j) {
                        break;
                    }
                }
                this.x8.poll().longValue();
            }
            if (i - this.y8 == 1 && i6 > 0 && i6 != i2) {
                if (i6 < i2) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                if (this.ye == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("type");
                    sb.append(i3);
                    sb.append("sent_frames");
                    sb.append(i2);
                    sb.append("received_frames");
                    sb.append(i6);
                    ((ArrayList) this.J8).add(StringBuilderCache.release(sb));
                } else if (this.f != null && (jSONObjectLJIILL = LJIILL()) != null) {
                    try {
                        jSONObjectLJIILL.put("event_key", "stream_abnormal").put("stream_type", UGCMonitor.TYPE_VIDEO).put("type", i3).put("sent_frames", i2).put("received_frames", i6);
                        LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                        long j3 = this.M4;
                        if (j3 > 0) {
                            this.M4 = j3 + 1;
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onStreamAbnormalFrame", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        int i7 = this.y8;
        if (i - i7 != 1) {
            if (i <= i7) {
                i5 = 1;
            }
            if (this.ye == 1) {
                if (i5 == 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("type");
                    sb2.append(i5);
                    sb2.append("sent_frames");
                    sb2.append(i2);
                    sb2.append("last_index");
                    sb2.append(this.y8);
                    ((ArrayList) this.J8).add(StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("type");
                    sb3.append(i5);
                    sb3.append("sent_frames");
                    sb3.append(i2);
                    sb3.append("last_index");
                    sb3.append(this.y8);
                    ((ArrayList) this.K8).add(StringBuilderCache.release(sb3));
                }
            } else {
                LJLIL(i5, i, i7);
            }
        }
        this.y8 = i;
        this.z8 = j;
    }

    public final JSONObject LJIIZILJ(C434250Gtg c434250Gtg, boolean z, long j) throws JSONException {
        JSONObject jSONObjectLJIILLIIL;
        JSONArray jSONArray;
        boolean z2;
        int i;
        long j2;
        long j3;
        if (this.Be != 1) {
            jSONObjectLJIILLIIL = LJIILL();
        } else {
            jSONObjectLJIILLIIL = LJIILLIIL();
        }
        if (jSONObjectLJIILLIIL != null) {
            long j4 = c434250Gtg.LJIILL - c434250Gtg.LIZ;
            JSONObject jSONObjectPut = jSONObjectLJIILLIIL.put("event_key", "first_frame").put("total_cost", j4).put("last_retry_end", 0L).put("hit_cache", z ? 1 : 0).put("start", c434250Gtg.LIZ).put("sdk_dns_analysis_end", c434250Gtg.LIZIZ).put("prepare_block_end", c434250Gtg.LIZJ);
            long j5 = c434250Gtg.LJJ;
            if (j5 <= 0) {
                j5 = c434250Gtg.LIZLLL;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("tfo_fall_back_time", j5).put("pre_connect", this.j6).put("request_cdn_cached", this.e.LJJLIIIJLLLLLLLZ).put("request_time_to_source", this.e.LJJLIL).put("request_time_for_cdn", this.e.LJJLJLI).put("http_req_finish_time", c434250Gtg.LJJLIIIJJIZ).put("http_res_finish_time", c434250Gtg.LJJLIIIJL).put("first_video_package_end", c434250Gtg.LJIIJJI).put("first_audio_package_end", c434250Gtg.LJIIL).put("first_video_frame_decode_end", c434250Gtg.LJIILIIL).put("first_audio_frame_decode_end", c434250Gtg.LJIILJJIL).put("first_frame_from_player_core", c434250Gtg.LJIIZILJ).put("first_frame_render_end", c434250Gtg.LJIILL).put("video_param_send_outlet_time", c434250Gtg.LLIIZ).put("first_video_frame_send_outlet_time", c434250Gtg.LLIL).put("set_surface_time", this.T6).put("set_surface_cost", this.S6).put("video_render_type", c434250Gtg.LLILII).put("video_device_open_start", c434250Gtg.LJIJI).put("video_device_open_end", c434250Gtg.LJIJJ).put("audio_device_open_start", c434250Gtg.LJIJJLI).put("audio_device_open_end", c434250Gtg.LJIL).put("video_device_wait_start", c434250Gtg.LLILLIZIL).put("video_device_wait_end", c434250Gtg.LLILLJJLI).put("find_stream_info_start", c434250Gtg.LLILIL).put("find_stream_info_end", c434250Gtg.LLILL).put("video_first_pkt_pos", c434250Gtg.LJJL).put("video_first_pkt_pts", c434250Gtg.LJJLI).put("audio_first_pkt_pos", c434250Gtg.LJJLIIIIJ).put("audio_first_pkt_pts", c434250Gtg.LJJLIIIJ).put("video_buffer_time", this.e.LLFF).put("audio_buffer_time", this.e.LLFFF).put("download_speed", this.e.LJLLLLLL).put("stall_time", j).put("first_sei_delay", this.e.LLIIII).put("response_header_X-Server-IP", this.e.LLILZIL).put("response_header_Via", this.e.LLILZLL).put("prepare_end", c434250Gtg.LJIJ).put("drop_audio_pts_diff", c434250Gtg.LJJLIIIJILLIZJL).put("drop_audio_cost", c434250Gtg.LJJLIIIJJI).put("enable_tcp_fast_open", this.u8).put("tfo_success", c434250Gtg.LLLLIILLL).put("abr_check_enhance", this.L8);
            if (this.w8 == null) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray((Collection) this.w8);
            }
            jSONObjectPut2.put("optimize_backup_ips", jSONArray).put("suggest_format", this.b7).put("suggest_protocol", this.d7).put("suggest_access_code", this.i7).put("container_fps", this.Z6).put("used_drm", this.Db).put("ipv6_probe_result", c434250Gtg.LLLLJ).put("http_open_start", c434250Gtg.LJI).put("trans_open_start", c434250Gtg.LJII).put("socket_create_end", c434250Gtg.LJIIIIZZ).put("3xx_happen_time", c434250Gtg.LJIIIZ).put("trans_strategy_params", this.Ub).put("trans_params_bandwidth", this.Vb).put("trans_params_bandwidth_decision", this.Wb).put("is_free_flow", this.Q).put("enable_fast_first_frame", this.q7).put("preplay_enter_room_timestamp", this.vd).put("event_key_index", Le.incrementAndGet()).put("UseRedirectedIp", this.k6).put("UsePreconnectIp", this.m6);
            long j6 = this.vd;
            if (j6 != -1) {
                long j7 = c434250Gtg.LJIILIIL;
                if (j6 > j7) {
                    this.wd = j6 - j7;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preplay enter room at: ");
                sb.append(this.vd);
                sb.append(", wait cost: ");
                sb.append(this.wd);
                MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
            }
            if (this.Db == 1) {
                jSONObjectLJIILLIIL.put("drm_get_secret_key_end", this.Eb);
            }
            if (!LJJIZ() && !LJJJ()) {
                if (c434250Gtg.LIZIZ == 0) {
                    jSONObjectLJIILLIIL.put("sdk_dns_analysis_end", this.C9.LIZIZ);
                }
                jSONObjectLJIILLIIL.put("player_dns_analysis_end", c434250Gtg.LIZLLL);
                jSONObjectLJIILLIIL.put("player_open_input_start", c434250Gtg.LJ);
                if ("kcp".equals(this.c7)) {
                    j3 = c434250Gtg.LIZLLL;
                } else {
                    j3 = c434250Gtg.LJFF;
                }
                jSONObjectLJIILLIIL.put("tcp_connect_end", j3);
                jSONObjectLJIILLIIL.put("tcp_first_package_end", c434250Gtg.LJIIJ);
            } else {
                jSONObjectLJIILLIIL.put("player_dns_analysis_end", this.b9);
                jSONObjectLJIILLIIL.put("rtc_use_sdk_dns", this.a9);
                jSONObjectLJIILLIIL.put("tcp_connect_end", this.c9);
                jSONObjectLJIILLIIL.put("rtc_tls_handshake_end", this.d9);
                jSONObjectLJIILLIIL.put("tcp_first_package_end", this.e9);
                jSONObjectLJIILLIIL.put("rtc_inited_end", c434250Gtg.LLLI);
                jSONObjectLJIILLIIL.put("rtc_offer_send_end", c434250Gtg.LLLIIIL);
                jSONObjectLJIILLIIL.put("rtc_answer_recv_end", c434250Gtg.LLLIIL);
                jSONObjectLJIILLIIL.put("rtc_ice_connected_time", c434250Gtg.LLLILZ);
                jSONObjectLJIILLIIL.put("rtc_start_end", c434250Gtg.LLLILZJ);
                jSONObjectLJIILLIIL.put("rtc_preload_result", LJJIJIIJIL());
                jSONObjectLJIILLIIL.put("first_audio_frame_decode_start", c434250Gtg.LLLJIL);
                jSONObjectLJIILLIIL.put("first_video_frame_decode_start", c434250Gtg.LLLJ);
                jSONObjectLJIILLIIL.put("first_audio_frame_end", c434250Gtg.LLLIZZ);
                jSONObjectLJIILLIIL.put("first_video_frame_end", c434250Gtg.LLLILZLLLI);
                if (LJJJ()) {
                    jSONObjectLJIILLIIL.put("player_open_input_start", c434250Gtg.LJ);
                }
            }
            int i2 = this.b4;
            if (i2 != -1) {
                jSONObjectLJIILLIIL.put("audio_timescale_enable", i2);
            }
            if (this.M7) {
                jSONObjectLJIILLIIL.put("abr_startup_bitrate", c434250Gtg.LLF);
                jSONObjectLJIILLIIL.put("abr_request_url", c434250Gtg.LLLLZLLIL);
            }
            if (TextUtils.equals(this.c7, "quic") || TextUtils.equals(this.c7, "h2q")) {
                jSONObjectLJIILLIIL.put("quic_report_ccre_tag_in_chlo", this.e.LLJLLIL).put("quic_report_jcco_tag_in_chlo", this.e.LLJLLL).put("quic_report_ssr_tag_in_chlo", this.e.LLJZ).put("quic_report_irtt_tag_in_chlo", this.e.LLJZIJLIL).put("quic_report_cctk_tag_in_chlo", this.e.LLL).put("quic_report_ntyp_tag_in_chlo", this.e.LLLF).put("quic_report_ccfb_tag_in_shlo", this.e.LLLFF);
            }
            if (TextUtils.equals(this.c7, "quic") || TextUtils.equals(this.c7, "quicu")) {
                LJZ(jSONObjectLJIILLIIL, this.m7);
            }
            if (TextUtils.equals(this.c7, "h2") || TextUtils.equals(this.c7, "h2q") || TextUtils.equals(this.c7, "h2qu")) {
                LJZ(jSONObjectLJIILLIIL, this.l7);
            }
            if (TextUtils.equals(this.u4, "avph")) {
                LJZ(jSONObjectLJIILLIIL, this.n7);
            }
            if (TextUtils.equals(this.u4, "cmaf")) {
                LJZ(jSONObjectLJIILLIIL, this.p7);
                jSONObjectLJIILLIIL.put("cmaf_start_seq_no_diff", this.e.LJJIJLIJ).put("audio_request_cdn_cached", this.e.LJJLIIIJLJLI).put("video_request_cdn_cached", this.e.LJJLIIIJLLLLLLLZ).put("audio_request_time_to_source", this.e.LJJLIIJ).put("video_request_time_to_source", this.e.LJJLIL).put("audio_request_time_for_cdn", this.e.LJJLJ).put("video_request_time_for_cdn", this.e.LJJLJLI);
            }
            LJFF(jSONObjectLJIILLIIL);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectPut3 = jSONObject.put("PLAY-FirstFrameAudioBuffer", this.e.LLFFF).put("PLAY-FirstFrameVideoBuffer", this.e.LLFF).put("PLAY-FirstFrameDownloadSpeed", this.e.LJLLLLLL);
            String str = this.j;
            String str2 = "none";
            if (str == null) {
                str = "none";
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("PLAY-EnterMethod", str);
            String str3 = this.k;
            if (str3 == null) {
                str3 = "none";
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("PLAY-EnterAction", str3);
            String str4 = this.l;
            if (str4 != null) {
                str2 = str4;
            }
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("PLAY-EnterMethodSubtag", str2).put("PLAY-IsPreview", this.w ? 1 : 0).put("PLAY-Protocol", this.c7).put("PLAY-FirstFrame", j4).put("PLAY-Success", 1);
            if (this.e.LJIIIZ > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            jSONObjectPut6.put("PLAY-302", z2).put("PLAY-BufferDataSeconds", this.f.mBufferDataSeconds);
            jSONObject.put("PLAY-ConnectCost", jSONObjectLJIILLIIL.optLong("tcp_connect_end") - jSONObjectLJIILLIIL.optLong("player_dns_analysis_end"));
            jSONObject.put("PLAY-SessionID", this.s4);
            jSONObjectLJIILLIIL.put("first_play_time", -1);
            VideoLiveManager videoLiveManager = this.f;
            if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                jSONObject.put("PLAY-StreamSuffix", videoLiveManager.getStreamSuffix());
                jSONObject.put("PLAY-NeptuneName", this.f.getNeptuneName());
                jSONObject.put("PLAY-FPS", this.f.getFPS());
                if (LiveStrategyManager.inst().mFirstStart) {
                    j2 = c434250Gtg.LIZ - LiveStrategyManager.mLoadLibraryTime;
                } else {
                    j2 = -1;
                }
                jSONObjectLJIILLIIL.put("first_play_time", j2);
                LiveStrategyManager.inst().setEventInfo(61, jSONObject);
            }
            if (this.ye == 1 && (i = this.Ee) > 0) {
                jSONObjectLJIILLIIL.put("receive_sps_pps_count", i);
                jSONObjectLJIILLIIL.put("receive_sps_pps_list", this.Fe);
            }
            return jSONObjectLJIILLIIL;
        }
        return null;
    }

    public final void LJLILLLLZI(int i, String str, String str2, String str3) {
        if (this.f == null) {
            return;
        }
        try {
            JSONObject jSONObjectLJIILL = LJIILL();
            JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "switch_url");
            if (str == null) {
                str = "null";
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("last_cdn_play_url", str);
            if (str2 == null) {
                str2 = "null";
            }
            jSONObjectPut2.put("next_cdn_play_url", str2).put("res_bitrate", this.I7).put("last_res", this.H7).put("code", i).put(MiPushCommandMessage.KEY_REASON, str3);
            String str4 = this.e.LLJJJJLIIL;
            if (!TextUtils.isEmpty(str4)) {
                jSONObjectLJIILL.put("liveio_metrics", str4);
                try {
                    JSONObject jSONObject = new JSONObject(str4);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObjectLJIILL.put(next, jSONObject.get(next));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "osw", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
            long j = this.M4;
            if (j > 0) {
                this.M4 = j + 1;
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.log.LiveLoggerService", "osw", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public final void LJJLIIIJLJLI(int i, long j, boolean z, boolean z2) {
        String str;
        int i2;
        this.Hb = 1L;
        if (j <= System.currentTimeMillis() - this.e.LIZ && j > i) {
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("video render stall time ");
                sb.append(j);
                MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
                this.n5++;
                this.g5++;
                this.o5 = (int) (this.o5 + j);
                this.h5 += j;
                if (this.B9 == 1) {
                    this.K9++;
                    this.L9 += j;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.e.LJIILL;
                if (this.u6.equals("none")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(jCurrentTimeMillis);
                    sb2.append(Constants.COLON_SEPARATOR);
                    sb2.append(j);
                    this.u6 = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.u6);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb3.append(jCurrentTimeMillis);
                    sb3.append(Constants.COLON_SEPARATOR);
                    sb3.append(j);
                    this.u6 = StringBuilderCache.release(sb3);
                }
                if (this.w) {
                    this.W4++;
                    this.X4 += j;
                    this.c5++;
                    this.d5 = (int) (this.d5 + j);
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("audio render stall time ");
                sb4.append(j);
                MyLog.i("LiveLoggerService", StringBuilderCache.release(sb4));
                this.p5++;
                this.i5++;
                this.q5 = (int) (this.q5 + j);
                this.j5 += j;
                if (this.B9 == 1) {
                    this.M9++;
                    this.N9 += j;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.e.LJIILL;
                if (this.t6.equals("none")) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(jCurrentTimeMillis2);
                    sb5.append(Constants.COLON_SEPARATOR);
                    sb5.append(j);
                    this.t6 = StringBuilderCache.release(sb5);
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(this.t6);
                    sb6.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb6.append(jCurrentTimeMillis2);
                    sb6.append(Constants.COLON_SEPARATOR);
                    sb6.append(j);
                    this.t6 = StringBuilderCache.release(sb6);
                }
                if (this.w) {
                    this.Y4++;
                    this.Z4 += j;
                    this.e5++;
                    this.f5 = (int) (this.f5 + j);
                }
            }
            if (z2) {
                this.f.getLogInfo(this.e, 4);
                JSONObject jSONObjectLJIILL = LJIILL();
                if (jSONObjectLJIILL != null) {
                    try {
                        JSONObject jSONObjectPut = jSONObjectLJIILL.put("event_key", "render_stall");
                        if (z) {
                            str = UGCMonitor.TYPE_VIDEO;
                        } else {
                            str = "audio";
                        }
                        jSONObjectPut.put("type", str).put("stall_time", j).put("video_buffer_time", this.e.LLFF).put("audio_buffer_time", this.e.LLFFF).put("event_key_index", Re.incrementAndGet());
                        LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                        long j2 = this.M4;
                        if (j2 > 0) {
                            this.M4 = j2 + 1;
                        }
                        JSONObject jSONObject = new JSONObject();
                        if (z) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        jSONObject.put("PLAY-StallType", i2).put("PLAY-StallTime", j).put("event_key", "render_stall");
                        jSONObject.put("PLAY-SessionID", this.s4);
                        VideoLiveManager videoLiveManager = this.f;
                        if (videoLiveManager != null && videoLiveManager.mEnableOpenStrategyEngine == 1) {
                            LiveStrategyManager.inst().setEventInfo(62, jSONObject);
                            return;
                        }
                        return;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onRenderStall", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
                return;
            }
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("abnormal render stall time");
        sb7.append(j);
        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb7));
    }

    public final void LJLJLLL(boolean z, long j, long j2, long j3, long j4) {
        C434250Gtg c434250Gtg;
        long j5 = j4;
        long j6 = j;
        long j7 = j2;
        long j8 = j3;
        VideoLiveManager videoLiveManager = this.f;
        if (videoLiveManager != null && (c434250Gtg = this.e) != null) {
            if (j6 == 0) {
                try {
                    j6 = c434250Gtg.LJJLL;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "r", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (j7 == 0) {
                j7 = c434250Gtg.LJJZ;
            }
            if (j8 == 0) {
                j8 = c434250Gtg.LJLLILLLL;
            }
            if (j5 == 0) {
                j5 = c434250Gtg.LJLLL;
            }
            long j9 = c434250Gtg.LJLLJ;
            if (!z) {
                videoLiveManager.getLogInfo(c434250Gtg, 1);
            } else {
                c434250Gtg.LJLLILLLL = System.currentTimeMillis();
            }
            VideoLiveManager videoLiveManager2 = this.f;
            if (videoLiveManager2 != null && videoLiveManager2.canPlayingLogUpload()) {
                LJJJJZ("live_client_monitor_log", LJIJI(this.e, j6, j7, j8, j5, z, j9));
                long j10 = this.M4;
                if (j10 > 0) {
                    this.M4 = j10 + 1;
                }
            }
            long j11 = this.g;
            if (this.Be != 1 && LJJIZ()) {
                j11 = this.Ab;
            }
            if (this.h) {
                this.c.sendEmptyMessageDelayed(101, j11);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C434240Gtf(VideoLiveManager videoLiveManager, ILiveListener iLiveListener, long j, long j2, Context context, int i) {
        super(videoLiveManager);
        long j3 = j;
        this.a = -1;
        this.j = "none";
        this.k = "none";
        this.l = "none";
        this.f1582m = "none";
        this.n = "none";
        this.p = "none";
        this.q = "none";
        this.r = "none";
        this.s = "none";
        this.f1584t = "none";
        this.v = "none";
        this.y = "none";
        this.z = -1;
        this.A = "none";
        this.D = "none";
        this.E = "none";
        this.F = "none";
        this.G = "none";
        this.H = "none";
        this.I = -1;
        this.f1578J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = "none";
        this.f1579O = "none";
        this.P = "";
        this.S = "none";
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.Z = "none";
        this.L0 = "none";
        this.V0 = 1;
        this.p1 = -1;
        this.u1 = -1;
        this.v1 = -1;
        this.x1 = -1;
        this.y1 = -1;
        this.b2 = -1.0f;
        this.g2 = -1;
        this.p2 = -1.0f;
        this.H2 = "none";
        this.P2 = "none";
        this.V2 = 2000L;
        this.C3 = -1;
        this.b4 = -1;
        this.m4 = -1;
        this.n4 = -1.0f;
        this.o4 = -1;
        this.p4 = "none";
        this.q4 = "none";
        this.r4 = "none";
        this.s4 = "none";
        this.t4 = "none";
        this.u4 = "flv";
        this.v4 = "none";
        this.w4 = "";
        this.B4 = 2L;
        this.C4 = PageSessionHandleDelay.DEFAULT;
        this.E4 = -1;
        this.K4 = "";
        this.R4 = -1L;
        this.C5 = -1;
        this.G5 = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.S5 = -1;
        this.c6 = -1;
        this.j6 = -1;
        this.k6 = -1;
        this.l6 = "none";
        this.m6 = -1;
        this.s6 = -1L;
        this.t6 = "none";
        this.u6 = "none";
        this.z6 = "none";
        this.A6 = "none";
        this.B6 = "none";
        this.C6 = "none";
        this.H6 = -1;
        this.J6 = 1;
        this.L6 = "none";
        this.N6 = -1;
        this.O6 = -1;
        this.R6 = 1;
        this.S6 = -1L;
        this.U6 = "none";
        this.Z6 = -1.0f;
        this.b7 = "none";
        this.c7 = "tcp";
        this.d7 = "none";
        this.e7 = -1;
        this.g7 = "none";
        this.h7 = "none";
        this.i7 = "none";
        this.o7 = -1;
        this.r7 = Build.BOARD;
        this.s7 = Build.HARDWARE;
        this.t7 = "none";
        this.u7 = "none";
        this.v7 = "none";
        this.x7 = "rad";
        this.z7 = "origin";
        this.A7 = "none";
        this.B7 = "none";
        this.C7 = new ArrayList<>();
        this.D7 = false;
        this.E7 = false;
        this.F7 = "none";
        this.G7 = "origin";
        this.H7 = "none";
        this.I7 = -1L;
        this.J7 = -1;
        this.K7 = 0;
        this.L7 = "none";
        this.M7 = false;
        this.N7 = -1;
        this.O7 = 0;
        this.P7 = "none";
        this.Q7 = -1L;
        this.R7 = 0L;
        this.S7 = 0L;
        this.T7 = 0L;
        this.U7 = -1L;
        this.V7 = -1L;
        this.W7 = -1L;
        this.X7 = -1L;
        this.Y7 = "none";
        this.Z7 = 4;
        this.a8 = false;
        this.b8 = 0L;
        this.c8 = 0L;
        this.d8 = 0L;
        this.e8 = 0L;
        this.f8 = 0L;
        this.g8 = -1L;
        this.h8 = -1L;
        this.i8 = 0;
        this.j8 = 0L;
        this.k8 = 0L;
        this.l8 = -1L;
        this.m8 = -1;
        this.n8 = -1;
        this.o8 = -1;
        this.p8 = -1;
        this.q8 = -1;
        this.r8 = -1;
        this.s8 = -1;
        this.t8 = -1;
        this.u8 = 0;
        this.v8 = 0;
        this.w8 = null;
        this.x8 = null;
        this.y8 = -1;
        this.z8 = -1L;
        this.A8 = -1;
        this.B8 = 0;
        this.C8 = 0;
        this.D8 = 0;
        this.E8 = 0;
        this.F8 = -1;
        this.G8 = -1;
        this.H8 = new LinkedBlockingQueue<>(32);
        this.I8 = "none";
        this.J8 = new ArrayList();
        this.K8 = new ArrayList();
        this.L8 = 0;
        this.M8 = new ArrayList();
        this.N8 = new ArrayList();
        this.O8 = new ArrayList();
        this.P8 = new ArrayList();
        this.Q8 = null;
        this.R8 = 0;
        this.S8 = 0;
        this.T8 = 0;
        this.U8 = 0;
        this.V8 = -1;
        this.W8 = 5000;
        this.X8 = LivePhotoEditExperiments.DEFAULT;
        this.Y8 = "none";
        this.Z8 = false;
        this.a9 = -1;
        this.b9 = 0L;
        this.c9 = 0L;
        this.d9 = 0L;
        this.e9 = 0L;
        this.f9 = 0;
        this.g9 = 0L;
        this.h9 = 0L;
        this.i9 = "none";
        this.j9 = "none";
        this.k9 = "none";
        this.l9 = 0;
        this.m9 = 0;
        this.n9 = 1;
        this.o9 = false;
        this.p9 = -1;
        this.q9 = 0;
        this.r9 = "none";
        this.s9 = null;
        this.t9 = "none";
        this.u9 = 0;
        this.v9 = -1;
        this.w9 = -1.0f;
        this.x9 = 0;
        this.y9 = -1;
        this.z9 = -1;
        this.A9 = 0L;
        this.B9 = 1;
        this.D9 = false;
        this.E9 = 0L;
        this.F9 = 0L;
        this.G9 = 0L;
        this.H9 = 0;
        this.I9 = 0L;
        this.J9 = 0L;
        this.K9 = 0L;
        this.L9 = 0L;
        this.M9 = 0L;
        this.N9 = 0L;
        this.O9 = 0L;
        this.P9 = 0L;
        this.Q9 = -1;
        this.R9 = 0;
        this.S9 = "none";
        this.T9 = 0L;
        this.U9 = 0L;
        this.V9 = 0L;
        this.W9 = 0L;
        this.X9 = 0L;
        this.Y9 = 0L;
        this.Z9 = 0L;
        this.aa = 0L;
        this.ba = 0L;
        this.ca = 0L;
        this.da = 0L;
        this.ea = 0L;
        this.fa = 0L;
        this.ga = 0L;
        this.ha = 0L;
        this.ia = 0L;
        this.ja = 0L;
        this.ka = 0L;
        this.la = 0L;
        this.ma = 0L;
        this.na = 0L;
        this.oa = 0L;
        this.pa = 0L;
        this.qa = 0L;
        this.ra = 0L;
        this.sa = 0L;
        this.ta = 0L;
        this.ua = 0L;
        this.va = 0L;
        this.wa = 0L;
        this.xa = 0L;
        this.ya = 0L;
        this.za = 0L;
        this.Aa = 0L;
        this.Ba = 0L;
        this.Ca = 0L;
        this.Da = 0L;
        this.Ea = 0L;
        this.Fa = 0L;
        this.Ga = 0L;
        this.Ha = 0L;
        this.Ia = 0L;
        this.Ja = 0L;
        this.Ka = -1;
        this.La = -1;
        this.Ma = -1;
        this.Na = 0L;
        this.Oa = 0L;
        this.Pa = 0L;
        this.Qa = 0L;
        this.Ra = 0L;
        this.Sa = 0L;
        this.Ta = 0L;
        this.Ua = 0L;
        this.Va = 0L;
        this.Wa = 0L;
        this.Xa = 0L;
        this.Za = 0;
        this.ab = 0;
        this.bb = 0;
        this.cb = 0;
        this.db = "none";
        this.eb = 0L;
        this.fb = 0L;
        this.gb = "none";
        this.hb = 0;
        this.ib = 0L;
        this.jb = 0;
        this.kb = 0;
        this.lb = 0;
        this.mb = "none";
        this.nb = "none";
        this.ob = 0L;
        this.pb = 0;
        this.qb = 0L;
        this.rb = 0L;
        this.sb = 0;
        this.tb = 0;
        this.ub = 0L;
        this.vb = 0L;
        this.wb = 4096;
        this.xb = 512;
        this.yb = "";
        this.zb = "";
        this.Ab = 5000L;
        this.Bb = 0;
        this.Cb = 0;
        this.Db = -1;
        this.Eb = 0L;
        this.Fb = new ArrayList<>();
        this.Gb = 0L;
        this.Hb = 0L;
        this.Ib = "none";
        this.Jb = -1.0f;
        this.Kb = 0;
        this.Lb = 0;
        this.Mb = 0;
        this.Nb = 0;
        this.Ob = 0;
        this.Pb = 0;
        this.Qb = 0L;
        this.Rb = 0;
        this.Sb = "none";
        this.Tb = 0;
        this.Ub = "none";
        this.Vb = 0;
        this.Wb = 0;
        this.Xb = 0;
        this.Yb = 0;
        this.Zb = 0;
        this.ac = 0;
        this.bc = "none";
        this.cc = -1;
        this.dc = "none";
        this.ec = null;
        this.fc = "none";
        this.gc = "none";
        this.hc = false;
        this.ic = 0;
        this.jc = 0;
        this.kc = 0L;
        this.lc = 0L;
        this.mc = -998;
        this.nc = 0L;
        this.oc = 0;
        this.pc = 0;
        this.qc = 0;
        this.rc = "";
        this.sc = 0;
        this.tc = 0;
        this.uc = -1L;
        this.vc = null;
        this.wc = null;
        this.xc = null;
        this.yc = null;
        this.zc = null;
        this.Ac = null;
        this.Bc = null;
        this.Cc = null;
        this.Dc = 0;
        this.Ec = -1;
        this.Fc = null;
        this.Gc = false;
        this.Hc = -1L;
        this.Ic = 0;
        this.Jc = "none";
        this.Kc = "none";
        this.Lc = 0L;
        this.Mc = -1;
        this.Nc = 0L;
        this.Oc = 0L;
        this.Pc = 0L;
        this.Qc = -1;
        this.Rc = -1;
        this.Sc = 0;
        this.Tc = 0;
        this.Uc = 0L;
        this.Vc = 0L;
        this.Wc = 0L;
        this.Xc = 0L;
        this.Yc = 0L;
        this.Zc = 0L;
        this.ad = 0L;
        this.bd = 0L;
        this.cd = 0L;
        this.dd = 0;
        this.ed = -1;
        this.fd = "none";
        this.gd = "none";
        this.hd = false;
        this.id = new ArrayList();
        this.jd = 0;
        this.kd = 0;
        this.ld = 0;
        this.md = 0;
        this.nd = -1.0f;
        this.od = 0;
        this.pd = 0L;
        this.qd = 0L;
        this.rd = false;
        this.sd = 0L;
        this.td = 0L;
        this.ud = -1;
        this.vd = -1L;
        this.wd = -1L;
        this.xd = false;
        this.yd = 0;
        this.zd = 0L;
        this.Ad = 0L;
        this.Bd = 0L;
        this.Cd = 0L;
        this.Dd = 0L;
        this.Ed = 0L;
        this.Fd = new AtomicBoolean(false);
        this.Gd = new ArrayList<>();
        this.Hd = 10;
        this.Id = 0;
        this.Jd = false;
        this.Kd = 0;
        this.Ld = -1;
        this.Md = 0;
        this.Nd = "";
        this.Od = -1.0f;
        this.Pd = -1.0f;
        this.Qd = -1;
        this.Rd = "";
        this.Sd = "";
        this.Td = -1;
        this.Ud = -1;
        this.Vd = "";
        this.Wd = "";
        this.Xd = -99;
        this.Yd = "";
        this.Zd = "";
        this.ae = "";
        this.be = -1;
        this.ce = new ArrayList<>();
        this.de = "none";
        this.ee = 0L;
        this.fe = 0L;
        this.ge = -1L;
        this.he = -1L;
        this.ie = -1L;
        this.je = -1L;
        this.ke = 0L;
        this.le = 0L;
        this.f1583me = 0L;
        this.ne = 0L;
        this.oe = 0L;
        this.pe = 0L;
        this.qe = -1;
        this.re = 0L;
        this.se = 0L;
        this.te = 0L;
        this.ue = new LinkedBlockingQueue(7200);
        this.ve = false;
        this.we = "";
        this.xe = 0;
        this.ye = 0;
        this.ze = 0;
        this.Ae = 0;
        this.Be = 0;
        this.Ce = 0;
        this.De = 0;
        this.Ee = 0;
        this.Fe = new ArrayList();
        this.He = null;
        this.Ie = 0L;
        this.Je = 0L;
        this.b = context;
        TransmitHandler transmitHandler = new TransmitHandler(this);
        QmiHandler.setName2(transmitHandler, "LiveLoggerService_<init>_mHandler");
        this.c = transmitHandler;
        this.g = j3 <= 0 ? 60000L : j3;
        this.d = iLiveListener;
        this.f = videoLiveManager;
        this.e = new C434250Gtg();
        NTPUDPClient nTPUDPClient = new NTPUDPClient();
        this.N5 = nTPUDPClient;
        nTPUDPClient.setDefaultTimeout(10000);
        this.G5 = j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable report sessionstop: ");
        sb.append(i);
        MyLog.i("LiveLoggerService", StringBuilderCache.release(sb));
        this.C9 = new C434250Gtg();
        this.Q8 = new C434250Gtg();
        HashMap<String, Integer> map = Se;
        map.put("playing", 1);
        map.put("play_stop", 4);
        map.put("start_play", 8);
        map.put("first_frame", 4096);
        map.put("session_stop", 64);
        map.put("pull_restart_recmd", 128);
        map.put("pull_restart", 8192);
        map.put("pull_restart_success", 256);
        map.put("demux_stall", 512);
        map.put("retry", 1024);
        map.put("play_error", 2048);
        map.put("vqscore_report", 16384);
        map.put("session_start", 2);
        map.put("session_first_frame", 16);
        map.put("stream_abnormal", 32);
    }

    public final void LJLJL(long j, long j2, long j3, long j4, long j5, long j6, long j7) throws JSONException {
        JSONObject jSONObjectLJIILL = LJIILL();
        if (jSONObjectLJIILL != null) {
            try {
                jSONObjectLJIILL.put("event_key", "stall_counter").put("type", UGCMonitor.TYPE_VIDEO).put("render_stall_200_duration", j / 1000).put("render_stall_200_count", j % 1000).put("render_stall_300_duration", j2 / 1000).put("render_stall_300_count", j2 % 1000).put("render_stall_400_duration", j3 / 1000).put("render_stall_400_count", j3 % 1000).put("render_stall_500_duration", j4 / 1000).put("render_stall_500_count", j4 % 1000).put("demuxer_stall_500_duration", j5 / 1000).put("demuxer_stall_500_count", j5 % 1000).put("decode_pre_stall_500_duration", j6 / 1000).put("decode_pre_stall_500_count", j6 % 1000).put("decode_post_stall_500_duration", j7 / 1000).put("decode_post_stall_500_count", j7 % 1000);
                LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                long j8 = this.M4;
                if (j8 > 0) {
                    this.M4 = j8 + 1;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onVideoStallCounter", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0517  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIJI(X.C434250Gtg r21, long r22, long r24, long r26, long r28, boolean r30, long r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434240Gtf.LJIJI(X.0Gtg, long, long, long, long, boolean, long):org.json.JSONObject");
    }
}
