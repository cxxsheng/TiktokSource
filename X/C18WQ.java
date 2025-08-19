package X;

import Y.ARunnableS166S0000000_44;
import Y.ARunnableS380S0100000_44;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashSDKManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.realtime.SplashAdRealtimeManager;
import com.ss.android.ad.splash.core.realtime.SplashRealtimeState;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18WQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WQ implements C18UD {
    public static volatile C18WQ LIZIZ;
    public WeakReference<InterfaceC21335718Uu> LIZ;

    @Override // X.C18UD
    public final C18WU LIZLLL() {
        LJIIIZ();
        C18WU c18wu = new C18WU();
        this.LIZ = new WeakReference<>(c18wu);
        return c18wu;
    }

    @Override // X.C18UD
    public final C18YD LJ() {
        return C21340018Wl.LIZIZ().LIZ();
    }

    @Override // X.C18UD
    public final int LJII() {
        return C18WR.LJII().LJIIJ();
    }

    public static C18WQ LJIIJ() {
        if (LIZIZ == null) {
            synchronized (C18WQ.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C18WQ();
                }
            }
        }
        return LIZIZ;
    }

    public final void LJIIIIZZ() {
        try {
            C18WZ.LIZIZ().execute(new ARunnableS166S0000000_44(4));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.spl6", "clespadd", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final C18WQ LJIIZILJ() {
        String str = C18WZ.LIZ;
        SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("切换冷热启动状态：");
        sb.append(1);
        splashAdLogger.aLogI("setAppStartReportStatus", StringBuilderCache.release(sb), 0L);
        C18WZ.LJIJ = 1;
        return this;
    }

    public static void LJIIIZ() {
        try {
            if (((IAdEventDepend) C1571770qtY.a.getService(IAdEventDepend.class)) == null) {
                SplashAdLogger.DEFAULT.e("SplashAdManagerImpl", "EventListener为空！ 请在SplashAdManager中设置！");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.spl6", "doval1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean LJIJJLI() {
        boolean z = false;
        if (!C18WZ.LJJ) {
            SplashAdLogger.DEFAULT.aLogW("SplashAdManagerImpl", "开屏 SDK 未启用", 0L);
            return false;
        }
        if (!C18WZ.LJIIJJI) {
            SplashAdLogger.DEFAULT.aLogE("SplashAdManagerImpl", "开屏数据未加载好，无法展示广告", 0L);
        } else {
            z = true;
        }
        LJIIIZ();
        return z;
    }

    @Override // X.C18UD
    public final List<String> LIZIZ() {
        List<String> list = C18W1.LIZIZ().LJFF;
        if (list != null) {
            return list;
        }
        C18WR c18wrLJII = C18WR.LJII();
        if (c18wrLJII.LIZ != null) {
            String string = c18wrLJII.LIZ.getString("filter_launch_models", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    return Arrays.asList(string.split("\\|"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdRepertory", "getFilterLaunchModels", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean LJIIL() {
        int i = C18WR.LJII().LIZ.getInt("key_enable_app_launch_mode");
        if (i != 0) {
            int i2 = C18WZ.LJIJ;
            if (i2 == 1) {
                if (i == 2) {
                    SplashAdLogger.PICK.aLogI("hasSplashAdNow", "当前冷启动，但是限制了热启动出开屏", 0L);
                    return false;
                }
            } else if (i2 == 0 && i == 1) {
                SplashAdLogger.PICK.aLogI("hasSplashAdNow", "当前热启动，但是限制了冷启动出开屏", 0L);
                return false;
            }
        }
        return LJIIJJI(false, false);
    }

    public final void LJIILIIL() {
        InterfaceC21335718Uu interfaceC21335718Uu;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C18WZ.LIZLLL = jCurrentTimeMillis;
        C18WZ.LJFF = false;
        WeakReference<InterfaceC21335718Uu> weakReference = this.LIZ;
        if (weakReference != null && (interfaceC21335718Uu = weakReference.get()) != null) {
            interfaceC21335718Uu.onAppBackground();
        }
        C18WY.LIZ().LIZJ(-1);
        C18WZ.LJIILL = false;
        SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("切换冷热启动状态：");
        sb.append(0);
        splashAdLogger.aLogI("setAppStartReportStatus", StringBuilderCache.release(sb), 0L);
        C18WZ.LJIJ = 0;
        if ((C18WZ.LIZLLL().LIZIZ & 2) != 0) {
            C18WZ.LJJIJ = null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", System.currentTimeMillis() - jCurrentTimeMillis);
            C21343218Xr.LIZJ().LJFF("service_onapp_background", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.spl6", "oappba", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.C18UD
    public final C18WQ LIZJ(long j) {
        C18WZ.LJIJJ = j;
        return this;
    }

    public final C18WQ LJIILL(C21392618gz c21392618gz) {
        C1571770qtY.a.registerService(InterfaceC21363218cF.class, c21392618gz);
        return this;
    }

    public final C18WQ LJIILLIIL(SplashSDKManager.SplashNetWorkDependImpl splashNetWorkDependImpl) {
        C1571770qtY.a.registerService(C18WB.class, splashNetWorkDependImpl);
        return this;
    }

    public final C18WQ LJIJI(String str) {
        C18WZ.LJIIL = str;
        C18WZ.LJIILJJIL = true;
        return this;
    }

    public final C18WQ LJIJ(long j) {
        if (j <= 86400000) {
            j = 86400000;
        }
        C18WZ.LJIILIIL = j;
        return this;
    }

    @Override // X.C18UD
    public final void LIZ(String str) {
        C18WD.LIZ().getClass();
        C18WL c18wl = new C18WL();
        if (C18WZ.LIZLLL().LIZLLL && str != null && str.length() > 0) {
            int i = C18WZ.LIZLLL().LJFF;
            if (str.length() > i) {
                str = str.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            c18wl.LJII.add(str);
            if (!C18WL.LJIIIZ && System.currentTimeMillis() - C18WL.LJIIIIZZ >= C18WZ.LIZLLL().LJ) {
                C565940M1l.LIZJ(C18WZ.LIZLLL().LJ, new ARunnableS380S0100000_44(c18wl, 112));
                C18WL.LJIIIZ = true;
            }
        }
    }

    public final void LJIILJJIL(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            SplashAdLogger.DEFAULT.aLogI("SplashAdManagerImpl", "接收到 push 消息", 0L);
            if ((jSONObject.optInt("platform") & 1) == 0) {
                return;
            }
            String strOptString = jSONObject.optString("log_extra");
            HashMap<String, Object> map = new HashMap<>(1);
            HashMap<String, Object> map2 = new HashMap<>(1);
            if (!TextUtils.isEmpty(strOptString)) {
                map.put("log_extra", strOptString);
            }
            final int iOptInt = jSONObject.optInt("action", 1);
            map2.put("action", Integer.valueOf(iOptInt));
            C18XO.LIZ().LIZLLL(null, 84378473382L, "push_stop", map, map2);
            C18WZ.LIZIZ().submit(new Runnable() { // from class: X.18XC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONArray jSONArrayOptJSONArray;
                    JSONArray jSONArrayOptJSONArray2;
                    long[] jArr;
                    long[][] jArr2 = null;
                    if ((iOptInt & 2) != 0) {
                        jSONArrayOptJSONArray = jSONObject.optJSONArray("cids");
                    } else {
                        jSONArrayOptJSONArray = null;
                    }
                    if ((iOptInt & 4) != 0) {
                        jSONArrayOptJSONArray2 = jSONObject.optJSONArray("clearcache");
                    } else {
                        jSONArrayOptJSONArray2 = null;
                    }
                    StringBuilder sb = new StringBuilder("PUSH停投 cid 为: ");
                    if (jSONArrayOptJSONArray != null) {
                        jArr = new long[jSONArrayOptJSONArray.length()];
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            long jOptLong = jSONArrayOptJSONArray.optLong(i);
                            jArr[i] = jOptLong;
                            sb.append(jOptLong);
                            sb.append(" ");
                        }
                    } else {
                        jArr = null;
                    }
                    SplashAdLogger.DEFAULT.aLogI("SplashAdManagerImpl", sb.toString(), 0L);
                    if (jSONArrayOptJSONArray2 != null) {
                        jArr2 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, jSONArrayOptJSONArray2.length(), 2);
                        for (int i2 = 0; i2 < jArr2.length; i2++) {
                            JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONArray(i2);
                            if (jSONArrayOptJSONArray3 != null) {
                                jArr2[i2][0] = jSONArrayOptJSONArray3.optLong(0) * 1000;
                                jArr2[i2][1] = jSONArrayOptJSONArray3.optLong(1) * 1000;
                                SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("停投时间段开始时间为: ");
                                sb2.append(C21348118Zo.LIZ(jArr2[i2][0]));
                                sb2.append(", 结束时间段为: ");
                                sb2.append(C21348118Zo.LIZ(jArr2[i2][1]));
                                splashAdLogger.aLogI("SplashAdManagerImpl", StringBuilderCache.release(sb2), 0L);
                            }
                        }
                    }
                    this.c.getClass();
                    C18WQ.LJI(jArr, jArr2, 10017);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.spl6", "opusmerec3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // X.C18UD
    public final void LJFF(C18U9 splashAwemeRealtimeCallback) {
        C18YD c18ydLIZIZ;
        boolean z;
        boolean z2 = false;
        if (LJIIJJI(false, SplashAdRealtimeManager.LJI)) {
            C18YD c18ydLIZ = C21340018Wl.LIZIZ().LIZ();
            SplashAdRealtimeManager.LJFF = c18ydLIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPreloadPickModel：预加载结束");
            if (c18ydLIZ == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C21340918Wu.LIZ(StringBuilderCache.release(sb));
        }
        Intrinsics.checkNotNullParameter(splashAwemeRealtimeCallback, "splashAwemeRealtimeCallback");
        AtomicInteger atomicInteger = SplashAdRealtimeManager.LJ;
        if (SplashAdRealtimeManager.LJI && atomicInteger != null) {
            C21339218Wd c21339218WdLIZ = C21341018Wv.LIZ();
            if (c21339218WdLIZ != null) {
                c21339218WdLIZ.LJIIJJI = C21340718Ws.LIZ();
            }
            SplashAdRealtimeManager.LIZIZ = splashAwemeRealtimeCallback;
            if (atomicInteger.compareAndSet(SplashRealtimeState.PENDING.getValue(), SplashRealtimeState.ACTION.getValue())) {
                if (SplashAdRealtimeManager.LIZLLL) {
                    c18ydLIZIZ = SplashAdRealtimeManager.LIZIZ(SplashAdRealtimeManager.LIZJ);
                    C21339218Wd c21339218WdLIZ2 = C21341018Wv.LIZ();
                    if (c21339218WdLIZ2 != null) {
                        c21339218WdLIZ2.LJIIL = 3;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("实时结束场景三：在挑选前就已经返回，同步返回结果给端上，广告是否为空");
                    if (c18ydLIZIZ == null) {
                        z2 = true;
                    }
                    sb2.append(z2);
                    C21340918Wu.LIZ(StringBuilderCache.release(sb2));
                } else {
                    c18ydLIZIZ = SplashAdRealtimeManager.LJFF;
                }
                SplashAdRealtimeManager.LJI(c18ydLIZIZ);
                return;
            }
            return;
        }
        C21340918Wu.LIZ("setAwemeRealtimeCallback：实时开屏逻辑异常，直接返回结果");
        SplashAdRealtimeManager.LJI(null);
    }

    public final C18WQ LJIJJ(JSONArray jSONArray, int i) throws NumberFormatException {
        String versionCode;
        int i2;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) C1571770qtY.a.getService(IAppContextDepend.class);
        if (iAppContextDepend != null) {
            versionCode = iAppContextDepend.getVersionCode();
        } else {
            versionCode = "";
        }
        if (!TextUtils.isEmpty(versionCode)) {
            try {
                i2 = Integer.parseInt(versionCode);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.spl8", "senudpswpac4", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        } else {
            i2 = 0;
        }
        C18WS.LJIIJ(jSONArray, i, i2, false, null);
        return this;
    }

    public static boolean LJIIJJI(boolean z, boolean z2) throws JSONException {
        boolean z3;
        int size;
        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("begin pick splash ad data, isDyliteRealTime = ");
        sb.append(z);
        splashAdLogger.aLogD("SplashAdManagerImpl", StringBuilderCache.release(sb), 0L);
        int i = 0;
        if (!LJIJJLI()) {
            splashAdLogger.aLogD("SplashAdManagerImpl", "pick splash ad data, sdk not available", 0L);
            return false;
        }
        if (z) {
            C18WP.LIZ().LIZLLL = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C21340818Wt c21340818WtLIZIZ = C18WS.LIZJ().LIZIZ(z);
        C18YD c18yd = c21340818WtLIZIZ.LIZ;
        if (c18yd != null) {
            z3 = true;
            SplashAdLogger.DEFAULT.aLogI("SplashAdManagerImpl", "此次开屏挑选出来了广告", c18yd.k);
            C21340018Wl c21340018WlLIZIZ = C21340018Wl.LIZIZ();
            c21340018WlLIZIZ.LIZ = c21340818WtLIZIZ.LIZ;
            c21340018WlLIZIZ.LIZIZ = System.currentTimeMillis();
        } else {
            z3 = false;
            SplashAdLogger.DEFAULT.aLogI("SplashAdManagerImpl", "此次开屏没有挑选出广告", 0L);
            if (!z && !z2) {
                C18WI.LIZJ();
            }
            C18WV.LIZJ().LIZLLL();
        }
        C18WZ.LJIILL = false;
        List<C18YD> list = C18W1.LIZIZ().LIZ;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
        SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
        splashMonitorEventManagerLIZ.getClass();
        if (C18WZ.LJIJ == 0) {
            i = 1;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("is_hot_launch", Integer.valueOf(i));
        if (i == 0) {
            map.put("init_to_pick_duration", Long.valueOf(jCurrentTimeMillis - splashMonitorEventManagerLIZ.LIZIZ));
        }
        map.put("pick_success", Boolean.valueOf(z3));
        map.put("splash_list_size", Integer.valueOf(size));
        map.put("pick_duration", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
        splashMonitorEventManagerLIZ.LIZJ = jCurrentTimeMillis;
        SplashMonitorEventManager.LIZ("bdas_splash_monitor_pick_splash", map);
        return z3;
    }

    public static void LJI(long[] jArr, long[][] jArr2, int i) {
        if (C18W5.LIZ == null) {
            synchronized (C18W5.class) {
                if (C18W5.LIZ == null) {
                    C18W5.LIZ = new C18W5();
                }
            }
        }
        C18W5.LIZ.LIZ(jArr, jArr2, i);
    }
}
