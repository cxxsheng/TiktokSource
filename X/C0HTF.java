package X;

import android.content.Context;
import android.os.StatFs;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HTF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTF {
    public static long LIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104013, statFs)) {
            return statFs.getAvailableBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104013, statFs, objArr)) {
            return statFs.getAvailableBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-121209174);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBytes = statFs.getAvailableBytes();
        heliosApiHook.postInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, Long.valueOf(availableBytes), extraInfo, true);
        return availableBytes;
    }

    public static long LIZIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-121209174);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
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
        extraInfo.setHashTokenValue(-152876970);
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

    public static long LIZLLL(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104020, statFs)) {
            return statFs.getFreeBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104020, statFs, objArr)) {
            return statFs.getFreeBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(973568938);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104020, "android/os/StatFs", "getFreeBytes", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104020, "android/os/StatFs", "getFreeBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long freeBytes = statFs.getFreeBytes();
        heliosApiHook.postInvoke(104020, "android/os/StatFs", "getFreeBytes", statFs, objArr, Long.valueOf(freeBytes), extraInfo, true);
        return freeBytes;
    }

    public static String LJ(long j) {
        return j <= 52428800 ? "0 - 50M" : j <= 104857600 ? "50M - 100M" : j <= 1073741824 ? "100M - 1G" : "1G - ";
    }

    public static long LJFF() {
        Context contextLJ = C1264990iuk.LJ();
        long jLIZLLL = 0;
        if (contextLJ == null) {
            return 0L;
        }
        try {
            jLIZLLL = LIZLLL(new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLJ).getPath()));
            return jLIZLLL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.Storage", "getFreeSize", "java/lang/Throwable", ProfileManager.VERSION);
            return jLIZLLL;
        }
    }
}
