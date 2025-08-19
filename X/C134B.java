package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.concentration_score.SmartConcentrationScoreConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.random.Random;
import org.json.JSONObject;

/* renamed from: X.134B, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C134B extends SmartService implements InterfaceC19936012sd {
    public static final /* synthetic */ int U = 0;
    public boolean A;
    public int B;
    public long C;
    public long D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public int f4061J;
    public boolean K;
    public List<Integer> L;
    public int M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public int f4062O;
    public boolean P;
    public double Q;
    public final HashSet<String> R;
    public final HashSet<String> S;
    public final HashSet<String> T;
    public boolean e;
    public SmartConcentrationScoreConfig f;
    public SmartService g;
    public int h;
    public long i;
    public List<String> j;
    public String k;
    public SmartOutputData l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4063m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public ScheduledFuture<?> s;

    /* renamed from: t, reason: collision with root package name */
    public final C134D f4064t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return this.l;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    public final void LJIILJJIL() {
        int i = this.B + 1;
        this.B = i;
        if (i == this.f4061J) {
            int i2 = 0;
            SmartOutputData smartOutputData = new SmartOutputData(0);
            smartOutputData.LIZ = ProfileManager.VERSION;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (this.u) {
                i2 = 1;
            } else if (this.v) {
                i2 = 2;
            } else if (this.w) {
                i2 = 3;
            } else if (this.y) {
                i2 = 4;
            }
            linkedHashMap.put(Scene.SCENE_SERVICE, Integer.valueOf(i2));
            linkedHashMap.put("trigger_by_action", 1);
            smartOutputData.LIZLLL = linkedHashMap;
            this.l = smartOutputData;
            LJIIIIZZ(smartOutputData);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.134D] */
    public C134B() {
        super("smart_concentration_score_service");
        this.j = CollectionsKt__CollectionsKt.emptyList();
        this.k = "";
        this.n = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.o = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.p = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.q = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.r = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.f4064t = new Runnable() { // from class: X.134D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Aweme awemeLIZLLL;
                C134B c134b = this.a;
                if (c134b.x) {
                    c134b.LJIIZILJ(true);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = c134b.o;
                    if (c134b.u) {
                        if (c134b.E) {
                            j = c134b.p;
                        } else {
                            return;
                        }
                    }
                    if (c134b.v) {
                        if (c134b.F) {
                            j = c134b.q;
                        } else {
                            return;
                        }
                    }
                    if (c134b.w) {
                        if (c134b.G) {
                            j = c134b.r;
                        } else {
                            return;
                        }
                    }
                    if (jCurrentTimeMillis - Math.max(c134b.C, c134b.D) >= j) {
                        if (c134b.H && !c134b.u && !c134b.v && !c134b.w) {
                            MLCommonService.Companion.getClass();
                            InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
                            String aid = null;
                            if (awemeAdapter != null && (awemeLIZLLL = ((C19895012m1) awemeAdapter).LIZLLL()) != null) {
                                aid = awemeLIZLLL.getAid();
                            }
                            if (C19948712ug.LJ(C19939612tD.LJ(aid), "duration", 0) <= c134b.I) {
                                c134b.LJIILJJIL();
                                c134b.z = true;
                                return;
                            }
                            return;
                        }
                        c134b.LJIILJJIL();
                        c134b.z = true;
                    }
                }
            }
        };
        this.A = true;
        this.C = -1L;
        this.D = -1L;
        this.I = 120000L;
        this.f4061J = 1;
        this.L = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 3, 3, 2});
        this.N = "";
        this.f4062O = -1;
        this.Q = 0.1d;
        this.R = SetsKt__SetsKt.hashSetOf("play_completed", "video_play_end");
        this.S = SetsKt__SetsKt.hashSetOf("play_first_frame", "enter_listen_video", "exit_listen_video", "livesdk_live_show", "livesdk_live_play", "livesdk_live_leave", "livesdk_live_window_duration", "enter_personal_detail", "leave_personal_detail");
        this.T = SetsKt__SetsKt.hashSetOf("app_background", "enter_homepage_tab");
    }

    public final void LJIILLIIL() {
        if (this.P && Random.Default.nextFloat() >= this.Q) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("current_tab", this.k);
                jSONObject.put("is_listen_video", this.u);
                jSONObject.put("is_watch_live_feed", this.v);
                jSONObject.put("is_watch_live", this.w);
                jSONObject.put("in_trigger_tab", this.x);
                jSONObject.put("in_personal_detail", this.y);
                jSONObject.put("continuous_cnt", this.B);
                jSONObject.put("current_tab", this.k);
                jSONObject.put("continuous_play_cnt", this.M);
                jSONObject.put("video_duration", this.f4062O);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Scene.SCENE_SERVICE, "smart_concentration_score_service");
                jSONObject2.put("s_result", "0");
                jSONObject2.put("ext_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_run", jSONObject2, "com.ss.android.ugc.aweme.ml.impl.concentration_score.SmartConcentrationScoreServiceImpl", "com.ss.android.ugc.aweme.ml.impl.concentration_score.SmartConcentrationScoreServiceImpl", "outLowConcentration", "()V", "0");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.con92.sma75", "oulowcon82", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (this.f4063m) {
            this.B = 0;
        }
        if (this.K) {
            this.M = 0;
            this.N = "";
        }
        SmartOutputData smartOutputData = new SmartOutputData(0);
        smartOutputData.LIZ = "0";
        this.l = smartOutputData;
        LJIIIIZZ(smartOutputData);
    }

    public final void LJIIZILJ(boolean z) {
        ScheduledFuture<?> scheduledFuture = this.s;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        if (z) {
            this.s = C20010613Bd.LIZ().schedule(this.f4064t, this.n, TimeUnit.MILLISECONDS);
        }
    }

    public final void LJIILL(int i) {
        if (!this.z) {
            this.f4062O = i;
            int i2 = 0;
            SmartOutputData smartOutputData = new SmartOutputData(0);
            smartOutputData.LIZ = ProfileManager.VERSION;
            smartOutputData.LIZLLL = new LinkedHashMap();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (this.u) {
                i2 = 1;
            } else if (this.v) {
                i2 = 2;
            } else if (this.w) {
                i2 = 3;
            } else if (this.y) {
                i2 = 4;
            }
            linkedHashMap.put(Scene.SCENE_SERVICE, Integer.valueOf(i2));
            linkedHashMap.put("trigger_by_repeat", 1);
            smartOutputData.LIZLLL = linkedHashMap;
            this.l = smartOutputData;
            LJIIIIZZ(smartOutputData);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inLowConcentrationByRepeat,concentrationScore:");
            sb.append(smartOutputData);
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0235  */
    @Override // X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r12, X.C19948512ue r13) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C134B.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }
}
