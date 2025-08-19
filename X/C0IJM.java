package X;

import O.O;
import android.app.ActivityManager;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;

/* renamed from: X.0IJM, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJM {
    public static long LIZ() {
        long j = -1;
        try {
            Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ActivityManager activityManager = (ActivityManager) appContext.getSystemService("activity");
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                j = memoryInfo.totalMem;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.ut.mem8", "getDeviceMemorySize", "java/lang/Exception", ProfileManager.VERSION);
            C1160410gC4.LIZIZ("MemoryUtils", O.C("getDeviceMemorySize fail:", e.getMessage()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return (j / 1024) / 1024;
    }
}
