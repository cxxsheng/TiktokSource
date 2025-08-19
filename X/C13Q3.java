package X;

import Y.ACallableS225S0000000_40;
import android.content.Context;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Q3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13Q3 implements InterfaceC20213613wJ {
    public static volatile C13Q3 LJII = null;
    public static int LJIIIIZZ = -1;
    public static int LJIIIZ = -1;
    public static int LJIIJ = 0;
    public static int LJIIJJI = -1;
    public static int LJIIL = Integer.MIN_VALUE;
    public static int LJIILIIL = Integer.MIN_VALUE;
    public static int LJIILJJIL;
    public static int LJIILL;
    public static PthreadTimer LJIIZILJ;
    public static long LJIJJ;
    public WeakReference<Context> LIZ;
    public TelephonyManager LIZIZ;
    public C453790Hk6 LIZJ;
    public int LIZLLL;
    public int LJ;
    public final AtomicLong LJFF;
    public final C1238440iDv LJI;
    public static final String[] LJIILLIIL = {"https://www.bytedance.com", "https://www.baidu.com", "https://www.qq.com"};
    public static int LJIJ = -1;
    public static int LJIJI = -1;

    public static int LIZIZ() {
        try {
            return TTNetInit.getNetworkQuality().LIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.man.wea", "gdow9thr4kb", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    public static C13Q3 LIZJ() {
        if (LJII == null) {
            synchronized (C13Q3.class) {
                if (LJII == null) {
                    LJII = new C13Q3();
                }
            }
        }
        return LJII;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0iDv] */
    public C13Q3() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "WeakNetDetectManager_<init>_mHandler");
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = new AtomicLong(0L);
        this.LJI = new TransmitTimerTask() { // from class: X.0iDv
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    this.b.LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }
        };
    }

    public final void LIZ() {
        if (SystemClock.elapsedRealtime() - this.LJFF.get() > 1000) {
            Task.callInBackground(new ACallableS225S0000000_40(0));
            this.LJFF.set(SystemClock.elapsedRealtime());
        }
    }

    @Override // X.InterfaceC20213613wJ
    public final void onTTNetDetectResult(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.optInt("source", 0);
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "result");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                String string = JSONObjectProtectorUtils.getString(jSONObject2, "type");
                if ("tcp_connect".equals(string)) {
                    LIZLLL(jSONArray, i);
                }
                if ("dns_http".equals(string)) {
                    LJIJI = jSONObject2.optInt("error", -1);
                }
                if ("dns_local".equals(string)) {
                    LJIJ = jSONObject2.optInt("error", -1);
                }
                if ("icmp_ping".equals(string)) {
                    jSONObject2.optString("host");
                    LJIIIIZZ = jSONObject2.optInt("ping_times", -1);
                    LJIIIZ = jSONObject2.optInt("succ_times", -1);
                    jSONObject2.optInt("ava_cost", 1000);
                    int iOptInt = jSONObject2.optInt("error", -1);
                    LJIIJJI = iOptInt;
                    if (iOptInt >= -1000) {
                        if (LJIIIZ >= LJIIIIZZ && TTNetInit.getEffectiveConnectionType() > 3) {
                            if (LJIILJJIL == 1) {
                                int i2 = LJIIL;
                                if (i2 != Integer.MAX_VALUE && i2 != Integer.MIN_VALUE && i2 < -80) {
                                    return;
                                }
                                int i3 = LJIILIIL;
                                if (i3 != Integer.MAX_VALUE && i3 != Integer.MIN_VALUE && i3 < -80) {
                                    return;
                                }
                            }
                            if (LJIIIIZZ == LJIIIZ || TTNetInit.getEffectiveConnectionType() >= 6) {
                                LJIILJJIL = 0;
                            }
                        } else {
                            LJIILJJIL = 1;
                        }
                    } else {
                        LJIILJJIL = 1;
                        return;
                    }
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.man.wea", "ottnet1det1res", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZLLL(JSONArray jSONArray, int i) {
        try {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            if (JSONObjectProtectorUtils.getInt(jSONObject, "net_error") != 0) {
                LJIILL = 2;
                return;
            }
            int i2 = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, "duration"), "total");
            this.LIZLLL += i2;
            if (i2 > this.LJ) {
                this.LJ = i2;
            }
            int i3 = 1;
            if (i == jSONArray.length() - 1) {
                int length = this.LIZLLL / jSONArray.length();
                if (length < 500) {
                    LJIILL = 0;
                } else if (length > 500 && length < 2000) {
                    if (jSONArray.length() > 1 && (length = (this.LIZLLL - this.LJ) / (jSONArray.length() - 1)) <= 500) {
                        LJIILL = 0;
                    } else if (length <= 700) {
                        if (TTNetInit.getEffectiveConnectionType() > 3) {
                            i3 = 0;
                        }
                        LJIILL = i3;
                    } else {
                        LJIILL = 1;
                    }
                } else {
                    LJIILL = 1;
                }
                LJIIJ = length;
                this.LIZLLL = 0;
                this.LJ = 0;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.man.wea", "tccon9res", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
