package com.byted.cast.linkcommon.cybergarage.net;

import android.text.TextUtils;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Vector;

/* loaded from: classes41.dex */
public class HostInterface {
    public static boolean USE_LOOPBACK_ADDR = false;
    public static boolean USE_ONLY_IPV4_ADDR = false;
    public static boolean USE_ONLY_IPV6_ADDR = false;
    public static String ifAddress = "";

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-1293342104_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m219xb3f2c4d7(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1293342104);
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

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-1293342104_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m220xab03530a(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1293342104);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-1293342104_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m221x9b6b16c4() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1293342104);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-1676003661_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m222x36545b27(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1676003661);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-1676003661_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m223x8890c861() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-1676003661);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-2080825187_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m224x1c17fd83(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-2080825187);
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

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-2080825187_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m225xcc5940de(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-2080825187);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-2080825187_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m226x21adfa98() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-2080825187);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-341134248_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m227x2d18735b(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-341134248);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-341134248_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m228xd265a695() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-341134248);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-728402465_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m229xbebc2c35(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-728402465);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: com_byted_cast_linkcommon_cybergarage_net_HostInterface_-728402465_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m230x76d626f() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-728402465);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static String com_byted_cast_linkcommon_cybergarage_net_HostInterface_1079500348_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1079500348);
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

    public static Enumeration com_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getInetAddresses(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1208228355);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration com_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getNetworkInterfaces() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1208228355);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static final String getInterface() {
        return ifAddress;
    }

    public static ArrayList<InetAddress> getInetAddress() {
        return getInetAddress(false);
    }

    public static final boolean hasAssignedInterface() {
        if (ifAddress.length() > 0) {
            return true;
        }
        return false;
    }

    public static final String getIPv4Address() {
        int nHostAddresses = getNHostAddresses();
        for (int i = 0; i < nHostAddresses; i++) {
            String hostAddress = getHostAddress(i);
            if (isIPv4Address(hostAddress)) {
                return hostAddress;
            }
        }
        return "";
    }

    public static final String getIPv6Address() {
        int nHostAddresses = getNHostAddresses();
        for (int i = 0; i < nHostAddresses; i++) {
            String hostAddress = getHostAddress(i);
            if (isIPv6Address(hostAddress)) {
                return hostAddress;
            }
        }
        return "";
    }

    public static final boolean hasIPv4Addresses() {
        int nHostAddresses = getNHostAddresses();
        for (int i = 0; i < nHostAddresses; i++) {
            if (isIPv4Address(getHostAddress(i))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean hasIPv6Addresses() {
        int nHostAddresses = getNHostAddresses();
        for (int i = 0; i < nHostAddresses; i++) {
            if (isIPv6Address(getHostAddress(i))) {
                return true;
            }
        }
        return false;
    }

    public static final ArrayList<String> getHostAddresses() {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Enumeration enumerationM221x9b6b16c4 = m221x9b6b16c4();
            while (enumerationM221x9b6b16c4.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) enumerationM221x9b6b16c4.nextElement();
                if (isUsableInterface(networkInterface)) {
                    Enumeration enumerationM220xab03530a = m220xab03530a(networkInterface);
                    while (enumerationM220xab03530a.hasMoreElements()) {
                        InetAddress inetAddress = (InetAddress) enumerationM220xab03530a.nextElement();
                        if (isUsableAddress(inetAddress)) {
                            arrayList.add(m219xb3f2c4d7(inetAddress));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static final int getNHostAddresses() {
        if (hasAssignedInterface()) {
            return 1;
        }
        int i = 0;
        try {
            Enumeration enumerationM230x76d626f = m230x76d626f();
            while (enumerationM230x76d626f.hasMoreElements()) {
                Enumeration enumerationM229xbebc2c35 = m229xbebc2c35((NetworkInterface) enumerationM230x76d626f.nextElement());
                while (enumerationM229xbebc2c35.hasMoreElements()) {
                    if (isUsableAddress((InetAddress) enumerationM229xbebc2c35.nextElement())) {
                        i++;
                    }
                }
            }
        } catch (Exception e) {
            Debug.warning(e);
        }
        return i;
    }

    public static final InetAddress[] getHostAddress() {
        InetAddress[] inetAddressArr = new InetAddress[1];
        try {
            Enumeration enumerationM223x8890c861 = m223x8890c861();
            while (enumerationM223x8890c861.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) enumerationM223x8890c861.nextElement();
                if (networkInterface != null) {
                    String name = networkInterface.getName();
                    if (!TextUtils.isEmpty(name) && name.startsWith("wlan")) {
                        Enumeration enumerationM222x36545b27 = m222x36545b27(networkInterface);
                        while (enumerationM222x36545b27.hasMoreElements()) {
                            InetAddress inetAddress = (InetAddress) enumerationM222x36545b27.nextElement();
                            if (isUsableAddress(inetAddress)) {
                                inetAddressArr[0] = inetAddress;
                                return inetAddressArr;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return inetAddressArr;
    }

    public static final void setInterface(String str) {
        ifAddress = str;
    }

    public static final boolean isUsableAddress(InetAddress inetAddress) {
        return isUsableAddress(inetAddress, false);
    }

    public static final boolean isIPv4Address(String str) {
        if (!(InetAddress.getByName(str) instanceof Inet4Address)) {
            return false;
        }
        return true;
    }

    public static final boolean isIPv6Address(String str) {
        if (!(InetAddress.getByName(str) instanceof Inet6Address)) {
            return false;
        }
        return true;
    }

    public static final String getHostAddress(int i) {
        if (hasAssignedInterface()) {
            return getInterface();
        }
        try {
            Enumeration enumerationM226x21adfa98 = m226x21adfa98();
            int i2 = 0;
            while (enumerationM226x21adfa98.hasMoreElements()) {
                Enumeration enumerationM225xcc5940de = m225xcc5940de((NetworkInterface) enumerationM226x21adfa98.nextElement());
                while (enumerationM225xcc5940de.hasMoreElements()) {
                    InetAddress inetAddress = (InetAddress) enumerationM225xcc5940de.nextElement();
                    if (isUsableAddress(inetAddress)) {
                        if (i2 < i) {
                            i2++;
                        } else {
                            return m224x1c17fd83(inetAddress);
                        }
                    }
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static ArrayList<InetAddress> getInetAddress(boolean z) {
        ArrayList<InetAddress> arrayList = new ArrayList<>();
        try {
            Enumeration enumerationM228xd265a695 = m228xd265a695();
            while (enumerationM228xd265a695.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) enumerationM228xd265a695.nextElement();
                if (isUsableInterface(networkInterface)) {
                    Enumeration enumerationM227x2d18735b = m227x2d18735b(networkInterface);
                    while (enumerationM227x2d18735b.hasMoreElements()) {
                        InetAddress inetAddress = (InetAddress) enumerationM227x2d18735b.nextElement();
                        if (isUsableAddress(inetAddress, z)) {
                            arrayList.add(inetAddress);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public static boolean isUsableInterface(NetworkInterface networkInterface) {
        if (networkInterface == null) {
            return false;
        }
        String name = networkInterface.getName();
        if (TextUtils.isEmpty(name) || name.startsWith("dummy") || name.startsWith("lo") || name.startsWith("rmnet") || name.startsWith("rev_rmnet") || name.startsWith("sit")) {
            return false;
        }
        return true;
    }

    public static final InetAddress[] getInetAddress(int i, String[] strArr) throws SocketException {
        Enumeration enumerationCom_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getNetworkInterfaces;
        if (strArr != null) {
            Vector vector = new Vector();
            for (String str : strArr) {
                try {
                    NetworkInterface byName = NetworkInterface.getByName(str);
                    if (byName != null) {
                        vector.add(byName);
                    }
                } catch (SocketException unused) {
                }
            }
            enumerationCom_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getNetworkInterfaces = vector.elements();
        } else {
            try {
                enumerationCom_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getNetworkInterfaces = com_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getNetworkInterfaces();
            } catch (SocketException unused2) {
                return null;
            }
        }
        ArrayList arrayList = new ArrayList();
        while (enumerationCom_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getNetworkInterfaces.hasMoreElements()) {
            Enumeration enumerationCom_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getInetAddresses = com_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getInetAddresses((NetworkInterface) enumerationCom_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getNetworkInterfaces.nextElement());
            while (enumerationCom_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getInetAddresses.hasMoreElements()) {
                InetAddress inetAddress = (InetAddress) enumerationCom_byted_cast_linkcommon_cybergarage_net_HostInterface_1208228355_java_net_NetworkInterface_getInetAddresses.nextElement();
                if ((i & 256) != 0 || !inetAddress.isLoopbackAddress()) {
                    if ((i & 1) != 0 && (inetAddress instanceof Inet4Address)) {
                        arrayList.add(inetAddress);
                    } else if ((i & 16) != 0 && (inetAddress instanceof InetAddress)) {
                        arrayList.add(inetAddress);
                    }
                }
            }
        }
        return (InetAddress[]) arrayList.toArray(new InetAddress[0]);
    }

    public static final boolean isUsableAddress(InetAddress inetAddress, boolean z) {
        if (!USE_LOOPBACK_ADDR && inetAddress.isLoopbackAddress()) {
            return false;
        }
        if (z && (inetAddress instanceof Inet6Address) && inetAddress.isLinkLocalAddress() && !TextUtils.isEmpty(com_byted_cast_linkcommon_cybergarage_net_HostInterface_1079500348_java_net_InetAddress_getHostAddress(inetAddress)) && com_byted_cast_linkcommon_cybergarage_net_HostInterface_1079500348_java_net_InetAddress_getHostAddress(inetAddress).contains("wlan0")) {
            return true;
        }
        if (USE_ONLY_IPV4_ADDR && (inetAddress instanceof Inet6Address)) {
            return false;
        }
        if ((USE_ONLY_IPV6_ADDR && (inetAddress instanceof Inet4Address)) || inetAddress == null || inetAddress.isLinkLocalAddress()) {
            return false;
        }
        return true;
    }

    public static final String getHostURL(String str, int i, String str2) {
        if (isIPv6Address(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(str);
            sb.append("]");
            str = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("http://");
        sb2.append(str);
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(Integer.toString(i));
        sb2.append(str2);
        return StringBuilderCache.release(sb2);
    }
}
