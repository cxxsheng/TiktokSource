package X;

import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;

/* renamed from: X.0HjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453300HjJ extends AbstractC453320HjL {
    public C466050I9g LIZ;

    public static byte[] LIZ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(101701, networkInterface)) {
            return networkInterface.getHardwareAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101701, networkInterface, objArr)) {
            return networkInterface.getHardwareAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(-489673088);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101701, "java/net/NetworkInterface", "getHardwareAddress", networkInterface, objArr, "byte[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (byte[]) resultPreInvoke.getReturnValue() : networkInterface.getHardwareAddress();
    }

    public static Enumeration LIZIZ() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(621179488);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public final List<SubscriptionInfo> LIZJ() {
        SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(this.LIZ.LIZJ);
        if (!HeliosOptimize.shouldSkip(102008, subscriptionManagerFrom)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(102008, subscriptionManagerFrom, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
                extraInfo.setHashTokenValue(1928032902);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102008, "android/telephony/SubscriptionManager", "getActiveSubscriptionInfoList", subscriptionManagerFrom, objArr, "java.util.List", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return (List) resultPreInvoke.getReturnValue();
                }
            }
        }
        return subscriptionManagerFrom.getActiveSubscriptionInfoList();
    }

    public final String LJ() {
        if (Build.VERSION.SDK_INT >= 26 && this.LIZ.LIZJ.getApplicationInfo().targetSdkVersion >= 26) {
            if (!HeliosOptimize.shouldSkip(101200, Build.class)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(101200, Build.class, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                    extraInfo.setHashTokenValue(-1825926076);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String serial = Build.getSerial();
                    heliosApiHook.postInvoke(101200, "android/os/Build", "getSerial", Build.class, objArr, serial, extraInfo, true);
                    return serial;
                }
            }
            return Build.getSerial();
        }
        return "";
    }

    public static String LIZLLL(WifiInfo wifiInfo) {
        if (wifiInfo != null) {
            if (!HeliosOptimize.shouldSkip(101000, wifiInfo)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(101000, wifiInfo, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                    extraInfo.setHashTokenValue(218707135);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(101000, "android/net/wifi/WifiInfo", "getSSID", wifiInfo, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(101000, "android/net/wifi/WifiInfo", "getSSID", wifiInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String ssid = wifiInfo.getSSID();
                    heliosApiHook.postInvoke(101000, "android/net/wifi/WifiInfo", "getSSID", wifiInfo, objArr, ssid, extraInfo, true);
                    return ssid;
                }
            }
            return wifiInfo.getSSID();
        }
        return "";
    }
}
