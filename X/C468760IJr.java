package X;

import O.O;
import Y.ARunnableS150S0200000_11;
import Y.ARunnableS347S0100000_11;
import Y.ARunnableS36S0101000_11;
import Y.ARunnableS7S0210000_11;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.webkit.URLUtil;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.vcloud.abrmodule.ABRAudioStream;
import com.bytedance.vcloud.abrmodule.ABRBufferInfo;
import com.bytedance.vcloud.abrmodule.ABRConfig;
import com.bytedance.vcloud.abrmodule.ABRVideoStream;
import com.bytedance.vcloud.abrmodule.DefaultABRModule;
import com.bytedance.vcloud.abrmodule.IABRModule;
import com.bytedance.vcloud.abrmodule.IABRModuleSpeedRecord;
import com.bytedance.vcloud.abrmodule.IBufferInfo;
import com.bytedance.vcloud.abrmodule.IPlayStateSupplier;
import com.bytedance.vcloud.abrmodule.ISegmentInfo;
import com.bytedance.vcloud.networkpredictor.DefaultSpeedPredictor;
import com.bytedance.vcloud.strategy.IPlaySessionRef;
import com.bytedance.vcloud.strategy.IPlayStrategyRef;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.modeldownload.ModelDownloadInfo;
import com.ss.texturerender.modeldownload.ModelDownloadTaskEnum;
import com.ss.ttm.player.AudioProcessor;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.LoadControl;
import com.ss.ttm.player.MaskInfo;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.NativeAudioProcessor;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.RenderTrait;
import com.ss.ttm.player.SubInfo;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttm.player.TraitObject;
import com.ss.ttvideoengine.CrosstalkSilenceDetectKt;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.MediaPlayerWrapper;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineMonitor;
import com.ss.ttvideoengine.TTVideoEnginePlayItem;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.preloader.TTAVPreloaderItem;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IJr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C468760IJr extends AbstractC468780IJt implements InterfaceC2178721A8l, C0IMP {
    public static final AtomicInteger Bg = new AtomicInteger(0);
    public static boolean Cg = true;
    public static final Lock Dg = new ReentrantLock();
    public static C469080IKx Eg = null;
    public static boolean Fg = false;
    public static boolean Gg = false;
    public static final Map<Surface, Boolean> Hg = new ConcurrentHashMap(15);
    public static String Ig = null;
    public int A8;
    public C0ILD Aa;
    public int Ac;
    public int Ad;
    public int Ae;
    public int Af;
    public final C0ILJ Ag;
    public Resolution B7;
    public boolean B9;
    public SubInfo Ba;
    public int Bc;
    public int Bd;
    public int Be;
    public int Bf;
    public Resolution C7;
    public int Cc;
    public int Cd;
    public int Ce;
    public int Cf;
    public int Dc;
    public int Dd;
    public int De;
    public int Df;
    public int Ec;
    public int Ed;
    public int Ee;
    public int Ef;
    public int F9;
    public int Fc;
    public int Fd;
    public int Fe;
    public int Ff;
    public int Gc;
    public int Gd;
    public int Ge;
    public int Gf;
    public VideoInfo H7;
    public C469540IMr H8;
    public int Hc;
    public int Hd;
    public int He;
    public int Hf;
    public Map<Resolution, Integer> I7;
    public int Ic;
    public int Id;
    public int Ie;
    public int If;
    public int J6;
    public Map<String, C0ILS> J7;
    public int Jc;
    public int Jd;
    public int Je;
    public int Jf;
    public Map<Resolution, String> K7;
    public int Kc;
    public int Kd;
    public int Ke;
    public int Kf;
    public Map<Integer, String> L7;
    public int Lc;
    public int Ld;
    public int Le;
    public int Lf;
    public Map<Integer, String> M7;
    public int Mc;
    public int Md;
    public int Me;
    public int Mf;
    public String N7;
    public int Nc;
    public int Nd;
    public int Ne;
    public int Nf;
    public int Oc;
    public int Od;
    public int Oe;
    public int Of;
    public DefaultABRModule Pb;
    public int Pc;
    public int Pd;
    public Surface Pe;
    public int Pf;
    public int Qc;
    public long Qd;
    public C470280IPn Qe;
    public int Qf;
    public int Rc;
    public int Rd;
    public String Re;
    public int Rf;
    public TransmitHandler S9;
    public int Sc;
    public int Sd;
    public int Se;
    public int Sf;
    public int Tc;
    public int Td;
    public final AtomicBoolean Te;
    public int Tf;
    public boolean Uc;
    public boolean Ud;
    public boolean Ue;
    public int Uf;
    public int Vc;
    public int Vd;
    public int Ve;
    public boolean Vf;
    public int Wc;
    public int Wd;
    public long We;
    public boolean Wf;
    public TextureRenderManager X8;
    public int Xc;
    public int Xd;
    public int Xe;
    public boolean Xf;
    public VideoSurface Y8;
    public int Yb;
    public int Yc;
    public C0INU Yd;
    public int Ye;
    public final List<DaspSignal> Yf;
    public int Zb;
    public int Zc;
    public int Zd;
    public int Ze;
    public JSONObject Zf;
    public int ac;
    public int ad;
    public boolean ae;
    public int af;
    public Set<Integer> ag;
    public int bc;
    public int bd;
    public boolean be;
    public int bf;
    public final TTVideoEngine bg;
    public Map<String, String> c7;
    public String cc;
    public int cd;
    public boolean ce;
    public int cf;
    public boolean cg;
    public TTVNetClient d7;
    public String dc;
    public int dd;
    public boolean de;
    public int df;
    public boolean dg;
    public DataSource e7;
    public String ec;
    public int ed;
    public int ee;
    public int ef;
    public C435030Guw eg;
    public String f9;
    public String fc;
    public int fd;
    public int fe;
    public int ff;
    public String fg;
    public C469290ILs g7;
    public String g9;
    public int gc;
    public int gd;
    public String ge;
    public int gf;
    public boolean gg;
    public C469420IMf h7;
    public String h9;
    public String hc;
    public int hd;
    public C0IKP he;
    public int hf;
    public boolean hg;
    public String i5;
    public C0IM8 i7;
    public int ic;
    public int id;
    public long ie;

    /* renamed from: if, reason: not valid java name */
    public int f0if;
    public boolean ig;
    public C469410IMe j7;
    public int jc;
    public int jd;
    public int je;
    public int jf;
    public boolean jg;
    public VideoInfoListener k7;
    public int kc;
    public int kd;
    public int ke;
    public int kf;
    public int kg;
    public VideoEngineInfoListener l7;
    public float lc;
    public int ld;
    public int le;
    public int lf;
    public String lg;
    public C0IMI m7;
    public float mc;
    public int md;

    /* renamed from: me, reason: collision with root package name */
    public int f1604me;
    public int mf;
    public int mg;
    public TransmitHandler n4;
    public C0IM6 n7;
    public float nc;
    public int nd;
    public int ne;
    public int nf;
    public int ng;
    public ARunnableS36S0101000_11 o4;
    public int oc;
    public boolean od;
    public final ArrayList<String> oe;
    public int of;
    public int og;
    public C2181731AKa p4;
    public MediaPlayer pb;
    public int pc;
    public C468840IJz pd;
    public int pe;
    public int pf;
    public int pg;
    public int qc;
    public String qd;
    public int qe;
    public int qf;
    public final C0IKF qg;
    public boolean r7;
    public int rc;
    public String rd;
    public int re;
    public int rf;
    public final C468770IJs rg;
    public final C2378381Hwn s7;
    public int sc;
    public String sd;
    public int se;
    public int sf;
    public boolean sg;
    public C0IO8 t7;
    public int tc;
    public long td;
    public boolean te;
    public int tf;
    public int tg;
    public TTVideoEngineMonitor u7;
    public float uc;
    public String ud;
    public int ue;
    public int uf;
    public int ug;
    public VideoInfoFetcher v7;
    public float vc;
    public int vd;
    public int ve;
    public int vf;
    public int vg;
    public C0H45 w7;
    public boolean w9;
    public int wc;
    public int wd;
    public int we;
    public int wf;
    public C468870IKc wg;
    public C469500IMn x7;
    public boolean x9;
    public int xc;
    public int xd;
    public int xe;
    public int xf;
    public boolean xg;
    public boolean y9;
    public LoadControl ya;
    public int yc;
    public int yd;
    public int ye;
    public int yf;
    public int yg;
    public C0ILB za;
    public int zc;
    public int zd;
    public int ze;
    public int zf;
    public int zg;
    public final Set<Integer> k4 = new HashSet();
    public int l4 = LivePhotoEditExperiments.DEFAULT;
    public int m4 = -1;
    public int q4 = 0;
    public boolean r4 = false;
    public String s4 = "h264";
    public boolean t4 = false;
    public boolean u4 = false;
    public boolean v4 = false;
    public boolean w4 = false;
    public boolean x4 = false;
    public boolean y4 = false;
    public boolean z4 = false;
    public boolean A4 = false;
    public boolean B4 = false;
    public boolean C4 = false;
    public boolean D4 = false;
    public int E4 = 0;
    public int F4 = 0;
    public int G4 = -1;
    public int H4 = 0;
    public int I4 = 0;
    public int J4 = 0;
    public int K4 = 3;
    public int L4 = 0;
    public int M4 = 0;
    public int N4 = 0;
    public int O4 = 0;
    public int P4 = 0;
    public int Q4 = 0;
    public int R4 = 0;
    public int S4 = 0;
    public int T4 = 31;
    public boolean U4 = false;
    public int V4 = 0;
    public int W4 = 0;
    public int X4 = 0;
    public int Y4 = 0;
    public int Z4 = 0;
    public boolean a5 = false;
    public boolean b5 = false;
    public int c5 = 0;
    public int d5 = 0;
    public int e5 = 0;
    public int f5 = 0;
    public int g5 = 0;
    public int h5 = 0;
    public int j5 = 0;
    public int k5 = 0;
    public int l5 = 0;
    public int m5 = 1;
    public int n5 = 1;
    public int o5 = 0;
    public int p5 = -1;
    public int q5 = 0;
    public int r5 = 0;
    public int s5 = 0;
    public int t5 = 0;
    public int u5 = 10;
    public int v5 = 300;
    public int w5 = 3;
    public int x5 = 0;
    public int y5 = 0;
    public int z5 = 10;
    public int A5 = 300;
    public int B5 = 3;
    public int C5 = 0;
    public int D5 = 0;
    public int E5 = -1;
    public int F5 = 2;
    public int G5 = 1;
    public int H5 = 0;
    public int I5 = 0;
    public int J5 = 1;
    public int K5 = 0;
    public int L5 = 0;
    public int M5 = 0;
    public int N5 = 0;
    public int O5 = 0;
    public int P5 = -1;
    public int Q5 = 0;
    public float R5 = 0.25f;
    public float S5 = -18.0f;
    public float T5 = 8.0f;
    public float U5 = 0.007f;
    public float V5 = 0.0f;
    public float W5 = 0.0f;
    public float X5 = 0.0f;
    public float Y5 = 200.0f;
    public float Z5 = 3.0f;
    public int a6 = 0;
    public float b6 = 0.0f;
    public float c6 = 0.0f;
    public float d6 = 0.0f;
    public float e6 = 0.0f;
    public float f6 = 0.0f;
    public int g6 = 0;
    public int h6 = 0;
    public boolean i6 = false;
    public String j6 = "";
    public String k6 = "";
    public String l6 = "";
    public boolean m6 = false;
    public int n6 = -2;
    public int o6 = -1;
    public int p6 = 0;
    public int q6 = 0;
    public int r6 = 0;
    public int s6 = 0;
    public int t6 = 5000;
    public int u6 = 0;
    public int v6 = 0;
    public int w6 = 0;
    public int x6 = 30;
    public int y6 = 5;
    public boolean z6 = true;
    public int A6 = 0;
    public float B6 = 50.0f;
    public int C6 = 0;
    public int D6 = 0;
    public int E6 = 0;
    public int F6 = 0;
    public int G6 = 1;
    public int H6 = -1;
    public int I6 = 0;
    public int K6 = 0;
    public int L6 = 0;
    public int M6 = 0;
    public int N6 = 0;
    public int O6 = 0;
    public int P6 = 0;
    public int Q6 = 0;
    public int R6 = 0;
    public int S6 = 0;
    public int T6 = 4;
    public int U6 = 0;
    public int V6 = 0;
    public int W6 = 0;
    public int X6 = 0;
    public int Y6 = 0;
    public int Z6 = 0;
    public int a7 = 0;
    public boolean b7 = false;
    public InterfaceC469200ILj f7 = null;
    public C0IM4 o7 = null;
    public final LinkedList<Pair<Surface, Integer>> p7 = new LinkedList<>();
    public C0IMT q7 = null;
    public long y7 = -1;
    public long z7 = -1;
    public long A7 = -1;
    public int D7 = 0;
    public Resolution E7 = null;
    public String F7 = "";
    public long G7 = 0;
    public boolean O7 = false;
    public boolean P7 = false;
    public long Q7 = 0;
    public boolean R7 = false;
    public boolean S7 = false;
    public int T7 = 0;
    public int U7 = 0;
    public int V7 = 0;
    public int W7 = 0;
    public int X7 = 0;
    public int Y7 = 0;
    public int Z7 = 0;
    public int a8 = 0;
    public int b8 = 0;
    public boolean c8 = true;
    public String d8 = "";
    public String e8 = "";
    public String f8 = "";
    public String g8 = "";
    public boolean h8 = false;
    public TTAVPreloaderItem i8 = null;
    public String j8 = "";
    public String k8 = "";
    public String l8 = "";
    public String m8 = "";
    public String n8 = "";
    public boolean o8 = false;
    public boolean p8 = false;
    public TTVideoEnginePlayItem q8 = null;
    public boolean r8 = true;
    public boolean s8 = true;
    public boolean t8 = true;
    public boolean u8 = true;
    public boolean v8 = true;
    public boolean w8 = false;
    public boolean x8 = true;
    public boolean y8 = false;
    public boolean z8 = false;
    public FileDescriptor B8 = null;
    public long C8 = 0;
    public long D8 = 0;
    public IMediaDataSource E8 = null;
    public boolean F8 = false;
    public int G8 = 0;
    public boolean I8 = false;
    public int J8 = -1;
    public boolean K8 = false;
    public int L8 = 0;
    public HashMap<String, Resolution> M8 = null;
    public boolean N8 = false;
    public int O8 = 0;
    public boolean P8 = false;
    public int Q8 = 0;
    public int R8 = 0;
    public AudioProcessor S8 = null;
    public int T8 = 0;
    public final C0IKZ U8 = new C0IKZ();
    public int V8 = 0;
    public int W8 = 0;
    public int Z8 = 0;
    public boolean a9 = false;
    public String b9 = null;
    public final C0IKQ c9 = new C0IKQ();
    public int d9 = -1;
    public int e9 = -1;
    public int i9 = 0;
    public int j9 = 0;
    public int k9 = 0;
    public String l9 = "";
    public int m9 = 0;
    public int n9 = 0;
    public Bundle o9 = null;
    public Bundle p9 = null;
    public int q9 = 0;
    public boolean r9 = false;
    public int s9 = 0;
    public int t9 = 0;
    public String u9 = "";
    public Bundle v9 = null;
    public int z9 = 0;
    public boolean A9 = false;
    public boolean C9 = false;
    public final C0IK0 D9 = new C0IK0();
    public int E9 = 0;
    public int G9 = 0;
    public int H9 = 0;
    public final Queue<Bundle> I9 = new LinkedList();
    public final SparseArray<String> J9 = new SparseArray<>();
    public Map<Integer, String> K9 = null;
    public String L9 = "";
    public String M9 = "";
    public int N9 = 0;
    public int O9 = 0;
    public int P9 = -1;
    public boolean Q9 = false;
    public boolean R9 = false;
    public boolean T9 = false;
    public boolean U9 = false;
    public boolean V9 = true;
    public int W9 = 2;
    public int X9 = 0;
    public String Y9 = null;
    public int Z9 = 0;
    public int aa = 1;
    public int ba = 0;
    public int ca = 0;
    public int da = 0;
    public int ea = 0;
    public int fa = 0;
    public int ga = 0;
    public int ha = 0;
    public int ia = 0;
    public int ja = 0;
    public int ka = 0;
    public int la = 0;
    public int ma = 0;
    public int na = -1;
    public int oa = 0;
    public int pa = 1;
    public boolean qa = false;
    public long ra = 0;
    public int sa = 0;
    public int ta = 0;
    public int ua = 0;
    public int va = 0;
    public int wa = 0;
    public int xa = 0;
    public int Ca = 0;
    public int Da = 0;
    public int Ea = 1000;
    public float Fa = 0.0f;
    public int Ga = 0;
    public int Ha = 0;
    public int Ia = 0;
    public final long Ja = System.currentTimeMillis();
    public int Ka = 0;
    public int La = 0;
    public int Ma = 0;
    public int Na = 0;
    public int Oa = 0;
    public int Pa = 0;
    public int Qa = 1;
    public int Ra = 0;
    public int Sa = 0;
    public int Ta = 0;
    public int Ua = 1;
    public int Va = 1;
    public int Wa = 2;
    public int Xa = 1048576;
    public int Ya = 409600;
    public int Za = 5000;
    public int ab = 10000;
    public int bb = 0;
    public int cb = 0;
    public int db = 5000000;
    public int eb = 0;
    public int fb = 0;
    public int gb = 1;
    public int hb = 0;
    public String ib = "";
    public int jb = -1;
    public int kb = 0;
    public int lb = 0;
    public boolean mb = false;
    public boolean nb = false;
    public int ob = 0;
    public int qb = 0;
    public int rb = 0;
    public int sb = 0;
    public int tb = 2;
    public int ub = -1;
    public int vb = -1;
    public long wb = -1;
    public long xb = -1;
    public long yb = -1;
    public long zb = -1;
    public long Ab = -1;
    public long Bb = -1;
    public float Cb = -1.0f;
    public float Db = -1.0f;
    public float Eb = -1.0f;
    public float Fb = -1.0f;
    public int Gb = -1;
    public String Hb = null;
    public String Ib = null;
    public String Jb = "";
    public String Kb = "";
    public String Lb = "";
    public int Mb = 0;
    public C0IKX Nb = new C0IKX();
    public final Map Ob = new HashMap();
    public int Qb = 0;
    public boolean Rb = false;
    public int Sb = 0;
    public int Tb = LivePhotoEditExperiments.DEFAULT;
    public int Ub = 0;
    public int Vb = 0;
    public int Wb = 0;
    public int Xb = 4;

    @Override // X.InterfaceC2178721A8l
    public final void setExternLogListener(C0IMR c0imr, String str) {
    }

    @Override // X.InterfaceC2178721A8l
    public final void setFFmpegProtocolObject(C0IMM c0imm) {
    }

    @Override // X.InterfaceC2178721A8l
    public final void setStrategySource(InterfaceC470380IPx interfaceC470380IPx) {
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean getCacheControlEnabled() {
        return this.w8;
    }

    @Override // X.InterfaceC2178721A8l
    public final Context getContext() {
        return this.d;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getCurrentQualityDesc() {
        return this.M9;
    }

    @Override // X.InterfaceC2178721A8l
    public final int getCurrentQualityType() {
        return this.O9;
    }

    @Override // X.InterfaceC2178721A8l
    public final C0IKX getGearStrategyEngineConfig() {
        return this.Nb;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getGroupID() {
        return this.g8;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getHash() {
        return this.ge;
    }

    @Override // X.InterfaceC2178721A8l
    public final IVideoEventLogger getLogger() {
        return this.s7;
    }

    @Override // X.InterfaceC2178721A8l
    public final MediaPlayer getMediaPlayer() {
        return this.e;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean getMirrorHorizontal() {
        return this.a5;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean getMirrorVertical() {
        return this.b5;
    }

    @Override // X.InterfaceC2178721A8l
    public final PlaybackParams getPlaybackParams() {
        return this.o;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getQualityDescBeforeDowngrade() {
        return this.F7;
    }

    @Override // X.InterfaceC2178721A8l
    public final Resolution getResolutionBeforeDowngrade() {
        return this.E7;
    }

    @Override // X.InterfaceC2178721A8l
    public final int getRotation() {
        return this.Z4;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getSubTag() {
        return this.b;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getTag() {
        return this.a;
    }

    @Override // X.InterfaceC2178721A8l
    public final VideoSurface getTextureSurface() {
        return this.Y8;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isDashSource() {
        return this.x4;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isPrepared() {
        return this.f1605J;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isReleased() {
        return this.K;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0226 A[PHI: r13
      0x0226: PHI (r13v25 boolean) = (r13v22 boolean), (r13v26 boolean) binds: [B:135:0x0221, B:137:0x0224] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0230 A[PHI: r13
      0x0230: PHI (r13v23 boolean) = (r13v25 boolean), (r13v26 boolean) binds: [B:139:0x022e, B:137:0x0224] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x087f  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x0f18  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLJ(java.lang.String r18, java.util.Map<java.lang.String, java.lang.String> r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 4548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJLLJ(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:140:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x09a9  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x09ce  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x0f5e  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x1164 A[Catch: Exception -> 0x116d, TryCatch #0 {Exception -> 0x116d, blocks: (B:713:0x1160, B:715:0x1164, B:716:0x1167), top: B:734:0x1160 }] */
    /* JADX WARN: Removed duplicated region for block: B:728:0x11c2  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x11d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLL(java.lang.String r22, java.util.Map<java.lang.String, java.lang.String> r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 4618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJLLL(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLZIJ(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 6486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJJJLZIJ(int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0d95 A[PHI: r8
      0x0d95: PHI (r8v15 int) = (r8v14 int), (r8v18 int) binds: [B:364:0x0e10, B:342:0x0d93] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x1108  */
    /* JADX WARN: Type inference failed for: r1v259 */
    /* JADX WARN: Type inference failed for: r1v260 */
    /* JADX WARN: Type inference failed for: r1v261 */
    /* JADX WARN: Type inference failed for: r1v262 */
    /* JADX WARN: Type inference failed for: r1v263 */
    /* JADX WARN: Type inference failed for: r1v30, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(com.ss.ttvideoengine.model.IVideoModel r40) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 4686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJJJJ(com.ss.ttvideoengine.model.IVideoModel):void");
    }

    @Override // X.AbstractC468780IJt
    public final void LJIJ() {
        super.LJIJ();
        this.e.setIntOption(823, this.Z9);
        this.e.setIntOption(619, this.ba);
        this.e.setIntOption(828, this.ca);
        this.e.setIntOption(1601, this.da);
        this.e.setIntOption(1602, this.ea);
        this.e.setIntOption(1800, this.fa);
        this.e.setIntOption(1900, this.ja);
        this.e.setIntOption(1901, this.ka);
        this.e.setIntOption(1902, this.la);
        this.e.setIntOption(870, this.Rd);
        this.e.setIntOption(853, this.Jd);
        this.e.setIntOption(829, this.Kd);
        this.e.setIntOption(854, this.Ld);
        this.e.setIntOption(185, this.aa);
        this.e.setIntOption(201, this.Q8);
        this.e.setIntOption(95, this.q5);
        this.e.setIntOption(96, this.r5);
        this.e.setIntOption(133, this.k5);
        this.e.setIntOption(81, this.x6);
        this.e.setIntOption(9, this.y6 * 1000000);
        this.e.setIntOption(197, this.n5);
        this.e.setIntOption(253, this.kb);
        int i = this.m5;
        if (i == 0) {
            this.e.setIntOption(183, i);
        }
        this.e.setIntOption(42406, this.G4);
        this.e.setIntOption(827, this.g5);
        this.e.setIntOption(67, this.f5);
        this.e.setIntOption(86, this.h5);
        this.e.setIntOption(110, this.t6);
        this.e.setIntOption(111, this.A8);
        this.e.setIntOption(159, this.F5);
        this.e.setIntOption(195, this.H5);
        this.e.setIntOption(79, this.m4);
        this.e.setIntOption(66, this.l4);
        int i2 = this.q4;
        if (i2 != 0 && this.w8) {
            this.e.setIntOption(24, i2);
        }
        this.e.setIntOption(83, this.e5);
        this.e.setIntOption(37, this.H4);
        this.e.setIntOption(38, this.I4);
        this.e.setIntOption(36, this.J4);
        int i3 = EngineGlobalConfig.getInstance().LIZIZ;
        if (i3 != -1) {
            this.e.setIntOption(56, i3);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set renderType from static context, renderType:");
                sb.append(i3);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
        } else {
            this.e.setIntOption(56, this.K4);
            LJJIIJZLJL();
        }
        this.e.setIntOption(301, this.w6);
        this.e.setIntOption(211, this.L5);
        this.e.setIntOption(247, this.r6);
        this.e.setIntOption(248, this.s6);
        this.e.setIntOption(134, this.s5);
        this.e.setIntOption(1010, this.t5);
        this.e.setIntOption(1011, this.u5);
        this.e.setIntOption(1012, this.v5);
        this.e.setIntOption(1014, this.w5);
        this.e.setIntOption(50302, this.x5);
        this.e.setIntOption(50303, this.y5);
        this.e.setIntOption(50304, this.z5);
        this.e.setIntOption(50305, this.A5);
        this.e.setIntOption(50306, this.B5);
        this.e.setIntOption(1055, this.C5);
        this.e.setIntOption(1056, this.D5);
        int i4 = this.E5;
        if (i4 != -1) {
            this.e.setIntOption(1057, i4);
        }
        this.e.setIntOption(192, this.G5);
        this.e.setIntOption(358, this.A6);
        this.e.setIntOption(278, this.va);
        this.e.setIntOption(276, this.ua);
        this.e.setIntOption(263, this.ta);
        this.e.setIntOption(199, this.I5);
        this.e.setIntOption(256, this.tb);
        this.e.setIntOption(285, this.Da);
        this.e.setIntOption(286, this.Ea);
        this.e.setIntOption(292, this.Ga);
        this.e.setIntOption(293, this.Ha);
        this.e.setIntOption(297, this.Ia);
        this.e.setIntOption(647, this.Nd);
        LJJIIZI();
        this.e.setIntOption(565, this.se);
        this.e.setIntOption(664, this.xe);
        this.e.setIntOption(666, this.Ve);
        this.e.setIntOption(1004, this.I6);
        this.e.setLongOption(668, this.We);
        this.e.setFloatOption(359, this.B6);
        this.e.setFloatOption(483, this.uc);
        this.e.setFloatOption(484, this.vc);
        int i5 = this.gf;
        if (i5 != -1) {
            this.e.setIntOption(1041, i5);
        }
        if (this.o3.LJFF == 1) {
            this.e.setIntOption(254, this.rb);
            this.e.setIntOption(400, this.qb);
            this.e.setIntOption(90, this.u6);
            this.e.setIntOption(215, this.N5);
            this.e.setIntOption(216, this.M5);
            int i6 = this.O5;
            if (i6 == 1) {
                this.e.setIntOption(212, i6);
                this.e.setIntOption(213, this.P5);
            }
            if (this.X7 == 1) {
                this.e.setIntOption(184, 1);
            }
            this.e.setIntOption(279, this.wa);
            int i7 = this.xa;
            if (i7 == 1) {
                this.e.setIntOption(280, i7);
            }
            this.e.setIntOption(401, this.Ca);
        }
        this.e.setIntOption(1744, this.p5);
        if (this.l5 == 1) {
            this.e.setIntOption(189, 1);
        }
        if (this.La == 1) {
            this.e.setIntOption(312, 1);
        }
        if (EngineGlobalConfig.getInstance().LJFF > 0) {
            this.e.setLongOption(231, EngineGlobalConfig.getInstance().LJFF);
        }
        this.e.setIntOption(223, this.v6);
        if (EngineGlobalConfig.getInstance().LIZLLL >= 0) {
            this.e.setIntOption(1501, EngineGlobalConfig.getInstance().LIZLLL);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("set media Player percise loglever:");
                sb2.append(EngineGlobalConfig.getInstance().LIZLLL);
                TTVideoEngineLog.d(strLJ2, StringBuilderCache.release(sb2));
            }
        } else {
            this.e.setIntOption(984, EngineGlobalConfig.getInstance().LIZJ);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ3 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("set media Player loglever:");
                sb3.append(EngineGlobalConfig.getInstance().LIZJ);
                TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
            }
        }
        if (EngineGlobalConfig.getInstance().LJ >= 0) {
            this.e.setIntOption(1502, EngineGlobalConfig.getInstance().LJ);
        }
        AudioProcessor audioProcessor = this.S8;
        if (audioProcessor != null) {
            ((MediaPlayerWrapper) this.e).setAudioProcessor(audioProcessor);
        }
        C0IKZ c0ikz = this.U8;
        c0ikz.getClass();
        for (Map.Entry entry : new HashMap(c0ikz.LIZ).entrySet()) {
            ((MediaPlayerWrapper) this.e).setTraitObject(((Integer) entry.getKey()).intValue(), (TraitObject) entry.getValue());
        }
        this.e.setIntOption(48, this.jb);
        int i8 = this.c5;
        if (i8 > 0) {
            this.e.setIntOption(252, i8);
        }
        this.e.setIntOption(88, this.J5);
        this.e.setIntOption(97, this.K5);
        this.e.setIntOption(536, this.db);
        this.e.setIntOption(537, this.eb);
        this.e.setIntOption(538, this.fb);
        this.e.setIntOption(539, this.gb);
        this.e.setIntOption(5003, this.tc);
        LJJIJ();
        this.e.setIntOption(542, this.wc);
        this.e.setIntOption(550, this.xc);
        this.e.setIntOption(551, this.yc);
        this.e.setIntOption(552, this.zc);
        this.e.setIntOption(556, this.D6);
        this.e.setIntOption(654, this.E6);
        this.e.setIntOption(348, this.F6);
        this.e.setIntOption(557, this.Ac);
        this.e.setIntOption(558, this.Bc);
        this.e.setIntOption(559, this.Cc);
        this.e.setIntOption(257, this.G6);
        this.e.setIntOption(560, this.Dc);
        this.e.setIntOption(952, this.je);
        this.e.setIntOption(561, this.Ec);
        this.e.setIntOption(562, this.Fc);
        this.e.setIntOption(322, this.Gc);
        this.e.setIntOption(761, this.Hc);
        this.e.setIntOption(762, this.Ic);
        this.e.setIntOption(563, this.Jc);
        this.e.setIntOption(564, this.Kc);
        this.e.setIntOption(566, this.Lc);
        this.e.setIntOption(149, this.te ? 1 : 0);
        this.e.setIntOption(164, this.Mc);
        this.e.setIntOption(571, this.Nc);
        this.e.setIntOption(572, this.Oc);
        this.e.setIntOption(573, this.Pc);
        this.e.setIntOption(574, this.Qc);
        this.e.setIntOption(575, this.Rc);
        this.e.setIntOption(576, this.Sc);
        int i9 = EngineGlobalConfig.getInstance().LJI;
        if (i9 > 0) {
            this.e.setIntOption(580, i9);
        } else {
            this.e.setIntOption(580, this.Tc);
        }
        this.e.setIntOption(582, this.Vc);
        this.e.setIntOption(587, this.Wc);
        this.e.setIntOption(1050, this.Vd);
        this.e.setIntOption(1052, this.Wd);
        this.e.setIntOption(480, this.Xd);
        this.e.setIntOption(672, this.o5);
        this.e.setIntOption(591, this.Xc);
        this.e.setIntOption(673, this.Yc);
        this.e.setIntOption(674, this.Zc);
        this.e.setIntOption(675, this.ad);
        this.e.setIntOption(676, this.bd);
        this.e.setIntOption(677, this.cd);
        this.e.setIntOption(592, this.dd);
        this.e.setIntOption(593, this.ed);
        this.e.setIntOption(594, this.fd);
        this.e.setIntOption(595, this.gd);
        this.e.setIntOption(4001, this.hd);
        this.e.setIntOption(4002, this.id);
        this.e.setIntOption(4003, this.jd);
        this.e.setIntOption(4005, this.ld);
        this.e.setIntOption(1071, this.ze);
        this.e.setIntOption(1072, this.Ae);
        this.e.setIntOption(1074, this.Be);
        this.e.setIntOption(1075, this.Ce);
        this.e.setIntOption(1076, this.De);
        this.e.setIntOption(581, this.P6);
        this.e.setIntOption(4008, this.Q6);
        this.e.setIntOption(1079, this.Ee);
        this.e.setIntOption(756, this.Fe);
        this.e.setIntOption(1094, this.Ge);
        this.e.setIntOption(1096, this.He);
        this.e.setIntOption(598, this.R6);
        this.e.setIntOption(1084, this.Ke);
        this.e.setIntOption(1098, this.Le);
        this.e.setIntOption(1086, this.Me);
        this.e.setIntOption(42005, this.Ne);
        this.e.setIntOption(42016, this.Oe);
        this.e.setIntOption(4009, this.S6);
        this.e.setIntOption(4010, this.T6);
        this.e.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_USE_TARGET_WINDOW, this.U6);
        this.e.setIntOption(42049, this.Z6);
        this.e.setIntOption(339, this.zd);
        this.e.setIntOption(597, this.Gd);
        if (this.o3.LJFF <= 0) {
            this.e.setIntOption(4007, this.M6);
        }
        int i10 = this.ke;
        if (i10 != -1) {
            this.e.setIntOption(982, i10);
        }
        int i11 = this.le;
        if (i11 != -1) {
            this.e.setIntOption(985, i11);
        }
        int i12 = this.f1604me;
        if (i12 != -1) {
            this.e.setIntOption(1000, i12);
        }
        int i13 = this.Xe;
        if (i13 != -1) {
            this.e.setIntOption(1070, i13);
        }
        if (C469000IKp.LIZLLL(this.y) != null) {
            MediaPlayer mediaPlayer = this.e;
            int videoRefInt = this.H6;
            if (videoRefInt == -1) {
                videoRefInt = C469000IKp.LIZLLL(this.y).getVideoRefInt(230);
            }
            mediaPlayer.setIntOption(662, videoRefInt);
        } else {
            this.e.setIntOption(662, this.H6);
        }
        LLI();
        int i14 = this.ne;
        if (i14 != -1) {
            this.e.setIntOption(1003, i14);
            for (int i15 = 0; i15 < this.oe.size(); i15++) {
                this.e.setStringOption(1002, this.oe.get(i15));
            }
        }
        int i16 = this.pe;
        if (i16 != -1) {
            this.e.setIntOption(1005, i16);
        }
        int i17 = this.qe;
        if (i17 != -1) {
            this.e.setIntOption(1020, i17);
        }
        int i18 = this.Ze;
        if (i18 != -1) {
            this.e.setIntOption(1007, i18);
        }
        int i19 = this.af;
        if (i19 != -1) {
            this.e.setIntOption(1008, i19);
        }
        int i20 = this.bf;
        if (i20 != -1) {
            this.e.setIntOption(1009, i20);
        }
        int i21 = this.re;
        if (i21 != -1) {
            this.e.setIntOption(1036, i21);
        }
        int i22 = this.sf;
        if (i22 != -1) {
            this.e.setIntOption(1035, i22);
        }
        if (this.y8) {
            this.e.setIntOption(1063, 1);
        }
        int i23 = this.cf;
        if (i23 != -1) {
            this.e.setIntOption(1038, i23);
        }
        int i24 = this.df;
        if (i24 != -1) {
            this.e.setIntOption(1039, i24);
        }
        int i25 = this.ef;
        if (i25 != -1) {
            this.e.setIntOption(57, i25);
        }
        int i26 = this.ff;
        if (i26 != -1) {
            this.e.setIntOption(1040, i26);
        }
        int i27 = this.hf;
        if (i27 != -1) {
            this.e.setIntOption(1034, i27);
        }
        int i28 = this.f0if;
        if (i28 != -1) {
            this.e.setIntOption(1043, i28);
        }
        int i29 = this.jf;
        if (i29 != -1) {
            this.e.setIntOption(1311, i29);
        }
        int i30 = this.kf;
        if (i30 != -1) {
            this.e.setIntOption(1044, i30);
        }
        int i31 = this.lf;
        if (i31 != -1) {
            this.e.setIntOption(1045, i31);
        }
        int i32 = this.mf;
        if (i32 != -1) {
            this.e.setIntOption(1046, i32);
        }
        int i33 = this.nf;
        if (i33 != -1) {
            this.e.setIntOption(1049, i33);
        }
        int i34 = this.of;
        if (i34 != -1) {
            this.e.setIntOption(1047, i34);
        }
        int i35 = this.pf;
        if (i35 != -1) {
            this.e.setIntOption(1048, i35);
        }
        int i36 = this.qf;
        if (i36 != -1) {
            this.e.setIntOption(1316, i36);
        }
        int i37 = this.rf;
        if (i37 != -1) {
            this.e.setIntOption(1310, i37);
        }
        int i38 = this.vf;
        if (i38 == 1) {
            this.e.setIntOption(475, i38);
        }
        int i39 = this.wf;
        if (i39 != -1) {
            this.e.setIntOption(1313, i39);
        }
        int i40 = this.xf;
        if (i40 != -1) {
            this.e.setIntOption(1321, i40);
        }
        int i41 = this.yf;
        if (i41 != -1) {
            this.e.setIntOption(1326, i41);
        }
        int i42 = this.zf;
        if (i42 != -1) {
            this.e.setIntOption(1327, i42);
        }
        int i43 = this.Af;
        if (i43 != -1) {
            this.e.setIntOption(1328, i43);
        }
        int i44 = this.Bf;
        if (i44 != -1) {
            this.e.setIntOption(1329, i44);
        }
        int i45 = this.Cf;
        if (i45 != -1) {
            this.e.setIntOption(1330, i45);
        }
        int i46 = this.Df;
        if (i46 != -1) {
            this.e.setIntOption(1332, i46);
        }
        int i47 = this.Ef;
        if (i47 != -1) {
            this.e.setIntOption(1325, i47);
        }
        int i48 = this.Ff;
        if (i48 != -1) {
            this.e.setIntOption(1333, i48);
        }
        int i49 = this.Gf;
        if (i49 != -1) {
            this.e.setIntOption(1334, i49);
        }
        int i50 = this.Hf;
        if (i50 != -1) {
            this.e.setIntOption(1336, i50);
        }
        int i51 = this.If;
        if (i51 != -1) {
            this.e.setIntOption(1312, i51);
        }
        int i52 = this.Jf;
        if (i52 != -1) {
            this.e.setIntOption(1341, i52);
        }
        int i53 = this.Kf;
        if (i53 != -1) {
            this.e.setIntOption(1340, i53);
        }
        int i54 = this.Lf;
        if (i54 != -1) {
            this.e.setIntOption(1337, i54);
        }
        int i55 = this.Mf;
        if (i55 != -1) {
            this.e.setIntOption(1338, i55);
        }
        int i56 = this.Nf;
        if (i56 != -1) {
            this.e.setIntOption(1344, i56);
        }
        int i57 = this.Of;
        if (i57 != -1) {
            this.e.setIntOption(1345, i57);
        }
        int i58 = this.Pf;
        if (i58 != -1) {
            this.e.setIntOption(1346, i58);
        }
        int i59 = this.Qf;
        if (i59 != -1) {
            this.e.setIntOption(1347, i59);
        }
        int i60 = this.Rf;
        if (i60 != -1) {
            this.e.setIntOption(1348, i60);
        }
        int i61 = this.Tf;
        if (i61 != -1) {
            this.e.setIntOption(1355, i61);
        }
        int i62 = this.F9;
        if ((i62 == 2 || i62 == 4) && this.Y8 != null) {
            this.G9 = 1;
            this.e.setIntOption(820, 1);
            if (this.F9 == 4) {
                this.Z = true;
            }
        }
        this.e.setIntOption(333, this.G9);
        MediaPlayer mediaPlayer2 = this.e;
        if (mediaPlayer2 instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer2).setFrameMetadataListener(new C0IK7(this));
        }
        if (Bg.get() == 0) {
            if (PlayerSettingCenter.getCcv2()) {
                this.y2.LJ(42082, 0);
            } else {
                this.eg.LIZJ(42082, 0);
            }
        }
        LJJIIJ();
        this.eg.LIZ(this.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:303:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0200  */
    @Override // X.AbstractC468780IJt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.ttm.player.MediaPlayer r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 2314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJIIJ(com.ss.ttm.player.MediaPlayer, int, int):void");
    }

    @Override // X.AbstractC468780IJt
    public final String LJ() {
        return this.bg.logcatTag();
    }

    @Override // X.AbstractC468780IJt
    public final void LJIILIIL() {
        LLD(true);
    }

    public final boolean LJJJ() {
        return super.isMute();
    }

    @Override // X.InterfaceC2178721A8l
    public final Resolution getCurrentResolution() {
        return this.y.LIZIZ;
    }

    @Override // X.InterfaceC2178721A8l
    public final IVideoModel getIVideoModel() {
        return C469000IKp.LIZLLL(this.y);
    }

    @Override // X.InterfaceC2178721A8l
    public final int getPlayAPIVersion() {
        return C469000IKp.LIZJ(this.y);
    }

    @Override // X.InterfaceC2178721A8l
    public final InterfaceC470380IPx getStrategySource() {
        return this.Qe.LIZIZ;
    }

    @Override // X.InterfaceC2178721A8l
    public final SurfaceHolder getSurfaceHolder() {
        return LLJILJIL();
    }

    @Override // X.InterfaceC2178721A8l
    public final String getTraceId() {
        return this.o3.LJJIFFI;
    }

    @Override // X.InterfaceC2178721A8l
    public final InterfaceC2378251Hwa getVideoEngineDataSource() {
        return new C469350ILy(this, this.rg);
    }

    @Override // X.InterfaceC2178721A8l
    public final String getVideoID() {
        return this.y.LIZ;
    }

    @Override // X.InterfaceC2178721A8l
    public final float getVolume() {
        return TTHelper.LJIILJJIL(this.d);
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isReportLogEnable() {
        return this.s7.LJLJJI;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isSupportHDR() {
        throw new UnsupportedOperationException("tob only");
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isSupportSR() {
        throw new UnsupportedOperationException("tob only");
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isSystemPlayer() {
        return LJJJI();
    }

    public final int LJLIIIL() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    @Override // X.InterfaceC2178721A8l
    public final void autoReleaseInternal() {
        this.P3 = true;
        this.V3 = getCurrentPlaybackTime();
        release();
    }

    @Override // X.InterfaceC2178721A8l
    public final void clearTextureRef() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setSurfaceTimeOut(null, 0);
        }
        LLJLIL();
    }

    @Override // X.InterfaceC2178721A8l
    public final synchronized void createPlayer() {
        if (this.pb == null) {
            this.pb = LLILZ();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final int getAudioLatencyTime() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getIntOption(567, 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final List<String> getCacheKeys() {
        return new ArrayList(this.rg.LJIIIZ);
    }

    @Override // X.InterfaceC2178721A8l
    public final String getDirectUrl() {
        C0IKU c0iku = this.y;
        if (c0iku.LIZJ()) {
            return ((C0IL0) c0iku).LJFF;
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final TTVNetClient getNetClientSetByUser() {
        TTVNetClient tTVNetClient = this.d7;
        if (tTVNetClient != null) {
            return tTVNetClient;
        }
        TTVNetClient tTVNetClient2 = C0ILX.LIZ;
        if (tTVNetClient2 != null) {
            return tTVNetClient2;
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getPlayerSessionId() {
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            return c2378381Hwn.LJJIIZ(86);
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final MediaPlayer.TrackInfo[] getTrackInfo() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return null;
        }
        return mediaPlayer.getTrackInfo();
    }

    @Override // X.InterfaceC2178721A8l
    public final VideoModel getVideoModel() {
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        if (iVideoModelLIZLLL instanceof VideoModel) {
            return (VideoModel) iVideoModelLIZLLL;
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final void saveEvent() {
        this.pd.LJIIIZ(new ARunnableS347S0100000_11(this, 41));
    }

    @Override // X.InterfaceC2178721A8l
    public final String[] supportedQualityInfos() {
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        if (iVideoModelLIZLLL != null) {
            return iVideoModelLIZLLL.getSupportQualityInfos();
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final List<C469740INl> supportedSubInfoList() {
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        if (iVideoModelLIZLLL != null) {
            return iVideoModelLIZLLL.getSubInfoList();
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final int[] supportedSubtitleLangs() {
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        if (iVideoModelLIZLLL != null) {
            return iVideoModelLIZLLL.getSupportSubtitleLangs();
        }
        return null;
    }

    public final void LJJIII() {
        Surface surface;
        if (LIZIZ(520, this.m6 ? 1 : 0) == 0) {
            return;
        }
        SurfaceHolder surfaceHolderLLJILJIL = LLJILJIL();
        if (surfaceHolderLLJILJIL != null) {
            surface = surfaceHolderLLJILJIL.getSurface();
        } else {
            surface = this.i;
        }
        clearSurface(surface, false);
    }

    public final int LJJIJIIJIL() {
        int iLJLIIIL;
        if (this.O7 || (this.q6 == 0 && this.o3.LJIILIIL)) {
            iLJLIIIL = this.V;
        } else {
            iLJLIIIL = LJLIIIL();
        }
        this.rg.LJJIFFI(iLJLIIIL);
        return iLJLIIIL;
    }

    public final boolean LJJJI() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            int i = this.g;
            if (i != 2 && i != 5) {
                return false;
            }
            return true;
        }
        if (!mediaPlayer.isOSPlayer() && mediaPlayer.getPlayerType() != 5) {
            return false;
        }
        return true;
    }

    public final void LJZI() {
        for (Resolution resolution : Resolution.getAllResolutions()) {
            this.I7.put(resolution, 0);
            this.K7.put(resolution, "");
        }
    }

    public final void LLILZLL() {
        if (this.pd.LIZIZ()) {
            this.pd.LJII(422, 0, 0, this.o3.LJJIFFI);
        } else {
            this.h7.onVideoSecondFrame(this.bg);
        }
    }

    public final SurfaceHolder LLJILJIL() {
        WeakReference<SurfaceHolder> weakReference = this.l;
        if (this.k > 0 && weakReference != null) {
            return weakReference.get();
        }
        return this.j;
    }

    public final boolean LLJJIII() {
        if (!isPlayerType(0) && !isPlayerType(1) && !isPlayerType(3) && !isPlayerType(4)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2178721A8l
    public final void forceDraw() {
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(27);
        } else {
            LLILZIL();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final String getCurrentPlayPath() {
        if (this.y.LIZIZ()) {
            return this.y.getUrl();
        }
        return this.o3.LJJII.LIZ;
    }

    @Override // X.InterfaceC2178721A8l
    public final int getCurrentPlaybackTimeAsync() {
        int i = this.g;
        if (i != 2 && i != 5 && LIZIZ(602, this.Nd) > 0) {
            return this.Md;
        }
        return getCurrentPlaybackTime();
    }

    @Override // X.InterfaceC2178721A8l
    public final String getCurrentResolutionCodecType() {
        VideoInfo videoInfoLIZ = C469000IKp.LIZ(this.y);
        if (videoInfoLIZ != null) {
            return videoInfoLIZ.getValueStr(8);
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final float getMaxVolume() {
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        Context context = this.d;
        if (context == null) {
            return 0.0f;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        int i = 0;
        if (audioManager != null) {
            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3);
            if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume >= 0) {
            }
            return i;
        }
        iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = 0;
        i = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        return i;
    }

    @Override // X.InterfaceC2178721A8l
    public final void pauseByInterruption() {
        TTVideoEngineLog.i(LJ(), "pause by interruption");
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(11);
        } else {
            LJLLI();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final Bitmap saveFrame() {
        VideoSurface videoSurface = this.Y8;
        Bitmap bitmapSaveFrame = null;
        if (videoSurface == null) {
            return null;
        }
        try {
            bitmapSaveFrame = videoSurface.saveFrame();
            return bitmapSaveFrame;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "safra", "java/lang/Exception", ProfileManager.VERSION);
            return bitmapSaveFrame;
        }
    }

    public final void LJJIIJ() {
        if (this.J9.size() != 0 && this.e != null) {
            for (int i = 0; i < this.J9.size(); i++) {
                this.e.setStringOption(this.J9.keyAt(i), this.J9.valueAt(i));
            }
        }
    }

    public final void LJJIIJZLJL() {
        if (this.Y8 == null && this.O4 == 1 && this.K4 == 5 && this.Xc == 1) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "enabled HardwareBuffer native render");
            }
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                mediaPlayer.setIntOption(4028, Math.max(1, this.P4));
                this.e.setIntOption(56, 8);
            }
        }
    }

    public final void LJJIIZI() {
        int iLIZJ = C0IN3.LIZ.LIZJ(LIZIZ(566, this.se), "native_render_rotation_adapt");
        if (this.H2 > 0) {
            this.C2.setIntOption(566, iLIZJ);
        } else {
            this.se = iLIZJ;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("native render rotation adapt: ");
            sb.append(iLIZJ);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LJJIJ() {
        int iLIZJ = C0IN3.LIZ.LIZJ(LIZIZ(543, this.wc), "native_yv12_render");
        if (this.H2 > 0) {
            this.C2.setIntOption(543, iLIZJ);
        } else {
            this.wc = iLIZJ;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enabled native YV12: ");
            sb.append(iLIZJ);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final JSONObject LJJIL() {
        String str;
        try {
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer == null || mediaPlayer.getIntOption(5000, 0) == 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            String stringOption = this.e.getStringOption(5001);
            if (this.e.getIntOption(26, 1) == 1) {
                str = "breakpad crash";
            } else {
                str = "simple crash";
            }
            jSONObject.put(str, stringOption);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv1", "dog1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJJJJJ() throws JSONException, NumberFormatException {
        C0IKR c0ikr;
        IVideoModel iVideoModel;
        this.N = true;
        this.g1 = false;
        C0IKE c0ike = this.o3;
        c0ike.LJIJJ = false;
        c0ike.LJIJJLI = false;
        this.G = false;
        this.R = 0;
        if (this.y.LIZLLL() && (iVideoModel = (c0ikr = (C0IKR) this.y).LJII) != null) {
            iVideoModel.setUpResolution(c0ikr.LJIIIZ);
        }
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJLIIIL(65);
        }
        LJLLILLLL(false);
        this.o3.LJIILL = false;
    }

    public final void LJJJJJL() throws JSONException, NumberFormatException {
        C0IKR c0ikr;
        IVideoModel iVideoModel;
        this.g1 = false;
        C0IKE c0ike = this.o3;
        c0ike.LJIJJ = false;
        c0ike.LJIJJLI = false;
        this.G = false;
        this.N = false;
        this.R = 0;
        if (this.y.LIZLLL() && (iVideoModel = (c0ikr = (C0IKR) this.y).LJII) != null) {
            iVideoModel.setUpResolution(c0ikr.LJIIIZ);
        }
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJLIIIL(65);
        }
        LJLLILLLL(false);
        this.o3.LJIILL = false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0IKc] */
    public final void LJLI() {
        WeakReference<IPlaySessionRef> weakReference;
        String str;
        C0IKE c0ike = this.o3;
        String str2 = c0ike.LJJIFFI;
        c0ike.LJJIFFI = C0HKR.LIZIZ(C21717719sK.LJ);
        if (!this.K) {
            this.wg = new IPlaySessionRef(this) { // from class: X.0IKc
                public final WeakReference<C468760IJr> LIZ;

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final void strategyOnEvent(int i, int i2, String str3, String str4) {
                }

                {
                    this.LIZ = new WeakReference<>(this);
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final void strategyConfigFloatOption(int i, int i2, float f) {
                    VideoSurface videoSurface;
                    C468760IJr c468760IJr = this.LIZ.get();
                    if (c468760IJr == null) {
                        return;
                    }
                    if (i == 0) {
                        c468760IJr.setFloatOption(i2, f);
                    } else {
                        if (i != 2 || (videoSurface = c468760IJr.Y8) == null) {
                            return;
                        }
                        videoSurface.setFloatOption(i2, f);
                    }
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final void strategyConfigIntOption(int i, int i2, int i3) {
                    VideoSurface videoSurface;
                    C468760IJr c468760IJr = this.LIZ.get();
                    if (c468760IJr == null) {
                        return;
                    }
                    if (i == 0) {
                        c468760IJr.setIntOption(i2, i3);
                    } else {
                        if (i != 2 || (videoSurface = c468760IJr.Y8) == null) {
                            return;
                        }
                        videoSurface.setIntOption(i2, i3);
                    }
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final void strategyConfigStringOption(int i, int i2, String str3) {
                    C468760IJr c468760IJr = this.LIZ.get();
                    if (c468760IJr != null && i == 0) {
                        c468760IJr.setStringOption(i2, str3);
                    }
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final float strategyFetchFloatOption(int i, int i2, float f) {
                    VideoSurface videoSurface;
                    C468760IJr c468760IJr = this.LIZ.get();
                    if (c468760IJr == null) {
                        return f;
                    }
                    if (i == 0) {
                        return c468760IJr.getFloatOption(i2);
                    }
                    if (i == 2 && (videoSurface = c468760IJr.Y8) != null) {
                        return videoSurface.getFloatOption(i2);
                    }
                    return f;
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final int strategyFetchIntOption(int i, int i2, int i3) {
                    VideoSurface videoSurface;
                    C468760IJr c468760IJr = this.LIZ.get();
                    if (c468760IJr == null) {
                        return i3;
                    }
                    if (i == 0) {
                        return c468760IJr.LJJIJL(i2);
                    }
                    if (i == 2 && (videoSurface = c468760IJr.Y8) != null) {
                        return videoSurface.getIntOption(i2);
                    }
                    return i3;
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final String strategyFetchStringOption(int i, int i2, String str3) {
                    VideoSurface videoSurface;
                    C468760IJr c468760IJr = this.LIZ.get();
                    if (c468760IJr == null) {
                        return str3;
                    }
                    if (i == 0) {
                        return c468760IJr.LJJIZ(i2);
                    }
                    if (i == 2 && (videoSurface = c468760IJr.Y8) != null) {
                        return videoSurface.getStringOption(i2);
                    }
                    return str3;
                }
            };
            weakReference = new WeakReference<>(this.wg);
            str = this.o3.LJJIFFI;
        } else {
            weakReference = null;
            str = null;
        }
        this.C3 = C0IOV.LIZ.LJIIIZ().relatePlaySessionRef(str, str2, weakReference);
    }

    public final void LJLLI() {
        TTVideoEngineLog.i(LJ(), "_pause ");
        if (!this.f1605J) {
            this.H = true;
            return;
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            TTVideoEngineLog.i(LJ(), "player will pause by interruption");
            mediaPlayer.pause();
            this.n = 2;
        }
    }

    public final void LJLLLLLL() {
        TTVideoEngineLog.i(LJ(), "refresh surface");
        if (this.Wf) {
            return;
        }
        this.Wf = true;
        VideoSurface videoSurface = this.Y8;
        if (videoSurface == null) {
            C468840IJz c468840IJz = this.pd;
            if (c468840IJz != null && c468840IJz.LIZIZ()) {
                this.pd.LJII(424, 0, 0, null);
                return;
            }
            C469420IMf c469420IMf = this.h7;
            if (c469420IMf == null) {
                return;
            }
            c469420IMf.onRefreshSurface(this.bg);
            return;
        }
        this.Xf = true;
        videoSurface.setIntOption(133, 1);
    }

    public final void LLFZ() {
        if (this.Y8 != null) {
            while (this.p7.peek() != null) {
                Pair<Surface, Integer> pairPoll = this.p7.poll();
                this.Y8.setExtraRenderSurface((Surface) pairPoll.first, ((Integer) pairPoll.second).intValue());
            }
        }
    }

    public final void LLILZIL() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceDraw ");
            sb.append(this.Y8);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        VideoSurface videoSurface = this.Y8;
        if (videoSurface != null) {
            videoSurface.setIntOption(25, 1);
        }
    }

    public final boolean LLJJI() {
        VideoSurface videoSurface = this.Y8;
        boolean z = true;
        if (videoSurface == null ? this.pg != 1 : videoSurface.getIntOption(15) != 1) {
            z = false;
        }
        boolean zLIZJ = this.c9.LIZJ();
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isplaybackUsedSharpen = ");
        sb.append(zLIZJ);
        sb.append("ret = ");
        sb.append(z);
        TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        return z;
    }

    public final String LLJJLIIIJLLLLLLLZ() {
        String str;
        int i = C21717719sK.LIZ;
        String strLJJIIZI = this.s7.LJJIIZI();
        if (TextUtils.isEmpty(strLJJIIZI)) {
            strLJJIIZI = "null";
        }
        String str2 = C2378241HwZ.LJLILLLLZI;
        if (TextUtils.isEmpty(this.a)) {
            str = "default";
        } else {
            str = this.a;
        }
        return String.format("appId:%d,os:Android,traceId:%s,appSessionId:%s,tag:%s", Integer.valueOf(i), strLJJIIZI, str2, str);
    }

    public final void LLLF() {
        VideoSurface videoSurface = this.Y8;
        SurfaceHolder surfaceHolderLLJILJIL = LLJILJIL();
        if (surfaceHolderLLJILJIL != null && videoSurface != null) {
            Rect surfaceFrame = surfaceHolderLLJILJIL.getSurfaceFrame();
            if (surfaceFrame != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setSurfaceDimensionsToTextureRender vs:");
                sb.append(videoSurface);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            videoSurface.setSurfaceDimensions(surfaceFrame.right - surfaceFrame.left, surfaceFrame.bottom - surfaceFrame.top);
        }
    }

    public final boolean LLLFZ() {
        if (this.Y8 != null && this.v1 != 1 && this.J6 == 1) {
            C0IKE c0ike = this.o3;
            if (!c0ike.LJIILIIL && !this.O7 && c0ike.LIZJ == 1 && this.n == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LLLII() {
        if (this.O7 && this.Ud) {
            return;
        }
        if (this.pd.LIZIZ()) {
            this.pd.LJII(406, 0, 0, this.o3.LJJIFFI);
        } else {
            this.h7.onRenderStart(this.bg);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void createPlayerAsync() {
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(34);
            return;
        }
        TTVideoEngineLog.i(LJ(), "create player async");
        if (this.pb != null) {
            return;
        }
        this.pb = LLILZ();
    }

    @Override // X.InterfaceC2178721A8l
    public final Surface getSurface() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSurface:");
            sb.append(C13Y0.LJ(this.i));
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        return this.i;
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final boolean isMute() {
        boolean z = this.Z;
        C0IKE c0ike = this.o3;
        if (c0ike.LIZIZ != 3 || (!c0ike.LJIJJ && this.n != 2)) {
            return z;
        }
        if (this.pd.LIZ(true)) {
            this.pd.LJIIJ(155, -1L);
            this.pd.LIZLLL.setDataPosition(0);
            if (this.pd.LIZLLL.readInt() == 1) {
                return true;
            }
            return false;
        }
        return super.isMute();
    }

    @Override // X.InterfaceC2178721A8l
    public final void notifyCacheEnd() {
        if (this.l7 != null) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notify cache end. source id: ");
                sb.append(this.rg.LJIIJJI);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
            videoEngineInfos.setKey("mdlcacheend");
            LLJJJJJIL(videoEngineInfos, true);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void pause() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause,");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(2);
        } else {
            LJJJJI();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void preDemux() throws JSONException, NumberFormatException {
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preDemux,");
        sb.append(this);
        TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(25);
        } else {
            LJJJJJ();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void prepare() throws JSONException, NumberFormatException {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare,");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(22);
        } else {
            LJJJJJL();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean supportByteVC1Playback() {
        if (this.pd.LIZ(true)) {
            this.pd.LJIIJ(156, -1L);
            this.pd.LIZLLL.setDataPosition(0);
            if (this.pd.LIZLLL.readInt() == 1) {
                return true;
            }
            return false;
        }
        return LJJLJLI();
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean supportByteVC2Playback() {
        if (this.pd.LIZ(true)) {
            this.pd.LJIIJ(157, -1L);
            this.pd.LIZLLL.setDataPosition(0);
            if (this.pd.LIZLLL.readInt() == 1) {
                return true;
            }
            return false;
        }
        return LJJLL();
    }

    @Override // X.InterfaceC2178721A8l
    public final Resolution[] supportedResolutionTypes() {
        if (this.h8 && this.i8 != null) {
            ArrayList arrayList = new ArrayList();
            return (Resolution[]) arrayList.toArray(new Resolution[arrayList.size()]);
        }
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        if (iVideoModelLIZLLL != null) {
            return iVideoModelLIZLLL.getSupportResolutions();
        }
        return new Resolution[0];
    }

    public final void LJJII() {
        MediaPlayer mediaPlayer = this.pb;
        if (mediaPlayer == null) {
            mediaPlayer = this.e;
        }
        VideoSurface videoSurface = this.Y8;
        if (mediaPlayer == null || videoSurface == null || videoSurface.getIntOption(133) != -1) {
            return;
        }
        int intOption = mediaPlayer.getIntOption(139, -1);
        if (intOption == -1) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update texturesurface:");
            sb.append(videoSurface);
            sb.append(" render device failed");
            TTVideoEngineLog.e(strLJ, StringBuilderCache.release(sb));
            return;
        }
        String strLJ2 = LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update texturesurface:");
        sb2.append(videoSurface);
        sb2.append(" render device:");
        sb2.append(intOption);
        TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
        videoSurface.setIntOption(133, intOption);
        if (intOption == 1) {
            C468840IJz c468840IJz = this.pd;
            if (c468840IJz != null && c468840IJz.LIZIZ()) {
                this.pd.LJII(424, 0, 0, null);
                return;
            }
            C469420IMf c469420IMf = this.h7;
            if (c469420IMf == null) {
                return;
            }
            c469420IMf.onRefreshSurface(this.bg);
        }
    }

    public final void LJJJJI() {
        this.o3.LJIJJ = false;
        this.s7.LJJJJJ();
        TTVideoEngineLog.i(LJ(), "_pause");
        if (!this.f1605J) {
            this.H = true;
            LLLIIIL(2);
        } else {
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                TTVideoEngineLog.d(LJ(), "player will pause");
                mediaPlayer.pause();
                LLLIIIL(2);
                LLIL(2);
            }
            DefaultABRModule defaultABRModule = this.Pb;
            if (defaultABRModule != null) {
                defaultABRModule.stop();
                this.s7.LJI.LJJLIL = 0;
            }
        }
        SystemClock.elapsedRealtime();
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            c0ikn.LJ();
        }
        VideoSurface videoSurface = this.Y8;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
    }

    public final void LJJJJIZL() throws JSONException, NumberFormatException {
        C0IKR c0ikr;
        IVideoModel iVideoModel;
        updateDaspSignal(new DaspSignal("set_start_time", this.T7));
        C0IKE c0ike = this.o3;
        boolean z = true;
        c0ike.LJIJJ = true;
        c0ike.LJIJJLI = false;
        this.G = false;
        this.N = false;
        this.R = 0;
        if (this.y.LIZLLL() && (iVideoModel = (c0ikr = (C0IKR) this.y).LJII) != null) {
            iVideoModel.setUpResolution(c0ikr.LJIIIZ);
        }
        if (this.L) {
            this.s7.LJJZZI(14, 1);
            this.L = false;
        }
        C468940IKj.LIZIZ().LIZ(this.bg);
        if (!this.g1 && this.f1606O <= 0 && !this.f1605J) {
            z = false;
        }
        LJLLILLLL(z);
        this.o3.LJIILL = false;
    }

    public final void LJJJJL() {
        C1C7B.LIZ(new C0IMY(this.Ja), false);
        this.o3.LJIJJ = false;
        LLIIIZ(1, false);
        LLJLIL();
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
                if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                    this.y2.LIZLLL();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "dor", "java/lang/Exception", ProfileManager.VERSION);
            } catch (Throwable th) {
                this.e = null;
                throw th;
            }
            this.e = null;
            LJJIII();
        }
        DefaultABRModule defaultABRModule = this.Pb;
        if (defaultABRModule != null) {
            defaultABRModule.release();
            this.Pb = null;
        }
        LJJJJLL();
    }

    public final void LJJJJLI() {
        if (!isInHousePlayer()) {
            release();
            return;
        }
        C1C7B.LIZ(new C0IMY(this.Ja), false);
        this.o3.LJIJJ = false;
        LLIIIZ(2, false);
        if (this.e != null) {
            if (LIZIZ(951, this.f1609m) != 0) {
                if (LLJILJIL() != null) {
                    this.e.setDisplay(null);
                }
                if (this.i != null) {
                    LLLFF(null, 0L, false);
                }
            } else if (LLJILJIL() != null || this.i != null) {
                LLLFF(null, 0L, false);
            }
            LLJLIL();
        }
        MediaPlayer mediaPlayer = this.pb;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                this.y2.LIZLLL();
            }
            this.pb = null;
        }
        final MediaPlayer mediaPlayer2 = this.e;
        final DefaultABRModule defaultABRModule = this.Pb;
        this.e = null;
        this.Pb = null;
        if (mediaPlayer2 != null) {
            C1C7B.LIZ(new Runnable(this, mediaPlayer2, defaultABRModule) { // from class: X.0IKI
                public CallbackRunnable _d_p;
                public final WeakReference<C468760IJr> a;
                public MediaPlayer b;
                public IABRModule c;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b != null) {
                        try {
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                TTVideoEngineLog.i(AbstractC468780IJt.LJFF(this.a.get()), "MyReleaseRunnable release");
                            }
                            this.b.release();
                            C468760IJr c468760IJr = this.a.get();
                            if (c468760IJr != null && !PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                                c468760IJr.y2.LIZLLL();
                            }
                            this.b = null;
                            IABRModule iABRModule = this.c;
                            if (iABRModule != null) {
                                iABRModule.release();
                                this.c = null;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.ttv18", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            TTVideoEngineLog.e(AbstractC468780IJt.LJFF(this.a.get()), e.toString());
                        }
                    }
                }

                {
                    this.a = new WeakReference<>(this);
                    this.b = mediaPlayer2;
                    this.c = defaultABRModule;
                }
            }, false);
        }
        LJJJJLL();
    }

    public final void LLJJJIL() {
        String str = this.y.LIZ;
        Hashtable<String, C469620IMz> hashtable = C469600IMx.LIZIZ;
        if (!TextUtils.isEmpty(str)) {
            C469600IMx.LIZIZ.remove(str);
        }
        try {
            C469470IMk.LIZIZ(this.he);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv1", "mdlfet1rem", "java/lang/Throwable", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "fetcherMakerNew exception " + th);
            }
        }
        this.he = null;
    }

    public final void LLJLIL() {
        if (this.X8 == null) {
            return;
        }
        VideoSurface videoSurface = this.Y8;
        if (videoSurface != null) {
            this.og = videoSurface.getIntOption(6);
            this.pg = videoSurface.getIntOption(15);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release video surface : ");
                sb.append(videoSurface);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            LLIZLLLIL(0, -7880);
            videoSurface.release();
            this.Y8 = null;
        }
        this.X8 = null;
        this.H9 = 0;
        this.C2.remove(652);
        this.Se = 0;
        TTVideoEngineLog.i(LJ(), "mTextureRenderer become to null");
    }

    public final void LLJLLIL() {
        int i = 0;
        this.og = 0;
        this.pg = 0;
        VideoSurface videoSurface = this.Y8;
        if (videoSurface == null) {
            return;
        }
        videoSurface.setIntOption(29, 0);
        this.Y8.setIntOption(31, 0);
        this.Y8.setIntOption(30, 0);
        int i2 = this.J4;
        VideoSurface videoSurface2 = this.Y8;
        if (videoSurface2 != null) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = 2;
                    }
                } else {
                    i = 1;
                }
            }
            videoSurface2.setIntOption(26, i);
        }
        if (this.Z4 != 0 || this.b5 || this.a5) {
            this.Y8.setIntOption(25, 1);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final C0ILQ[] getMediaTrackInfos() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            String stringOption = mediaPlayer.getStringOption(473);
            if (!TextUtils.isEmpty(stringOption)) {
                ArrayList arrayList = new ArrayList();
                C0ILQ[] c0ilqArr = null;
                try {
                    try {
                        JSONArray jSONArray = new JSONArray(stringOption);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            JSONObject jSONObject = new JSONObject(jSONObjectOptJSONObject.getString("media_track_info"));
                            jSONObject.put("index", jSONObjectOptJSONObject.getInt("index"));
                            jSONObject.put("type", Integer.parseInt(jSONObject.getString("type")));
                            arrayList.add(new C0ILQ(jSONObject));
                        }
                        c0ilqArr = new C0ILQ[arrayList.size()];
                        arrayList.toArray(c0ilqArr);
                        return c0ilqArr;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "gmedtrainf1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return c0ilqArr;
                    }
                } catch (Throwable unused) {
                    return c0ilqArr;
                }
            }
        }
        return new C0ILQ[0];
    }

    @Override // X.InterfaceC2178721A8l
    public final JSONObject getPlayErrorInfo() {
        if (this.pd.LIZ(true)) {
            this.pd.LJIIJ(154, -1L);
            this.pd.LIZLLL.setDataPosition(0);
            String str = (String) this.pd.LIZLLL.readValue(C468760IJr.class.getClassLoader());
            if (!TextUtils.isEmpty(str)) {
                try {
                    return new JSONObject(str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "gpleri", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
            return null;
        }
        return LJJIL();
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isplaybackUsedSR() {
        VideoSurface videoSurface = this.Y8;
        boolean z = false;
        if (videoSurface == null ? this.og == 1 || this.E9 != 0 : videoSurface.getIntOption(6) == 1 || this.E9 != 0) {
            z = true;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isplaybackUsedSR ,mPlayBackUsedSR = ");
            sb.append(this.w9);
            sb.append(", mTextureSrOpen = ");
            sb.append(this.o3.LJ);
            sb.append(", ret = ");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        return z;
    }

    @Override // X.InterfaceC2178721A8l
    public final void play() throws JSONException, NumberFormatException {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.o3.LIZIZ == 5) {
            TTVideoEngineLog.e(LJ(), "already released, return");
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZJ(42, this.g8, !this.g1);
            return;
        }
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(1);
        } else {
            LJJJJIZL();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void release() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release,");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.o3.LJIJJLI = true;
        this.f1605J = false;
        this.K = true;
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(4);
        } else {
            LJJJJL();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void releaseAsync() {
        C1281720jLj c1281720jLj;
        C1281740jLl c1281740jLl = C469180ILh.LIZ;
        if ((c1281740jLl.LIZJ & 512) > 0 && (c1281720jLj = c1281740jLl.LJIIJ) != null) {
            c1281720jLj.LJ();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseAsync,");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.o3.LJIJJLI = true;
        this.f1605J = false;
        this.K = true;
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(5);
        } else {
            LJJJJLI();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void start() throws JSONException, NumberFormatException {
        TTVideoEngineLog.i(LJ(), "start");
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(23);
            return;
        }
        C0IKE c0ike = this.o3;
        c0ike.LJIJJ = true;
        c0ike.LJIJJLI = false;
        this.G = false;
        this.N = false;
        this.R = 0;
        LJLLILLLL(true);
        this.o3.LJIILL = false;
    }

    public final void LJJIFFI() {
        this.h8 = false;
        this.p8 = false;
        this.o8 = false;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null && mediaPlayer.getPlayerType() == 0) {
            this.e.release();
            if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                this.y2.LIZLLL();
            }
            this.e = null;
        }
        LJZ();
        LJZI();
        this.U8.LIZIZ();
        this.E8 = null;
        LLJJJIL();
        C0IKE c0ike = this.o3;
        c0ike.LIZIZ = 0;
        this.H7 = null;
        this.y = C0IKU.LIZLLL;
        this.B8 = null;
        this.a9 = false;
        c0ike.LJIJI = false;
        c0ike.LJIILJJIL = false;
        this.R7 = false;
        this.S7 = false;
        C0IKN c0ikn = this.L0;
        C0IL1 c0il1 = c0ikn.LIZ;
        c0il1.LIZ = 2;
        c0il1.LIZIZ = 0;
        c0il1.LIZJ = 0L;
        C0IL1 c0il12 = c0ikn.LIZIZ;
        c0il12.LIZ = 2;
        c0il12.LIZIZ = 0;
        c0il12.LIZJ = 0L;
        C0IL1 c0il13 = c0ikn.LIZJ;
        c0il13.LIZ = 2;
        c0il13.LIZIZ = 0;
        c0il13.LIZJ = 0L;
        C0IL1 c0il14 = c0ikn.LJ;
        c0il14.LIZ = 2;
        c0il14.LIZIZ = 0;
        c0il14.LIZJ = 0L;
        c0ike.LJIILL = false;
        c0ike.LJJ = false;
        c0ike.LJIIIZ = 0L;
        this.L = false;
        this.f1606O = 0L;
        this.Q = false;
        ((HashMap) this.L7).clear();
        ((HashMap) this.M7).clear();
        this.Md = -1;
        C0IKE c0ike2 = this.o3;
        c0ike2.LJI = -1;
        this.C1 = -1;
        this.H1 = -1;
        this.L1 = -1;
        this.Od = -1;
        this.Pd = -1;
        this.Qd = -1L;
        c0ike2.LJJI = 0.0f;
        this.S8 = null;
        this.C4 = false;
        this.B4 = false;
        this.i6 = false;
        this.f7 = null;
        c0ike2.LJIILIIL = false;
        this.We = 0L;
        this.C2.remove(709);
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJLIIIL(63);
        }
        ((ArrayList) this.o3.LJJIII).clear();
        ((HashMap) this.J7).clear();
        this.qg.LJIILJJIL();
        if (TTVideoEngine.sResetConfigCenterWhenStop > 0) {
            this.C2.reset();
        }
    }

    public final void LJJLJ() {
        VideoSurface videoSurface;
        int i;
        LLIIIZ(0, true);
        int iLIZIZ = LIZIZ(991, this.rf);
        if (iLIZIZ == 1) {
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null && mediaPlayer.getIntOption(1320, 0) == 1) {
                LJLLLLLL();
            } else {
                this.Wf = false;
            }
        }
        if (LIZIZ(27, this.p1) > 0) {
            MediaPlayer mediaPlayer2 = this.e;
            if (mediaPlayer2 != null) {
                mediaPlayer2.reset();
                this.f1605J = false;
            }
            int iLIZIZ2 = LIZIZ(542, this.W8);
            MediaPlayer mediaPlayer3 = this.e;
            if (mediaPlayer3 != null && this.Y8 != null && (iLIZIZ2 > 0 || (iLIZIZ == 1 && this.Xf))) {
                mediaPlayer3.setSurfaceTimeOut(null, 0);
            }
            if (LIZIZ(4004, this.kd) > 0 && (i = this.o3.LJI) > 0 && i != 2) {
                LLJLIL();
            }
            if (iLIZIZ == 1 && this.Xf) {
                LLJLIL();
                this.Xf = false;
            }
            MediaPlayer mediaPlayer4 = this.e;
            if (mediaPlayer4 != null && mediaPlayer4.getPlayerType() == 0) {
                this.e.release();
                if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                    this.y2.LIZLLL();
                }
                this.e = null;
            }
            MediaPlayer mediaPlayer5 = this.pb;
            if (mediaPlayer5 != null) {
                mediaPlayer5.release();
                if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                    this.y2.LIZLLL();
                }
                this.pb = null;
            }
            this.o3.LIZIZ = 0;
        }
        VideoSurface videoSurface2 = this.Y8;
        if (videoSurface2 != null && videoSurface2.getIntOption(133) == 1) {
            MediaPlayer mediaPlayer6 = this.pb;
            if (mediaPlayer6 != null || (mediaPlayer6 = this.e) != null) {
                mediaPlayer6.setSurfaceTimeOut(null, 0);
            }
            LLJLIL();
            TTVideoEngineLog.i(LJ(), "texturerender connected cpu,reset");
        }
        if (this.tg > 0 && (videoSurface = this.Y8) != null) {
            videoSurface.updateRenderSurface(null);
            LLJLIL();
            this.Y8 = null;
        }
        TransmitHandler transmitHandler = this.n4;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.o4);
        }
        this.qg.onStop();
        this.D9.LJIIIZ();
        this.fe = 0;
        this.Mb = 0;
        this.Nb = new C0IKX();
        this.C2.remove(583);
    }

    public final boolean LJJLJLI() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return true;
        }
        try {
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = this.e.getDuration();
            long longOption = this.e.getLongOption(72, -1L);
            if (this.e.getIntOption(157, -1) == 5 && this.n == 1 && this.o3.LIZJ == 1 && currentPosition >= 1000 && duration - currentPosition >= 1000 && longOption >= 500) {
                int intOption = this.e.getIntOption(BalanceExecutionNormalLow.ID, 100);
                long longOption2 = this.e.getLongOption(152, -1L);
                int intOption2 = this.e.getIntOption(153, -1);
                float floatOption = this.e.getFloatOption(151, 0.0f);
                if (floatOption > LIZIZ(205, this.s5)) {
                    floatOption /= 2.0f;
                }
                int iLIZIZ = LIZIZ(207, this.F5);
                int i = (((int) floatOption) * iLIZIZ) / (iLIZIZ + 1);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d(LJ(), "cd = " + longOption2 + ", dc = " + intOption2 + ", mdps = " + i + ", vs =" + intOption);
                }
                if (longOption2 <= -350) {
                    if (intOption2 >= (i * 2) / 3 && intOption > 2) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "dos", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public final boolean LJJLL() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return true;
        }
        try {
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = this.e.getDuration();
            long longOption = this.e.getLongOption(72, -1L);
            if (this.e.getIntOption(157, -1) == 7 && this.n == 1 && this.o3.LIZJ == 1 && currentPosition >= 1000 && duration - currentPosition >= 1000 && longOption >= 500) {
                int intOption = this.e.getIntOption(BalanceExecutionNormalLow.ID, 100);
                long longOption2 = this.e.getLongOption(152, -1L);
                int intOption2 = this.e.getIntOption(153, -1);
                float floatOption = this.e.getFloatOption(151, 0.0f);
                if (floatOption > LIZIZ(205, this.s5)) {
                    floatOption /= 2.0f;
                }
                int iLIZIZ = LIZIZ(207, this.F5);
                int i = (((int) floatOption) * iLIZIZ) / (iLIZIZ + 1);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d(LJ(), "cd = " + longOption2 + ", dc = " + intOption2 + ", mdps = " + i + ", vs =" + intOption);
                }
                if (longOption2 <= -350) {
                    if (intOption2 >= (i * 2) / 3 && intOption > 2) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "dos1", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public final boolean LJLIL() throws JSONException, NumberFormatException {
        C0INU c0inu = this.Yd;
        if (c0inu != null) {
            c0inu.LJI();
        } else {
            this.Yd = new C0INU();
        }
        int iLIZ = this.Yd.LIZ(LIZIZ(38, this.b8), this.d);
        if (iLIZ != 0) {
            if (iLIZ == -1000) {
                LLJL(new Error("kTTVideoErrorDomainIntertrustDRM", -9939));
                return false;
            }
            if (iLIZ == -1) {
                LLJL(new Error("kTTVideoErrorDomainIntertrustDRM", -9938));
                return false;
            }
            if (iLIZ == -1002) {
                LLJL(new Error("kTTVideoErrorDomainIntertrustDRM", -9933));
                return false;
            }
            LLJL(new Error("kTTVideoErrorDomainIntertrustDRM", -9938, iLIZ));
            return false;
        }
        if (this.Yd.LJFF() == -1) {
            LLJL(new Error("kTTVideoErrorDomainIntertrustDRM", -9938));
            return false;
        }
        this.Yd.LJFF = new InterfaceC469460IMj(this) { // from class: X.0IKC
            public final WeakReference<C468760IJr> LIZ;

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
            @Override // X.InterfaceC469460IMj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    r6 = this;
                    java.lang.ref.WeakReference<X.0IJr> r0 = r6.LIZ
                    java.lang.Object r3 = r0.get()
                    X.0IJr r3 = (X.C468760IJr) r3
                    if (r3 != 0) goto Lb
                    return
                Lb:
                    boolean r0 = r3.G
                    if (r0 == 0) goto L10
                    return
                L10:
                    X.0IKU r0 = r3.y
                    com.ss.ttvideoengine.model.IVideoModel r5 = X.C469000IKp.LIZLLL(r0)
                    r2 = 2
                    if (r5 == 0) goto L42
                    java.lang.String r1 = r5.getVType()
                    r1.getClass()
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case 103407: goto L50;
                        case 108321: goto L5a;
                        case 3075986: goto L63;
                        default: goto L27;
                    }
                L27:
                    java.lang.String r4 = X.AbstractC468780IJt.LJFF(r3)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "intertrust drm unsupported vtype:"
                    r1.append(r0)
                    java.lang.String r0 = r5.getVType()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.ttvideoengine.utils.TTVideoEngineLog.w(r4, r0)
                L42:
                    X.0INU r1 = r3.Yd
                    if (r1 != 0) goto L6c
                    java.lang.String r1 = X.AbstractC468780IJt.LJFF(r3)
                    java.lang.String r0 = "mIntertrustDrmHelper is null, return."
                    com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r1, r0)
                    return
                L50:
                    java.lang.String r0 = "hls"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L27
                    r2 = 1
                    goto L42
                L5a:
                    java.lang.String r0 = "mpd"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L42
                    goto L27
                L63:
                    java.lang.String r0 = "dash"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L42
                    goto L27
                L6c:
                    X.0IKE r0 = r3.o3
                    X.0ILa r0 = r0.LJJII
                    java.lang.String r0 = r0.LIZ
                    java.lang.String r1 = r1.LIZIZ(r2, r0)
                    boolean r0 = android.text.TextUtils.isEmpty(r1)
                    if (r0 == 0) goto L89
                    com.ss.ttvideoengine.utils.Error r2 = new com.ss.ttvideoengine.utils.Error
                    java.lang.String r1 = "kTTVideoErrorDomainIntertrustDRM"
                    r0 = -9936(0xffffffffffffd930, float:NaN)
                    r2.<init>(r1, r0)
                    r3.LLJL(r2)
                    return
                L89:
                    java.util.Map<java.lang.String, java.lang.String> r0 = r3.c7
                    r3.LJLLJ(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0IKC.LIZ():void");
            }

            {
                this.LIZ = new WeakReference<>(this);
            }

            @Override // X.InterfaceC469460IMj
            public final void onError(Error error) throws JSONException, NumberFormatException {
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr != null && error != null) {
                    c468760IJr.LLJL(error);
                }
            }
        };
        if (!TextUtils.isEmpty(this.f8)) {
            this.Yd.LJ(this.f8);
            return true;
        }
        return true;
    }

    public final void LJLJJL() {
        MediaPlayer mediaPlayer = this.e;
        if (!this.o3.LJIILJJIL) {
            LLIILZL();
            C2378381Hwn c2378381Hwn = this.s7;
            if (c2378381Hwn != null) {
                c2378381Hwn.LJZ();
            }
            this.o3.LJIILJJIL = true;
            if (PlayerSettingCenter.getEngineInstanceCountReport() || PlayerSettingCenter.getCrosstalkCheckOtherPlayers()) {
                TTVideoEngineMonitor.getInstance(this.d).updateEngineCurActivtyProp(this.ge, C0I2A.LIZ(), C0I2A.LIZLLL());
            }
            if (mediaPlayer == null) {
                return;
            }
        } else {
            if (mediaPlayer == null) {
                return;
            }
            this.H1 = mediaPlayer.getIntOption(141, -1);
            this.Od = mediaPlayer.getIntOption(402, -1);
            this.Pd = mediaPlayer.getIntOption(403, -1);
        }
        this.o3.LJI = mediaPlayer.getIntOption(157, -1);
        this.C1 = mediaPlayer.getIntOption(158, -1);
        this.L1 = mediaPlayer.getIntOption(140, -1);
        this.Qd = mediaPlayer.getLongOption(171, -1L);
        this.o3.LJJI = mediaPlayer.getFloatOption(151, 0.0f);
    }

    public final void LJLLLL() throws JSONException, NumberFormatException {
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            c0ikn.LIZ();
        }
        C2378381Hwn c2378381Hwn = this.s7;
        String str = this.a;
        if (c2378381Hwn.LJI != null && str != null && !str.isEmpty()) {
            c2378381Hwn.LJI.LJJJIL = str;
        }
        C2378381Hwn c2378381Hwn2 = this.s7;
        String str2 = this.b;
        if (c2378381Hwn2.LJI != null && str2 != null && !str2.isEmpty()) {
            c2378381Hwn2.LJI.LJJJJ = str2;
        }
        C0IKE c0ike = this.o3;
        if (c0ike.LJIIIZ == 0) {
            c0ike.LJIIIZ = System.currentTimeMillis();
        }
        if (!this.y.LIZIZ() && !this.y.LIZJ() && this.B8 == null && this.E8 == null) {
            if (this.h8) {
                System.currentTimeMillis();
                this.i8.getClass();
                this.i8.getClass();
                LJLJL(null);
                this.i8.getClass();
                LJLJJI(null);
                this.i8.getClass();
                LLIIIL(null, this.c7);
            } else if (this.p8) {
                LJLJJI(this.y.LIZ);
                LJLJL(this.q8.playURL);
                LLIIIL(this.q8.playURL, this.c7);
            } else if (this.o8) {
                LJLJJI(this.y.LIZ);
                LJLL(C469000IKp.LIZLLL(this.y));
            } else {
                LJLJJI(this.y.LIZ);
                LJJZZI();
            }
        } else {
            LJLJJI(this.y.LIZ);
            LJLJL(this.y.getUrl());
            LLIIIL(this.y.getUrl(), this.c7);
        }
        if (this.e != null && this.rg.LJIIZILJ()) {
            this.qg.LIZJ();
        }
    }

    public final void LL() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resumed video, shouldplay:");
            sb.append(this.o3.LJIJJ);
            sb.append(", mediaplayer:");
            sb.append(this.e);
            sb.append(", prepared:");
            sb.append(this.f1605J);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null && this.o3.LJIJJ) {
            mediaPlayer.setScreenOnWhilePlaying(true);
            if (!this.f1605J && !LJIILL()) {
                this.H = false;
                return;
            }
            IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
            if ((this.n == 0 || this.o3.LJIILL) && this.y.LIZ() && !this.o8 && iVideoModelLIZLLL != null && this.k7 != null) {
                if (this.pd.LIZIZ()) {
                    this.pd.LJII(411, 0, 0, iVideoModelLIZLLL);
                } else {
                    this.k7.onFetchedVideoInfo((VideoModel) iVideoModelLIZLLL);
                }
            }
            mediaPlayer.setIntOption(100, this.T7);
            mediaPlayer.start();
            LJJZ("_renderVideo");
            LLIL(1);
            if (this.o3.LJIILJJIL) {
                C0IKN c0ikn = this.L0;
                if (c0ikn != null) {
                    c0ikn.LIZLLL();
                }
                LLLIIIL(1);
            }
            if (this.Pb != null && this.Qb > 0 && LLJJIJIL(iVideoModelLIZLLL)) {
                this.Pb.start(TTVideoEngine.sABRAlgorithmType, LIZIZ(LivePhotoEditExperiments.DEFAULT, this.Tb));
                this.s7.LJI.LJJLIL = 1;
            }
            if (LLLFZ()) {
                this.Y8.setIntOption(33, 1);
            }
            boolean z = !this.f1605J;
            this.I = z;
            C2378391Hwo c2378391Hwo = this.s7.LIZIZ;
            if (c2378391Hwo == null) {
                return;
            }
            c2378391Hwo.V1 = z;
        }
    }

    public final void LLFF() {
        VideoInfo videoInfo;
        final ArrayList arrayList;
        if (LIZIZ(BalanceExecutionNormalLow.ID, this.L8) > 0) {
            final ArrayList arrayList2 = new ArrayList(this.rg.LJIIJ);
            this.rg.LJIILL = 0L;
            if (this.y.LIZLLL()) {
                C0IKR c0ikr = (C0IKR) this.y;
                HashMap<String, String> map = c0ikr.LJIIJ;
                videoInfo = c0ikr.LJIIIIZZ;
                if (map != null && map.size() == 2) {
                    arrayList = new ArrayList(map.values());
                }
                C1C7B.LIZ(new Runnable(this, arrayList, arrayList2) { // from class: X.0IKJ
                    public CallbackRunnable _d_p;
                    public final ArrayList<String> a;
                    public final ArrayList<String> b;
                    public final WeakReference<C468760IJr> c;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int missReason;
                        int missReason2;
                        C468760IJr c468760IJr = this.c.get();
                        if (c468760IJr != null && c468760IJr.o3.LIZIZ != 5) {
                            String str = c468760IJr.y.LIZ;
                            String str2 = c468760IJr.rg.LJI;
                            ArrayList<String> arrayList3 = this.b;
                            if (arrayList3 != null && arrayList3.size() > 0) {
                                for (int i = 0; i < this.b.size(); i++) {
                                    String str3 = this.b.get(i);
                                    long cacheFileSizeByFilePath = TTVideoEngine.getCacheFileSizeByFilePath(str3);
                                    if (cacheFileSizeByFilePath == 0) {
                                        missReason2 = (int) TTVideoEngine.getMissReason(0, str3, str, str2);
                                    } else {
                                        missReason2 = 0;
                                    }
                                    C0IK3 c0ik3 = c468760IJr.rg.LJFF;
                                    if (c0ik3 != null) {
                                        c0ik3.sendMessage(Message.obtain(c0ik3, 10, (int) cacheFileSizeByFilePath, missReason2, str3));
                                    }
                                }
                                return;
                            }
                            ArrayList<String> arrayList4 = this.a;
                            if (arrayList4 != null && arrayList4.size() > 0) {
                                for (int i2 = 0; i2 < this.a.size(); i2++) {
                                    String str4 = this.a.get(i2);
                                    long cacheFileSize = TTVideoEngine.getCacheFileSize(str4);
                                    if (cacheFileSize == 0) {
                                        missReason = (int) TTVideoEngine.getMissReason(1, str4, str, str2);
                                    } else {
                                        missReason = 0;
                                    }
                                    C0IK3 c0ik32 = c468760IJr.rg.LJFF;
                                    if (c0ik32 != null) {
                                        c0ik32.sendMessage(Message.obtain(c0ik32, 10, (int) cacheFileSize, missReason, str4));
                                    }
                                }
                            }
                        }
                    }

                    {
                        this.c = new WeakReference<>(this);
                        this.a = arrayList;
                        this.b = arrayList2;
                    }
                }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptMDL());
            }
            videoInfo = null;
            if (!this.y.LIZIZ() && !this.p8 && !this.h8 && !this.y.LIZJ() && videoInfo != null && !TextUtils.isEmpty(videoInfo.getValueStr(15))) {
                arrayList = new ArrayList();
                arrayList.add(videoInfo.getValueStr(15));
            } else {
                arrayList = new ArrayList(this.rg.LJIIIZ);
            }
            C1C7B.LIZ(new Runnable(this, arrayList, arrayList2) { // from class: X.0IKJ
                public CallbackRunnable _d_p;
                public final ArrayList<String> a;
                public final ArrayList<String> b;
                public final WeakReference<C468760IJr> c;

                @Override // java.lang.Runnable
                public final void run() {
                    int missReason;
                    int missReason2;
                    C468760IJr c468760IJr = this.c.get();
                    if (c468760IJr != null && c468760IJr.o3.LIZIZ != 5) {
                        String str = c468760IJr.y.LIZ;
                        String str2 = c468760IJr.rg.LJI;
                        ArrayList<String> arrayList3 = this.b;
                        if (arrayList3 != null && arrayList3.size() > 0) {
                            for (int i = 0; i < this.b.size(); i++) {
                                String str3 = this.b.get(i);
                                long cacheFileSizeByFilePath = TTVideoEngine.getCacheFileSizeByFilePath(str3);
                                if (cacheFileSizeByFilePath == 0) {
                                    missReason2 = (int) TTVideoEngine.getMissReason(0, str3, str, str2);
                                } else {
                                    missReason2 = 0;
                                }
                                C0IK3 c0ik3 = c468760IJr.rg.LJFF;
                                if (c0ik3 != null) {
                                    c0ik3.sendMessage(Message.obtain(c0ik3, 10, (int) cacheFileSizeByFilePath, missReason2, str3));
                                }
                            }
                            return;
                        }
                        ArrayList<String> arrayList4 = this.a;
                        if (arrayList4 != null && arrayList4.size() > 0) {
                            for (int i2 = 0; i2 < this.a.size(); i2++) {
                                String str4 = this.a.get(i2);
                                long cacheFileSize = TTVideoEngine.getCacheFileSize(str4);
                                if (cacheFileSize == 0) {
                                    missReason = (int) TTVideoEngine.getMissReason(1, str4, str, str2);
                                } else {
                                    missReason = 0;
                                }
                                C0IK3 c0ik32 = c468760IJr.rg.LJFF;
                                if (c0ik32 != null) {
                                    c0ik32.sendMessage(Message.obtain(c0ik32, 10, (int) cacheFileSize, missReason, str4));
                                }
                            }
                        }
                    }
                }

                {
                    this.c = new WeakReference<>(this);
                    this.a = arrayList;
                    this.b = arrayList2;
                }
            }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptMDL());
        }
    }

    public final void LLFFF() {
        C0IKR c0ikr;
        IVideoModel iVideoModel;
        String dynamicType;
        boolean z;
        ArrayList arrayList = new ArrayList();
        VideoInfo videoInfoLIZ = C469000IKp.LIZ(this.y);
        if (this.y.LIZLLL()) {
            c0ikr = (C0IKR) this.y;
            iVideoModel = c0ikr.LJII;
        } else {
            c0ikr = null;
            iVideoModel = null;
        }
        if (iVideoModel == null) {
            dynamicType = "";
        } else {
            dynamicType = iVideoModel.getDynamicType();
        }
        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
        if (this.H2 > 0) {
            if (this.C2.getIntOption(17) == 1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = this.t4;
        }
        if (z && !TextUtils.isEmpty(dynamicType) && dynamicType.equals("segment_base")) {
            C0IKU c0iku = this.y;
            VideoInfo videoInfoLLILL = LLILL(c0iku.LIZIZ, VideoRef.TYPE_VIDEO, c0iku.LIZJ);
            Map<Integer, String> map = this.y.LIZJ;
            if (map == null) {
                map = new HashMap<>();
            }
            int videoRefInt = this.H6;
            if (videoRefInt == -1) {
                videoRefInt = iVideoModel.getVideoRefInt(230);
            }
            if (videoRefInt >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(videoRefInt);
                map.put(42, StringBuilderCache.release(sb));
            }
            VideoInfo videoInfoLLILL2 = LLILL(this.y.LIZIZ, VideoRef.TYPE_AUDIO, map);
            if (videoInfoLLILL != null) {
                arrayList.add(videoInfoLLILL);
                String valueStr = videoInfoLLILL.getValueStr(15);
                if (valueStr != null && c0ikr != null) {
                    c0ikr.LJIIJ.put(UGCMonitor.TYPE_VIDEO, valueStr);
                }
            }
            if (videoInfoLLILL2 != null) {
                arrayList.add(videoInfoLLILL2);
                String valueStr2 = videoInfoLLILL2.getValueStr(15);
                if (valueStr2 != null && c0ikr != null) {
                    c0ikr.LJIIJ.put("audio", valueStr2);
                }
                this.jc = videoInfoLLILL2.getValueInt(3);
                this.H7 = videoInfoLLILL2;
            }
            videoEngineInfos.setKey("usingUrlInfos");
            videoEngineInfos.setUrlInfos(arrayList);
            LLJJJJJIL(videoEngineInfos, true);
            return;
        }
        if (videoInfoLIZ == null) {
            return;
        }
        arrayList.add(videoInfoLIZ);
        videoEngineInfos.setKey("usingUrlInfos");
        videoEngineInfos.setUrlInfos(arrayList);
        LLJJJJJIL(videoEngineInfos, true);
    }

    public final void LLII() {
        int i;
        if (this.e == null) {
            return;
        }
        int i2 = this.L4;
        if (i2 == 0) {
            TTVideoEngineLog.i(LJ(), "HardwareBuffer render disable");
            return;
        }
        if (i2 == 1 && Build.VERSION.SDK_INT < 29) {
            TTVideoEngineLog.e(LJ(), "HardwareBuffer render unsupported");
            return;
        }
        if (this.M4 == 0 && (i = this.e9) != 20 && i != 22 && i != 23) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HardwareBuffer render unsupported, algType = ");
            sb.append(this.e9);
            TTVideoEngineLog.e(strLJ, StringBuilderCache.release(sb));
            return;
        }
        if (this.Xc != 0 && this.K4 != 0) {
            final int i3 = this.N4;
            RenderTrait renderTrait = new RenderTrait(this, i3) { // from class: X.0IN6
                public final String LIZ;
                public VideoSurface LIZIZ;
                public final WeakReference<C468760IJr> LIZJ;
                public final int LIZLLL;

                @Override // com.ss.ttm.player.RenderTrait
                public final void onClose() {
                    String str = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("close, videoSurface = ");
                    sb2.append(this.LIZIZ);
                    TTVideoEngineLog.i(str, StringBuilderCache.release(sb2));
                    if (this.LIZIZ != null) {
                        int i4 = this.LIZLLL;
                        if (i4 == 1 || i4 == 2) {
                            TTVideoEngineLog.i(this.LIZ, "detach gl context");
                            this.LIZIZ.detachGLContext();
                        }
                        this.LIZIZ = null;
                    }
                }

                @Override // com.ss.ttm.player.RenderTrait
                public final int onOpen() {
                    C468760IJr c468760IJr = this.LIZJ.get();
                    if (c468760IJr == null) {
                        TTVideoEngineLog.e(this.LIZ, "videoEngine invalid");
                        return -1;
                    }
                    this.LIZIZ = c468760IJr.Y8;
                    String str = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("open, videoSurface = ");
                    sb2.append(this.LIZIZ);
                    TTVideoEngineLog.i(str, StringBuilderCache.release(sb2));
                    VideoSurface videoSurface = this.LIZIZ;
                    if (videoSurface == null) {
                        return -1;
                    }
                    int i4 = this.LIZLLL;
                    if (i4 != 1 && i4 != 2) {
                        return 0;
                    }
                    int iAttachGLContext = videoSurface.attachGLContext();
                    String str2 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("attach gl context, ret = ");
                    sb3.append(iAttachGLContext);
                    TTVideoEngineLog.i(str2, StringBuilderCache.release(sb3));
                    return iAttachGLContext;
                }

                {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MyRenderTrait@0x");
                    sb2.append(Integer.toHexString(hashCode()));
                    String strRelease = StringBuilderCache.release(sb2);
                    this.LIZ = strRelease;
                    this.LIZJ = new WeakReference<>(this);
                    this.LIZLLL = i3;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("version = ");
                    sb3.append(0);
                    sb3.append(" videoEngine = ");
                    sb3.append(this);
                    sb3.append(" renderDirectly = ");
                    sb3.append(i3);
                    TTVideoEngineLog.i(strRelease, StringBuilderCache.release(sb3));
                }

                @Override // com.ss.ttm.player.RenderTrait
                public final int onDrawFrame(HardwareBuffer hardwareBuffer, int[] iArr, int i4) {
                    int i5;
                    try {
                        try {
                            C468760IJr c468760IJr = this.LIZJ.get();
                            if (c468760IJr != null && !c468760IJr.o3.LJIJJLI) {
                                VideoSurface videoSurface = this.LIZIZ;
                                if (videoSurface != null) {
                                    int i6 = i4 + c468760IJr.Z4;
                                    if (i6 != 0) {
                                        videoSurface.setIntOption(29, i6);
                                    }
                                    int iDrawFrame = this.LIZIZ.drawFrame(hardwareBuffer, iArr);
                                    int i7 = c468760IJr.Z4;
                                    if (i7 != 0) {
                                        this.LIZIZ.setIntOption(29, i7);
                                    }
                                    if ((iDrawFrame != 0 || ((i5 = this.LIZLLL) != 1 && i5 != 2)) && hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                                        hardwareBuffer.close();
                                    }
                                    return iDrawFrame;
                                }
                                TTVideoEngineLog.w(this.LIZ, "HardwareBuffer render failed");
                                if (hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                                    hardwareBuffer.close();
                                }
                                return -1;
                            }
                            TTVideoEngineLog.i(this.LIZ, "ignore HardwareBuffer render");
                            if (hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                                hardwareBuffer.close();
                            }
                            return 0;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.ttv11", "odrafra", "java/lang/Exception", ProfileManager.VERSION);
                            TTVideoEngineLog.e(this.LIZ, "HardwareBuffer render exp = " + e);
                            if (hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                                hardwareBuffer.close();
                            }
                            return -1;
                        }
                    } catch (Throwable th) {
                        if (hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                            hardwareBuffer.close();
                        }
                        throw th;
                    }
                }
            };
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set MyRenderTrait@0x");
            sb2.append(Integer.toHexString(renderTrait.hashCode()));
            TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
            this.e.setTraitObject(6, renderTrait);
            int i4 = this.N4;
            if (i4 != 1 && i4 != 2) {
                this.e.setIntOption(4028, 0);
            } else {
                this.e.setIntOption(4028, Math.max(1, this.P4));
            }
            this.e.setIntOption(56, 8);
            return;
        }
        String strLJ3 = LJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("HardwareBuffer render unavailable, renderType = ");
        sb3.append(this.K4);
        TTVideoEngineLog.e(strLJ3, StringBuilderCache.release(sb3));
    }

    public final void LLILII() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((HashMap) this.J7).entrySet()) {
            Object key = entry.getKey();
            C0ILS c0ils = (C0ILS) entry.getValue();
            if (key != null && c0ils != null) {
                HashMap map = new HashMap();
                map.put("url", key);
                map.put("ip", c0ils.LIZ);
                map.put("dns", c0ils.LIZIZ);
                map.put("dns_cache_open", Integer.valueOf(c0ils.LIZJ));
                map.put("server_dns_open", Integer.valueOf(c0ils.LIZLLL));
                map.put("url_desc", c0ils.LJ);
                if (this.y.LIZJ() && !TextUtils.isEmpty(this.g8)) {
                    map.put("gid", this.g8);
                }
                arrayList.add(map);
            }
        }
        if (!this.y.LIZJ()) {
            this.s7.LJIJ = arrayList;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final int getCurrentPlaybackTime() {
        C0IKE c0ike = this.o3;
        int i = c0ike.LIZIZ;
        int i2 = -1;
        if (i != 3) {
            if (this.O7 || i == 4) {
                i2 = this.V;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("state not correct return:");
                sb.append(this.o3.LIZIZ);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            return i2;
        }
        int i3 = this.n;
        if ((i3 == 1 || i3 == 2 || this.f1605J) && !c0ike.LJIJJLI) {
            if (this.L) {
                int i4 = c0ike.LJII;
                if (i4 <= 0) {
                    return -1;
                }
                return i4;
            }
            if (LIZIZ(663, this.ce ? 1 : 0) != 1 && this.pd.LIZ(true)) {
                if (!this.pd.LJIIJ(151, LIZIZ(950, (int) this.ie))) {
                    return -1;
                }
                this.pd.LIZLLL.setDataPosition(0);
                return this.pd.LIZLLL.readInt();
            }
            return LJJIJIIJIL();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("playbackstate not correct return:");
            sb2.append(this.n);
            TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
        }
        return -1;
    }

    @Override // X.InterfaceC2178721A8l
    public final C469020IKr getVideoFormatInfo() {
        C469020IKr c469020IKr = new C469020IKr();
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            String stringOption = mediaPlayer.getStringOption(516);
            if (!TextUtils.isEmpty(stringOption)) {
                if (stringOption.indexOf("mp4") > 0) {
                    c469020IKr.LIZ = "mp4";
                } else {
                    int iIndexOf = stringOption.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (iIndexOf < 0) {
                        c469020IKr.LIZ = stringOption;
                    } else {
                        c469020IKr.LIZ = stringOption.substring(0, iIndexOf);
                    }
                }
            }
            c469020IKr.LIZIZ = this.e.getLongOption(171, 0L);
            c469020IKr.LIZJ = this.e.getIntOption(157, -1);
            c469020IKr.LIZLLL = this.e.getIntOption(403, -1);
            c469020IKr.LJ = this.e.getVideoWidth();
            c469020IKr.LJFF = this.e.getVideoHeight();
            c469020IKr.LJI = this.e.getIntOption(555, -1);
            c469020IKr.LJII = this.e.getFloatOption(151, 0.0f);
            c469020IKr.LJIIIIZZ = this.e.getIntOption(158, -1);
            c469020IKr.LJIIIZ = this.e.getIntOption(402, -1);
            c469020IKr.LJIIJ = this.e.getIntOption(553, -1);
            c469020IKr.LJIIJJI = this.e.getIntOption(554, -1);
        }
        return c469020IKr;
    }

    @Override // X.InterfaceC2178721A8l
    public final void stop() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.Yf.clear();
        this.Zf = null;
        C0IKE c0ike = this.o3;
        c0ike.LJIJJ = false;
        this.K8 = false;
        this.a9 = false;
        c0ike.LJIJI = false;
        c0ike.LJIJJLI = true;
        this.H9 = 0;
        this.C2.remove(652);
        this.U7 = 0;
        this.C2.remove(24);
        this.V7 = 0;
        this.C2.remove(25);
        this.y8 = false;
        this.C2.remove(984);
        this.z8 = false;
        this.C2.remove(4022);
        if (this.pd.LIZ(false)) {
            this.pd.LIZJ(3);
        } else {
            LJJLJ();
        }
    }

    public final void LJJJJLL() {
        if (PlayerSettingCenter.getEngineInstanceCountReport()) {
            TTVideoEngineMonitor.getInstance(this.d).stopObserve(this.ge);
        } else {
            TTVideoEngineMonitor tTVideoEngineMonitor = this.u7;
            if (tTVideoEngineMonitor != null) {
                tTVideoEngineMonitor.stopObserve(this.ge);
            }
        }
        C468940IKj c468940IKjLIZIZ = C468940IKj.LIZIZ();
        TTVideoEngine tTVideoEngine = this.bg;
        if (tTVideoEngine == null) {
            c468940IKjLIZIZ.getClass();
        } else {
            ((ConcurrentHashMap) c468940IKjLIZIZ.LIZ).remove(Integer.valueOf(tTVideoEngine.hashCode()));
        }
        C437510Gyw.LIZJ(this.d);
        LLJJJIL();
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            C0IO8 c0io8 = c0ikn.LIZLLL;
            C0IO8.LJI(c0io8.LIZIZ, new ARunnableS150S0200000_11(c0io8, c0ikn.LJI, 23));
        }
        this.U8.LIZIZ();
        this.S8 = null;
        this.i8 = null;
        this.h8 = false;
        this.za = null;
        this.Aa = null;
        this.Ba = null;
        this.ud = null;
        this.C4 = false;
        this.B4 = false;
        this.i6 = false;
        this.fe = 0;
        this.qg.onRelease();
        if (this.P3) {
            int i = this.V3;
            if (this.pd.LIZIZ()) {
                this.pd.LJII(427, i, 0, null);
            } else {
                this.h7.onVideoEngineAutoReleased(this.bg, i);
            }
        }
        C0INU c0inu = this.Yd;
        if (c0inu != null) {
            c0inu.LIZLLL();
            this.Yd = null;
        }
        this.o3.LIZIZ = 5;
        C468840IJz c468840IJz = this.pd;
        Lock lock = c468840IJz.LIZJ;
        if (lock != null) {
            ((ReentrantLock) lock).lock();
            List<Condition> list = c468840IJz.LJIIIIZZ;
            if (list != null && !((ArrayList) list).isEmpty()) {
                for (int i2 = 0; i2 < ((ArrayList) c468840IJz.LJIIIIZZ).size(); i2++) {
                    ((Condition) ((ArrayList) c468840IJz.LJIIIIZZ).get(i2)).signalAll();
                }
                ((ArrayList) c468840IJz.LJIIIIZZ).clear();
            }
            HandlerC468790IJu handlerC468790IJu = c468840IJz.LIZIZ;
            if (handlerC468790IJu != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerC468790IJu, null);
                Looper looper = c468840IJz.LIZIZ.getLooper();
                if (!c468840IJz.LJIIJ || !c468840IJz.LJIIJJI) {
                    ThreadMethodProxy.quit(looper);
                }
                c468840IJz.LIZIZ = null;
            }
            ((ReentrantLock) c468840IJz.LIZJ).unlock();
        }
        if (PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
            this.y2.LIZLLL();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0096, code lost:
    
        if (LIZIZ(com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow.ID, r7.L8) > 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZZI() throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJJZZI():void");
    }

    public final void LJZ() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset, this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.o3.LJIJJ = false;
        this.f1605J = false;
        this.K8 = false;
        this.Rb = false;
        C2181731AKa c2181731AKa = this.p4;
        if (c2181731AKa != null) {
            c2181731AKa.LIZ = 0.0f;
            c2181731AKa.LIZIZ = 0.0f;
            c2181731AKa.LIZJ = 0;
        }
        ((ConcurrentHashMap) this.c7).clear();
        LLIIIZ(6, true);
        if (this.e != null) {
            if (this.o3.LJFF == 1 && LIZIZ(977, this.Ze) == -1) {
                LLLFF(null, 0L, false);
            }
            if (this.o3.LJ == 1 && this.w9 && this.Y8 != null) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ2 = LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("disable sr while _ShutdownOldSource = ");
                    sb2.append(this.o3.LJ);
                    TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                }
                LLIZLLLIL(0, -7880);
            }
            if (this.U4 && this.V4 == 1) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i(LJ(), "disable aes boost while _ShutdownOldSource");
                }
                LLIZ(0);
            }
            C0IKQ c0ikq = this.c9;
            VideoSurface videoSurface = this.Y8;
            boolean z = this.o3.LJIILJJIL;
            Iterator<InterfaceC469050IKu> it = c0ikq.LIZ.values().iterator();
            while (it.hasNext()) {
                it.next().LIZ(videoSurface, z);
            }
            VideoSurface videoSurface2 = this.Y8;
            if (videoSurface2 != null) {
                videoSurface2.pause(false);
            }
            this.e.reset();
            LJJIII();
        }
        C0IKE c0ike = this.o3;
        c0ike.LJIJ = false;
        c0ike.LJIILJJIL = false;
        this.R7 = false;
        this.S7 = false;
        this.r4 = false;
        c0ike.LJIIZILJ = false;
        c0ike.LIZ = 0;
        this.P = false;
        this.s7.LJJJJZ();
        this.v8 = true;
        this.S = true;
        this.O7 = false;
        this.Zd = 0;
        this.y7 = -1L;
        this.z7 = -1L;
        this.ub = -1;
        this.vb = -1;
        this.wb = -1L;
        this.Y9 = null;
        DefaultABRModule defaultABRModule = this.Pb;
        if (defaultABRModule != null) {
            defaultABRModule.release();
            this.Pb = null;
        }
        this.Re = null;
        this.qa = false;
        this.H6 = -1;
        this.C2.remove(675);
        this.x1 = 0L;
        this.G7 = 0L;
        this.Se = 0;
        this.ra = 0L;
        this.td = 0L;
        this.og = 0;
        this.pg = 0;
        this.ag = new CopyOnWriteArraySet();
    }

    public final void LLJLILLLLZIIL() {
        int i;
        this.e.setIntOption(59, this.o3.LJFF);
        if (this.Q5 == 1) {
            this.e.setFloatOption(303, this.R5);
            this.e.setFloatOption(304, this.S5);
            this.e.setFloatOption(306, this.U5);
            this.e.setFloatOption(305, this.T5);
            this.e.setIntOption(643, this.a6);
            this.e.setFloatOption(644, this.V5);
            this.e.setFloatOption(645, this.X5);
            this.e.setFloatOption(646, this.W5);
            this.e.setFloatOption(1151, this.Y5);
            this.e.setFloatOption(1152, this.Z5);
            this.e.setFloatOption(1153, this.b6);
            this.e.setFloatOption(1154, this.c6);
            this.e.setFloatOption(1155, this.d6);
            this.e.setFloatOption(1156, this.e6);
            this.e.setFloatOption(1157, this.f6);
            this.e.setIntOption(1159, this.g6);
            this.e.setIntOption(1160, this.h6);
            this.e.setStringOption(1158, this.j6);
            this.e.setStringOption(1161, this.k6);
            this.e.setStringOption(1162, this.l6);
        }
        this.e.setIntOption(224, this.ve);
        this.e.setIntOption(302, this.Q5);
        this.e.setIntOption(370, this.C6);
        this.e.setIntOption(570, this.we);
        this.e.setIntOption(855, this.F4);
        MediaPlayer mediaPlayer = this.e;
        int i2 = 0;
        if (this.g1 && this.x8) {
            i = 0;
        } else {
            i = 1;
        }
        mediaPlayer.setIntOption(196, i);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pre decode auto pause : ");
            sb.append(this.x8);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read cache mode : ");
            sb2.append(this.g1);
            sb2.append(" start time skip: ");
            sb2.append(this.R8);
            TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
        }
        MediaPlayer mediaPlayer2 = this.e;
        if (!this.g1) {
            i2 = this.vd;
        }
        mediaPlayer2.setIntOption(289, i2);
        this.e.setIntOption(290, this.wd);
        this.e.setIntOption(1013, this.R8);
        if (this.xd > 0) {
            TTVideoEngineLog.i(LJ(), "buffer threshold enable");
            this.e.setIntOption(296, 1);
            this.e.setIntOption(294, this.xd);
            this.e.setIntOption(295, this.yd);
        }
    }

    public final void LLJLL() {
        int i;
        this.e.setIntOption(59, this.o3.LJFF);
        this.G2.LIZIZ(1, this.C2.LIZIZ());
        this.e.setIntOption(59, this.o3.LJFF);
        if (this.C2.getIntOption(329) == 1) {
            this.e.setFloatOption(303, this.C2.getFloatOption(325));
            this.e.setFloatOption(304, this.C2.getFloatOption(326));
            this.e.setFloatOption(306, this.C2.getFloatOption(328));
            this.e.setFloatOption(305, this.C2.getFloatOption(327));
            this.e.setIntOption(643, this.C2.getIntOption(343));
            this.e.setFloatOption(644, this.C2.getFloatOption(345));
            this.e.setFloatOption(645, this.C2.getFloatOption(344));
            this.e.setFloatOption(646, this.C2.getFloatOption(346));
            this.e.setFloatOption(1151, this.C2.getFloatOption(348));
            this.e.setFloatOption(1152, this.C2.getFloatOption(349));
            this.e.setFloatOption(1153, this.C2.getFloatOption(350));
            this.e.setFloatOption(1154, this.C2.getFloatOption(351));
            this.e.setFloatOption(1155, this.C2.getFloatOption(352));
            this.e.setFloatOption(1156, this.C2.getFloatOption(353));
            this.e.setFloatOption(1157, this.C2.getFloatOption(354));
            this.e.setIntOption(1159, this.C2.getIntOption(356));
            this.e.setIntOption(1160, this.C2.getIntOption(357));
            this.e.setStringOption(1158, this.C2.getStringOption(355));
            this.e.setStringOption(1161, this.C2.getStringOption(360));
            this.e.setStringOption(1162, this.C2.getStringOption(361));
        }
        MediaPlayer mediaPlayer = this.e;
        int i2 = 0;
        if (this.g1 && this.x8) {
            i = 0;
        } else {
            i = 1;
        }
        mediaPlayer.setIntOption(196, i);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pre decode auto pause : ");
            sb.append(this.x8);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read cache mode : ");
            sb2.append(this.g1);
            sb2.append(" start time skip: ");
            sb2.append(this.R8);
            TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
        }
        MediaPlayer mediaPlayer2 = this.e;
        if (!this.g1) {
            i2 = this.vd;
        }
        mediaPlayer2.setIntOption(289, i2);
        this.e.setIntOption(290, this.wd);
        this.e.setIntOption(1013, this.R8);
        if (this.xd > 0) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "buffer threshold enable");
            }
            this.e.setIntOption(296, 1);
            this.e.setIntOption(294, this.xd);
            this.e.setIntOption(295, this.yd);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final String getAPIString() {
        int iLIZ;
        boolean z;
        String stringOption;
        String strLIZIZ = C469000IKp.LIZIZ(this.y);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            try {
                iLIZ = C0INJ.LIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "gapistr", "java/lang/Exception", ProfileManager.VERSION);
                iLIZ = 0;
            }
            StringBuilder sb = new StringBuilder(strLIZIZ);
            sb.append(String.format("&method=%d", Integer.valueOf(iLIZ)));
            if (!TextUtils.isEmpty(this.Re)) {
                sb.append(String.format("&%s=%s", "force_codec", this.Re));
            }
            String string = sb.toString();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("api string from fallback api:");
                sb2.append(string);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb2));
            }
            return string;
        }
        if (this.e7 != null) {
            HashMap map = new HashMap();
            boolean zTryLoadPlayerPlugin = MediaPlayerWrapper.tryLoadPlayerPlugin();
            String value = TTPlayerConfiger.getValue(14, "");
            if (this.H2 > 0) {
                if (this.C2.getIntOption(17) == 1) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = this.t4;
            }
            if (zTryLoadPlayerPlugin) {
                if (z) {
                    map.put("format_type", "dash");
                }
                if (this.H2 > 0) {
                    stringOption = this.C2.getStringOption(1000);
                } else {
                    stringOption = this.s4;
                }
                if (stringOption.equals("bytevc2")) {
                    map.put("codec_type", "4");
                } else if (stringOption.equals("bytevc1")) {
                    map.put("codec_type", "3");
                }
            } else {
                this.o3.LJFF = 0;
            }
            if (this.g == 2 && LIZIZ(34, this.Z7) == 2) {
                map.put("format_type", "mpd");
            }
            if (LIZIZ(312, this.T9 ? 1 : 0) != 1 && !this.o3.LJIIZILJ) {
                this.r4 = false;
            } else {
                this.r4 = true;
                map.put("ssl", ProfileManager.VERSION);
            }
            map.put("player_version", value);
            if (this.Bd > 1) {
                map.put("barragemask", ProfileManager.VERSION);
            }
            map.put("cdn_type", String.valueOf(this.rg.LJIILLIIL(301)));
            C0IT3.LIZ().getClass();
            if (!TextUtils.isEmpty(this.Re)) {
                map.put("force_codec", this.Re);
            }
            Map<String, String> playerAbility = TTVideoEngine.getPlayerAbility(this.g);
            if (this.dg && !playerAbility.isEmpty()) {
                try {
                    map.put("TtPlayerSdkOptions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(playerAbility)));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.tt.ttv1", "gapistr", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
            TTVideoEngineLog.i(LJ(), map.toString());
            String strApiForFetcher = this.e7.apiForFetcher(map, C469000IKp.LIZJ(this.y));
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("api string from apiForFetcher:");
                sb3.append(strApiForFetcher);
                TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb3));
            }
            return strApiForFetcher;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ() {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJJIIZ():void");
    }

    public final void LLI() {
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn == null) {
            return;
        }
        c2378381Hwn.LJJZZI(97, this.te ? 1 : 0);
        this.s7.LJJZZI(93, this.Jc);
        this.s7.LJJZZI(94, this.Kc);
        this.s7.LJJZZI(55, this.wc);
        this.s7.LJJZZI(96, C0IOV.LIZ.LJIILJJIL() ? 1 : 0);
        int i = EngineGlobalConfig.getInstance().LJI;
        int i2 = this.Tc;
        if (i2 > 0 || i > 0) {
            C2378381Hwn c2378381Hwn2 = this.s7;
            if (i2 > 0) {
                i = i2;
            }
            c2378381Hwn2.LJIJ("bytevc1_decoder_opt", Integer.valueOf(i));
        }
        int i3 = this.g5;
        if (i3 > 0) {
            this.s7.LJIJ("open_voice_early", Integer.valueOf(i3));
        }
        int i4 = this.fa;
        if (i4 > 0) {
            this.s7.LJIJ("mask_delay_loading", Integer.valueOf(i4));
        }
        int i5 = this.ha;
        if (i5 > 0) {
            this.s7.LJIJ("mask_range_req", Integer.valueOf(i5));
        }
        int i6 = this.Fe;
        if (i6 > 0) {
            this.s7.LJIJ("preload_gear", Integer.valueOf(i6));
        }
        if (this.y8) {
            this.s7.LJIJ("pre_decode", 1);
        }
        int i7 = this.cf;
        if (i7 > 0) {
            this.s7.LJIJ("async_res", Integer.valueOf(i7));
        }
        int i8 = this.df;
        if (i8 > 0) {
            this.s7.LJIJ("a_directbuf", Integer.valueOf(i8));
        }
        int i9 = this.rf;
        if (i9 > 0) {
            this.s7.LJIJ("auto_disconnect_cpu", Integer.valueOf(i9));
        }
        int i10 = this.nf;
        if (i10 > 0) {
            this.s7.LJIJ("v_2nd_frame", Integer.valueOf(i10));
        }
        int i11 = this.of;
        if (i11 > 0) {
            this.s7.LJIJ("giveback_codec_early", Integer.valueOf(i11));
        }
        int i12 = this.wf;
        if (i12 > 0) {
            this.s7.LJIJ("query_adapt_playback", Integer.valueOf(i12));
        }
        int i13 = this.Bf;
        if (i13 > 0) {
            this.s7.LJIJ("codecpool_extend", Integer.valueOf(i13));
        }
        int i14 = this.Df;
        if (i14 > 0) {
            this.s7.LJIJ("opti_hwdec2swdec", Integer.valueOf(i14));
        }
        int i15 = this.Ze;
        if (i15 > 0) {
            this.s7.LJIJ("codec_surface_reuse", Integer.valueOf(i15));
        }
        if (this.t5 > 0) {
            this.s7.LJIJ("decoder_drop", 2);
        } else if (this.s5 > 0) {
            this.s7.LJIJ("decoder_drop", 1);
        }
        if (1 == this.y5) {
            this.s7.LJIJ("hw_decoder_drop", 3);
        } else if (1 == this.C5) {
            this.s7.LJIJ("hw_decoder_drop", 1);
        } else if (1 == this.D5) {
            this.s7.LJIJ("hw_decoder_drop", 2);
        }
        int i16 = this.I5;
        if (i16 > 0) {
            this.s7.LJIJ("skip_audio_out", Integer.valueOf(i16));
        }
        int i17 = this.Cd;
        if (i17 > 0) {
            this.s7.LJIJ("ai_barrage", Integer.valueOf(i17));
        }
        if (this.We > 0) {
            this.s7.LJIJ("precise_pause", 1);
        }
        if (this.Wc > 0) {
            this.s7.LJIJ("pre_demux", 1);
        }
        int i18 = this.Dc;
        if (i18 > 0) {
            this.s7.LJIJ("demux_nonblock_read", Integer.valueOf(i18));
        }
        int i19 = this.Ve;
        if (i19 > 0) {
            this.s7.LJIJ("av_interlaced_check", Integer.valueOf(i19));
        }
        int i20 = this.sb;
        if (i20 > 0) {
            this.s7.LJIJ("clear_mdl_cache", Integer.valueOf(i20));
        }
        int i21 = this.ja;
        if (i21 > 0) {
            this.s7.LJIJ("xHEAAC_audio_support", Integer.valueOf(i21));
        }
        int i22 = this.zc;
        if (i22 > 0) {
            this.s7.LJIJ(" no_buffer_update", Integer.valueOf(i22));
        }
        int i23 = this.ke;
        if (i23 > 0) {
            this.s7.LJIJ("query_win", Integer.valueOf(i23));
        }
        int i24 = this.f1604me;
        if (i24 > 0) {
            this.s7.LJIJ("mediacodec_async", Integer.valueOf(i24));
        }
        if (this.mb && this.nb) {
            this.s7.LJIJ("force_disable_oes_render", 1);
        }
        if (this.Xc > 0) {
            this.s7.LJIJ("bytevc2_opt", 1);
        }
        if (this.Yc > 0) {
            this.s7.LJIJ("audiomem_intergration", 1);
        }
        if (this.Zc > 0) {
            this.s7.LJIJ("lower_buffering_capacity", 1);
        }
        if (this.ad > 0) {
            this.s7.LJIJ("downgrade_asynccodec", 1);
        }
        if (this.bd > 0) {
            this.s7.LJIJ("mediacodec_sync_clode", 1);
        }
        if (this.cd > 0) {
            this.s7.LJIJ("seek_buffering", 1);
        }
        if (this.qf > 0) {
            this.s7.LJIJ("async_set_surface", 1);
        }
        int i25 = this.q4;
        if (i25 > 0) {
            this.s7.LJIJ("cache", Integer.valueOf(i25));
        }
        if (PlayerSettingCenter.getCcv2()) {
            if (this.y2.LIZIZ(42027, 0) > 0) {
                this.s7.LJIJ("out_thread_optimize", 1);
            }
        } else {
            C435030Guw c435030Guw = this.eg;
            if (c435030Guw != null && c435030Guw.LIZIZ(42027, 0) > 0) {
                this.s7.LJIJ("out_thread_optimize", 1);
            }
        }
        if (C469000IKp.LIZLLL(this.y) != null && C469000IKp.LIZLLL(this.y).getVideoRefBool(253)) {
            this.s7.LJIJ("mb_refactor", 1);
        }
    }

    public final void LLIILZL() {
        MediaPlayer mediaPlayer = this.e;
        if (this.s7 != null && mediaPlayer != null && !this.o3.LJIILJJIL) {
            if (LIZIZ(1301, this.ga) > 0) {
                this.s7.LJIJ("mask_loader", Integer.valueOf(LIZIZ(1301, this.ga)));
            }
            this.s7.LJIJ("change_rec_buf_speed", Integer.valueOf(LIZIZ(990, this.mf)));
            this.s7.LJIJ("reuse_codec", Integer.valueOf(mediaPlayer.getIntOption(1042, -1)));
            this.s7.LJIJ("mc_monitor", Integer.valueOf(LIZIZ(1111, this.yf)));
            this.s7.LJIJ("create_audiotrack_early", Integer.valueOf(LIZIZ(1110, this.Ef)));
            long longOption = mediaPlayer.getLongOption(68, -1L);
            this.s7.LJJLIIIJILLIZJL(1, longOption);
            C2378381Hwn c2378381Hwn = this.s7;
            long longOption2 = mediaPlayer.getLongOption(69, -1L);
            C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
            if (c2378391Hwo != null) {
                c2378391Hwo.LJJLIIIJLJLI = longOption2;
            }
            C2378381Hwn c2378381Hwn2 = this.s7;
            long longOption3 = mediaPlayer.getLongOption(70, -1L);
            C2378391Hwo c2378391Hwo2 = c2378381Hwn2.LIZIZ;
            if (c2378391Hwo2 != null) {
                c2378391Hwo2.LJJLIIJ = longOption3;
            }
            C2378381Hwn c2378381Hwn3 = this.s7;
            long longOption4 = mediaPlayer.getLongOption(267, -1L);
            C2378391Hwo c2378391Hwo3 = c2378381Hwn3.LIZIZ;
            if (c2378391Hwo3 != null) {
                c2378391Hwo3.LJJLIL = longOption4;
            }
            C2378381Hwn c2378381Hwn4 = this.s7;
            long longOption5 = mediaPlayer.getLongOption(268, -1L);
            C2378391Hwo c2378391Hwo4 = c2378381Hwn4.LIZIZ;
            if (c2378391Hwo4 != null) {
                c2378391Hwo4.LJJLJ = longOption5;
            }
            C2378381Hwn c2378381Hwn5 = this.s7;
            long longOption6 = mediaPlayer.getLongOption(269, -1L);
            C2378391Hwo c2378391Hwo5 = c2378381Hwn5.LIZIZ;
            if (c2378391Hwo5 != null) {
                c2378391Hwo5.LJJLJLI = longOption6;
            }
            C2378381Hwn c2378381Hwn6 = this.s7;
            long longOption7 = mediaPlayer.getLongOption(75, -1L);
            C2378391Hwo c2378391Hwo6 = c2378381Hwn6.LIZIZ;
            if (c2378391Hwo6 != null) {
                c2378391Hwo6.LJJLL = longOption7;
            }
            C2378381Hwn c2378381Hwn7 = this.s7;
            long longOption8 = mediaPlayer.getLongOption(76, -1L);
            C2378391Hwo c2378391Hwo7 = c2378381Hwn7.LIZIZ;
            if (c2378391Hwo7 != null) {
                c2378391Hwo7.LJJZ = longOption8;
            }
            if (C2378381Hwn.LLL != 1 || !PlayerSettingCenter.getEventDegradeForColdBoot()) {
                C2378381Hwn c2378381Hwn8 = this.s7;
                long longOption9 = mediaPlayer.getLongOption(77, -1L);
                C2378391Hwo c2378391Hwo8 = c2378381Hwn8.LIZIZ;
                if (c2378391Hwo8 != null) {
                    c2378391Hwo8.LJJZZI = longOption9;
                }
            }
            C2378381Hwn c2378381Hwn9 = this.s7;
            long longOption10 = mediaPlayer.getLongOption(78, -1L);
            C2378391Hwo c2378391Hwo9 = c2378381Hwn9.LIZIZ;
            if (c2378391Hwo9 != null) {
                c2378391Hwo9.LJJZZIII = longOption10;
            }
            C2378381Hwn c2378381Hwn10 = this.s7;
            String stringOption = mediaPlayer.getStringOption(71);
            if (c2378381Hwn10.LIZIZ != null && !TextUtils.isEmpty(stringOption)) {
                c2378381Hwn10.LIZIZ.LJLLL = stringOption;
            }
            this.s7.LJJIFFI(1, mediaPlayer.getLongOption(156, -1L));
            this.s7.LJJIFFI(0, mediaPlayer.getLongOption(155, -1L));
            this.s7.LJJII(1, mediaPlayer.getLongOption(163, -1L));
            this.s7.LJJII(0, mediaPlayer.getLongOption(162, -1L));
            long longOption11 = mediaPlayer.getLongOption(210, -1L);
            C2378381Hwn c2378381Hwn11 = this.s7;
            C2378391Hwo c2378391Hwo10 = c2378381Hwn11.LIZIZ;
            if (c2378391Hwo10 != null && c2378391Hwo10.LLLZLZ <= 0) {
                c2378391Hwo10.LLLZLZ = longOption11;
            }
            if (longOption > 0) {
                c2378381Hwn11.LJJLIIIJ(longOption);
            }
            long longOption12 = mediaPlayer.getLongOption(622, -1L);
            if (longOption12 > 0) {
                this.s7.LJJLIIIJJI(1, longOption12);
            }
            long longOption13 = mediaPlayer.getLongOption(623, -1L);
            if (longOption13 > 0) {
                this.s7.LJLIIL(66, longOption13);
            }
            this.s7.LJLIIL(67, mediaPlayer.getLongOption(620, -1L));
            this.s7.LJLIIL(68, mediaPlayer.getLongOption(624, -1L));
            this.s7.LJLIIL(78, mediaPlayer.getLongOption(621, -1L));
            this.s7.LJLIIL(69, mediaPlayer.getLongOption(625, -1L));
            this.s7.LJLIIL(70, mediaPlayer.getLongOption(626, -1L));
            this.s7.LJLIIL(71, mediaPlayer.getLongOption(627, -1L));
            this.s7.LJLIIL(72, mediaPlayer.getLongOption(629, -1L));
            this.s7.LJLIIL(73, mediaPlayer.getLongOption(631, -1L));
            this.s7.LJLIIL(74, mediaPlayer.getLongOption(630, -1L));
            this.s7.LJLIIL(75, mediaPlayer.getLongOption(632, -1L));
            this.s7.LJLIIL(76, longOption11);
            this.s7.LJLIIL(77, mediaPlayer.getLongOption(628, -1L));
            this.s7.LJLIIL(87, mediaPlayer.getLongOption(822, -1L));
            this.s7.LJLIIL(88, mediaPlayer.getLongOption(307, -1L));
            this.s7.LJLIIL(120, mediaPlayer.getLongOption(583, -1L));
            this.s7.LJLIIL(BuildConfig.VERSION_CODE, mediaPlayer.getLongOption(588, -1L));
            this.s7.LJLIIL(122, mediaPlayer.getLongOption(584, -1L));
            this.s7.LJLIIL(123, mediaPlayer.getLongOption(589, -1L));
            this.s7.LJLIIL(124, mediaPlayer.getLongOption(585, -1L));
            this.s7.LJLIIL(125, mediaPlayer.getLongOption(590, -1L));
        }
    }

    /* JADX WARN: Type inference failed for: r0v91, types: [X.0IKx, com.ss.texturerender.TextureRenderLog$OnLogListenerExt] */
    public final void LLLFFI() {
        int i;
        int i2;
        TTVideoEngineLog.i(LJ(), "[SRLog]setupTextureRender");
        int i3 = 0;
        this.Se = 0;
        this.X8 = TextureRenderManager.getManager();
        TTVideoEngineLog.i(LJ(), "get texture renderer start");
        TextureRenderManager textureRenderManager = this.X8;
        if (textureRenderManager == null) {
            this.V8 = 0;
            TTVideoEngineLog.e(LJ(), "couldn't get rendererManager");
            return;
        }
        textureRenderManager.setContext(this.d);
        if (Eg == null) {
            ?? r0 = new TextureRenderLog.OnLogListenerExt() { // from class: X.0IKx
                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void d(String str, String str2) {
                    TTVideoEngineLog.d(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void e(String str, String str2) {
                    TTVideoEngineLog.e(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void i(String str, String str2) {
                    TTVideoEngineLog.i(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void k(String str, String str2) {
                    TTVideoEngineLog.k(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void t(String str, String str2) {
                    TTVideoEngineLog.t(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void w(String str, String str2) {
                    TTVideoEngineLog.w(str, str2);
                }
            };
            Eg = r0;
            TextureRenderLog.setOnLogListenerExt(0, r0);
        }
        int i4 = this.mg;
        if (i4 >= 0) {
            this.X8.setVRDeviceType(i4);
        }
        if (EngineGlobalConfig.getInstance().LJIIIIZZ > 0) {
            this.X6 = 1;
        }
        if (EngineGlobalConfig.getInstance().LJIJJLI > 0) {
            this.X6 = 1;
            this.y9 = false;
        }
        boolean z = this.o3.LJIL;
        this.w9 = z;
        EffectConfig effectConfig = new EffectConfig();
        C0IKQ c0ikq = this.c9;
        if (c0ikq != null) {
            this.A9 = c0ikq.LIZ(effectConfig);
        }
        if (this.I9.isEmpty() && this.A9) {
            if (z && this.y9) {
                effectConfig.setEffectOpen(5, 1);
            }
            if (!this.X8.isEffectAvailable(effectConfig, 0)) {
                if (z) {
                    this.o3.LJIL = false;
                    return;
                }
                return;
            }
        } else if (this.I9.isEmpty() && z && this.y9 && !this.X8.isSRRenderAvaiable(0)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[SRLog]sr instance not exist, useSR:");
                sb.append(z);
                sb.append(", asyncInitSR:");
                sb.append(this.y9);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            this.o3.LJIL = false;
            this.D9.LJII(2, -7877);
            return;
        }
        if (this.z9 == 1 && z && this.y9 && !this.X8.isSRRenderAvaiable(0)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "[SRLog]sr instance not exist, async init");
            }
            this.A9 = false;
            this.o3.LJIL = false;
            this.D9.LJII(2, -7877);
            this.w9 = true;
            z = false;
        } else {
            this.y9 = false;
            this.A9 = false;
            if (this.X8.isSRRenderAvaiable(0) && (this.o3.LJIL || this.w9)) {
                this.w9 = true;
                z = true;
            }
        }
        VideoSurface videoSurfaceLLJJ = LLJJ(z);
        if (videoSurfaceLLJJ == null) {
            this.V8 = 0;
            this.b9 = this.X8.getTextureError();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("genOffscreenSurface failed = ");
                sb2.append(this.b9);
                TTVideoEngineLog.e(strLJ2, StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        videoSurfaceLLJJ.ignoreSRResolutionCheck(this.x9);
        LLL(videoSurfaceLLJJ);
        videoSurfaceLLJJ.setOnErrorListenerExt(new VideoSurface.OnErrorListenerExt() { // from class: X.0IKh
            @Override // com.ss.texturerender.VideoSurface.OnErrorListenerExt
            public final void onError(int i5, int i6, String str) {
                int i7;
                super.onError(i5, i6, str);
                C468760IJr c468760IJr = this.LIZ;
                c468760IJr.Se = i5;
                c468760IJr.b9 = str;
                if (c468760IJr.LIZIZ(1504, c468760IJr.Z6) > 0) {
                    Error error = new Error("kTTVideoErrorTextureRender", -8000, i5);
                    if (this.LIZ.pd.LIZIZ()) {
                        this.LIZ.pd.LJII(409, 0, 0, error);
                    } else {
                        this.LIZ.h7.onError(error);
                    }
                }
                if (i5 != 1) {
                    if (i5 == 2) {
                        i7 = -7895;
                    } else {
                        return;
                    }
                } else {
                    i7 = -7896;
                }
                this.LIZ.D9.LJII(2, i7);
            }
        });
        videoSurfaceLLJJ.setIntOption(34, this.J6);
        videoSurfaceLLJJ.setIntOption(176, this.S4);
        videoSurfaceLLJJ.setIntOption(179, this.X4);
        videoSurfaceLLJJ.setIntOption(178, this.Y4);
        videoSurfaceLLJJ.setIntOption(181, this.vg);
        videoSurfaceLLJJ.setIntOption(182, this.zg);
        videoSurfaceLLJJ.setIntOption(183, this.yg);
        if (LIZIZ(4009, this.K6) > 0) {
            if (this.o3.LJFF <= 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            videoSurfaceLLJJ.setIntOption(116, i2);
        }
        if (LIZIZ(4010, this.L6) > 0) {
            if (this.o3.LJFF <= 0) {
                i = 1;
            } else {
                i = 0;
            }
            videoSurfaceLLJJ.setIntOption(117, i);
        }
        videoSurfaceLLJJ.setNoRenderListener(new VideoSurface.OnNoRenderListener() { // from class: X.0ILK
            @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
            public final void onNoRenderEnd(int i5) {
                C2378381Hwn c2378381Hwn = this.LIZ.s7;
                if (c2378381Hwn != null) {
                    c2378381Hwn.LIZ(0);
                }
            }

            @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
            public final void onNoRenderStart(int i5) {
                int i6;
                C2378381Hwn c2378381Hwn = this.LIZ.s7;
                if (c2378381Hwn != null) {
                    if (i5 != 0) {
                        i6 = 2;
                    } else {
                        i6 = 1;
                    }
                    c2378381Hwn.LIZIZ(0, i6);
                }
            }
        });
        videoSurfaceLLJJ.setOnSetSurfaceListener(new VideoSurface.OnSetSurfaceListener() { // from class: X.0IL5
            @Override // com.ss.texturerender.VideoSurface.OnSetSurfaceListener
            public final int onSetSurface(VideoSurface videoSurface, Surface surface) {
                C468760IJr c468760IJr = this.LIZ;
                C469420IMf c469420IMf = c468760IJr.h7;
                if (c469420IMf != null) {
                    return c469420IMf.onSetSurface(c468760IJr.bg, videoSurface, surface);
                }
                return 0;
            }
        });
        videoSurfaceLLJJ.setIntOption(3, 1);
        if (LIZIZ(650, this.F9) == 2) {
            i3 = 1;
        }
        videoSurfaceLLJJ.setIntOption(2, i3);
        videoSurfaceLLJJ.setIntOption(150, this.W6);
        videoSurfaceLLJJ.setIntOption(149, this.X6);
        while (!this.I9.isEmpty()) {
            videoSurfaceLLJJ.setEffect((Bundle) ((LinkedList) this.I9).poll());
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ3 = LJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("get a surface = ");
            sb3.append(videoSurfaceLLJJ);
            TTVideoEngineLog.i(strLJ3, StringBuilderCache.release(sb3));
        }
        this.Y8 = videoSurfaceLLJJ;
        String stringOption = videoSurfaceLLJJ.getStringOption(119);
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJLL(161, stringOption);
        }
        if (LLLFZ()) {
            videoSurfaceLLJJ.setIntOption(33, 1);
        }
        LLLF();
        LLJLLIL();
    }

    public final void LJLZ() {
        int size;
        int i;
        C1281720jLj c1281720jLj;
        String strLIZJ;
        InterfaceC469200ILj interfaceC469200ILj;
        int andIncrement = Bg.getAndIncrement();
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start to render,this:");
            sb.append(this);
            sb.append("vvCount:");
            sb.append(andIncrement);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (PlayerSettingCenter.isEnableEngineRenderCallbackOpt().booleanValue()) {
            if (this.o3.LJIJJ) {
                LLLIIIL(1);
            }
            LLLII();
        }
        C0IKE c0ike = this.o3;
        if (!c0ike.LJIILJJIL && this.s7 != null) {
            c0ike.LJIIIIZZ = System.currentTimeMillis();
            this.z7 = SystemClock.elapsedRealtime();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mRenderStartTime:");
                sb2.append(this.z7);
                sb2.append(", curT:");
                sb2.append(this.o3.LJIIIIZZ);
                TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
            }
            this.s7.LJZI();
        }
        if (this.o3.LJIJJ && !PlayerSettingCenter.isEnableEngineRenderCallbackOpt().booleanValue()) {
            LLLIIIL(1);
        }
        LJLJJL();
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        if (iVideoModelLIZLLL != null && iVideoModelLIZLLL.getSubInfoList() != null && this.Id > 0) {
            size = iVideoModelLIZLLL.getSubInfoList().size();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ3 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("subtitle num: ");
                sb3.append(size);
                TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
            }
            if (!TextUtils.isEmpty(LIZJ(546, this.k8))) {
                String[] strArrSplit = LIZJ(546, this.k8).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (TextUtils.isEmpty(this.j8) || TextUtils.isEmpty(this.n8)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (C469740INl c469740INl : iVideoModelLIZLLL.getSubInfoList()) {
                        if (c469740INl != null) {
                            for (String str : strArrSplit) {
                                if (!TextUtils.isEmpty(str) && str.equals(Integer.toString(c469740INl.LIZIZ(0)))) {
                                    arrayList.add(Integer.toString(c469740INl.LIZIZ(1)));
                                    arrayList2.add(c469740INl.LIZJ);
                                }
                            }
                        }
                    }
                    this.j8 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
                    this.n8 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2);
                }
            }
        } else {
            size = 0;
        }
        TTVideoEngineLog.d(LJ(), "_setup subtitle info in");
        VideoSurface videoSurface = null;
        if (this.Id > 0) {
            InterfaceC469200ILj interfaceC469200ILj2 = this.f7;
            if (interfaceC469200ILj2 != null) {
                String string = interfaceC469200ILj2.toString();
                if (string != null && string.length() > 0 && (interfaceC469200ILj = this.f7) != null && interfaceC469200ILj.LIZ() > 0) {
                    C2378381Hwn c2378381Hwn = this.s7;
                    if (c2378381Hwn != null) {
                        c2378381Hwn.LLIIIILZ = size;
                    }
                    TTVideoEngineLog.d(LJ(), "using subtitle description info for setup subtitle");
                    LLIIII(string);
                }
            } else if (!this.R7 && size > 0) {
                C2378381Hwn c2378381Hwn2 = this.s7;
                if (c2378381Hwn2 != null) {
                    c2378381Hwn2.LLIIIILZ = size;
                }
                TTVideoEngineLog.d(LJ(), "start fetch subtitle info");
                VideoInfo videoInfoLIZ = C469000IKp.LIZ(this.y);
                if (C469000IKp.LIZLLL(this.y) != null && videoInfoLIZ != null) {
                    StringBuilder sb4 = new StringBuilder();
                    String valueStr = videoInfoLIZ.getValueStr(28);
                    if (valueStr == null) {
                        valueStr = "";
                    }
                    String strLIZJ2 = LIZJ(531, this.m8);
                    String strLIZJ3 = LIZJ(546, this.k8);
                    String strLIZJ4 = LIZJ(547, this.l8);
                    if (!TextUtils.isEmpty(strLIZJ2)) {
                        if (!strLIZJ2.startsWith("http://") && !strLIZJ2.startsWith("https://")) {
                            sb4.append(String.format("https://%s/video/subtitle/v1/%s/%s?", strLIZJ2, this.y.LIZ, valueStr));
                        } else {
                            sb4.append(String.format("%s/video/subtitle/v1/%s/%s?", strLIZJ2, this.y.LIZ, valueStr));
                        }
                        if (!TextUtils.isEmpty(strLIZJ3)) {
                            sb4.append(String.format("sub_ids=%s&language_ids=%s&versions=%s", strLIZJ3, this.j8, this.n8));
                        }
                        if (!TextUtils.isEmpty(strLIZJ4)) {
                            if (!TextUtils.isEmpty(strLIZJ3)) {
                                sb4.append("&");
                            }
                            sb4.append(String.format("format=%s", strLIZJ4));
                        }
                    }
                    strLIZJ = sb4.toString();
                } else {
                    strLIZJ = null;
                }
                if (LIZIZ(400, this.N8 ? 1 : 0) == 1) {
                    strLIZJ = TTHelper.LIZJ(strLIZJ);
                }
                String strLIZ = C0HKT.LIZ(strLIZJ);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ4 = LJ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("start to fetch sub info:");
                    sb5.append(strLIZ);
                    TTVideoEngineLog.i(strLJ4, StringBuilderCache.release(sb5));
                }
                C2378381Hwn c2378381Hwn3 = this.s7;
                if (c2378381Hwn3 != null) {
                    c2378381Hwn3.LLIIL = strLIZ;
                }
                C469500IMn c469500IMn = new C469500IMn(getNetClientSetByUser());
                this.x7 = c469500IMn;
                c469500IMn.LIZJ = new InterfaceC469150ILe(this) { // from class: X.0IKT
                    public final WeakReference<C468760IJr> LIZ;

                    {
                        this.LIZ = new WeakReference<>(this);
                    }

                    @Override // X.InterfaceC469150ILe
                    public final void LIZ(Error error, String str2) {
                        C468760IJr c468760IJr = this.LIZ.get();
                        if (c468760IJr == null) {
                            return;
                        }
                        C469410IMe c469410IMe = c468760IJr.j7;
                        if (c469410IMe != null && c468760IJr.Hd > 0) {
                            c469410IMe.LIZJ(error, str2);
                        } else {
                            TTVideoEngineLog.e(AbstractC468780IJt.LJFF(c468760IJr), "mSubInfoListener is null");
                        }
                        if (str2 != null && error == null) {
                            if (c468760IJr.e != null && c468760IJr.s7 != null) {
                                c468760IJr.LLIIII(str2);
                                return;
                            }
                            return;
                        }
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String strLJFF = AbstractC468780IJt.LJFF(c468760IJr);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("sub fetch info failed:");
                            sb6.append(error.toString());
                            TTVideoEngineLog.e(strLJFF, StringBuilderCache.release(sb6));
                        } else if (error == null) {
                            return;
                        }
                        C2378381Hwn c2378381Hwn4 = c468760IJr.s7;
                        if (c2378381Hwn4 != null) {
                            c2378381Hwn4.LLIILZL = error.toString();
                        }
                    }
                };
                this.x7.LIZIZ(strLIZ);
                this.R7 = true;
            }
        }
        this.o3.LJIJI = true;
        boolean zLIZJ = this.c9.LIZJ();
        boolean z = this.y9;
        boolean z2 = this.w9;
        if (z2 || zLIZJ || this.U4) {
            int i2 = -7898;
            if ((z2 && z) || (zLIZJ && this.A9 && this.Y8 == null)) {
                this.fe = -7898;
                if (this.z9 == 1) {
                    videoSurface = this.Y8;
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJ5 = LJ();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[SRLog]async init sr, textureSurface = ");
                        sb6.append(videoSurface);
                        TTVideoEngineLog.i(strLJ5, StringBuilderCache.release(sb6));
                    }
                }
                C1C7B.LIZ(new ARunnableS7S0210000_11(this, videoSurface, zLIZJ, 4), false);
            }
            if (this.Y8 != null && this.e != null) {
                float f = this.o3.LJJI;
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ6 = LJ();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("[SRLog]open sr = ");
                    sb7.append(this.o3.LJ);
                    sb7.append(",open sr check fps: = ");
                    sb7.append(f);
                    TTVideoEngineLog.d(strLJ6, StringBuilderCache.release(sb7));
                }
                if (f > 0.0f && f < this.T4) {
                    i = 0;
                } else {
                    this.o3.LJ = 0;
                    i = -7892;
                }
                if ((EngineGlobalConfig.getInstance().LJIIIIZZ > 0 || EngineGlobalConfig.getInstance().LJIJJLI > 0) && this.r9) {
                    this.o3.LJ = 0;
                    i = -7873;
                }
                if (this.z9 == 1 && z) {
                    this.o3.LJ = 0;
                } else {
                    i2 = i;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ7 = LJ();
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("[SRLog]open sr after first frame render open = ");
                    sb8.append(this.o3.LJ);
                    sb8.append(" reason = ");
                    sb8.append(i2);
                    TTVideoEngineLog.d(strLJ7, StringBuilderCache.release(sb8));
                }
                LLIZLLLIL(this.o3.LJ, i2);
                C0IKQ c0ikq = this.c9;
                VideoSurface videoSurface2 = this.Y8;
                boolean z3 = this.o3.LJIILJJIL;
                boolean z4 = this.r9;
                Iterator<InterfaceC469050IKu> it = c0ikq.LIZ.values().iterator();
                while (it.hasNext()) {
                    it.next().LJI(f, videoSurface2, z3, z4);
                }
                if (this.V4 == 1) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d(LJ(), "open aes boost after first frame render");
                    }
                    LLIZ(1);
                }
                if (LIZIZ(4005, this.ld) > 0 && LIZIZ(588, this.nb ? 1 : 0) != 1) {
                    TTVideoEngineLog.i(LJ(), "general latency");
                    this.e.setIntOption(4006, LIZIZ(4007, this.md));
                }
            }
        }
        int i3 = this.o3.LIZJ;
        LLLIIIIL(1, -1);
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            c0ikn.LIZLLL();
        }
        int i4 = this.l4;
        if (this.m4 >= 0 && this.e != null && i4 > 0) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "TTVideoEngineImplV2__renderStart_mTestNetSpeedHandler");
            TransmitHandler transmitHandler2 = transmitHandler;
            this.n4 = transmitHandler2;
            ARunnableS36S0101000_11 aRunnableS36S0101000_11 = new ARunnableS36S0101000_11(this, i4, 2);
            this.o4 = aRunnableS36S0101000_11;
            transmitHandler2.postDelayed(aRunnableS36S0101000_11, i4 + (i4 / 2));
        }
        if (this.P) {
            if (this.V != 0 && !isInHousePlayer()) {
                LLF(this.V, this.P);
            }
            this.P = false;
            this.s7.LJJJJZI();
        }
        if (this.T7 != 0 && !isInHousePlayer()) {
            LLF(this.T7, this.O7);
        }
        this.T7 = 0;
        if (this.O7) {
            if (this.V != 0 && !isInHousePlayer()) {
                LLF(this.V, this.O7);
            } else {
                this.O7 = false;
                LLILLL(false);
                C2378381Hwn c2378381Hwn4 = this.s7;
                if (c2378381Hwn4 != null) {
                    c2378381Hwn4.LLD(true);
                }
            }
        }
        this.v2 = 0;
        this.Ma = 0;
        this.C2.setIntOption(419, 0);
        if (LLLFZ() && i3 != 2) {
            this.Y8.setIntOption(33, 1);
        }
        if (!PlayerSettingCenter.isEnableEngineRenderCallbackOpt().booleanValue()) {
            LLLII();
        }
        if (this.V6 > 0 && this.Pe != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) Hg;
            if (concurrentHashMap.size() >= 15) {
                concurrentHashMap.clear();
            }
            if (LJJIJL(1071) == 1) {
                concurrentHashMap.put(this.Pe, Boolean.TRUE);
            } else {
                concurrentHashMap.put(this.Pe, Boolean.FALSE);
            }
        }
        if ((!TTVideoEngine.sColdStartOptimize || this.F != 1) && LIZIZ(1218, this.Ie) > 0) {
            C1281740jLl c1281740jLl = C469180ILh.LIZ;
            c1281740jLl.LIZJ = LIZIZ(1218, this.Ie);
            int iLIZIZ = LIZIZ(1219, this.Je);
            if (iLIZIZ == 0) {
                c1281740jLl.LIZIZ = 60;
            } else {
                c1281740jLl.LIZIZ = iLIZIZ;
            }
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                c1281740jLl.LIZ(mediaPlayer.getStringOption(1804));
                if ((c1281740jLl.LIZJ & 1024) > 0 && (c1281720jLj = c1281740jLl.LJIIJ) != null) {
                    c1281720jLj.LJ();
                }
            }
        }
        this.qg.onRenderStart();
    }

    public final void LLIIZ() {
        ModelDownloadInfo modelDownloadInfo;
        VideoSurface videoSurface;
        int index;
        int index2;
        JSONObject jSONObjectOptJSONObject;
        float f;
        float f2;
        C2378241HwZ c2378241HwZ;
        MediaPlayer mediaPlayer = this.e;
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            String str = "";
            if (mediaPlayer != null) {
                float floatOption = mediaPlayer.getFloatOption(150, -1.0f);
                C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
                if (c2378391Hwo != null) {
                    c2378391Hwo.LJLIIL = floatOption;
                }
                C2378381Hwn c2378381Hwn2 = this.s7;
                float floatOption2 = mediaPlayer.getFloatOption(151, -1.0f);
                C2378391Hwo c2378391Hwo2 = c2378381Hwn2.LIZIZ;
                if (c2378391Hwo2 != null) {
                    c2378391Hwo2.LJLIL = floatOption2;
                }
                C2378381Hwn c2378381Hwn3 = this.s7;
                int intOption = mediaPlayer.getIntOption(186, -1);
                C2378391Hwo c2378391Hwo3 = c2378381Hwn3.LIZIZ;
                if (c2378391Hwo3 != null) {
                    c2378391Hwo3.LLIZ = intOption;
                }
                C2378381Hwn c2378381Hwn4 = this.s7;
                long longOption = mediaPlayer.getLongOption(152, -1L);
                C2378391Hwo c2378391Hwo4 = c2378381Hwn4.LIZIZ;
                if (c2378391Hwo4 != null) {
                    c2378391Hwo4.LJLILLLLZI = longOption;
                }
                C2378381Hwn c2378381Hwn5 = this.s7;
                int intOption2 = mediaPlayer.getIntOption(153, -1);
                C2378391Hwo c2378391Hwo5 = c2378381Hwn5.LIZIZ;
                if (c2378391Hwo5 != null) {
                    c2378391Hwo5.LJLJI = intOption2;
                }
                C2378381Hwn c2378381Hwn6 = this.s7;
                int intOption3 = mediaPlayer.getIntOption(189, -1);
                C2378391Hwo c2378391Hwo6 = c2378381Hwn6.LIZIZ;
                if (c2378391Hwo6 != null) {
                    c2378391Hwo6.LLILIL = intOption3;
                }
                C2378381Hwn c2378381Hwn7 = this.s7;
                int intOption4 = mediaPlayer.getIntOption(221, -1);
                C2378391Hwo c2378391Hwo7 = c2378381Hwn7.LIZIZ;
                if (c2378391Hwo7 != null && intOption4 > 0) {
                    c2378391Hwo7.LLLII = intOption4;
                }
                C2378381Hwn c2378381Hwn8 = this.s7;
                int intOption5 = mediaPlayer.getIntOption(222, -1);
                C2378391Hwo c2378391Hwo8 = c2378381Hwn8.LIZIZ;
                if (c2378391Hwo8 != null && intOption5 > 0) {
                    c2378391Hwo8.LLLIIII = intOption5;
                }
                C2378381Hwn c2378381Hwn9 = this.s7;
                int intOption6 = mediaPlayer.getIntOption(245, -1);
                C2378391Hwo c2378391Hwo9 = c2378381Hwn9.LIZIZ;
                if (c2378391Hwo9 != null && intOption6 >= 0) {
                    c2378391Hwo9.LLLIIIIL = intOption6;
                }
                C2378381Hwn c2378381Hwn10 = this.s7;
                int intOption7 = mediaPlayer.getIntOption(4021, -1);
                C2378391Hwo c2378391Hwo10 = c2378381Hwn10.LIZIZ;
                if (c2378391Hwo10 != null) {
                    c2378391Hwo10.S1 = intOption7;
                }
                C2378381Hwn c2378381Hwn11 = this.s7;
                float floatOption3 = mediaPlayer.getFloatOption(4022, -1.0f);
                C2378391Hwo c2378391Hwo11 = c2378381Hwn11.LIZIZ;
                if (c2378391Hwo11 != null) {
                    c2378391Hwo11.T1 = floatOption3;
                }
                C2378381Hwn c2378381Hwn12 = this.s7;
                float floatOption4 = mediaPlayer.getFloatOption(4023, -1.0f);
                C2378391Hwo c2378391Hwo12 = c2378381Hwn12.LIZIZ;
                if (c2378391Hwo12 != null) {
                    c2378391Hwo12.U1 = floatOption4;
                }
                C2378381Hwn c2378381Hwn13 = this.s7;
                int intOption8 = mediaPlayer.getIntOption(1165, -1);
                C2378391Hwo c2378391Hwo13 = c2378381Hwn13.LIZIZ;
                if (c2378391Hwo13 != null) {
                    c2378391Hwo13.LLLZ = intOption8;
                }
                C2378381Hwn c2378381Hwn14 = this.s7;
                float floatOption5 = mediaPlayer.getFloatOption(1166, -1.0f);
                C2378391Hwo c2378391Hwo14 = c2378381Hwn14.LIZIZ;
                if (c2378391Hwo14 != null) {
                    c2378391Hwo14.LLLZIL = floatOption5;
                }
                C2378381Hwn c2378381Hwn15 = this.s7;
                int intOption9 = mediaPlayer.getIntOption(1167, -1);
                C2378391Hwo c2378391Hwo15 = c2378381Hwn15.LIZIZ;
                if (c2378391Hwo15 != null) {
                    c2378391Hwo15.LLLZI = intOption9;
                }
                C2378381Hwn c2378381Hwn16 = this.s7;
                int intOption10 = mediaPlayer.getIntOption(1164, -1);
                C2378391Hwo c2378391Hwo16 = c2378381Hwn16.LIZIZ;
                if (c2378391Hwo16 != null) {
                    c2378391Hwo16.LLLZIIL = intOption10;
                }
                C2378381Hwn c2378381Hwn17 = this.s7;
                int intOption11 = mediaPlayer.getIntOption(1168, -1);
                C2378391Hwo c2378391Hwo17 = c2378381Hwn17.LIZIZ;
                if (c2378391Hwo17 != null) {
                    c2378391Hwo17.LLLZL = intOption11;
                }
                C2378381Hwn c2378381Hwn18 = this.s7;
                float floatOption6 = mediaPlayer.getFloatOption(1169, -1.0f);
                C2378391Hwo c2378391Hwo18 = c2378381Hwn18.LIZIZ;
                if (c2378391Hwo18 != null) {
                    c2378391Hwo18.LLLZLL = floatOption6;
                }
                if (this.o3.LJFF > 0) {
                    C2378381Hwn c2378381Hwn19 = this.s7;
                    String stringOption = mediaPlayer.getStringOption(187);
                    C2378391Hwo c2378391Hwo19 = c2378381Hwn19.LIZIZ;
                    if (c2378391Hwo19 != null) {
                        c2378391Hwo19.LLIZLLLIL = stringOption;
                    }
                    C2378381Hwn c2378381Hwn20 = this.s7;
                    int intOption12 = mediaPlayer.getIntOption(188, -1);
                    C2378391Hwo c2378391Hwo20 = c2378381Hwn20.LIZIZ;
                    if (c2378391Hwo20 != null) {
                        c2378391Hwo20.LLJ = intOption12;
                    }
                }
                if (this.n != 0) {
                    C2378381Hwn c2378381Hwn21 = this.s7;
                    long longOption2 = mediaPlayer.getLongOption(73, -1L);
                    C2378391Hwo c2378391Hwo21 = c2378381Hwn21.LIZIZ;
                    if (c2378391Hwo21 != null) {
                        c2378391Hwo21.LLIIII = (int) longOption2;
                    }
                    C2378381Hwn c2378381Hwn22 = this.s7;
                    long longOption3 = mediaPlayer.getLongOption(72, -1L);
                    C2378391Hwo c2378391Hwo22 = c2378381Hwn22.LIZIZ;
                    if (c2378391Hwo22 != null) {
                        c2378391Hwo22.LLII = (int) longOption3;
                    }
                }
                C2378381Hwn c2378381Hwn23 = this.s7;
                String str2 = this.b9;
                if (c2378381Hwn23.LIZIZ != null && !TextUtils.isEmpty(str2)) {
                    c2378381Hwn23.LIZIZ.LLLLIIIILLL = str2;
                }
                this.s7.LJLIIL(21, mediaPlayer.getLongOption(171, -1L));
                this.s7.LJLIIL(56, mediaPlayer.getLongOption(468, -1L));
                this.s7.LJLIIL(82, mediaPlayer.getLongOption(850, -1L));
                this.s7.LJLIIL(84, mediaPlayer.getLongOption(851, -1L));
                this.s7.LJLIIL(85, mediaPlayer.getLongOption(852, -1L));
                int intOption13 = mediaPlayer.getIntOption(62, -1);
                int intOption14 = mediaPlayer.getIntOption(61, -1);
                if (intOption13 == 0) {
                    this.s7.LJJZZI(12, 1);
                } else {
                    this.s7.LJJZZI(12, 0);
                }
                if (intOption14 == 0) {
                    this.s7.LJJZZI(13, 1);
                } else {
                    this.s7.LJJZZI(13, 0);
                }
                this.s7.LJJZZI(89, mediaPlayer.getIntOption(912, -1));
                LLIILZL();
                HashMap map = new HashMap();
                map.put("abrv", this.Hb);
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null) {
                    this.Ib = defaultSpeedPredictor.getVersion();
                }
                map.put("netv", this.Ib);
                map.put("used", Integer.valueOf(this.Rb ? 1 : 0));
                map.put("pcnt", Integer.valueOf(mediaPlayer.getIntOption(179, 0)));
                map.put("scnt", Integer.valueOf(mediaPlayer.getIntOption(173, 0)));
                map.put("apbr", Integer.valueOf(mediaPlayer.getIntOption(174, 0)));
                map.put("apsp", Float.valueOf(mediaPlayer.getFloatOption(175, 0.0f)));
                map.put("adbr", Integer.valueOf(mediaPlayer.getIntOption(610, 0)));
                C2181731AKa c2181731AKa = this.p4;
                if (c2181731AKa == null) {
                    f = 0.0f;
                } else {
                    f = c2181731AKa.LIZ;
                }
                map.put("npad", Float.valueOf(f));
                C2181731AKa c2181731AKa2 = this.p4;
                if (c2181731AKa2 == null) {
                    f2 = 0.0f;
                } else {
                    f2 = c2181731AKa2.LIZIZ;
                }
                map.put("npap", Float.valueOf(f2));
                map.put("adob", Integer.valueOf(mediaPlayer.getIntOption(615, 0)));
                map.put("aplb", Integer.valueOf(mediaPlayer.getIntOption(614, 0)));
                map.put("avbl", Float.valueOf(mediaPlayer.getFloatOption(616, 0.0f)));
                map.put("iast", Integer.valueOf(this.Sb));
                map.put("acsm", Integer.valueOf(this.ub));
                map.put("stbr", Long.valueOf(this.wb));
                map.put("uebr", Long.valueOf(this.yb));
                map.put("stre", this.Jb);
                map.put("dgbt", Long.valueOf(this.zb));
                if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                    C2378241HwZ c2378241HwZ2 = this.s7.LJI;
                    if (c2378241HwZ2 != null) {
                        c2378241HwZ2.LJJLIIIJLLLLLLLZ = map;
                    }
                } else if ((this.Rb || this.Sb > 0) && (c2378241HwZ = this.s7.LJI) != null) {
                    c2378241HwZ.LJJLIIIJLLLLLLLZ = map;
                }
                if (this.Rb || this.Sb > 0 || LIZIZ(583, this.Mb) > 0) {
                    HashMap map2 = new HashMap();
                    map2.put("adtp", Integer.valueOf(TTVideoEngine.sABRAlgorithmType));
                    map2.put("sptp", Integer.valueOf(TTVideoEngine.sNetSpeedAbrPredictType));
                    map2.put("astp", Integer.valueOf(this.vb));
                    map2.put("mcbr", Long.valueOf(this.Ab));
                    map2.put("stsp", Float.valueOf(this.Cb));
                    map2.put("spsp", Float.valueOf(this.Db));
                    map2.put("sasp", Float.valueOf(this.Eb));
                    map2.put("stfs", Long.valueOf(this.Bb));
                    map2.put("suqs", Float.valueOf(this.Fb));
                    map2.put("suef", Integer.valueOf(this.Gb));
                    map2.put("srif", this.Kb);
                    map2.put("stif", this.Lb);
                    DefaultABRModule defaultABRModule = this.Pb;
                    if (defaultABRModule != null) {
                        map2.put("abif", defaultABRModule.getStringOption(81, ""));
                    }
                    ArrayList arrayList = new ArrayList();
                    IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
                    if (iVideoModelLIZLLL != null) {
                        List<VideoInfo> videoInfoList = iVideoModelLIZLLL.getVideoInfoList();
                        if (videoInfoList == null) {
                            videoInfoList = Collections.emptyList();
                        }
                        for (VideoInfo videoInfo : videoInfoList) {
                            if (videoInfo != null) {
                                HashMap map3 = new HashMap();
                                map3.put("br", Integer.valueOf(videoInfo.getValueInt(3)));
                                String valueStr = videoInfo.getValueStr(32);
                                if (!TextUtils.isEmpty(valueStr)) {
                                    map3.put("def", valueStr);
                                } else {
                                    map3.put("def", LJZL(videoInfo.getResolution()));
                                }
                                arrayList.add(map3);
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        map2.put("brs", arrayList.toArray());
                    }
                    C2378241HwZ c2378241HwZ3 = this.s7.LJI;
                    if (c2378241HwZ3 != null) {
                        c2378241HwZ3.LJJZ = map2;
                    }
                }
            }
            this.s7.LJJZZI(11, this.v1);
            this.s7.LJJZZI(79, isplaybackUsedSR() ? 1 : 0);
            this.s7.LJJZZI(195, LLJJI() ? 1 : 0);
            this.s7.LJJZZI(80, this.vd);
            this.s7.LJJZZI(81, this.wd);
            this.s7.LJJZZI(133, this.C9 ? 1 : 0);
            C0IK0 c0ik0 = this.D9;
            c0ik0.LJIIIIZZ();
            c0ik0.LJIIJ(Integer.valueOf(c0ik0.LJFF), "ss");
            this.D9.LJIIJ(Integer.valueOf(this.C9 ? 1 : 0), "ess");
            this.D9.LJIIJ(Integer.valueOf(LIZIZ(571, this.bc)), "eas");
            C0IK0 c0ik02 = this.D9;
            Resolution resolution = this.y.LIZIZ;
            if (resolution != null) {
                index = resolution.getIndex();
            } else {
                index = -1;
            }
            c0ik02.LJIIJ(Integer.valueOf(index), "cr");
            C0IK0 c0ik03 = this.D9;
            String str3 = this.M9;
            if (str3 == null) {
                str3 = "";
            }
            c0ik03.LJIIJ(str3, "cqd");
            C0IK0 c0ik04 = this.D9;
            Resolution resolution2 = this.E7;
            if (resolution2 != null) {
                index2 = resolution2.getIndex();
            } else {
                index2 = -1;
            }
            c0ik04.LJIIJ(Integer.valueOf(index2), "or");
            C0IK0 c0ik05 = this.D9;
            String str4 = this.F7;
            if (str4 != null) {
                str = str4;
            }
            c0ik05.LJIIJ(str, "oqd");
            if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                ((ConcurrentHashMap) this.s7.LIZIZ.N).putAll(this.D9.LJII);
                ((HashMap) this.s7.LIZIZ.M).putAll(this.Ob);
            } else {
                if (this.C9) {
                    ((ConcurrentHashMap) this.s7.LIZIZ.N).putAll(this.D9.LJII);
                }
                int iLIZIZ = LIZIZ(583, this.Mb);
                if (this.Qb != 0 || iLIZIZ != 0 ? iLIZIZ > 0 : this.Sb > 0) {
                    ((HashMap) this.s7.LIZIZ.M).putAll(this.Ob);
                }
            }
            if (this.y4) {
                Iterator it = ((ArrayList) this.o3.LJJIII).iterator();
                long j = 0;
                long jMax = 0;
                long jMax2 = 0;
                while (it.hasNext()) {
                    String str5 = (String) it.next();
                    getClass();
                    int i = DataLoaderHelper.LJJLIL;
                    String strLJJJJI = C0IQ1.LIZ.LJJJJI(str5);
                    if (!TextUtils.isEmpty(strLJJJJI)) {
                        try {
                            jSONObjectOptJSONObject = new JSONObject(strLJJJJI).optJSONObject("diskEmptyInfo");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "gmdliodis3i", "org/json/JSONException", ProfileManager.VERSION);
                            TTVideoEngineLog.e(LJ(), e.toString());
                        }
                        if (jSONObjectOptJSONObject != null) {
                            jMax += Math.max(j, jSONObjectOptJSONObject.optLong("emptyHoleSize"));
                            jMax2 += Math.max(j, jSONObjectOptJSONObject.optLong("fileDiskSize"));
                        }
                    }
                    j = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" empty hole size:");
                sb.append(jMax);
                sb.append(" used disk size:");
                sb.append(jMax2);
                sb.append("\n");
                String strRelease = StringBuilderCache.release(sb);
                if (!TextUtils.isEmpty(strRelease)) {
                    this.s7.LJJIJIIJI(strRelease);
                }
            }
        }
        if (this.Y8 != null) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((CopyOnWriteArraySet) this.ag).iterator();
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                float floatOption7 = this.Y8.getFloatOption(124, num.intValue());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("type", num);
                linkedHashMap.put("avrtime", Float.valueOf(floatOption7));
                arrayList2.add(linkedHashMap.toString());
                int intOption15 = this.Y8.getIntOption(126, num.intValue());
                if (intOption15 > 0) {
                    String stringOption2 = this.Y8.getStringOption(NitaOptAB.OPEN_ALL, num.intValue());
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("type", num);
                    linkedHashMap2.put("errc", Integer.valueOf(intOption15));
                    linkedHashMap2.put("errmsg", stringOption2);
                    arrayList3.add(linkedHashMap2.toString());
                }
            }
            C2378381Hwn c2378381Hwn24 = this.s7;
            if (c2378381Hwn24 != null) {
                c2378381Hwn24.LJJLJ(162, this.Y8.getFloatOption(120));
                this.s7.LJLL(163, arrayList2.toString());
                this.s7.LJJLJ(164, this.Y8.getFloatOption(125));
                if (!arrayList3.isEmpty()) {
                    this.s7.LJLL(165, arrayList3.toString());
                }
                float floatOption8 = this.Y8.getFloatOption(131);
                float floatOption9 = this.Y8.getFloatOption(132);
                this.s7.LJJLJ(167, floatOption8);
                this.s7.LJJLJ(166, floatOption9);
                float floatOption10 = this.Y8.getFloatOption(172);
                float floatOption11 = this.Y8.getFloatOption(173);
                this.s7.LJJLJ(192, floatOption10);
                this.s7.LJJLJ(193, floatOption11);
                if (this.ug > 0 && (videoSurface = this.Y8) != null) {
                    Map<String, Object> allEvents = videoSurface.getAllEvents();
                    C0IKE c0ike = this.o3;
                    if (c0ike != null) {
                        if (c0ike.LJIL) {
                            if (c0ike.LJ == 1) {
                                allEvents.put("sr_usr_cropen", 1);
                            } else if (c0ike.LJ == 0) {
                                allEvents.put("sr_usr_cropen", 2);
                            }
                        } else {
                            allEvents.put("sr_usr_cropen", 0);
                        }
                    }
                    C2378391Hwo c2378391Hwo23 = this.s7.LIZIZ;
                    if (c2378391Hwo23 != null) {
                        c2378391Hwo23.W1 = allEvents;
                    }
                }
            }
        }
        TextureRenderManager textureRenderManager = this.X8;
        if (textureRenderManager != null && this.s7 != null && (modelDownloadInfo = textureRenderManager.getModelDownloadInfo(ModelDownloadTaskEnum.OCL_SR_BMF)) != null) {
            this.s7.LJJLJ(189, modelDownloadInfo.successRate);
            this.s7.LJJLJ(com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE, modelDownloadInfo.costTime);
            this.s7.LJJZZI(191, modelDownloadInfo.errorCode);
        }
        this.qg.LJII();
    }

    public final MediaPlayer LLILZ() {
        MediaPlayer mediaPlayerCreate;
        LJJI(this.h);
        if (PlayerSettingCenter.getCcv2()) {
            this.y2.LJ(49004, PlayerSettingCenter.getIgnoreThreadKill());
            this.y2.LJ(49012, PlayerSettingCenter.getWaitMsgId());
            this.y2.LJ(49039, PlayerSettingCenter.getEnableNotifyPreparedInAllCase());
            mediaPlayerCreate = MediaPlayerWrapper.create(this.d, 0, this.h, (C469290ILs) this.y2.LIZ);
        } else {
            if (this.g7 == null) {
                this.g7 = new C469290ILs(null);
                this.g7.LIZIZ(49004, PlayerSettingCenter.getIgnoreThreadKill());
                this.g7.LIZIZ(49012, PlayerSettingCenter.getWaitMsgId());
                this.g7.LIZIZ(49039, PlayerSettingCenter.getEnableNotifyPreparedInAllCase());
            }
            mediaPlayerCreate = MediaPlayerWrapper.create(this.d, 0, this.h, this.g7);
            C469290ILs c469290ILs = this.g7;
            if (c469290ILs != null) {
                c469290ILs.LIZ();
                this.g7 = null;
            }
        }
        if (mediaPlayerCreate == null) {
            return null;
        }
        MediaPlayerWrapper mediaPlayerWrapper = (MediaPlayerWrapper) mediaPlayerCreate;
        if (mediaPlayerWrapper.hasException() && this.s7 != null) {
            String exceptionStr = mediaPlayerWrapper.getExceptionStr();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(exceptionStr);
            sb.append(",customState:");
            sb.append(this.fc);
            String strRelease = StringBuilderCache.release(sb);
            C2378381Hwn c2378381Hwn = this.s7;
            C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
            if (c2378391Hwo != null) {
                c2378391Hwo.LJJLIIIJ = 1;
                if (!TextUtils.isEmpty(strRelease)) {
                    c2378381Hwn.LIZIZ.LJJLIIIJILLIZJL = strRelease;
                }
            }
        }
        if (mediaPlayerWrapper.getPlayerClient() == null) {
            return null;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i(LJ(), "start to setup mediacodec");
        }
        if (!this.Vf) {
            TTVideoEngineLog.d(LJ(), "disable setup mediacodec");
        } else if (this.o3.LJFF <= 0) {
            TTVideoEngineLog.d(LJ(), "not be hardware decoder");
        } else if (LIZIZ(332, this.qb) <= 0) {
            TTVideoEngineLog.d(LJ(), "codec pool is not used");
        } else if (LIZIZ(1125, this.Nf) != 2) {
            TTVideoEngineLog.d(LJ(), "codec pool version is not 2.0");
        } else {
            mediaPlayerCreate.setIntOption(59, 1);
            mediaPlayerCreate.setIntOption(400, 1);
            mediaPlayerCreate.setIntOption(1344, 2);
            mediaPlayerCreate.setIntOption(181, 1);
            mediaPlayerCreate.setIntOption(182, this.P0);
            mediaPlayerCreate.setIntOption(88, LIZIZ(215, this.J5));
            mediaPlayerCreate.setIntOption(285, LIZIZ(490, this.Da));
            mediaPlayerCreate.setIntOption(574, LIZIZ(578, this.Qc));
            mediaPlayerCreate.setIntOption(575, LIZIZ(579, this.Rc));
            mediaPlayerCreate.setIntOption(576, LIZIZ(580, this.Sc));
            mediaPlayerCreate.setIntOption(164, LIZIZ(572, this.Mc));
            mediaPlayerCreate.setIntOption(254, LIZIZ(333, this.rb));
            mediaPlayerCreate.setIntOption(1055, LIZIZ(854, this.C5));
            mediaPlayerCreate.setIntOption(1056, LIZIZ(855, this.D5));
            mediaPlayerCreate.setIntOption(1072, LIZIZ(1210, this.Ae));
            if (LIZIZ(979, this.bf) <= 0 || LIZIZ(978, this.af) <= 0) {
                this.C2.setIntOption(979, 1080);
                this.C2.setIntOption(978, 1920);
            }
            mediaPlayerCreate.setIntOption(1009, LIZIZ(979, this.bf));
            mediaPlayerCreate.setIntOption(1008, LIZIZ(978, this.af));
            if (this.gf != -1 || this.C2.LIZJ(986)) {
                mediaPlayerCreate.setIntOption(1041, LIZIZ(986, this.gf));
            }
            if (this.Of != -1 || this.C2.LIZJ(1126)) {
                mediaPlayerCreate.setIntOption(1345, LIZIZ(1126, this.Of));
            }
            if (this.Pf != -1 || this.C2.LIZJ(1127)) {
                mediaPlayerCreate.setIntOption(1346, LIZIZ(1127, this.Pf));
            }
            if (this.Qf != -1 || this.C2.LIZJ(1128)) {
                mediaPlayerCreate.setIntOption(1347, LIZIZ(1128, this.Qf));
            }
            if (this.Rf != -1 || this.C2.LIZJ(1129)) {
                mediaPlayerCreate.setIntOption(1348, LIZIZ(1129, this.Rf));
            }
            if (this.hf != -1 || this.C2.LIZJ(976)) {
                mediaPlayerCreate.setIntOption(1034, LIZIZ(976, this.hf));
            }
            if (this.ne != -1 || this.C2.LIZJ(956)) {
                mediaPlayerCreate.setIntOption(1003, LIZIZ(956, this.ne));
                for (int i = 0; i < this.oe.size(); i++) {
                    try {
                        mediaPlayerCreate.setStringOption(1002, this.oe.get(i));
                    } catch (IndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "set14", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                        TTVideoEngineLog.w(LJ(), "failed to set codec name");
                        mediaPlayerCreate.setIntOption(1003, 0);
                    }
                }
            }
            if (this.f1604me != -1 || this.C2.LIZJ(955)) {
                mediaPlayerCreate.setIntOption(1000, LIZIZ(955, this.f1604me));
            }
            if (this.E5 != -1 || this.C2.LIZJ(856)) {
                mediaPlayerCreate.setIntOption(1057, LIZIZ(856, this.E5));
            }
            if (this.yf != -1 || this.C2.LIZJ(1111)) {
                mediaPlayerCreate.setIntOption(1326, LIZIZ(1111, this.yf));
            }
            if (this.zf != -1 || this.C2.LIZJ(1112)) {
                mediaPlayerCreate.setIntOption(1327, LIZIZ(1112, this.zf));
            }
            if (this.Af != -1 || this.C2.LIZJ(1113)) {
                mediaPlayerCreate.setIntOption(1328, LIZIZ(1113, this.Af));
            }
            if (this.Ff != -1 || this.C2.LIZJ(1118)) {
                mediaPlayerCreate.setIntOption(1333, LIZIZ(1118, this.Ff));
            }
            if (this.Gf != -1 || this.C2.LIZJ(1119)) {
                mediaPlayerCreate.setIntOption(1334, LIZIZ(1119, this.Gf));
            }
            if (this.wf != -1 || this.C2.LIZJ(998)) {
                mediaPlayerCreate.setIntOption(1313, LIZIZ(998, this.wf));
            }
            int i2 = this.O5;
            if (i2 == 1) {
                mediaPlayerCreate.setIntOption(212, i2);
                mediaPlayerCreate.setIntOption(213, this.P5);
            }
            if (this.xa == 1 || this.C2.LIZJ(339)) {
                mediaPlayerCreate.setIntOption(280, LIZIZ(339, this.xa));
            }
            if (PlayerSettingCenter.getCcv2()) {
                mediaPlayerCreate.setIntOption(42039, this.y2.LIZIZ(42039, 0));
            } else {
                C435030Guw c435030Guw = this.eg;
                if (c435030Guw != null) {
                    mediaPlayerCreate.setIntOption(42039, LIZIZ(42039, c435030Guw.LIZIZ(42039, 0)));
                }
            }
            mediaPlayerWrapper.setupMediaCodec();
            this.Vf = false;
            TTVideoEngineLog.i(LJ(), "success to setup mediacodec");
        }
        LLIIL(mediaPlayerCreate);
        if (this.rg.LJIILLIIL(9016) == 1) {
            C468950IKk.LIZ(mediaPlayerCreate);
        }
        C2378381Hwn c2378381Hwn2 = this.s7;
        if (c2378381Hwn2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2378391Hwo c2378391Hwo2 = c2378381Hwn2.LIZIZ;
            if (c2378391Hwo2 != null && c2378391Hwo2.LLJJIJIL <= 0) {
                c2378391Hwo2.LLJJIJIL = jCurrentTimeMillis;
            }
        }
        this.G2.LIZ = mediaPlayerCreate;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("_playInternal MediaPlayerWrapper.create done videoId = ");
            sb2.append(this.y.LIZ);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb2));
        }
        return mediaPlayerCreate;
    }

    public final void LLJZIJLIL() {
        super.LJIJ();
        LJJIIZI();
        LJJIJ();
        this.G2.LIZIZ(0, this.C2.LIZIZ());
        this.e.setIntOption(619, this.ba);
        this.e.setIntOption(475, this.C2.getIntOption(963));
        this.e.setIntOption(81, this.C2.getIntOption(11));
        this.e.setIntOption(110, this.C2.getIntOption(202));
        this.e.setIntOption(36, this.J4);
        this.e.setIntOption(9, this.y6 * 1000000);
        this.e.setIntOption(111, this.A8);
        this.e.setIntOption(79, this.m4);
        this.e.setIntOption(66, this.l4);
        this.e.setIntOption(133, this.k5);
        int intOption = this.C2.getIntOption(0);
        if (intOption != 0 && this.w8) {
            this.e.setIntOption(24, intOption);
        }
        int i = EngineGlobalConfig.getInstance().LIZIZ;
        if (i != -1) {
            this.e.setIntOption(56, i);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set renderType from static context, renderType:");
                sb.append(i);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
        } else {
            this.e.setIntOption(56, this.K4);
            LJJIIJZLJL();
        }
        this.e.setIntOption(211, this.L5);
        if (EngineGlobalConfig.getInstance().LJFF > 0) {
            this.e.setLongOption(231, EngineGlobalConfig.getInstance().LJFF);
        }
        this.e.setIntOption(223, this.v6);
        if (EngineGlobalConfig.getInstance().LIZLLL >= 0) {
            this.e.setIntOption(1501, EngineGlobalConfig.getInstance().LIZLLL);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("set media Player percise loglever:");
                sb2.append(EngineGlobalConfig.getInstance().LIZLLL);
                TTVideoEngineLog.d(strLJ2, StringBuilderCache.release(sb2));
            }
        } else {
            this.e.setIntOption(984, EngineGlobalConfig.getInstance().LIZJ);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ3 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("set media Player loglever:");
                sb3.append(EngineGlobalConfig.getInstance().LIZJ);
                TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
            }
        }
        if (EngineGlobalConfig.getInstance().LJ >= 0) {
            this.e.setIntOption(1502, EngineGlobalConfig.getInstance().LJ);
        }
        AudioProcessor audioProcessor = this.S8;
        if (audioProcessor != null) {
            ((MediaPlayerWrapper) this.e).setAudioProcessor(audioProcessor);
        }
        C0IKZ c0ikz = this.U8;
        c0ikz.getClass();
        for (Map.Entry entry : new HashMap(c0ikz.LIZ).entrySet()) {
            ((MediaPlayerWrapper) this.e).setTraitObject(((Integer) entry.getKey()).intValue(), (TraitObject) entry.getValue());
        }
        this.e.setIntOption(48, this.jb);
        int i2 = this.c5;
        if (i2 > 0) {
            this.e.setIntOption(252, i2);
        }
        this.e.setIntOption(149, this.te ? 1 : 0);
        int i3 = EngineGlobalConfig.getInstance().LJI;
        if (i3 > 0) {
            this.e.setIntOption(580, i3);
        } else {
            this.e.setIntOption(580, this.C2.getIntOption(581));
        }
        if (this.o3.LJFF == 1) {
            this.e.setIntOption(254, this.C2.getIntOption(333));
            this.e.setIntOption(400, this.C2.getIntOption(332));
            this.e.setIntOption(90, this.C2.getIntOption(120));
            this.e.setIntOption(215, this.C2.getIntOption(324));
            this.e.setIntOption(216, this.C2.getIntOption(323));
            int i4 = this.O5;
            if (i4 == 1) {
                this.e.setIntOption(212, i4);
                this.e.setIntOption(213, this.P5);
            }
            if (this.C2.getIntOption(401) == 1) {
                this.e.setIntOption(184, 1);
            }
            this.e.setIntOption(279, this.C2.getIntOption(485));
            if (this.C2.getIntOption(339) == 1) {
                this.e.setIntOption(280, this.C2.getIntOption(339));
            }
            this.e.setIntOption(401, this.C2.getIntOption(488));
        }
        if (this.o3.LJFF <= 0) {
            this.e.setIntOption(4007, this.M6);
        }
        int intOption2 = this.C2.getIntOption(675);
        if (C469000IKp.LIZLLL(this.y) != null) {
            MediaPlayer mediaPlayer = this.e;
            if (intOption2 == -1) {
                intOption2 = C469000IKp.LIZLLL(this.y).getVideoRefInt(230);
            }
            mediaPlayer.setIntOption(662, intOption2);
        } else {
            this.e.setIntOption(662, intOption2);
        }
        if (this.C2.getIntOption(956) != -1) {
            this.e.setIntOption(1003, this.C2.getIntOption(956));
            for (int i5 = 0; i5 < this.oe.size(); i5++) {
                this.e.setStringOption(1002, this.oe.get(i5));
            }
        }
        int intOption3 = this.C2.getIntOption(650);
        if ((intOption3 == 2 || intOption3 == 4) && this.Y8 != null) {
            this.C2.setIntOption(620, 1);
            this.C2.setIntOption(613, 1);
            this.e.setIntOption(820, 1);
            this.e.setIntOption(333, 1);
            if (intOption3 == 4) {
                this.Z = true;
            }
        }
        this.e.setIntOption(333, this.C2.getIntOption(613));
        MediaPlayer mediaPlayer2 = this.e;
        if (mediaPlayer2 instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer2).setFrameMetadataListener(new C0IK7(this));
        }
        LJJIIJ();
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJZZI(97, this.te ? 1 : 0);
            this.s7.LJJZZI(93, this.C2.getIntOption(564));
            this.s7.LJJZZI(94, this.C2.getIntOption(565));
            this.s7.LJJZZI(55, this.C2.getIntOption(543));
            this.s7.LJJZZI(96, C0IOV.LIZ.LJIILJJIL() ? 1 : 0);
            int i6 = EngineGlobalConfig.getInstance().LJI;
            int intOption4 = this.C2.getIntOption(581);
            if (intOption4 > 0 || i6 > 0) {
                C2378381Hwn c2378381Hwn2 = this.s7;
                if (intOption4 > 0) {
                    i6 = intOption4;
                }
                c2378381Hwn2.LJIJ("bytevc1_decoder_opt", Integer.valueOf(i6));
            }
            if (this.C2.getIntOption(371) > 0) {
                this.s7.LJIJ("open_voice_early", Integer.valueOf(this.C2.getIntOption(371)));
            }
            if (this.C2.getIntOption(1300) > 0) {
                this.s7.LJIJ("mask_delay_loading", Integer.valueOf(this.C2.getIntOption(1300)));
            }
            if (this.C2.getIntOption(1302) > 0) {
                this.s7.LJIJ("mask_range_req", Integer.valueOf(this.C2.getIntOption(1302)));
            }
            if (this.C2.getIntOption(1215) > 0) {
                this.s7.LJIJ("preload_gear", Integer.valueOf(this.C2.getIntOption(1215)));
            }
            if (this.C2.getIntOption(984) != 0) {
                this.s7.LJIJ("pre_decode", 1);
            }
            if (this.C2.getIntOption(981) > 0) {
                this.s7.LJIJ("async_res", Integer.valueOf(this.C2.getIntOption(981)));
            }
            if (this.C2.getIntOption(983) > 0) {
                this.s7.LJIJ("a_directbuf", Integer.valueOf(this.C2.getIntOption(983)));
            }
            if (this.C2.getIntOption(991) > 0) {
                this.s7.LJIJ("auto_disconnect_cpu", Integer.valueOf(this.C2.getIntOption(991)));
            }
            if (this.C2.getIntOption(992) > 0) {
                this.s7.LJIJ("v_2nd_frame", Integer.valueOf(this.C2.getIntOption(992)));
            }
            if (this.C2.getIntOption(993) > 0) {
                this.s7.LJIJ("giveback_codec_early", Integer.valueOf(this.C2.getIntOption(993)));
            }
            if (this.C2.getIntOption(998) > 0) {
                this.s7.LJIJ("query_adapt_playback", Integer.valueOf(this.C2.getIntOption(998)));
            }
            if (this.C2.getIntOption(1114) > 0) {
                this.s7.LJIJ("codecpool_extend", Integer.valueOf(this.C2.getIntOption(1114)));
            }
            if (this.C2.getIntOption(1117) > 0) {
                this.s7.LJIJ("opti_hwdec2swdec", Integer.valueOf(this.C2.getIntOption(1117)));
            }
            if (this.C2.getIntOption(977) > 0) {
                this.s7.LJIJ("codec_surface_reuse", Integer.valueOf(this.C2.getIntOption(977)));
            }
            if (this.C2.getIntOption(850) > 0) {
                this.s7.LJIJ("decoder_drop", 2);
            } else if (this.C2.getIntOption(205) > 0) {
                this.s7.LJIJ("decoder_drop", 1);
            }
            if (1 == this.C2.getIntOption(861)) {
                this.s7.LJIJ("hw_decoder_drop", 3);
            } else if (1 == this.C2.getIntOption(854)) {
                this.s7.LJIJ("hw_decoder_drop", 1);
            } else if (1 == this.C2.getIntOption(855)) {
                this.s7.LJIJ("hw_decoder_drop", 2);
            }
            if (this.C2.getIntOption(214) > 0) {
                this.s7.LJIJ("skip_audio_out", Integer.valueOf(this.C2.getIntOption(214)));
            }
            if (this.C2.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME) > 0) {
                this.s7.LJIJ("ai_barrage", Integer.valueOf(this.C2.getIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
            }
            if (this.C2.getLongOption(709) > 0) {
                this.s7.LJIJ("precise_pause", 1);
            }
            if (this.C2.getIntOption(586) > 0) {
                this.s7.LJIJ("pre_demux", 1);
            }
            if (this.C2.getIntOption(561) > 0) {
                this.s7.LJIJ("demux_nonblock_read", Integer.valueOf(this.C2.getIntOption(561)));
            }
            if (this.C2.getIntOption(705) > 0) {
                this.s7.LJIJ("av_interlaced_check", Integer.valueOf(this.C2.getIntOption(705)));
            }
            if (this.C2.getIntOption(603) > 0) {
                this.s7.LJIJ("clear_mdl_cache", Integer.valueOf(this.C2.getIntOption(603)));
            }
            if (this.C2.getIntOption(1400) > 0) {
                this.s7.LJIJ("xHEAAC_audio_support", Integer.valueOf(this.C2.getIntOption(1400)));
            }
            if (this.C2.getIntOption(552) > 0) {
                this.s7.LJIJ(" no_buffer_update", Integer.valueOf(this.C2.getIntOption(552)));
            }
            if (this.C2.getIntOption(953) > 0) {
                this.s7.LJIJ("query_win", Integer.valueOf(this.C2.getIntOption(953)));
            }
            if (this.C2.getIntOption(955) > 0) {
                this.s7.LJIJ("mediacodec_async", Integer.valueOf(this.C2.getIntOption(955)));
            }
            if (this.C2.getIntOption(587) == 1 && this.C2.getIntOption(588) == 1) {
                this.s7.LJIJ("force_disable_oes_render", 1);
            }
            if (this.C2.getIntOption(591) > 0) {
                this.s7.LJIJ("bytevc2_opt", 1);
            }
            if (this.C2.getIntOption(683) > 0) {
                this.s7.LJIJ("audiomem_intergration", 1);
            }
            if (this.C2.getIntOption(685) > 0) {
                this.s7.LJIJ("lower_buffering_capacity", 1);
            }
            if (this.C2.getIntOption(686) > 0) {
                this.s7.LJIJ("downgrade_asynccodec", 1);
            }
            if (this.C2.getIntOption(687) > 0) {
                this.s7.LJIJ("mediacodec_sync_clode", 1);
            }
            if (this.C2.getIntOption(688) > 0) {
                this.s7.LJIJ("seek_buffering", 1);
            }
            if (this.C2.getIntOption(1100) > 0) {
                this.s7.LJIJ("async_set_surface", 1);
            }
            if (this.C2.getIntOption(0) > 0) {
                this.s7.LJIJ("cache", Integer.valueOf(this.C2.getIntOption(0)));
            }
            if (LIZIZ(42027, 0) > 0) {
                this.s7.LJIJ("out_thread_optimize", 1);
            }
            if (C469000IKp.LIZLLL(this.y) != null && C469000IKp.LIZLLL(this.y).getVideoRefBool(253)) {
                this.s7.LJIJ("mb_refactor", 1);
            }
        }
    }

    public final void LLIFFJFJJ(boolean z) {
        super.setIsMute(z);
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean getLooping(boolean z) {
        return this.W;
    }

    @Override // X.InterfaceC2178721A8l
    public final void putMediaExtraInfo(JSONObject jSONObject) {
        this.Zf = jSONObject;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCacheControlEnabled(boolean z) {
        this.w8 = z;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCacheFilePathListener(C0IMI c0imi) {
        this.m7 = c0imi;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDataSource(DataSource dataSource) {
        this.e7 = dataSource;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setGroupID(String str) {
        this.g8 = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLensParams(Bundle bundle) {
        this.v9 = bundle;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLoadControl(LoadControl loadControl) {
        this.ya = loadControl;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setNetworkClient(TTVNetClient tTVNetClient) {
        this.d7 = tTVNetClient;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayerEventListener(C0IM6 c0im6) {
        this.n7 = c0im6;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setTTHlsDrmToken(String str) {
        this.ib = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoEngineGetInfoListener(C0IM4 c0im4) {
        this.o7 = c0im4;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener) {
        this.l7 = videoEngineInfoListener;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoEngineSimpleCallback(C2351041Gtn c2351041Gtn) {
        setVideoEngineCallback(c2351041Gtn);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoModel(VideoModel videoModel) {
        setVideoModel((IVideoModel) videoModel);
    }

    public final void LJJLI(boolean z) {
        super.setLooping(z);
        this.s7.LJJIIZI = z;
    }

    public final String LJJZZIII(String str) {
        return LJL(str, null, null);
    }

    @Override // X.InterfaceC2178721A8l
    public final void addVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.h7.e.addIfAbsent(videoEngineCallback);
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final int getIntOption(int i) {
        return LJJIJL(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final long getLongOption(int i) {
        return LJJIJLIJ(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final String getStringOption(int i) {
        return LJJIZ(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final void removeVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.h7.e.remove(videoEngineCallback);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setABRListener(C0IMD c0imd) {
        this.h7.getClass();
    }

    @Override // X.InterfaceC2178721A8l
    public final void setGearStrategyEngineConfig(C0IKX c0ikx) {
        if (c0ikx == null) {
            return;
        }
        this.Nb = c0ikx;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setRadioMode(boolean z) {
        setIntOption(480, z ? 1 : 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSARChangeListener(C0IMF c0imf) {
        this.h7.getClass();
    }

    @Override // X.InterfaceC2178721A8l
    public final void setStreamInfoListener(InterfaceC469440IMh interfaceC469440IMh) {
        this.h7.d = interfaceC469440IMh;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        setSurfaceHolder(surfaceHolder, false);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoBufferDetailListener(C0IMK c0imk) {
        this.h7.getClass();
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoURLRouteListener(C0IMN c0imn) {
        this.h7.getClass();
    }

    @Override // X.InterfaceC2178721A8l
    public final void updateDaspSignal(DaspSignal daspSignal) {
        this.Yf.add(daspSignal);
    }

    public final void LLIL(int i) {
        VideoSurface videoSurface = this.Y8;
        if (videoSurface != null) {
            videoSurface.setIntOption(1, i);
        }
    }

    public final boolean LLJJIJI(int i) {
        if (((LIZIZ(489, this.Wa) >> i) & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2178721A8l
    public final C0IMS getMetrics(int i) {
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn == null) {
            return null;
        }
        return c2378381Hwn.LJIJJLI(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final Map<String, Object> getStrategyLogData(String str) {
        return C0IOV.LIZ.LJIIJJI(this.y.LIZ, str);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDecryptionKey(String str) {
        TTVideoEngineLog.i(LJ(), "setDecryptionKey");
        this.d8 = str;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ILB] */
    @Override // X.InterfaceC2178721A8l
    public final void setMaskInfoListener(C0IM8 c0im8) {
        this.i7 = c0im8;
        if (this.za == null) {
            this.za = new MaskInfo() { // from class: X.0ILB
                @Override // com.ss.ttm.player.MaskInfo
                public final void onMaskInfoCallback(int i, int i2, String str) {
                    C468760IJr c468760IJr = this.LIZ;
                    if (c468760IJr.i7 != null && c468760IJr.LIZIZ(499, c468760IJr.Ad) > 0) {
                        this.LIZ.i7.LIZIZ(i, i2, str);
                    }
                }
            };
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSpeedShiftConfig(C0IMB c0imb) {
        this.Ma = 3;
        this.C2.setIntOption(419, 3);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setTokenUrlTemplate(String str) {
        this.f8 = str;
        C0INU c0inu = this.Yd;
        if (c0inu != null) {
            c0inu.LJ(str);
        }
    }

    public static String LLJI(Map map) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "gecro3str2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final boolean LJLILLLLZI(VideoInfo videoInfo) {
        String valueStr = videoInfo.getValueStr(6);
        if (!TextUtils.isEmpty(valueStr)) {
            if (valueStr.equals("dash") || valueStr.equals("mpd")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJLJJLL(Resolution resolution) {
        boolean z;
        String strLJZL = LJZL(resolution);
        if (this.v8) {
            if (resolution == Resolution.Auto) {
                z = true;
            } else {
                z = false;
            }
            this.v8 = z;
            this.s7.LJJZ(strLJZL);
        }
        C2378241HwZ c2378241HwZ = this.s7.LJI;
        if (c2378241HwZ != null) {
            c2378241HwZ.LJIJJLI = strLJZL;
        }
    }

    public final void LJLL(IVideoModel iVideoModel) throws JSONException, NumberFormatException {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(301, 0, 0, iVideoModel);
        } else {
            LJJJJ(iVideoModel);
        }
    }

    public final String LJZL(Resolution resolution) {
        if (resolution == null) {
            return "nil";
        }
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        if (iVideoModelLIZLLL != null) {
            return iVideoModelLIZLLL.resolutionToString(resolution);
        }
        return resolution.toString(VideoRef.TYPE_VIDEO);
    }

    public final boolean LLILIL(boolean z) {
        C2378381Hwn c2378381Hwn;
        int iLIZIZ = LIZIZ(110, this.J8);
        if ((iLIZIZ == 1 || z) && (c2378381Hwn = this.s7) != null) {
            c2378381Hwn.LJLL(86, "localDNS");
        }
        if (iLIZIZ == 1) {
            return true;
        }
        if (iLIZIZ == 0) {
            return false;
        }
        return z;
    }

    public final synchronized void LLILLJJLI(SurfaceHolder surfaceHolder) {
        if (this.q7 == null) {
            C0IMT c0imt = new C0IMT(this.bg);
            this.q7 = c0imt;
            CallbackContextCarrier.captureAndSet(c0imt);
            surfaceHolder.addCallback(c0imt);
        }
    }

    public final void LLILLL(boolean z) {
        if (z) {
            this.P7 = true;
            this.Q7 = SystemClock.currentThreadTimeMillis();
        } else {
            this.P7 = false;
            this.Q7 = 0L;
        }
    }

    public final void LLL(VideoSurface videoSurface) {
        if (videoSurface == null) {
            TTVideoEngineLog.w(LJ(), "tmpSurface == null");
        } else {
            this.Te.set(false);
            videoSurface.setOnDrawFrameListener(new C0IK9(this, videoSurface));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void asyncInitSR(boolean z) {
        this.y9 = z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]asyncInitSR = ");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void dynamicControlSR(boolean z) {
        this.B9 = z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]dynamicControlSR = ");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final float getFloatOption(int i) {
        if (i != 474) {
            return LJJIJIL(i);
        }
        C2181731AKa c2181731AKa = this.p4;
        if (c2181731AKa == null) {
            return 0.0f;
        }
        return c2181731AKa.LIZ;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getSubtitleContentInfo(int i) {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null || !(mediaPlayer instanceof MediaPlayerWrapper)) {
            return null;
        }
        return ((MediaPlayerWrapper) mediaPlayer).getSubtitleContent(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final void ignoreSRResolutionLimit(boolean z) {
        this.x9 = z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]ignoreSRResolutionLimit ignore=");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAIBarrageUrl(String str) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AIBarrage: setUrl ");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.rd = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setBarrageMaskHeadLen(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBarrageMaskHeadLen ");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.ia = i;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setBarrageMaskUrl(String str) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBarrageMaskUrl ");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.qd = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDataSource(IMediaDataSource iMediaDataSource) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(13, 0, 0, iMediaDataSource);
            return;
        }
        LJJIFFI();
        this.E8 = iMediaDataSource;
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn == null) {
            return;
        }
        c2378381Hwn.LJLJLJ(7, null);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setEncodedKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TTVideoEngineLog.i(LJ(), "setEncodedKey");
        this.e8 = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLocalURL(String str) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(18, 0, 0, str);
        } else {
            LJJJZ(str);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setMirrorHorizontal(boolean z) {
        if (this.pd.LIZ(false)) {
            this.pd.LIZLLL(29, z ? 1 : 0);
            return;
        }
        VideoSurface videoSurface = this.Y8;
        if (videoSurface == null) {
            return;
        }
        this.a5 = z;
        videoSurface.setIntOption(30, z ? 1 : 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setMirrorVertical(boolean z) {
        if (this.pd.LIZ(false)) {
            this.pd.LIZLLL(30, z ? 1 : 0);
            return;
        }
        VideoSurface videoSurface = this.Y8;
        if (videoSurface == null) {
            return;
        }
        this.b5 = z;
        videoSurface.setIntOption(31, z ? 1 : 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayAuthToken(String str) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(31, 0, 0, str);
        } else {
            LLJ(str);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayItem(TTVideoEnginePlayItem tTVideoEnginePlayItem) {
        if (tTVideoEnginePlayItem == null) {
            return;
        }
        if (this.pd.LIZ(false)) {
            this.pd.LJ(17, 0, 0, tTVideoEnginePlayItem);
        } else {
            LJJLIIIIJ(tTVideoEnginePlayItem);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setUnSupportSampleRates(int[] iArr) {
        if (!isInHousePlayer()) {
            return;
        }
        if (this.pd.LIZ(false)) {
            this.pd.LJ(51, 0, 0, iArr);
        } else {
            LLIIIJ(iArr);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoID(String str) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(14, 0, 0, str);
        } else {
            LJJLIIIJLLLLLLLZ(str);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoInfoListener(VideoInfoListener videoInfoListener) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoInfoListener ");
            sb.append(videoInfoListener);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.k7 = videoInfoListener;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoModel(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return;
        }
        if (this.pd.LIZ(false)) {
            this.pd.LJ(16, 0, 0, iVideoModel);
        } else {
            LJJLIIJ(iVideoModel);
        }
    }

    public static boolean LLJJJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.startsWith("mem://bash") && !lowerCase.startsWith("mem://hls") && !C434510Gu6.LIZ(str) && !C434510Gu6.LIZIZ(str)) {
            return false;
        }
        return true;
    }

    public final void LJJLIL(final InterfaceC469190ILi interfaceC469190ILi) {
        if (interfaceC469190ILi == null) {
            TTVideoEngineLog.e(LJ(), "_doSnapshot listener is null");
            return;
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(4032, 1);
            this.e.takeScreenshot(new MediaPlayer.OnScreenshotListener() { // from class: X.0IKo
                @Override // com.ss.ttm.player.MediaPlayer.OnScreenshotListener
                public final void onTakeScreenShotCompletion(Bitmap bitmap) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJ = this.LIZIZ.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("_doSnapshot = ");
                        sb.append(bitmap);
                        TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
                    }
                    interfaceC469190ILi.LIZ(0, 0, bitmap);
                }
            });
            this.e.setIntOption(4032, 0);
        } else {
            TTVideoEngineLog.e(LJ(), "_doSnapshot player is null");
            interfaceC469190ILi.LIZ(0, 0, null);
        }
    }

    public final void LJLJJI(String str) {
        if (this.s7 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f1606O = jCurrentTimeMillis;
            this.s7.LJJLIIIJL(LIZIZ(110, this.J8));
            if (PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
                this.s7.LLF(this.o3.LJJIFFI);
            }
            this.s7.LJIJJ(jCurrentTimeMillis, str, C21717719sK.LJ);
            if (!PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
                this.o3.LJJIFFI = this.s7.LJJIIZI();
            }
        }
    }

    public final void LLIIIJ(int[] iArr) {
        int length = iArr.length;
        if (length <= 0) {
            return;
        }
        int length2 = MediaPlayer.MEDIA_PLAYER_SUPPORT_SAMPLERATES.length;
        this.A8 = 0;
        int i = 0;
        do {
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                if (MediaPlayer.MEDIA_PLAYER_SUPPORT_SAMPLERATES[i2] == iArr[i]) {
                    this.A8 = (1 << i2) | this.A8;
                    break;
                }
                i2++;
            }
            i++;
        } while (i < length);
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(111, this.A8);
        }
    }

    public final String[] LLILLIZIL(String[] strArr) {
        if (LIZIZ(302, this.d5) == 0) {
            return strArr;
        }
        for (int i = 0; i < strArr.length; i++) {
            if (!TextUtils.isEmpty(strArr[i])) {
                strArr[i] = TTHelper.LIZ(strArr[i]);
            }
        }
        return strArr;
    }

    public final boolean LLJJIJIIJIL(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return false;
        }
        if ((!iVideoModel.hasFormat(IVideoModel.Format.DASH) || !LLJJIJI(1)) && (!iVideoModel.hasFormat(IVideoModel.Format.MP4) || !LLJJIJI(2))) {
            return false;
        }
        return iVideoModel.isSupportBash();
    }

    public final void LLLI(String str) {
        if (this.Ye != 1) {
            return;
        }
        if (str != null) {
            int iMin = 3900;
            if (str.length() > 3900) {
                int length = str.length();
                int i = 0;
                while (iMin < length) {
                    TTVideoEngineLog.d(LJ(), str.substring(i, iMin));
                    i += 3900;
                    iMin = Math.min(iMin + 3900, length);
                }
                TTVideoEngineLog.i(LJ(), str.substring(i, iMin));
                return;
            }
        }
        TTVideoEngineLog.i(LJ(), str);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configResolution(Resolution resolution) throws JSONException, NumberFormatException {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configResolution ");
            sb.append(resolution);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (resolution == null) {
            return;
        }
        LJJIJIIJI(resolution, null);
    }

    @Override // X.InterfaceC2178721A8l
    public final void initSRStrategyConfig(C0IK5 c0ik5) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]initSRStrategyConfig mSRStrategy=");
            sb.append(this.D9);
            sb.append(" config=");
            sb.append(c0ik5);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (c0ik5 == null) {
            return;
        }
        this.C9 = true;
        c0ik5.LJJI = 1;
        C0IK0 c0ik0 = this.D9;
        c0ik0.LIZJ = 0;
        c0ik0.LJIIJJI(c0ik5);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ILD] */
    @Override // X.InterfaceC2178721A8l
    public final void setAIBarrageInfoListener(C0IME c0ime) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AIBarrage: set listen exist: ");
            sb.append(0);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Aa == null) {
            this.Aa = new MaskInfo() { // from class: X.0ILD
                @Override // com.ss.ttm.player.MaskInfo
                public final void onMaskInfoCallback(int i, int i2, String str) {
                    this.LIZ.getClass();
                    TTVideoEngineLog.e(this.LIZ.LJ(), "AIBarrage listener is null or switcher is off");
                }
            };
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAdditionSubModel(InterfaceC469210ILk interfaceC469210ILk) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subtitle: set addition sub model: ");
            sb.append(interfaceC469210ILk.toString());
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setStringOption(1600, interfaceC469210ILk.toString());
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAudioProcessor(AudioProcessor audioProcessor) {
        if (this.T8 == 1 && this.pd.LIZ(false)) {
            this.pd.LJ(109, 441, 0, audioProcessor);
            return;
        }
        this.S8 = audioProcessor;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        ((MediaPlayerWrapper) mediaPlayer).setAudioProcessor(audioProcessor);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCustomStr(String str) {
        if (this.s7 != null && !TextUtils.isEmpty(str)) {
            if (str.length() > 512) {
                str = str.substring(0, 512);
                TTVideoEngineLog.i(LJ(), "customStr too long to be truncated!");
            }
            this.s7.LJIJI = str;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setGroupIdUseDataLoader(String str) {
        this.rg.LJI = str;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set groupID: ");
            sb.append(this.rg.LJI);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setIsMute(boolean z) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setIsMute:");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.pd.LIZ(false)) {
            this.pd.LIZLLL(10, z ? 1 : 0);
        } else {
            super.setIsMute(z);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setListener(VideoEngineListener videoEngineListener) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setListener ");
            sb.append(videoEngineListener);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.h7.b = videoEngineListener;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPreloaderItem(TTAVPreloaderItem tTAVPreloaderItem) {
        if (tTAVPreloaderItem == null) {
            this.h8 = false;
            return;
        }
        if (TextUtils.isEmpty(null)) {
            setVideoID(null);
        } else if (this.pd.LIZ(false)) {
            this.pd.LJ(15, 0, 0, tTAVPreloaderItem);
        } else {
            LJJLIIIJJI(tTAVPreloaderItem);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setReportLogEnable(boolean z) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setReportLogEnable ");
            sb.append(z);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        C2378381Hwn c2378381Hwn = this.s7;
        c2378381Hwn.LJLJJI = z;
        c2378381Hwn.LJI.LJJZZIII = z;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setResolutionMap(HashMap<String, Resolution> map) {
        if (map != null && map.size() > 0) {
            this.M8 = map;
            if (this.y.LIZLLL()) {
                C0IKR c0ikr = (C0IKR) this.y;
                c0ikr.LJIIIZ = map;
                IVideoModel iVideoModel = c0ikr.LJII;
                if (iVideoModel != null) {
                    iVideoModel.setUpResolution(map);
                    return;
                }
                return;
            }
            TTVideoEngineLog.e(LJ(), "setResolutionMap is only useful for videoModel");
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setRotation(int i) {
        if (this.pd.LIZ(false)) {
            this.pd.LIZLLL(28, i);
            return;
        }
        VideoSurface videoSurface = this.Y8;
        if (videoSurface == null) {
            return;
        }
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            i = 0;
        }
        this.Z4 = i;
        videoSurface.setIntOption(29, i);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setStartTime(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setStartTime:");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.T7 = i;
        this.s7.LJJIJIL = i;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSubAuthToken(String str) {
        String strLIZIZ = TTHelper.LIZIZ(str, null);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            try {
                TextUtils.isEmpty(new JSONObject(strLIZIZ).optString("GetSubtitleAuthToken"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "sesubaut1tok", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d(LJ(), O.C("setSubAuthToken ", str));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSubDesInfoModel(InterfaceC469200ILj interfaceC469200ILj) {
        if (TTVideoEngineLog.disableStringBuilderOptimize() && interfaceC469200ILj != null) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subtitle: set subtitle description info: ");
            sb.append(interfaceC469200ILj.toString());
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.pd.LJIIIZ(new ARunnableS150S0200000_11(this, interfaceC469200ILj, 18));
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSubInfoCallBack(C469410IMe c469410IMe) {
        int i;
        this.j7 = c469410IMe;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subtitle: set callback, null: %d");
            if (c469410IMe == null) {
                i = 1;
            } else {
                i = 0;
            }
            sb.append(i);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Ba == null) {
            this.Ba = new SubInfo() { // from class: X.0IMc
                @Override // com.ss.ttm.player.SubInfo
                public final void onSubLoadFinished(int i2) {
                    C468760IJr c468760IJr = this.LIZ;
                    if (c468760IJr.j7 != null && c468760IJr.Hd > 0) {
                        TTVideoEngineLog.d(c468760IJr.LJ(), "subtitle call back: finished old did call back");
                        this.LIZ.j7.LIZIZ();
                    } else {
                        TTVideoEngineLog.e(c468760IJr.LJ(), "mSubInfoCallBack is null or mEnableSub == 0");
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubSwitchCompleted(int i2, int i3) {
                    C468760IJr c468760IJr = this.LIZ;
                    C469410IMe c469410IMe2 = c468760IJr.j7;
                    if (c469410IMe2 != null && c468760IJr.Hd > 0) {
                        c469410IMe2.LIZLLL(i2, i3);
                    } else {
                        TTVideoEngineLog.e(c468760IJr.LJ(), "mSubInfoCallBack is null");
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubInfoCallback2(int i2, String str) {
                    C468760IJr c468760IJr = this.LIZ;
                    C469410IMe c469410IMe2 = c468760IJr.j7;
                    if (c469410IMe2 != null && c468760IJr.Hd > 0) {
                        c469410IMe2.LIZ(i2, str);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String strLJ2 = this.LIZ.LJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("subtitle: callback2: ");
                            sb2.append(str);
                            TTVideoEngineLog.d(strLJ2, StringBuilderCache.release(sb2));
                            return;
                        }
                        return;
                    }
                    TTVideoEngineLog.e(c468760IJr.LJ(), "mSubInfoCallBack is null or mEnableSub == 0");
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubLoadFinished2(int i2, String str) throws JSONException {
                    boolean z;
                    C468760IJr c468760IJr = this.LIZ;
                    if (c468760IJr.j7 != null && c468760IJr.Hd > 0) {
                        TTVideoEngineLog.d(c468760IJr.LJ(), "subtitle: call back: finished did call back");
                        if (i2 >= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            if (z) {
                                i2 = 0;
                            }
                            jSONObject.put("code", i2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.TTVideoEngineImplV2$8", "onSubLoadFinished2", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        this.LIZ.j7.getClass();
                        return;
                    }
                    TTVideoEngineLog.e(c468760IJr.LJ(), "mSubInfoCallBack is null or mEnableSub == 0");
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubInfoCallback(int i2, int i3, String str) throws JSONException {
                    C468760IJr c468760IJr = this.LIZ;
                    if (c468760IJr.j7 != null && c468760IJr.Hd > 0) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("info", str);
                            jSONObject.put("pts", i3);
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                TTVideoEngineLog.d(this.LIZ.LJ(), O.C("subtitle: callback: ", str));
                            }
                            this.LIZ.j7.LIZ(i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.TTVideoEngineImplV2$8", "onSubInfoCallback", "org/json/JSONException", ProfileManager.VERSION);
                            TTVideoEngineLog.e(this.LIZ.LJ(), "put content field failed");
                            return;
                        }
                    }
                    TTVideoEngineLog.e(c468760IJr.LJ(), "mSubInfoCallBack is null");
                }
            };
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSubInfoListener(C0IMJ c0imj) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subtitle: set info listener, null: %d");
            sb.append(1);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Ba == null) {
            this.Ba = new SubInfo() { // from class: X.0IL9
                @Override // com.ss.ttm.player.SubInfo
                public final void onSubLoadFinished(int i) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubLoadFinished2(int i, String str) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubSwitchCompleted(int i, int i2) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubInfoCallback2(int i, String str) {
                    this.LIZ.getClass();
                    TTVideoEngineLog.e(this.LIZ.LJ(), "mSubInfoListener is null");
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubInfoCallback(int i, int i2, String str) {
                    this.LIZ.getClass();
                    TTVideoEngineLog.e(this.LIZ.LJ(), "mSubInfoListener is null");
                }
            };
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceSync(Surface surface) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceSync = ");
            sb.append(C13Y0.LJ(surface));
            sb.append(",this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        LLIIIILZ(surface, LIZIZ(950, (int) this.ie), false, false);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoBufferListener(C0IML c0iml) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoBufferListener ");
            sb.append(c0iml);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.h7.c = c0iml;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoEngineSimpleCallback ");
            sb.append(videoEngineCallback);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.h7.a = videoEngineCallback;
    }

    @Override // X.InterfaceC2178721A8l
    public final void snapshot(InterfaceC469190ILi interfaceC469190ILi) {
        if (interfaceC469190ILi == null) {
            TTVideoEngineLog.d(LJ(), "snapshotListener is null");
            return;
        }
        if (this.Y8 == null) {
            TTVideoEngineLog.d(LJ(), "TextureSurface is null");
            interfaceC469190ILi.LIZ(0, 0, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putBoolean("origin_video", true);
            this.Y8.saveFrame(bundle, new C473880IbP(interfaceC469190ILi));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void updateSRStrategyConfig(C0IK5 c0ik5) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]updateSRStrategyConfig mSRStrategy=");
            sb.append(this.D9);
            sb.append(" config=");
            sb.append(c0ik5);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.D9.LJIIJJI(c0ik5);
    }

    @Override // X.AbstractC468780IJt
    public final void LJII(int i) {
        int iLIZIZ;
        if (this.y.LIZIZ()) {
            i = 100;
        }
        this.H0 = i;
        this.rg.LJJ(2, i);
        if (this.pd.LIZIZ()) {
            this.pd.LJII(403, i, 0, null);
        } else {
            this.h7.onBufferingUpdate(this.bg, i);
        }
        if ((TTVideoEngine.sColdStartOptimize && this.F == 1) || (iLIZIZ = LIZIZ(1218, this.Ie)) <= 0) {
            return;
        }
        C1281740jLl c1281740jLl = C469180ILh.LIZ;
        c1281740jLl.LIZJ = iLIZIZ;
        int iLIZIZ2 = LIZIZ(1219, this.Je);
        if (iLIZIZ2 == 0) {
            c1281740jLl.LIZIZ = 60;
        } else {
            c1281740jLl.LIZIZ = iLIZIZ2;
        }
        c1281740jLl.LJI(this.d);
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn == null) {
            return;
        }
        c2378381Hwn.LJIJ("metrics", 1);
    }

    public final float LJJIJIL(int i) {
        C2181731AKa c2181731AKa;
        MediaPlayer mediaPlayer = this.e;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv1", "dog6", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
        }
        if (i != 70) {
            if (i != 71) {
                if (i != 344) {
                    if (i == 474 && (c2181731AKa = this.p4) != null) {
                        return c2181731AKa.LIZ;
                    }
                } else {
                    return this.X5;
                }
            } else if (mediaPlayer != null) {
                return mediaPlayer.getFloatOption(150, 0.0f);
            }
            return 0.0f;
        }
        C0IKE c0ike = this.o3;
        if (c0ike.LJJI <= 0.0f && mediaPlayer != null) {
            c0ike.LJJI = mediaPlayer.getFloatOption(151, 0.0f);
        }
        return this.o3.LJJI;
    }

    public final void LJJLIIIIJ(TTVideoEnginePlayItem tTVideoEnginePlayItem) {
        boolean zIsExpired = tTVideoEnginePlayItem.isExpired();
        if (!TextUtils.isEmpty(tTVideoEnginePlayItem.playURL) && !zIsExpired) {
            LJJIFFI();
            if (!tTVideoEnginePlayItem.equals(this.q8)) {
                if (this.q8 != null) {
                    LJZ();
                }
                this.p8 = true;
                C0IKE c0ike = this.o3;
                c0ike.LJIIL = true;
                this.s8 = true;
                this.r8 = true;
                c0ike.LIZIZ = 0;
                this.G = false;
                this.V = 0;
                this.N7 = null;
            }
            C0IKE c0ike2 = this.o3;
            c0ike2.LJIIJJI = false;
            this.q8 = tTVideoEnginePlayItem;
            c0ike2.LJIIJ = 0L;
            Resolution resolution = tTVideoEnginePlayItem.resolution;
            if (resolution != null) {
                this.y.LIZIZ = resolution;
            }
            C0IKU c0iku = this.y;
            String str = tTVideoEnginePlayItem.vid;
            c0iku.LIZ = str;
            this.s7.LJLJLJ(2, str);
            if (this.y.LIZJ()) {
                this.y.getClass();
                return;
            }
            return;
        }
        setVideoID(tTVideoEnginePlayItem.vid);
    }

    public final void LJJLIIIJ(PlaybackParams playbackParams) {
        boolean z;
        super.setPlaybackParams(playbackParams);
        if (playbackParams != null && playbackParams.getSpeed() != -1.0f) {
            C0IK0 c0ik0 = this.D9;
            C0IK5 c0ik5 = new C0IK5();
            if (((int) (playbackParams.getSpeed() * 100.0f)) != 100) {
                z = true;
            } else {
                z = false;
            }
            c0ik5.LJIIZILJ = Boolean.valueOf(z);
            c0ik0.LJIIJJI(c0ik5);
        }
        if (this.e != null) {
            C0IK0 c0ik02 = this.D9;
            if (c0ik02.LIZJ == 0) {
                C0IKE c0ike = this.o3;
                if (c0ike.LJIILJJIL) {
                    boolean z2 = c0ik02.LIZLLL;
                    c0ike.LJ = z2 ? 1 : 0;
                    int i = c0ik02.LJ;
                    this.fe = i;
                    LLIZLLLIL(z2 ? 1 : 0, i);
                }
            }
        }
        if (playbackParams != null) {
            this.s7.LJLJJI(playbackParams);
        }
    }

    public final void LJJLIIIJJI(TTAVPreloaderItem tTAVPreloaderItem) {
        tTAVPreloaderItem.getClass();
        this.y.LIZIZ = Resolution.Standard;
        LJJIFFI();
        TTAVPreloaderItem tTAVPreloaderItem2 = this.i8;
        if (tTAVPreloaderItem2 != null && !tTAVPreloaderItem2.equals(tTAVPreloaderItem)) {
            LJZ();
            C0IKE c0ike = this.o3;
            c0ike.LJIIL = true;
            this.s8 = true;
            this.r8 = true;
            c0ike.LIZIZ = 0;
            this.G = false;
            this.V = 0;
            this.v7 = null;
            this.N7 = null;
        }
        C0IKE c0ike2 = this.o3;
        c0ike2.LJIIJJI = false;
        this.h8 = true;
        this.i8 = tTAVPreloaderItem;
        c0ike2.LJIIJ = 0L;
        this.y.LIZ = null;
        this.s7.LJLJLJ(3, null);
        if (this.y.LIZJ()) {
            this.y.getClass();
        }
        TTVideoEngineLog.i(LJ(), "set preloaderitem");
    }

    public final void LJJZ(String str) {
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            return;
        }
        Surface surface = this.i;
        SurfaceHolder surfaceHolderLLJILJIL = LLJILJIL();
        StringBuilder sb = new StringBuilder();
        sb.append(this);
        sb.append(" -> ");
        sb.append(str);
        sb.append(" dumpSurface: mSurface = ");
        sb.append(C13Y0.LJ(surface));
        if (surface != null) {
            sb.append(" isValid = ");
            sb.append(surface.isValid());
        }
        sb.append(", getRealSurfaceHolder() = ");
        sb.append(surfaceHolderLLJILJIL);
        if (surfaceHolderLLJILJIL != null) {
            Surface surface2 = surfaceHolderLLJILJIL.getSurface();
            sb.append(" surface = ");
            sb.append(C13Y0.LJ(surface2));
            if (surface2 != null) {
                sb.append(" isValid = ");
                sb.append(surface2.isValid());
            }
        }
        VideoSurface videoSurface = this.Y8;
        sb.append(", mTextureSurface = ");
        sb.append(videoSurface);
        if (videoSurface != null) {
            sb.append(" isValid = ");
            sb.append(videoSurface.isValid());
        }
        TTVideoEngineLog.d(LJ(), sb.toString());
    }

    public final void LJLJLJ(Error error) {
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            C0IKN c0ikn = this.L0;
            if (c0ikn != null) {
                c2378381Hwn.LIZIZ.LLD = c0ikn.LIZJ();
                this.s7.LJJJJIZL(this.kg, this.L0.LIZIZ());
            }
            this.s7.LJJIJL(C469000IKp.LIZJ(this.y), error);
            String string = error.toString();
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZIZ(44, this.g8, string, !this.g1);
        }
        this.qg.LJIIIIZZ(error);
        VideoSurface videoSurface = this.Y8;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        this.o3.LJIIJJI = false;
        this.g1 = true;
        if (this.pd.LIZIZ()) {
            this.pd.LJII(409, 0, 0, error);
        } else {
            this.h7.onError(error);
        }
        this.v2 = 0;
        this.R = 0;
        this.o3.LJIILLIIL = true;
        if (PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
            LJLI();
        }
    }

    public final void LLD(boolean z) {
        C2378381Hwn c2378381Hwn;
        TTVideoEngineLog.i(LJ(), "seek complete");
        if (z && (c2378381Hwn = this.s7) != null) {
            c2378381Hwn.LJLIIIL(169);
        }
        if (!isInHousePlayer()) {
            this.o3.LJIILIIL = false;
            this.T = 0L;
            C2378381Hwn c2378381Hwn2 = this.s7;
            if (c2378381Hwn2 != null) {
                c2378381Hwn2.LJJJLL();
                this.s7.LJZI();
            }
        }
        if (this.O7) {
            this.O7 = false;
            LLILLL(false);
            C2378381Hwn c2378381Hwn3 = this.s7;
            if (c2378381Hwn3 != null) {
                c2378381Hwn3.LLD(true);
            }
        }
        if (LLLFZ()) {
            this.Y8.setIntOption(33, 1);
        }
        if (this.U != null) {
            if (this.pd.LIZIZ()) {
                this.pd.LJII(414, z ? 1 : 0, 0, null);
            } else {
                this.U.onCompletion(z);
            }
        }
        this.qg.LJIILIIL(z);
    }

    public final void LLIIII(String str) {
        this.ud = str;
        if (!TextUtils.isEmpty(str) && this.Id > 0) {
            this.e.setIntOption(618, this.Hd);
            this.e.setStringOption(617, this.ud);
            this.s7.LJLIIL(83, System.currentTimeMillis());
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sub option: ");
            sb.append(this.Hd);
            sb.append("sub thread: ");
            sb.append(this.Id);
            sb.append(" url:");
            sb.append(this.ud);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LLIZ(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i(LJ(), "doOpenAesBoost open=" + i + " mHasFirstFrameShown=" + this.o3.LJIILJJIL);
        }
        if (this.Y8 != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putInt("action", 19);
                bundle.putInt("effect_type", 28);
                bundle.putInt("int_value", 1);
                this.Y8.setEffect(bundle);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "doOpenAesBoost", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.i(LJ(), "doOpenAesBoost exp = " + e);
            }
        }
    }

    public final boolean LLJJIJIL(IVideoModel iVideoModel) {
        boolean z;
        boolean z2;
        if (iVideoModel == null) {
            return false;
        }
        if (this.H2 > 0) {
            if (this.C2.getIntOption(33) == 1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = this.u4;
        }
        if (this.H2 > 0) {
            if (this.C2.getIntOption(671) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = this.v4;
        }
        if (iVideoModel.hasFormat(IVideoModel.Format.DASH)) {
            return true;
        }
        if (iVideoModel.hasFormat(IVideoModel.Format.MP4)) {
            if (!z || !LLJJIJIIJIL(iVideoModel)) {
                return false;
            }
            return true;
        }
        IVideoModel.Format format = IVideoModel.Format.HLS;
        if (!iVideoModel.hasFormat(format) || !z2 || !iVideoModel.hasFormat(format) || !iVideoModel.isSupportHLSSeamlessSwitch()) {
            return false;
        }
        return true;
    }

    public final void LLLIIIL(int i) {
        if (this.n != i) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playback state changed, prev:");
                sb.append(this.n);
                sb.append(", current:");
                sb.append(i);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            this.n = i;
            if (this.pd.LIZIZ()) {
                this.pd.LJII(400, this.n, 0, null);
            } else {
                this.h7.onPlaybackStateChanged(this.bg, this.n);
            }
            if (PlayerSettingCenter.getEngineInstanceCountReport()) {
                TTVideoEngineMonitor.getInstance(this.d).engineStateChange(this.ge, i);
                return;
            }
            TTVideoEngineMonitor tTVideoEngineMonitor = this.u7;
            if (tTVideoEngineMonitor == null) {
                return;
            }
            tTVideoEngineMonitor.engineStateChange(this.ge, i);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(C0ILW c0ilw) throws JSONException, NumberFormatException {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(32, 0, 0, c0ilw);
            return;
        }
        String[] strArr = c0ilw.LIZIZ;
        LJJJLL(c0ilw.LIZLLL, c0ilw.LIZJ, strArr, c0ilw.LIZ);
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setLooping(boolean z) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLooping:");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.pd.LIZ(false)) {
            this.pd.LIZLLL(6, z ? 1 : 0);
        } else {
            LJJLI(z);
        }
        String strLJ2 = LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("set looping value:");
        sb2.append(z ? 1 : 0);
        TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setPlaybackParams(PlaybackParams playbackParams) {
        if (playbackParams != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPlaybackParams:");
            sb.append(playbackParams);
            sb.append(", speed:");
            sb.append(playbackParams.getSpeed());
            sb.append(", pitch:");
            sb.append(playbackParams.getPitch());
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.o = playbackParams;
        if (this.pd.LIZ(false)) {
            this.pd.LJ(53, 0, 0, playbackParams);
        } else {
            LJJLIIIJ(playbackParams);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurface(Surface surface) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setsurface = ");
            sb.append(C13Y0.LJ(surface));
            sb.append(", pre-surface:");
            sb.append(C13Y0.LJ(this.i));
            sb.append(",this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (surface == null) {
            this.ra = System.currentTimeMillis();
        }
        if (PlayerSettingCenter.getOptimizeSetSurfaceApi()) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "Optimize Set Surface Api");
            }
            if (this.pd.LIZ(false)) {
                LJJLIIIJLJLI(surface, -1L, false);
                return;
            } else {
                LJJLIIIJLJLI(surface, 0L, false);
                return;
            }
        }
        if (this.pd.LIZ(false)) {
            this.pd.LJ(54, 0, 0, surface);
        } else {
            LJJLIIIJLJLI(surface, 0L, false);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceHolderSync(SurfaceHolder surfaceHolder) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceHolderSync = ");
            sb.append(surfaceHolder);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (surfaceHolder == null) {
            this.ra = System.currentTimeMillis();
        }
        if (PlayerSettingCenter.getOptimizeSetSurfaceApi()) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "Optimize Set Surface Api");
            }
            if (this.pd.LIZ(false)) {
                LJJLIIIJL(surfaceHolder, false, this.ie);
                return;
            } else {
                LJJLIIIJL(surfaceHolder, false, 0L);
                return;
            }
        }
        if (this.pd.LIZ(false)) {
            if (this.pd.LJIIJJI(LIZIZ(950, (int) this.ie), surfaceHolder, 55, 0, 0) || surfaceHolder == null) {
                return;
            }
            this.sa = 1;
            return;
        }
        LJJLIIIJL(surfaceHolder, false, 0L);
    }

    @Override // X.InterfaceC2178721A8l
    public final void snapshot2(InterfaceC469190ILi interfaceC469190ILi) {
        if (this.Y8 != null) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't use player snapshot, textureSurface = ");
            sb.append(this.Y8);
            TTVideoEngineLog.w(strLJ, StringBuilderCache.release(sb));
            interfaceC469190ILi.LIZ(0, 0, null);
            return;
        }
        if (this.pd.LIZ(false)) {
            if (!this.pd.LJIIJJI(this.ie, interfaceC469190ILi, 58, 0, 0)) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("snapshot timeout = ");
                sb2.append(this.ie);
                TTVideoEngineLog.e(strLJ2, StringBuilderCache.release(sb2));
                interfaceC469190ILi.LIZ(0, 0, null);
                return;
            }
            return;
        }
        LJJLIL(interfaceC469190ILi);
    }

    @Override // X.AbstractC468780IJt
    public final void LJIIIIZZ(MediaPlayer mediaPlayer) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive onCompletion,this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        C2378381Hwn c2378381Hwn = this.s7;
        C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.LJLLJ = 1;
        }
        if (!this.W) {
            this.o3.LJIILL = true;
            LLLIIIL(0);
            C0IKN c0ikn = this.L0;
            if (c0ikn != null) {
                c0ikn.LJ();
                this.s7.LIZIZ.LLD = this.L0.LIZJ();
                this.s7.LJJJJIZL(this.kg, this.L0.LIZIZ());
            }
            LLIILII(this.o3.LJII, true);
            C2378381Hwn c2378381Hwn2 = this.s7;
            int i = this.o3.LJII;
            C2378391Hwo c2378391Hwo2 = c2378381Hwn2.LIZIZ;
            if (c2378391Hwo2 != null) {
                c2378391Hwo2.LJLIIIL = i;
            }
            LLIIZ();
            this.s7.LJJIJIL(3);
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZJ(45, this.g8, !this.g1);
            this.o3.LJIILJJIL = false;
            this.R7 = false;
            this.y7 = -1L;
            this.z7 = -1L;
            this.S7 = false;
            this.O7 = false;
            LLILLL(false);
            this.V = 0;
            this.P = false;
            C0IKE c0ike = this.o3;
            c0ike.LJIIJJI = false;
            this.L = true;
            c0ike.LJIILIIL = false;
            LLIL(3);
            VideoSurface videoSurface = this.Y8;
            if (videoSurface != null) {
                videoSurface.setIntOption(33, 0);
            }
            if (PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
                LJLI();
            }
        } else {
            c2378381Hwn.LJJIIZ++;
            C0HKT.LIZJ(String.valueOf(System.currentTimeMillis()), c2378381Hwn.LLIZLLLIL);
        }
        if (this.pd.LIZIZ()) {
            this.pd.LJII(408, 0, 0, null);
        } else {
            this.h7.onCompletion(this.bg);
        }
        if (mediaPlayer.isOSPlayer()) {
            this.f1605J = false;
        }
        this.T7 = 0;
    }

    public final long LJJIJLIJ(int i) {
        MediaPlayer mediaPlayer = this.e;
        long longOption = -1;
        try {
            if (i != 81) {
                if (i != 315) {
                    if (i != 461) {
                        if (i != 614) {
                            if (i != 615) {
                                switch (i) {
                                    case 60:
                                        if (this.Qd < 0 && mediaPlayer != null) {
                                            this.Qd = mediaPlayer.getLongOption(171, 0L);
                                        }
                                        return this.Qd;
                                    case 61:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getLongOption(73, 0L);
                                        }
                                        break;
                                    case BaseNotice.CREATOR /* 62 */:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getLongOption(72, 0L);
                                        }
                                        break;
                                    case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getLongOption(63, -1L);
                                        }
                                        break;
                                    case 64:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getLongOption(468, -1L);
                                        }
                                        break;
                                    default:
                                        if (this.H2 > 0) {
                                            return this.C2.getLongOption(i);
                                        }
                                        break;
                                }
                            } else {
                                longOption = this.z7;
                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                    String strLJ = LJ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("get mRenderStartTime:");
                                    sb.append(longOption);
                                    TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
                                    return longOption;
                                }
                            }
                        } else {
                            longOption = this.y7;
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                String strLJ2 = LJ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("get mPlayStartTime:");
                                sb2.append(longOption);
                                TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                                return longOption;
                            }
                        }
                    } else {
                        return this.rg.LJIILL;
                    }
                } else if (mediaPlayer != null) {
                    return mediaPlayer.getLongOption(46, 0L);
                }
            } else if (mediaPlayer != null) {
                longOption = mediaPlayer.getLongOption(ReportExperiment.MASK_REPORT, 0L);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ3 = LJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("get value of KeyIsLastBufferSizeU64: ");
                    sb3.append(longOption);
                    TTVideoEngineLog.i(strLJ3, StringBuilderCache.release(sb3));
                    return longOption;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv1", "dog5", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
        }
        return longOption;
    }

    public final String LJJIZ(int i) {
        MediaPlayer mediaPlayer = this.e;
        String string = "";
        try {
            if (i != 80) {
                if (i != 82) {
                    if (i != 462) {
                        if (i != 477) {
                            if (i != 716) {
                                if (i != 957) {
                                    if (i == 1001 && mediaPlayer != null) {
                                        return mediaPlayer.getStringOption(482);
                                    }
                                } else if (mediaPlayer != null) {
                                    return mediaPlayer.getStringOption(1002);
                                }
                            } else if (mediaPlayer != null) {
                                return mediaPlayer.getStringOption(473);
                            }
                        } else {
                            C2378381Hwn c2378381Hwn = this.s7;
                            if (c2378381Hwn != null) {
                                return c2378381Hwn.LJJIIZ(47);
                            }
                        }
                    } else {
                        Map<String, C0ILS> map = this.J7;
                        if (map != null) {
                            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                                String str = (String) entry.getKey();
                                C0ILS c0ils = (C0ILS) entry.getValue();
                                if (str != null && c0ils != null) {
                                    HashMap map2 = new HashMap();
                                    map2.put("ip", c0ils.LIZ);
                                    map2.put("dns", c0ils.LIZIZ);
                                    map2.put("dns_cache_open", Integer.valueOf(c0ils.LIZJ));
                                    map2.put("server_dns_open", Integer.valueOf(c0ils.LIZLLL));
                                    map2.put("url_desc", c0ils.LJ);
                                    string = map2.toString();
                                }
                            }
                        }
                    }
                } else {
                    if (TTVideoEngine.isForceUsePluginPlayer()) {
                        return MediaPlayerWrapper.getPluginVersion();
                    }
                    return TTPlayerConfiger.getValue(14, "");
                }
            } else if (mediaPlayer != null) {
                return mediaPlayer.getStringOption(142);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv1", "dog7", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
        }
        return string;
    }

    public final void LJJJZ(final String str) {
        if ((str != null && !str.equals(this.y.getUrl()) && (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 1L) || this.M)) || this.ng == 1) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set local url:");
                sb.append(str);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            LJJIFFI();
            C0IKE c0ike = this.o3;
            c0ike.LIZIZ = 0;
            this.G = false;
            this.V = 0;
            c0ike.LJIIL = true;
            this.N7 = null;
        }
        this.M = true;
        this.o3.LJIIJJI = false;
        C0IKU c0iku = this.y;
        C0IKU c0iku2 = new C0IKU(str) { // from class: X.0ILY
            public String LJ;

            @Override // X.C0IKU, X.InterfaceC469260ILp
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C0IKU, X.InterfaceC469260ILp
            public final String getUrl() {
                return this.LJ;
            }

            @Override // X.C0IKU, X.InterfaceC469260ILp
            public final void setUrl(String str2) {
                this.LJ = str2;
            }

            {
                this.LJ = str;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof C0ILY) && ((C0ILY) obj).LJ.equals(this.LJ)) {
                    return true;
                }
                return false;
            }
        };
        this.y = c0iku2;
        LLLIIII(c0iku, c0iku2);
        this.o3.LJIIJ = 0L;
        this.s7.LJLJLJ(0, "");
        if (this.y.LIZJ()) {
            this.y.getClass();
        }
        C0IKU c0iku3 = this.y;
        Resolution resolution = Resolution.Undefine;
        c0iku3.LIZIZ = resolution;
        this.s7.LJJ(LJZL(resolution), "");
    }

    public final void LJJLIIIJLLLLLLLZ(String str) {
        if ((str != null && !str.equals(this.y.LIZ) && (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 1L) || this.M)) || this.ng == 1) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set video id:");
                sb.append(str);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            LJJIFFI();
            C0IKE c0ike = this.o3;
            c0ike.LJIIL = true;
            this.s8 = true;
            this.r8 = true;
            c0ike.LIZIZ = 0;
            this.G = false;
            this.V = 0;
            this.N7 = null;
        }
        this.M = true;
        this.o3.LJIIJJI = false;
        C0IKU c0iku = this.y;
        C0ILL c0ill = new C0ILL(str);
        this.y = c0ill;
        LLLIIII(c0iku, c0ill);
        C0ILL c0ill2 = (C0ILL) this.y;
        int i = this.j5;
        String str2 = this.i5;
        c0ill2.LJIIL = i;
        c0ill2.LJIIJJI = str2;
        this.o3.LJIIJ = 0L;
        this.s7.LJLJLJ(5, str);
        if (this.y.LIZJ()) {
            this.y.getClass();
        }
    }

    public final void LJLJLLL(String str) {
        int i;
        boolean z;
        int i2;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hostnameURL:");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        C0IKE c0ike = this.o3;
        if (c0ike.LJIJJLI) {
            TTVideoEngineLog.w(LJ(), "_parseDNS should stop");
            return;
        }
        c0ike.LIZIZ = 2;
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJLIIIJJI(0, System.currentTimeMillis());
        }
        try {
            URL url = new URL(str);
            C0H45 c0h45 = new C0H45(this.d, getNetClientSetByUser(), url.getHost());
            this.w7 = c0h45;
            c0h45.LIZLLL = new C0H4D(this) { // from class: X.0IKB
                public final WeakReference<C468760IJr> LIZ;

                @Override // X.C0H4D
                public final void onCancelled() {
                    TTVideoEngineLog.i(AbstractC468780IJt.LJFF(this.LIZ.get()), "dns cancelled");
                }

                {
                    this.LIZ = new WeakReference<>(this);
                }

                @Override // X.C0H4D
                public final void onRetry(Error error) {
                    if (error != null) {
                        return;
                    }
                    C468760IJr c468760IJr = this.LIZ.get();
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        AbstractC468780IJt.LJFF(c468760IJr);
                        StringBuilderCache.get().append("fetcher should retry, error:");
                        throw new NullPointerException("toString");
                    }
                    if (c468760IJr == null) {
                        return;
                    }
                    c468760IJr.s7.LJIILLIIL.add(error);
                }

                @Override // X.C0H4D
                public final void onCompletion(JSONObject jSONObject, Error error) throws JSONException, NumberFormatException {
                    String strOptString;
                    C468760IJr c468760IJr = this.LIZ.get();
                    if (c468760IJr == null) {
                        return;
                    }
                    if (c468760IJr.o3.LJIJJLI) {
                        TTVideoEngineLog.w(AbstractC468780IJt.LJFF(c468760IJr), "MyDNSCompletionListener should stop");
                        return;
                    }
                    if (error != null) {
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String strLJFF = AbstractC468780IJt.LJFF(c468760IJr);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("dns failed:");
                            sb2.append(error.toString());
                            TTVideoEngineLog.e(strLJFF, StringBuilderCache.release(sb2));
                        }
                        c468760IJr.LLJL(error);
                        return;
                    }
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("ip");
                        long jOptLong = jSONObject.optLong("time");
                        String strOptString2 = jSONObject.optString("dns_type");
                        C2378381Hwn c2378381Hwn2 = c468760IJr.s7;
                        if (c2378381Hwn2 != null) {
                            c2378381Hwn2.LJJLIIIJ(jOptLong);
                            c468760IJr.s7.LJLL(86, strOptString2);
                        }
                    } else {
                        strOptString = null;
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        c468760IJr.LLJL(new Error("", -9997, "DNS result empty"));
                        TTVideoEngineLog.e(AbstractC468780IJt.LJFF(c468760IJr), "dns parse empty");
                    } else if (c468760IJr.pd.LIZ(false)) {
                        c468760IJr.pd.LJ(300, 0, 0, strOptString);
                    } else {
                        c468760IJr.LJJJIL(strOptString);
                    }
                }
            };
            if (this.v2 != 0) {
                this.w7.LJIIL = true;
            }
            C0H45 c0h452 = this.w7;
            if (this.F8) {
                i = 1;
            } else {
                i = 0;
            }
            if (LIZIZ(18, i) == 1) {
                z = true;
            } else {
                z = false;
            }
            c0h452.LJIILIIL = z;
            int iLIZIZ = LIZIZ(19, this.G8);
            if (iLIZIZ > 0) {
                this.w7.LJIILL = iLIZIZ;
            }
            if (this.R9) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (LIZIZ(403, i2) == 1 && iVideoModelLIZLLL != null) {
                C0H45 c0h453 = this.w7;
                c0h453.LJIILJJIL = true;
                JSONObject dnsInfo = iVideoModelLIZLLL.getDnsInfo();
                Long lValueOf = Long.valueOf(iVideoModelLIZLLL.getVideoRefLong(216));
                c0h453.LJIJ = dnsInfo;
                c0h453.LJIJI = lValueOf.longValue();
            }
            this.w7.LIZLLL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "par19", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.d(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIJI(int r8) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LLIIJI(int):void");
    }

    public final void LLIIL(MediaPlayer mediaPlayer) {
        boolean z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_tryRegisterMdlHandle, player type:");
            sb.append(mediaPlayer.getPlayerType());
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        boolean z2 = true;
        if ((!Fg && mediaPlayer.getPlayerType() == 1) || (LIZIZ(5010, this.u2 ? 1 : 0) != 0 && !Gg && mediaPlayer.getPlayerType() == 5)) {
            getClass();
            int i = DataLoaderHelper.LJJLIL;
            long jLJJJJIZL = C0IQ1.LIZ.LJJJJIZL(1003);
            if (jLJJJJIZL != -1) {
                this.rg.LJIL(1004, (int) mediaPlayer.setLongOption(LivePhotoEditExperiments.DEFAULT, jLJJJJIZL));
                if (mediaPlayer.getPlayerType() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Fg = z;
                if (mediaPlayer.getPlayerType() != 5) {
                    z2 = false;
                }
                Gg = z2;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get handle: ");
                sb2.append(jLJJJJIZL);
                TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
            }
        }
    }

    public final void LLJ(String str) {
        String strOptString;
        String strLIZIZ = TTHelper.LIZIZ(str, null);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            try {
                JSONObject jSONObject = new JSONObject(strLIZIZ);
                String strOptString2 = jSONObject.optString("GetPlayInfoToken");
                this.i5 = strOptString2;
                if (TextUtils.isEmpty(strOptString2)) {
                    this.i5 = strLIZIZ;
                }
                strOptString = jSONObject.optString("TokenVersion");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "doseplaut1tok", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.i5 = strLIZIZ;
            }
        } else {
            strOptString = "";
        }
        if (!TextUtils.isEmpty(strOptString) && strOptString.equals("V2")) {
            this.j5 = 4;
        } else {
            this.j5 = 2;
        }
        if (this.y.LIZ()) {
            C0ILL c0ill = (C0ILL) this.y;
            int i = this.j5;
            String str2 = this.i5;
            c0ill.LJIIL = i;
            c0ill.LJIIJJI = str2;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d(LJ(), "setPlayAuthToken " + str + " version = " + this.j5);
        }
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJJJLI = this.j5;
            c2378381Hwn.LJJJJLL = str;
        }
    }

    public final void LLJILLL(VideoSurface videoSurface) {
        Bundle bundle;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initSr,mTextureAlgType:");
            sb.append(this.e9);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.e9 != -1 && videoSurface != null) {
            if (this.v9 != null) {
                bundle = new Bundle(this.v9);
            } else {
                bundle = new Bundle();
            }
            bundle.putInt("effect_type", 5);
            bundle.putInt("action", 21);
            bundle.putInt("srAlgType", this.e9);
            bundle.putInt("srMaxSizeWidth", this.s9);
            bundle.putInt("srMaxSizeHeight", this.t9);
            bundle.putInt("enable_bmf", EngineGlobalConfig.getInstance().getEnableBmf());
            bundle.putInt("sr_backend", this.i9);
            bundle.putInt("scale_type", this.j9);
            bundle.putInt("pool_size", this.k9);
            bundle.putString("kernelBinPath", this.f9);
            bundle.putString("oclModleName", this.g9);
            bundle.putString("dspModleName", this.h9);
            bundle.putString("moduleName", "");
            bundle.putString("programCacheDir", this.l9);
            bundle.putInt("use_bmf_component", this.m9);
            bundle.putString("lib_path", this.u9);
            bundle.putInt("bmf_direct_invoke", this.n9);
            bundle.putBundle("init_config_bundle", this.o9);
            bundle.putBundle("pro_config_bun", this.p9);
            bundle.putInt("disable_reinit_effect_when_textarget_change", this.q9);
            videoSurface.setEffect(bundle);
        }
    }

    public final VideoSurface LLJJ(boolean z) {
        int i;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use sr tex = ");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        TextureRenderManager textureRenderManager = this.X8;
        if (textureRenderManager == null) {
            return null;
        }
        boolean z2 = false;
        if (LIZIZ(650, this.F9) != 0) {
            i = 4;
        } else {
            i = 0;
        }
        EffectConfig effectConfig = new EffectConfig();
        effectConfig.setEffectOpen(5, z ? 1 : 0);
        if (this.c9.LIZIZ()) {
            effectConfig.setEffectOpen(1, 1);
        }
        if (this.r9) {
            effectConfig.setEffectOpen(8, 1);
        }
        effectConfig.setEGLBitDepth(C0ILX.LIZLLL);
        effectConfig.setOpenRenderDirectly(this.N4);
        if (this.L4 == 1 || this.S4 == 1 || this.U4) {
            z2 = true;
        }
        VideoSurface videoSurfaceGenAvaiableSurface = textureRenderManager.genAvaiableSurface(effectConfig, i, z2);
        if (videoSurfaceGenAvaiableSurface != null) {
            if (z) {
                LLJILLL(videoSurfaceGenAvaiableSurface);
            }
            Iterator<InterfaceC469050IKu> it = this.c9.LIZ.values().iterator();
            while (it.hasNext()) {
                it.next().LIZLLL(videoSurfaceGenAvaiableSurface);
            }
            videoSurfaceGenAvaiableSurface.setIntOption(26, this.J4);
        }
        return videoSurfaceGenAvaiableSurface;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getDubbedMemUrl(List<C0INY> list) throws JSONException {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    for (C0INY c0iny : list) {
                        if (c0iny != null) {
                            if (!TextUtils.isEmpty(c0iny.LJIIIZ)) {
                                String strLJIJI = this.rg.LJIJI(LLJIJIL(c0iny.LJIIIZ, null, LIZIZ(161, this.O8), c0iny.LIZ(), Resolution.Undefine, null, null, null, null, 0L));
                                if (!TextUtils.isEmpty(strLJIJI)) {
                                    c0iny.LIZIZ = strLJIJI;
                                    c0iny.LIZJ = strLJIJI;
                                }
                            }
                            JSONObject jSONObjectLIZIZ = c0iny.LIZIZ();
                            if (jSONObjectLIZIZ != null) {
                                int i = c0iny.LIZ;
                                if (i == 0) {
                                    jSONArray.put(jSONObjectLIZIZ);
                                } else if (i == 1) {
                                    jSONArray2.put(jSONObjectLIZIZ);
                                }
                            }
                        }
                    }
                    jSONObject.put("dynamic_video_list", jSONArray);
                    jSONObject.put("dynamic_audio_list", jSONArray2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mem://bash/url_index:0/segment_format:1/");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    return StringBuilderCache.release(sb);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "gdubmem3ur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectURL(String str) throws JSONException, NumberFormatException {
        if (PlayerSettingCenter.getForceMdlInEngine()) {
            int i = DataLoaderHelper.LJJLIL;
            if (C0IQ1.LIZ.LJJJJZ()) {
                String strLJIJ = TTHelper.LJIJ(str);
                setDirectUrlUseDataLoader(str, strLJIJ);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ = LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("engine hook to mdl in setDirectURL. url:");
                    sb.append(str);
                    sb.append(", key:");
                    sb.append(strLJIJ);
                    TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
        }
        if (this.pd.LIZ(false)) {
            this.pd.LJ(19, 0, 0, str);
        } else {
            LJJJLIIL(str, new String[]{str});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(java.lang.String r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJJJIL(java.lang.String):void");
    }

    public final void LJJLIIJ(IVideoModel iVideoModel) {
        String str;
        if (TextUtils.isEmpty(iVideoModel.getVideoRefStr(2))) {
            TTVideoEngineLog.i(LJ(), "_doSetVideoModel vid is empty");
            return;
        }
        String str2 = null;
        if ((!iVideoModel.equals(C469000IKp.LIZLLL(this.y)) && (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 1L) || this.M)) || this.ng == 1) {
            TTVideoEngineLog.i(LJ(), "_doSetVideoModel VideoModel is new");
            LJJIFFI();
            C0IKE c0ike = this.o3;
            c0ike.LJIIL = true;
            this.s8 = true;
            this.r8 = true;
            c0ike.LIZIZ = 0;
            this.G = false;
            this.V = 0;
            this.v7 = null;
            this.N7 = null;
        }
        this.M = true;
        this.o3.LJIIJJI = false;
        C0IKU c0iku = this.y;
        C0IKR c0ikr = new C0IKR(iVideoModel);
        this.y = c0ikr;
        LLLIIII(c0iku, c0ikr);
        C0IKR c0ikr2 = (C0IKR) this.y;
        HashMap<String, Resolution> map = this.M8;
        c0ikr2.LJIIIZ = map;
        IVideoModel iVideoModel2 = c0ikr2.LJII;
        if (iVideoModel2 != null) {
            iVideoModel2.setUpResolution(map);
        }
        if (!TextUtils.isEmpty(((C0IKR) this.y).LJFF)) {
            this.s7.LJJZZI(172, 1);
        }
        boolean zHasFormat = C469000IKp.LIZLLL(this.y).hasFormat(IVideoModel.Format.DASH);
        this.x4 = zHasFormat;
        this.t4 = zHasFormat;
        this.C2.setIntOption(17, zHasFormat ? 1 : 0);
        C0IKU c0iku2 = this.y;
        Hashtable<String, C469620IMz> hashtable = C469600IMx.LIZIZ;
        String str3 = c0iku2.LIZ;
        if (c0iku2.LIZLLL()) {
            str = ((C0IKR) c0iku2).LJI;
        } else {
            str = null;
        }
        C469600IMx.LIZ(C469000IKp.LJ(c0iku2), str3, str, C469000IKp.LIZIZ(c0iku2));
        if (this.he == null) {
            this.he = new C0IKP(this.bg);
        }
        try {
            C469470IMk.LIZJ(this.he);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv1", "mdlfet1sto1", "java/lang/Throwable", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "fetcherMakerNew exception " + th);
            }
        }
        this.o8 = true;
        this.o3.LJIIJ = 0L;
        this.s7.LJLJLJ(4, this.y.LIZ);
        this.s7.LLFZ(iVideoModel);
        if (this.y.LIZJ()) {
            this.y.getClass();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set video model, fallback api:");
            sb.append(C469000IKp.LIZIZ(this.y));
            sb.append(",keyseed:");
            C0IKU c0iku3 = this.y;
            if (c0iku3.LIZLLL()) {
                str2 = ((C0IKR) c0iku3).LJI;
            }
            sb.append(str2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Ye == 1) {
            LLLI(C469000IKp.LIZLLL(this.y).toMediaInfoJsonString());
        }
    }

    public final DefaultABRModule LJLIIL(IVideoModel iVideoModel) throws NumberFormatException {
        boolean z;
        float averageDownloadSpeed;
        float averageDownloadSpeed2;
        float predictSpeed;
        float lastPredictConfidence;
        if (iVideoModel == null || (this.Qb == 0 && this.Sb == 0)) {
            return null;
        }
        if (!LLJJIJIL(iVideoModel) && this.Sb <= 0) {
            return null;
        }
        if (this.Qb != 1 && !this.Rb) {
            z = false;
        } else {
            z = true;
        }
        this.Rb = z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ABR] init ABR, algorithm type:");
            sb.append(TTVideoEngine.sABRAlgorithmType);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        ABRConfig.setSwitchSensitivity(LIZIZ(501, this.Vb));
        ABRConfig.setStallPenaltyParameter(LIZ(this.lc, 527));
        ABRConfig.setSwitchPenaltyParameter(LIZ(this.mc, 528));
        ABRConfig.setBandwidthParameter(LIZ(this.nc, 529));
        DefaultABRModule defaultABRModule = new DefaultABRModule();
        defaultABRModule.init(new IPlayStateSupplier(this) { // from class: X.0IM0
            public final WeakReference<C468760IJr> LIZ;
            public int LIZIZ = -1;
            public int LIZJ = -1;

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final Queue<IABRModuleSpeedRecord> getTimelineNetworkSpeed() {
                return null;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getNetworkState() {
                return C445690HSy.LJFF().LIZ;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentDownloadAudioBitrate() {
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null) {
                    return -1;
                }
                return c468760IJr.jc;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentDownloadAudioSegmentIndex() {
                MediaPlayer mediaPlayer;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
                    return -1;
                }
                return mediaPlayer.getIntOption(519, -1);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentDownloadVideoBitrate() {
                MediaPlayer mediaPlayer;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
                    return -1;
                }
                return mediaPlayer.getIntOption(601, -1);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentDownloadVideoSegmentIndex() {
                MediaPlayer mediaPlayer;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
                    return -1;
                }
                return mediaPlayer.getIntOption(520, -1);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentPlaybackTime() {
                MediaPlayer mediaPlayer;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
                    return -1;
                }
                return mediaPlayer.getCurrentPosition();
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getMaxCacheAudioTime() {
                MediaPlayer mediaPlayer;
                int intOption;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null || (intOption = mediaPlayer.getIntOption(24, -1)) <= 0) {
                    return 30000;
                }
                return intOption * 1000;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getMaxCacheVideoTime() {
                MediaPlayer mediaPlayer;
                int intOption;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null || (intOption = mediaPlayer.getIntOption(24, -1)) <= 0) {
                    return 30000;
                }
                return intOption * 1000;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getPlaySpeed() {
                PlaybackParams playbackParams;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (playbackParams = c468760IJr.o) == null) {
                    return 1.0f;
                }
                return playbackParams.getSpeed();
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getPlayerAudioCacheTime() {
                MediaPlayer mediaPlayer;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
                    return -1;
                }
                return (int) mediaPlayer.getLongOption(73, -1L);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getPlayerVideoCacheTime() {
                MediaPlayer mediaPlayer;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
                    return -1;
                }
                return (int) mediaPlayer.getLongOption(72, -1L);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getDownloadSpeed() {
                Map<String, String> downloadSpeed;
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null && (downloadSpeed = defaultSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO)) != null && downloadSpeed.get("download_speed") != null) {
                    return Float.parseFloat(downloadSpeed.get("download_speed"));
                }
                return -1.0f;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getLoaderType() {
                MediaPlayer mediaPlayer;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
                    return -1;
                }
                try {
                    return Integer.parseInt(mediaPlayer.getStringOption(CameraPositionSearchWaitTime.DEFAULT));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ttv21", "gloa1ty", "java/lang/Exception", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e);
                    return -1;
                }
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getNetworkSpeed() {
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null) {
                    float predictSpeed2 = defaultSpeedPredictor.getPredictSpeed(0);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJFF = AbstractC468780IJt.LJFF(this.LIZ.get());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[ABR] get network speed:");
                        sb2.append(predictSpeed2);
                        TTVideoEngineLog.d(strLJFF, StringBuilderCache.release(sb2));
                    }
                    return predictSpeed2;
                }
                return -1.0f;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getSpeedConfidence() {
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null) {
                    float lastPredictConfidence2 = defaultSpeedPredictor.getLastPredictConfidence();
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJFF = AbstractC468780IJt.LJFF(this.LIZ.get());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[ABR] get network confidence:");
                        sb2.append(lastPredictConfidence2);
                        TTVideoEngineLog.d(strLJFF, StringBuilderCache.release(sb2));
                    }
                    return lastPredictConfidence2;
                }
                return -1.0f;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final Map<String, IBufferInfo> getAudioBufferInfo() {
                List<VideoInfo> videoInfoList;
                HashMap map = new HashMap();
                IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.LIZ.get().y);
                if (iVideoModelLIZLLL != null && (videoInfoList = iVideoModelLIZLLL.getVideoInfoList()) != null && videoInfoList.size() != 0) {
                    for (VideoInfo videoInfo : videoInfoList) {
                        if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                            ABRBufferInfo aBRBufferInfo = new ABRBufferInfo();
                            String valueStr = videoInfo.getValueStr(15);
                            aBRBufferInfo.setStreamId(valueStr);
                            aBRBufferInfo.setFileAvailSize(TTVideoEngine.getCacheFileSize(valueStr));
                            if (videoInfo.getBitrateFitterInfo() != null) {
                                aBRBufferInfo.setHeadSize(r0.LIZIZ);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append(videoInfo.getValueInt(3));
                            map.put(StringBuilderCache.release(sb2), aBRBufferInfo);
                        }
                    }
                }
                return map;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final Map<String, IBufferInfo> getVideoBufferInfo() {
                List<VideoInfo> videoInfoList;
                HashMap map = new HashMap();
                IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.LIZ.get().y);
                if (iVideoModelLIZLLL != null && (videoInfoList = iVideoModelLIZLLL.getVideoInfoList()) != null && videoInfoList.size() != 0) {
                    for (VideoInfo videoInfo : videoInfoList) {
                        if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                            ABRBufferInfo aBRBufferInfo = new ABRBufferInfo();
                            String valueStr = videoInfo.getValueStr(15);
                            aBRBufferInfo.setStreamId(valueStr);
                            aBRBufferInfo.setFileAvailSize(TTVideoEngine.getCacheFileSize(valueStr));
                            if (videoInfo.getBitrateFitterInfo() != null) {
                                aBRBufferInfo.setHeadSize(r0.LIZIZ);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append(videoInfo.getValueInt(3));
                            map.put(StringBuilderCache.release(sb2), aBRBufferInfo);
                        }
                    }
                }
                return map;
            }

            {
                this.LIZ = new WeakReference<>(this);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final List<? extends ISegmentInfo> getSegmentInfoList(int i, int i2) {
                MediaPlayer mediaPlayer;
                Object objectOption;
                C468760IJr c468760IJr = this.LIZ.get();
                if (c468760IJr == null || (mediaPlayer = c468760IJr.e) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                if (i != this.LIZIZ) {
                    this.LIZIZ = i;
                    mediaPlayer.setIntOption(522, i);
                }
                if (i2 != this.LIZJ) {
                    this.LIZJ = i2;
                    mediaPlayer.setIntOption(523, i2);
                }
                if ((mediaPlayer instanceof MediaPlayerWrapper) && (objectOption = ((MediaPlayerWrapper) mediaPlayer).getObjectOption(521)) != null) {
                    for (Object obj : (Object[]) objectOption) {
                        arrayList.add(new C0H4K(obj));
                    }
                }
                return arrayList;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getAverageDownloadSpeed(int i, int i2, boolean z2) {
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null) {
                    return defaultSpeedPredictor.getAverageDownloadSpeed(i, i2, z2);
                }
                return -1.0f;
            }
        });
        defaultABRModule.setIntOptionForKey(34, LIZIZ(334, this.pc));
        defaultABRModule.setIntOptionForKey(35, LIZIZ(335, this.qc));
        defaultABRModule.setIntOptionForKey(6, this.rc);
        defaultABRModule.setIntOptionForKey(7, this.sc);
        defaultABRModule.setLongOptionForKey(26, this.o3.LJIIIZ);
        DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
        float f = 0.0f;
        if (defaultSpeedPredictor != null) {
            Map<String, String> downloadSpeed = defaultSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO);
            if (downloadSpeed != null && downloadSpeed.get("download_speed") != null) {
                f = Float.parseFloat(downloadSpeed.get("download_speed"));
            }
            predictSpeed = C2178741A8n.LJ.getPredictSpeed(0);
            lastPredictConfidence = C2178741A8n.LJ.getLastPredictConfidence();
            averageDownloadSpeed2 = C2178741A8n.LJ.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, 1, true);
            averageDownloadSpeed = C2178741A8n.LJ.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, this.Xb, false);
        } else {
            averageDownloadSpeed = 0.0f;
            averageDownloadSpeed2 = 0.0f;
            predictSpeed = 0.0f;
            lastPredictConfidence = 0.0f;
        }
        defaultABRModule.setFloatOptionForKey(25, f);
        defaultABRModule.setFloatOptionForKey(23, predictSpeed);
        defaultABRModule.setFloatOptionForKey(24, lastPredictConfidence);
        defaultABRModule.setFloatOptionForKey(27, averageDownloadSpeed2);
        defaultABRModule.setFloatOptionForKey(28, averageDownloadSpeed);
        defaultABRModule.setIntOptionForKey(21, C445690HSy.LJFF().LIZ);
        LLJZ(defaultABRModule, iVideoModel);
        return defaultABRModule;
    }

    @Override // X.AbstractC468780IJt
    public final void LJIIJJI(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2;
        boolean z;
        VideoSurface videoSurface;
        if (this.o3.LJIJJLI || (mediaPlayer2 = this.e) == null) {
            return;
        }
        TTVideoEngineLog.i(LJ(), "receive onPrepared");
        int intOption = mediaPlayer2.getIntOption(141, -1);
        int intOption2 = mediaPlayer2.getIntOption(44, -1);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPrepared mediaFormat ");
            sb.append(intOption2);
            sb.append(", videoCodecID ");
            sb.append(intOption);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        int iLIZIZ = 0;
        if (!PlayerSettingCenter.getErrorCntResetOpt()) {
            this.v2 = 0;
        }
        this.x2 = null;
        this.o3.LJII = mediaPlayer.getDuration();
        this.f1605J = true;
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJJJL();
            C2378381Hwn c2378381Hwn2 = this.s7;
            int i = this.o3.LJII;
            c2378381Hwn2.LJJIJIIJIL = i;
            c2378381Hwn2.LJI.LJJIIZ = i;
        }
        getVideoWidth();
        getVideoHeight();
        if (this.pd.LIZIZ()) {
            this.pd.LJII(405, 0, 0, null);
        } else {
            this.h7.onPrepared(this.bg);
        }
        LJJZ("onPrepared");
        if (LIZIZ(681, this.Ue ? 1 : 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        int intOption3 = mediaPlayer2.getIntOption(1746, 0);
        int intOption4 = mediaPlayer2.getIntOption(49039, 0);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mPausedBeforePrepared:");
            sb2.append(this.H);
            sb2.append(", mShouldPlay:");
            sb2.append(this.o3.LJIJJ);
            sb2.append(", mIsStartPlayAutomatically:");
            sb2.append(this.g1);
            sb2.append(", mIsPreDecodeAutoPause:");
            sb2.append(this.x8);
            sb2.append(", skip start:");
            sb2.append(z);
            sb2.append(", isOsPlayer:");
            sb2.append(isPlayerType(2));
            sb2.append(", enablePlayInterfaceRefactor:");
            sb2.append(intOption3);
            sb2.append(", smartFlowKeyValue:");
            sb2.append(intOption4);
            TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
        }
        if (intOption3 != 0) {
            if (this.o3.LJIJJ && !this.H && this.g1) {
                mediaPlayer.start();
            } else if (this.I) {
                mediaPlayer.pause();
            }
        } else if (!z && ((!this.H && this.o3.LJIJJ) || (!isPlayerType(2) && !this.g1 && this.x8))) {
            mediaPlayer.start();
        } else if (this.I && intOption4 == 3) {
            mediaPlayer.pause();
        }
        if (this.O7 && !this.o3.LJIJJ) {
            mediaPlayer.start();
            mediaPlayer.pause();
            LLIL(2);
        }
        if (!TextUtils.isEmpty(this.ud) && this.O7 && this.Id > 0) {
            mediaPlayer2.setIntOption(618, this.Hd);
            mediaPlayer2.setStringOption(617, this.ud);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ3 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sub option: ");
                sb3.append(this.Hd);
                sb3.append(" url:");
                sb3.append(this.ud);
                TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
            }
        }
        if (this.o != null && isPlayerType(2)) {
            mediaPlayer.setPlaybackParams(this.o);
            this.s7.LJLJJI(this.o);
        }
        int intOption5 = mediaPlayer.getIntOption(62, -100);
        int intOption6 = mediaPlayer.getIntOption(61, -100);
        if (intOption5 == 0) {
            this.s7.LJJZZI(12, 1);
        } else {
            this.s7.LJJZZI(12, 0);
        }
        if (intOption6 == 0) {
            this.s7.LJJZZI(13, 1);
        } else {
            this.s7.LJJZZI(13, 0);
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ4 = LJ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("videoEnabled:");
            sb4.append(intOption5);
            sb4.append(",audioEnabled:");
            sb4.append(intOption6);
            TTVideoEngineLog.i(strLJ4, StringBuilderCache.release(sb4));
        }
        if (intOption5 == 0 && this.J6 == 1 && (videoSurface = this.Y8) != null) {
            this.J6 = 0;
            videoSurface.setIntOption(34, 0);
        }
        long longOption = mediaPlayer2.getLongOption(524, -1L);
        long longOption2 = mediaPlayer2.getLongOption(525, -1L);
        this.s7.LJLIIL(98, longOption);
        this.s7.LJLIIL(99, longOption2);
        if (LIZIZ(656, this.be ? 1 : 0) == 1 && !this.ae) {
            this.pd.LIZJ(24);
            this.ae = true;
        }
        if (mediaPlayer.isOSPlayer() && this.v1 == 1 && !this.o3.LJIILJJIL) {
            TTVideoEngineLog.i(LJ(), "OSPlayer in radioMode enter renderStart");
            LJLZ();
        }
        if (PlayerSettingCenter.getCcv2()) {
            iLIZIZ = this.y2.LIZIZ(42082, 0);
        } else {
            C435030Guw c435030Guw = this.eg;
            if (c435030Guw != null) {
                iLIZIZ = c435030Guw.LIZIZ(42082, 0);
            }
        }
        if (this.t7 != null && !this.xg && iLIZIZ > 0 && Bg.get() > 0) {
            this.xg = true;
            this.t7.LJII();
            C0IO8 c0io8 = this.t7;
            C0IO8.LJI(c0io8.LIZIZ, new ARunnableS150S0200000_11(c0io8, this.Ag, 24));
            TTVideoEngineLog.i(LJ(), "HeadsetMonitor addStateChangedListener");
        }
    }

    public final int LJJIJL(int i) {
        int iLIZIZ;
        long j;
        VideoInfo videoInfo;
        C2378241HwZ c2378241HwZ;
        MediaPlayer mediaPlayer = this.e;
        try {
            if (i != 0) {
                if (i != 4) {
                    if (i != 58) {
                        if (i != 59) {
                            if (i != 83) {
                                if (i != 84) {
                                    if (i != 301) {
                                        if (i != 302) {
                                            if (i != 424) {
                                                if (i != 425) {
                                                    if (i != 700) {
                                                        if (i != 701) {
                                                            if (i != 1417) {
                                                                if (i != 1418) {
                                                                    switch (i) {
                                                                        case 4:
                                                                            break;
                                                                        case 26:
                                                                            return this.Y7;
                                                                        case 29:
                                                                        case 494:
                                                                            return this.Qb;
                                                                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                                                            return this.u4 ? 1 : 0;
                                                                        case 52:
                                                                            if (this.O7) {
                                                                                return this.V;
                                                                            }
                                                                            return LJLIIIL();
                                                                        case 88:
                                                                            C2378381Hwn c2378381Hwn = this.s7;
                                                                            if (c2378381Hwn != null) {
                                                                                return c2378381Hwn.LJJIIJZLJL();
                                                                            }
                                                                            break;
                                                                        case BalanceExecutionNormalLow.ID /* 160 */:
                                                                            return this.L8;
                                                                        case 199:
                                                                            return this.V8;
                                                                        case 313:
                                                                            return this.U9 ? 1 : 0;
                                                                        case 343:
                                                                            if (mediaPlayer != null) {
                                                                                return mediaPlayer.getIntOption(643, 0);
                                                                            }
                                                                            break;
                                                                        case 371:
                                                                            if (mediaPlayer != null) {
                                                                                return mediaPlayer.getIntOption(540, -1);
                                                                            }
                                                                            break;
                                                                        case 499:
                                                                            return this.Ad;
                                                                        case 512:
                                                                            return this.Dd;
                                                                        case 525:
                                                                            return this.kc;
                                                                        case 530:
                                                                            return this.ba;
                                                                        case 533:
                                                                            return this.Hd;
                                                                        case 596:
                                                                            return this.q6;
                                                                        case 650:
                                                                            return this.F9;
                                                                        case 655:
                                                                            if (mediaPlayer != null) {
                                                                                return mediaPlayer.getIntOption(541, 0);
                                                                            }
                                                                            break;
                                                                        case 660:
                                                                            int i2 = this.fe;
                                                                            if (i2 >= 0) {
                                                                                VideoSurface videoSurface = this.Y8;
                                                                                if (videoSurface == null) {
                                                                                    if (!this.o3.LJIIJJI) {
                                                                                        return -7897;
                                                                                    }
                                                                                    return -7893;
                                                                                }
                                                                                if (videoSurface.getIntOption(10) != 1) {
                                                                                    TextureRenderManager textureRenderManager = this.X8;
                                                                                    if (textureRenderManager != null && textureRenderManager.isSRRenderAvaiable(0)) {
                                                                                        return -7894;
                                                                                    }
                                                                                    return -7889;
                                                                                }
                                                                                if (this.Y8.getIntOption(6) != 1) {
                                                                                    return -7899;
                                                                                }
                                                                                return 0;
                                                                            }
                                                                            return i2;
                                                                        case 667:
                                                                            IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
                                                                            if (iVideoModelLIZLLL != null && (videoInfo = iVideoModelLIZLLL.getVideoInfo(this.y.LIZIZ, 0, (Map<Integer, String>) null)) != null) {
                                                                                return videoInfo.getValueInt(41);
                                                                            }
                                                                            return 0;
                                                                        case 950:
                                                                            j = this.ie;
                                                                            break;
                                                                        case 1071:
                                                                            if (this.Y8 == null) {
                                                                                if (mediaPlayer != null) {
                                                                                    return mediaPlayer.getIntOption(139, -1);
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                            break;
                                                                        case 1403:
                                                                            C2378381Hwn c2378381Hwn2 = this.s7;
                                                                            if (c2378381Hwn2 != null && (c2378241HwZ = c2378381Hwn2.LJI) != null) {
                                                                                return c2378241HwZ.LJJIJL;
                                                                            }
                                                                            break;
                                                                        case 1405:
                                                                            return this.q;
                                                                        default:
                                                                            switch (i) {
                                                                                case 40:
                                                                                    C2378381Hwn c2378381Hwn3 = this.s7;
                                                                                    if (c2378381Hwn3 != null) {
                                                                                        return c2378381Hwn3.LJJJJI;
                                                                                    }
                                                                                    break;
                                                                                case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                                                                    C2378381Hwn c2378381Hwn4 = this.s7;
                                                                                    if (c2378381Hwn4 != null) {
                                                                                        j = c2378381Hwn4.LJJJJIZL;
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                                                                    if (mediaPlayer != null) {
                                                                                        return mediaPlayer.getIntOption(153, -1);
                                                                                    }
                                                                                    break;
                                                                                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                                                                    C0IKE c0ike = this.o3;
                                                                                    if (c0ike.LJI < 0 && mediaPlayer != null) {
                                                                                        c0ike.LJI = mediaPlayer.getIntOption(157, -1);
                                                                                    }
                                                                                    return this.o3.LJI;
                                                                                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                                                                    if (this.C1 < 0 && mediaPlayer != null) {
                                                                                        this.C1 = mediaPlayer.getIntOption(158, -1);
                                                                                    }
                                                                                    return this.C1;
                                                                                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                                                                                    if (this.H1 < 0 && mediaPlayer != null) {
                                                                                        this.H1 = mediaPlayer.getIntOption(141, -1);
                                                                                    }
                                                                                    return this.H1;
                                                                                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                                                                    if (this.L1 < 0 && mediaPlayer != null) {
                                                                                        this.L1 = mediaPlayer.getIntOption(140, -1);
                                                                                    }
                                                                                    return this.L1;
                                                                                default:
                                                                                    switch (i) {
                                                                                        case 256:
                                                                                            if (mediaPlayer != null) {
                                                                                                return mediaPlayer.getIntOption(989, 0);
                                                                                            }
                                                                                            break;
                                                                                        case 257:
                                                                                            return this.p;
                                                                                        case 258:
                                                                                            return this.r;
                                                                                        default:
                                                                                            return super.getIntOption(i);
                                                                                    }
                                                                            }
                                                                    }
                                                                } else {
                                                                    return this.Gd;
                                                                }
                                                            } else {
                                                                return this.zd;
                                                            }
                                                        } else if (mediaPlayer != null) {
                                                            return mediaPlayer.getIntOption(569, -1);
                                                        }
                                                    } else if (mediaPlayer != null) {
                                                        return mediaPlayer.getIntOption(961, -1);
                                                    }
                                                } else {
                                                    return this.X9;
                                                }
                                            } else {
                                                return this.W9;
                                            }
                                        } else {
                                            return this.d5;
                                        }
                                    } else {
                                        return this.rg.LJIILLIIL(301);
                                    }
                                } else {
                                    C0IKN c0ikn = this.L0;
                                    if (c0ikn != null) {
                                        iLIZIZ = c0ikn.LIZJ.LIZIZ();
                                        j = iLIZIZ;
                                    }
                                }
                            } else {
                                C0IKN c0ikn2 = this.L0;
                                if (c0ikn2 != null) {
                                    iLIZIZ = c0ikn2.LIZIZ.LIZIZ();
                                    j = iLIZIZ;
                                }
                            }
                            return (int) j;
                        }
                        if (this.Od == -1 && mediaPlayer != null) {
                            this.Od = mediaPlayer.getIntOption(402, -1);
                        }
                        return this.Od;
                    }
                    if (this.Pd == -1 && mediaPlayer != null) {
                        this.Pd = mediaPlayer.getIntOption(403, -1);
                    }
                    return this.Pd;
                }
                return this.J4;
            }
            if (mediaPlayer != null) {
                return mediaPlayer.getIntOption(24, -1);
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv1", "dog3", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJL(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJLJL(java.lang.String):void");
    }

    public final void LJLLILLLL(boolean z) throws JSONException, NumberFormatException {
        String str;
        String str2;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_play, mState:");
            sb.append(this.o3.LIZIZ);
            sb.append(", byPlay:");
            sb.append(z);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.o3.LJIIJJI = true;
        this.H = false;
        if (z && !this.b7) {
            C2181731AKa c2181731AKa = new C2181731AKa(this.bg, C2178741A8n.LIZLLL, C2178741A8n.LJ);
            this.p4 = c2181731AKa;
            getClass();
            int i = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            dataLoaderHelper.LJJIFFI.LIZJ(0);
            try {
                dataLoaderHelper.LIZIZ = c2181731AKa;
                dataLoaderHelper.LJJIFFI.LJFF(0);
                this.b7 = true;
                this.s7.LJJZZI(17, TTVideoEngine.sTestSpeedSampleInterval);
                this.s7.LJJZZI(18, TTVideoEngine.sIsReportTestSpeedInfo);
                this.s7.LJJZZI(19, TTVideoEngine.sReportSpeedInfoMaxWindowSize);
                this.s7.LJI.LJJLIIJ = TTVideoEngine.sNetSpeedAbrPredictType;
            } catch (Throwable th) {
                dataLoaderHelper.LJJIFFI.LJFF(0);
                throw th;
            }
        }
        if (this.S9 == null) {
            TransmitHandler transmitHandler = new TransmitHandler(TTHelper.LJIIJJI());
            QmiHandler.setName2(transmitHandler, "TTVideoEngineImplV2__play_mHandler");
            this.S9 = transmitHandler;
        }
        this.qg.LJIIJJI(z);
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            if (z) {
                c2378381Hwn.LJLIIIL(64);
                if (this.y7 < 0) {
                    this.y7 = SystemClock.elapsedRealtime();
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJ2 = LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("mPlayStartTime:");
                        sb2.append(this.y7);
                        sb2.append(", curT:");
                        sb2.append(System.currentTimeMillis());
                        TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                    }
                }
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
                C469520IMp.LIZJ(-4, this.g8, !this.g1);
            } else {
                c2378381Hwn.LJJZZI(31, 1);
                this.s7.LJLIIIL(65);
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache2 = C469520IMp.LIZ;
                C469520IMp.LIZJ(-3, this.g8, !this.g1);
            }
            C2378381Hwn c2378381Hwn2 = this.s7;
            C469520IMp.LIZ(this.g8);
            c2378381Hwn2.getClass();
            this.s7.LJJJJJL(z);
        }
        C0IKE c0ike = this.o3;
        int i2 = c0ike.LIZIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 6) {
                            C469110ILa c469110ILa = c0ike.LJJII;
                            if (c469110ILa.LIZJ) {
                                str2 = c469110ILa.LIZIZ;
                            } else {
                                str2 = c469110ILa.LIZ;
                            }
                            LJLLJ(str2, this.c7);
                            return;
                        }
                        return;
                    }
                } else {
                    if (LJIJJLI()) {
                        if (!this.y.LIZIZ() && !this.y.LIZJ() && this.B8 == null && this.E8 == null) {
                            if (this.h8) {
                                System.currentTimeMillis();
                                this.i8.getClass();
                                this.i8.getClass();
                                LJLJJI(null);
                                this.i8.getClass();
                                LLIIIL(null, this.c7);
                                return;
                            }
                            if (this.p8) {
                                LJLJJI(this.y.LIZ);
                                LLIIIL(this.q8.playURL, this.c7);
                                return;
                            }
                            LJLJJI(this.y.LIZ);
                            Map<String, C0ILS> map = this.J7;
                            if (map != null) {
                                C0ILS c0ils = (C0ILS) ((HashMap) map).get(this.o3.LJJII.LIZ);
                                if (c0ils != null) {
                                    c0ils.LIZIZ = "FromCache";
                                    ((HashMap) this.J7).put(this.o3.LJJII.LIZ, c0ils);
                                    LLILII();
                                }
                            }
                            C469110ILa c469110ILa2 = this.o3.LJJII;
                            if (c469110ILa2.LIZJ) {
                                str = c469110ILa2.LIZIZ;
                            } else {
                                str = c469110ILa2.LIZ;
                            }
                            LJLLJ(str, this.c7);
                            return;
                        }
                        LJLJJI(this.y.LIZ);
                        LLIIIL(this.y.getUrl(), this.c7);
                        return;
                    }
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJ3 = LJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("_replayOrResume state:");
                        sb3.append(this.n);
                        sb3.append(", playtime:");
                        sb3.append(this.f1606O);
                        TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
                    }
                    if (this.o3.LJIILL || (this.n == 0 && this.f1606O == 0)) {
                        LLFFF();
                        LLFF();
                        LJLJJI(this.y.LIZ);
                        Map<String, String> map2 = this.c7;
                        MediaPlayer mediaPlayer = this.e;
                        if (map2 != null && mediaPlayer != null) {
                            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map2;
                            concurrentHashMap.put("X-Tt-Traceid", this.o3.LJJIFFI);
                            StringBuilder sb4 = new StringBuilder();
                            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                                sb4.append((String) entry.getKey());
                                sb4.append(": ");
                                sb4.append((String) entry.getValue());
                                sb4.append("\r\n");
                            }
                            this.e.setStringOption(20, sb4.toString());
                        }
                        C0IKN c0ikn = this.L0;
                        if (c0ikn != null) {
                            c0ikn.LIZ();
                        }
                    }
                    LL();
                    return;
                }
            } else if (C469000IKp.LIZLLL(this.y) == null) {
                if (!this.K8) {
                    LJLLLL();
                    return;
                }
                return;
            } else {
                if (this.h8 && this.i8 != null) {
                    LJLJJI(null);
                } else {
                    LJLJJI(this.y.LIZ);
                }
                LJLL(C469000IKp.LIZLLL(this.y));
                return;
            }
        }
        LJLLLL();
    }

    @Override // X.InterfaceC2178721A8l
    public final void setEffect(Bundle bundle) {
        int i;
        TTVideoEngineLog.d(LJ(), "setEffect:" + bundle.toString() + " TextureSurface:" + this.Y8);
        if (bundle.getInt("action") == 21 && bundle.getInt("effect_type") == 5) {
            int i2 = bundle.getInt("srAlgType");
            String string = bundle.getString("kernelBinPath");
            String string2 = bundle.getString("oclModleName");
            String string3 = bundle.getString("dspModleName");
            int i3 = bundle.getInt("sr_backend");
            int i4 = bundle.getInt("scale_type");
            int i5 = bundle.getInt("pool_size");
            String string4 = bundle.getString("programCacheDir");
            int i6 = bundle.getInt("use_bmf_component");
            String string5 = bundle.getString("lib_path");
            int i7 = bundle.getInt("bmf_direct_invoke");
            Bundle bundle2 = bundle.getBundle("init_config_bundle");
            Bundle bundle3 = bundle.getBundle("pro_config_bun");
            int i8 = bundle.getInt("disable_reinit_effect_when_textarget_change");
            this.d9 = this.e9;
            this.e9 = i2;
            this.f9 = string;
            this.g9 = string2;
            this.h9 = string3;
            this.i9 = i3;
            this.j9 = i4;
            this.k9 = i5;
            this.l9 = string4;
            this.m9 = i6;
            this.u9 = string5;
            this.n9 = i7;
            this.o9 = bundle2;
            this.p9 = bundle3;
            this.q9 = i8;
            C2378381Hwn c2378381Hwn = this.s7;
            if (c2378381Hwn != null) {
                C0IMW c0imw = c2378381Hwn.LJLLLLLL;
                c0imw.LIZ = i2;
                c0imw.LJ = i4;
                c2378381Hwn.LJLLLLLL.LIZIZ = EngineGlobalConfig.getInstance().getEnableBmf();
                C2378381Hwn c2378381Hwn2 = this.s7;
                Bundle bundle4 = this.o9;
                Bundle bundle5 = this.p9;
                C0IMW c0imw2 = c2378381Hwn2.LJLLLLLL;
                c0imw2.getClass();
                if (bundle4 != null) {
                    i = 0;
                    c0imw2.LJI = bundle4.getInt("bmf_sr_init_model_source", 0);
                } else {
                    i = 0;
                }
                if (bundle5 != null) {
                    c0imw2.LJFF = bundle5.getInt("sharp_level", i);
                }
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[SRLog]sr init config = ");
                sb.append(this.e9);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(this.f9);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(this.g9);
                sb.append(", ");
                sb.append(this.h9);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
        } else if (bundle.getInt("effect_type") == 1) {
            bundle.putBoolean("HasFirstFrameShown", this.o3.LJIILJJIL);
            this.c9.LIZLLL(bundle, this.Y8);
            C2378381Hwn c2378381Hwn3 = this.s7;
            if (c2378381Hwn3 != null) {
                c2378381Hwn3.LJZL.LIZLLL = EngineGlobalConfig.getInstance().getEnableBmf();
                C469170ILg c469170ILg = this.s7.LJZL;
                c469170ILg.getClass();
                c469170ILg.LIZJ = bundle.getInt("alg_type", Integer.MIN_VALUE);
            }
        } else if (bundle.getInt("effect_type") == 8) {
            this.r9 = true;
            VideoSurface videoSurface = this.Y8;
            if (videoSurface != null) {
                videoSurface.setEffect(bundle);
            } else {
                ((LinkedList) this.I9).offer(bundle);
            }
        } else if (bundle.getInt("effect_type") == 47201) {
            String strLIZ = C469800INr.LIZ(bundle);
            if (!TextUtils.isEmpty(strLIZ)) {
                this.J9.put(47201, strLIZ);
            } else {
                TTVideoEngineLog.e(LJ(), "setEffect failed:" + bundle);
            }
        } else {
            if (bundle.getInt("effect_type") == 22) {
                this.sg = true;
            }
            if (bundle.getInt("effect_type") == 28) {
                if (bundle.getInt("action") == 21) {
                    if (this.V4 == 1) {
                        bundle.putInt("use_effect", 0);
                    } else {
                        bundle.putInt("use_effect", 1);
                    }
                    int i9 = this.W4;
                    if (i9 > 0) {
                        bundle.putInt("aes_boost_fade_in_threshold", i9);
                    }
                }
                this.U4 = true;
            }
            VideoSurface videoSurface2 = this.Y8;
            if (videoSurface2 != null) {
                videoSurface2.setEffect(bundle);
            } else {
                ((LinkedList) this.I9).offer(bundle);
            }
        }
        this.s7.LJJLIIJ(bundle);
        try {
            if (bundle.containsKey("effect_type")) {
                ((CopyOnWriteArraySet) this.ag).add(Integer.valueOf(bundle.getInt("effect_type")));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "seef", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:248:0x04cc, code lost:
    
        if (r6 != 0) goto L222;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJL(com.ss.ttvideoengine.utils.Error r16) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LLJL(com.ss.ttvideoengine.utils.Error):void");
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCustomHeaderSync(String str, String str2) {
        LJJJJZI(str, str2);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCustomInfo(IVideoEventLogger.VideoEventCustomInfo videoEventCustomInfo, Object obj) {
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJLIIIIJ(videoEventCustomInfo, obj);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(String[] strArr, String str) throws JSONException, NumberFormatException {
        setDirectUrlUseDataLoader(strArr, str, this.y.LIZ);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setExpectedParams(Resolution resolution, Map<Integer, String> map) {
        this.B7 = resolution;
        this.K9 = map;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLoggerIntOption(int i, int i2) {
        this.s7.LJJZZI(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLoggerLongOption(int i, long j) {
        this.s7.LJLIIL(i, j);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setQcomVpp(boolean z, int i) {
        this.O5 = z ? 1 : 0;
        this.P5 = i;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceSync(Surface surface, long j) {
        setSurfaceSync(surface, j, false);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCacheInfoLists(String[] strArr, long[] jArr) {
        getClass();
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJLIIIJJI(strArr, jArr);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(String str, String str2) throws JSONException, NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setDirectUrlUseDataLoader(str, str2, this.y.LIZ);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDisplayMode(View view, int i) {
        TTVideoEngineLog.d(LJ(), "setDisplayMode TOB only");
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayDoubleConfig(int i, double d) {
        C0IOV.LIZ.LJIIIZ().setPlayDoubleConfig(this.o3.LJJIFFI, i, d);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayIntConfig(int i, int i2) {
        C0IOV.LIZ.LJIIIZ().setPlayIntConfig(this.o3.LJJIFFI, i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean clearSurface(Surface surface, boolean z) {
        try {
            return TextureRenderManager.getManager().clearSurface(surface, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "clesur", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void configFloatOptionToStrategy(int i, float f) {
        IPlayStrategyRef iPlayStrategyRef;
        WeakReference<IPlayStrategyRef> weakReference = this.C3;
        if (weakReference == null || (iPlayStrategyRef = weakReference.get()) == null) {
            return;
        }
        iPlayStrategyRef.configFloatOptionToStrategy(i, f);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configIntOptionToStrategy(int i, int i2) {
        IPlayStrategyRef iPlayStrategyRef;
        WeakReference<IPlayStrategyRef> weakReference = this.C3;
        if (weakReference == null || (iPlayStrategyRef = weakReference.get()) == null) {
            return;
        }
        iPlayStrategyRef.configIntOptionToStrategy(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configJsonOptionToStrategy(int i, JSONObject jSONObject) {
        IPlayStrategyRef iPlayStrategyRef;
        WeakReference<IPlayStrategyRef> weakReference = this.C3;
        if (weakReference == null || (iPlayStrategyRef = weakReference.get()) == null) {
            return;
        }
        iPlayStrategyRef.configJsonOptionToStrategy(i, jSONObject);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configStringOptionToStrategy(int i, String str) {
        IPlayStrategyRef iPlayStrategyRef;
        WeakReference<IPlayStrategyRef> weakReference = this.C3;
        if (weakReference == null || (iPlayStrategyRef = weakReference.get()) == null) {
            return;
        }
        iPlayStrategyRef.configStringOptionToStrategy(i, str);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAsyncInit(boolean z, int i) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(50, z ? 1 : 0, i, null);
        } else {
            LJJJJZ(i, z);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCustomHeader(String str, String str2) {
        if (this.pd.LIZ(false)) {
            this.pd.LJFF(57, 0, 0, str, str2);
        } else {
            LJJJJZI(str, str2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setExtraSurface(Surface surface, int i) {
        synchronized (this.p7) {
            this.p7.offer(new Pair<>(surface, Integer.valueOf(i)));
            LLFZ();
        }
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setIntOption(int i, int i2) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(101, i, i2, null);
        } else {
            LJJJLZIJ(i, i2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLongOption(int i, long j) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(102, i, 0, Long.valueOf(j));
        } else {
            LJJL(i, j);
        }
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setStringOption(int i, String str) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(108, i, 0, str);
        } else {
            LJJLIIIJJIZ(i, str);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setTestSpeedEnable(int i, C0IMG c0img) {
        this.m4 = i;
        if (this.pd.LIZ(false)) {
            this.pd.LIZLLL(52, i);
            return;
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.setIntOption(79, i);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setTraitObject(int i, TraitObject traitObject) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(111, i, 0, traitObject);
            return;
        }
        this.U8.LIZ(i, traitObject);
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        ((MediaPlayerWrapper) mediaPlayer).setTraitObject(i, traitObject);
    }

    public static void LLLIIII(InterfaceC469260ILp interfaceC469260ILp, C0IKU c0iku) {
        Map<Integer, String> map;
        Resolution resolution;
        if (interfaceC469260ILp != null) {
            if (c0iku.LIZ == null) {
                c0iku.LIZ = ((C0IKU) interfaceC469260ILp).LIZ;
            }
            Resolution resolution2 = c0iku.LIZIZ;
            Resolution resolution3 = Resolution.Standard;
            if (resolution2 == resolution3 && (resolution = ((C0IKU) interfaceC469260ILp).LIZIZ) != resolution3) {
                c0iku.LIZIZ = resolution;
            }
            if (c0iku.LIZJ == null && (map = ((C0IKU) interfaceC469260ILp).LIZJ) != null) {
                c0iku.LIZJ = map;
            }
        }
    }

    @Override // X.AbstractC468780IJt
    public final void LJIIL(int i, int i2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSARChanged = ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.pd.LIZIZ()) {
            this.pd.LJII(418, i, i2, null);
        } else {
            this.h7.onSARChanged(i, i2);
        }
    }

    public final void LLIILII(int i, boolean z) {
        if (LIZIZ(602, this.Nd) > 0 && this.Md != i && i >= 0) {
            this.Md = i;
            C469420IMf c469420IMf = this.h7;
            if (z && c469420IMf != null) {
                if (this.pd.LIZIZ()) {
                    this.pd.LJII(425, i, 0, null);
                } else {
                    c469420IMf.onCurrentPlaybackTimeUpdate(this.bg, i);
                }
            }
        }
    }

    public final void LLJJJJ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null) {
            Boolean bool = Boolean.FALSE;
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObject2.get(next));
                    bool = Boolean.TRUE;
                }
            }
            if (bool.booleanValue()) {
                jSONObject.put("mark_flags", 8);
            }
        }
    }

    public final void LLJJJJJIL(VideoEngineInfos videoEngineInfos, boolean z) {
        if (this.l7 == null) {
            return;
        }
        if (this.pd.LIZIZ()) {
            if (z) {
                this.pd.LJII(412, 0, 0, videoEngineInfos);
                return;
            } else {
                this.pd.LJ(412, 0, 0, videoEngineInfos);
                return;
            }
        }
        this.l7.onVideoEngineInfos(videoEngineInfos);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configParams(Resolution resolution, Map<Integer, String> map) throws JSONException, NumberFormatException {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configParams res:");
            sb.append(resolution);
            sb.append(", params:");
            sb.append(map);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (resolution == null) {
            return;
        }
        LJJIJIIJI(resolution, map);
    }

    @Override // X.InterfaceC2178721A8l
    public final void seekTo(int i, SeekCompletionListener seekCompletionListener) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seek to time:");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.U = seekCompletionListener;
        if (this.e != null && this.o3.LJIIJJI) {
            LLIILII(i, false);
        }
        if (this.pd.LIZ(false)) {
            this.pd.LIZLLL(7, i);
        } else {
            LLF(i, false);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAutoRangeRead(int i, int i2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set auto range read = ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.vd = i;
        this.wd = i2;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setBarrageMaskUrlUseDataLoader(String str, String str2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBarrageMaskUrl ");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.qd = str;
        this.sd = str2;
        C0IOS.LJ(str, str2, this.o3.LJJIIJ);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoaderByFilePath(String str, String str2) throws JSONException, NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.pd.LIZ(false)) {
            this.pd.LJFF(21, 0, 0, str, str2);
        } else {
            setDirectUrlUseDataLoaderByFilePath(new String[]{str}, str2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setObjectOption(int i, Object obj) {
        if (this.pd.LIZ(false)) {
            this.pd.LJ(109, i, 0, obj);
            return;
        }
        if (i != 441 || obj == null || !(obj instanceof AudioProcessor)) {
            return;
        }
        AudioProcessor audioProcessor = (AudioProcessor) obj;
        this.S8 = audioProcessor;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        ((MediaPlayerWrapper) mediaPlayer).setAudioProcessor(audioProcessor);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayAPIVersion(int i, String str) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPlayAPIVersion:");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.j5 = i;
        this.i5 = str;
        if (this.y.LIZ()) {
            C0ILL c0ill = (C0ILL) this.y;
            int i2 = this.j5;
            String str2 = this.i5;
            c0ill.LJIIL = i2;
            c0ill.LJIIJJI = str2;
        }
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJJJLI = i;
            c2378381Hwn.LJJJJLL = str;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSrMaxTextureSize(int i, int i2) {
        this.s9 = i;
        this.t9 = i2;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]setSrMaxTextureSize:");
            sb.append(this.s9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.t9);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LJJJJZ(int i, boolean z) {
        MediaPlayer mediaPlayer = this.pb;
        if (mediaPlayer == null) {
            mediaPlayer = this.e;
        }
        this.V0 = z ? 1 : 0;
        if (C469000IKp.LIZLLL(this.y) != null) {
            i = -1;
        }
        this.P0 = i;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAsyncInit enable:");
            sb.append(this.V0);
            sb.append(" codecid:");
            sb.append(this.P0);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (mediaPlayer != null && this.o3.LJFF == 1) {
            mediaPlayer.setIntOption(181, this.V0);
            mediaPlayer.setIntOption(182, this.P0);
            C2378381Hwn c2378381Hwn = this.s7;
            int i2 = this.V0;
            int i3 = this.P0;
            c2378381Hwn.LJIIL = i2;
            c2378381Hwn.LJJJIL = i3;
        }
    }

    public final void LJJJJZI(String str, String str2) {
        Map<String, String> map;
        if (!TextUtils.isEmpty(str) && (map = this.c7) != null) {
            StringBuilder sb = StringBuilderCache.get();
            int i = 0;
            sb.append(str.substring(0, 1).toUpperCase());
            sb.append(str.substring(1));
            ((ConcurrentHashMap) map).put(StringBuilderCache.release(sb), str2);
            if (TTVideoEngine.sDetectPrivateField) {
                C2378381Hwn c2378381Hwn = this.s7;
                Map<String, String> map2 = this.c7;
                if (c2378381Hwn.LIZIZ != null) {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map2;
                    boolean zContainsKey = concurrentHashMap.containsKey("Cookie");
                    if (concurrentHashMap.containsKey("X-Tt-Token")) {
                        i = 2;
                    }
                    c2378381Hwn.LIZIZ.LLLILZ = (zContainsKey ? 1 : 0) + i;
                }
            }
        }
    }

    public final boolean LJLJI(VideoInfo videoInfo, IVideoModel iVideoModel) {
        if (videoInfo == null || iVideoModel == null || LIZIZ(450, this.P8 ? 1 : 0) > 0) {
            return false;
        }
        if (iVideoModel.getVideoRefLong(220) > 0 && C469860INx.LIZ() && System.currentTimeMillis() - (iVideoModel.getVideoRefLong(220) * 1000) > -30000) {
            return true;
        }
        if (videoInfo.getValueLong(30) <= 0 || !C469860INx.LIZ() || System.currentTimeMillis() - (videoInfo.getValueLong(30) * 1000) <= -30000) {
            return false;
        }
        return true;
    }

    public final void LLF(int i, boolean z) {
        int iLJLIIIL;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_seekTo:");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null && this.o3.LJIIJJI) {
            if (z) {
                iLJLIIIL = this.V;
            } else {
                iLJLIIIL = LJLIIIL();
            }
            this.o3.LJIILIIL = true;
            this.T = SystemClock.currentThreadTimeMillis();
            this.V = i;
            this.qg.LJFF(i);
            if (this.q6 != 0 && LLJJIII()) {
                if (mediaPlayer instanceof MediaPlayerWrapper) {
                    ((MediaPlayerWrapper) mediaPlayer).seekTo(i, this.q6);
                }
            } else {
                mediaPlayer.seekTo(i);
            }
            this.qg.LJIIL(i);
            VideoSurface videoSurface = this.Y8;
            if (videoSurface != null) {
                videoSurface.setIntOption(33, 0);
            }
            this.s7.LJJJLZIJ(iLJLIIIL, i, z);
            return;
        }
        LLD(false);
    }

    public final void LLIIIL(String str, Map<String, String> map) throws JSONException {
        C469110ILa c469110ILa = this.o3.LJJII;
        c469110ILa.LIZ = str;
        c469110ILa.LIZJ = false;
        boolean zLIZIZ = C434510Gu6.LIZIZ(str);
        this.x4 = zLIZIZ;
        this.t4 = zLIZIZ;
        this.C2.setIntOption(17, zLIZIZ ? 1 : 0);
        if (!LLILIL(true) && !this.y.LIZIZ()) {
            if (TTHelper.LJIILL(str)) {
                LJLLJ(str, map);
                return;
            }
            if (str.indexOf("http") == 0) {
                ((HashMap) this.J7).put(this.o3.LJJII.LIZ, new C0ILS("", "", LIZIZ(18, this.F8 ? 1 : 0), LIZIZ(403, this.R9 ? 1 : 0), "single"));
                LLILII();
                LJLJLLL(str);
                return;
            }
            LJLLJ(str, map);
            return;
        }
        LJLLJ(str, map);
    }

    public final void LLIZLLLIL(int i, int i2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i(LJ(), "[SRLog]doOpenSR open=" + i + " reason=" + i2 + " mTextureSurface=" + this.Y8 + " mHasFirstFrameShown=" + this.o3.LJIILJJIL);
        }
        C0IKE c0ike = this.o3;
        c0ike.LJ = i;
        if (i == 0) {
            this.fe = i2;
        }
        VideoSurface videoSurface = this.Y8;
        if (videoSurface != null) {
            try {
                if (1 == i) {
                    if (c0ike.LJIILJJIL) {
                        videoSurface.setSuperResolutionMode(i);
                        return;
                    }
                    return;
                }
                videoSurface.setSuperResolutionMode(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "doopsr", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.i(LJ(), "[SRLog]doOpenSR catch exception e=" + e);
            }
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void openTextureSR(boolean z, boolean z2) {
        int i;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]openTextureSR =  sr = ");
            sb.append(z);
            sb.append(", open =");
            sb.append(z2);
            sb.append(" srStrategyMode=");
            sb.append(this.D9.LIZJ);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        C0IK0 c0ik0 = this.D9;
        if (c0ik0.LIZJ == 0) {
            return;
        }
        c0ik0.LIZJ = 1;
        C0IKE c0ike = this.o3;
        c0ike.LJIL = z;
        c0ike.LJ = z2 ? 1 : 0;
        if (z && z2) {
            i = 0;
        } else {
            i = -7890;
        }
        if (this.B9) {
            LLIZLLLIL(z2 ? 1 : 0, i);
        }
        C0IOV.LIZ.LJIIIZ().setPlayIntConfig(this.o3.LJJIFFI, 50030, z2 ? 1 : 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setBufferThresholdControl(int i, int i2) {
        Pair pair;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBufferThresholdControl= ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (i > 0 && i2 > 0) {
            getClass();
            int i3 = DataLoaderHelper.LJJLIL;
            if (C0IQ1.LIZ.LJJJJ(1150) == 1) {
                pair = new Pair(0, 0);
            } else {
                pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
            }
            this.xd = ((Integer) pair.first).intValue();
            this.yd = ((Integer) pair.second).intValue();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectURL(String str, String str2) throws JSONException, NumberFormatException {
        if (PlayerSettingCenter.getForceMdlInEngine()) {
            int i = DataLoaderHelper.LJJLIL;
            if (C0IQ1.LIZ.LJJJJZ()) {
                String strLJIJ = TTHelper.LJIJ(str);
                setDirectUrlUseDataLoader(str, strLJIJ);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ = LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("engine hook to mdl in setDirectURL(url,cachePath). url:");
                    sb.append(str);
                    sb.append(", key:");
                    sb.append(strLJIJ);
                    TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
        }
        if (this.pd.LIZ(false)) {
            this.pd.LJFF(19, 0, 0, str, str2);
        } else {
            LJJJLIIL(str, new String[]{str});
            this.y.getClass();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayAuthToken(String str, int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d(LJ(), "setPlayAPIVersion:" + i);
        }
        this.j5 = i;
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJJJLI = i;
            c2378381Hwn.LJJJJLL = str;
        }
        String strLIZIZ = TTHelper.LIZIZ(str, null);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            try {
                String strOptString = new JSONObject(strLIZIZ).optString("GetPlayInfoToken");
                this.i5 = strOptString;
                if (TextUtils.isEmpty(strOptString)) {
                    this.i5 = strLIZIZ;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "seplaut1tok", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.i5 = strLIZIZ;
            }
        }
        if (this.y.LIZ()) {
            C0ILL c0ill = (C0ILL) this.y;
            int i2 = this.j5;
            String str2 = this.i5;
            c0ill.LJIIL = i2;
            c0ill.LJIIJJI = str2;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceHolder(SurfaceHolder surfaceHolder, boolean z) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceHolder = ");
            sb.append(surfaceHolder);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (surfaceHolder == null) {
            this.ra = System.currentTimeMillis();
        }
        if (PlayerSettingCenter.getOptimizeSetSurfaceApi()) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "Optimize Set Surface Api");
            }
            if (this.pd.LIZ(false)) {
                LJJLIIIJL(surfaceHolder, z, -1L);
                return;
            } else {
                LJJLIIIJL(surfaceHolder, z, 0L);
                return;
            }
        }
        if (this.pd.LIZ(false)) {
            this.pd.LJ(55, z ? 1 : 0, 0, surfaceHolder);
        } else {
            LJJLIIIJL(surfaceHolder, z, 0L);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVolume(float f, float f2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume left:");
            sb.append(f);
            sb.append(" right:");
            sb.append(f2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.f1607X = f;
        this.f1608Y = f2;
        if (this.pd.LIZ(false)) {
            this.pd.LJFF(9, 0, 0, Float.valueOf(f), Float.valueOf(f2));
        } else {
            LJIJJ(f, f2);
        }
    }

    public final void LJJIJIIJI(Resolution resolution, Map<Integer, String> map) throws JSONException, NumberFormatException {
        int i;
        int intOption;
        Map<Integer, String> map2;
        Resolution resolution2 = Resolution.Auto;
        if (this.D9.LIZJ == 0 && this.o3.LJIILJJIL) {
            VideoSurface videoSurface = this.Y8;
            if (videoSurface != null) {
                intOption = videoSurface.getIntOption(6);
            } else {
                intOption = 0;
            }
            C0IKU c0iku = this.y;
            if (c0iku.LIZIZ != resolution || ((map2 = c0iku.LIZJ) != null ? !map2.equals(map) : map != null) || 1 == intOption) {
                C0IK0 c0ik0 = this.D9;
                C0IK5 c0ik5 = new C0IK5();
                c0ik5.LJJ = Boolean.TRUE;
                c0ik0.LJIIJJI(c0ik5);
                this.o3.LJ = 0;
                this.fe = -7879;
                LLIZLLLIL(0, -7879);
            }
        }
        if (LIZIZ(503, this.Ub) == 0) {
            if (resolution == resolution2) {
                i = 1;
            } else {
                i = 0;
            }
            setIntOption(494, i);
        }
        if (resolution != resolution2) {
            C0IKE c0ike = this.o3;
            int i2 = c0ike.LIZIZ;
            if (i2 != 0 && i2 != 1 && !c0ike.LJIILL) {
                if (i2 == 3) {
                    if (this.pd.LIZ(false)) {
                        this.pd.LJFF(8, 0, 0, resolution, map);
                        return;
                    } else {
                        LLIIJLIL(resolution, map);
                        return;
                    }
                }
                return;
            }
            this.C7 = resolution;
            C0IKU c0iku2 = this.y;
            c0iku2.LIZIZ = resolution;
            c0iku2.LIZJ = map;
            if (c0iku2.LIZJ() || !TextUtils.isEmpty(this.y.getUrl())) {
                return;
            }
            this.s7.LJJ(LJZL(resolution), LJZL(resolution));
        }
    }

    public final void LJJJLIIL(String str, String[] strArr) {
        String[] strArr2;
        C0IKU c0iku = this.y;
        if (c0iku.LIZJ()) {
            strArr2 = ((C0IL0) c0iku).LJ;
        } else {
            strArr2 = null;
        }
        if (((!Arrays.equals(strArr2, strArr)) && (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 1L) || this.M)) || this.ng == 1) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set direct url:");
                sb.append(str);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            LJJIFFI();
            C0IKE c0ike = this.o3;
            c0ike.LIZIZ = 0;
            c0ike.LJIIL = true;
            this.s8 = true;
            this.r8 = true;
            this.G = false;
            this.V = 0;
            this.N7 = null;
        }
        this.M = true;
        this.o3.LJIIJJI = false;
        C0IKU c0iku2 = this.y;
        C0IL0 c0il0 = new C0IL0(str, strArr);
        this.y = c0il0;
        LLLIIII(c0iku2, c0il0);
        this.o3.LJIIJ = 0L;
        if (this.y.LIZJ()) {
            this.y.getClass();
        }
        C0IKU c0iku3 = this.y;
        Resolution resolution = Resolution.Undefine;
        c0iku3.LIZIZ = resolution;
        this.s7.LJJ(LJZL(resolution), "");
        this.s7.LJLJLJ(1, "");
    }

    public final void LJJL(int i, long j) {
        if (C469250ILo.LIZ(i)) {
            ((ConcurrentHashMap) this.eg.LIZIZ).put(Integer.valueOf(i), Long.valueOf(j));
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                mediaPlayer.setLongOption(i, j);
            }
        }
        if (i != 440) {
            if (i != 709) {
                if (i != 725) {
                    if (this.H2 > 0) {
                        this.G2.LIZJ(this.C2.setLongOption(i, j));
                    }
                } else {
                    C2378381Hwn c2378381Hwn = this.s7;
                    if (c2378381Hwn != null) {
                        c2378381Hwn.LLJL = j;
                    }
                }
            } else {
                this.We = j;
                MediaPlayer mediaPlayer2 = this.e;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setLongOption(668, j);
                }
            }
        } else if (j > 0) {
            NativeAudioProcessor nativeAudioProcessor = new NativeAudioProcessor();
            this.S8 = nativeAudioProcessor;
            nativeAudioProcessor.setNativeWrapper(j);
            MediaPlayer mediaPlayer3 = this.e;
            if (mediaPlayer3 != null) {
                ((MediaPlayerWrapper) mediaPlayer3).setAudioProcessor(this.S8);
            }
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set long option key:");
            sb.append(i);
            sb.append(",value:");
            sb.append(j);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LJJLIIIJJIZ(int i, String str) {
        if (C469250ILo.LIZ(i)) {
            ((ConcurrentHashMap) this.eg.LIZLLL).put(Integer.valueOf(i), str);
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                mediaPlayer.setStringOption(i, str);
            }
        }
        if (i != 355) {
            if (i != 549) {
                if (i != 659) {
                    if (i != 662) {
                        if (i != 715) {
                            if (i != 957) {
                                if (i != 1000) {
                                    if (i != 4204) {
                                        if (i != 360) {
                                            if (i != 361) {
                                                if (i != 531) {
                                                    if (i != 532) {
                                                        switch (i) {
                                                            case 538:
                                                                this.cc = str;
                                                                break;
                                                            case 539:
                                                                this.dc = str;
                                                                break;
                                                            case 540:
                                                                this.ec = str;
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case 545:
                                                                        this.hc = str;
                                                                        break;
                                                                    case 546:
                                                                        this.k8 = str;
                                                                        break;
                                                                    case 547:
                                                                        this.l8 = str;
                                                                        break;
                                                                    default:
                                                                        switch (i) {
                                                                            case 1410:
                                                                                this.P2 = str;
                                                                                break;
                                                                            case 1411:
                                                                                this.T2 = str;
                                                                                break;
                                                                            case 1412:
                                                                                this.V2 = str;
                                                                                break;
                                                                            default:
                                                                                super.setStringOption(i, str);
                                                                                break;
                                                                        }
                                                                }
                                                        }
                                                    } else {
                                                        this.j8 = str;
                                                    }
                                                } else {
                                                    this.m8 = str;
                                                }
                                            } else {
                                                this.l6 = str;
                                            }
                                        } else {
                                            this.k6 = str;
                                        }
                                    } else {
                                        this.lg = str;
                                    }
                                } else {
                                    ((HashSet) this.k4).add(Integer.valueOf(i));
                                    this.s4 = str;
                                }
                            } else if (!this.oe.contains(str)) {
                                this.oe.add(str);
                            }
                        } else {
                            this.s7.LJLL(113, str);
                        }
                    } else {
                        this.Y9 = str;
                    }
                } else {
                    this.fc = str;
                }
            } else {
                this.n8 = str;
            }
        } else {
            this.j6 = str;
            MediaPlayer mediaPlayer2 = this.e;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setStringOption(1158, str);
            }
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set string option key:");
            sb.append(i);
            sb.append(" value:");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LLJJJJLIIL(String str, String str2) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        try {
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv1", "gedas1plsig3str2", "org/json/JSONException", ProfileManager.VERSION);
        } finally {
            this.Yf.clear();
        }
        if (!this.Yf.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            for (DaspSignal daspSignal : this.Yf) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("value", daspSignal.getValue());
                jSONObject3.put("type", daspSignal.getType());
                jSONObject3.put("traceId", this.o3.LJJIFFI);
                jSONObject2.put(daspSignal.getName(), jSONObject3);
            }
            jSONObject.put("dasp_signal_play", jSONObject2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            C0IOV.LIZ.LJIIIZ().businessEvent(31224, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        try {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("traceId", str);
            jSONObject4.put("mediaId", str2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.ttv1", "gedas1asengpre2str2", "org/json/JSONException", ProfileManager.VERSION);
        }
        C0IOV.LIZ.LJIIIZ().businessEvent(31232, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
    }

    public final void LLJLLL(IABRModule iABRModule, IVideoModel iVideoModel) {
        List<VideoInfo> videoInfoList;
        long cacheFileSize;
        if (iVideoModel != null) {
            if ((this.Sb == 0 && this.Qb == 0) || (videoInfoList = iVideoModel.getVideoInfoList()) == null || videoInfoList.size() == 0) {
                return;
            }
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(15);
                    if (LIZIZ(584, this.Uc ? 1 : 0) == 1) {
                        cacheFileSize = TTVideoEngine.quickGetCacheFileSize(valueStr);
                    } else {
                        cacheFileSize = TTVideoEngine.getCacheFileSize(valueStr);
                    }
                    iABRModule.addBufferInfo(videoInfo.getMediatype(), valueStr, videoInfo.getValueInt(3), cacheFileSize, videoInfo.getValueInt(38));
                }
            }
            iABRModule.setIntOptionForKey(34, LIZIZ(334, this.pc));
            iABRModule.setIntOptionForKey(35, LIZIZ(335, this.qc));
            iABRModule.setIntOptionForKey(6, this.rc);
            iABRModule.setIntOptionForKey(7, this.sc);
            iABRModule.setStringOptionForKey(75, this.a);
            iABRModule.setStringOptionForKey(76, this.b);
            JSONObject jSONObjectLIZLLL = C0IN3.LIZ.LIZLLL("abr_params");
            if (jSONObjectLIZLLL == null) {
                return;
            }
            this.Fb = (float) jSONObjectLIZLLL.optDouble("user_quality_sensitivity");
            this.Gb = jSONObjectLIZLLL.optInt("user_enter_full_screen");
            iABRModule.setFloatOptionForKey(72, this.Fb);
            iABRModule.setIntOptionForKey(73, this.Gb);
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("standalong abr start up set mAbrUserQualitySensitivity=");
            sb.append(this.Fb);
            sb.append(" mAbrUserEnterFullScreen=");
            sb.append(this.Gb);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LLLIIIIL(int i, int i2) {
        C2378381Hwn c2378381Hwn;
        MediaPlayer mediaPlayer;
        C2378381Hwn c2378381Hwn2;
        if (this.o3.LIZJ != i) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load state changed, prev:");
                sb.append(this.o3.LIZJ);
                sb.append(", current:");
                sb.append(i);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            if (i == 2) {
                C0IKE c0ike = this.o3;
                if (c0ike.LJIILJJIL && !c0ike.LJIILIIL && c0ike.LIZJ != 3) {
                    int iLJLIIIL = LJLIIIL();
                    this.f1610t = i2;
                    C2378381Hwn c2378381Hwn3 = this.s7;
                    if (c2378381Hwn3 != null) {
                        c2378381Hwn3.LJJJI(i2, iLJLIIIL);
                    }
                    this.o3.LJIIJ = SystemClock.elapsedRealtime();
                }
                C0IKE c0ike2 = this.o3;
                if (c0ike2.LJIILJJIL && c0ike2.LJIILIIL && (c2378381Hwn2 = this.s7) != null) {
                    c2378381Hwn2.LJJZZI(155, i2 + 1);
                    this.s7.LJLIIIL(170);
                }
            } else if (i == 1) {
                C0IKE c0ike3 = this.o3;
                if (c0ike3.LJIILJJIL && c0ike3.LJIILIIL && (c2378381Hwn = this.s7) != null) {
                    c2378381Hwn.LJLIIIL(171);
                }
            }
            this.o3.LIZJ = i;
            if (this.pd.LIZIZ()) {
                this.pd.LJII(401, i, this.o3.LJIJJ ? 1 : 0, null);
            } else if (!this.o3.LJIJJ && i == 3) {
                return;
            } else {
                this.h7.onLoadStateChanged(this.bg, i);
            }
            if (i == 2 && (mediaPlayer = this.e) != null) {
                long longOption = mediaPlayer.getLongOption(665, 0L);
                if (longOption > 0) {
                    HashMap map = new HashMap();
                    map.put("diff", Long.valueOf(longOption));
                    this.s7.LJJJJ(longOption);
                    if (this.pd.LIZIZ()) {
                        this.pd.LJII(420, 0, 0, map);
                    } else {
                        this.h7.onAVBadInterlaced(map);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str) throws JSONException, NumberFormatException {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            this.fg = strArr[0];
            if (TextUtils.isEmpty(str)) {
                setDirectURL(strArr[0]);
                this.s7.LJJZZI(174, IVideoEventLogger.MdlInvalidCode.EmptyFilepath.ordinal());
                return;
            }
            if (LIZIZ(BalanceExecutionNormalLow.ID, this.L8) == 0) {
                setDirectURL(strArr[0]);
                this.s7.LJJZZI(174, IVideoEventLogger.MdlInvalidCode.OptionNotSet.ordinal());
                return;
            }
            this.rg.LJIJJLI();
            String strLJIIZILJ = TTHelper.LJIIZILJ(this.d, str);
            String strLJIJI = this.rg.LJIJI(LLJIJIL(strLJIIZILJ, this.y.LIZ, LIZIZ(161, this.O8), strArr, Resolution.Undefine, this.d8, null, str, null, 0L));
            if (!((ArrayList) this.o3.LJJIII).contains(strLJIIZILJ)) {
                ((ArrayList) this.o3.LJJIII).add(strLJIIZILJ);
            }
            if (TextUtils.isEmpty(strLJIJI)) {
                setDirectURL(strArr[0]);
                return;
            } else {
                setDirectURL(strLJIJI);
                return;
            }
        }
        TTVideoEngineLog.e(LJ(), "invalid urls list, it is empty");
    }

    public final void LLJZ(IABRModule iABRModule, IVideoModel iVideoModel) {
        HashMap map;
        HashMap map2;
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                        ABRVideoStream aBRVideoStream = new ABRVideoStream();
                        String valueStr = videoInfo.getValueStr(15);
                        aBRVideoStream.setStreamId(valueStr);
                        aBRVideoStream.setBandWidth(videoInfo.getValueInt(3));
                        aBRVideoStream.setCodec(videoInfo.getValueStr(8));
                        aBRVideoStream.setRealBitrate(videoInfo.getValueInt(44));
                        int valueInt = videoInfo.getValueInt(1);
                        int valueInt2 = videoInfo.getValueInt(2);
                        aBRVideoStream.setWidth(valueInt);
                        aBRVideoStream.setHeight(valueInt2);
                        aBRVideoStream.setFrameRate(-1);
                        aBRVideoStream.setSegmentDuration(5000);
                        if (!TextUtils.isEmpty(valueStr)) {
                            arrayList.add(aBRVideoStream);
                        }
                        boolean zBooleanValue = this.D9.LJIIL(videoInfo, videoInfoList).booleanValue();
                        int iLIZIZ = C0IK0.LIZIZ(videoInfo);
                        aBRVideoStream.setSupportSR(zBooleanValue ? 1 : 0);
                        aBRVideoStream.setResolution(iLIZIZ);
                    } else {
                        ABRAudioStream aBRAudioStream = new ABRAudioStream();
                        String valueStr2 = videoInfo.getValueStr(15);
                        aBRAudioStream.setStreamId(valueStr2);
                        aBRAudioStream.setBandWidth(videoInfo.getValueInt(3));
                        aBRAudioStream.setCodec(videoInfo.getValueStr(8));
                        aBRAudioStream.setRealBitrate(videoInfo.getValueInt(44));
                        aBRAudioStream.setSampleRate(-1);
                        aBRAudioStream.setSegmentDuration(5000);
                        if (!TextUtils.isEmpty(valueStr2)) {
                            arrayList2.add(aBRAudioStream);
                        }
                    }
                }
            }
            iABRModule.setMediaInfo(arrayList, arrayList2);
            String strLIZJ = LIZJ(538, this.cc);
            Resolution resolutionValueOf = Resolution.valueOf(LIZIZ(502, this.Yb));
            HashMap map3 = null;
            if (resolutionValueOf != null || !TextUtils.isEmpty(strLIZJ)) {
                if (!TextUtils.isEmpty(strLIZJ)) {
                    map = new HashMap();
                    map.put(32, strLIZJ);
                } else {
                    map = null;
                }
                if (iVideoModel.getVideoInfo(resolutionValueOf, (Map<Integer, String>) map, true) != null) {
                    iABRModule.setLongOptionForKey(2, r0.getValueInt(3));
                }
            }
            Resolution resolutionValueOf2 = Resolution.valueOf(LIZIZ(536, this.Zb));
            String strLIZJ2 = LIZJ(539, this.dc);
            if (resolutionValueOf2 != null || !TextUtils.isEmpty(strLIZJ2)) {
                if (!TextUtils.isEmpty(strLIZJ2)) {
                    map2 = new HashMap();
                    map2.put(32, strLIZJ2);
                } else {
                    map2 = null;
                }
                if (iVideoModel.getVideoInfo(resolutionValueOf2, (Map<Integer, String>) map2, true) != null) {
                    iABRModule.setLongOptionForKey(12, r0.getValueInt(3));
                }
            }
            Resolution resolutionValueOf3 = Resolution.valueOf(LIZIZ(537, this.ac));
            String strLIZJ3 = LIZJ(540, this.ec);
            if (resolutionValueOf3 != null || !TextUtils.isEmpty(strLIZJ3)) {
                if (!TextUtils.isEmpty(strLIZJ3)) {
                    map3 = new HashMap();
                    map3.put(32, strLIZJ3);
                }
                if (iVideoModel.getVideoInfo(resolutionValueOf3, (Map<Integer, String>) map3, true) != null) {
                    iABRModule.setLongOptionForKey(13, r0.getValueInt(3));
                }
            }
            iABRModule.setIntOptionForKey(66, iVideoModel.getVideoRefInt(3));
            String videoRefStr = iVideoModel.getVideoRefStr(237);
            if (!TextUtils.isEmpty(videoRefStr)) {
                iABRModule.setStringOptionForKey(69, videoRefStr);
            }
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final ArrayList<HashMap<String, Object>> crosstalkHappen(ArrayList<TTVideoEngine> arrayList, SparseArray<C0IPE> sparseArray) {
        int size;
        int size2;
        int i;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList2 = new ArrayList();
        ArrayList<HashMap<String, Object>> arrayList3 = new ArrayList<>();
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        if (sparseArray != null) {
            size2 = sparseArray.size();
        } else {
            size2 = 0;
        }
        int i5 = size2 + size;
        AnonymousClass0274 crosstalkWhiteList = PlayerSettingCenter.getCrosstalkWhiteList();
        HashMap<String, Object> mapLIZLLL = CrosstalkSilenceDetectKt.LIZLLL(this);
        int iLJII = CrosstalkSilenceDetectKt.LJII(this);
        mapLIZLLL.put("silence_type", Integer.valueOf(iLJII));
        if (iLJII == 0) {
            i = 1;
        } else {
            i = 0;
        }
        arrayList3.add(mapLIZLLL);
        String strLLJI = LLJI(mapLIZLLL);
        if (!TextUtils.isEmpty(strLLJI)) {
            arrayList2.add(strLLJI);
        }
        StringBuilder sb = new StringBuilder();
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<TTVideoEngine> it = arrayList.iterator();
            while (it.hasNext()) {
                TTVideoEngine next = it.next();
                if (!next.equals(this.bg)) {
                    HashMap<String, Object> mapLIZLLL2 = CrosstalkSilenceDetectKt.LIZLLL(next);
                    int iLJII2 = CrosstalkSilenceDetectKt.LJII(next);
                    mapLIZLLL2.put("silence_type", Integer.valueOf(iLJII2));
                    if (iLJII2 == 0) {
                        i++;
                        String subTag = next.getSubTag();
                        if (subTag != null && !subTag.isEmpty()) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                            sb.append(subTag);
                        }
                    }
                    arrayList3.add(mapLIZLLL2);
                    String strLLJI2 = LLJI(mapLIZLLL2);
                    if (!TextUtils.isEmpty(strLLJI2)) {
                        arrayList2.add(strLLJI2);
                    }
                }
            }
        }
        if (sparseArray != null) {
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                C0IPE c0ipe = sparseArray.get(sparseArray.keyAt(i6));
                if (c0ipe != null && !c0ipe.LIZ.equals("live")) {
                    HashMap<String, Object> mapLJ = CrosstalkSilenceDetectKt.LJ(c0ipe);
                    if (c0ipe.LJII) {
                        i4 = 1;
                    } else if (c0ipe.LJI == 0.0f) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    mapLJ.put("silence_type", Integer.valueOf(i4));
                    if (i4 == 0) {
                        i++;
                        String str = c0ipe.LIZJ;
                        if (str != null && !str.isEmpty()) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                            sb.append(str);
                        }
                    }
                    arrayList3.add(mapLJ);
                    String strLLJI3 = LLJI(mapLJ);
                    if (!TextUtils.isEmpty(strLLJI3)) {
                        arrayList2.add(strLLJI3);
                    }
                }
            }
        }
        if (crosstalkWhiteList != null && i5 == 2) {
            if (size == 2) {
                i3 = 1;
                if (CrosstalkSilenceDetectKt.LIZ(arrayList.get(0), arrayList.get(1))) {
                    i2 = 0;
                }
                if (size2 == 2 && CrosstalkSilenceDetectKt.LIZJ(sparseArray.get(sparseArray.keyAt(0)), sparseArray.get(sparseArray.keyAt(1)))) {
                    i2 = 0;
                }
            } else {
                i3 = 1;
            }
            i2 = i;
            if (size != i3 || size2 != i3) {
                if (size2 == 2) {
                    i2 = 0;
                }
            } else {
                if (CrosstalkSilenceDetectKt.LIZIZ(arrayList.get(0), sparseArray.get(sparseArray.keyAt(0)))) {
                    i2 = 0;
                }
            }
        } else {
            i2 = i;
        }
        if (arrayList2.size() >= 2) {
            this.s7.LJJI(new C470230IPi(arrayList2.size(), i, i2, arrayList2, sb.toString()));
        }
        return arrayList3;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setFloatOption(int i, float f) {
        if (C469250ILo.LIZ(i)) {
            ((ConcurrentHashMap) this.eg.LIZJ).put(Integer.valueOf(i), Float.valueOf(f));
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                mediaPlayer.setFloatOption(i, f);
            }
        }
        if (i != 359) {
            if (i != 535) {
                if (i != 651) {
                    if (i != 722) {
                        if (i != 723) {
                            if (i != 762) {
                                if (i != 763) {
                                    switch (i) {
                                        case 325:
                                            this.R5 = f;
                                            break;
                                        case 326:
                                            this.S5 = f;
                                            break;
                                        case 327:
                                            this.T5 = f;
                                            break;
                                        case 328:
                                            this.U5 = f;
                                            break;
                                        default:
                                            boolean z = true;
                                            switch (i) {
                                                case 344:
                                                    this.X5 = f;
                                                    MediaPlayer mediaPlayer2 = this.e;
                                                    if (mediaPlayer2 != null) {
                                                        mediaPlayer2.setFloatOption(645, f);
                                                        break;
                                                    }
                                                    break;
                                                case 345:
                                                    this.B4 = true;
                                                    this.V5 = f;
                                                    MediaPlayer mediaPlayer3 = this.e;
                                                    if (mediaPlayer3 != null) {
                                                        mediaPlayer3.setFloatOption(644, f);
                                                        break;
                                                    }
                                                    break;
                                                case 346:
                                                    this.C4 = true;
                                                    this.W5 = f;
                                                    MediaPlayer mediaPlayer4 = this.e;
                                                    if (mediaPlayer4 != null) {
                                                        mediaPlayer4.setFloatOption(646, f);
                                                        break;
                                                    }
                                                    break;
                                                case 347:
                                                    if (f <= 0.0f) {
                                                        z = false;
                                                    }
                                                    this.D4 = z;
                                                    break;
                                                case 348:
                                                    this.Y5 = f;
                                                    break;
                                                case 349:
                                                    this.Z5 = f;
                                                    break;
                                                case 350:
                                                    this.b6 = f;
                                                    MediaPlayer mediaPlayer5 = this.e;
                                                    if (mediaPlayer5 != null) {
                                                        mediaPlayer5.setFloatOption(1153, f);
                                                        break;
                                                    }
                                                    break;
                                                case 351:
                                                    this.c6 = f;
                                                    MediaPlayer mediaPlayer6 = this.e;
                                                    if (mediaPlayer6 != null) {
                                                        mediaPlayer6.setFloatOption(1154, f);
                                                        break;
                                                    }
                                                    break;
                                                case 352:
                                                    this.d6 = f;
                                                    MediaPlayer mediaPlayer7 = this.e;
                                                    if (mediaPlayer7 != null) {
                                                        mediaPlayer7.setFloatOption(1155, f);
                                                        break;
                                                    }
                                                    break;
                                                case 353:
                                                    this.e6 = f;
                                                    MediaPlayer mediaPlayer8 = this.e;
                                                    if (mediaPlayer8 != null) {
                                                        mediaPlayer8.setFloatOption(1156, f);
                                                        break;
                                                    }
                                                    break;
                                                case 354:
                                                    this.f6 = f;
                                                    MediaPlayer mediaPlayer9 = this.e;
                                                    if (mediaPlayer9 != null) {
                                                        mediaPlayer9.setFloatOption(1157, f);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 526:
                                                            break;
                                                        case 527:
                                                            this.lc = f;
                                                            break;
                                                        case 528:
                                                            this.mc = f;
                                                            break;
                                                        case 529:
                                                            this.nc = f;
                                                            break;
                                                        default:
                                                            if (this.H2 > 0) {
                                                                this.G2.LIZJ(this.C2.LIZ(f, i));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                            }
                                    }
                                } else {
                                    this.vc = f;
                                    MediaPlayer mediaPlayer10 = this.e;
                                    if (mediaPlayer10 != null) {
                                        mediaPlayer10.setFloatOption(484, f);
                                    }
                                }
                            } else {
                                this.uc = f;
                                MediaPlayer mediaPlayer11 = this.e;
                                if (mediaPlayer11 != null) {
                                    mediaPlayer11.setFloatOption(483, f);
                                }
                            }
                        } else {
                            C2378381Hwn c2378381Hwn = this.s7;
                            if (c2378381Hwn != null) {
                                c2378381Hwn.LLJJL = f;
                            }
                        }
                    } else {
                        C2378381Hwn c2378381Hwn2 = this.s7;
                        if (c2378381Hwn2 != null) {
                            c2378381Hwn2.LJLLLL(f);
                        }
                    }
                } else {
                    VideoSurface videoSurface = this.Y8;
                    if (videoSurface != null) {
                        videoSurface.setFloatOption(4, f);
                    }
                }
            } else {
                this.s7.LJJLJ(20, f);
            }
        } else {
            this.B6 = f;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set float option key:");
            sb.append(i);
            sb.append(",value:");
            sb.append(f);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d1 A[PHI: r1
      0x01d1: PHI (r1v10 int) = (r1v9 int), (r1v15 int) binds: [B:67:0x01cf, B:65:0x01cb] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLFII(java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LLFII(java.lang.String, java.util.Map):void");
    }

    public final void LLIIIZ(int i, boolean z) {
        int iLIZIZ;
        C0ILJ c0ilj;
        C0IKN c0ikn;
        C0IKN c0ikn2;
        C0IKN c0ikn3;
        if (LIZIZ(982, this.de ? 1 : 0) == 1 && (c0ikn3 = this.L0) != null) {
            c0ikn3.LJ();
        }
        LLJLLIL();
        MediaPlayer mediaPlayer = this.pb;
        if (mediaPlayer == null) {
            mediaPlayer = this.e;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_stop, mState:");
            sb.append(this.o3.LIZIZ);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        int i2 = this.o3.LIZIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            this.G = true;
                            VideoInfoFetcher videoInfoFetcher = this.v7;
                            if (videoInfoFetcher != null) {
                                videoInfoFetcher.cancel();
                            }
                            C0H45 c0h45 = this.w7;
                            if (c0h45 != null) {
                                c0h45.LIZ();
                            }
                        }
                    } else {
                        this.G = true;
                    }
                } else {
                    this.G = true;
                    C0H45 c0h452 = this.w7;
                    if (c0h452 != null) {
                        c0h452.LIZ();
                    }
                }
            } else {
                this.G = true;
                VideoInfoFetcher videoInfoFetcher2 = this.v7;
                if (videoInfoFetcher2 != null) {
                    videoInfoFetcher2.cancel();
                }
            }
        } else {
            this.G = true;
        }
        LLIIZ();
        if (mediaPlayer != null && z && (mediaPlayer.getPlayerType() != 0 || (mediaPlayer.getPlayerType() == 0 && this.f1605J))) {
            if (!PlayerSettingCenter.getMediaPlayerNonCallWhileAsyncClose() && !this.H3) {
                mediaPlayer.stop();
            } else {
                TTVideoEngineLog.i(LJ(), "skip mediaPlayer.stop in _stop()");
            }
        }
        if (LIZIZ(982, this.de ? 1 : 0) != 1 && (c0ikn2 = this.L0) != null) {
            c0ikn2.LJ();
        }
        VideoSurface videoSurface = this.Y8;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        C0INU c0inu = this.Yd;
        if (c0inu != null) {
            c0inu.LJI();
        }
        if (this.s7 != null) {
            if (mediaPlayer != null) {
                int currentPosition = mediaPlayer.getCurrentPosition();
                LLIILII(currentPosition, false);
                C2378381Hwn c2378381Hwn = this.s7;
                C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
                if (c2378391Hwo != null) {
                    c2378391Hwo.LJLIIIL = currentPosition;
                }
                if (this.o3.LIZIZ == 3) {
                    c2378381Hwn.LJJLJLI(mediaPlayer.getIntOption(204, -1));
                }
            }
            if (this.n != 0 && (c0ikn = this.L0) != null) {
                this.s7.LIZIZ.LLD = c0ikn.LIZJ();
                this.s7.LJJJJIZL(this.kg, this.L0.LIZIZ());
            }
            this.s7.LJZL(i);
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            String str = this.g8;
            boolean z2 = !this.g1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopMethod ");
            sb2.append(i);
            sb2.append(" mState ");
            sb2.append(this.o3.LIZIZ);
            C469520IMp.LIZIZ(43, str, StringBuilderCache.release(sb2), z2);
        }
        LLLIIIL(0);
        C0IKE c0ike = this.o3;
        c0ike.LJIILJJIL = false;
        this.R7 = false;
        this.z7 = -1L;
        this.y7 = -1L;
        this.S7 = false;
        this.f1606O = 0L;
        c0ike.LJJ = false;
        c0ike.LJIJ = false;
        this.a9 = false;
        c0ike.LJIILIIL = false;
        if (i != 6) {
            if (this.q7 != null) {
                SurfaceHolder surfaceHolderLLJILJIL = LLJILJIL();
                if (surfaceHolderLLJILJIL != null) {
                    surfaceHolderLLJILJIL.removeCallback(this.q7);
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ2 = LJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("remove surface callback:");
                    sb3.append(this.q7);
                    TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb3));
                }
                this.q7.a.clear();
                this.q7 = null;
            }
            this.Ue = false;
            this.C2.remove(681);
            LLIL(3);
            VideoSurface videoSurface2 = this.Y8;
            if (videoSurface2 != null) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ3 = LJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("_isEnableEffect:");
                    sb4.append(0);
                    sb4.append(",type:");
                    sb4.append(8);
                    TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb4));
                }
                Bundle bundle = new Bundle();
                bundle.putInt("action", 19);
                bundle.putInt("effect_type", 8);
                bundle.putInt("int_value", 0);
                videoSurface2.setEffect(bundle);
            }
            this.W6 = 0;
            this.X6 = 0;
            this.Y6 = 0;
        }
        if (PlayerSettingCenter.getCcv2()) {
            iLIZIZ = this.y2.LIZIZ(42082, 0);
        } else {
            C435030Guw c435030Guw = this.eg;
            if (c435030Guw != null) {
                iLIZIZ = c435030Guw.LIZIZ(42082, 0);
            } else {
                iLIZIZ = 0;
            }
        }
        C0IO8 c0io8 = this.t7;
        if (c0io8 != null && (c0ilj = this.Ag) != null && this.xg && iLIZIZ > 0) {
            this.xg = false;
            C0IO8.LJI(c0io8.LIZIZ, new ARunnableS150S0200000_11(c0io8, c0ilj, 23));
            TTVideoEngineLog.i(LJ(), "HeadsetMonitor removeStateChangedListener");
        }
        if (PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
            LJLI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIJLIL(com.ss.ttvideoengine.Resolution r12, java.util.Map<java.lang.Integer, java.lang.String> r13) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LLIIJLIL(com.ss.ttvideoengine.Resolution, java.util.Map):void");
    }

    public final void LLJJL(long j, String str, String str2) {
        if (this.l7 == null) {
            return;
        }
        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
        videoEngineInfos.setKey(str);
        videoEngineInfos.mUsingMDLPlayFilePath = str2;
        videoEngineInfos.mHitCacheSize = j;
        LLJJJJJIL(videoEngineInfos, true);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(String str, String str2, String str3) throws JSONException, NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setDirectUrlUseDataLoader(new String[]{str}, str2, str3);
    }

    public final void LJJLIIIJLJLI(Surface surface, long j, boolean z) {
        C2378381Hwn c2378381Hwn;
        this.i = surface;
        if (surface != null && (c2378381Hwn = this.s7) != null && !this.o3.LJIILJJIL) {
            c2378381Hwn.LJLLI(C13Y0.LJ(surface));
        }
        if (this.pb != null || this.e != null) {
            LLLFF(this.i, j, z);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        this.C8 = j;
        this.D8 = j2;
        if (this.pd.LIZ(false)) {
            this.pd.LJ(12, 0, 0, fileDescriptor);
            return;
        }
        LJJIFFI();
        this.B8 = fileDescriptor;
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn == null) {
            return;
        }
        c2378381Hwn.LJLJLJ(6, null);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(String[] strArr, String str, String str2) throws JSONException, NumberFormatException {
        if (this.pd.LIZ(false)) {
            this.pd.LJI(20, strArr, 0, str, 0, str2);
        } else {
            LJJJLL(str, 0L, strArr, str2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayerSurface(Surface surface, int i, int i2) {
        if (this.pd.LIZ(false)) {
            if (i2 == 1) {
                this.pd.LJIIJJI(LIZIZ(950, (int) this.ie), surface, 56, i, 0);
                return;
            } else {
                this.pd.LJ(56, i, 0, surface);
                return;
            }
        }
        LJJLIIIJILLIZJL(surface, i, 0L, false);
    }

    @Override // X.AbstractC468780IJt
    public final boolean LJIIIZ(MediaPlayer mediaPlayer, int i, int i2) throws JSONException, NumberFormatException {
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            c0ikn.LJ();
        }
        LLLIIIL(3);
        LLLIIIIL(3, -1);
        if (this.o3.LIZIZ == 0) {
            TTVideoEngineLog.i(LJ(), "invalid state,return directly");
            return true;
        }
        String stringOption = mediaPlayer.getStringOption(5002);
        String domainForPlayer = Error.getDomainForPlayer(mediaPlayer);
        if (domainForPlayer.equals("kTTVideoErrorDomainVideoOwnPlayer") && this.Q) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("retrying, not handle error: ");
                sb.append(i);
                sb.append(", i1:");
                sb.append(i2);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            return true;
        }
        this.x2 = new Error(domainForPlayer, i, i2, stringOption);
        LLJL(this.x2);
        return true;
    }

    public final VideoInfo LLILL(Resolution resolution, int i, Map<Integer, String> map) {
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        if (iVideoModelLIZLLL != null && iVideoModelLIZLLL.hasData()) {
            VideoInfo videoInfo = iVideoModelLIZLLL.getVideoInfo(resolution, i, map, true);
            if (videoInfo != null) {
                int videoRefInt = iVideoModelLIZLLL.getVideoRefInt(7);
                if (videoRefInt == VideoRef.TYPE_AUDIO && videoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                    this.y.LIZIZ = videoInfo.getResolution();
                    this.M9 = videoInfo.getValueStr(32);
                } else if (videoRefInt == VideoRef.TYPE_VIDEO && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                    this.y.LIZIZ = videoInfo.getResolution();
                    this.M9 = videoInfo.getValueStr(32);
                }
                this.s7.LJJLI(this.M9);
                this.s7.LJJ(LJZL(this.y.LIZIZ), "");
            }
            return videoInfo;
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str, String str2) throws JSONException, NumberFormatException {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            this.fg = strArr[0];
            if (TextUtils.isEmpty(str2)) {
                setDirectUrlUseDataLoader(strArr, str);
                return;
            }
            this.rg.LJIJJLI();
            String strLJIJI = this.rg.LJIJI(LLJIJIL(str, this.y.LIZ, LIZIZ(161, this.O8), strArr, Resolution.Undefine, this.d8, null, str2, null, 0L));
            if (!((ArrayList) this.o3.LJJIII).contains(str)) {
                ((ArrayList) this.o3.LJJIII).add(str);
            }
            if (TextUtils.isEmpty(strLJIJI)) {
                setDirectURL(strArr[0]);
                return;
            } else {
                setDirectURL(strLJIJI);
                return;
            }
        }
        TTVideoEngineLog.e(LJ(), "invalid urls list, it is empty");
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceSync(Surface surface, long j, boolean z) {
        long j2 = j;
        if (j2 < 0) {
            j2 = 0;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceSync = ");
            sb.append(C13XX.LJIIIIZZ(surface));
            sb.append(",timeout:");
            sb.append(j2);
            sb.append(",fromSurfaceHolder:");
            sb.append(z);
            sb.append(",this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        LLIIIILZ(surface, j2, true, z);
    }

    public final void LJJLIIIJL(SurfaceHolder surfaceHolder, boolean z, long j) {
        C0IKN c0ikn;
        if (z && (c0ikn = this.L0) != null) {
            c0ikn.LJ();
        }
        SurfaceHolder surfaceHolderLLJILJIL = LLJILJIL();
        C0IMT c0imt = this.q7;
        if (c0imt != null && surfaceHolderLLJILJIL != null) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove callback:");
                sb.append(this.q7);
                sb.append(", surfaceholder:");
                sb.append(surfaceHolder);
                sb.append(", mSurface:");
                sb.append(C13Y0.LJ(this.i));
                sb.append(", getRealSurfaceHolder():");
                sb.append(LLJILJIL());
                TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
            }
            c0imt.a.clear();
            surfaceHolderLLJILJIL.removeCallback(c0imt);
            this.q7 = null;
        }
        if (this.k > 0) {
            this.l = null;
            if (surfaceHolder != null) {
                this.l = new WeakReference<>(surfaceHolder);
            }
        } else {
            this.j = surfaceHolder;
        }
        if (LIZIZ(951, this.f1609m) != 0) {
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                this.s7.LJLLL("external");
                this.s7.LJLLILLLL();
                mediaPlayer.setDisplay(surfaceHolder);
                this.s7.LJLLJ();
                if (surfaceHolder != null) {
                    this.s7.LJLLI(surfaceHolder.toString());
                    return;
                }
                return;
            }
            return;
        }
        if (surfaceHolder == null) {
            LLLFF(null, j, false);
            return;
        }
        Surface surface = surfaceHolder.getSurface();
        LLILLJJLI(surfaceHolder);
        LLLFF(surface, j, true);
        if (surface != null) {
            C2378381Hwn c2378381Hwn = this.s7;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SurfaceHolderWithSurface@");
            sb2.append(C13Y0.LJ(surface));
            c2378381Hwn.LJLLI(StringBuilderCache.release(sb2));
        }
        LLLF();
    }

    @Override // X.AbstractC468780IJt
    public final void LJIILJJIL(MediaPlayer mediaPlayer, int i, int i2) {
        int i3;
        boolean z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video size changed = ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        VideoSurface videoSurface = this.Y8;
        if (videoSurface != null) {
            videoSurface.updateTexDimension(i, i2);
            if (this.w9 && !this.x9 && !videoSurface.supportProcessResolution(i, i2)) {
                TTVideoEngineLog.i(LJ(), "VideoSurface resolution not support for sr");
                LLIZLLLIL(0, -7891);
            }
            if (mediaPlayer != null) {
                videoSurface.setIntOption(133, mediaPlayer.getIntOption(139, -1));
                videoSurface.setIntOption(169, mediaPlayer.getIntOption(1087, -1));
            }
        }
        int intOption = mediaPlayer.getIntOption(912, -1);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("colorTrc ");
            sb2.append(intOption);
            TTVideoEngineLog.d(strLJ2, StringBuilderCache.release(sb2));
        }
        if (intOption == 16) {
            i3 = 1;
        } else if (intOption == 18) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        VideoSurface videoSurface2 = this.Y8;
        if (videoSurface2 != null) {
            videoSurface2.setIntOption(8, i3);
            if (C0ILX.LIZLLL > 8) {
                int intOption2 = mediaPlayer.getIntOption(1082, -1);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ3 = LJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("bitDepth:");
                    sb3.append(intOption2);
                    TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
                }
                videoSurface2.setIntOption(130, intOption2);
            }
            if (LIZIZ(652, this.H9) == 1) {
                if (i3 != 1 && i3 != 2) {
                    z = false;
                } else {
                    z = true;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("effect_type", 4);
                if (z) {
                    bundle.putInt("action", 21);
                    bundle.putInt("hdr_type", i3);
                    bundle.putInt("use_effect", 1);
                } else {
                    bundle.putInt("action", 19);
                    bundle.putInt("use_effect", 0);
                }
                videoSurface2.setEffect(bundle);
            }
        }
        this.s7.LJJZZI(90, i3);
        if (this.sg) {
            int i4 = i / 3;
            if (this.pd.LIZIZ()) {
                this.pd.LJII(402, i4, i2, null);
            } else {
                this.h7.onVideoSizeChanged(this.bg, i4, i2);
            }
        } else if (this.pd.LIZIZ()) {
            this.pd.LJII(402, i, i2, null);
        } else {
            this.h7.onVideoSizeChanged(this.bg, i, i2);
        }
        if (!this.O7 && this.S) {
            TTVideoEngineLog.d(LJ(), "changed video size set");
            this.S = false;
            C2378381Hwn c2378381Hwn = this.s7;
            c2378381Hwn.LJJIJL = i;
            c2378381Hwn.LJJIJLIJ = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJL(java.lang.String r15, java.util.List r16, java.util.Map r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LJL(java.lang.String, java.util.List, java.util.Map):java.lang.String");
    }

    public final void LLLFF(Surface surface, long j, boolean z) {
        MediaPlayer mediaPlayer = this.pb;
        if (mediaPlayer == null) {
            mediaPlayer = this.e;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceHook, player:");
            sb.append(mediaPlayer);
            sb.append(", surface:");
            sb.append(C13Y0.LJ(surface));
            sb.append(", texturesurface:");
            sb.append(this.Y8);
            sb.append(", fromSurfaceHolder:");
            sb.append(z);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.V6 > 0 && surface != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) Hg;
            if (concurrentHashMap.get(surface) != null && ((Boolean) concurrentHashMap.get(surface)).booleanValue()) {
                TTVideoEngineLog.i(LJ(), "remain native render from surface hashmap");
                this.K4 = 5;
                MediaPlayer mediaPlayer2 = this.e;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setIntOption(56, 5);
                }
            }
        }
        if (mediaPlayer != null) {
            this.s7.LJLLL("external");
            this.s7.LJLLILLLL();
            if ((LIZIZ(661, this.Z8) == 1 && LLJILJIL() == null && !this.o3.LJIJ) || (LIZIZ(587, this.mb ? 1 : 0) == 1 && LIZIZ(588, this.nb ? 1 : 0) == 1)) {
                LJJLIIIJILLIZJL(surface, 1, j, z);
            } else {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ2 = LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("set surface to player = ");
                    Object objLJ = this.Y8;
                    if (objLJ == null) {
                        objLJ = C13Y0.LJ(surface);
                    }
                    sb2.append(objLJ);
                    sb2.append(", timeoutMs = ");
                    sb2.append(j);
                    TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                }
                Surface surface2 = this.Y8;
                if (surface2 == null) {
                    surface2 = surface;
                }
                LJJLIIIJILLIZJL(surface2, 0, j, z);
                if (this.Y8 != null && this.X8 != null) {
                    if (this.Q4 == 1) {
                        LJJII();
                    }
                    this.Y8.updateRenderSurface(surface);
                    C2378391Hwo c2378391Hwo = this.s7.LIZIZ;
                    if (c2378391Hwo != null) {
                        c2378391Hwo.LLLLII = 1;
                    }
                }
            }
            if (this.V6 > 0 && surface != null) {
                this.Pe = surface;
            }
            this.s7.LJLLJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJILJILJ(android.content.Context r10, int r11, java.util.Map r12) {
        /*
            Method dump skipped, instructions count: 1006
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468760IJr.LLJILJILJ(android.content.Context, int, java.util.Map):void");
    }

    public final void LJJLIIIJILLIZJL(Surface surface, int i, long j, boolean z) {
        int i2;
        MediaPlayer mediaPlayer = this.pb;
        if (mediaPlayer != null || (mediaPlayer = this.e) != null) {
            if (surface == null) {
                mediaPlayer.setSurfaceTimeOut(null, (int) j);
                return;
            }
            int i3 = 0;
            if (i == 1) {
                if (this.R4 == 1) {
                    mediaPlayer.setIntOption(4024, 0);
                }
                mediaPlayer.setIntOption(4027, z ? 1 : 0);
                mediaPlayer.setSurfaceTimeOut(surface, (int) j);
                C2378381Hwn c2378381Hwn = this.s7;
                String strLJ = C13Y0.LJ(surface);
                if (!TextUtils.isEmpty(c2378381Hwn.LJLJLJ)) {
                    return;
                }
                c2378381Hwn.LJLJLJ = strLJ;
                return;
            }
            if (this.R4 == 1) {
                if (this.Y8 != null) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                mediaPlayer.setIntOption(4024, i2);
            }
            if (z && this.Y8 == null) {
                i3 = 1;
            }
            mediaPlayer.setIntOption(4027, i3);
            Surface surface2 = this.Y8;
            if (surface2 == null) {
                surface2 = surface;
            }
            mediaPlayer.setSurfaceTimeOut(surface2, (int) j);
            C2378381Hwn c2378381Hwn2 = this.s7;
            VideoSurface videoSurface = this.Y8;
            if (videoSurface != null) {
                surface = videoSurface;
            }
            String string = surface.toString();
            if (!TextUtils.isEmpty(c2378381Hwn2.LJLJLJ)) {
                return;
            }
            c2378381Hwn2.LJLJLJ = string;
        }
    }

    public final void LLIIIILZ(Surface surface, long j, boolean z, boolean z2) {
        if (surface == null) {
            this.ra = System.currentTimeMillis();
        }
        if (PlayerSettingCenter.getOptimizeSetSurfaceApi()) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "Optimize Set Surface Api");
            }
            if (this.pd.LIZ(false)) {
                LJJLIIIJLJLI(surface, j, z2);
                return;
            } else if (z) {
                LJJLIIIJLJLI(surface, j, z2);
                return;
            } else {
                LJJLIIIJLJLI(surface, 0L, z2);
                return;
            }
        }
        if (this.pd.LIZ(false)) {
            if (this.Uf > 0) {
                C1C7B.LIZLLL(j, new ARunnableS7S0210000_11(this, surface, z2, 2));
                return;
            } else {
                if (this.pd.LJIIJJI(j, surface, 54, 0, z2 ? 1 : 0) || surface == null) {
                    return;
                }
                this.sa = 1;
                return;
            }
        }
        if (z) {
            C1C7B.LIZLLL(j, new ARunnableS7S0210000_11(this, surface, z2, 3));
        } else {
            LJJLIIIJLJLI(surface, 0L, z2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSRInitConfig(int i, String str, String str2, String str3) {
        this.d9 = this.e9;
        this.e9 = i;
        this.f9 = str;
        this.g9 = str2;
        this.h9 = str3;
        C2378381Hwn c2378381Hwn = this.s7;
        c2378381Hwn.LJLLLLLL.LIZ = i;
        c2378381Hwn.LJLLLLLL.LIZIZ = EngineGlobalConfig.getInstance().getEnableBmf();
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]sr init config = ");
            sb.append(this.e9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.f9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.g9);
            sb.append(", ");
            sb.append(this.h9);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LJJJLL(String str, long j, String[] strArr, String str2) throws JSONException, NumberFormatException {
        String strLJIJ = str;
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            if (PlayerSettingCenter.getForceMdlInEngineV2()) {
                int i = DataLoaderHelper.LJJLIL;
                if (C0IQ1.LIZ.LJJJJZ()) {
                    if (TextUtils.isEmpty(strLJIJ) && strArr.length == 1) {
                        strLJIJ = TTHelper.LJIJ(strArr[0]);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String strLJ = LJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("engine hook to mdl in _doSetDirectUrlUseDataLoader. url:");
                            sb.append(strArr[0]);
                            sb.append(", key:");
                            sb.append(strLJIJ);
                            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
                        }
                    }
                    if (LIZIZ(BalanceExecutionNormalLow.ID, this.L8) == 0) {
                        setIntOption(BalanceExecutionNormalLow.ID, 1);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.i(LJ(), "engine hook to mdl in _doSetDirectUrlUseDataLoader. set enable dataloader to 1");
                        }
                    }
                }
            }
            this.fg = strArr[0];
            if (TextUtils.isEmpty(strLJIJ)) {
                LJJJLIIL(strArr[0], strArr);
                this.s7.LJJZZI(174, IVideoEventLogger.MdlInvalidCode.EmptyKey.ordinal());
            } else if (LIZIZ(BalanceExecutionNormalLow.ID, this.L8) == 0) {
                LJJJLIIL(strArr[0], strArr);
                this.s7.LJJZZI(174, IVideoEventLogger.MdlInvalidCode.OptionNotSet.ordinal());
            } else {
                this.rg.LJIJJLI();
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ2 = LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setDirectUrlUseDataLoader key = ");
                    sb2.append(strLJIJ);
                    sb2.append(", videoId = ");
                    sb2.append(str2);
                    TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                }
                String str3 = strLJIJ;
                String strLJIJI = this.rg.LJIJI(LLJIJIL(strLJIJ, str2, LIZIZ(161, this.O8), strArr, Resolution.Undefine, this.d8, null, null, null, j));
                if (!((ArrayList) this.o3.LJJIII).contains(str3)) {
                    ((ArrayList) this.o3.LJJIII).add(str3);
                }
                if (TextUtils.isEmpty(strLJIJI)) {
                    LJJJLIIL(strArr[0], strArr);
                } else {
                    this.y.LIZ = str2;
                    if (LIZIZ(606, this.cb) == 1) {
                        for (String str4 : strArr) {
                            if (!URLUtil.isValidUrl(str4)) {
                            }
                        }
                        TTVideoEngineLog.e(LJ(), "invalid urls list, all url invalid");
                        LLJL(new Error("kTTVideoErrorDomainVideoOwnPlayer", -9966, "Direct url is invalid url."));
                        return;
                    }
                    LJJJLIIL(strLJIJI, strArr);
                    C0IOS.LJFF(this.o3.LJJIIJ, str2, str3, strArr);
                }
                C2378381Hwn c2378381Hwn = this.s7;
                if (c2378381Hwn != null) {
                    c2378381Hwn.LJJIII = strLJIJI;
                }
            }
            this.y.LIZ = str2;
            return;
        }
        TTVideoEngineLog.e(LJ(), "invalid urls list, it is empty");
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0ILJ] */
    public C468760IJr(Context context, int i, Map map, TTVideoEngine tTVideoEngine) {
        Resolution resolution = Resolution.Undefine;
        this.Yb = resolution.getIndex();
        Resolution resolution2 = Resolution.SuperHigh;
        this.Zb = resolution2.getIndex();
        this.ac = resolution2.getIndex();
        this.bc = 1;
        this.cc = null;
        this.dc = null;
        this.ec = null;
        this.fc = null;
        this.gc = resolution.getIndex();
        this.hc = null;
        this.ic = 0;
        this.kc = 0;
        this.lc = 9.0f;
        this.mc = 2.0f;
        this.nc = 1.0f;
        this.oc = 0;
        this.pc = -1;
        this.qc = -1;
        this.rc = -1;
        this.sc = -1;
        this.tc = 0;
        this.uc = 1.0f;
        this.vc = 1.0f;
        this.wc = 0;
        this.xc = 0;
        this.yc = 0;
        this.zc = 0;
        this.Ac = 0;
        this.Bc = 0;
        this.Cc = 0;
        this.Dc = 0;
        this.Ec = 0;
        this.Fc = 0;
        this.Gc = 0;
        this.Hc = 0;
        this.Ic = 0;
        this.Jc = 0;
        this.Kc = 0;
        this.Lc = 0;
        this.Mc = 1;
        this.Nc = 0;
        this.Oc = 0;
        this.Pc = 0;
        this.Qc = 1;
        this.Rc = 0;
        this.Sc = 0;
        this.Tc = 0;
        this.Uc = false;
        this.Vc = 0;
        this.Wc = 0;
        this.Xc = 0;
        this.Yc = 0;
        this.Zc = 0;
        this.ad = 0;
        this.bd = 0;
        this.cd = 0;
        this.dd = 0;
        this.ed = 0;
        this.fd = 0;
        this.gd = 0;
        this.hd = 0;
        this.id = 0;
        this.jd = 0;
        this.kd = 0;
        this.ld = 0;
        this.md = 0;
        this.nd = 0;
        this.od = false;
        this.ud = null;
        this.vd = 0;
        this.zd = -1;
        this.Ad = 0;
        this.Bd = 0;
        this.Cd = 0;
        this.Dd = 0;
        this.Ed = -3;
        this.Fd = 0;
        this.Gd = 0;
        this.Hd = 0;
        this.Id = 0;
        this.Jd = -1;
        this.Kd = 0;
        this.Ld = 0;
        this.Md = -1;
        this.Nd = 0;
        this.Od = -1;
        this.Pd = -1;
        this.Qd = -1L;
        this.Rd = 0;
        this.Sd = 0;
        this.Td = 0;
        this.Ud = false;
        this.Vd = 0;
        this.Wd = 0;
        this.Xd = 0;
        this.Yd = null;
        this.Zd = 0;
        this.ae = false;
        this.be = false;
        this.ce = false;
        this.de = false;
        this.ee = 300;
        this.fe = 0;
        this.ie = 0L;
        this.je = 0;
        this.ke = -1;
        this.le = -1;
        this.f1604me = -1;
        this.ne = -1;
        this.oe = new ArrayList<>();
        this.pe = -1;
        this.qe = -1;
        this.re = -1;
        this.se = 0;
        this.te = false;
        this.ue = 0;
        this.ve = 0;
        this.we = 0;
        this.xe = 0;
        this.ye = 1;
        this.ze = 0;
        this.Ae = 0;
        this.Be = 0;
        this.Ce = 0;
        this.De = 0;
        this.Ee = 0;
        this.Fe = 0;
        this.Ge = 0;
        this.He = 0;
        this.Ie = 0;
        this.Je = 60;
        this.Ke = 0;
        this.Le = 0;
        this.Me = 0;
        this.Ne = 0;
        this.Oe = 0;
        this.Pe = null;
        this.Re = null;
        this.Te = new AtomicBoolean(false);
        this.Ue = false;
        this.Ve = 0;
        this.We = 0L;
        this.Xe = -1;
        this.Ye = 0;
        this.Ze = -1;
        this.af = -1;
        this.bf = -1;
        this.cf = -1;
        this.df = -1;
        this.ef = -1;
        this.ff = -1;
        this.gf = -1;
        this.hf = -1;
        this.f0if = -1;
        this.jf = -1;
        this.kf = -1;
        this.lf = -1;
        this.mf = -1;
        this.nf = -1;
        this.of = -1;
        this.pf = -1;
        this.qf = -1;
        this.rf = -1;
        this.sf = -1;
        this.tf = -1;
        this.uf = -1;
        this.vf = 1;
        this.wf = -1;
        this.xf = -1;
        this.yf = -1;
        this.zf = -1;
        this.Af = -1;
        this.Bf = -1;
        this.Cf = -1;
        this.Df = -1;
        this.Ef = -1;
        this.Ff = -1;
        this.Gf = -1;
        this.Hf = -1;
        this.If = -1;
        this.Jf = -1;
        this.Kf = -1;
        this.Lf = -1;
        this.Mf = -1;
        this.Nf = -1;
        this.Of = -1;
        this.Pf = -1;
        this.Qf = -1;
        this.Rf = -1;
        this.Tf = -1;
        this.Uf = -1;
        this.Vf = false;
        this.Wf = false;
        this.Xf = false;
        this.ag = new CopyOnWriteArraySet();
        this.cg = false;
        this.fg = null;
        this.gg = false;
        this.hg = false;
        this.ig = false;
        this.jg = false;
        this.kg = -1;
        this.lg = "";
        this.mg = -1;
        this.ng = 0;
        this.og = 0;
        this.pg = 0;
        this.sg = false;
        this.tg = 0;
        this.ug = 0;
        this.vg = 0;
        this.wg = null;
        this.xg = false;
        this.yg = 0;
        this.zg = 0;
        this.Ag = new InterfaceC469490IMm() { // from class: X.0ILJ
            @Override // X.InterfaceC469490IMm
            public final void LIZ(boolean z, boolean z2) {
                MediaPlayer mediaPlayer = this.LIZ.e;
                if (mediaPlayer != null) {
                    mediaPlayer.setIntOption(4011, 1);
                }
            }
        };
        this.bg = tTVideoEngine;
        if (EngineGlobalConfig.getInstance().LJIIJ != 1) {
            TTVideoEngineLog.d(LJ(), "JniUtils.loadLibrary in TTVideoEngineImplV2 new");
            C0INJ.LIZJ();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init2, type:");
            sb.append(i);
            sb.append(", this:");
            sb.append(this);
            sb.append(", version:");
            sb.append("1.10.174.1");
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (PlayerSettingCenter.INSTANCE.getDASP_SIGNAL_COLLECTIONS_CONCURRENT_OPT()) {
            this.Yf = new CopyOnWriteArrayList();
        } else {
            this.Yf = new ArrayList();
        }
        this.o3 = new C0IKE();
        C0IKF c0ikf = new C0IKF();
        this.qg = c0ikf;
        C0ILU c0ilu = new C0ILU(this);
        C2378381Hwn c2378381Hwn = new C2378381Hwn(context, null, null);
        this.s7 = c2378381Hwn;
        if (PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
            LJLI();
            c2378381Hwn.LLF(this.o3.LJJIFFI);
        }
        C468770IJs c468770IJs = new C468770IJs(context, c0ilu);
        this.rg = c468770IJs;
        c468770IJs.LJIIIIZZ = this;
        if (!((CopyOnWriteArrayList) c0ikf.LIZ).contains(c468770IJs)) {
            ((CopyOnWriteArrayList) c0ikf.LIZ).add(c468770IJs);
        }
        LLJILJILJ(context, i, map);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSRInitConfig(int i, String str, String str2, String str3, int i2, int i3, int i4) {
        this.d9 = this.e9;
        this.e9 = i;
        this.f9 = str;
        this.g9 = str2;
        this.h9 = str3;
        this.i9 = i2;
        this.j9 = i3;
        this.k9 = i4;
        C2378381Hwn c2378381Hwn = this.s7;
        if (c2378381Hwn != null) {
            C0IMW c0imw = c2378381Hwn.LJLLLLLL;
            c0imw.LIZ = i;
            c0imw.LJ = i3;
            c2378381Hwn.LJLLLLLL.LIZIZ = EngineGlobalConfig.getInstance().getEnableBmf();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]sr init config = ");
            sb.append(this.e9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.f9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.g9);
            sb.append(", ");
            sb.append(this.h9);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final C468970IKm LLJIJIL(String str, String str2, long j, String[] strArr, Resolution resolution, String str3, VideoInfo videoInfo, String str4, String str5, long j2) {
        boolean z;
        IVideoModel iVideoModelLIZLLL = C469000IKp.LIZLLL(this.y);
        boolean z2 = true;
        if (iVideoModelLIZLLL != null && iVideoModelLIZLLL.hasFormat(IVideoModel.Format.HLS)) {
            z = true;
        } else {
            z = false;
        }
        if (this.g != 0 && (LIZIZ(5010, this.u2 ? 1 : 0) == 0 || this.g != 5)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("force disable native mal because play type: ");
                sb.append(this.g);
                TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb));
            }
        } else {
            z2 = false;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cdn type is: ");
            sb2.append(this.rg.LJIILLIIL(301));
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb2));
        }
        int intOption = this.uf;
        if (this.H2 > 0) {
            intOption = this.C2.getIntOption(803);
        }
        C468970IKm c468970IKm = new C468970IKm();
        c468970IKm.LIZ = str;
        c468970IKm.LIZIZ = str2;
        c468970IKm.LIZJ = j;
        c468970IKm.LIZLLL = strArr;
        c468970IKm.LJ = resolution;
        c468970IKm.LJFF = str3;
        c468970IKm.LJI = videoInfo;
        c468970IKm.LJII = str4;
        c468970IKm.LJIIIIZZ = str5;
        c468970IKm.LJIIIZ = z2;
        c468970IKm.LJIIJ = z;
        c468970IKm.LJIIJJI = this.ib;
        c468970IKm.LJIIL = intOption;
        return c468970IKm;
    }
}
