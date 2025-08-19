package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Hy6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462470Hy6 {
    public static final String[] LIZ = {"com.heytap.market", "com.oppo.market", "com.tencent.android.qqdownloader", "com.qihoo.appstore", "com.wandoujia.phoenix2", "com.baidu.appsearch", "com.sogou.androidtool", "com.huawei.appmarket", "com.bbk.appstore", "com.xiaomi.market", "com.meizu.mstore", "com.sec.android.app.samsungapps", "com.yingyonghui.market", "cn.goapk.market", "com.android.vending"};
    public static String LIZIZ = "null";

    public static boolean LIZ(Context context) {
        boolean z = false;
        if (TextUtils.equals(Build.MANUFACTURER.toLowerCase(), "samsung")) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.sec.android.app.samsungapps", 0);
                z = true;
                return true;
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pra.mar1", "ispacins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            }
        }
        return z;
    }

    public static Intent LIZLLL(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://www.samsungapps.com/appquery/appDetail.as?appId=");
        sb.append(context.getPackageName());
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intent intent = new Intent();
        intent.setClassName("com.sec.android.app.samsungapps", "com.sec.android.app.samsungapps.Main");
        intent.setData(uri);
        return intent;
    }

    public static Intent LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://www.samsungapps.com/appquery/appDetail.as?appId=");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Intent intent = new Intent();
        intent.setClassName("com.sec.android.app.samsungapps", "com.sec.android.app.samsungapps.Main");
        intent.setData(uri);
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009d A[Catch: Exception -> 0x00b6, TryCatch #5 {Exception -> 0x00b6, blocks: (B:34:0x0091, B:36:0x009d, B:40:0x00a8), top: B:58:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8 A[Catch: Exception -> 0x00b6, TryCatch #5 {Exception -> 0x00b6, blocks: (B:34:0x0091, B:36:0x009d, B:40:0x00a8), top: B:58:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r9) throws java.io.IOException {
        /*
            java.lang.String r6 = "c.s.a.u.aw.pra.mar1"
            java.lang.String r3 = "1"
            java.lang.String r4 = "ro.vivo.os.name"
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r5 = "gsyspro1"
            r8 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            java.lang.String r0 = "getprop "
            r1.append(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            r1.append(r4)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            java.lang.Process r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(r2, r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            java.io.InputStream r0 = r4.getInputStream()     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            r1.<init>(r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            r0 = 1024(0x400, float:1.435E-42)
            r2.<init>(r1, r0)     // Catch: java.io.IOException -> L4d java.lang.Throwable -> L62
            java.lang.String r1 = r2.readLine()     // Catch: java.io.IOException -> L4b java.lang.Throwable -> L53
            r2.close()     // Catch: java.io.IOException -> L4b java.lang.Throwable -> L53
            r4.destroy()     // Catch: java.io.IOException -> L4b java.lang.Throwable -> L53
            r2.close()     // Catch: java.io.IOException -> L42
            goto L49
        L42:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r5, r7, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L49:
            r8 = r1
            goto L71
        L4b:
            r0 = move-exception
            goto L4f
        L4d:
            r0 = move-exception
            r2 = r8
        L4f:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r5, r7, r3)     // Catch: java.lang.Throwable -> L53
            goto L64
        L53:
            r1 = move-exception
            if (r2 == 0) goto L63
            r2.close()     // Catch: java.io.IOException -> L5a
            throw r1
        L5a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r5, r7, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L62:
            r1 = move-exception
        L63:
            throw r1
        L64:
            if (r2 == 0) goto L71
            r2.close()     // Catch: java.io.IOException -> L6a
            goto L71
        L6a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r5, r7, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L71:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r5 = 0
            if (r0 != 0) goto Lbe
            java.lang.String r1 = r8.toLowerCase()
            java.lang.String r0 = "funtouch"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lbe
            android.content.pm.PackageManager r0 = r9.getPackageManager()
            java.lang.String r1 = "com.bbk.appstore"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r0, r1, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lad
            android.content.pm.PackageManager r0 = r9.getPackageManager()
            android.content.pm.PackageInfo r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r0, r1, r5)     // Catch: java.lang.Exception -> Lb6
            int r4 = r2.versionCode     // Catch: java.lang.Exception -> Lb6
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lb6
            r0 = 28
            if (r1 < r0) goto La2
            long r2 = r2.getLongVersionCode()     // Catch: java.lang.Exception -> Lb6
            goto La4
        La2:
            r2 = 0
        La4:
            r1 = 5020(0x139c, float:7.035E-42)
            if (r4 >= r1) goto Lab
            int r0 = (int) r2     // Catch: java.lang.Exception -> Lb6
            if (r0 < r1) goto Lbe
        Lab:
            r5 = 1
            return r5
        Lad:
            r2 = move-exception
            java.lang.String r1 = "ispacins3"
            java.lang.String r0 = "android/content/pm/PackageManager$NameNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r6, r1, r0, r3)
            return r5
        Lb6:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "isvivomar3vemat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r6, r0, r1, r3)
        Lbe:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C462470Hy6.LIZIZ(android.content.Context):boolean");
    }

    public static String LIZJ(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1637701853:
                if (!str.equals("com.huawei.appmarket")) {
                    return "default";
                }
                return "huawei";
            case -1225090538:
                if (!str.equals("com.sec.android.app.samsungapps")) {
                    return "default";
                }
                return "samsung";
            case -860300598:
                if (!str.equals("com.tencent.android.qqdownloader")) {
                    return "default";
                }
                return "tencent";
            case -739017917:
                if (!str.equals("com.meizu.mstore")) {
                    return "default";
                }
                return "meizu";
            case -288178275:
                if (!str.equals("com.sogou.androidtool")) {
                    return "default";
                }
                return "sougou";
            case -172581751:
                if (!str.equals("com.baidu.appsearch")) {
                    return "default";
                }
                return "baidu";
            case 551552610:
                if (!str.equals("com.wandoujia.phoenix2")) {
                    return "default";
                }
                return "wandoujia";
            case 560468770:
                if (!str.equals("com.xiaomi.market")) {
                    return "default";
                }
                return "xiaomi";
            case 801604880:
                if (!str.equals("com.bbk.appstore")) {
                    return "default";
                }
                return "vivo";
            case 931347805:
                if (!str.equals("com.oppo.market")) {
                    return "default";
                }
                return "oppo";
            case 996952171:
                if (!str.equals("com.qihoo.appstore")) {
                    return "default";
                }
                return "360";
            case 1669653651:
                if (!str.equals("com.yingyonghui.market")) {
                    return "default";
                }
                return "yingyonghui";
            case 1780635609:
                if (!str.equals("cn.goapk.market")) {
                    return "default";
                }
                return "anzhi";
            default:
                return "default";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.content.Context r13, java.lang.String r14, final com.bytedance.bpea.cert.token.TokenCert r15) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C462470Hy6.LJFF(android.content.Context, java.lang.String, com.bytedance.bpea.cert.token.TokenCert):void");
    }
}
