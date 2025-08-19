package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdCommonApi;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18WI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WI {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final ExecutorService LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public static Pair<IAdCommonApi, C18WB> LIZ() {
        C1571770qtY c1571770qtY = C1571770qtY.a;
        IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) c1571770qtY.getService(IAdNetworkDepend.class);
        C18WB c18wb = (C18WB) c1571770qtY.getService(C18WB.class);
        if (c18wb != null && iAdNetworkDepend != null) {
            return new Pair<>(iAdNetworkDepend.LIZIZ(IAdCommonApi.class, c18wb.LIZ()), c18wb);
        }
        return null;
    }

    public static void LIZJ() {
        boolean z;
        long j = C18WZ.LJIJJ;
        if (C18WZ.LJIJ == 0) {
            z = true;
        } else {
            z = false;
        }
        int i = C18WZ.LIZLLL().LJIILLIIL;
        if ("1128".equals(C18WZ.LIZ().LIZIZ())) {
            if (i == 3) {
                return;
            }
            if (!z) {
                if (i == 1) {
                    return;
                }
            } else {
                if (i == 2) {
                    return;
                }
                if (C18WZ.LIZLLL().LJIIZILJ && LIZIZ) {
                    SplashAdLogger.REQUEST.aLogD("BDASplashWebService", "端智能请求后，跳过一次热启动请求", 0L);
                    return;
                }
            }
        }
        LIZIZ = false;
        if (z && !C18WZ.LIZLLL().LJIJI) {
            j = 0;
        }
        C565940M1l.LIZJ(j, new Runnable() { // from class: X.18WH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C18WZ.LIZIZ().submit(new Runnable() { // from class: X.18WG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C18WD.LIZ().getClass();
                        new C18WK().LIZ();
                    }
                });
            }
        });
    }

    public static void LIZIZ(final C18YD c18yd) {
        SplashAdLogger.REQUEST.aLogI("BDASplashWebService", "发送 ACK 请求", c18yd.k);
        final Future<?> futureSubmit = C18WZ.LIZIZ.submit(new Runnable() { // from class: X.18W9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject;
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                StringBuilder sb = new StringBuilder(5120);
                try {
                    sb.append("/api/ad/v2/ack/splash/");
                    sb.append("?_unused=0");
                    sb.append((CharSequence) C21342318Xi.LJII());
                    sb.append("&refresh_num=");
                    sb.append(C18WR.LJII().LJIIJ());
                    sb.append("&is_cold_start=");
                    sb.append(C18WZ.LJIJ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.SplashAdUtils", "getSplashShowAckUrl", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                String string = sb.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("ad_id", c18yd.k);
                    jSONObject3.put("log_extra", c18yd.getLogExtra());
                    jSONObject3.put("timestamp", jCurrentTimeMillis);
                    jSONObject3.put("position", 0);
                    jSONArray.put(jSONObject3);
                    jSONObject2.put("ads", jSONArray);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.ad.spl.co.se.BDASplashWebService$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                int i = 0;
                do {
                    Pair<IAdCommonApi, C18WB> pairLIZ = C18WI.LIZ();
                    if (pairLIZ != null) {
                        try {
                            SsResponse<String> ssResponseExecute = ((IAdCommonApi) pairLIZ.first).doPostJson(string, C0E4M.LIZ(jSONObject2), null, C1147780frh.LIZ(((C18WB) pairLIZ.second).LIZIZ()), true).execute();
                            C18W8 c18w8 = new C18W8();
                            c18w8.LIZIZ = ssResponseExecute.isSuccessful();
                            c18w8.LIZ = new JSONObject(ssResponseExecute.body());
                            C18W6 c18w6 = new C18W6(c18w8);
                            if (c18w6.LIZIZ && (jSONObject = c18w6.LIZ) != null && jSONObject.optInt("code", -1) == 30001) {
                                i++;
                            } else {
                                return;
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.ad.spl.co.se.bda4", "rea1senackrene", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            return;
                        }
                    } else {
                        return;
                    }
                } while (i < 4);
            }
        });
        LIZJ.execute(new Runnable() { // from class: X.18WJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C18YD c18yd2;
                try {
                    try {
                        C18WI.LIZ = true;
                        futureSubmit.get(5L, TimeUnit.SECONDS);
                        SplashAdLogger.REQUEST.d("BDASplashWebService", "show ack ends...");
                        c18yd2 = c18yd;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.se.BDASplashWebService$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C18YD c18yd3 = c18yd;
                        if (c18yd3.L != -100 && !c18yd3.H1) {
                        }
                    }
                    if (c18yd2.L != -100 && !c18yd2.H1) {
                        C18WI.LIZJ();
                    }
                } catch (Throwable th) {
                    C18YD c18yd4 = c18yd;
                    if (c18yd4.L != -100 && !c18yd4.H1) {
                        C18WI.LIZJ();
                    }
                    throw th;
                }
            }
        });
    }
}
