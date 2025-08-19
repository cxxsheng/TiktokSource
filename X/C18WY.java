package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18WY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WY {
    public static volatile C18WY LJIIIZ;
    public volatile int LIZ = -1;
    public final AtomicInteger LIZIZ = new AtomicInteger();
    public AtomicInteger LIZJ = new AtomicInteger();
    public int LIZLLL = 0;
    public final List<Map<String, String>> LJ = Collections.synchronizedList(new ArrayList());
    public volatile long LJFF = 0;
    public long LJI = 0;
    public List<Runnable> LJII;
    public volatile C21339718Wi LJIIIIZZ;

    public static C18WY LIZ() {
        if (LJIIIZ == null) {
            synchronized (C18WY.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new C18WY();
                }
            }
        }
        return LJIIIZ;
    }

    public final void LIZJ(int i) {
        SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UDPClient. setUDPSwitchResult: ");
        sb.append(i);
        splashAdLogger.d("SplashAdToleranceManager", StringBuilderCache.release(sb));
        this.LIZ = i;
    }

    public final void LIZIZ(AtomicInteger atomicInteger) throws JSONException {
        JSONObject jSONObject;
        this.LIZJ = atomicInteger;
        if (this.LIZLLL == atomicInteger.get()) {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            try {
                synchronized (this.LJ) {
                    Iterator<Map<String, String>> it = this.LJ.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObject4 = new JSONObject();
                        for (Map.Entry<String, String> entry : it.next().entrySet()) {
                            jSONObject4.putOpt(entry.getKey(), entry.getValue());
                        }
                        jSONArray.put(jSONObject4);
                    }
                }
                jSONObject2.put("udp_addrs", jSONArray);
                jSONObject3.putOpt("log_extra", C18W1.LIZIZ().LIZJ());
                jSONObject3.putOpt("ad_extra_data", jSONObject2);
                jSONObject3.putOpt("is_ad_event", ProfileManager.VERSION);
                SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UDPClient. sendStopShowingEvent:\n");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                splashAdLogger.d("SplashAdToleranceManager", StringBuilderCache.release(sb));
                jSONObject = jSONObject3;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdToleranceManager", "sendStopShowingEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                jSONObject = null;
            }
            C18XO.LIZ().onEvent(84378473382L, "splash_ad", "splash_init_monitor_all", jSONObject, 0);
        }
    }
}
