package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.applog.monitor.exception.ExceptionLevel;
import com.bytedance.applog.monitor.exception.ExceptionScene;
import com.bytedance.applog.monitor.exception.ExceptionType;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.applog.monitor.v3.impl.LatencyMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.14wQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20469114wQ implements Handler.Callback {
    public static final List<String> k = Collections.singletonList("MonitorV3Helper");
    public static final String l = UUID.randomUUID().toString();

    /* renamed from: m, reason: collision with root package name */
    public static final int f4152m = 3590;
    public final C20469214wR a;
    public final C20468214wH b;
    public final C20468514wK c;
    public final C20468014wF d;
    public final LatencyMonitor e;
    public final JSONObject f;
    public TransmitHandler g;
    public C20469314wS h;
    public final AtomicBoolean i;
    public final JSONObject j;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final boolean LJIIIIZZ() {
        C20469214wR c20469214wR = this.a;
        if (c20469214wR.LIZIZ && c20469214wR.LJIIIZ) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        if (this.g == null) {
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, k, "monitor flush...", new Object[0]);
        QmiHandler.removeMessages2(this.g, 1);
        this.g.sendEmptyMessageDelayed(1, 500L);
    }

    public C20469114wQ() {
        C20469214wR c20469214wR = new C20469214wR();
        this.a = c20469214wR;
        this.b = new C20468214wH();
        this.c = new C20468514wK(c20469214wR);
        this.d = new C20468014wF(c20469214wR);
        this.e = new LatencyMonitor();
        this.f = new JSONObject();
        this.i = new AtomicBoolean(false);
        this.j = new JSONObject();
        LJIILL("cold_start_id", l);
    }

    public final void LIZLLL(StatsCountKeys statsCountKeys) {
        LJ(statsCountKeys, 1);
    }

    public final boolean LJII(String str) {
        if (!LJIIIIZZ()) {
            return false;
        }
        return this.c.LJFF(str);
    }

    public final boolean LJI(String str) {
        Integer num;
        if (!LJIIIIZZ()) {
            return false;
        }
        C20468514wK c20468514wK = this.c;
        if (!c20468514wK.LJ() && c20468514wK.g.get()) {
            if (!c20468514wK.LJFF(str) || (num = c20468514wK.e.LJIIJJI.get(str)) == null || num.intValue() <= 0) {
                return false;
            }
            return C20469714wW.LIZ(num.intValue());
        }
        return true;
    }

    public final void LJIILJJIL(String str) {
        if (!this.a.LIZIZ) {
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, k, "setHeader {} = {}", "device_id", str);
        try {
            this.f.put("device_id", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.MonitorV3Helper", "setHeader", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZ(Message message) {
        C20469314wS c20469314wS;
        if (message.what == 1 && this.a.LIZIZ && (c20469314wS = this.h) != null && c20469314wS.LIZLLL != null && c20469314wS.LJ != null && !TextUtils.isEmpty(c20469314wS.LJFF)) {
            C21668519kO.LJIJJ().LJFF(8, k, "start doReport...", new Object[0]);
            C20469214wR c20469214wR = this.a;
            final long j = c20469214wR.LIZJ;
            final int i = c20469214wR.LIZLLL;
            C20469314wS c20469314wS2 = this.h;
            final InterfaceC444260HNl interfaceC444260HNl = c20469314wS2.LIZLLL;
            final String str = c20469314wS2.LJFF;
            c20469314wS2.LJ.submit(new Runnable() { // from class: X.14wO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    JSONObject jSONObject;
                    JSONArray jSONArray;
                    Pair<Map<String, C20468614wL>, Long> pairLIZLLL;
                    Pair<Map<String, Integer>, Long> pairLIZJ;
                    Pair<Map<String, JSONObject>, Long> pairLIZ;
                    Pair<Map<String, JSONObject>, Long> pairLIZ2;
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < i) {
                        if (i4 >= 2) {
                            C21668519kO.LJIJJ().LJFF(8, C20469114wQ.k, "report failed and break with try 2 times: {}.", new Object[i2]);
                            this.e.LIZJ(1, "monitor_report_failed_2_tries");
                            return;
                        }
                        try {
                            Thread.sleep(PageSessionHandleDelay.DEFAULT);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.app1.mon.v3.MonitorV3Helper$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                        long jLongValue = j;
                        try {
                            jSONObject = new JSONObject();
                            InterfaceC20469014wP interfaceC20469014wP = this.e.h.LJI;
                            if (interfaceC20469014wP != null) {
                                try {
                                    JSONObject jSONObjectLIZ = ((C21659919j0) interfaceC20469014wP).LIZ();
                                    if (jSONObjectLIZ != null && jSONObjectLIZ.length() > 0) {
                                        Iterator<String> itKeys = jSONObjectLIZ.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            this.e.f.put(next, jSONObjectLIZ.opt(next));
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.MonitorV3Helper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    C21668519kO.LJIJJ().LJIIIIZZ(8, C20469114wQ.k, "report to server failed!", th, new Object[0]);
                                    i4++;
                                    i3++;
                                    i2 = 0;
                                }
                            }
                            C20469114wQ c20469114wQ = this.e;
                            c20469114wQ.f.put("feature_options", c20469114wQ.j);
                            jSONObject.put("header", this.e.f);
                            jSONArray = new JSONArray();
                            pairLIZLLL = this.e.c.LIZLLL(jLongValue);
                            Object obj = pairLIZLLL.first;
                            if (obj != null) {
                                this.e.c.getClass();
                                C20468514wK.LIZIZ((Map) obj, jSONArray);
                                jLongValue = ((Long) pairLIZLLL.second).longValue();
                            }
                            pairLIZJ = this.e.d.LIZJ(jLongValue);
                            Object obj2 = pairLIZJ.first;
                            if (obj2 != null) {
                                this.e.d.getClass();
                                C20468014wF.LIZ((Map) obj2, jSONArray);
                                jLongValue = ((Long) pairLIZJ.second).longValue();
                            }
                            pairLIZ = this.e.b.LIZ(jLongValue);
                            Object obj3 = pairLIZ.first;
                            if (obj3 != null) {
                                this.e.b.getClass();
                                Iterator it = ((Map) obj3).values().iterator();
                                while (it.hasNext()) {
                                    jSONArray.put((JSONObject) it.next());
                                }
                                jLongValue = ((Long) pairLIZ.second).longValue();
                            }
                            pairLIZ2 = this.e.e.LIZ(jLongValue);
                            Object obj4 = pairLIZ2.first;
                            if (obj4 != null) {
                                this.e.e.getClass();
                                Iterator it2 = ((Map) obj4).values().iterator();
                                while (it2.hasNext()) {
                                    jSONArray.put((JSONObject) it2.next());
                                }
                                jLongValue = ((Long) pairLIZ2.second).longValue();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        if (jSONArray.length() == 0) {
                            C21668519kO.LJIJJ().LJFF(8, C20469114wQ.k, "report break for no any event!", new Object[0]);
                            return;
                        }
                        jSONObject.put("event_v3", jSONArray);
                        byte[] bArrLIZ = C0IE8.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8"));
                        HashMap map = new HashMap();
                        map.put("log-encode-type", "gzip");
                        map.put("Content-Encoding", "gzip");
                        try {
                            map.put("Content-Type", "application/octet-stream;tt-data=b");
                            String strPost = interfaceC444260HNl.post(str, map, bArrLIZ);
                            InterfaceC21668419kN interfaceC21668419kNLJIJJ = C21668519kO.LJIJJ();
                            List<String> list = C20469114wQ.k;
                            try {
                                try {
                                    interfaceC21668419kNLJIJJ.LJFF(8, list, "report with left body size left: {} and response: {}.", Long.valueOf(jLongValue), strPost);
                                    if (!TextUtils.isEmpty(strPost) && "success".equals(JSONObjectProtectorUtils.getString(new JSONObject(strPost), "message"))) {
                                        C21668519kO.LJIJJ().LIZLLL(8, list, "report to server success!", new Object[0]);
                                        this.e.c.LJII((Map) pairLIZLLL.first);
                                        this.e.d.LJI((Map) pairLIZJ.first);
                                        C20468214wH c20468214wH = this.e.b;
                                        c20468214wH.getClass();
                                        LatencyMonitor latencyMonitor = this.e.e;
                                        latencyMonitor.getClass();
                                        if (jLongValue > 0) {
                                            return;
                                        }
                                    } else {
                                        i4++;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.MonitorV3Helper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    C21668519kO.LJIJJ().LJIIIIZZ(8, C20469114wQ.k, "report to server failed!", th, new Object[0]);
                                    i4++;
                                    i3++;
                                    i2 = 0;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        i3++;
                        i2 = 0;
                    }
                }
            });
            QmiHandler.removeMessages2(this.g, 1);
            this.g.sendEmptyMessageDelayed(1, this.a.LJI);
        }
    }

    public final void LJFF(C20469314wS c20469314wS) {
        Map<String, Integer> map;
        C21668519kO.LJIJJ().LJFF(8, k, "init monitor v3 helper with config: {}", c20469314wS);
        if (!this.i.compareAndSet(false, true)) {
            return;
        }
        this.h = c20469314wS;
        C20469514wU c20469514wU = c20469314wS.LIZIZ;
        if (this.a.LIZIZ && c20469314wS.LIZ != null && c20469514wU != null) {
            LJIILL("aid", String.valueOf(f4152m));
            LJIILL("host_aid", c20469514wU.LIZ);
            LJIILL("channel", c20469514wU.LIZIZ);
            LJIILL("cdid", c20469514wU.LJIIJ);
            LJIILL("sdk_version_v2", c20469514wU.LJIIIZ);
            LJIILL("os", "Android");
            LJIILL("os_version", Build.VERSION.RELEASE);
            LJIILL("app_name", c20469514wU.LIZLLL);
            LJIILL(Constants.EXTRA_KEY_APP_VERSION, c20469514wU.LIZJ);
            LJIILL("update_version_code", String.valueOf(c20469514wU.LJ));
            if (c20469514wU.LJFF) {
                LJIIL(1L, "log_enable");
            }
            if (c20469514wU.LJIIJJI) {
                LJIIL(1L, "devtools_enable");
            }
            if (c20469514wU.LJI) {
                LJIIL(1L, "tourist_mode");
            }
            if (c20469514wU.LJII) {
                LJIIL(1L, "frequency_control_enable");
            }
            if (c20469514wU.LJIIIIZZ) {
                LJIIL(1L, "log_event_filter_enable");
            }
            if (this.a.LJIILIIL) {
                LJIIL(1L, "debug_mode");
            }
            LJIIL(c20469314wS.LIZJ, "report_interval");
            String str = c20469514wU.LIZ;
            C20469214wR c20469214wR = this.a;
            Context context = c20469314wS.LIZ;
            c20469214wR.getClass();
            if (context != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("@applog_monitor_config");
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
                c20469214wR.LIZ = sharedPreferences;
                JSONObject jSONObject = c20469214wR.LJIIL;
                if (jSONObject != null && sharedPreferences != null) {
                    c20469214wR.LIZIZ(jSONObject);
                } else {
                    if (!sharedPreferences.contains("enabled")) {
                        c20469214wR.LIZIZ = C20469214wR.LJIILJJIL;
                        c20469214wR.LIZJ = C20469214wR.LJIILL * 1024;
                        c20469214wR.LIZLLL = C20469214wR.LJIILLIIL;
                        c20469214wR.LJ = C20469214wR.LJIIZILJ;
                        c20469214wR.LJFF = C20469214wR.LJIJ;
                        c20469214wR.LJI = C20469214wR.LJIJI;
                        c20469214wR.LJII = C20469214wR.LJIJJ;
                        c20469214wR.LJIIIIZZ = C20469214wR.LJIJJLI;
                        c20469214wR.LJIIIZ = C20469214wR.LJIL;
                        c20469214wR.LJIIJ = C20469214wR.LJJ;
                        c20469214wR.LJIIJJI = C20469214wR.LJJI;
                    } else {
                        c20469214wR.LIZIZ = c20469214wR.LIZ.getBoolean("enabled", C20469214wR.LJIILJJIL);
                        c20469214wR.LIZJ = c20469214wR.LIZ.getInt("max_request_body_size_kb", C20469214wR.LJIILL * 1024);
                        c20469214wR.LIZLLL = c20469214wR.LIZ.getInt("max_request_count", C20469214wR.LJIILLIIL);
                        c20469214wR.LJ = c20469214wR.LIZ.getBoolean("error_report_enable", C20469214wR.LJIIZILJ);
                        c20469214wR.LJFF = c20469214wR.LIZ.getBoolean("latency_report_enable", C20469214wR.LJIJ);
                        c20469214wR.LJI = c20469214wR.LIZ.getLong("report_interval_ms", C20469214wR.LJIJI);
                        c20469214wR.LJII = c20469214wR.LIZ.getLong("coldstart_report_delay_ms", C20469214wR.LJIJJ);
                        c20469214wR.LJIIIIZZ = c20469214wR.LIZ.getInt("data_keep_alive_days", C20469214wR.LJIJJLI);
                        c20469214wR.LJIIIZ = c20469214wR.LIZ.getBoolean("sentry_enabled", C20469214wR.LJIL);
                        c20469214wR.LJIIJ = c20469214wR.LIZ.getInt("sentry_coldstart_sampling_rate", C20469214wR.LJJ);
                        String string = c20469214wR.LIZ.getString("sentry_events", null);
                        if (!TextUtils.isEmpty(string)) {
                            try {
                                c20469214wR.LIZ(new JSONObject(string));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.MonitorConfigManager", "loadConfigFromSp", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                    if (c20469214wR.LJIILIIL) {
                        c20469214wR.LIZJ(true);
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c20469514wU.LIZ);
            sb2.append("@applog_monitor_v3");
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb2));
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
            QmiHandler.setName2(transmitHandler, "MonitorV3Helper_init_handler");
            TransmitHandler transmitHandler2 = transmitHandler;
            this.g = transmitHandler2;
            transmitHandler2.sendEmptyMessageDelayed(1, this.a.LJII);
            this.b.getClass();
            C20468514wK c20468514wK = this.c;
            Context context2 = c20469314wS.LIZ;
            c20468514wK.getClass();
            InterfaceC21668419kN interfaceC21668419kNLJIJJ = C21668519kO.LJIJJ();
            List<String> list = C20468514wK.h;
            interfaceC21668419kNLJIJJ.LJFF(8, list, "init with prefix sp: {}.", str);
            if (!c20468514wK.g.compareAndSet(false, true)) {
                C21668519kO.LJIJJ().LJII(8, list, "init failed for already initialized with sp prefix:{}.", str);
            } else {
                C20469214wR c20469214wR2 = c20468514wK.e;
                if (!c20469214wR2.LJIIIZ) {
                    C21668519kO.LJIJJ().LJFF(8, list, "init but disabled!!!", new Object[0]);
                    c20468514wK.f = false;
                    c20468514wK.a.clear();
                    c20468514wK.b = false;
                } else {
                    c20468514wK.f = C20469714wW.LIZ(c20469214wR2.LJIIJ);
                    C21668519kO.LJIJJ().LJFF(8, list, "sentry acceptAllEvents = {}", Boolean.valueOf(c20468514wK.f));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append("@applog_monitor_sentry");
                    c20468514wK.d = KevaSpAopHook.getSharedPreferences(context2, StringBuilderCache.release(sb3), 0);
                    if (!c20468514wK.LJ() && !c20468514wK.a.isEmpty()) {
                        C21668519kO.LJIJJ().LJFF(8, list, "start reset cache map...", new Object[0]);
                        if (!c20468514wK.LJ() && ((map = c20468514wK.e.LJIIJJI) == null || map.isEmpty())) {
                            c20468514wK.a.clear();
                        } else {
                            synchronized (c20468514wK.a) {
                                for (Map.Entry<String, C20468614wL> entry : c20468514wK.a.entrySet()) {
                                    if (!c20468514wK.LJFF(entry.getValue().LIZ.LIZ)) {
                                        c20468514wK.a.remove(entry.getKey());
                                    }
                                }
                            }
                        }
                    }
                    TransmitHandler transmitHandler3 = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), c20468514wK);
                    QmiHandler.setName2(transmitHandler3, "SentryMonitor_init_handler");
                    TransmitHandler transmitHandler4 = transmitHandler3;
                    c20468514wK.c = transmitHandler4;
                    QmiHandler.removeMessages2(transmitHandler4, 4);
                    c20468514wK.c.sendEmptyMessageDelayed(4, 500L);
                    c20468514wK.c.sendEmptyMessageDelayed(12, Math.max(ImSdkSlowDbOpCostLimitSettings.DEFAULT, c20468514wK.e.LJII - ImSdkSlowDbOpCostLimitSettings.DEFAULT) + new SecureRandom().nextInt(9000));
                }
            }
            C20468014wF c20468014wF = this.d;
            Context context3 = c20469314wS.LIZ;
            c20468014wF.getClass();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append("@applog_monitor_stats");
            c20468014wF.d = KevaSpAopHook.getSharedPreferences(context3, StringBuilderCache.release(sb4), 0);
            TransmitHandler transmitHandler5 = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), c20468014wF);
            QmiHandler.setName2(transmitHandler5, "StatsMonitor_init_handler");
            TransmitHandler transmitHandler6 = transmitHandler5;
            c20468014wF.b = transmitHandler6;
            QmiHandler.removeMessages2(transmitHandler6, 8);
            c20468014wF.b.sendEmptyMessageDelayed(8, 500L);
            c20468014wF.b.sendEmptyMessageDelayed(24, Math.max(ImSdkSlowDbOpCostLimitSettings.DEFAULT, c20468014wF.e.LJII - ImSdkSlowDbOpCostLimitSettings.DEFAULT) + new SecureRandom().nextInt(9000));
            return;
        }
        this.b.LIZIZ = 0;
        C20468514wK c20468514wK2 = this.c;
        c20468514wK2.getClass();
        C21668519kO.LJIJJ().LJFF(8, C20468514wK.h, "init with disabled", new Object[0]);
        c20468514wK2.b = false;
        c20468514wK2.a.clear();
        c20468514wK2.g.set(true);
        C20468014wF c20468014wF2 = this.d;
        c20468014wF2.a = false;
        ((ConcurrentHashMap) c20468014wF2.c).clear();
        this.e.LIZ = false;
    }

    public final void LJIIJ(String str, Throwable th) {
        LJIIJJI(str, th, true);
    }

    public final void LIZJ(int i, String str) {
        if (!this.a.LIZIZ) {
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, k, "increaseStats {} +{}", str, Integer.valueOf(i));
        this.d.LIZLLL(i, str);
    }

    public final void LJ(StatsCountKeys statsCountKeys, int i) {
        if (!this.a.LIZIZ) {
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, k, "increaseStats {} +{}", statsCountKeys, Integer.valueOf(i));
        this.d.LIZLLL(i, statsCountKeys.name());
    }

    public final void LJIILL(String str, String str2) {
        if (!this.a.LIZIZ) {
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, k, "setStringHeader {}: {}", str, str2);
        try {
            this.f.put(str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.MonitorV3Helper", "setStringHeader", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJIIL(long j, String str) {
        if (!this.a.LIZIZ) {
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, k, "setFeature int {} = {}", str, Long.valueOf(j));
        synchronized (this.j) {
            try {
                this.j.put(str, j);
            } finally {
            }
        }
    }

    public final void LJIILIIL(String str, boolean z) {
        int i;
        if (!this.a.LIZIZ) {
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, k, "setFeature boolean {} = {}", str, Boolean.valueOf(z));
        synchronized (this.j) {
            try {
                JSONObject jSONObject = this.j;
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put(str, i);
            } finally {
            }
        }
    }

    public final void LJIIIZ(int i, StageEventType stageEventType, int i2) {
        C20469214wR c20469214wR = this.a;
        if (c20469214wR.LIZIZ && c20469214wR.LJFF) {
            C21668519kO.LJIJJ().LJFF(8, k, "onLatency {} -> {}", Integer.valueOf(i), Integer.valueOf(i2));
            this.e.LIZIZ(i, stageEventType, i2);
        }
    }

    public final void LJIIJJI(String str, Throwable th, boolean z) {
        C20469214wR c20469214wR = this.a;
        if (c20469214wR.LIZIZ && c20469214wR.LJ) {
            C21668519kO.LJIJJ().LJFF(8, k, "sendError {} -> {}", str, th);
            C20468214wH c20468214wH = this.b;
            if (C20469714wW.LIZ(c20468214wH.LIZIZ)) {
                if (th != null) {
                    List<C20468314wI> list = c20468214wH.LIZ;
                    String canonicalName = th.getClass().getCanonicalName();
                    StringBuilder sb = new StringBuilder();
                    Throwable cause = th;
                    do {
                        sb.append(cause.toString());
                        for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                            sb.append("\n\tat ");
                            sb.append(stackTraceElement);
                        }
                        cause = cause.getCause();
                    } while (cause != null);
                    String strReplaceAll = sb.toString().replaceAll("[\\s|\\n]", "");
                    if (strReplaceAll.length() > 200) {
                        strReplaceAll = strReplaceAll.substring(0, CameraPositionSearchWaitTime.DEFAULT);
                    }
                    ((CopyOnWriteArrayList) list).add(new C20468314wI(str, canonicalName, strReplaceAll));
                } else {
                    ((CopyOnWriteArrayList) c20468214wH.LIZ).add(new C20468314wI(str));
                }
                if (((CopyOnWriteArrayList) c20468214wH.LIZ).size() > 100) {
                    ((CopyOnWriteArrayList) c20468214wH.LIZ).remove(0);
                }
            }
            if (z) {
                C20469814wX c20469814wX = C20469814wX.LIZJ;
                if (c20469814wX.LIZ) {
                    HashMap map = new HashMap();
                    map.put("throwable", th);
                    c20469814wX.LIZJ(ExceptionScene.Common, ExceptionType.CommonError, ExceptionLevel.Fatal, str, map);
                }
            }
        }
    }

    public final void LJIILLIIL(EventStage eventStage, String str, String str2, long j, StageEventType stageEventType) {
        LJIIZILJ(null, -1, eventStage, str, str2, j, stageEventType);
    }

    public final void LJIIZILJ(String str, int i, EventStage eventStage, String str2, String str3, long j, StageEventType stageEventType) {
        if (!LJIIIIZZ()) {
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, k, "stageEvent {} -> event: {}, monitor_id: {}, ts: {}, type: {}, priority: {}-{}", eventStage, str2, str3, Long.valueOf(j), stageEventType, str, Integer.valueOf(i));
        C20468514wK c20468514wK = this.c;
        if (c20468514wK.b && c20468514wK.e.LJIIIZ) {
            C20468614wL c20468614wL = new C20468614wL(eventStage, new C20468714wM(str, i, str2, str3, j, stageEventType));
            if (c20468514wK.c != null && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                TransmitHandler transmitHandler = c20468514wK.c;
                transmitHandler.sendMessage(transmitHandler.obtainMessage(8, c20468614wL));
                return;
            } else {
                c20468514wK.LIZ(c20468614wL);
                return;
            }
        }
        C21668519kO.LJIJJ().LJFF(8, C20468514wK.h, "stage nothing for disabled!!!", new Object[0]);
    }
}
