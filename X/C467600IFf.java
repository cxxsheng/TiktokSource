package X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467600IFf {
    public static String LIZ = "";
    public static String LIZIZ = "";

    public static int LJIJ(Context context) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission("android.permission.ACCESS_NETWORK_STATE");
        }
        Object[] objArr = {"android.permission.ACCESS_NETWORK_STATE"};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission("android.permission.ACCESS_NETWORK_STATE");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1302340723));
        extraInfo.setHashTokenValue(-1302340723);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission("android.permission.ACCESS_NETWORK_STATE");
    }

    public static boolean LJIIIIZZ() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState().equals("mounted") && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory() != null) {
            return true;
        }
        return false;
    }

    public static boolean LJIJJ(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIFFI(String str) {
        if (str == null) {
            return false;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            return false;
        }
        return true;
    }

    public static boolean LJJII(String str) {
        if (str == null || !new File(str).exists()) {
            return false;
        }
        return true;
    }

    public static byte[] LJJIII(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            C0IFT.LIZLLL("openSDK_LOG.Util", "getBytesUTF8: UnsupportedEncodingException", e);
            return new byte[0];
        }
    }

    public static String LJFF(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            String string = Integer.toString(b & 255, 16);
            if (string.length() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("0");
                sb2.append(string);
                string = StringBuilderCache.release(sb2);
            }
            sb.append(string);
        }
        return sb.toString();
    }

    public static Bundle LJIIL(String str) {
        try {
            URL url = new URL(str.replace("auth://", "http://"));
            Bundle bundleLIZIZ = LIZIZ(url.getQuery());
            bundleLIZIZ.putAll(LIZIZ(url.getRef()));
            return bundleLIZIZ;
        } catch (MalformedURLException unused) {
            return new Bundle();
        }
    }

    public static JSONObject LJIILLIIL(String str) throws JSONException {
        try {
            URL url = new URL(str.replace("auth://", "http://"));
            JSONObject jSONObjectLJI = LJI(url.getQuery(), null);
            LJI(url.getRef(), jSONObjectLJI);
            return jSONObjectLJI;
        } catch (MalformedURLException unused) {
            return new JSONObject();
        }
    }

    public static boolean LJIIZILJ(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            if (Math.sqrt(Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d) + Math.pow(displayMetrics.heightPixels / displayMetrics.ydpi, 2.0d)) > 6.5d) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String LJJIIJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Base64.encodeToString(str.getBytes("UTF-8"), 2);
            } catch (UnsupportedEncodingException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("convert2Base64String exception: ");
                sb.append(e.getMessage());
                C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb));
                return "";
            }
        }
        return "";
    }

    public static boolean LJJIIZ(String str) {
        File[] externalFilesDirs;
        File file;
        Context context = C0IFY.LIZ;
        String string = null;
        if (context == null) {
            context = null;
        }
        if (context != null && (externalFilesDirs = context.getExternalFilesDirs(null)) != null && externalFilesDirs.length > 0 && (file = externalFilesDirs[0]) != null) {
            if (!file.exists()) {
                file.mkdirs();
            }
            string = file.toString();
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(string) || !str.contains(string)) {
            return false;
        }
        return true;
    }

    public static Bundle LIZIZ(String str) {
        String[] strArr;
        Bundle bundle = new Bundle();
        if (str != null) {
            try {
                for (String str2 : str.split("&")) {
                    int iIndexOf = str2.indexOf("=");
                    if (iIndexOf == -1) {
                        strArr = new String[]{str2};
                    } else {
                        strArr = new String[]{str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1)};
                    }
                    if (strArr.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr[0]), URLDecoder.decode(strArr[1]));
                    }
                }
                return bundle;
            } catch (Exception unused) {
                return null;
            }
        }
        return bundle;
    }

    public static boolean LJIILJJIL(Context context) {
        if (context == null) {
            return true;
        }
        try {
            if (LJIJ(context) != 0) {
                return true;
            }
        } catch (Exception e) {
            C0IFT.LIZLLL("openSDK_LOG.Util", "checkSelfPermission exception", e);
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                try {
                    NetworkInfo[] allNetworkInfo = connectivityManager.getAllNetworkInfo();
                    if (allNetworkInfo != null && allNetworkInfo.length != 0) {
                        for (NetworkInfo networkInfo : allNetworkInfo) {
                            if (networkInfo.isConnectedOrConnecting()) {
                                return true;
                            }
                        }
                    }
                } catch (Exception e2) {
                    C0IFT.LIZLLL("openSDK_LOG.Util", "Util.isNetWorkAvailable has exception: ", e2);
                }
                return false;
            }
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.Util", "Util.isNetWorkAvailable getConnectivity has exception", th);
        }
        return true;
    }

    public static JSONObject LJIJI(String str) {
        if (str.equals("false")) {
            str = "{value : false}";
        }
        if (str.equals("true")) {
            str = "{value : true}";
        }
        if (str.contains("allback(")) {
            str = str.replaceFirst("[\\s\\S]*allback\\(([\\s\\S]*)\\);[^\\)]*\\z", "$1").trim();
        }
        if (str.contains("online[0]=")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{online:");
            sb.append(str.charAt(str.length() - 2));
            sb.append("}");
            str = StringBuilderCache.release(sb);
        }
        return new JSONObject(str);
    }

    public static String LJIL(String str) {
        int i;
        int i2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(LJJIII(str));
            byte[] bArrDigest = messageDigest.digest();
            if (bArrDigest != null) {
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    int i3 = (b >>> 4) & 15;
                    if (i3 < 10) {
                        i = i3 + 48;
                    } else {
                        i = (i3 - 10) + 97;
                    }
                    sb.append((char) i);
                    int i4 = b & 15;
                    if (i4 < 10) {
                        i2 = i4 + 48;
                    } else {
                        i2 = (i4 - 10) + 97;
                    }
                    sb.append((char) i2);
                }
                str = sb.toString();
                return str;
            }
        } catch (NoSuchAlgorithmException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("encrypt has exception: ");
            sb2.append(e.getMessage());
            C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb2));
        }
        return str;
    }

    public static boolean LJJ(Context context) throws NoSuchAlgorithmException {
        Signature[] signatureArr;
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.tencent.mtt", 64);
            String str = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
            if (C467730IFs.LIZ(str, "4.3") >= 0 && !str.startsWith("4.4") && (signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures) != null) {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(signatureArr[0].toByteArray());
                    String strLJFF = LJFF(messageDigest.digest());
                    messageDigest.reset();
                    if (strLJFF.equals("d8391a394d4a179e6fe7bdb8a301258b")) {
                        return true;
                    }
                } catch (NoSuchAlgorithmException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isQQBrowerAvailable has exception: ");
                    sb.append(e.getMessage());
                    C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb));
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static File LJJIIJZLJL(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            if (file.getParentFile() != null && !file.getParentFile().exists()) {
                if (file.getParentFile().mkdirs()) {
                    file.createNewFile();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("createFile failed");
                    sb.append(str);
                    C0IFT.LIZIZ("openSDK_LOG.Util", StringBuilderCache.release(sb));
                    return file;
                }
            } else {
                file.createNewFile();
                return file;
            }
        }
        return file;
    }

    public static boolean LJJI(Context context, String str) {
        if ((LJIIZILJ(context) && C467730IFs.LJ(context, "com.tencent.minihd.qq") != null) || C467730IFs.LJIIIIZZ(context, str) >= 0) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIZ(Context context, String str) {
        boolean zLJJ;
        try {
            zLJJ = LJJ(context);
            try {
                if (zLJJ) {
                    LJII(context, "com.tencent.mtt", "com.tencent.mtt.MainActivity", str);
                } else {
                    LJII(context, "com.android.browser", "com.android.browser.BrowserActivity", str);
                }
                return true;
            } catch (Exception unused) {
                if (zLJJ) {
                    try {
                        try {
                            try {
                                LJII(context, "com.android.browser", "com.android.browser.BrowserActivity", str);
                                return true;
                            } catch (Exception unused2) {
                                return false;
                            }
                        } catch (Exception unused3) {
                            LJII(context, "com.android.chrome", "com.google.android.apps.chrome.Main", str);
                            return true;
                        }
                    } catch (Exception unused4) {
                        LJII(context, "com.google.android.browser", "com.android.browser.BrowserActivity", str);
                        return true;
                    }
                }
                try {
                    try {
                        LJII(context, "com.google.android.browser", "com.android.browser.BrowserActivity", str);
                        return true;
                    } catch (Exception unused5) {
                        return false;
                    }
                } catch (Exception unused6) {
                    LJII(context, "com.android.chrome", "com.google.android.apps.chrome.Main", str);
                    return true;
                }
            }
        } catch (Exception unused7) {
            zLJJ = false;
        }
    }

    public static boolean LJIIJJI(String str, String str2) {
        boolean zLJIILL;
        try {
            zLJIILL = LJIILL(str, str2);
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.Util", "copyFileByCheckPermission catch exception", th);
            zLJIILL = false;
        }
        C0IFT.LJFF("openSDK_LOG.Util", "copyFileByCheckPermission() copy success:" + zLJIILL);
        return zLJIILL;
    }

    public static boolean LJIILL(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            try {
                return LJIIJ(file, LJJIIJZLJL(str2));
            } catch (IOException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("copy fail from ");
                sb.append(str);
                sb.append(" to ");
                sb.append(str2);
                sb.append(" ");
                C0IFT.LJ().LIZ(2, "openSDK_LOG.Util", StringBuilderCache.release(sb), e);
                return false;
            }
        }
        return false;
    }

    public static boolean LJIJJLI(Context context, String str) {
        if ((LJIIZILJ(context) && C467730IFs.LJ(context, "com.tencent.minihd.qq") != null) || C467730IFs.LJ(context, "com.tencent.tim") != null || C467730IFs.LJIIIIZZ(context, str) >= 0) {
            return false;
        }
        return true;
    }

    public static final String LJ(int i, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!TextUtils.isEmpty(null)) {
            str2 = null;
        } else {
            str2 = "UTF-8";
        }
        try {
            if (str.getBytes(str2).length <= i) {
                return str;
            }
            int i2 = 0;
            int length = 0;
            while (i2 < str.length()) {
                int i3 = i2 + 1;
                length += str.substring(i2, i3).getBytes(str2).length;
                if (length > i) {
                    String strSubstring = str.substring(0, i2);
                    if (!TextUtils.isEmpty(null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strSubstring);
                        sb.append((String) null);
                        str = StringBuilderCache.release(sb);
                        return str;
                    }
                    return strSubstring;
                }
                i2 = i3;
            }
            return str;
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Util.subString has exception: ");
            sb2.append(e.getMessage());
            C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb2));
            return str;
        }
    }

    public static JSONObject LJI(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (str != null) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    try {
                        strArrSplit[0] = URLDecoder.decode(strArrSplit[0]);
                        strArrSplit[1] = URLDecoder.decode(strArrSplit[1]);
                    } catch (Exception unused) {
                    }
                    try {
                        jSONObject.put(strArrSplit[0], strArrSplit[1]);
                    } catch (JSONException e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("decodeUrlToJson has exception: ");
                        sb.append(e.getMessage());
                        C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb));
                    }
                }
            }
        }
        return jSONObject;
    }

    public static void LJIILIIL(Context context, String str) {
        if (context == null) {
            return;
        }
        try {
            String str2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0).versionName;
            LIZIZ = str2;
            LIZ = str2.substring(0, str2.lastIndexOf(46));
            String str3 = LIZIZ;
            str3.substring(str3.lastIndexOf(46) + 1, LIZIZ.length());
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPackageInfo has exception: ");
            sb.append(e.getMessage());
            C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb));
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getPackageInfo has exception: ");
            sb2.append(e2.getMessage());
            C0IFT.LIZJ("openSDK_LOG.Util", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.BufferedInputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIJ(java.io.File r9, java.io.File r10) throws java.lang.Throwable {
        /*
            java.lang.String r4 = "copyFile error, "
            java.lang.String r3 = "openSDK_LOG.Util"
            r8 = 0
            r5 = 0
            boolean r0 = r10.exists()     // Catch: java.lang.OutOfMemoryError -> L6a java.io.IOException -> L7c java.lang.Throwable -> L98
            if (r0 == 0) goto L10
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r10)     // Catch: java.lang.OutOfMemoryError -> L6a java.io.IOException -> L7c java.lang.Throwable -> L98
        L10:
            java.io.File r0 = r10.getParentFile()     // Catch: java.lang.OutOfMemoryError -> L6a java.io.IOException -> L7c java.lang.Throwable -> L98
            if (r0 == 0) goto L27
            java.io.File r0 = r10.getParentFile()     // Catch: java.lang.OutOfMemoryError -> L6a java.io.IOException -> L7c java.lang.Throwable -> L98
            boolean r0 = r0.exists()     // Catch: java.lang.OutOfMemoryError -> L6a java.io.IOException -> L7c java.lang.Throwable -> L98
            if (r0 != 0) goto L27
            java.io.File r0 = r10.getParentFile()     // Catch: java.lang.OutOfMemoryError -> L6a java.io.IOException -> L7c java.lang.Throwable -> L98
            r0.mkdirs()     // Catch: java.lang.OutOfMemoryError -> L6a java.io.IOException -> L7c java.lang.Throwable -> L98
        L27:
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.OutOfMemoryError -> L6a java.io.IOException -> L7c java.lang.Throwable -> L98
            r7.<init>(r10)     // Catch: java.lang.OutOfMemoryError -> L6a java.io.IOException -> L7c java.lang.Throwable -> L98
            java.io.BufferedInputStream r6 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L5e java.lang.OutOfMemoryError -> L62 java.io.IOException -> L66
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5e java.lang.OutOfMemoryError -> L62 java.io.IOException -> L66
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L5e java.lang.OutOfMemoryError -> L62 java.io.IOException -> L66
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5e java.lang.OutOfMemoryError -> L62 java.io.IOException -> L66
            r0 = 102400(0x19000, float:1.43493E-40)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Throwable -> L55 java.lang.OutOfMemoryError -> L58 java.io.IOException -> L5b
        L3b:
            int r1 = r6.read(r2)     // Catch: java.lang.Throwable -> L55 java.lang.OutOfMemoryError -> L58 java.io.IOException -> L5b
            r0 = -1
            if (r1 == r0) goto L49
            r7.write(r2, r5, r1)     // Catch: java.lang.Throwable -> L55 java.lang.OutOfMemoryError -> L58 java.io.IOException -> L5b
            r7.flush()     // Catch: java.lang.Throwable -> L55 java.lang.OutOfMemoryError -> L58 java.io.IOException -> L5b
            goto L3b
        L49:
            r7.close()     // Catch: java.io.IOException -> L4d
            goto L51
        L4d:
            r0 = move-exception
            X.C0IFT.LIZLLL(r3, r4, r0)
        L51:
            r6.close()     // Catch: java.io.IOException -> Lb0
            goto Lb4
        L55:
            r2 = move-exception
            r8 = r6
            goto L5f
        L58:
            r0 = move-exception
            r8 = r6
            goto L63
        L5b:
            r0 = move-exception
            r8 = r6
            goto L67
        L5e:
            r2 = move-exception
        L5f:
            r1 = r8
            r8 = r7
            goto L85
        L62:
            r0 = move-exception
        L63:
            r1 = r8
            r8 = r7
            goto L6c
        L66:
            r0 = move-exception
        L67:
            r1 = r8
            r8 = r7
            goto L7e
        L6a:
            r0 = move-exception
            r1 = r8
        L6c:
            X.C0IFT.LIZLLL(r3, r4, r0)     // Catch: java.lang.Throwable -> L82
            if (r8 == 0) goto L79
            r8.close()     // Catch: java.io.IOException -> L75
            goto L79
        L75:
            r0 = move-exception
            X.C0IFT.LIZLLL(r3, r4, r0)
        L79:
            if (r1 == 0) goto Lb5
            goto La6
        L7c:
            r0 = move-exception
            r1 = r8
        L7e:
            X.C0IFT.LIZLLL(r3, r4, r0)     // Catch: java.lang.Throwable -> L82
            goto L9a
        L82:
            r2 = move-exception
            if (r8 == 0) goto L8d
        L85:
            r8.close()     // Catch: java.io.IOException -> L89
            goto L8d
        L89:
            r0 = move-exception
            X.C0IFT.LIZLLL(r3, r4, r0)
        L8d:
            if (r1 == 0) goto L99
            r1.close()     // Catch: java.io.IOException -> L93
            throw r2
        L93:
            r0 = move-exception
            X.C0IFT.LIZLLL(r3, r4, r0)
            throw r2
        L98:
            r2 = move-exception
        L99:
            throw r2
        L9a:
            if (r8 == 0) goto La4
            r8.close()     // Catch: java.io.IOException -> La0
            goto La4
        La0:
            r0 = move-exception
            X.C0IFT.LIZLLL(r3, r4, r0)
        La4:
            if (r1 == 0) goto Lb5
        La6:
            r1.close()     // Catch: java.io.IOException -> Laa
            goto Laf
        Laa:
            r0 = move-exception
            X.C0IFT.LIZLLL(r3, r4, r0)
            return r5
        Laf:
            return r5
        Lb0:
            r0 = move-exception
            X.C0IFT.LIZLLL(r3, r4, r0)
        Lb4:
            r5 = 1
        Lb5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C467600IFf.LJIIJ(java.io.File, java.io.File):boolean");
    }

    public static Uri LIZ(Activity activity, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C0IFT.LIZJ("openSDK_LOG.Util", "grantUriPermissionToAllQQVersion -- stringForFileUri is empty");
            return null;
        }
        try {
            String strLJ = C0IG7.LJ(str);
            if (TextUtils.isEmpty(strLJ)) {
                return null;
            }
            Uri uriForFile = FileProvider.getUriForFile(activity, strLJ, new File(str2));
            activity.grantUriPermission("com.tencent.mobileqq", uriForFile, 3);
            activity.grantUriPermission("com.tencent.tim", uriForFile, 3);
            activity.grantUriPermission("com.tencent.minihd.qq", uriForFile, 3);
            activity.grantUriPermission("com.tencent.qqlite", uriForFile, 3);
            return uriForFile;
        } catch (Exception e) {
            C0IFT.LIZLLL("openSDK_LOG.Util", "grantUriPermissionToAllQQVersion exception:", e);
            return null;
        }
    }

    public static void LJII(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, str2));
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(1073741824);
        intent.addFlags(268435456);
        intent.setData(Uri.parse(str3));
        AppJumpProxy.startActivity(context, intent, TokenCert.with("bpea-auto_create_com_tencent_open_utils_n_a_android_content_Context_startActivity"));
    }

    public static Bundle LIZJ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        Bundle bundle = new Bundle();
        bundle.putString("openid", str);
        bundle.putString("report_type", str2);
        bundle.putString("act_type", str3);
        bundle.putString("via", str4);
        bundle.putString(Constants.APP_ID, str5);
        bundle.putString("type", str6);
        bundle.putString("login_status", str7);
        bundle.putString("need_user_auth", str8);
        bundle.putString("to_uin", str9);
        bundle.putString("call_source", str10);
        bundle.putString("to_type", str11);
        bundle.putString("platform", ProfileManager.VERSION);
        return bundle;
    }

    public static Bundle LIZLLL(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        Bundle bundleLIZJ = LIZJ(str, str2, str3, str4, str5, str7, str8, str9, str10, str11, str12);
        bundleLIZJ.putString("result", str6);
        return bundleLIZJ;
    }
}
