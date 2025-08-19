package X;

import android.text.TextUtils;
import java.io.File;

/* renamed from: X.0j22, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269510j22 {
    public static boolean LIZ;

    public static String LIZIZ(File file) {
        for (String str : file.getName().split("\\.")) {
            if (!TextUtils.isEmpty(str)) {
                for (int i = 0; i < str.length(); i++) {
                    if (Character.isDigit(str.charAt(i))) {
                    }
                }
                return str;
            }
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        if (r0 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        if (r4.canWrite() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
    
        return new java.io.File(r4, java.lang.String.format(".%s%s", com.bytedance.liko.memoryexplorer.MemoryConfig.getMemoryConfig().update_versioncode, ".dump.hporf"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d1, code lost:
    
        if (r4.canWrite() == false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File LIZ(android.content.Context r13, boolean r14) {
        /*
            r3 = 0
            r2 = 1
            r6 = 0
            r11 = r13
            if (r14 != 0) goto L63
            boolean r0 = X.C1269510j22.LIZ
            if (r0 != 0) goto La2
            r1 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r11)
            java.lang.String r4 = "android.permission.WRITE_EXTERNAL_STORAGE"
            if (r0 != 0) goto L9d
            java.lang.Object[] r12 = new java.lang.Object[r2]
            r12[r3] = r4
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r11, r12)
            if (r0 != 0) goto L9d
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r14.<init>(r3, r0)
            r5 = -1151429303(0xffffffffbb5e9549, float:-0.0033963493)
            java.lang.String r1 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r14.proxyCallerToken = r0
            r14.setHashTokenValue(r5)
            r14.psm = r3
            r8 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r9 = "android/content/Context"
            java.lang.String r10 = "checkSelfPermission"
            java.lang.String r13 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L5c:
            if (r0 != 0) goto L9b
            r0 = 1
        L5f:
            X.C1269510j22.LIZ = r0
            if (r0 != 0) goto La2
        L63:
            java.io.File r4 = new java.io.File
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r11)
            java.lang.String r0 = "leakcanary"
            r4.<init>(r1, r0)
            boolean r0 = r4.mkdirs()
            if (r0 != 0) goto L7a
            boolean r0 = r4.exists()
            if (r0 == 0) goto Ld4
        L7a:
            boolean r0 = r4.canWrite()
            if (r0 == 0) goto Ld4
        L80:
            java.io.File r5 = new java.io.File
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.bytedance.liko.memoryexplorer.MemoryConfig r0 = com.bytedance.liko.memoryexplorer.MemoryConfig.getMemoryConfig()
            java.lang.String r0 = r0.update_versioncode
            r1[r3] = r0
            java.lang.String r0 = ".dump.hporf"
            r1[r2] = r0
            java.lang.String r0 = ".%s%s"
            java.lang.String r0 = java.lang.String.format(r0, r1)
            r5.<init>(r4, r0)
            return r5
        L9b:
            r0 = 0
            goto L5f
        L9d:
            int r0 = r11.checkSelfPermission(r4)
            goto L5c
        La2:
            java.io.File r4 = new java.io.File
            java.lang.String r0 = "liko"
            java.io.File r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(r11, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "leakcanary-"
            r1.append(r0)
            java.lang.String r0 = r11.getPackageName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.<init>(r5, r0)
            boolean r0 = r4.mkdirs()
            if (r0 != 0) goto Lcd
            boolean r0 = r4.exists()
            if (r0 == 0) goto Ld4
        Lcd:
            boolean r0 = r4.canWrite()
            if (r0 == 0) goto Ld4
            goto L80
        Ld4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1269510j22.LIZ(android.content.Context, boolean):java.io.File");
    }
}
