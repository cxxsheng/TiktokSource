package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONObject;

/* renamed from: X.1GOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335771GOm {
    public final Context LIZ;
    public final String LIZIZ;
    public SharedPreferences LIZJ;
    public SharedPreferences.Editor LIZLLL;

    public final void LIZ() {
        SharedPreferences.Editor editorLIZIZ = LIZIZ();
        if (editorLIZIZ == null) {
            return;
        }
        editorLIZIZ.apply();
    }

    public final SharedPreferences.Editor LIZIZ() {
        SharedPreferences sharedPreferencesLIZJ;
        if (this.LIZLLL == null) {
            synchronized (this) {
                if (this.LIZLLL == null && (sharedPreferencesLIZJ = LIZJ()) != null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    this.LIZLLL = sharedPreferencesLIZJ.edit();
                    C2335831GOs c2335831GOsLIZIZ = C2335831GOs.LIZIZ();
                    String str = this.LIZIZ;
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    c2335831GOsLIZIZ.getClass();
                    try {
                        new JSONObject().put("sp", str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ad.adtracker.AdTrackerMonitor", "getSpLogExt", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    try {
                        new JSONObject().put("cost", jUptimeMillis2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.ad.adtracker.mon.bas12", "generateCostObj", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    C1GOZ.LIZ();
                }
            }
        }
        return this.LIZLLL;
    }

    public final SharedPreferences LIZJ() {
        if (this.LIZJ == null) {
            synchronized (this) {
                if (this.LIZJ == null) {
                    try {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        this.LIZJ = KevaSpAopHook.getSharedPreferences(this.LIZ, this.LIZIZ, 0);
                        C2335831GOs c2335831GOsLIZIZ = C2335831GOs.LIZIZ();
                        String str = this.LIZIZ;
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                        c2335831GOsLIZIZ.getClass();
                        try {
                            new JSONObject().put("sp", str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.ad.adtracker.AdTrackerMonitor", "getSpLogExt", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        try {
                            new JSONObject().put("cost", jUptimeMillis2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.ad.adtracker.mon.bas12", "generateCostObj", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        C1GOZ.LIZ();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ad.adtracker.com.SPKVStore", "sp", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return this.LIZJ;
    }

    public C2335771GOm(Context context, String str) {
        this.LIZ = context;
        this.LIZIZ = str;
    }
}
