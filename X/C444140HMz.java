package X;

import android.os.StatFs;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0HMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444140HMz {
    public static int LIZ;
    public static final int[] LIZIZ = new int[3];

    public static long LIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104012, statFs)) {
            return statFs.getAvailableBlocksLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104012, statFs, objArr)) {
            return statFs.getAvailableBlocksLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1180379555);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, Long.valueOf(availableBlocksLong), extraInfo, true);
        return availableBlocksLong;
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
        extraInfo.setHashTokenValue(1047502296);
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

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00be, code lost:
    
        r13[0] = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ() throws java.io.IOException {
        /*
            int r0 = X.C444140HMz.LIZ
            if (r0 != 0) goto Le8
            int[] r13 = X.C444140HMz.LIZIZ
            r12 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Exception -> Ld5
            java.lang.String r0 = "/proc/cpuinfo"
            r5.<init>(r0)     // Catch: java.lang.Exception -> Ld5
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> Ld5
            r4.<init>(r5)     // Catch: java.lang.Exception -> Ld5
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Exception -> Ld5
            r3.<init>(r4)     // Catch: java.lang.Exception -> Ld5
            java.lang.String r6 = "processor"
            java.lang.String r2 = "features"
            java.lang.String r1 = "model name"
        L1f:
            java.lang.String r8 = r3.readLine()     // Catch: java.lang.Throwable -> Lca
            if (r8 == 0) goto Lc0
            java.lang.String r7 = "\t"
            java.lang.String r0 = ""
            java.lang.String r7 = r8.replaceAll(r7, r0)     // Catch: java.lang.Throwable -> Lca
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> Lca
            java.lang.String r7 = r7.toLowerCase(r0)     // Catch: java.lang.Throwable -> Lca
            java.lang.String r0 = ":"
            java.lang.String[] r7 = r7.split(r0)     // Catch: java.lang.Throwable -> Lca
            int r0 = r7.length     // Catch: java.lang.Throwable -> Lca
            r8 = 2
            if (r0 != r8) goto L1f
            r0 = r7[r12]     // Catch: java.lang.Throwable -> Lca
            java.lang.String r11 = r0.trim()     // Catch: java.lang.Throwable -> Lca
            r10 = 1
            r0 = r7[r10]     // Catch: java.lang.Throwable -> Lca
            java.lang.String r7 = r0.trim()     // Catch: java.lang.Throwable -> Lca
            if (r7 == 0) goto L1f
            if (r11 == 0) goto L1f
            int r0 = r11.compareTo(r6)     // Catch: java.lang.Throwable -> Lca
            java.lang.String r9 = "intel"
            if (r0 != 0) goto L6f
            java.lang.String r0 = "armv"
            boolean r0 = r7.contains(r0)     // Catch: java.lang.Throwable -> Lca
            if (r0 != 0) goto Lbe
            java.lang.String r0 = "aarch64"
            boolean r0 = r7.contains(r0)     // Catch: java.lang.Throwable -> Lca
            if (r0 != 0) goto Lbe
            boolean r0 = r7.contains(r9)     // Catch: java.lang.Throwable -> Lca
            if (r0 == 0) goto L1f
            r13[r12] = r8     // Catch: java.lang.Throwable -> Lca
            goto Lc0
        L6f:
            int r0 = r11.compareToIgnoreCase(r2)     // Catch: java.lang.Throwable -> Lca
            if (r0 != 0) goto La4
            java.lang.String r0 = "neon"
            boolean r0 = r7.contains(r0)     // Catch: java.lang.Throwable -> Lca
            if (r0 != 0) goto La0
            java.lang.String r0 = "thumb"
            boolean r0 = r7.contains(r0)     // Catch: java.lang.Throwable -> Lca
            if (r0 != 0) goto La0
            java.lang.String r0 = "vfpv"
            boolean r0 = r7.contains(r0)     // Catch: java.lang.Throwable -> Lca
            if (r0 != 0) goto La0
            java.lang.String r0 = "asimd"
            boolean r0 = r7.contains(r0)     // Catch: java.lang.Throwable -> Lca
            if (r0 != 0) goto La0
            java.lang.String r0 = "simd"
            boolean r0 = r7.contains(r0)     // Catch: java.lang.Throwable -> Lca
            if (r0 == 0) goto L1f
        La0:
            r13[r12] = r10     // Catch: java.lang.Throwable -> Lca
            goto L1f
        La4:
            int r0 = r11.compareToIgnoreCase(r1)     // Catch: java.lang.Throwable -> Lca
            if (r0 != 0) goto L1f
            boolean r0 = r7.contains(r9)     // Catch: java.lang.Throwable -> Lca
            if (r0 == 0) goto Lb3
            r13[r12] = r8     // Catch: java.lang.Throwable -> Lca
            goto Lc0
        Lb3:
            java.lang.String r0 = "arm"
            boolean r0 = r7.contains(r0)     // Catch: java.lang.Throwable -> Lca
            if (r0 == 0) goto L1f
            r13[r12] = r10     // Catch: java.lang.Throwable -> Lca
            goto Lc0
        Lbe:
            r13[r12] = r10     // Catch: java.lang.Throwable -> Lca
        Lc0:
            r3.close()     // Catch: java.lang.Exception -> Ld5
            r4.close()     // Catch: java.lang.Exception -> Ld5
            r5.close()     // Catch: java.lang.Exception -> Ld5
            goto Le4
        Lca:
            r0 = move-exception
            r3.close()     // Catch: java.lang.Exception -> Ld5
            r4.close()     // Catch: java.lang.Exception -> Ld5
            r5.close()     // Catch: java.lang.Exception -> Ld5
            throw r0     // Catch: java.lang.Exception -> Ld5
        Ld5:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.ttm2.ut.HardWareInfo"
            java.lang.String r0 = "getCpuInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Le4:
            r0 = r13[r12]
            X.C444140HMz.LIZ = r0
        Le8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C444140HMz.LIZJ():void");
    }
}
