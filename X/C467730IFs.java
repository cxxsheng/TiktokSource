package X;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0IFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467730IFs {
    public static final ConcurrentHashMap<String, C467780IFx> LIZ = new ConcurrentHashMap<>();

    public static String LIZIZ(int i) {
        if (i == 10103) {
            return "shareToQQ";
        }
        if (i == 10104) {
            return "shareToQzone";
        }
        if (i == 10105) {
            return "addToQQFavorites";
        }
        if (i == 10106) {
            return "sendToMyComputer";
        }
        if (i == 10107) {
            return "shareToTroopBar";
        }
        if (i == 11101) {
            return "action_login";
        }
        if (i == 10100) {
            return "action_request";
        }
        if (i != 10114) {
            return null;
        }
        return "action_common_channel";
    }

    public static String LJIIIZ() {
        String str = C0IG8.LIZ().LIZ;
        if (str == null || str.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAppId error: ");
            sb.append(str);
            C0IFT.LIZJ("openSDK_LOG.SystemUtils", StringBuilderCache.release(sb));
        }
        return str;
    }

    public static String LIZJ(Activity activity) {
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(activity.getPackageManager(), activity.getApplicationContext().getPackageName(), 128);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apkPath=");
            sb.append(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.sourceDir);
            C0IFT.LJFF("openSDK_LOG.SystemUtils", StringBuilderCache.release(sb));
            return applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.sourceDir;
        } catch (PackageManager.NameNotFoundException e) {
            C0IFT.LIZLLL("openSDK_LOG.SystemUtils", "NameNotFoundException", e);
            return null;
        } catch (Exception e2) {
            C0IFT.LIZLLL("openSDK_LOG.SystemUtils", "Exception", e2);
            return null;
        }
    }

    public static String LIZLLL(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        try {
            return applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.SystemUtils", "getAppName exception", th);
            try {
                int i = applicationInfo.labelRes;
                if (i <= 0) {
                    return applicationInfo.nonLocalizedLabel.toString();
                }
                return context.getString(i);
            } catch (Throwable th2) {
                C0IFT.LIZLLL("openSDK_LOG.SystemUtils", "getAppName getLabel exception", th2);
                return "";
            }
        }
    }

    public static int LJIIIIZZ(Context context, String str) {
        return LIZ(LJ(context, "com.tencent.mobileqq"), str);
    }

    public static int LIZ(String str, String str2) throws NumberFormatException {
        if (str == null) {
            return -1;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int i = 0;
        while (i < strArrSplit.length && i < strArrSplit2.length) {
            try {
                int i2 = Integer.parseInt(strArrSplit[i]);
                int i3 = Integer.parseInt(strArrSplit2[i]);
                if (i2 < i3) {
                    return -1;
                }
                if (i2 > i3) {
                    return 1;
                }
                i++;
            } catch (NumberFormatException unused) {
                return str.compareTo(str2);
            }
        }
        if (strArrSplit.length > i) {
            return 1;
        }
        if (strArrSplit2.length > i) {
            return -1;
        }
        return 0;
    }

    public static String LJ(Context context, String str) {
        String strLJIIIZ = LJIIIZ();
        if (context != null && str != null && strLJIIIZ != null && !"com.tencent.mobileqq".equals(str)) {
            "com.tencent.tim".equals(str);
        }
        PackageInfo packageInfoLJIIJ = LJIIJ(context, str);
        if (packageInfoLJIIJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAppVersionName return null. package= ");
            sb.append(str);
            C0IFT.LIZJ("openSDK_LOG.SystemUtils", StringBuilderCache.release(sb));
            return null;
        }
        return packageInfoLJIIJ.versionName;
    }

    public static void LJFF(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr, 0, 8192);
            if (i != -1) {
                outputStream.write(bArr, 0, i);
                j += i;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("-->copy, copyed size is: ");
                sb.append(j);
                C0IFT.LJFF("openSDK_LOG.SystemUtils", StringBuilderCache.release(sb));
                return;
            }
        }
    }

    public static PackageInfo LJIIJ(Context context, String str) {
        PackageInfo packageInfo = null;
        if (context == null || str == null) {
            return null;
        }
        synchronized (C467730IFs.class) {
            ConcurrentHashMap<String, C467780IFx> concurrentHashMap = LIZ;
            if (concurrentHashMap.containsKey(str)) {
                C467780IFx c467780IFx = concurrentHashMap.get(str);
                if (c467780IFx == null) {
                    C0IFT.LIZJ("openSDK_LOG.SystemUtils", "getTargetPackageInfo wrapper is null");
                    return null;
                }
                PackageInfo packageInfo2 = c467780IFx.LIZ;
                if (packageInfo2 == null) {
                    C0IFT.LIZJ("openSDK_LOG.SystemUtils", "getTargetPackageInfo wrapper packageInfo is null");
                }
                return packageInfo2;
            }
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("realGetPackageInfo null. packageName= ");
                    sb.append(str);
                    C0IFT.LIZJ("openSDK_LOG.SystemUtils", StringBuilderCache.release(sb));
                }
                packageInfo = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
            } catch (Exception e) {
                C0IFT.LIZLLL("openSDK_LOG.SystemUtils", "realGetPackageInfo exception", e);
            }
            LIZ.put(str, new C467780IFx(packageInfo));
            return packageInfo;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.lang.String r11, java.lang.String r12) throws java.lang.Throwable {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "-->extractSecureLib, libName: "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r7 = "openSDK_LOG.SystemUtils"
            X.C0IFT.LJFF(r7, r0)
            android.content.Context r10 = X.C0IFY.LIZ
            r3 = 0
            if (r10 != 0) goto L21
            java.lang.String r0 = "-->extractSecureLib, global context is null. "
            X.C0IFT.LJFF(r7, r0)
            return
        L21:
            java.lang.String r0 = "secure_lib"
            r9 = 0
            android.content.SharedPreferences r8 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r10, r0, r9)
            java.io.File r1 = new java.io.File
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r10)
            r1.<init>(r0, r12)
            boolean r0 = r1.exists()
            r6 = 5
            java.lang.String r5 = "version"
            if (r0 != 0) goto L51
            java.io.File r0 = r1.getParentFile()
            if (r0 == 0) goto L73
            boolean r0 = r0.mkdirs()
            if (r0 == 0) goto L73
            r1.createNewFile()     // Catch: java.io.IOException -> L4c
            goto L73
        L4c:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L73
        L51:
            int r2 = r8.getInt(r5, r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "-->extractSecureLib, libVersion: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " | oldVersion: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0IFT.LJFF(r7, r0)
            if (r6 != r2) goto L73
            return
        L73:
            android.content.res.AssetManager r0 = r10.getAssets()     // Catch: java.lang.Exception -> L9d java.lang.Throwable -> Lbf
            java.io.InputStream r4 = r0.open(r11)     // Catch: java.lang.Exception -> L9d java.lang.Throwable -> Lbf
            java.io.FileOutputStream r3 = r10.openFileOutput(r12, r9)     // Catch: java.lang.Throwable -> L95 java.lang.Exception -> L97
            LJFF(r4, r3)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb1
            android.content.SharedPreferences$Editor r0 = r8.edit()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb1
            r0.putInt(r5, r6)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb1
            r0.commit()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lb1
            r4.close()     // Catch: java.io.IOException -> L8f
        L8f:
            if (r3 == 0) goto L94
            r3.close()     // Catch: java.io.IOException -> L94
        L94:
            return
        L95:
            r1 = move-exception
            goto Lb2
        L97:
            r2 = move-exception
            goto L9a
        L99:
            r2 = move-exception
        L9a:
            r0 = r3
            r3 = r4
            goto L9f
        L9d:
            r2 = move-exception
            r0 = r3
        L9f:
            java.lang.String r1 = "-->extractSecureLib, when copy lib execption."
            X.C0IFT.LIZLLL(r7, r1, r2)     // Catch: java.lang.Throwable -> Laf
            if (r3 == 0) goto La9
            r3.close()     // Catch: java.io.IOException -> La9
        La9:
            if (r0 == 0) goto Lae
            r0.close()     // Catch: java.io.IOException -> Lae
        Lae:
            return
        Laf:
            r1 = move-exception
            goto Lb4
        Lb1:
            r1 = move-exception
        Lb2:
            r0 = r3
            r3 = r4
        Lb4:
            if (r3 == 0) goto Lb9
            r3.close()     // Catch: java.io.IOException -> Lb9
        Lb9:
            if (r0 == 0) goto Lc0
            r0.close()     // Catch: java.io.IOException -> Lc0
            throw r1
        Lbf:
            r1 = move-exception
        Lc0:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C467730IFs.LJI(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(android.content.Context r21, android.content.Intent r22) {
        /*
            r13 = 0
            r1 = r21
            if (r1 == 0) goto L86
            android.content.ComponentName r9 = r22.getComponent()
            java.lang.String r0 = "openSDK_LOG.SystemUtils"
            if (r9 != 0) goto L14
            java.lang.String r1 = "isAgentActivityExist? component null"
            X.C0IFT.LJFF(r0, r1)
            return r13
        L14:
            r4 = 101322(0x18bca, float:1.41982E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9)
            r3 = 1
            if (r2 != 0) goto L9f
            java.lang.Object[] r10 = new java.lang.Object[r13]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9, r10)
            if (r2 != 0) goto L9f
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()Ljava/lang/String;"
            r12.<init>(r13, r2)
            r2 = 389465911(0x1736c737, float:5.9058816E-25)
            r12.setHashTokenValue(r2)
            r12.psm = r3
            r6 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r7 = "android/content/ComponentName"
            java.lang.String r8 = "getPackageName"
            java.lang.String r11 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r4 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r2 = r4.isIntercept()
            if (r2 == 0) goto L87
            java.lang.String r7 = "android/content/ComponentName"
            java.lang.String r8 = "getPackageName"
            java.lang.Object r11 = r4.getReturnValue()
            r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r2 = r4.getReturnValue()
            java.lang.String r2 = (java.lang.String) r2
        L5e:
            java.lang.String r4 = LJ(r1, r2)
            if (r4 == 0) goto L6b
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L6b
            r13 = 1
        L6b:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "isAgentActivityExist? packageName = "
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = ", appVersionName= "
            r3.append(r1)
            r3.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            X.C0IFT.LJFF(r0, r1)
        L86:
            return r13
        L87:
            java.lang.String r2 = r9.getPackageName()
            java.lang.String r16 = "android/content/ComponentName"
            java.lang.String r17 = "getPackageName"
            r14 = r5
            r15 = r6
            r18 = r9
            r19 = r10
            r20 = r2
            r21 = r12
            r22 = r3
            r14.postInvoke(r15, r16, r17, r18, r19, r20, r21, r22)
            goto L5e
        L9f:
            java.lang.String r2 = r9.getPackageName()
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C467730IFs.LJII(android.content.Context, android.content.Intent):boolean");
    }
}
