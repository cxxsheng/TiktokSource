package com.bytedance.ad.common.zaid;

import android.content.pm.PackageInfo;
import android.os.StatFs;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* loaded from: classes3.dex */
public final class ZAIDUtils {
    public static final ZAIDUtils LIZIZ = new ZAIDUtils();
    public static volatile ZDataModel LIZ = new ZDataModel();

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
        extraInfo.setHashTokenValue(-1123805297);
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
        extraInfo.setHashTokenValue(-1123805297);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static long LIZJ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104021, statFs)) {
            return statFs.getTotalBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104021, statFs, objArr)) {
            return statFs.getTotalBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(1178713679);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long totalBytes = statFs.getTotalBytes();
        heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, Long.valueOf(totalBytes), extraInfo, true);
        return totalBytes;
    }

    public static long LIZLLL(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(536310093);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static long LJ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101326, packageInfo)) {
            return packageInfo.lastUpdateTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101326, packageInfo, objArr)) {
            return packageInfo.lastUpdateTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(536310093);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.lastUpdateTime;
        heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    private final native int[] getInodeNative();

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011d A[Catch: all -> 0x0183, TRY_LEAVE, TryCatch #4 {all -> 0x0183, blocks: (B:35:0x00e1, B:36:0x0117, B:38:0x011d), top: B:79:0x00e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.0HMe] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ad.common.zaid.ZDataModel LJFF(android.content.Context r23, X.C0HMS r24) throws java.net.SocketException {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ad.common.zaid.ZAIDUtils.LJFF(android.content.Context, X.0HMS):com.bytedance.ad.common.zaid.ZDataModel");
    }
}
