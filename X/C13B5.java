package X;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.common.util.NetworkUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13B5, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13B5 {
    public static long LIZIZ;
    public static long LIZLLL;
    public static C13B7 LJ;
    public static long LJFF;
    public static int LJI;
    public static long LJII;
    public static String LIZ = "";
    public static int LIZJ = -1;

    static {
        C13B7 c13b7 = new C13B7();
        LJ = c13b7;
        c13b7.LIZJ = 0;
        c13b7.LIZIZ = 0;
        c13b7.LIZ = 0;
    }

    public static int LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJII > 30000) {
            int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
            LJI = effectiveConnectionType;
            if (effectiveConnectionType < 0) {
                LJI = 0;
            }
            LJII = jCurrentTimeMillis;
        }
        return LJI;
    }

    public static C13B7 LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJFF > 30000) {
            try {
                C13B7 networkQuality = TTNetInit.getNetworkQuality();
                if (networkQuality != null) {
                    LJ = networkQuality;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mln1", "gnetqua", "java/lang/Exception", ProfileManager.VERSION);
            }
            LJFF = jCurrentTimeMillis;
        }
        return LJ;
    }

    public static String LIZJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ > 30000) {
            String networkAccessType = NetworkUtils.getNetworkAccessType(AppContextManager.INSTANCE.getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(networkAccessType, "getNetworkAccessType(...)");
            LIZ = networkAccessType;
            LIZIZ = jCurrentTimeMillis;
        }
        return LIZ;
    }

    public static int LIZLLL() {
        C13B6 c13b6;
        WifiInfo wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZLLL > 30000) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            synchronized (C13B6.class) {
                if (C13B6.LIZIZ == null) {
                    C13B6.LIZIZ = new C13B6(applicationContext);
                }
                c13b6 = C13B6.LIZIZ;
            }
            c13b6.getClass();
            try {
                if (com.ss.android.common.util.NetworkUtils.getNetworkType(applicationContext) == NetworkUtils.NetworkType.WIFI && (wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo((WifiManager) applicationContext.getSystemService("wifi"))) != null) {
                    c13b6.LIZ = wifiInfoCom_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo.getRssi();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pho33", "gsig1i", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            int i = c13b6.LIZ;
            if (!C19940112tI.LIZLLL(Integer.valueOf(i))) {
                LIZJ = i;
            }
            LIZLLL = jCurrentTimeMillis;
        }
        return LIZJ;
    }
}
