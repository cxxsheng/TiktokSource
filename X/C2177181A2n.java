package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.1A2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177181A2n {
    public static volatile C2177181A2n LJFF;
    public static final Object LJI = new Object();
    public static volatile SharedPreferences LJII;
    public volatile Context LIZ;
    public volatile int LIZIZ;
    public volatile long LIZJ;
    public volatile int LIZLLL;
    public volatile int LJ;

    public static void LIZ(Context context) {
        if (LJFF == null) {
            synchronized (LJI) {
                if (LJFF == null) {
                    LJFF = new C2177181A2n(context);
                }
            }
        }
    }

    public C2177181A2n(Context context) {
        if (context != null) {
            this.LIZ = context.getApplicationContext();
        }
        try {
            if (LJII == null) {
                LJII = KevaSpAopHook.getSharedPreferences(this.LIZ, "image_opt_table", 0);
            }
            SharedPreferences sharedPreferences = LJII;
            this.LIZIZ = sharedPreferences.getInt("image_opt_switch", 0);
            this.LIZJ = sharedPreferences.getLong("image_opt_black_interval", 0L);
            this.LIZLLL = sharedPreferences.getInt("image_opt_failed_times", 0);
            this.LJ = sharedPreferences.getInt("image_opt_limit_count", 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.con1.ImageStrategyController", "incon", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
