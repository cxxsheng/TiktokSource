package X;

import android.text.TextUtils;
import androidx.arch.core.util.Function;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ad.splash.core.SplashAdRealtimeKVWrapper;
import com.ss.android.ad.splash.core.realtime.kv.SplashAdRealtimeRepertory;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18WS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WS {
    public static volatile C18WS LJ;
    public static volatile boolean LJFF;
    public long LIZ;
    public C18YD LIZIZ;
    public boolean LIZJ;
    public final List<Runnable> LIZLLL = Collections.synchronizedList(new ArrayList());

    public static C18WS LIZJ() {
        if (LJ == null) {
            synchronized (C18WS.class) {
                if (LJ == null) {
                    LJ = new C18WS();
                }
            }
        }
        return LJ;
    }

    public final int LIZ() {
        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leave interval : ");
        sb.append(C18W1.LIZIZ().LJ);
        sb.append(", splash_interval：");
        sb.append(C18W1.LIZIZ().LIZLLL);
        splashAdLogger.aLogI("SplashAdDisplayManager", StringBuilderCache.release(sb), 0L);
        C18WR c18wrLJII = C18WR.LJII();
        int i = c18wrLJII.LIZ.getInt("splash_ad_show_limit");
        if (i > 0 && c18wrLJII.LJIIL() >= i) {
            splashAdLogger.aLogI("SplashAdDisplayManager", "超过广告当日展示次数，不展示广告", 0L);
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - C18WZ.LIZLLL) < C18W1.LIZIZ().LJ) {
            splashAdLogger.aLogI("SplashAdDisplayManager", "不满足切后台时间，不展示广告", 0L);
            return 1;
        }
        if (Math.abs(jCurrentTimeMillis - this.LIZ) < C18W1.LIZIZ().LIZLLL) {
            splashAdLogger.aLogI("SplashAdDisplayManager", "不满足两次广告展示间隔，不展示广告", 0L);
            return 2;
        }
        return 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9 A[Catch: NumberFormatException -> 0x00d4, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x00d4, blocks: (B:16:0x0056, B:18:0x0077, B:20:0x007f, B:22:0x0082, B:23:0x009c, B:25:0x009f, B:27:0x00a4, B:33:0x00ba, B:36:0x00c9, B:32:0x00b7), top: B:62:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ed A[EDGE_INSN: B:65:0x00ed->B:41:0x00ed BREAK  A[LOOP:0: B:12:0x003e->B:67:0x003e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair LJFF() {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18WS.LJFF():android.util.Pair");
    }

    public static int LJ(C18YD c18yd) {
        if (c18yd == null) {
            return 5006;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c18yd.LJIIZILJ() > jCurrentTimeMillis) {
            SplashAdLogger.PICK.aLogI("SplashAdDisplayManager", "广告未到展示时间", c18yd.k);
            return 10009;
        }
        if (c18yd.LJJIL() < jCurrentTimeMillis) {
            SplashAdLogger.PICK.aLogI("SplashAdDisplayManager", "广告已过期", c18yd.k);
            return 10008;
        }
        List<Long> list = c18yd.A;
        if (list != null && list.size() > 0) {
            int i = Calendar.getInstance().get(11);
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = list.get(i2).longValue();
                long j = i;
                if (jLongValue >= 0 && jLongValue < 24 && j == jLongValue) {
                    SplashAdLogger.PICK.aLogI("SplashAdDisplayManager", "在指定时间段内需要被屏蔽", c18yd.k);
                    return 10021;
                }
            }
            return 5000;
        }
        return 5000;
    }

    public final void LJI(boolean z) {
        Lazy lazy = SplashAdRealtimeKVWrapper.LIZ;
        if (SplashAdRealtimeKVWrapper.LIZ()) {
            ((SplashAdRealtimeRepertory) SplashAdRealtimeKVWrapper.LIZIZ.getValue()).LIZ();
        }
        Lazy lazy2 = SplashAdRealtimeKVWrapper.LIZJ;
        C18WR mSplashPreloadRepertory = (C18WR) lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(mSplashPreloadRepertory, "mSplashPreloadRepertory");
        mSplashPreloadRepertory.LIZ();
        ((C18WR) lazy2.getValue()).LIZJ();
        LJIIIZ(0, z);
        if (this.LIZJ) {
            SplashAdLogger.PICK.aLogI("SplashAdDisplayManager", "消耗首刷机会", 0L);
            C18WR c18wrLJII = C18WR.LJII();
            c18wrLJII.LIZ.LIZJ("splash_ad_has_first_refresh", true);
            c18wrLJII.LIZJ();
        }
    }

    public final boolean LJIILJJIL(final C18YD c18yd) {
        if (c18yd.LJJJJI()) {
            final C18TM c18tm = C18WZ.LJIILLIIL;
            if (c18tm != null && !TextUtils.isEmpty(c18yd.M)) {
                if (((Boolean) C18XD.LIZ("service_splash_origin_operation", "duration_is_origin_splash_ad_play_ready", new Function<Object, Boolean>() { // from class: X.18Vy
                    @Override // androidx.arch.core.util.Function
                    public final Boolean apply(Object obj) {
                        if (C18WZ.LIZLLL().LJIJJ) {
                            return Boolean.valueOf(((C18TL) c18tm).LIZ(c18yd));
                        }
                        c18tm.getClass();
                        return Boolean.FALSE;
                    }
                })).booleanValue()) {
                    this.LIZ = System.currentTimeMillis();
                    C18W1.LIZIZ().LIZ(2009, c18yd.k);
                    SplashAdLogger.PICK.aLogI("SplashAdDisplayManager", "端上确认可以展示原生开屏广告", c18yd.k);
                    return true;
                }
                if (this.LIZIZ == null) {
                    this.LIZIZ = c18yd;
                }
                C18W1.LIZIZ().LIZ(2010, c18yd.k);
            } else {
                SplashAdLogger.PICK.w("SplashAdDisplayManager", "不支持原生开屏或原生开屏数据缺少 splash_ad_id");
            }
            SplashAdLogger.PICK.aLogI("SplashAdDisplayManager", "端上拒绝展示原生开屏广告", c18yd.k);
            return false;
        }
        if (C21342318Xi.LJJII(c18yd)) {
            SplashAdLogger.PICK.aLogI("SplashAdDisplayManager", "普通广告资源已存在且数据合法，可以用来展示", c18yd.k);
            return true;
        }
        SplashAdLogger.PICK.aLogI("SplashAdDisplayManager", "普通广告资源不存在或数据不合，不能用来展示", c18yd.k);
        C18W1.LIZIZ().LIZ(2011, c18yd.k);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x031e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0501 A[PHI: r0 r1 r2 r4 r25
      0x0501: PHI (r0v41 boolean) = (r0v40 boolean), (r0v147 boolean) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]
      0x0501: PHI (r1v6 boolean) = (r1v5 boolean), (r1v64 boolean) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]
      0x0501: PHI (r2v10 X.18YD) = (r2v9 X.18YD), (r2v52 X.18YD) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]
      0x0501: PHI (r4v5 int[]) = (r4v4 int[]), (r4v59 int[]) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]
      0x0501: PHI (r25v2 boolean) = (r25v1 boolean), (r25v10 boolean) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0504 A[PHI: r0 r1 r2 r4 r25
      0x0504: PHI (r0v43 boolean) = (r0v144 boolean), (r0v98 boolean) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]
      0x0504: PHI (r1v8 boolean) = (r1v61 boolean), (r1v42 boolean) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]
      0x0504: PHI (r2v12 X.18YD) = (r2v9 X.18YD), (r2v52 X.18YD) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]
      0x0504: PHI (r4v7 int[]) = (r4v4 int[]), (r4v59 int[]) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]
      0x0504: PHI (r25v4 boolean) = (r25v1 boolean), (r25v10 boolean) binds: [B:173:0x04ff, B:165:0x04be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05fe A[LOOP:2: B:201:0x05f8->B:203:0x05fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0506 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v150 */
    /* JADX WARN: Type inference failed for: r0v46, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C21340818Wt LIZIZ(boolean r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18WS.LIZIZ(boolean):X.18Wt");
    }

    public static JSONObject LIZLLL(Object obj, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, obj);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.spl8", "gjob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static void LJIIIZ(final int i, final boolean z) {
        final String launchModel;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) C1571770qtY.a.getService(IAppContextDepend.class);
        if (iAppContextDepend != null) {
            launchModel = iAppContextDepend.getLaunchModel();
        } else {
            launchModel = "";
        }
        SplashAdLogger.PICK.aLogI("SplashAdDisplayManager", "发送 stock 请求", 0L);
        Function0 function0 = new Function0() { // from class: X.18Wh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2 = z;
                int i2 = i;
                String str = launchModel;
                StringBuilder sb = new StringBuilder(5120);
                try {
                    sb.append("/api/ad/v1/splash/stock/");
                    C21342318Xi.LIZIZ(sb, i2, str);
                    if (z2) {
                        sb.append("&show_limit=1");
                    } else {
                        sb.append("&show_limit=0");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.SplashAdUtils", "getStockUrl", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return sb.toString();
            }
        };
        boolean z2 = C18WI.LIZ;
        long j = C18WZ.LJIJJLI;
        if (j <= 0) {
            j = 2000;
        }
        C565940M1l.LIZJ(j, new C18WA(function0));
    }

    public static void LJII(String str, int[] iArr) throws JSONException {
        if (iArr != null) {
            try {
                if (iArr.length == 2) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr) {
                        jSONArray.put(i);
                    }
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("log_extra", C18W1.LIZIZ().LIZJ());
                    jSONObject2.put("first_show_period", jSONArray);
                    jSONObject.put("ad_extra_data", jSONObject2);
                    jSONObject.put("is_ad_event", ProfileManager.VERSION);
                    C18XO.LIZ().onEvent(84378473382L, "splash_ad", str, jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.spl8", "senhoue", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJIIJJI(final long j, final boolean z) throws JSONException {
        if (j == 0) {
            return;
        }
        int i = !z ? 1 : 0;
        JSONObject jSONObjectLIZLLL = LIZLLL(Long.valueOf(System.currentTimeMillis() - j), "duration");
        C21343218Xr.LIZJ().LJI("bda_splash_udp_allow_duration", LIZLLL(Integer.valueOf(i), Scene.SCENE_SERVICE), jSONObjectLIZLLL);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C21339718Wi c21339718Wi = C18WY.LIZ().LJIIIIZZ;
        if (c21339718Wi == null) {
            C18WY c18wyLIZ = C18WY.LIZ();
            Runnable runnable = new Runnable() { // from class: X.18Wn
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C18WS c18ws = this.a;
                    boolean z2 = z;
                    long j2 = jCurrentTimeMillis;
                    long j3 = j;
                    c18ws.getClass();
                    C18WS.LJIIL(z2, j2, j3, C18WY.LIZ().LJIIIIZZ);
                }
            };
            if (c18wyLIZ.LJII == null) {
                c18wyLIZ.LJII = new ArrayList();
            }
            ((ArrayList) c18wyLIZ.LJII).add(runnable);
            return;
        }
        LJIIL(z, jCurrentTimeMillis, j, c21339718Wi);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C18YD LJIILIIL(X.C21339418Wf r34, java.util.ArrayList<X.C21340118Wm> r35) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18WS.LJIILIIL(X.18Wf, java.util.ArrayList):X.18YD");
    }

    public static void LJIIIIZZ(long j, boolean z, boolean z2, boolean z3) throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.putOpt("is_ad_event", ProfileManager.VERSION);
            String str = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject2.putOpt("status", obj);
            jSONObject.putOpt("log_extra", C18W1.LIZIZ().LIZJ());
            if (z) {
                jSONObject2.putOpt("duration", Long.valueOf(j));
                if (z3) {
                    str = ProfileManager.VERSION;
                }
                jSONObject2.putOpt("stop_show", str);
            } else {
                if (z2) {
                    str = ProfileManager.VERSION;
                }
                jSONObject2.putOpt("is_penalty_period", str);
            }
            jSONObject.put("ad_extra_data", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.spl8", "senspstosho5e", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C18XO.LIZ().onEvent(84378473382L, "splash_ad", "stop_showing_monitor", jSONObject);
    }

    public static void LJIIL(boolean z, long j, long j2, C21339718Wi c21339718Wi) throws JSONException {
        boolean z2;
        long j3;
        if (c21339718Wi == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        long j4 = c21339718Wi.LJ;
        long j5 = j2 + j4;
        if (j5 < j) {
            z2 = true;
        } else {
            z2 = false;
        }
        try {
            jSONObject.put("request_duration", j4);
            if (!z2) {
                j3 = j5 - j;
            } else {
                j3 = 0;
            }
            if (!z) {
                jSONObject.put("pick_model_finish_use_delay_time", j3);
            } else {
                jSONObject.put("picking_model_use_delay_time", j3);
            }
            jSONObject2.put("ip", c21339718Wi.LIZ);
            jSONObject2.put("status", z2);
            jSONObject2.put("stop_show", c21339718Wi.LIZIZ);
            jSONObject2.put("action", c21339718Wi.LIZJ);
            jSONObject2.put("request_status", c21339718Wi.LIZLLL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.spl8", "udredumo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C21343218Xr.LIZJ().LJI("bda_splash_udp_request_duration", jSONObject2, jSONObject);
    }

    public static void LJIIJ(JSONArray jSONArray, int i, int i2, boolean z, ExecutorService executorService) {
        ExecutorService executorService2;
        if (!C18WZ.LJJ) {
            return;
        }
        if (z) {
            if (LJFF) {
                return;
            } else {
                LJFF = true;
            }
        }
        if (jSONArray.length() > 0) {
            C18WY c18wyLIZ = C18WY.LIZ();
            c18wyLIZ.getClass();
            c18wyLIZ.LJI = System.currentTimeMillis();
            C18WY.LIZ().LIZLLL = jSONArray.length();
            C18WY.LIZ().LIZJ(-1);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i3);
                    if (z) {
                        executorService2 = executorService;
                    } else {
                        executorService2 = C18WZ.LIZIZ;
                    }
                    AsyncTaskHook.executeOnExecutor(new C18XL(string, i, z, i2), executorService2, new Void[0]);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.spl8", "senudpswpac4", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }
}
