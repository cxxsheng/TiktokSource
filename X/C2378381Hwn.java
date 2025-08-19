package X;

import O.O;
import Y.ARunnableS150S0200000_11;
import Y.ARunnableS22S0110000_46;
import Y.ARunnableS382S0100000_46;
import Y.ARunnableS55S1100000_46;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.WindowManager;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.networkpredictor.DefaultSpeedPredictor;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Hwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378381Hwn implements IVideoEventLogger {
    public static int LLL = 1;
    public static final Map LLLF = new HashMap();
    public InterfaceC2378251Hwa LIZ;
    public final C2378261Hwb LIZJ;
    public final C2378301Hwf LIZLLL;
    public final C2378291Hwe LJ;
    public final C2378281Hwd LJFF;
    public C2378241HwZ LJI;
    public final C2378481Hwx LJII;
    public C0IO8 LJIIIIZZ;
    public C469480IMl LJIIIZ;
    public C2378401Hwp LJIIJ;
    public boolean LJIIJJI;
    public ArrayList LJIILJJIL;
    public ArrayList<String> LJIILL;
    public ArrayList LJIILLIIL;
    public ArrayList LJIIZILJ;
    public ArrayList LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public int LJJIIZ;
    public boolean LJJIIZI;
    public Map LJJIJ;
    public String LJJJ;
    public long LJJJI;
    public int LJJJJI;
    public long LJJJJIZL;
    public int LJJJJJ;
    public int LJJJJJL;
    public int LJJJJL;
    public String LJJJJLL;
    public int LJJJJZ;
    public int LJJJJZI;
    public IVideoModel LJJJLIIL;
    public long LJJJZ;
    public long LJJL;
    public int LJJLI;
    public final Context LJJLIIIIJ;
    public boolean LJJZZIII;
    public boolean LJL;
    public boolean LJLJI;
    public boolean LJLJJI;
    public boolean LJLJJL;
    public boolean LJLJJLL;
    public String LJLJLJ;
    public C2372221Hmr LJLJLLL;
    public C0IT2 LJLL;
    public int LJLLI;
    public int LJLLJ;
    public long LJLLL;
    public long LJLLLL;
    public C0IMW LJLLLLLL;
    public C1095070eUg LJLZ;
    public C0HKP LJZ;
    public C0HUG LJZI;
    public C469170ILg LJZL;
    public final C2378501Hwz LL;
    public C0IPY LLD;
    public String LLF;
    public final C2185631AZa LLFF;
    public C440260H8b LLFFF;
    public boolean LLFZ;
    public C2378511Hx0 LLI;
    public C2378461Hwv LLILLJJLI;
    public ArrayList<String> LLJJJJJIL;
    public final C2378411Hwq LLJZIJLIL;
    public int LJIIL = Integer.MIN_VALUE;
    public int LJIILIIL = Integer.MIN_VALUE;
    public String LJJI = "";
    public String LJJIFFI = "";
    public int LJJII = Integer.MIN_VALUE;
    public String LJJIII = "";
    public String LJJIIJ = "";
    public int LJJIIJZLJL = Integer.MIN_VALUE;
    public int LJJIJIIJI = Integer.MIN_VALUE;
    public int LJJIJIIJIL = Integer.MIN_VALUE;
    public int LJJIJIL = Integer.MIN_VALUE;
    public int LJJIJL = Integer.MIN_VALUE;
    public int LJJIJLIJ = Integer.MIN_VALUE;
    public int LJJIL = Integer.MIN_VALUE;
    public long LJJIZ = -2147483648L;
    public int LJJJIL = Integer.MIN_VALUE;
    public int LJJJJ = Integer.MIN_VALUE;
    public int LJJJJLI = Integer.MIN_VALUE;
    public long LJJJLL = -2147483648L;
    public long LJJJLZIJ = -2147483648L;
    public String LJJLIIIJ = "";
    public int LJJLIIIJILLIZJL = -1002;
    public long LJJLIIIJJI = -2147483648L;
    public long LJJLIIIJJIZ = -2147483648L;
    public int LJJLIIIJL = Integer.MIN_VALUE;
    public int LJJLIIIJLJLI = Integer.MIN_VALUE;
    public int LJJLIIIJLLLLLLLZ = Integer.MIN_VALUE;
    public int LJJLIIJ = Integer.MIN_VALUE;
    public int LJJLIL = Integer.MIN_VALUE;
    public int LJJLJ = Integer.MIN_VALUE;
    public long LJJLJLI = -2147483648L;
    public long LJJLL = -2147483648L;
    public long LJJZ = -2147483648L;
    public int LJJZZI = Integer.MIN_VALUE;
    public int LJLI = Integer.MIN_VALUE;
    public int LJLIIIL = Integer.MIN_VALUE;
    public int LJLIIL = Integer.MIN_VALUE;
    public int LJLIL = Integer.MIN_VALUE;
    public int LJLILLLLZI = Integer.MIN_VALUE;
    public float LJLJL = Float.MIN_VALUE;
    public int LJLLILLLL = 100;
    public int LLFII = 12;
    public final Map LLIFFJFJJ = new HashMap();
    public int LLII = Integer.MIN_VALUE;
    public int LLIIII = 0;
    public int LLIIIILZ = Integer.MIN_VALUE;
    public int LLIIIJ = Integer.MIN_VALUE;
    public int LLIIIL = Integer.MIN_VALUE;
    public int LLIIIZ = Integer.MIN_VALUE;
    public int LLIIJI = Integer.MIN_VALUE;
    public int LLIIJLIL = Integer.MIN_VALUE;
    public String LLIIL = "";
    public String LLIILII = "";
    public String LLIILZL = "";
    public int LLIIZ = Integer.MIN_VALUE;
    public int LLIL = Integer.MIN_VALUE;
    public int LLILII = Integer.MIN_VALUE;
    public int LLILIL = Integer.MIN_VALUE;
    public String LLILL = "";
    public long LLILLIZIL = -2147483648L;
    public ArrayList<String> LLILLL = new ArrayList<>();
    public ArrayList<String> LLILZ = new ArrayList<>();
    public ArrayList<String> LLILZIL = new ArrayList<>();
    public ArrayList<String> LLILZLL = new ArrayList<>();
    public ArrayList<String> LLIZ = new ArrayList<>();
    public ArrayList<String> LLIZLLLIL = new ArrayList<>();
    public ArrayList<String> LLJ = new ArrayList<>();
    public ArrayList<Integer> LLJI = new ArrayList<>();
    public ArrayList<Integer> LLJIJIL = new ArrayList<>();
    public ArrayList<String> LLJILJIL = new ArrayList<>();
    public boolean LLJILJILJ = false;
    public Error LLJILLL = null;
    public int LLJJ = -1;
    public long LLJJI = -2147483648L;
    public long LLJJIII = -2147483648L;
    public long LLJJIJI = -2147483648L;
    public long LLJJIJIIJIL = -2147483648L;
    public long LLJJIJIL = -2147483648L;
    public int LLJJJ = Integer.MIN_VALUE;
    public long LLJJJIL = -2147483648L;
    public String LLJJJJ = null;
    public ArrayList<String> LLJJJJLIIL = new ArrayList<>();
    public float LLJJL = Float.MIN_VALUE;
    public int LLJJLIIIJLLLLLLLZ = Integer.MIN_VALUE;
    public long LLJL = -2147483648L;
    public HashMap<String, Object> LLJLIL = null;
    public int LLJLILLLLZIIL = Integer.MIN_VALUE;
    public String LLJLL = "";
    public ArrayList<String> LLJLLIL = new ArrayList<>();
    public String LLJLLL = "";
    public String LLJZ = "";
    public C2378391Hwo LIZIZ = new C2378391Hwo();

    public final void LJIIZILJ() {
        LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLFF() throws JSONException, UnsupportedEncodingException {
        InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
        if (interfaceC2378251Hwa != null) {
            Map<String, Long> mapLJFF = interfaceC2378251Hwa.LJFF();
            if (mapLJFF != null) {
                long jLongValue = mapLJFF.get("vps").longValue();
                long jLongValue2 = mapLJFF.get("vds").longValue();
                long jLongValue3 = mapLJFF.get("single_vds").longValue();
                long jLongValue4 = mapLJFF.get("accu_vds").longValue();
                C2378391Hwo c2378391Hwo = this.LIZIZ;
                c2378391Hwo.LJJIJL = this.LJJJZ + jLongValue;
                if (this.LJJIIZI) {
                    c2378391Hwo.LJJIJLIJ = this.LJJL + jLongValue3;
                } else {
                    c2378391Hwo.LJJIJLIJ = this.LJJL + jLongValue2;
                }
                c2378391Hwo.LJJIL = this.LJJL + jLongValue4;
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("_sendEvent accumVDS:");
                    sb.append(this.LJJL);
                    sb.append(", vds:");
                    sb.append(jLongValue2);
                    sb.append(", single_vds:");
                    sb.append(jLongValue3);
                    sb.append(", mEvent.vds:");
                    sb.append(this.LIZIZ.LJJIJLIJ);
                    sb.append(", accu_vds:");
                    sb.append(jLongValue4);
                    TTVideoEngineLog.i("VideoEventLoggerV2", StringBuilderCache.release(sb));
                }
                final long j = this.LIZIZ.LJJIJL;
                C1C7B.LIZ(new Runnable(j) { // from class: X.0IMa
                    public CallbackRunnable _d_p;
                    public final long a;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0IMZ c0imz = C0IMZ.LIZLLL;
                        if (c0imz != null) {
                            long j2 = this.a;
                            synchronized (c0imz) {
                                if (j2 > 0) {
                                    c0imz.LIZJ += j2;
                                }
                            }
                        }
                    }

                    {
                        this.a = j;
                    }
                }, false);
            }
            this.LIZIZ.LLIIIL = this.LIZ.LJ(1);
            LJJIJIIJI(this.LIZ.LJ(2));
            this.LIZIZ.LLIIIZ = this.LIZ.LJ(3);
            this.LIZIZ.LLIIJI = this.LIZ.LJ(4);
            this.LIZIZ.LJLLILLLL = this.LIZ.LJIIIZ(23);
            this.LIZIZ.LLJJI = this.LIZ.LJIIIZ(34);
            this.LIZIZ.LLJJ = this.LIZ.LJIIIZ(35);
            this.LIZIZ.LLJJIII = this.LIZ.LJIIIZ(36);
            if (this.LIZIZ.LJLLL == null) {
                String strLJ = this.LIZ.LJ(5);
                if (strLJ == null) {
                    strLJ = "";
                }
                this.LIZIZ.LJLLL = strLJ;
            }
            String strLJ2 = this.LIZ.LJ(33);
            if (!TextUtils.isEmpty(strLJ2)) {
                this.LIZIZ.LJLLLL = strLJ2;
            }
            LJ();
            this.LIZIZ.LLIILII = this.LIZ.LJIIIZ(61);
            this.LIZIZ.LLIILZL = this.LIZ.LJIIIZ(27);
            this.LIZIZ.LJLZ = this.LIZ.LJIIIZ(30);
            this.LIZIZ.LLJIJIL = this.LIZ.LJ(31);
            this.LIZIZ.LLJILJIL = this.LIZ.LJ(32);
            this.LIZIZ.LLJILJILJ = this.LIZ.LJ(111);
            if (this.LLILLJJLI.LIZJ > 0) {
                this.LIZIZ.LLILLJJLI = this.LIZ.LJIIIZ(81);
            }
            this.LIZIZ.LLILLL = this.LIZ.LJIIIZ(98);
            this.LIZIZ.LLILZ = this.LIZ.LJIIIZ(177);
            this.LIZIZ.LLILZLL = this.LIZ.LJ(178);
            this.LIZIZ.LLILZIL = this.LIZ.LJIIIZ(179);
            if (!TTVideoEngine.sColdStartOptimize || LLL == 0) {
                this.LIZIZ.LLLLL = this.LIZ.LIZIZ(54);
                this.LIZIZ.LLLLLIL = this.LIZ.LIZIZ(57);
                this.LIZIZ.LLLLLILLIL = this.LIZ.LIZIZ(58);
            }
            int iLJIIIZ = this.LIZ.LJIIIZ(100);
            if (iLJIIIZ != 0) {
                this.LIZIZ.LLLLIIL = iLJIIIZ;
            }
            if (!TTVideoEngine.sBuryDataOptimize) {
                this.LIZIZ.LLLLLJLJLL = this.LIZ.LIZIZ(140);
                this.LIZIZ.LLLLLL = this.LIZ.LIZIZ(141);
                this.LIZIZ.LLLLLLL = this.LIZ.LJIIIZ(142);
                this.LIZIZ.LLZZJLIL = this.LIZ.LJ(143);
                int iLJIIIZ2 = this.LIZ.LJIIIZ(145);
                float fLJIIIIZZ = this.LIZ.LJIIIIZZ(82);
                if (iLJIIIZ2 > 0 && fLJIIIIZZ > 0.0f) {
                    this.LIZIZ.LLIIIILZ = (int) ((iLJIIIZ2 / fLJIIIIZZ) * 1000.0d);
                }
            }
            C2378391Hwo c2378391Hwo2 = this.LIZIZ;
            if (c2378391Hwo2.b == Integer.MIN_VALUE) {
                c2378391Hwo2.b = this.LIZ.LJIIIZ(63);
            }
            C2378391Hwo c2378391Hwo3 = this.LIZIZ;
            if (c2378391Hwo3.c == Integer.MIN_VALUE) {
                c2378391Hwo3.c = this.LIZ.LJIIIZ(64);
            }
            this.LIZIZ.LLLLLLLLL = this.LIZ.LJIIIZ(77);
            this.LIZIZ.LLLLLLLLLL = this.LIZ.LJIIIZ(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
            this.LIZIZ.F0 = this.LIZ.LJIIIZ(87);
            this.LIZIZ.LLLLLLLZIL = this.LIZ.LJIIIZ(156);
            this.LIZIZ.LLZZZZ = this.LIZ.LJ(157);
            this.LIZIZ.LLLLLLZ = this.LIZ.LJIIIZ(164);
            this.LIZIZ.LLLLLLZZ = this.LIZ.LJIIIZ(165);
            this.LIZIZ.LLLLLZ = this.LIZ.LJIIIZ(166);
            this.LIZIZ.LLLLLZIL = this.LIZ.LJIIIZ(167);
            this.LIZIZ.LLLLLZL = this.LIZ.LJIIIZ(168);
            this.LIZIZ.LLLLZ = this.LIZ.LJIIIZ(169);
            this.LIZIZ.LLLLZI = this.LIZ.LJIIIZ(170);
            this.LIZIZ.LLLLZIL = this.LIZ.LJIIIZ(171);
            this.LIZIZ.LLLLZLL = this.LIZ.LJIIIZ(172);
            this.LIZIZ.LLLLZLLLI = this.LIZ.LJIIIZ(176);
            HashMap<String, Object> mapLJI = this.LJI.LJI();
            if (mapLJI != null) {
                this.LLJI.add(mapLJI.get("power"));
                this.LLJIJIL.add(mapLJI.get("isCharging"));
            }
            ArrayList arrayListLIZLLL = this.LIZ.LIZLLL();
            if (arrayListLIZLLL != null) {
                this.LIZIZ.f0 = arrayListLIZLLL;
            }
            InterfaceC2378251Hwa interfaceC2378251Hwa2 = this.LIZ;
            if (interfaceC2378251Hwa2 != null) {
                this.LIZIZ.v1 = interfaceC2378251Hwa2.LIZJ();
            }
            this.LIZIZ.LLLJL = this.LIZ.LJIIIZ(114);
            long jLIZIZ = this.LIZ.LIZIZ(137);
            if (jLIZIZ > 0) {
                this.LIZIZ.R0 = jLIZIZ;
            }
            long jLIZIZ2 = this.LIZ.LIZIZ(138);
            if (jLIZIZ2 > 0) {
                this.LIZIZ.S0 = jLIZIZ2;
            }
            this.LIZIZ.I1 = this.LIZ.LJIIIZ(94);
            this.LIZIZ.n = this.LIZ.LJIIIZ(158);
            this.LIZIZ.o = this.LIZ.LJIIIZ(159);
            if (this.LIZIZ.p) {
                LJIIJ(this.LIZ.LJ(162), this.LIZIZ.s);
                LJFF();
            }
            this.LIZIZ.q = this.LIZ.LIZIZ(BalanceExecutionNormalLow.ID);
            this.LIZIZ.r = this.LIZ.LIZIZ(161);
            this.LIZIZ.i = this.LIZ.LJIIIZ(163);
            this.LIZIZ.a = this.LIZ.LJ(173);
        }
        int i = this.LJJIJIIJIL;
        if (i > 0) {
            this.LJI.LJJIIZ = i;
        }
        Context context = this.LJJLIIIIJ;
        if (context != null) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "VideoEventLogger", 0);
            this.LIZIZ.LLZZ = sharedPreferences.getString("playersessionid", "");
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("playersessionid", this.LJI.LJIILL);
            editorEdit.apply();
        }
        if (!PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
            this.LIZIZ.LLZLLIL = this.LJI.LJIILL;
        }
        C2378391Hwo c2378391Hwo4 = this.LIZIZ;
        c2378391Hwo4.LLJJJJ = this.LJJLIIIJILLIZJL;
        c2378391Hwo4.LJLLLLLL = this.LJJJJLI;
        c2378391Hwo4.LJZ = this.LJJJJLL;
        c2378391Hwo4.LLFF = this.LJJIJIL;
        c2378391Hwo4.LLFFF = this.LJJIL;
        c2378391Hwo4.LJJIJIL = this.LJIJ;
        C2378241HwZ c2378241HwZ = this.LJI;
        c2378391Hwo4.LJJJJ = c2378241HwZ.LJJIZ;
        c2378391Hwo4.LJJJIL = c2378241HwZ.LJJJ;
        c2378391Hwo4.LJJLIIIJJI = this.LJJIIJZLJL;
        c2378391Hwo4.LJZL = this.LJJIIZ;
        c2378391Hwo4.LJJIZ = this.LJJIJL;
        c2378391Hwo4.LJJJ = this.LJJIJLIJ;
        c2378391Hwo4.LLFII = this.LJJIJIIJI;
        c2378391Hwo4.LLFZ = this.LJIIL;
        c2378391Hwo4.LLILII = this.LJJJIL;
        if (SystemClock.elapsedRealtime() - C434950Guo.LIZIZ >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            C1C7B.LIZ(new RunnableC434940Gun(), false);
        }
        c2378391Hwo4.LLILL = C434950Guo.LIZ;
        C2378391Hwo c2378391Hwo5 = this.LIZIZ;
        c2378391Hwo5.LJJIJIIJI = this.LJJJJJ;
        c2378391Hwo5.LJJIJIIJIL = this.LJJJJL;
        c2378391Hwo5.LLLLILI = this.LJJLIIIJJI;
        c2378391Hwo5.LLLLJ = this.LJJLIIIJJIZ;
        c2378391Hwo5.LLLLLJIL = this.LJJLIIIJL;
        c2378391Hwo5.LLLLLLIL = this.LJJLIIIJLJLI;
        c2378391Hwo5.LLLLLLJ = this.LJJLIIIJLLLLLLLZ;
        c2378391Hwo5.LLLZZ = this.LJJZZI;
        c2378391Hwo5.LLZ = this.LJL;
        c2378391Hwo5.LLLZZIL = this.LJJZZIII;
        c2378391Hwo5.LLZIL = this.LJLI;
        c2378391Hwo5.LLLL = this.LJJLIIJ;
        c2378391Hwo5.LLLLIILL = this.LJIILIIL;
        long j2 = this.LJJIZ;
        if (j2 > 0) {
            c2378391Hwo5.LJLJLJ = j2;
        }
        c2378391Hwo5.LJLJLLL = this.LJJJ;
        c2378391Hwo5.LJLL = this.LJLJLJ;
        C2378261Hwb c2378261Hwb = this.LIZJ;
        if (c2378261Hwb != null) {
            c2378391Hwo5.LLI = c2378261Hwb.LJ;
        }
        c2378391Hwo5.LLIFFJFJJ = this.LJJJJIZL;
        c2378391Hwo5.LLIIIJ = this.LJJJJZI;
        c2378391Hwo5.LL = this.LJJJJZ;
        c2378391Hwo5.LLZILL = this.LJLIIIL;
        c2378391Hwo5.LLZL = this.LJLIIL;
        c2378391Hwo5.LLZLL = this.LJLIL;
        c2378391Hwo5.LLZLI = this.LJLILLLLZI;
        c2378391Hwo5.LLJILLL = this.LJJLIL;
        c2378391Hwo5.L = this.LLJJIJIL;
        C2378391Hwo c2378391Hwo6 = this.LIZIZ;
        c2378391Hwo6.K = this.LLJJIJIIJIL;
        c2378391Hwo6.f5006J = this.LLJJIJI;
        c2378391Hwo6.I = this.LLJJIII;
        c2378391Hwo6.m0 = this.LLII;
        if (C21717719sK.LJI <= 0) {
            Context context2 = this.LJJLIIIIJ;
            Point point = new Point();
            ((WindowManager) context2.getSystemService("window")).getDefaultDisplay().getRealSize(point);
            C21717719sK.LJI = point.x;
        }
        c2378391Hwo6.n0 = C21717719sK.LJI;
        C2378391Hwo c2378391Hwo7 = this.LIZIZ;
        if (C21717719sK.LJII <= 0) {
            Context context3 = this.LJJLIIIIJ;
            Point point2 = new Point();
            ((WindowManager) context3.getSystemService("window")).getDefaultDisplay().getRealSize(point2);
            C21717719sK.LJII = point2.y;
        }
        c2378391Hwo7.o0 = C21717719sK.LJII;
        this.LIZIZ.p0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().densityDpi;
        this.LIZIZ.q0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().xdpi;
        this.LIZIZ.r0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().ydpi;
        if (this.LJLLLLLL.LIZ() > 0.0f) {
            this.LIZIZ.s0 = this.LJLLLLLL.LIZ();
        }
        if (this.LJLLLLLL.LIZ() > 0.0f) {
            this.LIZIZ.t0 = this.LJLLLLLL.LIZ();
        }
        C2378391Hwo c2378391Hwo8 = this.LIZIZ;
        C0IMW c0imw = this.LJLLLLLL;
        c2378391Hwo8.u0 = c0imw.LIZJ;
        c2378391Hwo8.v0 = c0imw.LIZLLL;
        c2378391Hwo8.w0 = c0imw.LIZ;
        c2378391Hwo8.x0 = c0imw.LIZIZ;
        C469170ILg c469170ILg = this.LJZL;
        c2378391Hwo8.y0 = c469170ILg.LIZLLL;
        c2378391Hwo8.z0 = c469170ILg.LIZJ;
        c2378391Hwo8.A0 = this.LJLZ.LIZIZ;
        c2378391Hwo8.B0 = this.LJZ.LIZIZ;
        C0HUG c0hug = this.LJZI;
        c0hug.getClass();
        c2378391Hwo8.C0 = new ArrayList<>(c0hug.LJ);
        C2378391Hwo c2378391Hwo9 = this.LIZIZ;
        c2378391Hwo9.G1 = this.LLFFF;
        c2378391Hwo9.m1 = this.LLJJJ;
        C2378501Hwz c2378501Hwz = this.LL;
        c2378391Hwo9.a1 = c2378501Hwz.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getSrModelDownLoadCostTime:");
        sb2.append(c2378501Hwz.LIZIZ);
        TTVideoEngineLog.i("SRModelDownloadMonitor", StringBuilderCache.release(sb2));
        c2378391Hwo9.b1 = c2378501Hwz.LIZIZ;
        C2378391Hwo c2378391Hwo10 = this.LIZIZ;
        C2378501Hwz c2378501Hwz2 = this.LL;
        c2378501Hwz2.getClass();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getSrModelDownLoadErrorCode:");
        sb3.append(c2378501Hwz2.LIZJ);
        TTVideoEngineLog.i("SRModelDownloadMonitor", StringBuilderCache.release(sb3));
        c2378391Hwo10.c1 = c2378501Hwz2.LIZJ;
        C2378391Hwo c2378391Hwo11 = this.LIZIZ;
        C0IMW c0imw2 = this.LJLLLLLL;
        c2378391Hwo11.d1 = c0imw2.LJFF;
        c2378391Hwo11.e1 = c0imw2.LJI;
        C469170ILg c469170ILg2 = this.LJZL;
        c2378391Hwo11.f1 = c469170ILg2.LIZ;
        c2378391Hwo11.g1 = c469170ILg2.LIZIZ;
        c2378391Hwo11.X1 = LJJIIJZLJL();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < this.LJIILJJIL.size() && i2 < 3; i2++) {
            try {
                map.put(String.format("fetchretry%d", Integer.valueOf(i2)), this.LJIILJJIL.get(i2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.vid18", "ued", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        for (int i3 = 0; i3 < this.LJIILLIIL.size() && i3 < 3; i3++) {
            map.put(String.format("ldns%d", Integer.valueOf(i3)), ((Error) this.LJIILLIIL.get(i3)).toMap());
        }
        for (int i4 = 0; i4 < this.LJIIZILJ.size(); i4++) {
            if (i4 < 2 || i4 == this.LJIIZILJ.size() - 1) {
                map.put(String.format("error%d", Integer.valueOf(i4)), this.LJIIZILJ.get(i4));
            }
        }
        if (!TextUtils.isEmpty(this.LJJIIJ)) {
            map.put("log", this.LJJIIJ);
        }
        if (!TextUtils.isEmpty(this.LIZIZ.a)) {
            map.put("dash_event", this.LIZIZ.a);
        }
        if (!TextUtils.isEmpty(this.LIZIZ.LLLLIIIILLL)) {
            map.put("tr_err_msg", this.LIZIZ.LLLLIIIILLL);
        }
        this.LJJIIJ = "";
        this.LIZIZ.LJJLIIIJJIZ = map;
        this.LJJLIIIJ = map.toString();
        String str = this.LJIJI;
        if (str != null) {
            this.LIZIZ.LJJJJZ = str;
        }
        String str2 = this.LJIJJ;
        if (str2 != null) {
            this.LIZIZ.LJJJJZI = str2;
        }
        String str3 = this.LJIJJLI;
        if (str3 != null) {
            this.LIZIZ.LJJJLIIL = str3;
        }
        String str4 = this.LJIL;
        if (str4 != null) {
            this.LIZIZ.LJJJLL = str4;
        }
        String str5 = this.LJJ;
        if (str5 != null) {
            this.LIZIZ.LJJJLZIJ = str5;
        }
        String str6 = this.LJJI;
        if (str6 != null) {
            this.LIZIZ.LJJJZ = str6;
        }
        String str7 = this.LJJIFFI;
        if (str7 != null) {
            this.LIZIZ.LJJL = str7;
        }
        C2378391Hwo c2378391Hwo12 = this.LIZIZ;
        c2378391Hwo12.LJJLI = this.LJJII;
        Map map2 = this.LJJIJ;
        if (map2 != null) {
            c2378391Hwo12.LJZI = map2;
        }
        if (this.LLIILII != null) {
            c2378391Hwo12.getClass();
        }
        if (this.LLIILZL != null) {
            this.LIZIZ.getClass();
        }
        C2378391Hwo c2378391Hwo13 = this.LIZIZ;
        if (c2378391Hwo13.k0 <= 0) {
            c2378391Hwo13.k0 = -2147483648L;
        }
        if (c2378391Hwo13.j0 <= 0) {
            c2378391Hwo13.j0 = -2147483648L;
        }
        if (c2378391Hwo13.h0 <= 0) {
            c2378391Hwo13.h0 = -2147483648L;
        }
        if (c2378391Hwo13.i0 <= 0) {
            c2378391Hwo13.i0 = -2147483648L;
        }
        c2378391Hwo13.getClass();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        C2378391Hwo c2378391Hwo14 = this.LIZIZ;
        c2378391Hwo14.LLIIZ = this.LJJJJ;
        c2378391Hwo14.LLIL = this.LJI.LJJZZI;
        c2378391Hwo14.LLJI = Integer.MIN_VALUE;
        c2378391Hwo14.LLLLJI = LLL;
        LLL = 0;
        if (c2378391Hwo14.LLJL < c2378391Hwo14.LLJJLIIIJLLLLLLLZ) {
            c2378391Hwo14.LLJL = -2147483648L;
        }
        if (c2378391Hwo14.LLJLLIL < c2378391Hwo14.LLJLL) {
            c2378391Hwo14.LLJLLIL = -2147483648L;
        }
        c2378391Hwo14.LIZ = this.LJJLJLI;
        c2378391Hwo14.LIZIZ = this.LJJLL;
        c2378391Hwo14.LJJ = c2378391Hwo14.LIZLLL;
        c2378391Hwo14.LIZJ = this.LJJZ;
        if (c2378391Hwo14.LJJIIZ <= 0 && c2378391Hwo14.LJJIIJ > 0) {
            c2378391Hwo14.LJJIIZ = System.currentTimeMillis();
        }
        C2378391Hwo c2378391Hwo15 = this.LIZIZ;
        c2378391Hwo15.P = this.LLILLL;
        c2378391Hwo15.Q = this.LLILZ;
        c2378391Hwo15.R = this.LLILZIL;
        c2378391Hwo15.S = this.LLILZLL;
        c2378391Hwo15.T = this.LLIZ;
        c2378391Hwo15.U = this.LLIZLLLIL;
        c2378391Hwo15.V = this.LLJ;
        c2378391Hwo15.W = this.LIZJ.LJFF;
        C2378301Hwf c2378301Hwf = this.LIZLLL;
        if (c2378301Hwf != null) {
            c2378391Hwo15.f5008X = c2378301Hwf.LJI;
        }
        C469480IMl c469480IMl = this.LJIIIZ;
        c469480IMl.getClass();
        c2378391Hwo15.Z = new ArrayList<>(c469480IMl.LIZ);
        C2378291Hwe c2378291Hwe = this.LJ;
        if (c2378291Hwe != null) {
            C2378391Hwo c2378391Hwo16 = this.LIZIZ;
            c2378391Hwo16.f5009Y = c2378291Hwe.LIZJ;
            c2378391Hwo16.g0 = c2378291Hwe.LIZLLL;
        }
        C2378391Hwo c2378391Hwo17 = this.LIZIZ;
        c2378391Hwo17.D0 = this.LJIILL;
        c2378391Hwo17.c0 = this.LLJI;
        c2378391Hwo17.d0 = this.LLJIJIL;
        c2378391Hwo17.e0 = this.LLJILJIL;
        c2378391Hwo17.W0 = this.LLJJJJLIIL;
        c2378391Hwo17.X0 = this.LLJJL;
        c2378391Hwo17.Y0 = this.LLJJLIIIJLLLLLLLZ;
        c2378391Hwo17.Z0 = this.LLJL;
        c2378391Hwo17.n1 = this.LLJJJJJIL;
        C2378281Hwd c2378281Hwd = this.LJFF;
        if (c2378281Hwd.LIZJ) {
            c2378281Hwd.LIZ("exit");
            LJIL(this.LJFF.LIZIZ.LIZ);
        }
        C2378391Hwo c2378391Hwo18 = this.LIZIZ;
        C2378281Hwd c2378281Hwd2 = this.LJFF;
        c2378391Hwo18.a0 = c2378281Hwd2.LJII;
        c2378391Hwo18.b0 = c2378281Hwd2.LJI;
        c2378391Hwo18.r1 = this.LLJLLIL;
        c2378391Hwo18.s1 = this.LLJLLL;
        c2378391Hwo18.u1 = this.LLJZ;
        c2378391Hwo18.w1 = this.LLJLILLLLZIIL;
        c2378391Hwo18.x1 = this.LLJLL;
        LJIIIIZZ();
        LJIIIZ();
        if (TextUtils.isEmpty(this.LIZIZ.LLZLLLL)) {
            LJIIJJI();
        }
        if (this.LJJJLL > 0) {
            this.LIZIZ.LLJJJJJIL = (int) (SystemClock.elapsedRealtime() - this.LJJJLL);
        }
        C2378301Hwf c2378301Hwf2 = this.LIZLLL;
        if (c2378301Hwf2 != null) {
            this.LIZIZ.LLJJL = c2378301Hwf2.LJFF;
        }
        if (C469860INx.LIZ()) {
            this.LIZIZ.LLJZ = System.currentTimeMillis() - System.currentTimeMillis();
        }
        LJIILIIL();
        LJI();
        IVideoModel iVideoModel = this.LJJJLIIL;
        if (iVideoModel != null) {
            C0IP6 videoStyle = iVideoModel.getVideoStyle();
            if (videoStyle != null && videoStyle.LIZ(0) == 1) {
                C2378391Hwo c2378391Hwo19 = this.LIZIZ;
                c2378391Hwo19.T0 = 1;
                c2378391Hwo19.U0 = videoStyle.LIZ(1);
                this.LIZIZ.V0 = videoStyle.LIZ(2);
                this.LIZIZ.l1 = videoStyle.LIZ(3);
            }
        } else {
            C2378511Hx0 c2378511Hx0 = this.LLI;
            if (c2378511Hx0 != null) {
                C2378391Hwo c2378391Hwo20 = this.LIZIZ;
                c2378391Hwo20.T0 = c2378511Hx0.LIZ;
                c2378391Hwo20.U0 = c2378511Hx0.LIZIZ;
                c2378391Hwo20.V0 = c2378511Hx0.LIZJ;
                c2378391Hwo20.l1 = c2378511Hx0.LIZLLL;
            }
        }
        this.LLJZIJLIL.LIZ(this.LJI, this.LIZIZ);
    }

    public final int LJJIIJZLJL() {
        C2378261Hwb c2378261Hwb = this.LIZJ;
        if (c2378261Hwb != null) {
            return c2378261Hwb.LIZLLL.LJ;
        }
        return -1;
    }

    public final String LJJIIZI() {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null) {
            return c2378391Hwo.LLJZIJLIL;
        }
        return null;
    }

    public final void LJJJJL() {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo.LJJIIJ <= 0) {
            c2378391Hwo.LJJII = System.currentTimeMillis();
        }
    }

    public final void LJJJJLI() {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo.LJJIIJ <= 0) {
            c2378391Hwo.LJJIFFI = System.currentTimeMillis();
        }
    }

    public final void LJJJLL() {
        if (this.LJJJLZIJ > 0) {
            this.LJJJLZIJ = -2147483648L;
            C2378391Hwo c2378391Hwo = this.LIZIZ;
            if (c2378391Hwo != null) {
                c2378391Hwo.LLJL = System.currentTimeMillis();
            }
        }
    }

    public final void LJLLILLLL() {
        if (!TTVideoEngine.sBuryDataOptimize && this.LLJJJJJIL.size() <= 20 && this.LLJJJIL <= 0) {
            this.LLJJJIL = System.currentTimeMillis();
        }
    }

    public final void LJLLJ() {
        if (!TTVideoEngine.sBuryDataOptimize && this.LLJJJIL > 0 && !TextUtils.isEmpty(this.LLJJJJ)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LLJJJIL;
            HashMap map = new HashMap(1);
            map.put(this.LLJJJJ, Long.valueOf(jCurrentTimeMillis));
            this.LLJJJJJIL.add(map.toString());
            this.LLJJJIL = -2147483648L;
            this.LLJJJJ = null;
        }
    }

    public final void LJZ() {
        if (this.LIZ != null && !PlayerSettingCenter.getDisableUnnecessaryEvent()) {
            this.LIZ.LIZ(2, LJII());
        }
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.f = TTVideoEngine.getNetworkSpeedFromPredictor();
        }
        this.LIZIZ.g = C0I2A.LIZ();
        this.LIZIZ.h = C0I2A.LIZLLL();
    }

    public final void LIZLLL() {
        Map<String, Long> mapLJFF;
        InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
        if (interfaceC2378251Hwa != null && (mapLJFF = interfaceC2378251Hwa.LJFF()) != null) {
            long jLJJI = TTHelper.LJJI(mapLJFF.get("vps"));
            long jLJJI2 = TTHelper.LJJI(mapLJFF.get("vds"));
            this.LJJJZ += jLJJI;
            this.LJJL += jLJJI2;
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_accumulateVPS accumVPS:");
                sb.append(this.LJJJZ);
                sb.append(", accumVDS:");
                sb.append(this.LJJL);
                sb.append(", vps:");
                sb.append(jLJJI);
                sb.append(", vds:");
                sb.append(jLJJI2);
                TTVideoEngineLog.i("VideoEventLoggerV2", StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJFF() {
        IVideoModel iVideoModel = this.LJJJLIIL;
        if (iVideoModel != null) {
            List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
            if (videoInfoList == null) {
                videoInfoList = Collections.emptyList();
            }
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    HashMap map = new HashMap();
                    map.put("br", Integer.valueOf(videoInfo.getValueInt(3)));
                    map.put("qua", Integer.valueOf(videoInfo.getValueInt(41)));
                    map.put("info_id", Integer.valueOf(videoInfo.getValueInt(42)));
                    map.put("type", Integer.valueOf(videoInfo.getMediatype()));
                    String valueStr = videoInfo.getValueStr(8);
                    if (!TextUtils.isEmpty(valueStr)) {
                        map.put("codec", valueStr);
                    }
                    this.LIZIZ.f5011t.add(map);
                }
            }
        }
    }

    public final Map LJII() {
        HashMap map = new HashMap(7);
        map.put("format_open_input", Long.valueOf(this.LIZIZ.LJII));
        map.put("tran_connect", Long.valueOf(this.LIZIZ.LJJLIIIJLJLI));
        map.put("http_response", Long.valueOf(this.LIZIZ.LJJLIIIJLLLLLLLZ));
        map.put("receive_first_video_frame", Long.valueOf(this.LIZIZ.LJJLL));
        map.put("decode_first_video_frame", Long.valueOf(this.LIZIZ.LJJZZI));
        map.put("render_first_video_frame", Long.valueOf(this.LIZIZ.LJIIJJI));
        map.put("prepared", Long.valueOf(this.LIZIZ.LJJIII));
        return map;
    }

    public final void LJJJJJ() {
        int iLJIIIZ;
        C2378291Hwe c2378291Hwe;
        InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
        if (interfaceC2378251Hwa != null) {
            iLJIIIZ = interfaceC2378251Hwa.LJIIIZ(67);
        } else {
            iLJIIIZ = -1;
        }
        HashMap map = new HashMap(2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put("p", Integer.valueOf(iLJIIIZ));
        map.put("t", Long.valueOf(jCurrentTimeMillis));
        C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), this.LLILZ);
        this.LJZ.LIZLLL = false;
        if (this.LLJILJILJ && TTVideoEngine.sBuryDataOptimizeV2 == 0 && (c2378291Hwe = this.LJ) != null) {
            c2378291Hwe.LIZIZ.LJJIJIL.add(Long.valueOf(jCurrentTimeMillis));
        }
    }

    public final void LJJJJLL() {
        C2378241HwZ c2378241HwZ;
        String str;
        C2378261Hwb c2378261Hwb = this.LIZJ;
        if (c2378261Hwb != null && (c2378241HwZ = c2378261Hwb.LIZ) != null && c2378241HwZ.LIZ != null) {
            HashMap map = new HashMap();
            C2378241HwZ c2378241HwZ2 = c2378261Hwb.LIZ;
            if (c2378241HwZ2.LJJZZI > 0) {
                map.put("cur_url", c2378241HwZ2.LJJLIIIJILLIZJL.LJI);
                map.put("cur_ip", c2378261Hwb.LIZ.LJJLIIIJILLIZJL.LJ);
                str = c2378261Hwb.LIZ.LJJLIIIJILLIZJL.LJI;
            } else {
                map.put("cur_url", c2378241HwZ2.LJIJ);
                map.put("cur_ip", c2378261Hwb.LIZ.LJIJI);
                str = c2378261Hwb.LIZ.LJIJ;
            }
            try {
                map.put("cur_host", Uri.parse(str).getHost());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.vid63", "tribufstcb", "java/lang/Exception", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i("VideoEventOneEvent", O.C("triggerBufferStartCb:", e.toString()));
                }
            }
            c2378261Hwb.LIZ.LIZ.LIZ(0, map);
        }
    }

    public final void LJJJJZI() {
        int iLJIIIZ;
        if (this.LLJILLL != null && this.LLJJI > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.LLJJI;
            HashMap map = new HashMap(5);
            InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
            if (interfaceC2378251Hwa != null) {
                iLJIIIZ = interfaceC2378251Hwa.LJIIIZ(67);
            } else {
                iLJIIIZ = -1;
            }
            map.put("ec", Integer.valueOf(this.LLJILLL.code));
            map.put("p", Integer.valueOf(iLJIIIZ));
            map.put("t", Long.valueOf(jCurrentTimeMillis));
            map.put("c", Long.valueOf(j));
            map.put("st", Integer.valueOf(this.LLJJ));
            C0HKT.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), 3, this.LLJ);
        }
        this.LLJILLL = null;
        this.LLJJI = -2147483648L;
        this.LLJJ = -1;
    }

    public final void LJJJLIIL() {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo == null) {
            return;
        }
        long j = c2378391Hwo.LIZLLL;
        if (j <= 0 && this.LJJZ <= 0) {
            return;
        }
        if (this.LJIIJJI && j > 0 && c2378391Hwo.LJJIIJ <= 0) {
            if (c2378391Hwo.LJJIIZI <= 0) {
                c2378391Hwo.LJJIIZI = System.currentTimeMillis();
            }
        } else {
            c2378391Hwo.LJJIIZ = System.currentTimeMillis();
        }
        this.LJI.LJIILJJIL();
        LLFF();
        C1C7B.LIZ(new ARunnableS382S0100000_46(this, 22), PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
    }

    public final void LJI() {
        HashMap<String, Object> map = this.LLJLIL;
        if (map != null) {
            if (map.containsKey("is_cast_live")) {
                this.LIZIZ.h1 = ((Integer) this.LLJLIL.get("is_cast_live")).intValue();
            }
            if (this.LLJLIL.containsKey("cast_source_app_id")) {
                this.LIZIZ.i1 = ((Integer) this.LLJLIL.get("cast_source_app_id")).intValue();
            }
            if (this.LLJLIL.containsKey("cast_scene_id")) {
                this.LIZIZ.j1 = ((Integer) this.LLJLIL.get("cast_scene_id")).intValue();
            }
            if (this.LLJLIL.containsKey("cast_protocal")) {
                this.LIZIZ.k1 = (String) this.LLJLIL.get("cast_protocal");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get CastInfo, castLive:");
            sb.append(this.LIZIZ.h1);
            sb.append(", sourceAppId:");
            sb.append(this.LIZIZ.i1);
            sb.append(", sceneId:");
            sb.append(this.LIZIZ.j1);
            sb.append(", protocal:");
            sb.append(this.LIZIZ.k1);
            TTVideoEngineLog.d("VideoEventLoggerV2", StringBuilderCache.release(sb));
        }
    }

    public final void LJIIIIZZ() {
        if (TTVideoEngine.sBuryDataOptimize && this.LLIIJI > 0) {
            HashMap map = new HashMap(9);
            C0IQL.LJFF(this.LLIIJI, "mask_enable", map);
            C0IQL.LJFF(this.LLIIJLIL, "mask_thread_enable", map);
            C0IQL.LJFF(this.LLIL, "mask_range_opt", map);
            C0IQL.LJFF(this.LLILII, "mask_enable_mdl", map);
            C0IQL.LJFF(this.LLILIL, "mask_delay_loading", map);
            C0IQL.LJII(this.LLILLIZIL, "mask_file_size", map);
            int i = this.LLIIZ;
            if (i < 0) {
                C0IQL.LJFF(i, "mask_errc", map);
                C0IQL.LJIIJJI("mask_url", this.LLIILII, map);
                C0IQL.LJIIJJI("mask_file_hash", this.LLILL, map);
            }
            this.LIZIZ.LLJJJIL = map;
            return;
        }
        HashMap map2 = new HashMap(11);
        C0IQL.LJII(this.LIZIZ.j0, "mask_open_ts", map2);
        C0IQL.LJII(this.LIZIZ.k0, "mask_opened_ts", map2);
        C0IQL.LJFF(this.LLIIZ, "mask_errc", map2);
        C0IQL.LJFF(this.LLIIJI, "mask_enable", map2);
        C0IQL.LJFF(this.LLIIJLIL, "mask_thread_enable", map2);
        C0IQL.LJIIJJI("mask_url", this.LLIILII, map2);
        C0IQL.LJFF(this.LLIL, "mask_range_opt", map2);
        C0IQL.LJFF(this.LLILII, "mask_enable_mdl", map2);
        C0IQL.LJFF(this.LLILIL, "mask_delay_loading", map2);
        C0IQL.LJIIJJI("mask_file_hash", this.LLILL, map2);
        C0IQL.LJII(this.LLILLIZIL, "mask_file_size", map2);
        this.LIZIZ.LLJJJIL = map2;
    }

    public final void LJIIIZ() {
        if (TTVideoEngine.sBuryDataOptimize && this.LLIIIJ > 0) {
            HashMap map = new HashMap(5);
            C0IQL.LJFF(this.LLIIIJ, "sub_enable", map);
            C0IQL.LJFF(this.LLIIIL, "sub_enable_opt_load", map);
            C0IQL.LJFF(this.LLIIIZ, "sub_thread_enable", map);
            if (!TextUtils.isEmpty(this.LLIILZL)) {
                C0IQL.LJIIJJI("sub_error", this.LLIILZL, map);
                C0IQL.LJIIJJI("sub_req_url", this.LLIIL, map);
            }
            this.LIZIZ.LLJJJ = map;
            return;
        }
        HashMap map2 = new HashMap(9);
        C0IQL.LJFF(this.LLIIIILZ, "sub_langs_c", map2);
        C0IQL.LJII(this.LIZIZ.h0, "sub_req_fin_ts", map2);
        C0IQL.LJII(this.LIZIZ.i0, "sub_load_fin_ts", map2);
        C0IQL.LJFF(this.LLIIII, "sub_switch_c", map2);
        C0IQL.LJIIJJI("sub_error", this.LLIILZL, map2);
        C0IQL.LJIIJJI("sub_req_url", this.LLIIL, map2);
        C0IQL.LJFF(this.LLIIIJ, "sub_enable", map2);
        C0IQL.LJFF(this.LLIIIL, "sub_enable_opt_load", map2);
        C0IQL.LJFF(this.LLIIIZ, "sub_thread_enable", map2);
        this.LIZIZ.LLJJJ = map2;
    }

    public final void LJIIJJI() throws UnsupportedEncodingException {
        String strDecode;
        String strSubstring;
        if (!TextUtils.isEmpty(this.LJIJJ)) {
            strDecode = this.LJIJJ;
        } else if (!TextUtils.isEmpty(this.LJJIII)) {
            strDecode = this.LJJIII;
        } else if (!TextUtils.isEmpty(this.LJIJJLI)) {
            strDecode = this.LJIJJLI;
        } else {
            return;
        }
        try {
            strDecode = URLDecoder.decode(strDecode, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.log.vid18", "par17", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("VideoEventLoggerV2", O.C("exception:", e.toString()));
            }
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.log.vid18", "par17", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("VideoEventLoggerV2", O.C("exception:", e2.toString()));
            }
        }
        int iIndexOf = strDecode.indexOf("&l=");
        if (iIndexOf > 0) {
            int iIndexOf2 = strDecode.indexOf("&", iIndexOf + 1);
            if (iIndexOf2 > 0) {
                strSubstring = strDecode.substring(iIndexOf + 3, iIndexOf2);
            } else {
                strSubstring = strDecode.substring(iIndexOf + 3);
            }
            this.LIZIZ.LLZLLLL = strSubstring;
        }
    }

    public final void LJJJJZ() {
        WeakReference<InterfaceC445700HSz> weakReference;
        this.LJIIJJI = true;
        this.LJIILJJIL = new ArrayList();
        this.LJIILL = new ArrayList<>();
        this.LJIILLIIL = new ArrayList();
        this.LJIIZILJ = new ArrayList();
        this.LJIJ = new ArrayList();
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = null;
        this.LJJ = null;
        this.LJJI = null;
        this.LJJIFFI = null;
        this.LJJII = Integer.MIN_VALUE;
        this.LJJIIJ = "";
        this.LJJIJ = null;
        this.LJJIJIIJIL = Integer.MIN_VALUE;
        this.LJJIJIL = Integer.MIN_VALUE;
        this.LJJJJJ = 0;
        this.LJJJJJL = 0;
        this.LJJJJI = 0;
        this.LJJJJL = 0;
        this.LJJJJIZL = 0L;
        this.LJJJJZI = 0;
        this.LJJJJZ = 0;
        this.LJJJZ = 0L;
        this.LJJL = 0L;
        this.LJJZZI = Integer.MIN_VALUE;
        this.LJLIIIL = Integer.MIN_VALUE;
        this.LJLIIL = Integer.MIN_VALUE;
        this.LJLIL = Integer.MIN_VALUE;
        this.LJLILLLLZI = Integer.MIN_VALUE;
        this.LJL = false;
        this.LJJZZIII = false;
        this.LJJLIIJ = Integer.MIN_VALUE;
        this.LJJIJL = Integer.MIN_VALUE;
        this.LJJIJLIJ = Integer.MIN_VALUE;
        this.LJJIII = null;
        this.LJJJJ = Integer.MIN_VALUE;
        C2378241HwZ c2378241HwZ = this.LJI;
        int i = c2378241HwZ.LJJZZI;
        boolean z = c2378241HwZ.LJJJZ;
        C445690HSy c445690HSy = C2378241HwZ.LJLIL;
        if (c445690HSy != null && (weakReference = c2378241HwZ.LIZJ) != null) {
            ((ReentrantLock) c445690HSy.LIZJ).lock();
            c445690HSy.LIZLLL.remove(weakReference);
            ((ReentrantLock) c445690HSy.LIZJ).unlock();
        }
        C2378241HwZ c2378241HwZ2 = new C2378241HwZ(this.LIZ, this.LJLJJI, this.LJJLIIIIJ);
        this.LJI = c2378241HwZ2;
        c2378241HwZ2.LJJZZI = i;
        c2378241HwZ2.LJJJZ = z;
        if (this.LJIIJ != null) {
            C2378401Hwp c2378401Hwp = new C2378401Hwp(c2378241HwZ2);
            this.LJIIJ = c2378401Hwp;
            c2378401Hwp.LIZIZ = this.LJLJL;
        }
        C2378261Hwb c2378261Hwb = this.LIZJ;
        C2378241HwZ c2378241HwZ3 = this.LJI;
        c2378261Hwb.LIZ = c2378241HwZ3;
        C2378301Hwf c2378301Hwf = this.LIZLLL;
        if (c2378301Hwf != null) {
            c2378301Hwf.LIZ = c2378241HwZ3;
        }
        C2378291Hwe c2378291Hwe = this.LJ;
        if (c2378291Hwe != null) {
            c2378291Hwe.LIZ = c2378241HwZ3;
        }
        this.LJII.LIZ = c2378241HwZ3;
        this.LJFF.LIZ = c2378241HwZ3;
        this.LLILLJJLI = new C2378461Hwv();
        this.LJZI = new C0HUG();
        this.LLFFF = new C440260H8b();
        C2378411Hwq c2378411Hwq = this.LLJZIJLIL;
        if (!((HashMap) c2378411Hwq.LIZ).isEmpty()) {
            c2378411Hwq.LIZ = new HashMap();
        }
        this.LLI = new C2378511Hx0();
    }

    public final void LJ() {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo.LJJLIIIJL <= 0) {
            c2378391Hwo.LLLIIIL = 1;
            c2378391Hwo.LJJLIIIJL = this.LIZ.LIZIZ(7);
        }
        if (this.LIZIZ.LJJLIIIJLJLI <= 0) {
            long jLIZIZ = this.LIZ.LIZIZ(10);
            if (jLIZIZ > this.LJJZ) {
                this.LIZIZ.LJJLIIIJLJLI = jLIZIZ;
            }
        }
        if (this.LIZIZ.LJJLIIJ <= 0) {
            long jLIZIZ2 = this.LIZ.LIZIZ(11);
            if (jLIZIZ2 > this.LJJZ) {
                this.LIZIZ.LJJLIIJ = jLIZIZ2;
            }
        }
        C2378391Hwo c2378391Hwo2 = this.LIZIZ;
        if (c2378391Hwo2.LJJLIL <= 0) {
            c2378391Hwo2.LJJLIL = this.LIZ.LIZIZ(51);
        }
        if (this.LIZIZ.LJJLJ <= 0) {
            long jLIZIZ3 = this.LIZ.LIZIZ(52);
            if (jLIZIZ3 > this.LJJZ) {
                this.LIZIZ.LJJLJ = jLIZIZ3;
            }
        }
        if (this.LIZIZ.LJJLJLI <= 0) {
            long jLIZIZ4 = this.LIZ.LIZIZ(53);
            if (jLIZIZ4 > this.LJJZ) {
                this.LIZIZ.LJJLJLI = jLIZIZ4;
            }
        }
        C2378391Hwo c2378391Hwo3 = this.LIZIZ;
        if (c2378391Hwo3.LJJLL <= 0) {
            c2378391Hwo3.LJJLL = this.LIZ.LIZIZ(12);
        }
        C2378391Hwo c2378391Hwo4 = this.LIZIZ;
        if (c2378391Hwo4.LJJZ <= 0) {
            c2378391Hwo4.LJJZ = this.LIZ.LIZIZ(13);
        }
        C2378391Hwo c2378391Hwo5 = this.LIZIZ;
        if (c2378391Hwo5.LJJZZI <= 0) {
            c2378391Hwo5.LJJZZI = this.LIZ.LIZIZ(14);
        }
        C2378391Hwo c2378391Hwo6 = this.LIZIZ;
        if (c2378391Hwo6.LJJZZIII <= 0) {
            c2378391Hwo6.LJJZZIII = this.LIZ.LIZIZ(15);
        }
        C2378391Hwo c2378391Hwo7 = this.LIZIZ;
        if (c2378391Hwo7.LJLJJI <= 0) {
            c2378391Hwo7.LJLJJI = this.LIZ.LIZIZ(17);
        }
        C2378391Hwo c2378391Hwo8 = this.LIZIZ;
        if (c2378391Hwo8.LJLJJLL <= 0) {
            c2378391Hwo8.LJLJJLL = this.LIZ.LIZIZ(16);
        }
        C2378391Hwo c2378391Hwo9 = this.LIZIZ;
        if (c2378391Hwo9.LJLJJL <= 0) {
            c2378391Hwo9.LJLJJL = this.LIZ.LIZIZ(19);
        }
        C2378391Hwo c2378391Hwo10 = this.LIZIZ;
        if (c2378391Hwo10.LJLJL <= 0) {
            c2378391Hwo10.LJLJL = this.LIZ.LIZIZ(18);
        }
        C2378391Hwo c2378391Hwo11 = this.LIZIZ;
        if (c2378391Hwo11.LLLFZ <= 0) {
            c2378391Hwo11.LLLFZ = this.LIZ.LIZIZ(38);
        }
        C2378391Hwo c2378391Hwo12 = this.LIZIZ;
        if (c2378391Hwo12.LLLI <= 0) {
            c2378391Hwo12.LLLI = this.LIZ.LIZIZ(39);
        }
        C2378391Hwo c2378391Hwo13 = this.LIZIZ;
        if (c2378391Hwo13.LJIIZILJ <= 0) {
            c2378391Hwo13.LJIIZILJ = this.LIZ.LIZIZ(115);
        }
        C2378391Hwo c2378391Hwo14 = this.LIZIZ;
        if (c2378391Hwo14.LJIJ <= 0) {
            c2378391Hwo14.LJIJ = this.LIZ.LIZIZ(116);
        }
        C2378391Hwo c2378391Hwo15 = this.LIZIZ;
        if (c2378391Hwo15.LJIJI <= 0) {
            c2378391Hwo15.LJIJI = this.LIZ.LIZIZ(117);
        }
        C2378391Hwo c2378391Hwo16 = this.LIZIZ;
        if (c2378391Hwo16.LJIJJ <= 0) {
            c2378391Hwo16.LJIJJ = this.LIZ.LIZIZ(118);
        }
        C2378391Hwo c2378391Hwo17 = this.LIZIZ;
        if (c2378391Hwo17.LJIJJLI <= 0) {
            c2378391Hwo17.LJIJJLI = this.LIZ.LIZIZ(119);
        }
        C2378391Hwo c2378391Hwo18 = this.LIZIZ;
        if (c2378391Hwo18.LJIL <= 0) {
            c2378391Hwo18.LJIL = this.LIZ.LIZIZ(120);
        }
    }

    public final void LJZI() {
        long jLongValue;
        Object obj;
        Object obj2;
        Object obj3;
        if (this.LJJLI != 4 || this.LJIIJJI) {
            this.LJJLI = 2;
            this.LJIIJJI = false;
            long jLongValue2 = 0;
            if (this.LJLI == 1) {
                C2378391Hwo c2378391Hwo = this.LIZIZ;
                if (c2378391Hwo.LJJII <= 0) {
                    c2378391Hwo.LJJII = System.currentTimeMillis();
                }
            }
            C2378391Hwo c2378391Hwo2 = this.LIZIZ;
            if (c2378391Hwo2.LJJIIJ <= 0) {
                c2378391Hwo2.LJJIIJ = System.currentTimeMillis();
                C2378261Hwb c2378261Hwb = this.LIZJ;
                if (c2378261Hwb != null) {
                    c2378261Hwb.LJI = System.currentTimeMillis();
                }
                C2378291Hwe c2378291Hwe = this.LJ;
                if (c2378291Hwe != null) {
                    c2378291Hwe.LJFF = System.currentTimeMillis();
                }
                C2378281Hwd c2378281Hwd = this.LJFF;
                if (c2378281Hwd != null) {
                    c2378281Hwd.LJ = System.currentTimeMillis();
                }
                C2378241HwZ c2378241HwZ = this.LJI;
                InterfaceC2378251Hwa interfaceC2378251Hwa = c2378241HwZ.LIZ;
                if (interfaceC2378251Hwa != null) {
                    c2378241HwZ.LJJIJ = interfaceC2378251Hwa.LJ(0);
                    c2378241HwZ.LJJIJIIJI = c2378241HwZ.LIZ.LJ(146);
                    if (c2378241HwZ.LJJIJL < 0) {
                        c2378241HwZ.LJJIJL = c2378241HwZ.LIZ.LJIIIZ(49);
                    }
                }
                Map map = c2378241HwZ.LJJJJL;
                if (map != null) {
                    Map map2 = (Map) ((HashMap) map).get("size");
                    if (map2 != null && (obj3 = map2.get(c2378241HwZ.LJJJ)) != null) {
                        jLongValue = ((Number) obj3).longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Map map3 = (Map) ((HashMap) c2378241HwZ.LJJJJL).get("audio_size");
                    if (map3 != null && map3.size() > 0 && c2378241HwZ.LJJLI != -1 && (obj2 = map3.get(Integer.valueOf(c2378241HwZ.LJJLI))) != null) {
                        jLongValue2 = ((Number) obj2).longValue();
                    }
                    c2378241HwZ.LJJIIZI = jLongValue + jLongValue2;
                    Map map4 = (Map) ((HashMap) c2378241HwZ.LJJJJL).get("vtype");
                    if (map4 != null && (obj = map4.get(c2378241HwZ.LJJJ)) != null) {
                        c2378241HwZ.LJJIJLIJ = (String) obj;
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("showedOneFrame vtype:");
                            sb.append(c2378241HwZ.LJJIJLIJ);
                            sb.append(", currentResolution:");
                            sb.append(c2378241HwZ.LJJJ);
                            TTVideoEngineLog.i("VideoEventBase", StringBuilderCache.release(sb));
                        }
                    }
                }
                InterfaceC2378251Hwa interfaceC2378251Hwa2 = this.LIZ;
                if (interfaceC2378251Hwa2 != null) {
                    this.LIZIZ.b = interfaceC2378251Hwa2.LJIIIZ(63);
                    this.LIZIZ.c = this.LIZ.LJIIIZ(64);
                }
                if (this.LJIIL == 1 && this.LIZ.LJIIIZ(97) == 0) {
                    this.LJIIL = -1;
                }
            }
            LJIIL(-2001, true);
        }
    }

    public final void LJIILIIL() {
        TreeMap treeMap = new TreeMap();
        treeMap.putAll(LLLF);
        treeMap.putAll(this.LLIFFJFJJ);
        int i = this.LJI.LJJIII;
        if (i != 0) {
            treeMap.put("v_hw", Integer.valueOf(i));
        }
        int i2 = this.LJI.LJJIIJZLJL;
        if (i2 != 0) {
            treeMap.put("a_hw", Integer.valueOf(i2));
        }
        int i3 = this.LJIIL;
        if (i3 > 0) {
            treeMap.put("async_init", Integer.valueOf(i3));
        }
        int i4 = this.LJIILIIL;
        if (i4 > 0) {
            treeMap.put("codec_pool", Integer.valueOf(i4));
        }
        if (this.LJI.LJJIJ.equals("bytevc1")) {
            treeMap.put("bytevc1", 1);
        } else if (this.LJI.LJJIJ.equals("bytevc2")) {
            treeMap.put("bytevc2", 1);
        }
        int i5 = this.LJJLJ;
        if (i5 > 0) {
            treeMap.put("network_timeout", Integer.valueOf(i5));
        }
        int i6 = this.LJJLIL;
        if (i6 > 0) {
            treeMap.put("buffer_timeout", Integer.valueOf(i6));
        }
        int i7 = this.LLILLJJLI.LIZ;
        if (i7 > 0) {
            treeMap.put("buffer_directly", Integer.valueOf(i7));
        }
        int i8 = this.LLILLJJLI.LIZIZ;
        if (i8 > 0) {
            treeMap.put("first_buf_end_ms", Integer.valueOf(i8));
        }
        int i9 = this.LIZIZ.LLLLII;
        if (i9 > 0) {
            treeMap.put("oes_texture", Integer.valueOf(i9));
        }
        int i10 = this.LJLIIIL;
        if (i10 > 0) {
            treeMap.put("sr", Integer.valueOf(i10));
        }
        int i11 = this.LJLIIL;
        if (i11 > 0) {
            treeMap.put("sharpen", Integer.valueOf(i11));
        }
        C2378461Hwv c2378461Hwv = this.LLILLJJLI;
        if (c2378461Hwv.LIZJ > 0) {
            int i12 = c2378461Hwv.LIZLLL;
            if (i12 == 0) {
                treeMap.put("volume_balance", 1);
            } else if (i12 == 1) {
                treeMap.put("volume_balancev2", 1);
            } else if (i12 == 4) {
                treeMap.put("volume_balance_tob", 1);
            }
        }
        int i13 = this.LJJJJ;
        if (i13 > 0) {
            treeMap.put("bash", Integer.valueOf(i13));
        }
        int i14 = this.LJI.LJJLIL;
        if (i14 > 0) {
            treeMap.put("abr", Integer.valueOf(i14));
        }
        int i15 = this.LJI.LJJLJ;
        if (i15 > 0) {
            treeMap.put("sc_abr", Integer.valueOf(i15));
        }
        int i16 = this.LLILLJJLI.LJ;
        if (i16 > 0) {
            treeMap.put("engine_looper", Integer.valueOf(i16));
        }
        int i17 = this.LLILLJJLI.LJFF;
        if (i17 > 0) {
            treeMap.put("auto_range", Integer.valueOf(i17));
        }
        int i18 = this.LLILLJJLI.LJI;
        if (i18 > 0) {
            treeMap.put("hw_drop", Integer.valueOf(i18));
        }
        int i19 = this.LLILLJJLI.LJII;
        if (i19 > 0) {
            treeMap.put("enable_https", Integer.valueOf(i19));
        }
        int i20 = this.LIZIZ.LLL;
        if (i20 > 0) {
            treeMap.put("enable_hijack", Integer.valueOf(i20));
        }
        int i21 = this.LIZIZ.LLLF;
        if (i21 > 0) {
            treeMap.put("hijack_retry", Integer.valueOf(i21));
        }
        int i22 = this.LLILLJJLI.LJIIIIZZ;
        if (i22 > 0) {
            treeMap.put("fallback_api", Integer.valueOf(i22));
        }
        int i23 = this.LLILLJJLI.LJIIIZ;
        if (i23 > 0) {
            treeMap.put("async_pos", Integer.valueOf(i23));
        }
        this.LJI.getClass();
        int i24 = this.LJI.LJJZZI;
        if (i24 > 0) {
            treeMap.put("mdl_type", Integer.valueOf(i24));
        }
        int i25 = this.LLILLJJLI.LJIIJ;
        if (i25 > 0) {
            treeMap.put("enable_loadcontrol", Integer.valueOf(i25));
        }
        int i26 = this.LLILLJJLI.LJIIJJI;
        if (i26 == 5) {
            if (this.LJI.LJJIII == 0) {
                treeMap.put("render_type", 5);
            } else {
                treeMap.put("render_type", 3);
            }
        } else if (i26 >= 0) {
            treeMap.put("render_type", Integer.valueOf(i26));
        }
        treeMap.put("image_scale", Integer.valueOf(this.LLILLJJLI.LJIIL));
        int i27 = this.LJJLIIJ;
        if (i27 >= 0) {
            treeMap.put("mc_render", Integer.valueOf(i27));
        }
        int i28 = this.LLILLJJLI.LJIILIIL;
        if (i28 >= 0) {
            treeMap.put("audio_render_type", Integer.valueOf(i28));
        }
        int i29 = this.LLILLJJLI.LJIILJJIL;
        if (i29 > 0) {
            treeMap.put("skip_find_stream", Integer.valueOf(i29));
        }
        int i30 = this.LLILLJJLI.LJIILL;
        if (i30 > 0) {
            treeMap.put("async_prepare", Integer.valueOf(i30));
        }
        int i31 = this.LLILLJJLI.LJIILLIIL;
        if (i31 > 0) {
            treeMap.put("frc_level", Integer.valueOf(i31));
        }
        int i32 = this.LLILLJJLI.LJIIZILJ;
        if (i32 > 0) {
            treeMap.put("lazy_seek", Integer.valueOf(i32));
        }
        int i33 = this.LLILLJJLI.LJIJ;
        if (i33 > 0) {
            treeMap.put("keep_formater_alive", Integer.valueOf(i33));
        }
        int i34 = this.LIZIZ.LLJJIII;
        if (i34 > 0) {
            treeMap.put("dis_short_seek", Integer.valueOf(i34));
        }
        int i35 = this.LIZIZ.LLJJI;
        if (i35 > 0) {
            treeMap.put("pref_near_sample", Integer.valueOf(i35));
        }
        int i36 = this.LLIIIZ;
        if (i36 > 0) {
            treeMap.put("sub_thread_enable", Integer.valueOf(i36));
        }
        int i37 = this.LLIIJLIL;
        if (i37 > 0) {
            treeMap.put("mask_thread_enable", Integer.valueOf(i37));
        }
        if ((this.LLILLJJLI.LJIJI & 1) == 1) {
            treeMap.put("hdr_pq", 1);
        }
        if ((this.LLILLJJLI.LJIJI & 2) == 2) {
            treeMap.put("hdr_hlg", 1);
        }
        if (this.LLILLJJLI.LJIJJ > 0) {
            treeMap.put("abr_startup", 1);
        }
        int i38 = this.LLILLJJLI.LJJIII;
        if (i38 > 0) {
            treeMap.put("gear_strategy", Integer.valueOf(i38));
        }
        int i39 = this.LLILLJJLI.LJJIIJ;
        if (i39 > 0) {
            treeMap.put("sr_strategy", Integer.valueOf(i39));
        }
        if (this.LLILLJJLI.LJIJJLI > 0) {
            treeMap.put("thread_priority", 1);
        }
        if (this.LLILLJJLI.LJIL > 0) {
            treeMap.put("smooth_clock", 1);
        }
        if (this.LLILLJJLI.LJJ > 0) {
            treeMap.put("disable_split_voice", 1);
        }
        if (this.LJI.LJJIII == 0 && this.LLILLJJLI.LJJI > 0) {
            treeMap.put("yv12", 1);
        }
        if (this.LIZIZ.c == 28) {
            treeMap.put("heaacv2", 1);
        }
        if (this.LLILLJJLI.LJJIFFI > 0) {
            treeMap.put("strategy_center", 1);
        } else {
            treeMap.put("strategy_center", 0);
        }
        int i40 = this.LLILLJJLI.LJJII;
        if (i40 >= 0) {
            treeMap.put("drop_limit", Integer.valueOf(i40));
        }
        int i41 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        int iLJJJJ = dataLoaderHelper.LJJJJ(8);
        if (iLJJJJ > 0) {
            treeMap.put("mdl_socket_reuse", Integer.valueOf(iLJJJJ));
        }
        int iLJJJJ2 = dataLoaderHelper.LJJJJ(1001);
        if (iLJJJJ2 > 0) {
            treeMap.put("mdl_preconn", Integer.valueOf(iLJJJJ2));
        }
        if (dataLoaderHelper.LJJJJ(7) > 0) {
            treeMap.put("mdl_externdns", 1);
            if (TextUtils.equals(this.LJI.LJIJJ, "httpDNS_own") || TextUtils.equals(this.LJI.LJIJJ, "httpDNS_google") || TextUtils.equals(this.LJI.LJIJJ, "customDNSInnerByteDanceHTTPDNS")) {
                treeMap.put("mdl_httpdns", 1);
            }
        }
        int iLJJJJ3 = dataLoaderHelper.LJJJJ(114);
        if (iLJJJJ3 > 0) {
            treeMap.put("mdl_predns", Integer.valueOf(iLJJJJ3));
        }
        int iLJJJJ4 = dataLoaderHelper.LJJJJ(105);
        if (iLJJJJ4 > 0) {
            treeMap.put("mdl_dns_refresh", Integer.valueOf(iLJJJJ4));
        }
        int iLJJJJ5 = dataLoaderHelper.LJJJJ(103);
        if (iLJJJJ5 > 0) {
            treeMap.put("mdl_dns_parallel", Integer.valueOf(iLJJJJ5));
        }
        int iLJJJJ6 = dataLoaderHelper.LJJJJ(115);
        if (iLJJJJ6 > 0) {
            treeMap.put("mdl_backip", Integer.valueOf(iLJJJJ6));
        }
        int iLJJJJ7 = dataLoaderHelper.LJJJJ(101);
        if (iLJJJJ7 > 0) {
            treeMap.put("mdl_session_reuse", Integer.valueOf(iLJJJJ7));
        }
        int iLJJJJ8 = dataLoaderHelper.LJJJJ(100);
        if (iLJJJJ8 == 3) {
            treeMap.put("mdl_tls_ver", Integer.valueOf(iLJJJJ8));
        }
        long jLJJJJIZL = dataLoaderHelper.LJJJJIZL(1152);
        String strLJJJJL = dataLoaderHelper.LJJJJL(9010);
        if (jLJJJJIZL > 0 && !TextUtils.isEmpty(strLJJJJL)) {
            treeMap.put("mdl_socket_monitor", 1);
        }
        this.LIZIZ.H = treeMap;
    }

    public final void LJJIII(boolean z) {
        this.LLFZ = z;
    }

    public final void LJJLIIIJJIZ(int i) {
        this.LJJIL = i;
    }

    public final void LJLIL(boolean z) {
        this.LJJIIZI = z;
    }

    public final void LJLILLLLZI(String str) {
        this.LLIILII = str;
    }

    public final void LJLJI(int i) {
        this.LJJLIIJ = i;
    }

    public final void LJLJJLL(String str) {
        this.LJJIII = str;
    }

    public final void LJLLLLLL(int i) {
        this.LLJJLIIIJLLLLLLLZ = i;
    }

    public final void LLIFFJFJJ(int i) {
        this.LJIILIIL = i;
    }

    public final void LJJJZ(int i) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.LLL = i;
        }
    }

    public final void LJJLIIIJLJLI(String str) {
        this.LJI.LJJJJIZL = str;
    }

    public final void LJJLIIIJLLLLLLLZ(int i) {
        this.LJI.LJJJJI = i;
    }

    public final void LJJLIL(String str) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.LLILLIZIL = str;
        }
    }

    public final void LJJLL(int i) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.LLLF = i;
        }
    }

    public final void LJJZZIII(int i) {
        this.LJI.LJJLIL = i;
    }

    public final void LJL(int i) {
        this.LJI.LJJLJ = i;
    }

    public final void LJLI(int i) {
        this.LJI.LJJLJLI = i;
    }

    public final void LJLJL(Map<String, Object> map) {
        this.LIZIZ.f5007O = map;
    }

    public final void LJLJLLL(int i) {
        this.LJI.LJJLIIJ = i;
    }

    public final void LJJLI(String str) {
        C2378241HwZ c2378241HwZ = this.LJI;
        if (TextUtils.isEmpty(c2378241HwZ.LJJJLIIL)) {
            c2378241HwZ.LJJJLIIL = str;
        }
        c2378241HwZ.LJJJLL = str;
    }

    public final void LJLLL(String str) {
        if (!TextUtils.isEmpty(str) && this.LLJJJJ == null) {
            this.LLJJJJ = str;
        }
    }

    public final void LLF(String str) {
        C2378241HwZ c2378241HwZ = this.LJI;
        c2378241HwZ.LJIILL = str;
        c2378241HwZ.LJJJJJL = str;
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        c2378391Hwo.LLJZIJLIL = str;
        c2378391Hwo.LLZLLIL = str;
    }

    public final void LJIJI(Map<String, Object> map) {
        C440260H8b c440260H8b = this.LLFFF;
        c440260H8b.getClass();
        if (!((HashMap) map).isEmpty()) {
            c440260H8b.LIZ.putAll(map);
        }
    }

    public final void LJJI(C470230IPi c470230IPi) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        c2378391Hwo.D1 = c470230IPi;
        c2378391Hwo.B1 = c470230IPi.LIZ;
        c2378391Hwo.y1 = c470230IPi.LIZIZ;
        c2378391Hwo.z1 = c470230IPi.LIZJ;
        c2378391Hwo.A1 = c470230IPi.LIZLLL;
        c2378391Hwo.C1 = c470230IPi.LJ;
        LJIIL(-2009, true);
    }

    public final void LJJIJIIJI(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJJIIJ);
            sb.append(str);
            this.LJJIIJ = StringBuilderCache.release(sb);
        }
    }

    public final void LJJL(String str) {
        if (this.LJI != null && str != null && !str.isEmpty()) {
            this.LJI.LJIJ = str;
        }
    }

    public final void LJJLIIIJ(long j) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.LLJJIJIIJIL = j;
            if (this.LJIIJJI && c2378391Hwo.LLLIIIL == 0) {
                LJIIL(-1005, true);
            }
        }
    }

    public final void LJJLJLI(int i) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null && i != -1) {
            if (c2378391Hwo.LLLFF == Integer.MIN_VALUE) {
                c2378391Hwo.LLLFF = i;
            } else {
                c2378391Hwo.LLLFFI = i;
            }
        }
    }

    public final void LJLLI(String str) {
        if (TextUtils.isEmpty(this.LJJJ)) {
            this.LJJJ = str;
        }
        if (this.LJJIZ <= 0) {
            this.LJJIZ = System.currentTimeMillis();
        }
    }

    public final void LJLZ(long j) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo.LJJIIJ > 0 && c2378391Hwo.LJJIIJZLJL <= 0) {
            c2378391Hwo.LJJIIJZLJL = j;
        }
    }

    public final void LJIL(int i) {
        HashMap map = new HashMap(2);
        map.put("type", Integer.valueOf(i));
        map.put("t", Long.valueOf(System.currentTimeMillis()));
        InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
        if (interfaceC2378251Hwa != null) {
            interfaceC2378251Hwa.LIZ(6, map);
        }
    }

    public final void LJJIIJ(IVideoModel iVideoModel) {
        if (iVideoModel != null) {
            LLFZ(iVideoModel);
            C2378391Hwo c2378391Hwo = this.LIZIZ;
            if (c2378391Hwo.LJJIIJ <= 0) {
                c2378391Hwo.LJJI = System.currentTimeMillis();
            }
            int i = this.LIZIZ.LLLIIIL;
            if (i == 1) {
                LJIIL(-1005, true);
            } else {
                if (i != 0) {
                    return;
                }
                LJIIL(-1004, true);
            }
        }
    }

    public final String LJJIIZ(int i) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.log.vid18", "gstropt2", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
        }
        if (i != 47) {
            if (i == 86) {
                return this.LJI.LJIILL;
            }
            return "";
        }
        return this.LJI.LJJII;
    }

    public final void LJJIJ(Error error) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null && c2378391Hwo.LJJJJJL == Integer.MIN_VALUE && c2378391Hwo.LJJJJJ == Integer.MIN_VALUE && c2378391Hwo.LJJJJL == Integer.MIN_VALUE) {
            c2378391Hwo.LJJJJJ = error.getType();
            C2378391Hwo c2378391Hwo2 = this.LIZIZ;
            c2378391Hwo2.LJJJJJL = error.code;
            c2378391Hwo2.LJJJJL = error.internalCode;
        }
    }

    public final void LJJJJ(long j) {
        C2378261Hwb c2378261Hwb = this.LIZJ;
        if (c2378261Hwb != null) {
            c2378261Hwb.LJII = 1;
        }
        C2378291Hwe c2378291Hwe = this.LJ;
        if (c2378291Hwe != null) {
            c2378291Hwe.LJIIIZ = 1;
        }
        C2378281Hwd c2378281Hwd = this.LJFF;
        if (c2378281Hwd != null) {
            c2378281Hwd.LJFF = 1;
        }
        HashMap map = new HashMap(3);
        map.put("pts", GeckoXAdapter.INVALID_BUCKET_ID);
        map.put("type", "non");
        map.put("diff", Long.toString(j));
        C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), this.LLJILJIL);
    }

    public final void LJJLIIIJL(int i) {
        int i2;
        if (i != 1 && ((i == 0 || !this.LJI.LJJII.equals("dir_url")) && (i2 = this.LJI.LJJZZI) != 1 && i2 != 2)) {
            this.LIZIZ.LLLIIIL = 0;
        } else {
            this.LIZIZ.LLLIIIL = 1;
        }
    }

    public final void LJLLLL(float f) {
        HashMap map = new HashMap(2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put("distc", Float.valueOf(f));
        map.put("t", Long.valueOf(jCurrentTimeMillis));
        this.LLJJJJLIIL.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
    }

    public final void LLFZ(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return;
        }
        this.LJI.LJIIJJI(iVideoModel);
        this.LJJJLIIL = iVideoModel;
        C440260H8b c440260H8b = this.LLFFF;
        c440260H8b.getClass();
        String videoRefStr = iVideoModel.getVideoRefStr(245);
        if (!TextUtils.isEmpty(videoRefStr)) {
            try {
                c440260H8b.LIZ.putAll(C440260H8b.LIZJ(new JSONObject(videoRefStr)));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.por.lab2", "ubvimod", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZ(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AVNoRenderEnd, type: ");
            sb.append(i);
            TTVideoEngineLog.d("VideoEventLoggerV2", StringBuilderCache.release(sb));
        }
        C2378281Hwd c2378281Hwd = this.LJFF;
        if (!c2378281Hwd.LIZJ) {
            TTVideoEngineLog.i("VideoEventLoggerV2", "AVNoRenderEnd, not started before, abort");
            return;
        }
        if (c2378281Hwd.LIZIZ.LIZ == i) {
            c2378281Hwd.LIZ("wait");
            LJIL(i);
            if (i == 0) {
                LJIIL(-2007, false);
                return;
            } else {
                if (i != 1) {
                    return;
                }
                LJIIL(-2008, false);
                return;
            }
        }
        TTVideoEngineLog.i("VideoEventLoggerV2", "AVNoRenderEnd, type does not match, abort");
    }

    public final void LJIILL(long j) {
        final C2378481Hwx c2378481Hwx = this.LJII;
        if (c2378481Hwx.LIZIZ != null) {
            final C2378471Hww c2378471HwwRemove = null;
            while (true) {
                if (!c2378481Hwx.LIZIZ.isEmpty()) {
                    c2378471HwwRemove = c2378481Hwx.LIZIZ.remove(0);
                    if (c2378471HwwRemove != null && c2378471HwwRemove.LJFF == j) {
                        break;
                    }
                } else if (c2378471HwwRemove == null) {
                    return;
                }
            }
            TTVideoEngineLog.d("VideoEventAbrEvent", "abrSwitchEnd");
            c2378471HwwRemove.LJIIJJI = (int) c2378481Hwx.LIZ.LIZ.LIZIZ(106);
            c2378471HwwRemove.LJIIJ = c2378481Hwx.LIZ.LIZ.LIZIZ(107);
            c2378471HwwRemove.LIZIZ = System.currentTimeMillis() - c2378471HwwRemove.LIZ;
            c2378481Hwx.LIZ.LJIILJJIL();
            final C2378241HwZ c2378241HwZ = c2378481Hwx.LIZ;
            C1C7B.LIZ(new Runnable(c2378481Hwx, c2378241HwZ, c2378471HwwRemove) { // from class: X.1Hws
                public CallbackRunnable _d_p;
                public final C2378481Hwx a;
                public final TransmitHandler b;
                public final C2378241HwZ c;
                public final C2378471Hww d;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    final boolean z;
                    Object map;
                    final JSONObject jSONObject;
                    if (this.a == null) {
                        return;
                    }
                    C2378241HwZ c2378241HwZ2 = this.c;
                    if (c2378241HwZ2 != null && c2378241HwZ2.LJJZZIII) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C2378471Hww c2378471Hww = this.d;
                    if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                        map = new JSONObject();
                    } else {
                        map = new HashMap();
                    }
                    if (c2378241HwZ2 != null) {
                        C0IQL.LJIIIZ(map, "player_sessionid", c2378241HwZ2.LJIILL);
                        C0IQL.LJIIIZ(map, "v", c2378241HwZ2.LJJI);
                        C0IQL.LJIIIZ(map, "pc", c2378241HwZ2.LJFF);
                        C0IQL.LJIIIZ(map, "sv", c2378241HwZ2.LJI);
                        C0IQL.LJIIIZ(map, "sdk_version", c2378241HwZ2.LJIIIIZZ);
                        C0IQL.LJIIIZ(map, "vtype", c2378241HwZ2.LJJIJLIJ);
                    }
                    C0IQL.LJIIIZ(map, "abrv", c2378471Hww.LIZLLL);
                    C0IQL.LJI(c2378471Hww.LIZIZ, map, "cost_time");
                    C0IQL.LJI(c2378471Hww.LIZ, map, "pr_time");
                    C0IQL.LJIIIZ(map, "end_type", c2378471Hww.LIZJ);
                    C0IQL.LJI(c2378471Hww.LJ, map, "old_br");
                    C0IQL.LJI(c2378471Hww.LJFF, map, "new_br");
                    C0IQL.LJI(c2378471Hww.LJI, map, "max_buf");
                    C0IQL.LJI(c2378471Hww.LJII, map, "abuf");
                    C0IQL.LJI(c2378471Hww.LJIIIIZZ, map, "vbuf");
                    C0IQL.LJIIIIZZ(map, "netspeed", c2378471Hww.LJIIIZ);
                    C0IQL.LJI(c2378471Hww.LJIIJ, map, "delaytime");
                    C0IQL.LJ(c2378471Hww.LJIIJJI, map, "tonew");
                    C0IQL.LJ(c2378471Hww.LJIIL, map, MiPushCommandMessage.KEY_REASON);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AbrSwitch:");
                        sb.append(map.toString());
                        TTVideoEngineLog.d("VideoEventAbrEvent", StringBuilderCache.release(sb));
                    }
                    if (PlayerSettingCenter.getJsonHashmapSimplify()) {
                        jSONObject = (JSONObject) map;
                    } else {
                        jSONObject = new JSONObject((Map) map);
                    }
                    TransmitHandler transmitHandler = this.b;
                    if (transmitHandler != null && transmitHandler.getLooper() != null) {
                        this.b.post(new Runnable() { // from class: X.1A9N
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoEventManager.instance.addEventV2(z, jSONObject, "videoplayer_abrswitch");
                            }
                        });
                    } else {
                        VideoEventManager.instance.addEventV2(z, jSONObject, "videoplayer_abrswitch");
                    }
                }

                {
                    this.a = c2378481Hwx;
                    this.c = c2378241HwZ;
                    this.d = c2378471HwwRemove;
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "VideoEventAbrEvent$AsyncGetLogDataRunnable_<init>_rHandler");
                    this.b = transmitHandler;
                }
            }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
        }
    }

    public final C2378491Hwy LJIJJLI(int i) {
        long j;
        C2378491Hwy c2378491Hwy = null;
        if (PlayerSettingCenter.getDisableUnnecessaryEvent()) {
            return null;
        }
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (i == 0) {
            c2378491Hwy = new C2378491Hwy();
            if (c2378391Hwo != null) {
                long j2 = c2378391Hwo.LJJLIIJ;
                long j3 = 0;
                if (j2 > 0) {
                    j = j2 - c2378391Hwo.LJJIFFI;
                } else {
                    j = 0;
                }
                long j4 = c2378391Hwo.LJJLL;
                long j5 = c2378391Hwo.LJJIFFI;
                c2378491Hwy.LIZIZ = j4 - j5;
                c2378491Hwy.LIZJ = c2378391Hwo.LJJZZI - j5;
                c2378491Hwy.LIZLLL = c2378391Hwo.LJJIIJ - j5;
                c2378491Hwy.LJFF = c2378391Hwo.LLLZLZ - j5;
                long j6 = c2378391Hwo.LLLLIL;
                if (j6 > 0) {
                    j3 = j6 - j5;
                }
                c2378491Hwy.LJ = j3;
                c2378491Hwy.LIZ.putLong("ffr_read_head_duration", j);
                c2378491Hwy.LIZ.putLong("ffr_read_first_data_duration", c2378491Hwy.LIZIZ);
                c2378491Hwy.LIZ.putLong("ffr_decode_duration", c2378491Hwy.LIZJ);
                c2378491Hwy.LIZ.putLong("ffr_render_duration", c2378491Hwy.LIZLLL);
                c2378491Hwy.LIZ.putLong("ffr_playback_buffering_duration", c2378491Hwy.LJ);
                c2378491Hwy.LIZ.putLong("ffr_prender_duration", c2378491Hwy.LJFF);
            }
        }
        return c2378491Hwy;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(int r9) {
        /*
            r8 = this;
            long r1 = java.lang.System.currentTimeMillis()
            r0 = 5
            r7 = 0
            if (r9 == r0) goto L25
            int r3 = r8.LJJLI
            r0 = 4
            java.lang.String r5 = "wait"
            if (r3 != r0) goto L64
            X.1Hwf r0 = r8.LIZLLL
            if (r0 == 0) goto L16
            r0.LIZ(r7, r5)
        L16:
            r4 = 0
        L17:
            int r3 = r8.LJJLI
            r0 = 3
            if (r3 != r0) goto L5c
            X.1Hwb r0 = r8.LIZJ
            r0.LIZIZ(r5)
            X.1Hwo r0 = r8.LIZIZ
            r0.LLJLILLLLZIIL = r1
        L25:
            boolean r0 = r8.LLJILJILJ
            if (r0 == 0) goto L40
            X.1Hwa r3 = r8.LIZ
            if (r3 == 0) goto L59
            r0 = 67
            int r0 = r3.LJIIIZ(r0)
            long r5 = (long) r0
        L34:
            X.1Hwe r4 = r8.LJ
            if (r4 == 0) goto L3e
            int r3 = (int) r5
            java.lang.String r0 = "finish"
            r4.LIZ(r3, r0)
        L3e:
            r8.LLJILJILJ = r7
        L40:
            boolean r0 = r8.LJIIJJI
            if (r0 == 0) goto L54
            X.1Hwo r7 = r8.LIZIZ
            long r5 = r7.LJJIIJ
            r3 = 0
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L54
            r7.LJJIIZI = r1
        L50:
            r8.LJIILJJIL(r9)
            return
        L54:
            X.1Hwo r0 = r8.LIZIZ
            r0.LJJIIZ = r1
            goto L50
        L59:
            r5 = -1
            goto L34
        L5c:
            if (r4 == 0) goto L25
            X.1HwZ r0 = r8.LJI
            r0.LJIILJJIL()
            goto L25
        L64:
            r4 = 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2378381Hwn.LJJIJIL(int):void");
    }

    public final void LJJIL(int i) {
        InterfaceC2378251Hwa interfaceC2378251Hwa;
        TTVideoEngineLog.i("VideoEventLoggerV2", "movie may stall");
        C2378261Hwb c2378261Hwb = this.LIZJ;
        c2378261Hwb.LIZLLL.LIZLLL = System.currentTimeMillis();
        c2378261Hwb.LIZLLL.LJ = i;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("movie stall type:");
            sb.append(i);
            TTVideoEngineLog.d("VideoEventOneEvent", StringBuilderCache.release(sb));
        }
        C2378241HwZ c2378241HwZ = c2378261Hwb.LIZ;
        if (c2378241HwZ != null) {
            c2378241HwZ.LJIIL();
        }
        C2378241HwZ c2378241HwZ2 = c2378261Hwb.LIZ;
        if (c2378241HwZ2 != null && (interfaceC2378251Hwa = c2378241HwZ2.LIZ) != null) {
            c2378261Hwb.LIZLLL.LJJII = interfaceC2378251Hwa.LIZIZ(144);
            c2378261Hwb.LIZLLL.LJJIII = c2378261Hwb.LIZ.LIZ.LIZIZ(149);
            c2378261Hwb.LIZLLL.LJJIIJ = c2378261Hwb.LIZ.LIZ.LIZIZ(150);
        }
    }

    public final void LJJJ(int i) {
        if (i == 0 && this.LJJLI == 3) {
            this.LJJLI = 2;
            this.LIZJ.LIZIZ("wait");
        }
        if (this.LIZIZ == null) {
            return;
        }
        if (i == 0) {
            if (this.LJJLI != 4) {
                LJIIL(-2003, false);
            }
        } else if (i == 1) {
            LJIIL(-2004, false);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo.LJLI <= 0) {
            c2378391Hwo.LJLI = jCurrentTimeMillis;
        }
        if (i == 1) {
            long j = this.LJJJI;
            if (j > 0 && jCurrentTimeMillis >= j) {
                this.LJJJJIZL += jCurrentTimeMillis - j;
                this.LJJJI = 0L;
            }
        }
        c2378391Hwo.LLJLILLLLZIIL = jCurrentTimeMillis;
    }

    public final void LJJJJI(int i) {
        VideoInfo videoInfoByInfoId;
        IVideoModel iVideoModel = this.LJJJLIIL;
        if (iVideoModel != null && (videoInfoByInfoId = iVideoModel.getVideoInfoByInfoId(i)) != null) {
            int mediatype = videoInfoByInfoId.getMediatype();
            String valueStr = videoInfoByInfoId.getValueStr(6);
            if (mediatype == VideoRef.TYPE_AUDIO && ("dash".equals(valueStr) || "bash".equals(valueStr))) {
                this.LJI.LJJLI = i;
            }
            if (mediatype == VideoRef.TYPE_VIDEO) {
                if ("dash".equals(valueStr) || "bash".equals(valueStr)) {
                    VideoInfo videoInfoByInfoId2 = iVideoModel.getVideoInfoByInfoId(this.LJI.LJJLIIIIJ);
                    if (videoInfoByInfoId2 != null && videoInfoByInfoId2 != videoInfoByInfoId) {
                        C2378391Hwo c2378391Hwo = this.LIZIZ;
                        c2378391Hwo.j++;
                        if (videoInfoByInfoId.mBitrate > videoInfoByInfoId2.mBitrate) {
                            c2378391Hwo.k++;
                        }
                    }
                    this.LJI.LJJLIIIIJ = i;
                }
            }
        }
    }

    public final void LJJZ(String str) {
        this.LJJI = str;
        HashMap map = new HashMap(5);
        map.put("to", str);
        map.put("p", -1);
        map.put("t", Long.valueOf(System.currentTimeMillis()));
        map.put("c", 0);
        map.put("seam", Boolean.FALSE);
        C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), this.LLILZIL);
    }

    public final void LJLIIIL(int i) {
        C2378311Hwg c2378311Hwg;
        C2378311Hwg c2378311Hwg2;
        C2378311Hwg c2378311Hwg3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        switch (i) {
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                if (this.LJJLL <= 0) {
                    this.LJJLL = jCurrentTimeMillis;
                    break;
                }
                break;
            case 64:
                C2378391Hwo c2378391Hwo = this.LIZIZ;
                if (c2378391Hwo.LIZLLL <= 0) {
                    c2378391Hwo.LIZLLL = jCurrentTimeMillis;
                    break;
                }
                break;
            case 65:
                if (this.LJJLJLI <= 0) {
                    this.LJJLJLI = jCurrentTimeMillis;
                    break;
                }
                break;
            default:
                switch (i) {
                    case 169:
                        C2378301Hwf c2378301Hwf = this.LIZLLL;
                        if (c2378301Hwf != null && (c2378311Hwg3 = c2378301Hwf.LIZJ) != null) {
                            c2378311Hwg3.LJIJJ = jCurrentTimeMillis;
                            break;
                        }
                        break;
                    case 170:
                        C2378301Hwf c2378301Hwf2 = this.LIZLLL;
                        if (c2378301Hwf2 != null && (c2378311Hwg2 = c2378301Hwf2.LIZJ) != null) {
                            c2378311Hwg2.LJIJJLI = jCurrentTimeMillis;
                            break;
                        }
                        break;
                    case 171:
                        C2378301Hwf c2378301Hwf3 = this.LIZLLL;
                        if (c2378301Hwf3 != null && (c2378311Hwg = c2378301Hwf3.LIZJ) != null) {
                            c2378311Hwg.LJIL = jCurrentTimeMillis;
                            break;
                        }
                        break;
                }
        }
    }

    public final void LJJJJJL(boolean z) {
        int iLJIIIZ;
        InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
        if (interfaceC2378251Hwa != null) {
            iLJIIIZ = interfaceC2378251Hwa.LJIIIZ(67);
        } else {
            iLJIIIZ = -1;
        }
        HashMap map = new HashMap(2);
        map.put("p", Integer.valueOf(iLJIIIZ));
        map.put("t", Long.valueOf(System.currentTimeMillis()));
        C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), this.LLILLL);
        if (z && (this.LLFII & 4) != 0) {
            this.LJZ.LIZLLL = true;
            C0HKP c0hkp = this.LJZ;
            if (!c0hkp.LIZJ) {
                c0hkp.LIZJ = true;
                try {
                    C0HKP.LIZIZ(c0hkp.LIZ.getContentResolver(), Settings.System.getUriFor("screen_brightness"), c0hkp.LJ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.log.bri13", "st", "java/lang/Exception", ProfileManager.VERSION);
                    TTVideoEngineLog.w("BrightnessMonitor", e.getMessage());
                }
                c0hkp.LIZ();
            }
        }
        C0HUG c0hug = this.LJZI;
        if (c0hug.LIZ <= 0 && c0hug.LIZIZ <= 0) {
            c0hug.LIZ(c0hug.LIZJ, c0hug.LIZLLL);
        }
        if ((this.LLFII & 8) != 0) {
            this.LJIIIIZZ.LJII();
            C469480IMl c469480IMl = this.LJIIIZ;
            C0IO8 c0io8 = c469480IMl.LIZIZ;
            C0IO8.LJI(c0io8.LIZIZ, new ARunnableS150S0200000_11(c0io8, c469480IMl, 24));
            TTVideoEngineLog.d("HeadsetStateHistory", "start");
        }
        if (z) {
            C2378391Hwo c2378391Hwo = this.LIZIZ;
            if (c2378391Hwo.H1 == Integer.MIN_VALUE) {
                c2378391Hwo.H1 = this.LIZ.LJIIIZ(94);
            }
        }
    }

    public final void LJJLIIJ(Bundle bundle) {
        boolean z;
        String str;
        C1095070eUg c1095070eUg = this.LJLZ;
        c1095070eUg.getClass();
        if (bundle != null) {
            if (bundle.getInt("effect_type") != 2) {
                TTVideoEngineLog.d("VideoFilterMonitor", "not eye protection filter bundle");
            } else {
                int i = bundle.getInt("action");
                if (bundle.getInt("effect_type") == 2 && (i != 21 ? !(i != 19 || bundle.getInt("int_value") != 1) : bundle.getInt("use_effect") == 1)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != c1095070eUg.LIZ) {
                    c1095070eUg.LIZ = z;
                    HashMap map = new HashMap();
                    if (z) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    map.put("on", str);
                    map.put("t", Long.valueOf(System.currentTimeMillis()));
                    C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), c1095070eUg.LIZIZ);
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle bundle2 = new Bundle(bundle);
        bundle2.putLong("time", jCurrentTimeMillis);
        this.LLJLLIL.add(bundle2.toString());
        if (bundle != null && bundle.getInt("effect_type") == 8) {
            int i2 = bundle.getInt("vr_model");
            int i3 = bundle.getInt("view_size");
            int i4 = bundle.getInt("video_style");
            C2378511Hx0 c2378511Hx0 = this.LLI;
            c2378511Hx0.LIZ = 1;
            c2378511Hx0.LIZLLL = i3;
            c2378511Hx0.LIZIZ = i4;
            c2378511Hx0.LIZJ = i2;
        }
    }

    public final void LJLJJI(PlaybackParams playbackParams) {
        if (this.LIZIZ == null) {
            return;
        }
        int iLJIIIZ = -1;
        if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
            float speed = playbackParams.getSpeed();
            HashMap map = new HashMap(3);
            map.put("AFMode", Integer.valueOf(playbackParams.getAudioFallbackMode()));
            map.put("pitch", Float.valueOf(playbackParams.getPitch()));
            map.put("speed", Float.valueOf(speed));
            this.LJJIJ = map;
            if (this.LJI.LJJJJJ != speed || this.LLILZLL.isEmpty()) {
                this.LJI.LJJJJJ = speed;
                HashMap map2 = new HashMap(3);
                InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
                if (interfaceC2378251Hwa != null) {
                    iLJIIIZ = interfaceC2378251Hwa.LJIIIZ(67);
                }
                map2.put("to", Float.valueOf(this.LJI.LJJJJJ));
                map2.put("p", Integer.valueOf(iLJIIIZ));
                map2.put("t", Long.valueOf(System.currentTimeMillis()));
                C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2)), this.LLILZLL);
                return;
            }
            return;
        }
        float speed2 = playbackParams.getSpeed();
        C2378241HwZ c2378241HwZ = this.LJI;
        if (c2378241HwZ.LJJJJJ == speed2) {
            return;
        }
        c2378241HwZ.LJJJJJ = speed2;
        HashMap map3 = new HashMap(3);
        InterfaceC2378251Hwa interfaceC2378251Hwa2 = this.LIZ;
        if (interfaceC2378251Hwa2 != null) {
            iLJIIIZ = interfaceC2378251Hwa2.LJIIIZ(67);
        }
        map3.put("to", Float.valueOf(this.LJI.LJJJJJ));
        map3.put("p", Integer.valueOf(iLJIIIZ));
        map3.put("t", Long.valueOf(System.currentTimeMillis()));
        C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map3)), this.LLILZLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJZL(int r12) {
        /*
            r11 = this;
            X.0HKP r0 = r11.LJZ
            r0.LIZJ()
            X.0IMl r4 = r11.LJIIIZ
            X.0IO8 r3 = r4.LIZIZ
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = r3.LIZIZ
            Y.ARunnableS150S0200000_11 r1 = new Y.ARunnableS150S0200000_11
            r0 = 23
            r1.<init>(r3, r4, r0)
            X.C0IO8.LJI(r2, r1)
            java.lang.String r1 = "HeadsetStateHistory"
            java.lang.String r0 = "stop"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r1, r0)
            int r0 = r11.LJJLI
            if (r0 != 0) goto L21
            return
        L21:
            long r1 = java.lang.System.currentTimeMillis()
            int r3 = r11.LJJLI
            r0 = 4
            java.lang.String r5 = "exit"
            r4 = 0
            if (r3 != r0) goto La6
            X.1Hwf r0 = r11.LIZLLL
            if (r0 == 0) goto L34
            r0.LIZ(r4, r5)
        L34:
            r10 = 0
        L35:
            int r3 = r11.LJJLI
            r0 = 3
            if (r3 != r0) goto L44
            X.1Hwb r0 = r11.LIZJ
            r0.LIZIZ(r5)
            X.1Hwo r0 = r11.LIZIZ
            r0.LLJLILLLLZIIL = r1
            r10 = 0
        L44:
            r11.LJJLI = r4
            boolean r0 = r11.LJIIJJI
            r8 = 0
            if (r0 == 0) goto La1
            X.1Hwo r3 = r11.LIZIZ
            long r6 = r3.LIZLLL
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 <= 0) goto La1
            long r6 = r3.LJJIIJ
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 > 0) goto La1
            long r6 = r3.LJJIIZI
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 > 0) goto L62
            r3.LJJIIZI = r1
        L62:
            if (r10 == 0) goto L69
            X.1HwZ r0 = r11.LJI
            r0.LJIILJJIL()
        L69:
            boolean r0 = r11.LLJILJILJ
            if (r0 == 0) goto L82
            X.1Hwa r1 = r11.LIZ
            if (r1 == 0) goto L9e
            r0 = 67
            int r0 = r1.LJIIIZ(r0)
            long r2 = (long) r0
        L78:
            X.1Hwe r1 = r11.LJ
            if (r1 == 0) goto L80
            int r0 = (int) r2
            r1.LIZ(r0, r5)
        L80:
            r11.LLJILJILJ = r4
        L82:
            X.1Hwo r0 = r11.LIZIZ
            long r1 = r0.LLLZLZ
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 > 0) goto L9a
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getDisableUnnecessaryEvent()
            if (r0 != 0) goto L9a
            java.util.Map r2 = r11.LJII()
            X.1Hwa r1 = r11.LIZ
            r0 = 2
            r1.LIZ(r0, r2)
        L9a:
            r11.LJIILJJIL(r12)
            return
        L9e:
            r2 = -1
            goto L78
        La1:
            X.1Hwo r0 = r11.LIZIZ
            r0.LJJIIZ = r1
            goto L62
        La6:
            r10 = 1
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2378381Hwn.LJZL(int):void");
    }

    public final void LLD(boolean z) {
        int iLJIIIZ;
        C2378301Hwf c2378301Hwf;
        if (z) {
            if (this.LJJLI == 4 && (c2378301Hwf = this.LIZLLL) != null) {
                c2378301Hwf.LIZ(0, "wait");
            }
            if (this.LJJLI == 3) {
                this.LJJLI = 2;
            }
        }
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.LLJLLIL = System.currentTimeMillis();
            C2378391Hwo c2378391Hwo2 = this.LIZIZ;
            long j = c2378391Hwo2.LLJLL;
            if (j > 0) {
                long j2 = c2378391Hwo2.LLJLLIL - j;
                InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
                if (interfaceC2378251Hwa != null) {
                    iLJIIIZ = interfaceC2378251Hwa.LJIIIZ(67);
                } else {
                    iLJIIIZ = -1;
                }
                HashMap map = new HashMap(5);
                map.put("to", this.LJI.LJJJ);
                map.put("p", Integer.valueOf(iLJIIIZ));
                map.put("t", Long.valueOf(System.currentTimeMillis()));
                map.put("c", Long.valueOf(j2));
                map.put("seam", Boolean.valueOf(z));
                C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), this.LLILZIL);
            }
        }
        if (z) {
            LJIIL(-2005, false);
        }
    }

    public final void LIZJ(int i) {
        long jLIZ;
        int iLIZIZ;
        Object obj;
        this.LLJILJILJ = true;
        C2378261Hwb c2378261Hwb = this.LIZJ;
        long jLIZIZ = -1;
        if (c2378261Hwb != null) {
            jLIZ = c2378261Hwb.LIZ();
        } else {
            jLIZ = -1;
        }
        C2378301Hwf c2378301Hwf = this.LIZLLL;
        if (c2378301Hwf != null) {
            jLIZIZ = c2378301Hwf.LIZIZ();
        }
        C2378291Hwe c2378291Hwe = this.LJ;
        if (c2378291Hwe != null) {
            long j = this.LJIIIZ.LIZJ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2378371Hwm c2378371Hwm = c2378291Hwe.LIZIZ;
            c2378371Hwm.LIZ = jCurrentTimeMillis;
            c2378371Hwm.LJIIZILJ = i;
            if (jLIZ == 0) {
                c2378371Hwm.LJIILL = jCurrentTimeMillis;
            } else {
                c2378371Hwm.LJIILL = jLIZ;
            }
            if (jLIZIZ == 0) {
                c2378371Hwm.LJIILLIIL = jCurrentTimeMillis;
            } else {
                c2378371Hwm.LJIILLIIL = jLIZIZ;
            }
            if (j > 0) {
                c2378371Hwm.LJJIIJZLJL = jCurrentTimeMillis - j;
            }
            C2378241HwZ c2378241HwZ = c2378291Hwe.LIZ;
            if (c2378241HwZ != null) {
                c2378371Hwm.LJIIJ = c2378241HwZ.LJJJ;
                c2378371Hwm.LJIIL = c2378241HwZ.LJJJI;
                c2378371Hwm.LJIL = c2378241HwZ.LJJJLL;
                Map map = c2378241HwZ.LJJLIIIJLLLLLLLZ;
                if (map != null && (obj = map.get("abr_used")) != null) {
                    c2378291Hwe.LIZIZ.LJIJJLI = ((Integer) obj).intValue();
                }
                InterfaceC2378251Hwa interfaceC2378251Hwa = c2378291Hwe.LIZ.LIZ;
                if (interfaceC2378251Hwa != null) {
                    HashMap map2 = (HashMap) C0IQL.LIZJ(interfaceC2378251Hwa.LJ(55));
                    if (map2.get("fvl") != null) {
                        c2378291Hwe.LIZIZ.LJFF = ((Long) map2.get("fvl")).longValue();
                    }
                    if (map2.get("fal") != null) {
                        c2378291Hwe.LIZIZ.LJ = ((Long) map2.get("fal")).longValue();
                    }
                    if (map2.get("dvl") != null) {
                        c2378291Hwe.LIZIZ.LJII = ((Long) map2.get("dvl")).longValue();
                    }
                    if (map2.get("dal") != null) {
                        c2378291Hwe.LIZIZ.LJI = ((Long) map2.get("dal")).longValue();
                    }
                    if (map2.get("bvl") != null) {
                        c2378291Hwe.LIZIZ.LJIIIZ = ((Long) map2.get("bvl")).longValue();
                    }
                    if (map2.get("bal") != null) {
                        c2378291Hwe.LIZIZ.LJIIIIZZ = ((Long) map2.get("bal")).longValue();
                    }
                    c2378291Hwe.LIZIZ.LJJI = c2378291Hwe.LIZ.LIZ.LJIIIZ(88);
                    c2378291Hwe.LIZIZ.LJJIII = c2378291Hwe.LIZ.LIZ.LJIIIZ(89);
                    c2378291Hwe.LIZIZ.LJJIIJ = c2378291Hwe.LIZ.LIZ.LJIIIZ(90);
                    c2378291Hwe.LIZIZ.LJJIJIIJI = c2378291Hwe.LIZ.LIZ.LJIIIZ(94);
                    long jLIZIZ2 = c2378291Hwe.LIZ.LIZ.LIZIZ(91);
                    if (jLIZIZ2 > 0) {
                        c2378291Hwe.LIZIZ.LJJIFFI = jCurrentTimeMillis - jLIZIZ2;
                    }
                    long jLIZIZ3 = c2378291Hwe.LIZ.LIZ.LIZIZ(92);
                    if (jLIZIZ3 > 0) {
                        c2378291Hwe.LIZIZ.LJJII = jCurrentTimeMillis - jLIZIZ3;
                    }
                    long jLIZIZ4 = c2378291Hwe.LIZ.LIZ.LIZIZ(95);
                    if (jLIZIZ4 > 0) {
                        c2378291Hwe.LIZIZ.LJJIJIIJIL = jCurrentTimeMillis - jLIZIZ4;
                    }
                    HashMap<String, Object> mapLJI = c2378291Hwe.LIZ.LJI();
                    if (mapLJI != null) {
                        c2378291Hwe.LIZIZ.LJJIIZ = ((Integer) mapLJI.get("power")).intValue();
                        c2378291Hwe.LIZIZ.LJJIIZI = ((Integer) mapLJI.get("isCharging")).intValue();
                    }
                }
                C2378241HwZ c2378241HwZ2 = c2378291Hwe.LIZ;
                if (c2378241HwZ2.LJJJZ) {
                    double dLJ = c2378241HwZ2.LJ();
                    double dLJFF = c2378291Hwe.LIZ.LJFF();
                    if (dLJ > 0.0d && dLJFF > 0.0d) {
                        C2378371Hwm c2378371Hwm2 = c2378291Hwe.LIZIZ;
                        c2378371Hwm2.LJJIJL = dLJ;
                        c2378371Hwm2.LJJIJLIJ = dLJFF;
                    } else {
                        final C2378371Hwm c2378371Hwm3 = c2378291Hwe.LIZIZ;
                        final C2378241HwZ c2378241HwZ3 = c2378291Hwe.LIZ;
                        C1C7B.LIZ(new Runnable(c2378371Hwm3, c2378241HwZ3) { // from class: X.1Hle
                            public CallbackRunnable _d_p;
                            public final WeakReference<C2378371Hwm> a;
                            public final WeakReference<C2378241HwZ> b;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C2371421HlZ c2371421HlZLJII;
                                C2378371Hwm c2378371Hwm4 = this.a.get();
                                C2378241HwZ c2378241HwZ4 = this.b.get();
                                if (c2378371Hwm4 != null && c2378241HwZ4 != null && (c2371421HlZLJII = c2378241HwZ4.LJII()) != null) {
                                    double d = c2371421HlZLJII.LIZ;
                                    double d2 = 1.401298464324817E-45d;
                                    if (d <= 0.0d) {
                                        d = 1.401298464324817E-45d;
                                    }
                                    c2378371Hwm4.LJJIJL = d;
                                    double d3 = c2371421HlZLJII.LIZIZ;
                                    if (d3 > 0.0d) {
                                        d2 = d3;
                                    }
                                    c2378371Hwm4.LJJIJLIJ = d2;
                                }
                            }

                            {
                                this.a = new WeakReference<>(c2378371Hwm3);
                                this.b = new WeakReference<>(c2378241HwZ3);
                            }
                        }, false);
                    }
                    c2378291Hwe.LIZIZ.LJJIZ = c2378291Hwe.LIZ.LIZLLL();
                }
                if (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 2L) && (iLIZIZ = C2371431Hla.LIZIZ(c2378291Hwe.LIZ.LJJJJZ)) >= 0) {
                    c2378291Hwe.LIZIZ.LJJIL = iLIZIZ;
                }
            }
            C2378241HwZ c2378241HwZ4 = c2378291Hwe.LIZ;
            if (c2378241HwZ4 != null && c2378241HwZ4.LIZ != null) {
                c2378291Hwe.LIZ.LIZ.LIZ(3, new HashMap());
            }
        }
        if (this.LJJLI == 2) {
            LJIIL(-2006, true);
        }
    }

    public final void LJIILJJIL(int i) throws JSONException, UnsupportedEncodingException {
        C2378401Hwp c2378401Hwp;
        this.LIZIZ.LLJJJJLIIL = i;
        C2372221Hmr c2372221Hmr = this.LJLJLLL;
        if (c2372221Hmr != null) {
            c2372221Hmr.cancel();
            this.LJLJLLL = null;
        }
        C0IT2 c0it2 = this.LJLL;
        if (c0it2 != null) {
            c0it2.cancel();
            this.LJLL = null;
        }
        if (this.LJLJJLL && (c2378401Hwp = this.LJIIJ) != null) {
            c2378401Hwp.LJFF();
            this.LJIIJ.LJFF = this.LJI;
        }
        if (this.LIZIZ != null) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendEvent pt_new:");
                sb.append(this.LIZIZ.LIZLLL);
                sb.append(", mEvent:");
                sb.append(this.LIZIZ);
                sb.append(", eventBase:");
                sb.append(this.LJI);
                TTVideoEngineLog.i("VideoEventLoggerV2", StringBuilderCache.release(sb));
            }
            if (this.LIZIZ.LIZLLL > 0 || this.LJJZ > 0) {
                LLFF();
                final Context context = this.LJJLIIIIJ;
                final C2378391Hwo c2378391Hwo = this.LIZIZ;
                final C2378241HwZ c2378241HwZ = this.LJI;
                final C0IPY c0ipy = this.LLD;
                final C2185631AZa c2185631AZa = this.LLFF;
                C1C7B.LIZ(new Runnable(context, c2378391Hwo, this, c2378241HwZ, c0ipy, c2185631AZa) { // from class: X.1AGv
                    public CallbackRunnable _d_p;
                    public final C2378391Hwo a;
                    public final Context b;
                    public final TransmitHandler c;
                    public final C2378381Hwn d;
                    public final C2378241HwZ e;
                    public final C0IPZ f;
                    public final C2185631AZa g;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        boolean z = this.d.LLFZ;
                        String str = this.a.E1;
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("AyncGetLogDataRunnable enter, enable merge oneplay:");
                            sb2.append(z);
                            sb2.append(", sessionId:");
                            sb2.append(str);
                            TTVideoEngineLog.i("VideoEventLoggerV2", StringBuilderCache.release(sb2));
                        }
                        C2378391Hwo c2378391Hwo2 = this.a;
                        if (c2378391Hwo2 == null) {
                            TTVideoEngineLog.e("VideoEventLoggerV2", "rEvent is null, return.");
                            return;
                        }
                        C2378381Hwn.LLFII(this.b, c2378391Hwo2, this.e, this.f);
                        JSONObject jSONObjectLJFF = this.a.LJFF(this.e);
                        boolean z2 = this.e.LJJZZIII;
                        C2185631AZa c2185631AZa2 = this.g;
                        String str2 = this.a.LLZLLIL;
                        synchronized (c2185631AZa2) {
                            if (((HashSet) c2185631AZa2.LIZIZ).contains(str2) && c2185631AZa2.LIZ != null) {
                                ((HashSet) c2185631AZa2.LIZIZ).remove(str2);
                                C1C7B.LIZ(new ARunnableS55S1100000_46(c2185631AZa2, str2, 3), false);
                            }
                        }
                        this.g.LIZIZ(this.e.LJJZZIII);
                        if (z) {
                            this.c.post(new ARunnableS55S1100000_46(jSONObjectLJFF, str, 2));
                        } else {
                            this.c.post(new ARunnableS22S0110000_46(jSONObjectLJFF, z2, 1));
                        }
                    }

                    {
                        this.a = c2378391Hwo;
                        this.b = context;
                        this.d = this;
                        this.e = c2378241HwZ;
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "VideoEventLoggerV2$AsyncGetLogDataRunnable_<init>_rHandler");
                        this.c = transmitHandler;
                        this.f = c0ipy;
                        this.g = c2185631AZa;
                    }
                }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptOnePlay());
                this.LJIILJJIL = new ArrayList();
                this.LJIILL = new ArrayList<>();
                this.LJIILLIIL = new ArrayList();
                this.LJIIZILJ = new ArrayList();
                C2378281Hwd c2378281Hwd = this.LJFF;
                c2378281Hwd.getClass();
                c2378281Hwd.LIZIZ = new C2378451Hwu();
                c2378281Hwd.LJII = null;
                c2378281Hwd.LJI = null;
                c2378281Hwd.LIZJ = false;
                c2378281Hwd.LIZLLL = 0;
                c2378281Hwd.LJ = -2147483648L;
                c2378281Hwd.LJFF = 0;
                this.LJJLI = 0;
                this.LJJJLL = -2147483648L;
                this.LJJJZ = 0L;
                this.LJJL = 0L;
                this.LJJLIIIJJI = -2147483648L;
                this.LJJLIIIJJIZ = -2147483648L;
                this.LJIIJJI = true;
                this.LJJJJJ = 0;
                this.LJJJJJL = 0;
                this.LJJJJI = 0;
                this.LJJJJL = 0;
                this.LJJJJIZL = 0L;
                this.LJJIIZ = 0;
                this.LJJIIZI = false;
                this.LJJJJZ = 0;
                this.LJJJJZI = 0;
                this.LJJJLZIJ = -2147483648L;
                this.LJJLJLI = -2147483648L;
                this.LJJZ = -2147483648L;
                this.LJJLL = -2147483648L;
                this.LJJZZI = Integer.MIN_VALUE;
                this.LJL = false;
                this.LJJZZIII = false;
                this.LJLI = Integer.MIN_VALUE;
                this.LJJJ = null;
                this.LJJIZ = -2147483648L;
                this.LLILLL = new ArrayList<>();
                this.LLILZ = new ArrayList<>();
                this.LLILZIL = new ArrayList<>();
                this.LLILZLL = new ArrayList<>();
                this.LLIZ = new ArrayList<>();
                this.LLIZLLLIL = new ArrayList<>();
                this.LLJ = new ArrayList<>();
                this.LLJI = new ArrayList<>();
                this.LLJIJIL = new ArrayList<>();
                this.LLJILJIL = new ArrayList<>();
                this.LLJILLL = null;
                this.LLJJI = -2147483648L;
                this.LLJJ = -1;
                this.LLJJIII = -2147483648L;
                this.LLJJIJI = -2147483648L;
                this.LLJJIJIIJIL = -2147483648L;
                this.LLJJIJIL = -2147483648L;
                this.LLJILJILJ = false;
                this.LLIIIJ = Integer.MIN_VALUE;
                this.LLIIIL = Integer.MIN_VALUE;
                this.LLIIIZ = Integer.MIN_VALUE;
                this.LLIIJI = Integer.MIN_VALUE;
                this.LLIIJLIL = Integer.MIN_VALUE;
                this.LLIILII = null;
                this.LLIIL = null;
                this.LLIILZL = null;
                this.LLIIIILZ = Integer.MIN_VALUE;
                this.LLIIII = 0;
                this.LLIIZ = Integer.MIN_VALUE;
                C2378461Hwv c2378461Hwv = this.LLILLJJLI;
                c2378461Hwv.LJIJI = 0;
                c2378461Hwv.LJIJJ = 0;
                c2378461Hwv.LJIJJLI = 0;
                this.LJLLLLLL = new C0IMW();
                this.LJLZ = new C1095070eUg();
                this.LJZ.LIZJ();
                this.LJZ = new C0HKP(this.LJJLIIIIJ);
                C0HUG c0hug = this.LJZI;
                c0hug.LIZ = 0;
                c0hug.LIZIZ = 0;
                c0hug.LJ.clear();
                ((HashMap) this.LLIFFJFJJ).clear();
                C469480IMl c469480IMl = this.LJIIIZ;
                c469480IMl.LIZJ = 0L;
                c469480IMl.LIZ.clear();
                C2378461Hwv c2378461Hwv2 = this.LLILLJJLI;
                c2378461Hwv2.LJJIII = 0;
                c2378461Hwv2.LJJIIJ = 0;
                this.LLJJJJLIIL = new ArrayList<>();
                this.LLJJL = Float.MIN_VALUE;
                this.LLJJLIIIJLLLLLLLZ = Integer.MIN_VALUE;
                this.LLJL = -2147483648L;
                this.LLJJJIL = -2147483648L;
                this.LLJJJJ = null;
                this.LLJJJJJIL = new ArrayList<>();
                this.LJLJLJ = null;
                this.LLILLIZIL = -2147483648L;
                this.LLILIL = Integer.MIN_VALUE;
                this.LLILL = "";
                this.LLIL = Integer.MIN_VALUE;
                this.LLILII = Integer.MIN_VALUE;
                this.LLJLLIL = new ArrayList<>();
                this.LLJLLL = "";
                this.LLJZ = "";
                this.LLJLILLLLZIIL = Integer.MIN_VALUE;
                this.LLJLL = "";
                this.LLI = new C2378511Hx0();
                this.LJZL = new C469170ILg();
            }
        }
        this.LIZIZ = new C2378391Hwo();
        C2378261Hwb c2378261Hwb = this.LIZJ;
        synchronized (c2378261Hwb.LIZJ) {
            c2378261Hwb.LIZJ = new HashMap();
        }
        c2378261Hwb.LJ = 0L;
        c2378261Hwb.LJFF = new ArrayList<>();
        c2378261Hwb.LJI = -2147483648L;
        c2378261Hwb.LJII = 0;
        C2378301Hwf c2378301Hwf = this.LIZLLL;
        if (c2378301Hwf != null) {
            c2378301Hwf.LIZJ();
        }
        C2378291Hwe c2378291Hwe = this.LJ;
        if (c2378291Hwe != null) {
            c2378291Hwe.LIZJ = new ArrayList<>();
            c2378291Hwe.LIZLLL = 0;
            c2378291Hwe.LJ = 0;
            c2378291Hwe.LJFF = -2147483648L;
            c2378291Hwe.LJI = -2147483648L;
            c2378291Hwe.LJIIIZ = 0;
        }
        this.LJII.LIZIZ.clear();
    }

    public final void LJJ(String str, String str2) {
        this.LJI.LIZJ(str, str2);
    }

    public final void LLI(int i, int i2) {
        this.LJIIL = i;
        this.LJJJIL = i2;
    }

    public final void LJJIFFI(int i, long j) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo == null) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                c2378391Hwo.LJLJJLL = j;
                return;
            }
            return;
        }
        c2378391Hwo.LJLJJI = j;
    }

    public final void LJJII(int i, long j) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo == null) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                c2378391Hwo.LJLJL = j;
                return;
            }
            return;
        }
        c2378391Hwo.LJLJJL = j;
    }

    public final void LJJJIL(int i, Error error) {
        HashMap map = error.toMap();
        map.put("apiver", Integer.valueOf(i));
        this.LJIILJJIL.add(map);
    }

    public final void LJJLIIIJILLIZJL(int i, long j) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null && c2378391Hwo.LJJLIIIJL <= 0) {
            c2378391Hwo.LJJLIIIJL = j;
            c2378391Hwo.LLLIIIL = i;
        }
    }

    public final void LJJLIIIJJI(int i, long j) {
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.LLJJIJI = j;
            c2378391Hwo.LLLIIIL = i;
            if (this.LJIIJJI && i == 0) {
                LJIIL(-1004, true);
            }
        }
    }

    public final void LJLJJL(int i, int i2) {
        C0HUG c0hug = this.LJZI;
        if (i > 0) {
            c0hug.LIZ = i;
            c0hug.LIZJ = i;
        }
        if (i2 > 0) {
            c0hug.LIZIZ = i2;
            c0hug.LIZLLL = i2;
        }
        c0hug.LIZ(c0hug.LIZ, c0hug.LIZIZ);
    }

    public final void LJIJ(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            ((HashMap) this.LLIFFJFJJ).put(str, obj);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addFeature, key:");
                sb.append(str);
                sb.append(", value:");
                sb.append(obj);
                TTVideoEngineLog.d("VideoEventLoggerV2", StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJJIJLIJ(int i, String str) {
        boolean z;
        boolean z2 = false;
        if (this.LJJLI == 4) {
            C2378301Hwf c2378301Hwf = this.LIZLLL;
            if (c2378301Hwf != null) {
                c2378301Hwf.LIZ(0, "error");
            }
            z = false;
        } else {
            z = true;
        }
        if (this.LJJLI == 3) {
            this.LIZJ.LIZIZ("error");
            this.LIZIZ.LLJLILLLLZIIL = System.currentTimeMillis();
        } else {
            z2 = z;
        }
        this.LJJLI = 5;
        if (z2) {
            this.LJI.LJIILJJIL();
        }
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        c2378391Hwo.LJJJJLI = i;
        c2378391Hwo.LJJJJLL = str;
        LJJIJIL(5);
    }

    public final void LJIIJ(String str, Map map) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                VideoInfo videoInfoByInfoId = this.LJJJLIIL.getVideoInfoByInfoId(Integer.parseInt(next));
                if (videoInfoByInfoId != null) {
                    map.put(String.valueOf(videoInfoByInfoId.getValueInt(41)), obj);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.log.vid18", "par26", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIIL(int i, boolean z) {
        if (this.LIZIZ == null) {
            return;
        }
        if (z) {
            this.LJJLIIIJILLIZJL = i;
            if (i != -1002 && i != -1003 && i != -1004 && i != -1005) {
                if (i != -2003 && i != -2002) {
                    this.LJJJLL = -2147483648L;
                    return;
                } else {
                    this.LJJJLL = SystemClock.elapsedRealtime();
                    return;
                }
            }
            if (this.LJJJLL > 0) {
                return;
            }
            this.LJJJLL = SystemClock.elapsedRealtime();
            return;
        }
        this.LJJLIIIJILLIZJL = -2001;
        this.LJJJLL = -2147483648L;
    }

    public final void LJIILLIIL(long j, long j2) {
        C2378481Hwx c2378481Hwx = this.LJII;
        c2378481Hwx.getClass();
        TTVideoEngineLog.d("VideoEventAbrEvent", "abrSwitchStart");
        C2378471Hww c2378471Hww = new C2378471Hww();
        c2378471Hww.LIZ = System.currentTimeMillis();
        c2378471Hww.LIZLLL = c2378481Hwx.LIZ.LIZ.LJ(102);
        c2378471Hww.LJ = j;
        c2378471Hww.LJFF = j2;
        c2378471Hww.LJI = c2378481Hwx.LIZ.LIZ.LJIIIZ(103);
        c2378471Hww.LJII = c2378481Hwx.LIZ.LIZ.LIZIZ(104);
        c2378471Hww.LJIIIIZZ = c2378481Hwx.LIZ.LIZ.LIZIZ(105);
        c2378471Hww.LJIIL = c2378481Hwx.LIZ.LIZ.LJIIIZ(109);
        DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
        if (defaultSpeedPredictor != null) {
            c2378471Hww.LJIIIZ = defaultSpeedPredictor.getPredictSpeed(0);
        }
        c2378481Hwx.LIZIZ.add(c2378471Hww);
    }

    public final void LJJLJ(int i, float f) {
        if (i != 20) {
            if (i != 162) {
                if (i != 164) {
                    if (i != 166) {
                        if (i != 167) {
                            if (i != 189) {
                                if (i != 190) {
                                    if (i != 192) {
                                        if (i == 193) {
                                            this.LJZL.LIZIZ = f;
                                            return;
                                        }
                                        return;
                                    }
                                    this.LJZL.LIZ = f;
                                    return;
                                }
                                C2378501Hwz c2378501Hwz = this.LL;
                                c2378501Hwz.getClass();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("setSrModelDownLoadCostTime:");
                                sb.append(f);
                                TTVideoEngineLog.i("SRModelDownloadMonitor", StringBuilderCache.release(sb));
                                c2378501Hwz.LIZIZ = f;
                                return;
                            }
                            this.LL.LIZ = f;
                            return;
                        }
                        this.LJLLLLLL.LIZJ = f;
                        return;
                    }
                    this.LJLLLLLL.LIZLLL = f;
                    return;
                }
                this.LIZIZ.t1 = Float.valueOf(f);
                return;
            }
            this.LIZIZ.q1 = Float.valueOf(f);
            return;
        }
        this.LJLJL = f;
        C2378401Hwp c2378401Hwp = this.LJIIJ;
        if (c2378401Hwp == null) {
            return;
        }
        c2378401Hwp.LIZIZ = f;
    }

    public final void LJLJLJ(int i, String str) {
        C2378241HwZ c2378241HwZ = this.LJI;
        switch (i) {
            case 0:
                c2378241HwZ.LJJII = "local_url";
                break;
            case 1:
                c2378241HwZ.LJJII = "dir_url";
                break;
            case 2:
                c2378241HwZ.LJJII = "playitem";
                break;
            case 3:
                c2378241HwZ.LJJII = "preload";
                break;
            case 4:
                c2378241HwZ.LJJII = "feed";
                break;
            case 5:
                c2378241HwZ.LJJII = "vid";
                break;
            case 6:
                c2378241HwZ.LJJII = "fd";
                break;
            case 7:
                c2378241HwZ.LJJII = "mds";
                break;
        }
        c2378241HwZ.LJJI = str;
        if (i != 6 && i != 0) {
            if (i != 1 && i != 4 && i != 2 && i != 3 && i != 7) {
                if (i == 5) {
                    this.LJJLIIIJILLIZJL = -1002;
                    return;
                }
                return;
            }
            this.LJJLIIIJILLIZJL = -1004;
            return;
        }
        this.LJJLIIIJILLIZJL = -1005;
    }

    public final void LJJJJIZL(int i, long j) {
        IVideoModel iVideoModel;
        VideoInfo videoInfoByInfoId;
        if (!this.LIZIZ.p || (iVideoModel = this.LJJJLIIL) == null || (videoInfoByInfoId = iVideoModel.getVideoInfoByInfoId(i)) == null) {
            return;
        }
        int mediatype = videoInfoByInfoId.getMediatype();
        String valueStr = videoInfoByInfoId.getValueStr(6);
        if (mediatype == VideoRef.TYPE_VIDEO) {
            if ("dash".equals(valueStr) || "bash".equals(valueStr)) {
                VideoInfo videoInfoByInfoId2 = iVideoModel.getVideoInfoByInfoId(this.LJI.LJJLIIIJ);
                if (videoInfoByInfoId2 != null && videoInfoByInfoId2 != videoInfoByInfoId) {
                    C2378391Hwo c2378391Hwo = this.LIZIZ;
                    c2378391Hwo.l++;
                    if (videoInfoByInfoId.mBitrate > videoInfoByInfoId2.mBitrate) {
                        c2378391Hwo.f5010m++;
                    }
                }
                if (j > 0 && videoInfoByInfoId2 != null) {
                    String strValueOf = String.valueOf(videoInfoByInfoId2.getValueInt(41));
                    if (((ConcurrentHashMap) this.LIZIZ.u).containsKey(strValueOf)) {
                        j += ((Long) ((ConcurrentHashMap) this.LIZIZ.u).get(strValueOf)).longValue();
                    }
                    ((ConcurrentHashMap) this.LIZIZ.u).put(String.valueOf(videoInfoByInfoId2.getValueInt(41)), Long.valueOf(j));
                }
                this.LJI.LJJLIIIJ = i;
            }
        }
    }

    public final void LJJLIIIIJ(IVideoEventLogger.VideoEventCustomInfo videoEventCustomInfo, Object obj) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d("VideoEventLoggerV2", "brian setCustomInfo key:" + videoEventCustomInfo + ", value:" + obj);
        }
        if (this.LIZIZ != null) {
            try {
                switch (C2378521Hx1.LIZ[videoEventCustomInfo.ordinal()]) {
                    case 1:
                        this.LLJJIII = ((Long) obj).longValue();
                        break;
                    case 2:
                        this.LLJJIJI = ((Long) obj).longValue();
                        break;
                    case 3:
                        break;
                    case 4:
                        this.LLJJIJIIJIL = ((Long) obj).longValue();
                        break;
                    case 5:
                        this.LLJJIJIL = ((Long) obj).longValue();
                        break;
                    case 6:
                        if (obj instanceof HashMap) {
                            this.LLJLIL = (HashMap) obj;
                            break;
                        }
                        break;
                    case 7:
                        this.LLJLILLLLZIIL = ((Integer) obj).intValue();
                        break;
                    case 8:
                        this.LLJLL = (String) obj;
                        break;
                    case 9:
                        this.LIZIZ.E1 = (String) obj;
                        break;
                    default:
                        TTVideoEngineLog.e("VideoEventLoggerV2", "setCustomInfo invalid key:" + videoEventCustomInfo + ", value:" + obj);
                        break;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.vid18", "secusi", "java/lang/Exception", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.e("VideoEventLoggerV2", "setCustomInfo fail:" + e.toString());
                }
            }
        }
    }

    public final void LJLL(int i, String str) {
        switch (i) {
            case 15:
                this.LIZIZ.LLZLLLL = str;
                break;
            case 53:
                this.LJI.getClass();
                break;
            case 86:
                this.LJI.LJIJJ = str;
                break;
            case 113:
                C0IPY c0ipy = this.LLD;
                if (c0ipy != null) {
                    c0ipy.LIZIZ = str;
                    break;
                } else {
                    this.LLF = str;
                    break;
                }
            case 135:
                try {
                    ((ConcurrentHashMap) this.LIZIZ.N).put("sc", new JSONObject(str));
                    break;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.log.vid18", "sestropt2", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            case 141:
                ((HashMap) this.LIZIZ.M).put("headers", str);
                break;
            case 146:
                this.LLILL = str;
                break;
            case 151:
                try {
                    ((ConcurrentHashMap) this.LIZIZ.N).put("smi", new JSONArray(str));
                    break;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.tt.log.vid18", "sestropt2", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return;
                }
            case 152:
                this.LIZIZ.LLZZLLIL = str;
                break;
            case 153:
                this.LIZIZ.LLZZZIL = str;
                break;
            case 154:
                this.LJI.LJJIFFI = str;
                break;
            case 156:
                this.LIZIZ.F1 = str;
                break;
            case 161:
                this.LIZIZ.p1 = str;
                break;
            case 163:
                this.LLJLLL = str;
                break;
            case 165:
                this.LLJZ = str;
                break;
            case 176:
                this.LIZIZ.Q1 = str;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(int r16, com.ss.ttvideoengine.utils.Error r17) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2378381Hwn.LJJIJL(int, com.ss.ttvideoengine.utils.Error):void");
    }

    public final void LJJJI(int i, int i2) {
        int iLIZIZ;
        Object obj;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("movieStalled, type: ");
            sb.append(i);
            TTVideoEngineLog.i("VideoEventLoggerV2", StringBuilderCache.release(sb));
        }
        if (i == 0) {
            int i3 = this.LJJLI;
            if (i3 != 3 && i3 != 4) {
                this.LJJLI = 3;
                int i4 = this.LJJJJJL + 1;
                this.LJJJJJL = i4;
                C2378261Hwb c2378261Hwb = this.LIZJ;
                c2378261Hwb.getClass();
                TTVideoEngineLog.d("VideoEventOneEvent", "movieStalled");
                c2378261Hwb.LIZLLL.LJFF = System.currentTimeMillis();
                C2378271Hwc c2378271Hwc = c2378261Hwb.LIZLLL;
                c2378271Hwc.LJIIIIZZ = i2;
                c2378271Hwc.LJIILL = i4;
                c2378271Hwc.LIZ = "block_net";
                C2378241HwZ c2378241HwZ = c2378261Hwb.LIZ;
                if (c2378241HwZ != null && c2378241HwZ.LIZ != null) {
                    c2378271Hwc.LJJIIZ = c2378241HwZ.LJJJ;
                    c2378271Hwc.LJJIJ = c2378241HwZ.LJJJI;
                    c2378271Hwc.LJJIJIL = c2378241HwZ.LJJJLL;
                    Map map = c2378241HwZ.LJJLIIIJLLLLLLLZ;
                    if (map != null && (obj = map.get("abr_used")) != null) {
                        c2378261Hwb.LIZLLL.LJJIJIIJIL = ((Integer) obj).intValue();
                    }
                    c2378261Hwb.LIZLLL.LJIILJJIL = c2378261Hwb.LIZ.LIZ.LIZIZ(56);
                    HashMap map2 = (HashMap) C0IQL.LIZJ(c2378261Hwb.LIZ.LIZ.LJ(55));
                    if (map2.get("fvl") != null) {
                        c2378261Hwb.LIZLLL.LJIIJ = ((Long) map2.get("fvl")).longValue();
                    }
                    if (map2.get("fal") != null) {
                        c2378261Hwb.LIZLLL.LJIIJJI = ((Long) map2.get("fal")).longValue();
                    }
                    if (map2.get("dvl") != null) {
                        c2378261Hwb.LIZLLL.LJIILLIIL = ((Long) map2.get("dvl")).longValue();
                    }
                    if (map2.get("dal") != null) {
                        c2378261Hwb.LIZLLL.LJIJ = ((Long) map2.get("dal")).longValue();
                    }
                    if (map2.get("bvl") != null) {
                        c2378261Hwb.LIZLLL.LJIJJ = ((Long) map2.get("bvl")).longValue();
                    }
                    if (map2.get("bal") != null) {
                        c2378261Hwb.LIZLLL.LJIL = ((Long) map2.get("bal")).longValue();
                    }
                    if (map2.get("fvlim") != null) {
                        c2378261Hwb.LIZLLL.LJJI = ((Long) map2.get("fvlim")).longValue();
                    }
                    if (map2.get("falim") != null) {
                        c2378261Hwb.LIZLLL.LJJIFFI = ((Long) map2.get("falim")).longValue();
                    }
                    c2378261Hwb.LIZ.LJJJJLL = C2378241HwZ.LJIIIZ();
                    C2378241HwZ c2378241HwZ2 = c2378261Hwb.LIZ;
                    if (c2378241HwZ2.LJJJZ) {
                        double dLJ = c2378241HwZ2.LJ();
                        double dLJFF = c2378261Hwb.LIZ.LJFF();
                        if (dLJ > 0.0d && dLJFF > 0.0d) {
                            C2378271Hwc c2378271Hwc2 = c2378261Hwb.LIZLLL;
                            c2378271Hwc2.LJJIJLIJ = dLJ;
                            c2378271Hwc2.LJJIL = dLJFF;
                        } else {
                            final C2378271Hwc c2378271Hwc3 = c2378261Hwb.LIZLLL;
                            final C2378241HwZ c2378241HwZ3 = c2378261Hwb.LIZ;
                            C1C7B.LIZ(new Runnable(c2378271Hwc3, c2378241HwZ3) { // from class: X.1Hlc
                                public CallbackRunnable _d_p;
                                public final WeakReference<C2378271Hwc> a;
                                public final WeakReference<C2378241HwZ> b;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C2371421HlZ c2371421HlZLJII;
                                    C2378271Hwc c2378271Hwc4 = this.a.get();
                                    C2378241HwZ c2378241HwZ4 = this.b.get();
                                    if (c2378271Hwc4 != null && c2378241HwZ4 != null && (c2371421HlZLJII = c2378241HwZ4.LJII()) != null) {
                                        double d = c2371421HlZLJII.LIZ;
                                        double d2 = 1.401298464324817E-45d;
                                        if (d <= 0.0d) {
                                            d = 1.401298464324817E-45d;
                                        }
                                        c2378271Hwc4.LJJIJLIJ = d;
                                        double d3 = c2371421HlZLJII.LIZIZ;
                                        if (d3 > 0.0d) {
                                            d2 = d3;
                                        }
                                        c2378271Hwc4.LJJIL = d2;
                                    }
                                }

                                {
                                    this.a = new WeakReference<>(c2378271Hwc3);
                                    this.b = new WeakReference<>(c2378241HwZ3);
                                }
                            }, false);
                        }
                        c2378261Hwb.LIZLLL.LJJJ = c2378261Hwb.LIZ.LIZLLL();
                    }
                    if (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 2L) && (iLIZIZ = C2371431Hla.LIZIZ(c2378261Hwb.LIZ.LJJJJZ)) >= 0) {
                        c2378261Hwb.LIZLLL.LJJIZ = iLIZIZ;
                    }
                }
            }
            this.LJJJJJ++;
            if (this.LJJLI != 4) {
                LJIIL(-2003, true);
            }
        } else if (i == 1) {
            this.LJJJJI++;
            LJIIL(-2004, true);
        }
        if (this.LIZIZ == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo.LJL <= 0) {
            c2378391Hwo.LJL = jCurrentTimeMillis;
        }
        if (i == 1) {
            this.LJJJI = jCurrentTimeMillis;
        }
        c2378391Hwo.LLJLIL = jCurrentTimeMillis;
    }

    public final void LJLIIL(int i, long j) {
        if (i != 21) {
            if (i != 56) {
                if (i != 101) {
                    if (i != 103) {
                        if (i != 147) {
                            if (i != 87) {
                                if (i != 88) {
                                    if (i != 98) {
                                        if (i != 99) {
                                            if (i != 136) {
                                                if (i != 137) {
                                                    switch (i) {
                                                        case 66:
                                                            this.LIZIZ.LJ = j;
                                                            break;
                                                        case 67:
                                                            this.LIZIZ.LJFF = j;
                                                            break;
                                                        case 68:
                                                            this.LIZIZ.LJI = j;
                                                            break;
                                                        case 69:
                                                            this.LIZIZ.LJII = j;
                                                            break;
                                                        case 70:
                                                            this.LIZIZ.LJIIIZ = j;
                                                            break;
                                                        case 71:
                                                            this.LIZIZ.LJIIJ = j;
                                                            break;
                                                        case 72:
                                                            this.LIZIZ.LJIILJJIL = j;
                                                            break;
                                                        case 73:
                                                            this.LIZIZ.LJIILIIL = j;
                                                            break;
                                                        case 74:
                                                            this.LIZIZ.LJIILLIIL = j;
                                                            break;
                                                        case 75:
                                                            this.LIZIZ.LJIILL = j;
                                                            break;
                                                        case 76:
                                                            this.LIZIZ.LJIIJJI = j;
                                                            break;
                                                        case 77:
                                                            this.LIZIZ.LJIIL = j;
                                                            break;
                                                        case 78:
                                                            this.LIZIZ.LJIIIIZZ = j;
                                                            break;
                                                        default:
                                                            switch (i) {
                                                                case 82:
                                                                    this.LIZIZ.i0 = j;
                                                                    break;
                                                                case 83:
                                                                    this.LIZIZ.h0 = j;
                                                                    break;
                                                                case 84:
                                                                    this.LIZIZ.j0 = j;
                                                                    break;
                                                                case 85:
                                                                    this.LIZIZ.k0 = j;
                                                                    break;
                                                                default:
                                                                    switch (i) {
                                                                        case 105:
                                                                            ((HashMap) this.LIZIZ.M).put("gs_select_begin", Long.valueOf(j));
                                                                            break;
                                                                        case 106:
                                                                            ((HashMap) this.LIZIZ.M).put("gs_select_end", Long.valueOf(j));
                                                                            break;
                                                                        case 107:
                                                                            ((HashMap) this.LIZIZ.M).put("gs_on_before_begin", Long.valueOf(j));
                                                                            break;
                                                                        case 108:
                                                                            ((HashMap) this.LIZIZ.M).put("gs_on_before_end", Long.valueOf(j));
                                                                            break;
                                                                        case 109:
                                                                            ((HashMap) this.LIZIZ.M).put("gs_on_after_begin", Long.valueOf(j));
                                                                            break;
                                                                        case 110:
                                                                            ((HashMap) this.LIZIZ.M).put("gs_on_after_end", Long.valueOf(j));
                                                                            break;
                                                                        default:
                                                                            switch (i) {
                                                                                case 120:
                                                                                    this.LIZIZ.LJIIZILJ = j;
                                                                                    break;
                                                                                case BuildConfig.VERSION_CODE /* 121 */:
                                                                                    this.LIZIZ.LJIJ = j;
                                                                                    break;
                                                                                case 122:
                                                                                    this.LIZIZ.LJIJI = j;
                                                                                    break;
                                                                                case 123:
                                                                                    this.LIZIZ.LJIJJ = j;
                                                                                    break;
                                                                                case 124:
                                                                                    this.LIZIZ.LJIJJLI = j;
                                                                                    break;
                                                                                case 125:
                                                                                    this.LIZIZ.LJIL = j;
                                                                                    break;
                                                                            }
                                                                    }
                                                            }
                                                    }
                                                    return;
                                                }
                                                ((ConcurrentHashMap) this.LIZIZ.N).put("bad", Long.valueOf(j));
                                                return;
                                            }
                                            ((ConcurrentHashMap) this.LIZIZ.N).put("bbd", Long.valueOf(j));
                                            return;
                                        }
                                        this.LIZIZ.e = j;
                                        C2378291Hwe c2378291Hwe = this.LJ;
                                        if (c2378291Hwe == null) {
                                            return;
                                        }
                                        c2378291Hwe.LJIIIIZZ = j;
                                        return;
                                    }
                                    this.LIZIZ.d = j;
                                    C2378291Hwe c2378291Hwe2 = this.LJ;
                                    if (c2378291Hwe2 == null) {
                                        return;
                                    }
                                    c2378291Hwe2.LJII = j;
                                    return;
                                }
                                this.LIZIZ.LJJIII = j;
                                return;
                            }
                            this.LIZIZ.LJJLIIIJLLLLLLLZ = j;
                            return;
                        }
                        this.LLILLIZIL = j;
                        return;
                    }
                    ((HashMap) this.LIZIZ.M).put("gs_speed", Long.valueOf(j));
                    return;
                }
                ((HashMap) this.LIZIZ.M).put("gs_bitrate", Long.valueOf(j));
                return;
            }
            this.LJJLIIIJJIZ = j;
            return;
        }
        this.LJJLIIIJJI = j;
    }

    public final void LJJZZI(int i, int i2) {
        C2378311Hwg c2378311Hwg;
        int iLJIIIZ;
        if (i != 54) {
            if (i != 55) {
                if (i != 59) {
                    if (i != 60) {
                        if (i != 111) {
                            boolean z = true;
                            if (i != 112) {
                                if (i != 126) {
                                    if (i != 127) {
                                        switch (i) {
                                            case 11:
                                                this.LJJZZI = i2;
                                                break;
                                            case 12:
                                                if (i2 != 1) {
                                                    z = false;
                                                }
                                                this.LJJZZIII = z;
                                                break;
                                            case 13:
                                                if (i2 != 1) {
                                                    z = false;
                                                }
                                                this.LJL = z;
                                                break;
                                            case 14:
                                                this.LJLI = i2;
                                                break;
                                            default:
                                                switch (i) {
                                                    case 16:
                                                        this.LJI.LJJIIJZLJL = i2;
                                                        break;
                                                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                        C2378401Hwp c2378401Hwp = this.LJIIJ;
                                                        if (c2378401Hwp != null && i2 > 0) {
                                                            c2378401Hwp.LIZLLL = i2;
                                                            break;
                                                        }
                                                        break;
                                                    case 18:
                                                        if (i2 != 0) {
                                                            this.LJLJJLL = true;
                                                            C2378401Hwp c2378401Hwp2 = this.LJIIJ;
                                                            if (c2378401Hwp2 != null) {
                                                                if (Math.random() > c2378401Hwp2.LIZIZ) {
                                                                    c2378401Hwp2.LIZJ = false;
                                                                    break;
                                                                } else {
                                                                    c2378401Hwp2.LIZJ = true;
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            this.LJLJJLL = false;
                                                            C2378401Hwp c2378401Hwp3 = this.LJIIJ;
                                                            if (c2378401Hwp3 != null) {
                                                                c2378401Hwp3.LJFF();
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    case 19:
                                                        C2378401Hwp c2378401Hwp4 = this.LJIIJ;
                                                        if (c2378401Hwp4 != null && i2 > 0) {
                                                            c2378401Hwp4.LIZ = i2;
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                                                this.LJLLI = i2;
                                                                break;
                                                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                                this.LJLLILLLL = i2;
                                                                break;
                                                            case 24:
                                                                this.LJJLIL = i2;
                                                                break;
                                                            case MotionEventCompat.AXIS_TILT /* 25 */:
                                                                this.LJJLJ = i2;
                                                                break;
                                                            case 26:
                                                                this.LLILLJJLI.LIZ = i2;
                                                                break;
                                                            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                                                this.LLILLJJLI.LIZIZ = i2;
                                                                break;
                                                            default:
                                                                if (i != 62) {
                                                                    if (i != 100) {
                                                                        if (i != 102) {
                                                                            if (i != 104) {
                                                                                if (i != 155) {
                                                                                    if (i != 191) {
                                                                                        if (i != 194) {
                                                                                            if (i != 195) {
                                                                                                switch (i) {
                                                                                                    case 29:
                                                                                                        this.LLILLJJLI.LIZJ = i2;
                                                                                                        break;
                                                                                                    case 30:
                                                                                                        this.LLILLJJLI.LJ = i2;
                                                                                                        break;
                                                                                                    case 31:
                                                                                                        this.LLILLJJLI.LJFF = i2;
                                                                                                        break;
                                                                                                    case 32:
                                                                                                        this.LLILLJJLI.LJI = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                                                                                        this.LLILLJJLI.LJII = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                                                                                        this.LLILLJJLI.LJIIIIZZ = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                                                                                        this.LLILLJJLI.LJIIIZ = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                                                                                        this.LLILLJJLI.LJIIJ = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                                                                                        this.LLILLJJLI.LJIIJJI = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                                                                                        this.LLILLJJLI.LJIIL = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                                                                                        this.LLILLJJLI.LJIILIIL = i2;
                                                                                                        break;
                                                                                                    case 40:
                                                                                                        this.LLILLJJLI.LJIILJJIL = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                                                                                        this.LLILLJJLI.LJIILL = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                                                                                        this.LLILLJJLI.LJIILLIIL = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                                                                                        this.LLILLJJLI.LJIIZILJ = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                                                                                        this.LLILLJJLI.LJIJ = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                                                                                                        HashMap map = new HashMap(3);
                                                                                                        InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
                                                                                                        if (interfaceC2378251Hwa != null) {
                                                                                                            iLJIIIZ = interfaceC2378251Hwa.LJIIIZ(67);
                                                                                                        } else {
                                                                                                            iLJIIIZ = -1;
                                                                                                        }
                                                                                                        map.put("s", Integer.valueOf(i2));
                                                                                                        map.put("p", Integer.valueOf(iLJIIIZ));
                                                                                                        map.put("t", Long.valueOf(System.currentTimeMillis()));
                                                                                                        C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), this.LLIZ);
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                                                                                        this.LLIIJLIL = i2;
                                                                                                        break;
                                                                                                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                                                                        this.LLIIIZ = i2;
                                                                                                        break;
                                                                                                    case 48:
                                                                                                        this.LLIIJI = i2;
                                                                                                        break;
                                                                                                    case 49:
                                                                                                        this.LLIIIJ = i2;
                                                                                                        break;
                                                                                                    case 50:
                                                                                                        this.LLIIIL = i2;
                                                                                                        break;
                                                                                                    default:
                                                                                                        switch (i) {
                                                                                                            case 132:
                                                                                                                this.LLJJJ = i2;
                                                                                                                break;
                                                                                                            case 133:
                                                                                                                ((ConcurrentHashMap) this.LIZIZ.N).put("ess", Integer.valueOf(i2));
                                                                                                                this.LLILLJJLI.LJJIIJ = i2;
                                                                                                                break;
                                                                                                            case 134:
                                                                                                                ((ConcurrentHashMap) this.LIZIZ.N).put("eas", Integer.valueOf(i2));
                                                                                                                break;
                                                                                                            default:
                                                                                                                switch (i) {
                                                                                                                    case 138:
                                                                                                                        ((ConcurrentHashMap) this.LIZIZ.N).put("ss", Integer.valueOf(i2));
                                                                                                                        break;
                                                                                                                    case 139:
                                                                                                                        ((ConcurrentHashMap) this.LIZIZ.N).put("sfr", Integer.valueOf(i2));
                                                                                                                        break;
                                                                                                                    case 140:
                                                                                                                        ((ConcurrentHashMap) this.LIZIZ.N).put("sm", Integer.valueOf(i2));
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        switch (i) {
                                                                                                                            case 142:
                                                                                                                                this.LIZIZ.Q0 = i2;
                                                                                                                                break;
                                                                                                                            case 143:
                                                                                                                                this.LLIL = i2;
                                                                                                                                break;
                                                                                                                            case 144:
                                                                                                                                this.LLILII = i2;
                                                                                                                                break;
                                                                                                                            case 145:
                                                                                                                                this.LLILIL = i2;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                switch (i) {
                                                                                                                                    case 148:
                                                                                                                                        ((ConcurrentHashMap) this.LIZIZ.N).put("srs", Integer.valueOf(i2));
                                                                                                                                        break;
                                                                                                                                    case 149:
                                                                                                                                        ((ConcurrentHashMap) this.LIZIZ.N).put("sut", Integer.valueOf(i2));
                                                                                                                                        break;
                                                                                                                                    case 150:
                                                                                                                                        ((ConcurrentHashMap) this.LIZIZ.N).put("so", Integer.valueOf(i2));
                                                                                                                                        break;
                                                                                                                                    default:
                                                                                                                                        switch (i) {
                                                                                                                                            case 172:
                                                                                                                                                C2378391Hwo c2378391Hwo = this.LIZIZ;
                                                                                                                                                if (i2 != 1) {
                                                                                                                                                    z = false;
                                                                                                                                                }
                                                                                                                                                c2378391Hwo.J1 = z;
                                                                                                                                                break;
                                                                                                                                            case 173:
                                                                                                                                                this.LIZIZ.K1 = i2;
                                                                                                                                                break;
                                                                                                                                            case 174:
                                                                                                                                                this.LIZIZ.L1 = i2;
                                                                                                                                                break;
                                                                                                                                            case 175:
                                                                                                                                                this.LIZIZ.M1 = i2;
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                switch (i) {
                                                                                                                                                    case 177:
                                                                                                                                                        if (i2 <= 0) {
                                                                                                                                                            z = false;
                                                                                                                                                        }
                                                                                                                                                        this.LJLJJL = z;
                                                                                                                                                        break;
                                                                                                                                                    case 178:
                                                                                                                                                        this.LIZIZ.N1 = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 179:
                                                                                                                                                        this.LIZIZ.P1 = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 180:
                                                                                                                                                        this.LIZIZ.O1 = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 181:
                                                                                                                                                        this.LIZIZ.LLLILZJ = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 182:
                                                                                                                                                        this.LIZIZ.LLLIZZ = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 183:
                                                                                                                                                        this.LIZIZ.LLLILZLLLI = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 184:
                                                                                                                                                        this.LLI.LIZ = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 185:
                                                                                                                                                        this.LLI.LIZIZ = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 186:
                                                                                                                                                        this.LLI.LIZJ = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 187:
                                                                                                                                                        this.LLI.LIZLLL = i2;
                                                                                                                                                        break;
                                                                                                                                                    case 188:
                                                                                                                                                        C2378391Hwo c2378391Hwo2 = this.LIZIZ;
                                                                                                                                                        if (c2378391Hwo2 != null) {
                                                                                                                                                            c2378391Hwo2.R1 = i2;
                                                                                                                                                            break;
                                                                                                                                                        }
                                                                                                                                                        break;
                                                                                                                                                    default:
                                                                                                                                                        switch (i) {
                                                                                                                                                            case 79:
                                                                                                                                                                this.LJLIIIL = i2;
                                                                                                                                                                break;
                                                                                                                                                            case 80:
                                                                                                                                                                this.LJLIL = i2;
                                                                                                                                                                break;
                                                                                                                                                            case 81:
                                                                                                                                                                this.LJLILLLLZI = i2;
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                switch (i) {
                                                                                                                                                                    case 89:
                                                                                                                                                                        this.LIZIZ.l0 = i2;
                                                                                                                                                                        break;
                                                                                                                                                                    case 90:
                                                                                                                                                                        if (i2 > 0) {
                                                                                                                                                                            C2378461Hwv c2378461Hwv = this.LLILLJJLI;
                                                                                                                                                                            c2378461Hwv.LJIJI = i2 | c2378461Hwv.LJIJI;
                                                                                                                                                                            break;
                                                                                                                                                                        }
                                                                                                                                                                        break;
                                                                                                                                                                    case 91:
                                                                                                                                                                        this.LLILLJJLI.LJIJJ = i2;
                                                                                                                                                                        break;
                                                                                                                                                                    case 92:
                                                                                                                                                                        if (i2 > 0) {
                                                                                                                                                                            this.LLILLJJLI.LJIJJLI = i2;
                                                                                                                                                                            break;
                                                                                                                                                                        }
                                                                                                                                                                        break;
                                                                                                                                                                    case 93:
                                                                                                                                                                        this.LLILLJJLI.LJIL = i2;
                                                                                                                                                                        break;
                                                                                                                                                                    case 94:
                                                                                                                                                                        this.LLILLJJLI.LJJ = i2;
                                                                                                                                                                        break;
                                                                                                                                                                    case 95:
                                                                                                                                                                        this.LLII = i2;
                                                                                                                                                                        break;
                                                                                                                                                                    case BalanceExecutionNormalHighType0.ID /* 96 */:
                                                                                                                                                                        this.LLILLJJLI.LJJIFFI = i2;
                                                                                                                                                                        break;
                                                                                                                                                                    case 97:
                                                                                                                                                                        this.LLILLJJLI.LJJII = i2;
                                                                                                                                                                        break;
                                                                                                                                                                }
                                                                                                                                                        }
                                                                                                                                                }
                                                                                                                                        }
                                                                                                                                }
                                                                                                                        }
                                                                                                                }
                                                                                                        }
                                                                                                }
                                                                                            } else {
                                                                                                this.LJLIIL = i2;
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            C2378391Hwo c2378391Hwo3 = this.LIZIZ;
                                                                                            if (i2 != 1) {
                                                                                                z = false;
                                                                                            }
                                                                                            c2378391Hwo3.p = z;
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        C2378501Hwz c2378501Hwz = this.LL;
                                                                                        c2378501Hwz.getClass();
                                                                                        StringBuilder sb = StringBuilderCache.get();
                                                                                        sb.append("setSrModelDownLoadErrorCode:");
                                                                                        sb.append(i2);
                                                                                        TTVideoEngineLog.i("SRModelDownloadMonitor", StringBuilderCache.release(sb));
                                                                                        c2378501Hwz.LIZJ = i2;
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    C2378301Hwf c2378301Hwf = this.LIZLLL;
                                                                                    if (c2378301Hwf != null && (c2378311Hwg = c2378301Hwf.LIZJ) != null) {
                                                                                        c2378311Hwg.LJIJI = i2;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                ((HashMap) this.LIZIZ.M).put("gs_error", Integer.valueOf(i2));
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            ((HashMap) this.LIZIZ.M).put("gs_reason", Integer.valueOf(i2));
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        this.LLFII = i2;
                                                                        C2378301Hwf c2378301Hwf2 = this.LIZLLL;
                                                                        if (c2378301Hwf2 != null) {
                                                                            if ((i2 & 1) == 0) {
                                                                                z = false;
                                                                            }
                                                                            c2378301Hwf2.LJII = z;
                                                                            break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    this.LJJLIIIJLLLLLLLZ = i2;
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                }
                                        }
                                        return;
                                    }
                                    this.LLILLJJLI.LJJIII = i2;
                                    return;
                                }
                                C2378241HwZ c2378241HwZ = this.LJI;
                                if (i2 != 1) {
                                    z = false;
                                }
                                c2378241HwZ.LJJJZ = z;
                                return;
                            }
                            C2378241HwZ c2378241HwZ2 = this.LJI;
                            if (i2 != 1) {
                                z = false;
                            }
                            c2378241HwZ2.LJJJLZIJ = z;
                            return;
                        }
                        this.LIZIZ.H0 = i2;
                        return;
                    }
                    this.LJJLIIIJLJLI = i2;
                    return;
                }
                this.LJJLIIIJL = i2;
                return;
            }
            this.LLILLJJLI.LJJI = i2;
            return;
        }
        this.LLILLJJLI.LIZLLL = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r20, int r21) {
        /*
            Method dump skipped, instructions count: 1055
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2378381Hwn.LIZIZ(int, int):void");
    }

    public final void LJJIJIIJIL(String str, int i, Error error) {
        HashMap map = new HashMap();
        if (error != null) {
            map = error.toMap();
        }
        map.put("result", Integer.valueOf(i));
        if (str != null) {
            map.put("filehash", str);
        }
        C0HKT.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), 2, this.LJIILL);
        if (i != 0) {
            this.LIZIZ.Q0 = 3;
        }
    }

    public final void LL(String str, String str2, boolean z) {
        long jLJIIIZ;
        C2378301Hwf c2378301Hwf;
        if (z) {
            if (this.LJJLI == 4 && (c2378301Hwf = this.LIZLLL) != null) {
                c2378301Hwf.LIZ(0, "switch");
            }
            if (this.LJJLI == 3) {
                this.LIZJ.LIZIZ("switch");
                this.LIZIZ.LLJLILLLLZIIL = System.currentTimeMillis();
            }
        }
        if (this.LLJILJILJ) {
            InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
            if (interfaceC2378251Hwa != null) {
                jLJIIIZ = interfaceC2378251Hwa.LJIIIZ(67);
            } else {
                jLJIIIZ = -1;
            }
            C2378291Hwe c2378291Hwe = this.LJ;
            if (c2378291Hwe != null) {
                c2378291Hwe.LIZ((int) jLJIIIZ, "switch");
            }
            this.LLJILJILJ = false;
        }
        this.LIZIZ.LJJIIZ = System.currentTimeMillis();
        if (!str.equals(str2)) {
            this.LJJJJZ++;
        }
        this.LJI.LIZJ(str, str2);
        C2378391Hwo c2378391Hwo = this.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.LLJLL = System.currentTimeMillis();
        }
        if (z) {
            LJIIL(-2005, true);
        }
    }

    public final void LJJJLZIJ(int i, int i2, boolean z) {
        C2378301Hwf c2378301Hwf;
        if (!this.LJIIJJI) {
            if (!z) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.LJJLI == 3) {
                    this.LIZJ.LIZIZ("seek");
                    this.LIZIZ.LLJLILLLLZIIL = jCurrentTimeMillis;
                }
                if (this.LJJLI == 4 && (c2378301Hwf = this.LIZLLL) != null) {
                    c2378301Hwf.LIZ(0, "seek");
                }
                int i3 = this.LJJJJZI + 1;
                this.LJJJJZI = i3;
                this.LJJLI = 4;
                C2378301Hwf c2378301Hwf2 = this.LIZLLL;
                if (c2378301Hwf2 != null) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("brian beginSeek from ");
                        sb.append(i);
                        sb.append(" to ");
                        sb.append(i2);
                        TTVideoEngineLog.d("VideoEventOneOpera", StringBuilderCache.release(sb));
                    }
                    c2378301Hwf2.LIZJ.LJFF = System.currentTimeMillis();
                    C2378311Hwg c2378311Hwg = c2378301Hwf2.LIZJ;
                    c2378311Hwg.LIZ = "seek";
                    c2378311Hwg.LIZIZ = Integer.toString(i);
                    c2378301Hwf2.LIZJ.LIZJ = Integer.toString(i2);
                    C2378311Hwg c2378311Hwg2 = c2378301Hwf2.LIZJ;
                    c2378311Hwg2.LIZLLL = 0L;
                    c2378311Hwg2.LJIILIIL = i3;
                    C2378241HwZ c2378241HwZ = c2378301Hwf2.LIZ;
                    if (c2378241HwZ != null) {
                        c2378311Hwg2.LJIILJJIL = c2378241HwZ.LJJJ;
                        c2378311Hwg2.LJIILLIIL = c2378241HwZ.LJJJI;
                        InterfaceC2378251Hwa interfaceC2378251Hwa = c2378241HwZ.LIZ;
                        if (interfaceC2378251Hwa != null) {
                            c2378311Hwg2.LJIIJJI = interfaceC2378251Hwa.LIZIZ(105);
                            c2378301Hwf2.LIZJ.LJIIL = c2378301Hwf2.LIZ.LIZ.LIZIZ(104);
                        }
                    }
                    C2378301Hwf c2378301Hwf3 = this.LIZLLL;
                    C2378391Hwo c2378391Hwo = this.LIZIZ;
                    c2378301Hwf3.LIZLLL = c2378391Hwo.LLJLIL;
                    c2378301Hwf3.LJ = c2378391Hwo.LLJLILLLLZIIL;
                }
                this.LJJJLZIJ = jCurrentTimeMillis;
                C2378391Hwo c2378391Hwo2 = this.LIZIZ;
                if (c2378391Hwo2 != null) {
                    c2378391Hwo2.LLJJLIIIJLLLLLLLZ = jCurrentTimeMillis;
                    c2378391Hwo2.LLJLLL = i2;
                }
                this.LJJJLZIJ = SystemClock.elapsedRealtime();
                if (this.LLJILJILJ) {
                    C2378291Hwe c2378291Hwe = this.LJ;
                    if (c2378291Hwe != null) {
                        c2378291Hwe.LIZ(i, "seek");
                    }
                    this.LLJILJILJ = false;
                }
            }
            LJIIL(-2002, true);
        }
    }

    public C2378381Hwn(Context context, C469360ILz c469360ILz, C0IO8 c0io8) {
        this.LLJJJJJIL = null;
        this.LIZ = c469360ILz;
        this.LJI = new C2378241HwZ(c469360ILz, this.LJLJJI, context);
        if (LLL != 1 || !PlayerSettingCenter.getEventDegradeForColdBoot()) {
            this.LIZLLL = new C2378301Hwf(this.LJI);
        }
        if (!PlayerSettingCenter.getDisableUnnecessaryEvent()) {
            this.LJIIJ = new C2378401Hwp(this.LJI);
        }
        this.LIZJ = new C2378261Hwb(this.LJI, this.LIZLLL);
        this.LJ = new C2378291Hwe(this.LJI);
        this.LJFF = new C2378281Hwd(this.LJI);
        this.LJII = new C2378481Hwx(this.LJI);
        this.LLFF = C2185631AZa.LIZ(context);
        this.LLILLJJLI = new C2378461Hwv();
        this.LJIILJJIL = new ArrayList();
        this.LJIILL = new ArrayList<>();
        this.LJIILLIIL = new ArrayList();
        this.LJIIZILJ = new ArrayList();
        this.LJIJ = new ArrayList();
        this.LJIIJJI = true;
        this.LJJLIIIIJ = context;
        this.LJIIIIZZ = c0io8;
        this.LJIIIZ = new C469480IMl(c0io8);
        this.LJLLLLLL = new C0IMW();
        this.LJLZ = new C1095070eUg();
        this.LJZ = new C0HKP(context);
        this.LJZI = new C0HUG();
        this.LLJJJJJIL = new ArrayList<>();
        this.LLFFF = new C440260H8b();
        this.LLJZIJLIL = new C2378411Hwq();
        this.LLI = new C2378511Hx0();
        this.LL = new C2378501Hwz();
        this.LJZL = new C469170ILg();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIZ(com.ss.ttvideoengine.utils.Error r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2378381Hwn.LJJIZ(com.ss.ttvideoengine.utils.Error, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.1Hmr] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0IT2, java.util.TimerTask] */
    public final void LJIJJ(long j, String str, String str2) {
        C2378401Hwp c2378401Hwp;
        int iLIZIZ;
        String strLJ;
        this.LJJLI = 1;
        C2378241HwZ c2378241HwZ = this.LJI;
        c2378241HwZ.LJJI = str;
        c2378241HwZ.LIZLLL = str2;
        int iOptInt = 0;
        if (!PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
            InterfaceC2378251Hwa interfaceC2378251Hwa = c2378241HwZ.LIZ;
            if (interfaceC2378251Hwa != null) {
                strLJ = interfaceC2378251Hwa.LJ(139);
            } else {
                strLJ = null;
            }
            if (TextUtils.isEmpty(strLJ)) {
                c2378241HwZ.LJIILL = C0HKR.LIZIZ(c2378241HwZ.LIZLLL);
                c2378241HwZ.LJJL = false;
            } else {
                c2378241HwZ.LJIILL = strLJ;
                c2378241HwZ.LJJL = true;
            }
            c2378241HwZ.LJJJJJL = c2378241HwZ.LJIILL;
        }
        if (TextUtils.isEmpty(C2378241HwZ.LJLILLLLZI)) {
            C2378241HwZ.LJLILLLLZI = C0HKR.LIZ(c2378241HwZ.LIZLLL);
        }
        if (!TTVideoEngine.sColdStartOptimize || LLL == 0) {
            this.LJI.LJIIJ();
        }
        if (this.LJLI == 1) {
            this.LJJLL = j;
        }
        if (this.LJJZ <= 0) {
            this.LJJZ = j;
            C2378241HwZ c2378241HwZ2 = this.LJI;
            if (c2378241HwZ2.LJJJZ) {
                double dLJ = c2378241HwZ2.LJ();
                double dLJFF = this.LJI.LJFF();
                if (dLJ > 0.0d && dLJFF > 0.0d) {
                    C2378391Hwo c2378391Hwo = this.LIZIZ;
                    c2378391Hwo.I0 = dLJ;
                    c2378391Hwo.K0 = dLJFF;
                } else {
                    final C2378391Hwo c2378391Hwo2 = this.LIZIZ;
                    final C2378241HwZ c2378241HwZ3 = this.LJI;
                    C1C7B.LIZ(new Runnable(c2378241HwZ3, c2378391Hwo2) { // from class: X.1Hlb
                        public CallbackRunnable _d_p;
                        public final WeakReference<C2378391Hwo> a;
                        public final WeakReference<C2378241HwZ> b;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2371421HlZ c2371421HlZLJII;
                            C2378391Hwo c2378391Hwo3 = this.a.get();
                            C2378241HwZ c2378241HwZ4 = this.b.get();
                            if (c2378391Hwo3 != null && c2378241HwZ4 != null && (c2371421HlZLJII = c2378241HwZ4.LJII()) != null) {
                                double d = c2371421HlZLJII.LIZ;
                                double d2 = 1.401298464324817E-45d;
                                if (d <= 0.0d) {
                                    d = 1.401298464324817E-45d;
                                }
                                c2378391Hwo3.I0 = d;
                                double d3 = c2371421HlZLJII.LIZIZ;
                                if (d3 > 0.0d) {
                                    d2 = d3;
                                }
                                c2378391Hwo3.K0 = d2;
                            }
                        }

                        {
                            this.a = new WeakReference<>(c2378391Hwo2);
                            this.b = new WeakReference<>(c2378241HwZ3);
                        }
                    }, false);
                }
                HashMap<String, Object> mapLJI = this.LJI.LJI();
                if (mapLJI != null) {
                    this.LLJI.add(mapLJI.get("power"));
                    this.LLJIJIL.add(mapLJI.get("isCharging"));
                }
            }
            if (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 2L) && (iLIZIZ = C2371431Hla.LIZIZ(this.LJJLIIIIJ)) >= 0) {
                this.LIZIZ.M0 = iLIZIZ;
            }
        }
        this.LJIIJJI = true;
        if (!PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
            this.LIZIZ.LLJZIJLIL = this.LJI.LJIILL;
        }
        if (this.LJLI == 1) {
            this.LIZIZ.LJJIFFI = j;
        } else {
            this.LIZIZ.LJJIFFI = -2147483648L;
        }
        C2378391Hwo c2378391Hwo3 = this.LIZIZ;
        c2378391Hwo3.LJJII = -2147483648L;
        c2378391Hwo3.LJJLIIIJL = -2147483648L;
        c2378391Hwo3.LJJLIIIJLJLI = -2147483648L;
        c2378391Hwo3.LJJLIIJ = -2147483648L;
        c2378391Hwo3.LJJLIL = -2147483648L;
        c2378391Hwo3.LJJLJ = -2147483648L;
        c2378391Hwo3.LJJLJLI = -2147483648L;
        c2378391Hwo3.LJJLL = -2147483648L;
        c2378391Hwo3.LJJZ = -2147483648L;
        c2378391Hwo3.LJJZZI = -2147483648L;
        c2378391Hwo3.LJJZZIII = -2147483648L;
        c2378391Hwo3.LJLJJI = -2147483648L;
        c2378391Hwo3.LJLJJLL = -2147483648L;
        c2378391Hwo3.LJLJJL = -2147483648L;
        c2378391Hwo3.LJLJL = -2147483648L;
        c2378391Hwo3.LLJJLIIIJLLLLLLLZ = -2147483648L;
        c2378391Hwo3.LLJL = -2147483648L;
        c2378391Hwo3.LLJLIL = -2147483648L;
        c2378391Hwo3.LLJLILLLLZIIL = -2147483648L;
        c2378391Hwo3.LLJLL = -2147483648L;
        c2378391Hwo3.LLJLLIL = -2147483648L;
        c2378391Hwo3.LLJLLL = Integer.MIN_VALUE;
        c2378391Hwo3.E0 = this.LJLJI;
        C2378411Hwq c2378411Hwq = this.LLJZIJLIL;
        if (!((HashMap) c2378411Hwq.LIZ).isEmpty()) {
            c2378411Hwq.LIZ = new HashMap();
        }
        if (!this.LJLJI) {
            this.LJLJI = true;
        }
        if (this.LJI.LJJII.equals("vid")) {
            LJIIL(-1002, true);
        } else if (this.LJI.LJJII.equals("local_url")) {
            LJIIL(-1005, true);
        } else {
            int i = this.LIZIZ.LLLIIIL;
            if (i == 0) {
                LJIIL(-1003, true);
            } else if (i == 1) {
                LJIIL(-1005, true);
            }
        }
        if (this.LJLJJLL && (c2378401Hwp = this.LJIIJ) != null) {
            if (Math.random() > c2378401Hwp.LIZIZ) {
                c2378401Hwp.LIZJ = false;
            } else {
                c2378401Hwp.LIZJ = true;
            }
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("netlevel interval:");
            sb.append(this.LJLLI);
            sb.append(", max count:");
            sb.append(this.LJLLILLLL);
            TTVideoEngineLog.i("VideoEventLoggerV2", StringBuilderCache.release(sb));
        }
        if (this.LJLLI > 0 && this.LJLJLLL == null) {
            final C2372211Hmq c2372211Hmq = C0IT3.LIZ().LIZ;
            int i2 = this.LJLLI;
            c2372211Hmq.getClass();
            if (i2 >= 0) {
                if (i2 < 500) {
                    i2 = LivePhotoEditExperiments.DEFAULT;
                }
                c2372211Hmq.LJIIIIZZ = i2;
            }
            int i3 = this.LJLLILLLL;
            if (i3 >= 0) {
                if (i3 < 10) {
                    i3 = 10;
                }
                c2372211Hmq.LJII = i3;
            }
            this.LJLJLLL = new TransmitTimerTask() { // from class: X.1Hmr
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public final void LIZIZ() {
                    int networkRttMs;
                    C2378381Hwn c2378381Hwn;
                    float f;
                    List arrayList;
                    C445690HSy c445690HSy;
                    C2378381Hwn c2378381Hwn2 = this.b;
                    C2378241HwZ c2378241HwZ4 = c2378381Hwn2.LJI;
                    C2378391Hwo c2378391Hwo4 = c2378381Hwn2.LIZIZ;
                    C2372211Hmq c2372211Hmq2 = C0IT3.LIZ().LIZ;
                    InterfaceC20052713Ri interfaceC20052713Ri = C0IT3.LIZ().LIZ.LJ;
                    int networkType = -1;
                    if (interfaceC20052713Ri != null) {
                        networkRttMs = ((C20051913Ra) interfaceC20052713Ri).LIZ.LJIJJ.getNetworkRttMs();
                    } else {
                        networkRttMs = -1;
                    }
                    String strLJIIIZ = C2378241HwZ.LJIIIZ();
                    String str3 = "unknown";
                    if (!C2378241HwZ.LJLIIIL.equals("unknown")) {
                        if (C2378241HwZ.LJLIIL.equals("unknown") && (c445690HSy = C2378241HwZ.LJLIL) != null) {
                            C2378241HwZ.LJLIIL = C2378241HwZ.LIZ(c445690HSy.LIZIZ);
                        }
                        str3 = C2378241HwZ.LJLIIL;
                    }
                    if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                        int iLIZIZ2 = c2378241HwZ4.LJJJI;
                        String str4 = c2378241HwZ4.LJIL;
                        if (iLIZIZ2 < 0) {
                            iLIZIZ2 = (int) this.b.LIZ.LIZIZ(75);
                        }
                        if (iLIZIZ2 > 0) {
                            LIZ(c2378391Hwo4.z, c2378391Hwo4.E, Integer.valueOf(iLIZIZ2));
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            LIZ(c2378391Hwo4.y, c2378391Hwo4.E, str4);
                        }
                        if (c2378391Hwo4.A.isEmpty()) {
                            c2378391Hwo4.A.addAll(c2372211Hmq2.LIZ(c2372211Hmq2.LIZ));
                        }
                        int size = c2378391Hwo4.A.size();
                        if (size >= this.b.LJLLILLLL && size > 0) {
                            c2378391Hwo4.A.remove(0);
                        }
                        InterfaceC20052713Ri interfaceC20052713Ri2 = C0IT3.LIZ().LIZ.LJ;
                        if (interfaceC20052713Ri2 != null) {
                            networkType = ((C20051913Ra) interfaceC20052713Ri2).LIZ.LJIJJ.getNetworkType();
                        }
                        c2378391Hwo4.A.add(Integer.valueOf(networkType));
                    }
                    if (c2378391Hwo4.B.isEmpty()) {
                        c2378391Hwo4.B.addAll(c2372211Hmq2.LIZ(c2372211Hmq2.LIZIZ));
                    }
                    if (c2378391Hwo4.x.isEmpty()) {
                        ArrayList<Float> arrayList2 = c2378391Hwo4.x;
                        c2372211Hmq2.getClass();
                        try {
                            arrayList = c2372211Hmq2.LIZ(new ArrayList(c2372211Hmq2.LIZLLL.values()));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.por.net34", "gnet1spe1hisd", "java/lang/Exception", ProfileManager.VERSION);
                            arrayList = new ArrayList();
                        }
                        arrayList2.addAll(arrayList);
                    }
                    int size2 = c2378391Hwo4.B.size();
                    if (size2 >= this.b.LJLLILLLL && size2 > 0) {
                        c2378391Hwo4.B.remove(0);
                    }
                    c2378391Hwo4.B.add(Integer.valueOf(networkRttMs));
                    synchronized ("VideoEventLoggerV2") {
                        c2378381Hwn = this.b;
                        long j2 = c2378381Hwn.LJLLLL;
                        if (j2 > 0) {
                            f = ((c2378381Hwn.LJLLL * 8) * 1000.0f) / j2;
                        } else {
                            f = -1.0f;
                        }
                        c2378381Hwn.LJLLLL = 0L;
                        c2378381Hwn.LJLLL = 0L;
                    }
                    if (f > 0.0f || !c2378381Hwn.LJLJJL) {
                        int size3 = c2378391Hwo4.x.size();
                        if (size3 >= this.b.LJLLILLLL && size3 > 0) {
                            c2378391Hwo4.x.remove(0);
                        }
                        c2378391Hwo4.x.add(Float.valueOf(f));
                    }
                    c2372211Hmq2.getClass();
                    try {
                        Map<Long, Float> map = c2372211Hmq2.LIZLLL;
                        if (map != Collections.EMPTY_MAP) {
                            if (map.size() > c2372211Hmq2.LJII) {
                                c2372211Hmq2.LIZLLL.remove(c2372211Hmq2.LIZLLL.keySet().iterator().next());
                            }
                            c2372211Hmq2.LIZLLL.put(Long.valueOf(System.currentTimeMillis()), Float.valueOf(f));
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.tt.por.net34", "senet1spe1", "java/lang/Exception", ProfileManager.VERSION);
                        TTVideoEngineLog.e("NetworkPortraitData", e2.getMessage());
                    }
                    if (!TextUtils.isEmpty(strLJIIIZ)) {
                        LIZ(c2378391Hwo4.v, c2378391Hwo4.E, strLJIIIZ);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        LIZ(c2378391Hwo4.w, c2378391Hwo4.E, str3);
                    }
                    int size4 = c2378391Hwo4.C.size();
                    if (size4 >= this.b.LJLLILLLL && size4 > 0) {
                        c2378391Hwo4.C.remove(0);
                    }
                    float fLIZLLL = this.b.LJI.LIZLLL();
                    if (fLIZLLL != -1.0f) {
                        c2378391Hwo4.C.add(Float.valueOf(fLIZLLL));
                    }
                    c2378391Hwo4.E++;
                }

                public static void LIZ(LinkedHashMap linkedHashMap, int i4, Object obj) {
                    int size = linkedHashMap.size();
                    if (size > 0) {
                        if (!obj.equals(linkedHashMap.get(linkedHashMap.keySet().toArray()[size - 1]))) {
                            linkedHashMap.put(Integer.toString(i4), obj);
                            return;
                        }
                        return;
                    }
                    linkedHashMap.put(Integer.toString(i4), obj);
                }
            };
            c2372211Hmq.LIZJ();
            c2372211Hmq.LIZIZ(this.LJLJLLL, this.LJLLI);
            C2378391Hwo c2378391Hwo4 = this.LIZIZ;
            int i4 = this.LJLLI;
            c2378391Hwo4.D = i4;
            int i5 = i4 / 3;
            this.LJLLJ = i5;
            this.LJLLJ = Math.max(i5, CameraPositionSearchWaitTime.DEFAULT);
            synchronized ("VideoEventLoggerV2") {
                this.LJLLLL = 0L;
                this.LJLLL = 0L;
            }
            C0IT3.LIZ().getClass();
            this.LLD = new C0IPY();
            String str3 = this.LLF;
            if (str3 != null && !str3.isEmpty()) {
                this.LLD.LIZIZ = this.LLF;
                this.LLF = null;
            }
            JSONObject jSONObjectLIZLLL = C0IN3.LIZ.LIZLLL("net_quality");
            if (jSONObjectLIZLLL != null) {
                iOptInt = jSONObjectLIZLLL.optInt("calculate_interval");
            }
            if (this.LJLL == null && iOptInt > 0) {
                final C0IPY c0ipy = this.LLD;
                ?? r1 = new TransmitTimerTask(c2372211Hmq, c0ipy) { // from class: X.0IT2
                    public CallbackRunnable _d_p;
                    public final C2372211Hmq b;
                    public final C0IPZ c;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            LIZ();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }

                    public final void LIZ() {
                        ArrayList arrayList;
                        C2372211Hmq c2372211Hmq2 = this.b;
                        List<Integer> list = c2372211Hmq2.LIZ;
                        Map<Long, Float> map = c2372211Hmq2.LIZLLL;
                        if (map != null && !map.isEmpty()) {
                            arrayList = new ArrayList(c2372211Hmq2.LIZLLL.values());
                        } else {
                            arrayList = null;
                        }
                        C0IPZ c0ipz = this.c;
                        if (c0ipz != null && list != null && arrayList != null) {
                            C0IOV.LIZ.LJIIIZ().businessEvent(31213, String.valueOf(((C0IPY) c0ipz).LIZ(list, arrayList)));
                        }
                    }

                    {
                        this.b = c2372211Hmq;
                        this.c = c0ipy;
                    }
                };
                this.LJLL = r1;
                c2372211Hmq.LIZIZ(r1, iOptInt);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bitrate calculate interval: ");
                    sb2.append(iOptInt);
                    TTVideoEngineLog.d("VideoEventLoggerV2", StringBuilderCache.release(sb2));
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLFII(android.content.Context r11, X.C2378391Hwo r12, X.C2378241HwZ r13, X.C0IPZ r14) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2378381Hwn.LLFII(android.content.Context, X.1Hwo, X.1HwZ, X.0IPZ):void");
    }

    public final void LLFFF(String str, String str2, float f, float f2, float f3, float f4, long j, Map<String, String> map, Map<String, String> map2) {
        Map map3;
        C2378401Hwp c2378401Hwp = this.LJIIJ;
        if (c2378401Hwp != null && c2378401Hwp.LIZJ && c2378401Hwp.LJFF != null) {
            c2378401Hwp.LIZLLL();
            String strValueOf = String.valueOf(c2378401Hwp.LJFF.LJJLIIJ);
            if (c2378401Hwp.LJFF != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (map3 = c2378401Hwp.LJFF.LJJJJL) != null && !str.equals(GeckoXAdapter.INVALID_BUCKET_ID) && !str2.equals(GeckoXAdapter.INVALID_BUCKET_ID)) {
                Map map4 = (Map) ((HashMap) map3).get("fileKey");
                if (map4 == null) {
                    map4 = new HashMap();
                }
                for (Map.Entry entry : map4.entrySet()) {
                    if (((String) entry.getValue()).equals(str)) {
                        if (entry.getKey() == null || ((Integer) entry.getKey()).intValue() == 0) {
                            c2378401Hwp.LJ.LJIIJ.add(-1);
                        } else {
                            c2378401Hwp.LJ.LJIIJ.add(c2378401Hwp.LIZ((Integer) entry.getKey()));
                        }
                        c2378401Hwp.LJ.LJ.add(Integer.valueOf((int) j));
                        c2378401Hwp.LJ.LJFF.add(Float.valueOf(f));
                        c2378401Hwp.LJ.LJII.add(Float.valueOf(f3));
                        c2378401Hwp.LJ.LJIIIIZZ.add(strValueOf);
                        c2378401Hwp.LJ(0, map);
                    }
                    if (((String) entry.getValue()).equals(str2)) {
                        if (entry.getKey() == null || ((Integer) entry.getKey()).intValue() == 0) {
                            c2378401Hwp.LJ.LJJ.add(-1);
                        } else {
                            c2378401Hwp.LJ.LJJ.add(c2378401Hwp.LIZ((Integer) entry.getKey()));
                        }
                        c2378401Hwp.LJ.LJIIZILJ.add(Integer.valueOf((int) j));
                        c2378401Hwp.LJ.LJIJ.add(Float.valueOf(f2));
                        c2378401Hwp.LJ.LJIJJ.add(Float.valueOf(f4));
                        c2378401Hwp.LJ.LJIJJLI.add(strValueOf);
                        c2378401Hwp.LJ(1, map2);
                    }
                }
            }
            C2378441Hwt c2378441Hwt = c2378401Hwp.LJ;
            c2378441Hwt.LIZLLL++;
            c2378441Hwt.LJIILLIIL++;
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("brian video count:");
                sb.append(c2378401Hwp.LJ.LIZLLL);
                sb.append(",audio count:");
                sb.append(c2378401Hwp.LJ.LJIILLIIL);
                TTVideoEngineLog.d("VideoEventSampleRecord", StringBuilderCache.release(sb));
            }
            C2378441Hwt c2378441Hwt2 = c2378401Hwp.LJ;
            int i = c2378441Hwt2.LIZLLL;
            int i2 = c2378401Hwp.LIZ;
            if (i >= i2 || c2378441Hwt2.LJIILLIIL >= i2) {
                if (c2378441Hwt2.LJJIJ == 0) {
                    c2378401Hwp.LIZJ(0);
                } else {
                    c2378401Hwp.LIZIZ();
                }
            }
        }
    }
}
