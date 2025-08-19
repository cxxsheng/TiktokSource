package X;

import Y.ARunnableS54S1100000_44;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18XO, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XO {
    public static volatile C18XO LIZIZ;
    public final TransmitHandler LIZ;

    public C18XO() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SplashAdEventLogManager_<init>_mMainHandler");
        this.LIZ = transmitHandler;
    }

    public static C18XO LIZ() {
        if (LIZIZ == null) {
            synchronized (C18XO.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C18XO();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZJ(boolean z) {
        int i;
        HashMap<String, Object> map = new HashMap<>();
        if (C18WZ.LJIJ == 0) {
            i = 1;
        } else {
            i = 0;
        }
        map.put("is_hot_launch", Integer.valueOf(i));
        HashMap<String, Object> map2 = new HashMap<>();
        map.put("status", Integer.valueOf(z ? 1 : 0));
        map2.put("log_extra", C18W1.LIZIZ().LIZJ());
        LIZLLL(null, 84378473382L, "response", map2, map);
    }

    public static int LIZIZ(C18YD c18yd) {
        int i;
        C21351818aP c21351818aP = c18yd.p1;
        if (c21351818aP != null && !TextUtils.isEmpty(c21351818aP.LIZ())) {
            i = 1501;
        } else {
            i = -1;
        }
        C21363818cL c21363818cL = c18yd.p;
        if (c21363818cL != null) {
            int i2 = c21363818cL.LIZ;
            if (i2 != 2) {
                if (i2 != 5) {
                    if (i2 != 13) {
                        if (i2 != 9999) {
                            i = i2;
                        } else {
                            C21356718bC c21356718bC = c21363818cL.LJJ;
                            if (c21356718bC != null) {
                                i = c21356718bC.LIZ;
                            }
                        }
                    } else {
                        C21353718ai c21353718ai = c21363818cL.LJIIIIZZ;
                        if (c21353718ai != null) {
                            if (c21353718ai.LIZ == 0) {
                                i = 1301;
                            } else {
                                i = 1302;
                            }
                        }
                    }
                } else {
                    C21364518cS c21364518cS = c21363818cL.LIZLLL;
                    if (c21364518cS != null) {
                        if (c21364518cS.LIZ == 1) {
                            i = 502;
                        } else {
                            i = 501;
                        }
                    }
                }
            } else {
                C21364118cO c21364118cO = c21363818cL.LIZJ;
                if (c21364118cO != null) {
                    if (c21364118cO.LJ == 1) {
                        i = 202;
                    } else {
                        i = 201;
                    }
                }
            }
        }
        C18YE c18ye = c18yd.b1;
        if (c18ye != null && c18ye.LIZ() && c18ye.LIZ == 3) {
            return 1401;
        }
        return i;
    }

    public void onEvent(String str, Map<String, Object> map) {
        C18WZ.LIZIZ().execute(new ARunnableS54S1100000_44(map, str, 8));
    }

    public void onEvent(final long j, final String str, final String str2, final JSONObject jSONObject) {
        C18WZ.LIZIZ().execute(new Runnable() { // from class: X.18XN
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject2 = jSONObject;
                String str3 = str;
                String str4 = str2;
                long j2 = j;
                if (jSONObject2 != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("ad_extra_data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    long jOptLong = jSONObject2.optLong("ad_fetch_time", 0L);
                    if (jOptLong != 0) {
                        try {
                            jSONObjectOptJSONObject.putOpt("ad_fetch_time", Long.valueOf(jOptLong));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ev.spl16", "lameve3", "org/json/JSONException", ProfileManager.VERSION);
                            SplashAdLogger.DEFAULT.d("SplashAdEventLogManager", "error in transferring ad fetch time");
                        }
                    }
                    int i = 1;
                    if (C18WZ.LJIJ == 1) {
                        i = 0;
                    }
                    jSONObjectOptJSONObject.putOpt("is_hot_launch", Integer.valueOf(i));
                    jSONObjectOptJSONObject.putOpt("current_time", C21348118Zo.LIZ(System.currentTimeMillis()));
                    jSONObjectOptJSONObject.putOpt("sdk_name", "splash_ad");
                    jSONObjectOptJSONObject.putOpt("sdk_version", "3.1.34-rc.2");
                    jSONObject2.putOpt("ad_extra_data", jSONObjectOptJSONObject);
                    jSONObject2.put("is_ad_event", ProfileManager.VERSION);
                }
                IAdEventDepend iAdEventDepend = (IAdEventDepend) C1571770qtY.a.getService(IAdEventDepend.class);
                if (iAdEventDepend != null) {
                    iAdEventDepend.onAdEvent(str3, str4, j2, 0L, jSONObject2, null);
                }
            }
        });
    }

    public void onEvent(final long j, final String str, final String str2, final JSONObject jSONObject, int i) {
        if (i > 5) {
            return;
        }
        if (C18WZ.LIZIZ() == null) {
            final int i2 = i + 1;
            this.LIZ.postDelayed(new Runnable() { // from class: X.18XF
                @Override // java.lang.Runnable
                public final void run() {
                    C18XO c18xo = this.a;
                    long j2 = j;
                    String str3 = str;
                    String str4 = str2;
                    JSONObject jSONObject2 = jSONObject;
                    int i3 = i2;
                    c18xo.getClass();
                    try {
                        c18xo.onEvent(j2, str3, str4, jSONObject2, i3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.ev.spl16", "lameve2", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }, 5000L);
        } else {
            onEvent(j, str, str2, jSONObject);
        }
    }

    public final void LIZLLL(C18YD c18yd, long j, String str, HashMap<String, Object> map, HashMap<String, Object> map2) {
        String str2;
        long j2 = j;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            C401301aS.LIZ(map, jSONObject);
            C401301aS.LIZ(map2, jSONObject2);
            if (c18yd != null) {
                if (!TextUtils.isEmpty(c18yd.getLogExtra())) {
                    jSONObject.put("log_extra", c18yd.getLogExtra());
                }
                jSONObject.put("ad_fetch_time", c18yd.c);
                jSONObject2.putOpt("load_type", Integer.valueOf(c18yd.F));
                if (c18yd.LJJJJI()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                jSONObject2.putOpt("is_topview", str2);
                jSONObject2.putOpt("splash_ad_type", Integer.valueOf(c18yd.B));
                jSONObject2.putOpt("real_show_splash_ad_type", Integer.valueOf(c18yd.LJFF()));
            }
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
            jSONObject.putOpt("ad_extra_data", jSONObject2);
            if (c18yd != null) {
                j2 = c18yd.k;
            }
            onEvent(j2, "splash_ad", str, jSONObject, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.ev.spl16", "senspe", "java/lang/Throwable", ProfileManager.VERSION);
            SplashAdLogger.DEFAULT.d("SplashAdEventLogManager", "error in putting log_extra into json");
        }
    }
}
