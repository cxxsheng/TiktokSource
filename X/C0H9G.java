package X;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.IOException;
import java.net.URL;

/* renamed from: X.0H9G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H9G {
    public static void LIZ(Context context, boolean z) throws InterruptedException, IOException {
        WifiManager wifiManager;
        if (context != null && (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) != null) {
            try {
                WifiInfo wifiInfo = (WifiInfo) C0H6S.LIZLLL(context, "wifi", "getConnectionInfo", new Object[0]);
                if (wifiInfo != null) {
                    int networkId = wifiInfo.getNetworkId();
                    wifiManager.disableNetwork(networkId);
                    wifiManager.disconnect();
                    try {
                        if (z) {
                            Thread.sleep(50L);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL("https://security.snssdk.com/passport/token/beat/v2/")).connect();
                            KevaSpAopHook.getSharedPreferences(context, "bd_onekey_special_operate", 0).edit().putBoolean("pure_data_requested", true).commit();
                        } else {
                            Thread.sleep(500L);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.OppoSpecialOperation", "pureDataRequest", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    wifiManager.enableNetwork(networkId, true);
                    wifiManager.reconnect();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ac.pla.onekey.OppoSpecialOperation", "pureDataRequest", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
