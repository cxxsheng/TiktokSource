package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;

/* renamed from: X.0HMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443990HMk {
    public static String LIZ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1681812946);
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

    public static Enumeration LIZIZ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1681812946);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static String LIZJ(Context context) {
        long jCurrentTimeMillis;
        if (context == null) {
            C444500HOj.LIZ("getIpAddress(Context context):context==null");
            return "";
        }
        StringBuilder sb = new StringBuilder("IPUtils.getIpAddress(), isAppForeground=");
        sb.append(C441910HEk.LIZ);
        sb.append(", backgroundTime:");
        if (C441910HEk.LIZ) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - C441910HEk.LIZIZ;
        }
        sb.append(jCurrentTimeMillis);
        C444500HOj.LIZIZ(sb.toString());
        try {
            String strLIZLLL = LIZLLL(context);
            if (TextUtils.isEmpty(strLIZLLL)) {
                return LJ(context);
            }
            return strLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ut.ipu", "getIpAddress", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(android.content.Context r5) {
        /*
            android.content.Context r1 = r5.getApplicationContext()
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r1.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            android.net.NetworkInfo r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(r0)
            r5 = 0
            if (r1 != 0) goto L14
            return r5
        L14:
            boolean r0 = r1.isConnected()
            if (r0 == 0) goto L22
            int r0 = r1.getType()
            r4 = 1
            if (r0 != r4) goto L22
            goto L23
        L22:
            r4 = 0
        L23:
            X.0HPt r0 = X.C1G1S.LJ()     // Catch: java.lang.Exception -> L67
            if (r0 != 0) goto L2a
            return r5
        L2a:
            java.util.Enumeration r3 = r0.getNetworkInterfaces()     // Catch: java.lang.Exception -> L67
        L2e:
            if (r3 == 0) goto L76
            boolean r0 = r3.hasMoreElements()     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L76
            java.lang.Object r1 = r3.nextElement()     // Catch: java.lang.Exception -> L67
            java.net.NetworkInterface r1 = (java.net.NetworkInterface) r1     // Catch: java.lang.Exception -> L67
            if (r1 == 0) goto L2e
            boolean r0 = r1.isUp()     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L2e
            boolean r0 = r1.isLoopback()     // Catch: java.lang.Exception -> L67
            if (r0 != 0) goto L2e
            java.util.Enumeration r2 = LIZIZ(r1)     // Catch: java.lang.Exception -> L67
        L4e:
            if (r2 == 0) goto L2e
            boolean r0 = r2.hasMoreElements()     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L2e
            java.lang.Object r1 = r2.nextElement()     // Catch: java.lang.Exception -> L67
            java.net.InetAddress r1 = (java.net.InetAddress) r1     // Catch: java.lang.Exception -> L67
            boolean r0 = r1 instanceof java.net.Inet4Address     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L4e
            java.lang.String r5 = LIZ(r1)     // Catch: java.lang.Exception -> L67
            if (r4 == 0) goto L4e
            return r5
        L67:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.sd.mobiledata.ut.ipu"
            java.lang.String r0 = "getIpAddressApiLow"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L76:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C443990HMk.LJ(android.content.Context):java.lang.String");
    }

    public static String LIZLLL(Context context) {
        LinkProperties linkProperties;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        Network networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork(connectivityManager);
        String hostAddress = null;
        if (networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork == null || (linkProperties = connectivityManager.getLinkProperties(networkCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetwork)) == null) {
            return null;
        }
        List<LinkAddress> linkAddresses = linkProperties.getLinkAddresses();
        if (linkAddresses != null) {
            for (LinkAddress linkAddress : linkAddresses) {
                if (linkAddress != null) {
                    InetAddress address = linkAddress.getAddress();
                    if (address instanceof Inet4Address) {
                        if (!HeliosOptimize.shouldSkip(102400, address)) {
                            Object[] objArr = new Object[0];
                            if (!HeliosOptimize.shouldSkip(102400, address, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                                extraInfo.setHashTokenValue(714185825);
                                extraInfo.psm = 1;
                                Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", address, objArr, "java.lang.String", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", address, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    hostAddress = (String) resultPreInvoke.getReturnValue();
                                } else {
                                    hostAddress = address.getHostAddress();
                                    heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", address, objArr, hostAddress, extraInfo, true);
                                }
                            }
                        }
                        hostAddress = address.getHostAddress();
                    }
                }
            }
        }
        return hostAddress;
    }
}
