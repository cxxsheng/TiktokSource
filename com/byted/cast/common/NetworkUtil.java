package com.byted.cast.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.IHostAddressAdapter;
import com.byted.cast.common.api.IWifiAdapter;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.network.NetworkManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class NetworkUtil {
    public static Handler sUpdateHandler;
    public static HandlerThread sUpdateThread;
    public static final String TAG = "NetworkUtil";
    public static boolean sIsVpnInUse = false;
    public static boolean sIsWifiProxyInUse = false;
    public static long sLastUpdateMillisForBaseInfo = 0;
    public static long sLastUpdateMillisForExtraInfo = 0;
    public static Object sUpdateLockForBaseInfo = new Object();
    public static Object sUpdateLockForExtraInfo = new Object();
    public static volatile boolean sFlagIsOnUpdateForBaseInfo = false;
    public static volatile boolean sFlagIsOnUpdateForExtraInfo = false;
    public static String sWifiBandWidth = GeckoXAdapter.INVALID_BUCKET_ID;
    public static String sWifiRTT = GeckoXAdapter.INVALID_BUCKET_ID;
    public static String sWifiLossRate = GeckoXAdapter.INVALID_BUCKET_ID;
    public static String sConnectionIpAdd = "";
    public static List<String> sIPAddrList = Collections.synchronizedList(new ArrayList());
    public static NetworkType sNetworkType = NetworkType.UNKNOWN;

    public enum NetworkType {
        UNKNOWN,
        NONE,
        WIFI,
        MOBILE,
        WIRED,
        HOTSPOT
    }

    public static String com_byted_cast_common_NetworkUtil_1795003391_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1795003391);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static Enumeration com_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getInetAddresses(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1795003391);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration com_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getNetworkInterfaces() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1795003391);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static Enumeration com_byted_cast_common_NetworkUtil_2010192845_java_net_NetworkInterface_getNetworkInterfaces() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(2010192845);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static String com_byted_cast_common_NetworkUtil_54657935_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(54657935);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static Enumeration com_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getInetAddresses(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(54657935);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration com_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getNetworkInterfaces() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(54657935);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static String getConnectionIpAdd() {
        return sConnectionIpAdd;
    }

    public static boolean isVpnInUse() {
        return sIsVpnInUse;
    }

    public static boolean isWifiProxy() {
        return sIsWifiProxyInUse;
    }

    public static void updateVpnAndWifiProxyStatus() {
        updateVpnStatus();
        updateWifiProxyStatus();
    }

    public static String getWifiBandWidth() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sWifiBandWidth);
        sb.append("Mbps");
        return StringBuilderCache.release(sb);
    }

    public static String getWifiLossRate() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sWifiLossRate);
        sb.append("%");
        return StringBuilderCache.release(sb);
    }

    public static String getWifiRTT() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sWifiRTT);
        sb.append("ms");
        return StringBuilderCache.release(sb);
    }

    public static void checkAndCreateUpdateThread() {
        if (sUpdateThread == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Network-Info-Update");
            sUpdateThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        if (sUpdateHandler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(sUpdateThread.getLooper()) { // from class: com.byted.cast.common.NetworkUtil.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        com_byted_cast_common_NetworkUtil$1_fork_by_async_handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public void com_byted_cast_common_NetworkUtil$1_fork_by_async_handleMessage(Message message) {
                    super.handleMessage(message);
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            NetworkUtil.updateExtraNetworkInfo();
                            return;
                        }
                        return;
                    }
                    NetworkUtil.updateBaseNetworkInfo();
                }
            };
            QmiHandler.setName2(transmitHandler, "NetworkUtil_checkAndCreateUpdateThread_sUpdateHandler");
            sUpdateHandler = transmitHandler;
        }
    }

    public static void updateBaseNetworkInfo() {
        if (System.currentTimeMillis() - sLastUpdateMillisForBaseInfo >= 60000 && !sFlagIsOnUpdateForBaseInfo) {
            synchronized (sUpdateLockForBaseInfo) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - sLastUpdateMillisForBaseInfo >= 60000 && !sFlagIsOnUpdateForBaseInfo) {
                    sFlagIsOnUpdateForBaseInfo = true;
                    updateLocalIpAddr();
                    sLastUpdateMillisForBaseInfo = jCurrentTimeMillis;
                    sFlagIsOnUpdateForBaseInfo = false;
                }
            }
            sUpdateHandler.sendEmptyMessageDelayed(1, 61000L);
        }
    }

    public static void updateWifiExtraInfo() throws IOException {
        if (getCurrentNetworkType(Constants.sAppContext) != NetworkType.WIFI) {
            sWifiBandWidth = GeckoXAdapter.INVALID_BUCKET_ID;
            sWifiRTT = GeckoXAdapter.INVALID_BUCKET_ID;
            sWifiLossRate = GeckoXAdapter.INVALID_BUCKET_ID;
        } else if (TextUtils.isEmpty(sConnectionIpAdd)) {
            sWifiBandWidth = GeckoXAdapter.INVALID_BUCKET_ID;
            sWifiRTT = GeckoXAdapter.INVALID_BUCKET_ID;
            sWifiLossRate = GeckoXAdapter.INVALID_BUCKET_ID;
        } else {
            updateWifiLinkSpeed();
            updateWifiRTTAndLossRate();
        }
    }

    public static void updateWifiLinkSpeed() {
        ContextManager.CastContext next;
        Iterator<ContextManager.CastContext> it = NetworkManager.getCastContextList().iterator();
        IWifiAdapter wifiAdapter = null;
        while (it.hasNext() && ((next = it.next()) == null || (wifiAdapter = ContextManager.getConfigManager(next).getInitConfig().getWifiAdapter()) == null)) {
        }
        doUpdateWifiLinkSpeed(wifiAdapter);
    }

    public static List<String> getCanConnectLocalIpAddress() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration enumerationCom_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getNetworkInterfaces = com_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getNetworkInterfaces();
            while (enumerationCom_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getNetworkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) enumerationCom_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getNetworkInterfaces.nextElement();
                String name = networkInterface.getName();
                if ("eth0".equalsIgnoreCase(name) || "wlan0".equalsIgnoreCase(name)) {
                    Enumeration enumerationCom_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getInetAddresses = com_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getInetAddresses(networkInterface);
                    while (enumerationCom_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getInetAddresses.hasMoreElements()) {
                        InetAddress inetAddress = (InetAddress) enumerationCom_byted_cast_common_NetworkUtil_1795003391_java_net_NetworkInterface_getInetAddresses.nextElement();
                        if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                            if ("eth0".equalsIgnoreCase(name)) {
                                String strCom_byted_cast_common_NetworkUtil_1795003391_java_net_InetAddress_getHostAddress = com_byted_cast_common_NetworkUtil_1795003391_java_net_InetAddress_getHostAddress(inetAddress);
                                strCom_byted_cast_common_NetworkUtil_1795003391_java_net_InetAddress_getHostAddress.toString();
                                arrayList.add(0, strCom_byted_cast_common_NetworkUtil_1795003391_java_net_InetAddress_getHostAddress);
                            } else {
                                String strCom_byted_cast_common_NetworkUtil_1795003391_java_net_InetAddress_getHostAddress2 = com_byted_cast_common_NetworkUtil_1795003391_java_net_InetAddress_getHostAddress(inetAddress);
                                strCom_byted_cast_common_NetworkUtil_1795003391_java_net_InetAddress_getHostAddress2.toString();
                                arrayList.add(strCom_byted_cast_common_NetworkUtil_1795003391_java_net_InetAddress_getHostAddress2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    public static void updateExtraNetworkInfo() {
        if (System.currentTimeMillis() - sLastUpdateMillisForExtraInfo >= 600000 && !sFlagIsOnUpdateForExtraInfo) {
            synchronized (sUpdateLockForExtraInfo) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - sLastUpdateMillisForExtraInfo >= 600000 && !sFlagIsOnUpdateForExtraInfo) {
                    sFlagIsOnUpdateForExtraInfo = true;
                    updateVpnAndWifiProxyStatus();
                    updateWifiExtraInfo();
                    sLastUpdateMillisForExtraInfo = jCurrentTimeMillis;
                    sFlagIsOnUpdateForExtraInfo = false;
                }
            }
            sUpdateHandler.sendEmptyMessageDelayed(2, 601000L);
        }
    }

    public static void updateLocalIpAddr() {
        ContextManager.CastContext castContext = null;
        boolean zDisableGetHostAddress = false;
        ContextManager.CastContext castContext2 = null;
        for (ContextManager.CastContext castContext3 : NetworkManager.getCastContextList()) {
            if (castContext3 != null) {
                Config initConfig = ContextManager.getConfigManager(castContext3).getInitConfig();
                if (!zDisableGetHostAddress && initConfig.getAppStateListener() != null) {
                    zDisableGetHostAddress = initConfig.getAppStateListener().disableGetHostAddress();
                }
                if (castContext == null && initConfig.getHostAddressAdapter() != null) {
                    castContext = castContext3;
                }
                castContext2 = castContext3;
            }
        }
        if (!zDisableGetHostAddress) {
            if (castContext == null) {
                castContext = castContext2;
            }
            doUpdateLocalIpAddr(castContext);
        }
    }

    public static void updateVpnStatus() {
        try {
            if (com_byted_cast_common_NetworkUtil_2010192845_java_net_NetworkInterface_getNetworkInterfaces() != null) {
                Iterator it = Collections.list(com_byted_cast_common_NetworkUtil_2010192845_java_net_NetworkInterface_getNetworkInterfaces()).iterator();
                while (it.hasNext()) {
                    NetworkInterface networkInterface = (NetworkInterface) it.next();
                    if (TextUtils.equals("tun0", networkInterface.getName()) || TextUtils.equals("ppp0", networkInterface.getName())) {
                        sIsVpnInUse = true;
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            CastLogger castLogger = CastLogger.getInstance();
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isVpnInUse e : ");
            sb.append(th.getLocalizedMessage());
            castLogger.d(str, StringBuilderCache.release(sb));
        }
        sIsVpnInUse = false;
    }

    public static void updateWifiProxyStatus() {
        boolean z;
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (!TextUtils.isEmpty(property) && !TextUtils.equals(property2, GeckoXAdapter.INVALID_BUCKET_ID)) {
                z = true;
            } else {
                z = false;
            }
            sIsWifiProxyInUse = z;
        } catch (Throwable th) {
            CastLogger castLogger = CastLogger.getInstance();
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" isWifiProxy e : ");
            sb.append(th.getLocalizedMessage());
            castLogger.e(str, StringBuilderCache.release(sb));
            sIsWifiProxyInUse = false;
        }
    }

    public static void updateWifiRTTAndLossRate() throws IOException {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ping -c 10 ");
            sb.append(sConnectionIpAdd);
            Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream());
                try {
                    inputStreamReader = new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getErrorStream());
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                            while (true) {
                                try {
                                    String line = bufferedReader2.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    if (line.contains("avg")) {
                                        int iIndexOf = line.indexOf("/", 20) + 1;
                                        sWifiRTT = line.substring(iIndexOf, line.indexOf("/", iIndexOf));
                                    }
                                    if (line.contains("packet loss")) {
                                        line.indexOf("received");
                                        int iIndexOf2 = line.indexOf("%");
                                        sWifiLossRate = line.substring(iIndexOf2 - 3, iIndexOf2).trim();
                                    }
                                } catch (Throwable unused) {
                                    try {
                                        bufferedReader2.close();
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                    }
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                    if (inputStreamReader2 != null) {
                                        try {
                                            inputStreamReader2.close();
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    }
                                    if (inputStreamReader != null) {
                                        try {
                                            inputStreamReader.close();
                                        } catch (IOException e4) {
                                            e4.printStackTrace();
                                        }
                                    }
                                    if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec == null) {
                                        return;
                                    }
                                    processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                                }
                            }
                            while (true) {
                                String line2 = bufferedReader.readLine();
                                if (line2 != null) {
                                    if (!TextUtils.isEmpty(line2)) {
                                        sWifiLossRate = GeckoXAdapter.INVALID_BUCKET_ID;
                                        sWifiRTT = GeckoXAdapter.INVALID_BUCKET_ID;
                                    }
                                } else {
                                    try {
                                        break;
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
                                    }
                                }
                            }
                            bufferedReader2.close();
                            try {
                                bufferedReader.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                            try {
                                inputStreamReader2.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                            try {
                                inputStreamReader.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        } catch (Throwable unused2) {
                            bufferedReader = null;
                        }
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                    inputStreamReader = null;
                }
            } catch (Throwable unused5) {
            }
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
        } catch (Throwable unused6) {
        }
    }

    public static NetworkType getCurrentNetworkType(Context context) {
        return sNetworkType;
    }

    public static List<String> getLocalIpAddr(ContextManager.CastContext castContext) {
        return sIPAddrList;
    }

    public static void setConnectionIpAdd(String str) {
        sConnectionIpAdd = str;
    }

    public static void updateExtraNetworkInfo(Context context) {
        updateExtraNetworkInfoInDelayMillis(context, 0L);
    }

    public static boolean isWifiConnect(Context context) {
        NetworkType currentNetworkType = getCurrentNetworkType(context);
        if (currentNetworkType == null || currentNetworkType != NetworkType.WIFI) {
            return false;
        }
        return true;
    }

    public static void setNetworkType(NetworkType networkType) {
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateNetworkType: ");
        sb.append(networkType);
        castLogger.i(str, StringBuilderCache.release(sb));
        sNetworkType = networkType;
    }

    public static void doUpdateWifiLinkSpeed(IWifiAdapter iWifiAdapter) {
        try {
            WifiManager wifiManager = (WifiManager) Constants.sAppContext.getSystemService("wifi");
            if (iWifiAdapter != null) {
                sWifiBandWidth = String.valueOf(iWifiAdapter.getLinkSpeed(wifiManager));
            } else {
                sWifiBandWidth = String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_getConnectionInfo_com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getConnectionInfo(wifiManager).getLinkSpeed());
            }
        } catch (Throwable unused) {
        }
    }

    public static void doUpdateLocalIpAddr(ContextManager.CastContext castContext) {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration enumerationCom_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getNetworkInterfaces = com_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getNetworkInterfaces();
            while (enumerationCom_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getNetworkInterfaces.hasMoreElements()) {
                Enumeration enumerationCom_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getInetAddresses = com_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getInetAddresses((NetworkInterface) enumerationCom_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getNetworkInterfaces.nextElement());
                while (enumerationCom_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getInetAddresses.hasMoreElements()) {
                    InetAddress inetAddress = (InetAddress) enumerationCom_byted_cast_common_NetworkUtil_54657935_java_net_NetworkInterface_getInetAddresses.nextElement();
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        IHostAddressAdapter hostAddressAdapter = ContextManager.getConfigManager(castContext).getInitConfig().getHostAddressAdapter();
                        if (hostAddressAdapter != null) {
                            arrayList.add(hostAddressAdapter.getHostAddress(inetAddress));
                        } else {
                            arrayList.add(com_byted_cast_common_NetworkUtil_54657935_java_net_InetAddress_getHostAddress(inetAddress));
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        sIPAddrList.clear();
        sIPAddrList.addAll(arrayList);
    }

    public static void updateInstantNetworkInfo(Context context) {
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        castLogger.i(str, "updateInstantNetworkInfo");
        updateNetworkType(context);
        QmiHandler.removeMessages2(sUpdateHandler, 1);
        updateLocalIpAddr();
        CastLogger castLogger2 = CastLogger.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateInstantNetworkInfo: networkType: ");
        sb.append(sNetworkType);
        sb.append(", localIpAddr: ");
        sb.append(sIPAddrList);
        castLogger2.i(str, StringBuilderCache.release(sb));
        updateBaseNetworkInfoInDelayMillis(context, 60000L);
    }

    public static void updateNetworkType(Context context) {
        if (context == null) {
            sNetworkType = NetworkType.UNKNOWN;
            return;
        }
        Context applicationContext = context.getApplicationContext();
        NetworkType networkType = NetworkType.UNKNOWN;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager));
            if (networkCapabilities.hasTransport(1)) {
                networkType = NetworkType.WIFI;
            } else if (networkCapabilities.hasTransport(0)) {
                networkType = NetworkType.MOBILE;
            } else if (networkCapabilities.hasTransport(3)) {
                networkType = NetworkType.WIRED;
            }
        } catch (Throwable th) {
            CastLogger.getInstance().e(TAG, th.getMessage());
        }
        sNetworkType = networkType;
    }

    public static boolean compareFirstTwoSegments(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        if (strArrSplit.length < 2 || strArrSplit2.length < 2 || !strArrSplit[0].equals(strArrSplit2[0]) || !strArrSplit[1].equals(strArrSplit2[1])) {
            return false;
        }
        return true;
    }

    public static String getSameLocalNetworkIP(List<String> list, String str) {
        for (String str2 : list) {
            if (isSameLocalNetworkWithoutMask(str2, str)) {
                return str2;
            }
        }
        for (String str3 : list) {
            if (compareFirstTwoSegments(str3, str)) {
                return str3;
            }
        }
        return list.get(0);
    }

    public static void updateBaseNetworkInfoInDelayMillis(Context context, long j) {
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateBaseNetworkInfo in millis: ");
        sb.append(j);
        castLogger.i(str, StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(sUpdateHandler, 1);
        sLastUpdateMillisForBaseInfo = 0L;
        sFlagIsOnUpdateForBaseInfo = false;
        sUpdateHandler.sendEmptyMessageDelayed(1, j + 1000);
    }

    public static void updateExtraNetworkInfoInDelayMillis(Context context, long j) {
        CastLogger castLogger = CastLogger.getInstance();
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateExtraNetworkInfo in millis: ");
        sb.append(j);
        castLogger.i(str, StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(sUpdateHandler, 2);
        sLastUpdateMillisForExtraInfo = 0L;
        sFlagIsOnUpdateForExtraInfo = false;
        sUpdateHandler.sendEmptyMessageDelayed(2, j + 1000);
    }

    public static String filterIp(List<String> list, String str) {
        if (list != null && list.size() != 0) {
            if (TextUtils.isEmpty(str)) {
                return list.get(0);
            }
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            int iConversionIpToInt = Utils.conversionIpToInt(str);
            String str2 = list.get(0);
            int i = UserPublishActiveness.INVALID_VALUE;
            for (String str3 : list) {
                int iAbs = Math.abs(Utils.conversionIpToInt(str3) ^ iConversionIpToInt);
                if (iAbs < i) {
                    str2 = str3;
                    i = iAbs;
                }
            }
            return str2;
        }
        return "";
    }

    public static boolean isSameLocalNetworkWithoutMask(String str, String str2) throws NumberFormatException {
        if (TextUtils.equals(str, str2)) {
            return true;
        }
        if (str != null && str2 != null) {
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            if (str2.startsWith("/")) {
                str2 = str2.substring(1);
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            if (strArrSplit.length >= 2 && strArrSplit2.length >= 2) {
                if (strArrSplit[0].equals("10") && strArrSplit2[0].equals("10")) {
                    return true;
                }
                if (strArrSplit[0].equals("172") && strArrSplit2[0].equals("172")) {
                    int i = Integer.parseInt(strArrSplit[1]);
                    int i2 = Integer.parseInt(strArrSplit2[1]);
                    if (i >= 16 && i <= 31 && i2 >= 16 && i2 <= 31) {
                        return true;
                    }
                }
                if (strArrSplit[0].equals("192") && strArrSplit2[0].equals("192") && strArrSplit[1].equals("168") && strArrSplit2[1].equals("168")) {
                    return true;
                }
            }
        }
        return false;
    }
}
