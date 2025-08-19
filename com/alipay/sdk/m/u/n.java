package com.alipay.sdk.m.u;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.m.m.a;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.coremedia.iso.boxes.AuthorBox;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes21.dex */
public class n {
    public static final String[] g = {"10.1.5.1013151", "10.1.5.1013148"};
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '+', '/'};

    public static String a(String str, String str2, String str3) {
        try {
            int iIndexOf = str3.indexOf(str) + str.length();
            if (iIndexOf <= str.length()) {
                return "";
            }
            int iIndexOf2 = !TextUtils.isEmpty(str2) ? str3.indexOf(str2, iIndexOf) : 0;
            return iIndexOf2 < 1 ? str3.substring(iIndexOf) : str3.substring(iIndexOf, iIndexOf2);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String b(Context context) {
        return "-1;-1";
    }

    /* renamed from: com_alipay_sdk_m_u_n_-34532685_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m180xc32e9555(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-34532685);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static String a(com.alipay.sdk.m.s.a aVar, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e) {
            com.alipay.sdk.m.k.a.a(aVar, AuthorBox.TYPE, "GetPublicKeyFromSignEx", e);
            return null;
        }
    }

    public static c a(com.alipay.sdk.m.s.a aVar, Context context, List<a.b> list) {
        c cVarA;
        if (list == null) {
            return null;
        }
        for (a.b bVar : list) {
            if (bVar != null && (cVarA = a(aVar, context, bVar.a, bVar.b, bVar.c)) != null && !cVarA.a(aVar) && !cVarA.a()) {
                return cVarA;
            }
        }
        return null;
    }

    public static c a(com.alipay.sdk.m.s.a aVar, Context context, String str, int i, String str2) {
        PackageInfo packageInfoA;
        if (EnvUtils.isSandBox()) {
            if ("com.eg.android.AlipayGphone".equals(str)) {
                str = "com.eg.android.AlipayGphoneRC";
            } else if ("hk.alipay.wallet".equals(str)) {
                str = "hk.alipay.walletRC";
            }
        }
        try {
            packageInfoA = a(context, str);
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.b(aVar, AuthorBox.TYPE, "GetPackageInfoEx", th.getMessage());
            packageInfoA = null;
        }
        if (!a(aVar, packageInfoA)) {
            return null;
        }
        return a(packageInfoA, i, str2);
    }

    public static long a(String str, int i) {
        int iPow = (int) Math.pow(2.0d, i);
        int length = str.length();
        long j2 = 0;
        int i2 = length;
        for (int i3 = 0; i3 < length; i3++) {
            j2 += Integer.parseInt(String.valueOf(d(str.substring(i3, r6)))) * ((long) Math.pow(iPow, i2 - 1));
            i2--;
        }
        return j2;
    }

    public static int a() {
        String strC = com.alipay.sdk.m.s.b.d().c();
        if (TextUtils.isEmpty(strC)) {
            return -1;
        }
        String strReplaceAll = strC.replaceAll("=", "");
        if (strReplaceAll.length() >= 5) {
            strReplaceAll = strReplaceAll.substring(0, 5);
        }
        int iA = (int) (a(strReplaceAll) % ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        return iA < 0 ? -iA : iA;
    }

    public static boolean a(com.alipay.sdk.m.s.a aVar, Context context, List<a.b> list, boolean z) {
        try {
            for (a.b bVar : list) {
                if (bVar != null) {
                    String str = bVar.a;
                    if (EnvUtils.isSandBox()) {
                        if ("com.eg.android.AlipayGphone".equals(str)) {
                            str = "com.eg.android.AlipayGphoneRC";
                        } else if ("hk.alipay.wallet".equals(str)) {
                            str = "hk.alipay.walletRC";
                        }
                    }
                    try {
                        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 128);
                        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                            if (!z) {
                                return true;
                            }
                            new StringBuilder();
                            com.alipay.sdk.m.k.a.a(aVar, "biz", "PgWltVer", O.C(m180xc32e9555(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo), "|", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName));
                            return true;
                        }
                        continue;
                    } catch (PackageManager.NameNotFoundException unused) {
                        continue;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "CheckLaunchAppExistEx", th);
            return false;
        }
    }

    public static boolean a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            String[] strArr = g;
            if (!TextUtils.equals(str, strArr[0])) {
                if (!TextUtils.equals(str, strArr[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            int iNextInt = random.nextInt(3);
            if (iNextInt == 0) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 65.0d)));
            } else if (iNextInt == 1) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 97.0d)));
            } else if (iNextInt == 2) {
                sb.append(String.valueOf(new Random().nextInt(10)));
            }
        }
        return sb.toString();
    }

    public static boolean a(com.alipay.sdk.m.s.a aVar, String str, Activity activity) throws NumberFormatException {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (!str.toLowerCase().startsWith("alipays://platformapi/startApp?".toLowerCase()) && !str.toLowerCase().startsWith("intent://platformapi/startapp?".toLowerCase())) {
            if (!TextUtils.equals(str, "sdklite://h5quit") && !TextUtils.equals(str, a("http", "://m.alipay.com/?action=h5quit"))) {
                if (!str.startsWith("sdklite://h5quit?result=")) {
                    return false;
                }
                try {
                    String strSubstring2 = str.substring(str.indexOf("sdklite://h5quit?result=") + 24);
                    int i = Integer.parseInt(strSubstring2.substring(strSubstring2.lastIndexOf("&end_code=") + 10));
                    if (i != com.alipay.sdk.m.j.c.SUCCEEDED.b() && i != com.alipay.sdk.m.j.c.PAY_WAITTING.b()) {
                        com.alipay.sdk.m.j.c cVarB = com.alipay.sdk.m.j.c.b(com.alipay.sdk.m.j.c.FAILED.b());
                        com.alipay.sdk.m.j.b.a(com.alipay.sdk.m.j.b.a(cVarB.b(), cVarB.a(), ""));
                    } else {
                        if (com.alipay.sdk.m.l.a.x) {
                            new StringBuilder();
                            String strDecode = URLDecoder.decode(str);
                            String strDecode2 = URLDecoder.decode(strDecode);
                            String str2 = strDecode2.substring(strDecode2.indexOf("sdklite://h5quit?result=") + 24, strDecode2.lastIndexOf("&end_code=")).split("&return_url=")[0];
                            int iIndexOf = strDecode.indexOf("&return_url=") + 12;
                            strSubstring = O.C(str2, "&return_url=", strDecode.substring(iIndexOf, strDecode.indexOf("&", iIndexOf)), strDecode.substring(strDecode.indexOf("&", iIndexOf)));
                        } else {
                            String strDecode3 = URLDecoder.decode(str);
                            strSubstring = strDecode3.substring(strDecode3.indexOf("sdklite://h5quit?result=") + 24, strDecode3.lastIndexOf("&end_code="));
                        }
                        com.alipay.sdk.m.j.c cVarB2 = com.alipay.sdk.m.j.c.b(i);
                        com.alipay.sdk.m.j.b.a(com.alipay.sdk.m.j.b.a(cVarB2.b(), cVarB2.a(), strSubstring));
                    }
                } catch (Exception unused) {
                    com.alipay.sdk.m.j.b.a(com.alipay.sdk.m.j.b.e());
                }
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new a(activity));
                return true;
            }
            com.alipay.sdk.m.j.b.a(com.alipay.sdk.m.j.b.a());
            activity.finish();
            return true;
        }
        try {
            c cVarA = a(aVar, activity, com.alipay.sdk.m.j.a.d);
            if (cVarA != null && !cVarA.a() && !cVarA.a(aVar)) {
                if (str.startsWith("intent://platformapi/startapp")) {
                    str = str.replaceFirst("intent://platformapi/startapp\\?", "alipays://platformapi/startApp?");
                }
                AppJumpProxy.startActivity(activity, new Intent("android.intent.action.VIEW", Uri.parse(str)), (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_m_u_n_a_android_app_Activity_startActivity"));
            }
        } catch (Throwable unused2) {
        }
        return true;
    }

    public static String a(com.alipay.sdk.m.s.a aVar, Context context, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 128).versionName;
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "GetPackageInfoEx", th);
            return "";
        }
    }

    public static String a(String str, boolean z) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            if (z && bArrDigest.length > 16) {
                byte[] bArr = new byte[16];
                System.arraycopy(bArrDigest, 0, bArr, 0, 16);
                return a(bArr);
            }
            return a(bArrDigest);
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(Character.forDigit((b2 & 240) >> 4, 16));
            sb.append(Character.forDigit(b2 & 15, 16));
        }
        return sb.toString();
    }

    public static ActivityInfo a(Context context) {
        try {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                for (ActivityInfo activityInfo : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 1).activities) {
                    if (TextUtils.equals(activityInfo.name, activity.getClass().getName())) {
                        return activityInfo;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            e.a(th);
            return null;
        }
    }

    public static boolean a(com.alipay.sdk.m.s.a aVar, String str) {
        try {
            String host = new URL(str).getHost();
            if (host.endsWith("alipay.com")) {
                return true;
            }
            return host.endsWith("alipay.net");
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "ckUrlErr", th);
            return false;
        }
    }

    public static JSONObject a(Intent intent) {
        Bundle extras;
        JSONObject jSONObject = new JSONObject();
        if (intent != null && (extras = intent.getExtras()) != null) {
            for (String str : extras.keySet()) {
                try {
                    jSONObject.put(str, String.valueOf(extras.get(str)));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONObject;
    }

    public static Map<String, String> a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, jSONObject.optString(next));
            } catch (Throwable th) {
                e.a(th);
            }
        }
        return map;
    }

    public static String a(com.alipay.sdk.m.s.a aVar, Context context) {
        try {
            String strA = j.a(aVar, context, "alipay_cashier_ap_fi", "");
            if (!TextUtils.isEmpty(strA)) {
                return strA;
            }
            try {
                j.b(aVar, context, "alipay_cashier_ap_fi", com.alipay.sdk.m.h.a.a("FU", System.currentTimeMillis(), new com.alipay.sdk.m.h.d(), (short) 0, new com.alipay.sdk.m.h.f()).a());
                String strA2 = j.a(aVar, context, "alipay_cashier_ap_fi", "");
                if (!TextUtils.isEmpty(strA2)) {
                    return strA2;
                }
                com.alipay.sdk.m.k.a.b(aVar, "biz", "e_regen_empty", "");
                return "";
            } catch (Exception e) {
                com.alipay.sdk.m.k.a.b(aVar, "biz", "e_gen", e.getClass().getSimpleName());
                return "";
            }
        } catch (Exception e2) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "e_gen_err", e2);
            return "";
        }
    }

    public static void a(String str, String str2, Context context, com.alipay.sdk.m.s.a aVar) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || b(aVar) || !com.alipay.sdk.m.m.a.D().v()) {
            return;
        }
        try {
            Intent intent = new Intent("android.app.intent.action.APP_EXCEPTION_OCCUR");
            intent.putExtra("bizType", str);
            intent.putExtra("exName", str2);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
            new StringBuilder();
            com.alipay.sdk.m.k.a.a(aVar, "biz", "AppNotify", O.C(str, "|", str2));
        } catch (Exception unused) {
        }
    }

    /* loaded from: classes19.dex */
    public static class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Activity a;

        @Override // java.lang.Runnable
        public void run() {
            this.a.finish();
        }

        public a(Activity activity) {
            this.a = activity;
        }
    }

    public static final class c {
        public final PackageInfo a;
        public final int b;
        public final String c;

        public boolean a() {
            if (this.a.versionCode < this.b) {
                return true;
            }
            return false;
        }

        public boolean a(com.alipay.sdk.m.s.a aVar) {
            Signature[] signatureArr = this.a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String strA = n.a(aVar, signature.toByteArray());
                if (strA != null && !TextUtils.equals(strA, this.c)) {
                    com.alipay.sdk.m.k.a.b(aVar, "biz", "PublicKeyUnmatch", String.format("Got %s, expected %s", strA, this.c));
                    return true;
                }
            }
            return false;
        }

        public c(PackageInfo packageInfo, int i, String str) {
            this.a = packageInfo;
            this.b = i;
            this.c = str;
        }
    }

    public static String f() {
        return O.C("Android ", Build.VERSION.RELEASE);
    }

    public static int g() {
        try {
            return Process.myUid();
        } catch (Throwable th) {
            e.a(th);
            return -200;
        }
    }

    public static class b implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ ConditionVariable b;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
            } finally {
                this.b.open();
            }
        }

        public b(Runnable runnable, ConditionVariable conditionVariable) {
            this.a = runnable;
            this.b = conditionVariable;
        }
    }

    public static boolean h() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return true;
        }
        return false;
    }

    public static boolean i() {
        try {
            String[] strArrSplit = com.alipay.sdk.m.m.a.D().g().split("\\|");
            String str = Build.MODEL;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            for (String str2 : strArrSplit) {
                if (TextUtils.equals(str, str2) || TextUtils.equals(str2, "all")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            e.a(th);
            return false;
        }
    }

    public static String b() {
        if (EnvUtils.isSandBox()) {
            if (TextUtils.equals("hk.alipay.wallet", com.alipay.sdk.m.j.a.d.get(0).a)) {
                return "hk.alipay.walletRC";
            }
            return "com.eg.android.AlipayGphoneRC";
        }
        try {
            return com.alipay.sdk.m.j.a.d.get(0).a;
        } catch (Throwable unused) {
            return "com.eg.android.AlipayGphone";
        }
    }

    public static int c() {
        try {
            String lowerCase = Build.BRAND.toLowerCase();
            String lowerCase2 = Build.MANUFACTURER.toLowerCase();
            if (!a("huawei", lowerCase, lowerCase2)) {
                if (a("oppo", lowerCase, lowerCase2)) {
                    return 2;
                }
                if (a("vivo", lowerCase, lowerCase2)) {
                    return 4;
                }
                if (a("lenovo", lowerCase, lowerCase2)) {
                    return 8;
                }
                if (a("xiaomi", lowerCase, lowerCase2)) {
                    return 16;
                }
                if (a("oneplus", lowerCase, lowerCase2)) {
                    return 32;
                }
                return 0;
            }
            return 1;
        } catch (Exception unused) {
            return 61440;
        }
    }

    public static String e() {
        String strD = d();
        int iIndexOf = strD.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (iIndexOf != -1) {
            strD = strD.substring(0, iIndexOf);
        }
        int iIndexOf2 = strD.indexOf("\n");
        if (iIndexOf2 != -1) {
            strD = strD.substring(0, iIndexOf2);
        }
        return O.C("Linux ", strD);
    }

    public static String d() throws IOException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(line);
                if (!matcher.matches() || matcher.groupCount() < 4) {
                    return "Unavailable";
                }
                return O.C(matcher.group(1), "\n", matcher.group(2), " ", matcher.group(3), "\n", matcher.group(4));
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    public static String a(com.alipay.sdk.m.s.a aVar) {
        return c(aVar, "ro.build.fingerprint");
    }

    public static int b(int i) {
        return i / 100000;
    }

    public static String g(String str) {
        return a(str, true);
    }

    public static <T> T a(WeakReference<T> weakReference) {
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static String c(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    public static String e(Context context) {
        String strB = m.b(context);
        return strB.substring(0, strB.indexOf("://"));
    }

    public static JSONObject h(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static boolean b(com.alipay.sdk.m.s.a aVar) {
        if (aVar != null && !TextUtils.isEmpty(aVar.g)) {
            return aVar.g.toLowerCase().contains(AuthorBox.TYPE);
        }
        return false;
    }

    public static String c(String str) {
        if (EnvUtils.isSandBox() && TextUtils.equals(str, "com.eg.android.AlipayGphoneRC")) {
            return "com.eg.android.AlipayGphoneRC.IAlixPay";
        }
        return "com.eg.android.AlipayGphone.IAlixPay";
    }

    public static DisplayMetrics d(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static boolean f(String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    public static int d(String str) {
        int i = 0;
        while (!str.equals(String.valueOf(j[i]))) {
            i++;
            if (i >= 64) {
                return 0;
            }
        }
        return i;
    }

    public static int e(String str) {
        try {
            String strJ = com.alipay.sdk.m.m.a.D().j();
            int i = 0;
            if (TextUtils.isEmpty(strJ)) {
                return 0;
            }
            if (b(strJ, "").contains(str)) {
                i = 2;
            }
            return i | 1;
        } catch (Throwable unused) {
            return 61440;
        }
    }

    public static String f(Context context) {
        DisplayMetrics displayMetricsD = d(context);
        return displayMetricsD.widthPixels + "*" + displayMetricsD.heightPixels;
    }

    public static String g(Context context) {
        return O.C(" (", f(), ";", e(), ";", c(context), ";;", f(context), ")(sdk android)");
    }

    public static boolean h(Context context) {
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.alipay.android.app", 128) == null) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static String i(String str) {
        try {
            Uri uri = Uri.parse(str);
            return String.format("%s%s", uri.getAuthority(), uri.getPath());
        } catch (Throwable th) {
            e.a(th);
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
    }

    public static long a(String str) {
        return a(str, 6);
    }

    public static Map<String, String> b(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            int iIndexOf = str2.indexOf("=", 1);
            if (-1 != iIndexOf) {
                map.put(str2.substring(0, iIndexOf), URLDecoder.decode(str2.substring(iIndexOf + 1)));
            }
        }
        return map;
    }

    public static String b(com.alipay.sdk.m.s.a aVar, Context context) {
        return a(aVar, context, context.getPackageName());
    }

    public static boolean a(com.alipay.sdk.m.s.a aVar, PackageInfo packageInfo) {
        String str;
        if (packageInfo == null) {
            str = "info == null";
        } else {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null) {
                str = "info.signatures == null";
            } else if (signatureArr.length <= 0) {
                str = "info.signatures.length <= 0";
            } else {
                return true;
            }
        }
        com.alipay.sdk.m.k.a.b(aVar, AuthorBox.TYPE, "NotIncludeSignatures", str);
        return false;
    }

    public static String e(com.alipay.sdk.m.s.a aVar, String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "H5PayDataAnalysisError", e);
            return "";
        }
    }

    public static String b(String str, String str2) {
        String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(((ContextWrapper) com.alipay.sdk.m.s.b.d().b()).getContentResolver(), str);
        if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString != null) {
            return strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
        }
        return str2;
    }

    public static String c(com.alipay.sdk.m.s.a aVar, String str) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{str});
        } catch (Exception e) {
            com.alipay.sdk.m.k.a.b(aVar, "biz", "rflex", e.getClass().getSimpleName());
            return null;
        }
    }

    public static PackageInfo a(Context context, String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 192);
    }

    public static boolean d(com.alipay.sdk.m.s.a aVar, String str) {
        try {
            int iE = e(str);
            com.alipay.sdk.m.k.a.a(aVar, "biz", "bindExt", "" + iE);
            if (!com.alipay.sdk.m.m.a.D().o()) {
                return false;
            }
            if ((iE & 2) != 2) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(String str, String str2) {
        new StringBuilder();
        return O.C(str, str2);
    }

    public static Map<String, String> b(com.alipay.sdk.m.s.a aVar, String str) {
        HashMap map = new HashMap(4);
        int iIndexOf = str.indexOf(63);
        if (iIndexOf != -1 && iIndexOf < str.length() - 1) {
            for (String str2 : str.substring(iIndexOf + 1).split("&")) {
                int iIndexOf2 = str2.indexOf(61, 1);
                if (iIndexOf2 != -1 && iIndexOf2 < str2.length() - 1) {
                    map.put(str2.substring(0, iIndexOf2), e(aVar, str2.substring(iIndexOf2 + 1)));
                }
            }
        }
        return map;
    }

    public static boolean a(Object obj, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            for (Object obj2 : objArr) {
                if (obj == null) {
                    if (obj2 == null) {
                        return true;
                    }
                } else {
                    if (obj.equals(obj2)) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (obj == null) {
            return true;
        }
        return false;
    }

    public static c a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new c(packageInfo, i, str);
    }

    public static boolean a(long j2, Runnable runnable, String str) {
        if (runnable == null) {
            return false;
        }
        ConditionVariable conditionVariable = new ConditionVariable();
        TransmitThread transmitThread = new TransmitThread(new b(runnable, conditionVariable));
        if (!TextUtils.isEmpty(str)) {
            ThreadMethodProxy.setName(transmitThread, str);
        }
        ThreadMethodProxy.start(transmitThread);
        try {
            if (j2 <= 0) {
                conditionVariable.block();
                return true;
            }
            return conditionVariable.block(j2);
        } catch (Throwable unused) {
            return true;
        }
    }
}
