package X;

import android.app.Activity;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TimonIgnoreToken;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WGJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WGJ {
    public static final String LIZ = String.valueOf(102301);
    public static final String LIZIZ = String.valueOf(102600);

    static {
        String.valueOf(102601);
    }

    public static WifiInfo LIZ(Context context) {
        Object systemService;
        Context applicationContext;
        WifiInfo wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = null;
        try {
            String str = LIZ;
            TimonIgnoreToken.add(str, "TimonIgnoreApiCall");
            if (context == null || (applicationContext = context.getApplicationContext()) == null) {
                systemService = null;
            } else {
                systemService = applicationContext.getSystemService("wifi");
            }
            if (!(systemService instanceof WifiManager)) {
                systemService = null;
            }
            WifiManager wifiManager = (WifiManager) systemService;
            if (wifiManager != null) {
                wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(wifiManager);
            }
            TimonIgnoreToken.remove(str);
            return wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.timonbase.TimonIgnoreApiCall", "gcon12i", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            } finally {
                TimonIgnoreToken.remove(LIZ);
            }
        }
    }

    public static void LIZIZ(Activity activity, String[] strArr, int i) {
        try {
            String str = LIZIZ;
            TimonIgnoreToken.add(str, "TimonIgnoreApiCall");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add flag ");
            sb.append(str);
            sb.append(' ');
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            C1243720iMR.LIZ("TimonIgnoreApiCall", StringBuilderCache.release(sb));
            activity.requestPermissions(strArr, i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("remove flag ");
            sb2.append(str);
            sb2.append(' ');
            Thread threadCurrentThread2 = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread2, "Thread.currentThread()");
            sb2.append(threadCurrentThread2.getName());
            C1243720iMR.LIZ("TimonIgnoreApiCall", StringBuilderCache.release(sb2));
            TimonIgnoreToken.remove(str);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.timonbase.TimonIgnoreApiCall", "reper4", "java/lang/Throwable", ProfileManager.VERSION);
            } finally {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("remove flag ");
                String str2 = LIZIZ;
                sb3.append(str2);
                sb3.append(' ');
                Thread threadCurrentThread3 = ThreadMethodProxy.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread3, "Thread.currentThread()");
                sb3.append(threadCurrentThread3.getName());
                C1243720iMR.LIZ("TimonIgnoreApiCall", StringBuilderCache.release(sb3));
                TimonIgnoreToken.remove(str2);
            }
        }
    }
}
