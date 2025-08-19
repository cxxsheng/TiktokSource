package com.byted.cast.common.ble;

import android.content.Context;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class WifiUtils {
    public static boolean isBlePublish;

    public static DhcpInfo com_byted_cast_common_ble_WifiUtils_1901631701_android_net_wifi_WifiManager_getDhcpInfo(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102312, wifiManager)) {
            return wifiManager.getDhcpInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102312, wifiManager, objArr)) {
            return wifiManager.getDhcpInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/net/DhcpInfo;");
        extraInfo.setHashTokenValue(1901631701);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, "android.net.DhcpInfo", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (DhcpInfo) resultPreInvoke.getReturnValue();
        }
        DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
        heliosApiHook.postInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, dhcpInfo, extraInfo, true);
        return dhcpInfo;
    }

    public static DhcpInfo com_byted_cast_common_ble_WifiUtils_365299660_android_net_wifi_WifiManager_getDhcpInfo(WifiManager wifiManager) {
        if (HeliosOptimize.shouldSkip(102312, wifiManager)) {
            return wifiManager.getDhcpInfo();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102312, wifiManager, objArr)) {
            return wifiManager.getDhcpInfo();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Landroid/net/DhcpInfo;");
        extraInfo.setHashTokenValue(365299660);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, "android.net.DhcpInfo", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (DhcpInfo) resultPreInvoke.getReturnValue();
        }
        DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
        heliosApiHook.postInvoke(102312, "android/net/wifi/WifiManager", "getDhcpInfo", wifiManager, objArr, dhcpInfo, extraInfo, true);
        return dhcpInfo;
    }

    public static boolean isBlePublish() {
        return isBlePublish;
    }

    public static void setBlePublish(boolean z) {
        isBlePublish = z;
    }

    public static int getIpAdress(Context context) {
        return com_byted_cast_common_ble_WifiUtils_365299660_android_net_wifi_WifiManager_getDhcpInfo(getWifiManager(context)).ipAddress;
    }

    public static int getNetMaskInt(Context context) {
        return com_byted_cast_common_ble_WifiUtils_1901631701_android_net_wifi_WifiManager_getDhcpInfo(getWifiManager(context)).netmask;
    }

    public static WifiManager getWifiManager(Context context) {
        return (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    public static String getStringIp(int i) {
        String strRelease = "";
        int i2 = 0;
        int i3 = 0;
        do {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append((i >> i3) & 255);
            sb.append(".");
            strRelease = StringBuilderCache.release(sb);
            i2++;
            i3 += 8;
        } while (i2 < 4);
        return strRelease.substring(0, strRelease.length() - 1);
    }

    public static boolean isInSameLAN(Context context, int i, int i2) {
        if (context == null) {
            return false;
        }
        if ((getNetMaskInt(context) & getIpAdress(context)) != (i & i2)) {
            return false;
        }
        return true;
    }
}
