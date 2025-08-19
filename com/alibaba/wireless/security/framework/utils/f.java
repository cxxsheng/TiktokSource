package com.alibaba.wireless.security.framework.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public class f {
    public static boolean c;
    public static boolean e;
    public static boolean g;
    public static String[] a = {"armeabi", "armeabi-v7a", "x86", "arm64-v8a", "x86_64"};
    public static boolean b = true;
    public static boolean d = true;
    public static boolean f = true;

    public static String a(ClassLoader classLoader, String str) {
        if (classLoader == null || str == null || "".equals(str)) {
            return null;
        }
        String strA = a(classLoader, str, true);
        return strA == null ? a(classLoader, str, false) : strA;
    }

    public static String a(ClassLoader classLoader, String str, boolean z) throws SecurityException {
        if (classLoader != null) {
            try {
                Method method = z ? classLoader.getClass().getMethod("findLibrary", String.class) : classLoader.getClass().getDeclaredMethod("findLibrary", String.class);
                if (method != null) {
                    if (!method.isAccessible()) {
                        method.setAccessible(true);
                    }
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, classLoader, new Object[]{str});
                    if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null && (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String)) {
                        return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.content.Context r3) {
        /*
            boolean r0 = com.alibaba.wireless.security.framework.utils.f.b
            if (r0 == 0) goto L24
            android.content.pm.PackageManager r1 = r3.getPackageManager()
            r2 = 0
            java.lang.String r0 = r3.getPackageName()     // Catch: java.lang.Throwable -> L27
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r0, r2)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L27
            android.content.pm.ApplicationInfo r0 = r0.applicationInfo     // Catch: java.lang.Throwable -> L27
            int r1 = r0.flags     // Catch: java.lang.Throwable -> L27
            r0 = r1 & 1
            if (r0 == 0) goto L27
            r0 = r1 & 128(0x80, float:1.794E-43)
            if (r0 != 0) goto L27
            r0 = 1
        L20:
            com.alibaba.wireless.security.framework.utils.f.c = r0
            com.alibaba.wireless.security.framework.utils.f.b = r2
        L24:
            boolean r0 = com.alibaba.wireless.security.framework.utils.f.c
            return r0
        L27:
            r0 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.utils.f.a(android.content.Context):boolean");
    }

    public static boolean a(String str, String str2, File file) throws Throwable {
        boolean z = false;
        z = false;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(str);
                try {
                    try {
                        boolean zA = false;
                        for (String str3 : a) {
                            try {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("lib");
                                String str4 = File.separator;
                                sb.append(str4);
                                sb.append(str3);
                                sb.append(str4);
                                sb.append(str2);
                                ZipEntry entry = zipFile2.getEntry(StringBuilderCache.release(sb));
                                if (entry != null && entry.getSize() != 0) {
                                    zA = a(zipFile2, entry, file);
                                }
                            } catch (IOException e2) {
                                e = e2;
                                zipFile = zipFile2;
                                z = zA;
                                a.a("", e);
                                if (zipFile != null) {
                                    try {
                                        zipFile.close();
                                    } catch (IOException unused) {
                                    }
                                }
                                return z;
                            }
                        }
                        try {
                            zipFile2.close();
                            return zA;
                        } catch (IOException unused2) {
                            return zA;
                        }
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFile2;
                        try {
                            zipFile.close();
                            throw th;
                        } catch (IOException unused3) {
                            throw th;
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    zipFile = zipFile2;
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
            if (zipFile == null) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009a A[Catch: Exception -> 0x00a9, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x00a9, blocks: (B:8:0x0029, B:10:0x002f, B:11:0x0032, B:19:0x0053, B:21:0x0059, B:24:0x0066, B:26:0x006c, B:28:0x0078, B:44:0x009a), top: B:72:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(java.util.zip.ZipFile r9, java.util.zip.ZipEntry r10, java.io.File r11) throws java.lang.Throwable {
        /*
            r5 = 0
            if (r9 == 0) goto Lcc
            if (r10 == 0) goto Lcc
            if (r11 == 0) goto Lcc
            r8 = 1
            r7 = 0
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            java.lang.String r0 = r11.getAbsolutePath()     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            r1.append(r0)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            java.lang.String r0 = ".tmp."
            r1.append(r0)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            r1.append(r0)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            r6.<init>(r0)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            boolean r0 = r6.exists()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            if (r0 == 0) goto L32
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r6)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
        L32:
            java.io.InputStream r4 = r9.getInputStream(r10)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L91
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L84 java.lang.Exception -> L91
            r0 = 8192(0x2000, float:1.14794E-41)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L92
        L3f:
            int r1 = r4.read(r2)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L92
            r0 = -1
            if (r1 == r0) goto L4a
            r3.write(r2, r5, r1)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L92
            goto L3f
        L4a:
            r4.close()     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L92
            r3.flush()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L93
            r3.close()     // Catch: java.lang.Throwable -> L80 java.lang.Exception -> L93
            boolean r0 = r11.exists()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            if (r0 == 0) goto L66
            long r3 = r11.length()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            long r1 = r10.getSize()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L66
            goto La8
        L66:
            boolean r0 = r6.exists()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            if (r0 == 0) goto La9
            long r3 = r6.length()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            long r1 = r10.getSize()     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto La9
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r11)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            boolean r5 = r6.renameTo(r11)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La9
            goto La9
        L80:
            r0 = move-exception
            goto L8d
        L82:
            r0 = move-exception
            goto L86
        L84:
            r0 = move-exception
            r3 = r7
        L86:
            if (r4 == 0) goto L8b
            r4.close()     // Catch: java.lang.Exception -> L8b
        L8b:
            if (r3 == 0) goto La2
        L8d:
            r3.close()     // Catch: java.lang.Exception -> La2
            goto La2
        L91:
            r3 = r7
        L92:
            r7 = r4
        L93:
            if (r7 == 0) goto L98
            r7.close()     // Catch: java.lang.Exception -> L98
        L98:
            if (r3 == 0) goto La9
            r3.close()     // Catch: java.lang.Exception -> La9
            goto La9
        L9e:
            r0 = move-exception
            goto La2
        La0:
            r0 = move-exception
            r6 = r7
        La2:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r6)
            throw r0
        La6:
            r6 = r7
            goto La9
        La8:
            r5 = 1
        La9:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r6)
            if (r5 != 0) goto Lcb
            boolean r0 = r11.exists()
            if (r0 == 0) goto Lcb
            long r3 = r11.length()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lcb
            long r3 = r11.length()
            long r1 = r10.getSize()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lcb
            return r8
        Lcb:
            return r5
        Lcc:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.utils.f.a(java.util.zip.ZipFile, java.util.zip.ZipEntry, java.io.File):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(android.content.Context r3) {
        /*
            boolean r0 = com.alibaba.wireless.security.framework.utils.f.d
            if (r0 == 0) goto L23
            android.content.pm.PackageManager r2 = r3.getPackageManager()
            r1 = 0
            java.lang.String r0 = r3.getPackageName()     // Catch: java.lang.Throwable -> L1c
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r2, r0, r1)     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L1c
            android.content.pm.ApplicationInfo r0 = r0.applicationInfo     // Catch: java.lang.Throwable -> L1c
            int r0 = r0.flags     // Catch: java.lang.Throwable -> L1c
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L1c
            goto L1e
        L1c:
            r0 = 0
            goto L1f
        L1e:
            r0 = 1
        L1f:
            com.alibaba.wireless.security.framework.utils.f.e = r0
            com.alibaba.wireless.security.framework.utils.f.d = r1
        L23:
            boolean r0 = com.alibaba.wireless.security.framework.utils.f.e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.utils.f.b(android.content.Context):boolean");
    }

    public static boolean c(Context context) {
        if (f) {
            try {
                String strD = d(context);
                String packageName = context.getPackageName();
                if ("com.ali.money.shield".equals(packageName)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(packageName);
                    sb.append(":fore");
                    packageName = StringBuilderCache.release(sb);
                }
                g = strD.equals(packageName);
                f = false;
            } catch (Exception unused) {
            }
        }
        return g;
    }

    public static List com_alibaba_wireless_security_framework_utils_f_435947049_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(435947049);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r0 = r1.processName;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        if (r0 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String d(android.content.Context r5) {
        /*
            java.lang.String r4 = ""
            int r3 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L2d
            if (r5 == 0) goto L2d
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r5.getSystemService(r0)     // Catch: java.lang.Throwable -> L2d
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: java.lang.Throwable -> L2d
            java.util.List r0 = com_alibaba_wireless_security_framework_utils_f_435947049_android_app_ActivityManager_getRunningAppProcesses(r0)     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L2d
        L18:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L2d
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: java.lang.Throwable -> L2d
            int r0 = r1.pid     // Catch: java.lang.Throwable -> L2d
            if (r0 != r3) goto L18
            java.lang.String r0 = r1.processName     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L2d
            return r0
        L2d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.utils.f.d(android.content.Context):java.lang.String");
    }
}
