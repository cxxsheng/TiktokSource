package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.io.FileInputStream;
import java.io.IOException;
import okio.ByteString;

/* renamed from: X.12Zl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19819012Zl {
    public static String LIZ;
    public static String LIZIZ;

    public static void LIZ(WebView webView) {
        ViewParent parent = webView.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, webView);
            try {
                webView.stopLoading();
                webView.destroy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.uti.ToolUtils", "clearWebView", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.e("ToolUtils", "clearWebView", th);
            }
        }
    }

    public static byte[] LJI(String str) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            return bArr;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.ToolUtils", "reabyt1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "ToolUtils", e.getStackTrace());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0042 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(java.lang.String r2) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L7
            return r2
        L7:
            r2.getClass()
            int r0 = r2.hashCode()
            java.lang.String r1 = "latin1"
            switch(r0) {
                case -1388966911: goto L39;
                case -1109877331: goto L32;
                case -119555963: goto L26;
                case 3584301: goto L1d;
                case 111113226: goto L14;
                default: goto L13;
            }
        L13:
            return r2
        L14:
            java.lang.String r0 = "ucs-2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2f
            return r2
        L1d:
            java.lang.String r0 = "ucs2"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2f
            return r2
        L26:
            java.lang.String r0 = "utf16le"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2f
            return r2
        L2f:
            java.lang.String r0 = "UTF-16LE"
            return r0
        L32:
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L42
            return r2
        L39:
            java.lang.String r0 = "binary"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L42
            return r2
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19819012Zl.LIZLLL(java.lang.String):java.lang.String");
    }

    public static byte[] LIZJ(String str, String str2) {
        if (str == null) {
            return null;
        }
        str2.getClass();
        if (!str2.equals("base64")) {
            if (!str2.equals("hex")) {
                return str.getBytes(LIZLLL(str2));
            }
            ByteString byteStringDecodeHex = ByteString.decodeHex(str);
            if (byteStringDecodeHex == null) {
                return null;
            }
            return byteStringDecodeHex.toByteArray();
        }
        ByteString byteStringDecodeBase64 = ByteString.decodeBase64(str);
        if (byteStringDecodeBase64 == null) {
            return null;
        }
        return byteStringDecodeBase64.toByteArray();
    }

    public static boolean LJ(Context context, String str) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        try {
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.ToolUtils", "isappins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
        }
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
            AppBrandLogger.d("ToolUtils", "Not installed");
            return false;
        }
        AppBrandLogger.d("ToolUtils", "Installed");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(byte[] r6, java.lang.String r7) {
        /*
            r5 = 0
            int r2 = r7.hashCode()     // Catch: java.lang.Exception -> L49
            r0 = -1396204209(0xffffffffacc79d4f, float:-5.673385E-12)
            r1 = 1
            if (r2 == r0) goto L19
            r0 = 103195(0x1931b, float:1.44607E-40)
            if (r2 != r0) goto L23
            java.lang.String r0 = "hex"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L23
            goto L25
        L19:
            java.lang.String r0 = "base64"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L23
            r0 = 0
            goto L26
        L23:
            r0 = -1
            goto L26
        L25:
            r0 = 1
        L26:
            if (r0 == 0) goto L40
            if (r0 == r1) goto L34
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L49
            java.lang.String r0 = LIZLLL(r7)     // Catch: java.lang.Exception -> L49
            r1.<init>(r6, r0)     // Catch: java.lang.Exception -> L49
            return r1
        L34:
            okio.ByteString r0 = okio.ByteString.of(r6)     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L3f
            java.lang.String r5 = r0.hex()     // Catch: java.lang.Exception -> L49
            return r5
        L3f:
            return r5
        L40:
            okio.ByteString r0 = okio.ByteString.of(r6)     // Catch: java.lang.Exception -> L49
            java.lang.String r5 = r0.base64()     // Catch: java.lang.Exception -> L49
            return r5
        L49:
            r4 = move-exception
            java.lang.String r3 = "c.mi.me.m.uti.ToolUtils"
            java.lang.String r2 = "decodeByteArrayToString"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StackTraceElement[] r2 = r4.getStackTrace()
            r1 = 6
            java.lang.String r0 = "ToolUtils"
            com.tt.miniapphost.AppBrandLogger.stacktrace(r1, r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19819012Zl.LIZIZ(byte[], java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(android.content.Context r11, android.content.Intent r12) {
        /*
            android.content.pm.PackageManager r8 = r11.getPackageManager()
            r2 = 0
            if (r8 != 0) goto L8
            return r2
        L8:
            r4 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r1 = 1
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L5c
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r2] = r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r9[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L5c
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r11.<init>(r2, r0)
            r0 = -210186555(0xfffffffff378cec5, float:-1.9712576E31)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r6 = "android/content/pm/PackageManager"
            java.lang.String r7 = "queryIntentActivities"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L52:
            if (r0 == 0) goto L5b
            int r0 = r0.size()
            if (r0 <= 0) goto L5b
            r2 = 1
        L5b:
            return r2
        L5c:
            java.util.List r0 = r8.queryIntentActivities(r12, r3)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19819012Zl.LJFF(android.content.Context, android.content.Intent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJII(java.lang.String r5, java.lang.String r6) throws java.io.IOException {
        /*
            byte[] r3 = LJI(r5)
            r5 = 0
            int r2 = r6.hashCode()     // Catch: java.lang.Exception -> L4d
            r0 = -1396204209(0xffffffffacc79d4f, float:-5.673385E-12)
            r1 = 1
            if (r2 == r0) goto L1d
            r0 = 103195(0x1931b, float:1.44607E-40)
            if (r2 != r0) goto L27
            java.lang.String r0 = "hex"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L27
            goto L29
        L1d:
            java.lang.String r0 = "base64"
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L27
            r0 = 0
            goto L2a
        L27:
            r0 = -1
            goto L2a
        L29:
            r0 = 1
        L2a:
            if (r0 == 0) goto L44
            if (r0 == r1) goto L38
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L4d
            java.lang.String r0 = LIZLLL(r6)     // Catch: java.lang.Exception -> L4d
            r1.<init>(r3, r0)     // Catch: java.lang.Exception -> L4d
            return r1
        L38:
            okio.ByteString r0 = okio.ByteString.of(r3)     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L43
            java.lang.String r5 = r0.hex()     // Catch: java.lang.Exception -> L4d
            return r5
        L43:
            return r5
        L44:
            okio.ByteString r0 = okio.ByteString.of(r3)     // Catch: java.lang.Exception -> L4d
            java.lang.String r5 = r0.base64()     // Catch: java.lang.Exception -> L4d
            return r5
        L4d:
            r4 = move-exception
            java.lang.String r3 = "c.mi.me.m.uti.ToolUtils"
            java.lang.String r2 = "reastr"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StackTraceElement[] r2 = r4.getStackTrace()
            r1 = 6
            java.lang.String r0 = "ToolUtils"
            com.tt.miniapphost.AppBrandLogger.stacktrace(r1, r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19819012Zl.LJII(java.lang.String, java.lang.String):java.lang.String");
    }
}
