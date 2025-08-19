package X;

import android.app.Application;
import android.os.Looper;
import com.bytedance.apm.core.MonitorSharedPreferences;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464220I2f {
    public static void LIZJ() {
        if (Looper.myLooper() != null) {
            try {
                Looper.loop();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.fas.fas19", "ojacra2", "java/lang/Throwable", ProfileManager.VERSION);
                LIZJ();
            }
        }
    }

    @JvmStatic
    public static boolean LIZIZ() {
        Boolean boolValueOf;
        Keva keva;
        if (C464250I2i.LIZLLL == null) {
            Keva keva2 = C464250I2i.LJII;
            if (keva2 != null) {
                boolValueOf = Boolean.valueOf(keva2.getBoolean("fast_boot_last_boot_finish", false));
            } else {
                boolValueOf = null;
            }
            C464250I2i.LIZLLL = boolValueOf;
            if (C452150HhS.LIZLLL(C464250I2i.LJ) && (keva = C464250I2i.LJII) != null) {
                keva.storeBoolean("fast_boot_last_boot_finish", false);
            }
        }
        if (Intrinsics.areEqual(C464250I2i.LIZLLL, Boolean.TRUE) && !C464250I2i.LJIIJ && !C464250I2i.LJIIIZ) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static void LIZ() {
        C0I7R c0i7r;
        long j;
        Keva keva = C464250I2i.LJII;
        if (keva != null) {
            keva.erase("CRASH_STACK");
        }
        Keva keva2 = C464250I2i.LJII;
        if (keva2 != null) {
            keva2.erase("fast_boot_count_key_name");
        }
        Keva keva3 = C464250I2i.LJII;
        if (keva3 != null) {
            keva3.erase("enable_fast_boot_key_name");
        }
        Keva keva4 = C464250I2i.LJII;
        if (keva4 != null) {
            keva4.erase("MOB_CLICK_DOWNLOAD_AND_FIX_SUCCESS");
        }
        Keva keva5 = C464250I2i.LJII;
        if (keva5 != null) {
            keva5.erase("MOB_CLICK_OPT_AND_FIX_SUCCESS");
        }
        Keva keva6 = C464250I2i.LJII;
        if (keva6 != null) {
            keva6.erase("fast_boot_plugin_crash_package");
        }
        Application application = C464250I2i.LJ;
        try {
            if (C464330I2q.LIZ == null) {
                synchronized (C464330I2q.class) {
                    if (C464330I2q.LIZ == null) {
                        C464330I2q.LIZ = MonitorSharedPreferences.getSharedPreferences(application, "monitor_config");
                    }
                }
            }
            try {
                j = C464330I2q.LIZ.getLong("monitor_is_safe_mode_time", 0L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.fas.res17", "glasapmsafmod1ti", "java/lang/Exception", ProfileManager.VERSION);
                j = 0;
            }
            try {
                if (C464330I2q.LIZ.getBoolean("monitor_is_safe_mode", false) && j > 0 && System.currentTimeMillis() - j > 3600000) {
                    ApmDelegate.getInstance().exitSafeMode();
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.sa.sm.fas.res17", "isapmsafmod1", "java/lang/Exception", ProfileManager.VERSION);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.sa.sm.fas.res17", "neeexiapmsafmod1", "java/lang/Exception", ProfileManager.VERSION);
        }
        C464230I2g c464230I2g = C464240I2h.LIZ;
        if (c464230I2g.LIZ.get() && (c0i7r = c464230I2g.LIZIZ) != null) {
            c0i7r.LIZ();
        }
    }
}
